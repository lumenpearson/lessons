import asyncio
import threading

import pytest

from lessons_console.deploy import Refusal
from lessons_console.host import Host, Session
from lessons_console.runner import Run
from lessons_console.tasks import BY_KEY


async def test_stopping_host_invalidates_a_pending_marker_ownership_probe(tmp_path):
    class RecordingRunner:
        def __init__(self):
            self.guards = []
            self.runs = []

        def submit(self, task):
            for guard in self.guards:
                guard(task)
            run = Run(task, state="passed")
            run.finished.set()
            self.runs.append(run)
            return run

    entered, release = threading.Event(), threading.Event()

    def probe(run):
        entered.set()
        assert release.wait(5)
        return True

    runner = RecordingRunner()
    host = Host(tmp_path, runner, listener_probe=probe)
    host_run = Run(BY_KEY["host.start"])
    host.session = Session("a" * 32, "pyvoy", host_run, ready=True)

    async def finish_on_cancel():
        await host_run.cancel.wait()
        host_run.finished.set()

    finishing = asyncio.create_task(finish_on_cancel())
    checking = asyncio.create_task(host.check())
    try:
        assert await asyncio.to_thread(entered.wait, 2)
        await asyncio.wait_for(host.stop(), 2)
        release.set()
        with pytest.raises(Refusal, match="cancelled"):
            await asyncio.wait_for(checking, 2)
        assert runner.runs == [] and host.check_run is None
    finally:
        release.set()
        host_run.cancel.set()
        await asyncio.gather(finishing, checking, return_exceptions=True)
