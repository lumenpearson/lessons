"""The only selectable commands. Changing the table is a reviewed source change."""

import json
import os
import shutil
import sys
from dataclasses import dataclass, replace
from pathlib import Path

from lessons_console.environment import (
    clean_server_environment,
    jdk21,
    server_problem,
    server_python,
)


@dataclass(frozen=True)
class Task:
    key: str
    name: str
    tab: str
    tool: str
    argv: tuple[str, ...]
    cwd: str
    heavy: bool
    description: str
    ci: tuple[str, str] | None = None
    always: bool = False
    settings: tuple[str, ...] = ()
    parameters: tuple[tuple[str, str], ...] = ()
    volatile: bool = False


TASKS = (
    Task("prepare", "Prepare server", "Build", "console", ("prepare",), "server", True,
         "Create this checkout's server environment and install CI's lock and dev tools.",
         ("server", "Install")),
    Task("server.lint", "Server: Ruff", "Build", "server", ("ruff", "check", "app", "tests", "scripts", "migrations"),
         "server", False, "Check server source and tests.", ("server", "Lint")),
    Task("server.types", "Server: mypy", "Build", "server", ("python", "-m", "mypy"),
         "server", False, "Check attributes with the server's configured mypy policy.", ("server", "Type check")),
    Task("server.test", "Server: complete tests", "Build", "server", ("pytest", "-q", "-n", "auto"),
         "server", True, "Run the complete ordinary suite; Host cases remain separate.", ("server", "Test")),
    Task("server.count", "Server: report count", "Build", "server",
         ("python", "scripts/check_test_counts.py", "server", "--junit", "work/pytest.xml"),
         "server", False, "Compare the completed full report with the published count.", ("server", "Check server test count")),
    Task("android.build", "Android: tests and APKs", "Build", "gradle",
         ("./gradlew", "test", "assembleDebug", "assembleRelease"), "android", True,
         "Run JVM tests, build debug/release APKs and check both outputs exist.", ("android", "Test and assemble")),
    Task("android.detekt", "Android: Detekt", "Build", "gradle", ("./gradlew", "detekt"),
         "android", True, "Check Kotlin, including after a failed build.", ("android", "Detekt"), True),
    Task("android.count", "Android: report count", "Build", "server",
         ("python", "../server/scripts/check_test_counts.py", "android", "--root", "."),
         "android", False, "Compare completed JVM reports with the published count.", ("android", "Check Android test count")),
    Task("android.selected", "Build selected APK snapshot", "Build", "operation", (), ".", True,
         "Build only the selected REST/Connect variant and retain its own APK and metadata."),
    Task("android.signing", "Read release signing status", "Build", "gradle", ("./gradlew", ":app:releaseSigningStatus"),
         "android", True, "Read only safe presence/missing names; this is not certificate proof."),
    Task("host.prepare", "Prepare Host", "Deploy", "operation", (), "server", True,
         "Install CI's two locks and dev/host-check extras in the verified server environment.", ("host", "Install")),
    Task("host.start", "Owned local Host", "Deploy", "host", (), "server", False,
         "Run the selected backend in an inert private session; a persistent occupant, not a heavy job.", ("host", "Start the host")),
    Task("host.check", "Host backend marker checks", "Deploy", "hostcheck", ("pytest", "-q", "-p", "no:xdist", "-m", "host"),
         "server", True, "Run CI's host markers against the selected owned session only.", ("host", "Test against it")),
    Task("contract.lint", "Contract: lint", "Contract", "console", ("buf-lint",), ".", False,
         "Run Buf STANDARD lint at CI's verified version.", ("contract", "buf:lint")),
    Task("contract.generate", "Contract: generate (writes sources)", "Contract", "console", ("buf-generate",),
         ".", True, "Regenerate both committed contract trees; review their diff."),
    Task("contract.breaking", "Contract: breaking vs origin/master", "Contract", "console", ("buf-breaking",),
         ".", False, "Fetch origin/master and compare; CI instead uses the PR base.", ("contract", "buf:breaking")),
    Task("contract.fresh", "Contract: generated freshness", "Contract", "console", ("buf-fresh",),
         ".", True, "Generate into temporary storage and compare both source trees.", ("contract", "Generated code is what proto/ generates")),
    Task("device.refresh", "Refresh online devices", "Device", "operation", (), ".", False, "Read online device serials."),
    Task("device.check", "Check APK installation", "Device", "operation", (), ".", False, "Verify snapshot, signer and installed version."),
    Task("device.install", "Install verified APK", "Device", "operation", (), ".", False, "Install only a verified compatible snapshot, without clearing data."),
    Task("device.logcat", "App logcat (volatile)", "Device", "operation", (), ".", False, "Show only the selected app process; never save its output.", volatile=True),
    Task("device.reverse.add", "Map local server port", "Device", "operation", (), ".", False, "Map only tcp:8000 to tcp:8000 and read back."),
    Task("device.reverse.remove", "Remove local server mapping", "Device", "operation", (), ".", False, "Remove only tcp:8000 and read back."),
    Task("deploy.warmup", "Read production warmup", "Deploy", "operation", (), ".", False, "Read production condition and checkout schema compatibility separately."),
)
BY_KEY = {task.key: task for task in TASKS}
BATCHES = {
    "server.all": ("server.lint", "server.types", "server.test", "server.count"),
    "android.all": ("android.build", "android.detekt", "android.count"),
    "contract.all": ("contract.lint", "contract.breaking", "contract.fresh"),
}


def bind(key: str, values: dict) -> Task:
    from lessons_console.operations import parameters
    if key not in BY_KEY or BY_KEY[key].tool not in {"operation", "host", "hostcheck"}:
        raise ValueError("Only a declared device/deploy operation accepts parameters")
    return replace(BY_KEY[key], parameters=parameters(key, values))


def disabled_reason(task: Task, root: Path) -> str | None:
    if task.tool == "server":
        return server_problem(root)
    if task.tool == "gradle" or task.key == "android.selected":
        if not jdk21(root):
            return "No verified JDK 21. Set JAVA_HOME or android/.gradle/config.properties."
        if not (os.environ.get("ANDROID_HOME") or os.environ.get("ANDROID_SDK_ROOT")):
            return "Set ANDROID_HOME to an existing Android SDK; the console never installs it."
    if task.key == "prepare" and not shutil.which("uv"):
        return "uv is missing; install it outside the console."
    return None


def resolve(task: Task, root: Path) -> tuple[list[str], Path, dict[str, str]]:
    env = clean_server_environment()
    if task.tool == "server":
        python = server_python(root)
        if task.argv[0] == "python":
            argv = [str(python), *task.argv[1:]]
        else:
            executable = python.parent / (task.argv[0] + (".exe" if os.name == "nt" else ""))
            argv = [str(executable), *task.argv[1:]]
    elif task.tool == "gradle":
        java = jdk21(root)
        if not java:
            raise ValueError("JDK 21 is required")
        env["JAVA_HOME"] = str(java)
        if task.key == "android.signing":
            env.update(LESSONS_TRANSPORT="connect", LESSONS_APP_STREAMING="false")
        env["PATH"] = str(java / "bin") + os.pathsep + env.get("PATH", "")
        wrapper = str(root / "android" / ("gradlew.bat" if os.name == "nt" else "gradlew"))
        # A persistent daemon would outlive the wrapper and retain our owned job lock.
        argv = [wrapper, *task.argv[1:], "--max-workers=1", "--no-parallel", "--console=plain", "--no-daemon"]
    elif task.tool in {"host", "hostcheck"}:
        from lessons_console.host import resolve as resolve_host
        from lessons_console.operations import parameters
        return resolve_host(root, dict(parameters(task.key, dict(task.parameters))), check=task.tool == "hostcheck")
    elif task.tool == "operation":
        from lessons_console.operations import parameters
        values = dict(parameters(task.key, dict(task.parameters)))
        argv = [sys.executable, "-m", "lessons_console.operations", task.key, str(root), json.dumps(values)]
    else:
        argv = [sys.executable, "-m", "lessons_console.actions", task.argv[0], str(root)]
    return argv, root / task.cwd, env
