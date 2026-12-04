"""Uvicorn launchers never log request targets containing calendar feed bearers."""

from __future__ import annotations

import ast
import json
from pathlib import Path

SERVER = Path(__file__).resolve().parents[1]


def test_the_compose_server_disables_uvicorn_access_logs() -> None:
    dockerfile = (SERVER / "Dockerfile").read_text("utf-8")
    command = json.loads(
        next(
            line.removeprefix("CMD ")
            for line in dockerfile.splitlines()
            if line.startswith("CMD ")
        )
    )

    assert command[:4] == ["python", "-m", "uvicorn", "app.main:app"]
    assert "--no-access-log" in command


def test_the_module_launcher_disables_uvicorn_access_logs() -> None:
    tree = ast.parse((SERVER / "app" / "main.py").read_text("utf-8"))
    calls = [
        node
        for node in ast.walk(tree)
        if isinstance(node, ast.Call)
        and isinstance(node.func, ast.Attribute)
        and isinstance(node.func.value, ast.Name)
        and node.func.value.id == "uvicorn"
        and node.func.attr == "run"
    ]

    assert len(calls) == 1
    call = calls[0]
    assert ast.literal_eval(call.args[0]) == "app.main:app"
    keywords = {keyword.arg: keyword.value for keyword in call.keywords}
    assert ast.literal_eval(keywords["access_log"]) is False
    assert ast.unparse(keywords["host"]) == "settings.host"
    assert ast.unparse(keywords["port"]) == "settings.port"
