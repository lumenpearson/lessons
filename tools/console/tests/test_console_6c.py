import asyncio
import json
import os
import sys
import threading
from dataclasses import replace
from typing import ClassVar

import pytest
from textual.widgets import Select, TabbedContent

from lessons_console.app import Console, HostOverlap
from lessons_console.artifacts import signing_status
from lessons_console.deploy import Refusal
from lessons_console.device import candidate
from lessons_console.host import Host, ci_contract, environment, prepare, resolve, session_directory
from lessons_console.operations import operate
from lessons_console.runner import Run, Runner
from lessons_console.tasks import BY_KEY, bind


def agp(root, flavor):
    directory = root / f"android/app/build/outputs/apk/{flavor}/release"
    application = "com.lumenpearson.lessons"
    if flavor == "standalone":
        application += ".standalone"
    directory.mkdir(parents=True)
    (directory / "app.apk").write_bytes(b"selected-apk-bytes")
    (directory / "output-metadata.json").write_text(json.dumps({"artifactType": {"type": "APK"},
        "applicationId": application, "elements": [{"outputFile": "app.apk", "filters": [], "versionCode": 9}]}))
    return directory / "app.apk"


@pytest.mark.parametrize(("transport", "flavor"), [("rest", "standard"), ("none", "standalone")])
def test_selected_build_overrides_both_flags_and_retains_own_snapshot(tmp_path, monkeypatch, transport, flavor):
    original = agp(tmp_path, flavor)
    monkeypatch.setenv("LESSONS_TRANSPORT", "grpc")
    monkeypatch.setenv("LESSONS_APP_STREAMING", "true")
    monkeypatch.setattr("lessons_console.tasks.jdk21", lambda root: tmp_path / "jdk")
    calls = []
    monkeypatch.setattr("lessons_console.operations.subprocess.run", lambda argv, **kwargs: calls.append((argv, kwargs)))
    result = operate("android.selected", tmp_path, {"transport": transport, "variant": "release"})
    argv, arguments = calls[0]
    assert f":app:assemble{flavor.title()}Release" in argv and "test" not in argv and "--no-daemon" in argv
    assert arguments["env"].get("LESSONS_TRANSPORT") == (None if transport == "none" else transport)
    assert arguments["env"]["LESSONS_APP_STREAMING"] == "false"
    original.write_bytes(b"later-build")
    retained = candidate(tmp_path, result["metadata"])
    assert retained.apk.read_bytes() == b"selected-apk-bytes"
    retained.apk.write_bytes(b"changed-snapshot")
    with pytest.raises(Refusal, match="capture receipt"):
        candidate(tmp_path, result["metadata"])


def test_grpc_streaming_and_unknown_selected_variant_stay_disabled():
    for values in ({"transport": "grpc", "variant": "debug"},
                   {"transport": "connect", "variant": "debug", "streaming": "true"},
                   {"transport": "rest", "variant": "release --debug"}):
        with pytest.raises(Refusal):
            bind("android.selected", values)


def test_safe_signing_report_parser_and_gradle_capture(root):
    assert signing_status(["LESSONS_SIGNING_STATUS configured"])["status"] == "configured"
    answer = signing_status(["LESSONS_SIGNING_STATUS partly configured; missing=LESSONS_KEYSTORE_FILE"])
    assert answer["missing"] == "LESSONS_KEYSTORE_FILE"
    for line in ("configured; missing=LESSONS_KEY_PASSWORD", "not configured; missing=SECRET_VALUE", "configured; password=anything"):
        with pytest.raises(Refusal):
            signing_status(["LESSONS_SIGNING_STATUS " + line])
    source = (root / "android/app/build.gradle.kts").read_text(encoding="utf-8")
    action = source.split('tasks.register("releaseSigningStatus")', 1)[1].split("\n}", 1)[0]
    assert "val report = releaseSigningStatusText" in action
    assert "signingSecret(" not in action and "keystorePassword" not in action
    assert 'println("LESSONS_SIGNING_STATUS $report")' in action


def test_host_environment_matches_ci_but_drops_production_state(root, monkeypatch):
    for name in ("DATABASE_URL", "BOT_TOKEN", "HTTPS_PROXY", "DIARY_PROXY_URL", "SENTRY_DSN", "LESSONS_TARGET", "VERCEL", "PYTHONPATH"):
        monkeypatch.setenv(name, "poison-production-value")
    env = environment(root, "a" * 32)
    start = next(step for step in ci_contract(root)["steps"] if step.get("name") == "Start the host")
    assert all(env[name] == value for name, value in start["env"].items() if name != "DATABASE_URL")
    assert all("poison" not in value for value in env.values())
    assert "LESSONS_TARGET" not in env and "VERCEL" not in env and "HTTPS_PROXY" not in env
    assert env["DATABASE_URL"].endswith("/" + "a" * 32 + "/host.db")


def test_host_resolver_uses_private_no_dotenv_session_and_owned_marker_paths(tmp_path, monkeypatch):
    monkeypatch.setattr("lessons_console.host.problem", lambda *args, **kwargs: None)
    values = {"backend": "hypercorn", "session": "b" * 32}
    argv, cwd, env = resolve(tmp_path, values, check=False)
    assert argv[1:] == ["-I", "-m", "app.host", "--server", "hypercorn"]
    assert cwd == session_directory(tmp_path, values["session"]) and not (cwd / ".env").exists()
    argv, test_cwd, test_env = resolve(tmp_path, values, check=True)
    assert argv[1:6] == ["-q", "-p", "no:xdist", "-m", "host"]
    assert test_cwd == cwd and test_env["LESSONS_HOST_DATABASE_URL"] == env["DATABASE_URL"]
    assert test_env["LESSONS_HOST_URL"] == "http://127.0.0.1:8000"
    (cwd / ".env").write_text("DATABASE_URL=do-not-read")
    with pytest.raises(Refusal, match="dotenv"):
        resolve(tmp_path, values, check=False)


def test_host_prepare_is_explicit_and_mirrors_ci_two_locks(tmp_path, monkeypatch):
    monkeypatch.setattr("lessons_console.host.server_problem", lambda root: None)
    monkeypatch.setattr("lessons_console.host.shutil.which", lambda name: "fake-uv")
    seen = []
    monkeypatch.setattr("lessons_console.host.subprocess.run", lambda argv, **kwargs: seen.append((argv, kwargs)))
    prepare(tmp_path)
    assert seen[0][0][-6:] == ["-r", "../requirements.txt", "-r", "requirements-host.txt", "-e", ".[dev,host-check]"]
    assert seen[0][1]["cwd"] == tmp_path / "server"


async def test_owned_host_does_not_hold_heavy_queue_and_marker_is_backend_scoped(tmp_path):
    def fake(task, root):
        code = "import time; print('host-ready',flush=True); time.sleep(60)" if task.key == "host.start" else "print('fake-check-complete')"
        return [sys.executable, "-u", "-c", code], root, dict(os.environ)
    runner = Runner(tmp_path, resolver=fake, lock_path=tmp_path / "queue.lock")
    ownership = {"owned": True}
    host = Host(tmp_path, runner, backend_probe=lambda *args: None, port_probe=lambda: True,
                listener_probe=lambda run: ownership["owned"] and run.process_id is not None,
                health_probe=lambda: True)
    try:
        current = await host.start("pyvoy")
        async with asyncio.timeout(5):
            while not current.ready:
                await asyncio.sleep(0.02)
        heavy = runner.submit(replace(BY_KEY["android.build"], key="fake-heavy", tool="fake"))
        await asyncio.wait_for(heavy.finished.wait(), 5)
        assert heavy.state == "passed" and host.active and not current.run.task.heavy
        checks = await host.check()
        assert checks.state == "passed" and host.results == {"pyvoy": "passed"}
        assert dict(checks.task.parameters)["session"] == current.identity
        ownership["owned"] = False
        with pytest.raises(Refusal, match="ready owned Host"):
            await host.check()
        await host.stop()
        assert not host.active and current.run.state == "cancelled"
    finally:
        await host.stop()
        await runner.close()


async def test_host_never_borrows_a_port_or_reads_health_without_pid_ownership(tmp_path):
    runner = Runner(tmp_path, resolver=lambda task, root: ([sys.executable, "-c", "import time;time.sleep(60)"], root, dict(os.environ)))
    health_calls = []
    host = Host(tmp_path, runner, backend_probe=lambda *args: None, port_probe=lambda: False,
                listener_probe=lambda run: False, health_probe=lambda: health_calls.append(True))
    with pytest.raises(Refusal, match="occupied"):
        await host.start("pyvoy")
    assert runner.runs == []
    host.port_probe = lambda: True
    try:
        await host.start("hypercorn")
        await asyncio.sleep(0.05)
        assert not host.session.ready and health_calls == []
        with pytest.raises(Refusal, match="Stop the current"):
            await host.start("pyvoy")
    finally:
        await host.stop()
        await runner.close()


async def test_cancel_during_host_preflight_cannot_launch_late(tmp_path):
    runner = Runner(tmp_path)
    host = Host(tmp_path, runner, backend_probe=lambda *args: None, port_probe=lambda: True)
    starting = asyncio.create_task(host.start("pyvoy"))
    await asyncio.sleep(0)
    await host.stop()
    with pytest.raises(Refusal, match="cancelled"):
        await starting
    assert runner.runs == []


async def test_host_overlap_requires_stop_before_prepare_and_allows_explicit_other_overlap(root, monkeypatch):
    monkeypatch.setattr("lessons_console.app.tools_summary", lambda root: "Fake tools")
    app = Console(root, emulator_detector=list)
    class Occupant:
        active = True
        session = None
        results: ClassVar = {}
        starting = False
        mutation_pending = False
        generation = 0
        async def stop(self):
            self.active = False
    app.host = Occupant()
    async with app.run_test(size=(130, 48)) as pilot:
        assert "android.selected" not in app.query_one("#build-task", Select)._legal_values
        await pilot.click("#run-build")
        async with asyncio.timeout(4):
            while not isinstance(app.screen, HostOverlap) or not app.screen.query("#overlap-cancel"):
                await pilot.pause(0.01)
            await pilot.pause()
        assert not app.screen.query("#overlap-alongside")
        assert await pilot.click("#overlap-cancel")
        app.query_one("#build-task", Select).value = "android.build"
        await pilot.pause()
        assert await pilot.click("#run-build")
        async with asyncio.timeout(4):
            while not isinstance(app.screen, HostOverlap) or not app.screen.query("#overlap-alongside"):
                await pilot.pause(0.01)
            await pilot.pause()
        assert await pilot.click("#overlap-cancel")
        assert not app.runner.runs
        app.host.active = False
        app.host.starting = True
        app.query_one("#build-task", Select).value = "prepare"
        await pilot.pause()
        assert await pilot.click("#run-build")
        async with asyncio.timeout(4):
            while not isinstance(app.screen, HostOverlap) or not app.screen.query("#overlap-cancel"):
                await pilot.pause(0.01)
            await pilot.pause()
        assert not app.screen.query("#overlap-alongside")
        assert await pilot.click("#overlap-cancel")
        app.host.starting = False
        app.host.mutation_pending = True
        queued = Run(BY_KEY["prepare"])
        app.runner.runs.append(queued)
        await pilot.click("#--content-tab-deploy")
        async with asyncio.timeout(4):
            while app.query_one(TabbedContent).active != "deploy" or not app.query_one("#host-start").region.width:
                await pilot.pause(0.01)
            await pilot.pause()
        assert await pilot.click("#host-start")
        async with asyncio.timeout(4):
            while not isinstance(app.screen, HostOverlap) or not app.screen.query("#overlap-cancel"):
                await pilot.pause(0.01)
            await pilot.pause()
        assert not app.screen.query("#overlap-alongside")
        assert await pilot.click("#overlap-cancel")
        queued.finished.set()
        app.runner.runs.remove(queued)


async def test_explicit_signing_presence_is_cached_for_session(root, monkeypatch):
    monkeypatch.setattr("lessons_console.app.tools_summary", lambda root: "Fake tools")
    monkeypatch.setattr("lessons_console.app.disabled_reason", lambda task, root: None)
    class FakeRunner(Runner):
        async def _execute(self, run):
            run.result = {"status": "configured", "missing": ""}
            run.state = "passed"
            run.finished.set()
            self.changed()
    runner = FakeRunner(root)
    app = Console(root, runner, emulator_detector=list)
    async with app.run_test(size=(130, 48)) as pilot:
        assert await pilot.click("#signing-status-request")
        async with asyncio.timeout(4):
            while app._signing_cache is None:
                await pilot.pause(0.01)
        assert await pilot.click("#signing-status-request")
        await pilot.pause()
        assert len(runner.runs) == 1 and app._signing_cache["status"] == "configured"


async def test_host_exclusion_covers_queued_mutators_and_rechecks_launch(tmp_path):
    resolved = []
    def fake(task, root):
        resolved.append(task.key)
        return [sys.executable, "-c", "print('fake-host-only')"], root, dict(os.environ)
    runner = Runner(tmp_path, resolver=fake)
    probes = []
    host = Host(tmp_path, runner, backend_probe=lambda *args: probes.append(True),
                port_probe=lambda: True, listener_probe=lambda run: False, health_probe=lambda: False)
    try:
        for key in ("prepare", "host.prepare", "contract.generate"):
            queued = Run(BY_KEY[key])
            runner.runs.append(queued)
            try:
                with pytest.raises(Refusal, match="preparation or generation"):
                    await host.start("pyvoy")
                assert probes == []
            finally:
                queued.finished.set()
                runner.runs.remove(queued)
        current = await host.start("pyvoy")
        # Insert work after admission but before the worker can launch its process.
        queued = Run(BY_KEY["prepare"])
        runner.runs.append(queued)
        await asyncio.wait_for(current.run.finished.wait(), 3)
        assert current.run.state == "failed" and resolved == []
        queued.finished.set()
        runner.runs.remove(queued)
    finally:
        for run in runner.runs:
            if run.worker is None:
                run.finished.set()
        await host.stop()
        await runner.close()


async def test_host_starting_preflight_excludes_mutators_until_stopped(tmp_path):
    entered, released = threading.Event(), threading.Event()
    def probe(*args):
        entered.set()
        released.wait(1)
    runner = Runner(tmp_path, resolver=lambda task, root: ([sys.executable, "-c", "print('fake-only')"], root, dict(os.environ)))
    host = Host(tmp_path, runner, backend_probe=probe, port_probe=lambda: True,
                listener_probe=lambda run: False, health_probe=lambda: False)
    starting = asyncio.create_task(host.start("pyvoy"))
    try:
        async with asyncio.timeout(2):
            while not entered.is_set():
                await asyncio.sleep(0)
        for key in ("prepare", "host.prepare", "contract.generate"):
            with pytest.raises(Refusal, match="Stop the Host"):
                runner.submit(BY_KEY[key])
        stopping = asyncio.create_task(host.stop())
        await asyncio.sleep(0)
        assert not stopping.done()
        released.set()
        await stopping
        with pytest.raises(Refusal, match="cancelled"):
            await starting
        assert runner.runs == []
    finally:
        host.generation += 1
        released.set()
        await asyncio.gather(starting, return_exceptions=True)
        await host.stop()
        await runner.close()
