"""One inert local Host, owned from launch through listener checks and shutdown."""

import ast
import asyncio
import json
import os
import re
import shutil
import socket
import subprocess
from dataclasses import dataclass
from pathlib import Path
from urllib.request import ProxyHandler, build_opener
from uuid import uuid4

import yaml

from lessons_console.deploy import NoRedirect, Refusal
from lessons_console.environment import server_problem, server_python

BACKENDS = ("pyvoy", "hypercorn")
MUTATORS = frozenset({"prepare", "host.prepare", "contract.generate"})
URL = "http://127.0.0.1:8000"


def ci_contract(root: Path) -> dict:
    jobs = yaml.safe_load((root / ".github/workflows/ci.yml").read_text(encoding="utf-8"))["jobs"]
    host = jobs["host"]
    declared = ast.parse((root / "server/app/host.py").read_text(encoding="utf-8"))
    values = [ast.literal_eval(node.value) for node in declared.body if isinstance(node, ast.Assign)
              and any(isinstance(target, ast.Name) and target.id == "SERVERS" for target in node.targets)]
    if host["strategy"]["matrix"]["server"] != list(BACKENDS) or values != [BACKENDS]:
        raise Refusal("CI/server Host backend choices changed; review the console binding.")
    return host


def session_directory(root: Path, session: str) -> Path:
    if not re.fullmatch(r"[0-9a-f]{32}", session):
        raise Refusal("Host session identity is malformed.")
    directory = root / "tools/console/.runs/host" / session
    if directory.resolve() != Path(os.path.abspath(directory)):
        raise Refusal("Host session storage must not redirect to another directory.")
    return directory


def environment(root: Path, session: str) -> dict[str, str]:
    directory = session_directory(root, session)
    # No production settings, proxy, user Python path, dotenv or deployment marker.
    env = {name: os.environ[name] for name in ("SYSTEMROOT", "WINDIR", "COMSPEC", "PATHEXT") if name in os.environ}
    env.update({"PATH": str(server_python(root).parent) + os.pathsep + os.defpath,
                "TEMP": str(directory), "TMP": str(directory), "TMPDIR": str(directory),
                "DATABASE_URL": "sqlite+aiosqlite:///" + (directory / "host.db").as_posix(),
                "HOST": "127.0.0.1", "PORT": "8000", "RUN_BOT": "false",
                "BOT_TOKEN": "123456:not-a-real-token", "WEBHOOK_SECRET": "ci-webhook-secret",
                "CRON_SECRET": "ci-cron-secret", "LESSONS_STREAMING": "true",
                "PYTHONIOENCODING": "utf-8"})
    return env


def problem(root: Path, backend: str, checks: bool = False) -> str | None:
    if backend not in BACKENDS:
        return "Select pyvoy or hypercorn."
    issue = server_problem(root)
    if issue:
        return issue
    code = ("import importlib.util; print('ready' if all(importlib.util.find_spec(n) is not None "
            "for n in " + repr((backend, "grpc") if checks else (backend,)) + ") else 'missing')")
    answer = subprocess.run([str(server_python(root)), "-I", "-c", code], cwd=root / "server",
                            env={name: os.environ[name] for name in ("SYSTEMROOT", "WINDIR") if name in os.environ},
                            capture_output=True, text=True, timeout=10, check=False)
    if answer.returncode or answer.stdout.strip() != "ready":
        return "Host backend/client is missing or unsupported; run Prepare Host explicitly."
    return None


def prepare(root: Path) -> None:
    issue = server_problem(root)
    if issue:
        raise Refusal(issue + " Prepare the server first.")
    uv = shutil.which("uv")
    if not uv:
        raise Refusal("uv is missing; install it outside the console.")
    subprocess.run([uv, "pip", "install", "--python", str(server_python(root)),
                    "-r", "../requirements.txt", "-r", "requirements-host.txt", "-e", ".[dev,host-check]"],
                   cwd=root / "server", check=True)


def resolve(root: Path, values: dict[str, str], check: bool) -> tuple[list[str], Path, dict[str, str]]:
    backend, identity = values["backend"], values["session"]
    issue = problem(root, backend, checks=check)
    if issue:
        raise Refusal(issue)
    directory = session_directory(root, identity)
    if check and not directory.is_dir():
        raise Refusal("The owned Host session no longer exists.")
    directory.mkdir(parents=True, exist_ok=True, mode=0o700)
    if (directory / ".env").exists():
        raise Refusal("The private Host session contains a dotenv file; refusing to read it.")
    env = environment(root, identity)
    if check:
        env.update(LESSONS_HOST_URL=URL, LESSONS_HOST_DATABASE_URL=env["DATABASE_URL"])
        pytest = server_python(root).parent / ("pytest.exe" if os.name == "nt" else "pytest")
        argv = [str(pytest), "-q", "-p", "no:xdist", "-m", "host", "-c", str(root / "server/pyproject.toml"),
                str(root / "server/tests"), "--junitxml=" + str(directory / "host-check.xml"),
                "--basetemp=" + str(directory / "check-temp")]
    else:
        argv = [str(server_python(root)), "-I", "-m", "app.host", "--server", backend]
    return argv, directory, env


def port_available() -> bool:
    try:
        with socket.socket() as probe:
            if os.name == "nt":
                probe.setsockopt(socket.SOL_SOCKET, socket.SO_EXCLUSIVEADDRUSE, 1)
            probe.bind(("127.0.0.1", 8000))
        return True
    except OSError:
        return False


def listener_owned(run) -> bool:
    if not run.owns_pid:
        return False
    if os.name == "nt":
        import ctypes
        from ctypes import wintypes
        class Row(ctypes.Structure):
            _fields_ = [(name, wintypes.DWORD) for name in ("state", "address", "port", "remote", "remote_port", "pid")]
        size = wintypes.DWORD()
        api = ctypes.WinDLL("iphlpapi").GetExtendedTcpTable
        api.argtypes = [ctypes.c_void_p, ctypes.POINTER(wintypes.DWORD), wintypes.BOOL, wintypes.ULONG, ctypes.c_int, wintypes.ULONG]
        api(None, ctypes.byref(size), False, 2, 3, 0)
        data = ctypes.create_string_buffer(size.value)
        if api(data, ctypes.byref(size), False, 2, 3, 0):
            return False
        count = wintypes.DWORD.from_buffer(data).value
        for index in range(count):
            row = Row.from_buffer(data, ctypes.sizeof(wintypes.DWORD) + index * ctypes.sizeof(Row))
            if socket.ntohs(row.port & 0xffff) == 8000 and row.address == 0x0100007f and run.owns_pid(row.pid):
                return True
        return False
    if not Path("/proc/net/tcp").is_file():
        return False
    inodes = set()
    for line in Path("/proc/net/tcp").read_text().splitlines()[1:]:
        parts = line.split()
        if parts[1] == "0100007F:1F40" and parts[3] == "0A":
            inodes.add("socket:[" + parts[9] + "]")
    for process in Path("/proc").iterdir():
        if not process.name.isdigit() or not run.owns_pid(int(process.name)):
            continue
        try:
            if any(os.readlink(fd) in inodes for fd in (process / "fd").iterdir()):
                return True
        except OSError:
            continue
    return False


def health() -> bool:
    try:
        with build_opener(ProxyHandler({}), NoRedirect()).open(URL + "/api/v1/health", timeout=1) as response:
            data = response.read(4097)
            return response.status == 200 and len(data) <= 4096 and json.loads(data).get("status") == "ok"
    except (OSError, ValueError, AttributeError):
        return False


@dataclass
class Session:
    identity: str
    backend: str
    run: object
    ready: bool = False
    status: str = "starting"
    monitor: asyncio.Task | None = None


class Host:
    def __init__(self, root: Path, runner, changed=lambda: None, backend_probe=problem,
                 port_probe=port_available, listener_probe=listener_owned, health_probe=health):
        self.root, self.runner, self.changed = root, runner, changed
        self.backend_probe, self.port_probe = backend_probe, port_probe
        self.listener_probe, self.health_probe = listener_probe, health_probe
        self.session: Session | None = None
        self.check_run = None
        self.results: dict[str, str] = {}
        self.starting = False
        self.generation = 0
        self._start_finished = asyncio.Event()
        self._start_finished.set()
        self.runner.guards.append(self.guard)

    @property
    def mutation_pending(self) -> bool:
        return any(run.task.key in MUTATORS and not run.finished.is_set() for run in self.runner.runs)

    def guard(self, task) -> None:
        if task.key in MUTATORS and (self.active or self.starting):
            raise Refusal("Stop the Host, including its startup, before preparation or generation.")
        if task.key == "host.start" and self.mutation_pending:
            raise Refusal("Wait for queued/running preparation or generation before starting the Host.")

    @property
    def active(self) -> bool:
        return bool(self.session and not self.session.run.finished.is_set())

    async def start(self, backend: str) -> Session:
        from lessons_console.tasks import BY_KEY, bind
        if self.active or self.starting or (self.check_run and not self.check_run.finished.is_set()):
            raise Refusal("Stop the current Host before starting another.")
        self.guard(BY_KEY["host.start"])
        self.starting = True
        self._start_finished.clear()
        generation = self.generation
        try:
            issue = await asyncio.to_thread(self.backend_probe, self.root, backend)
            if issue:
                raise Refusal(issue)
            if generation != self.generation:
                raise Refusal("Host start was cancelled.")
            self.guard(BY_KEY["host.start"])
            if not await asyncio.to_thread(self.port_probe):
                raise Refusal("Loopback port 8000 is occupied; no existing service was stopped or adopted.")
            if generation != self.generation:
                raise Refusal("Host start was cancelled.")
            identity = uuid4().hex
            run = self.runner.submit(bind("host.start", {"backend": backend, "session": identity}))
            self.session = Session(identity, backend, run)
            self.session.monitor = asyncio.create_task(self._monitor(self.session))
            self.changed()
            return self.session
        finally:
            self.starting = False
            self._start_finished.set()

    async def _monitor(self, session: Session) -> None:
        deadline = asyncio.get_running_loop().time() + 60
        while not session.run.finished.is_set() and asyncio.get_running_loop().time() < deadline:
            if await asyncio.to_thread(self.listener_probe, session.run) and await asyncio.to_thread(self.health_probe):
                session.ready, session.status = True, "ready"
                self.changed()
                break
            await asyncio.sleep(0.1)
        if not session.ready and not session.run.finished.is_set():
            session.status = "readiness timed out"
            session.run.cancel.set()
        await session.run.finished.wait()
        if self.check_run and not self.check_run.finished.is_set():
            self.check_run.cancel.set()
        session.ready = False
        session.status = "stopped" if session.run.cancel.is_set() else "exited unexpectedly"
        self.changed()

    async def stop(self) -> None:
        self.generation += 1
        if self.starting:
            await self._start_finished.wait()
        if self.check_run and not self.check_run.finished.is_set():
            self.check_run.cancel.set()
            await self.check_run.finished.wait()
        if self.active:
            self.session.run.cancel.set()
            await self.session.run.finished.wait()
        if self.session and self.session.monitor:
            await self.session.monitor

    async def check(self):
        from lessons_console.tasks import bind
        current = self.session
        generation = self.generation
        if not self.active or not current.ready or not await asyncio.to_thread(self.listener_probe, current.run):
            raise Refusal("Start a ready owned Host before its backend's marker checks.")
        if (self.session is not current or generation != self.generation
                or not self.active or not current.ready):
            raise Refusal("Host marker check was cancelled.")
        if self.check_run and not self.check_run.finished.is_set():
            raise Refusal("This Host already has marker checks running.")
        self.check_run = self.runner.submit(bind("host.check", {"backend": current.backend, "session": current.identity}))
        await self.check_run.finished.wait()
        self.results[current.backend] = self.check_run.state
        self.changed()
        return self.check_run
