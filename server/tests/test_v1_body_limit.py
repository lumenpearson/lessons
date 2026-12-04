"""The v1 body ceiling runs before FastAPI's typed-body parser."""

from __future__ import annotations

import json

import httpx
import pytest
from httpx import ASGITransport

from app.api.body_limit import (
    BODY_TOO_LARGE_DETAIL,
    DIARY_AUTH_MAX_BODY,
    DIARY_AUTH_PATHS,
    V1_DEFAULT_MAX_BODY,
)
from app.main import app


@pytest.fixture
async def client():
    transport = ASGITransport(app=app)
    async with httpx.AsyncClient(transport=transport, base_url="http://test") as ac:
        yield ac


@pytest.mark.parametrize("path", sorted(DIARY_AUTH_PATHS))
async def test_declared_oversized_diary_auth_body_is_refused(client, path):
    response = await client.post(
        path,
        content=b"x" * (DIARY_AUTH_MAX_BODY + 1),
        headers={"Content-Type": "application/json"},
    )

    assert response.status_code == 413
    assert response.json() == {"detail": BODY_TOO_LARGE_DETAIL}


@pytest.mark.parametrize("path", sorted(DIARY_AUTH_PATHS))
async def test_streamed_oversized_diary_auth_body_stops_at_the_ceiling(client, path):
    sent = 0
    chunk_size = 4 * 1024
    total = 4 * DIARY_AUTH_MAX_BODY

    async def flood():
        nonlocal sent
        for _ in range(total // chunk_size):
            sent += chunk_size
            yield b"x" * chunk_size

    response = await client.post(
        path,
        content=flood(),
        headers={"Content-Type": "application/json"},
    )

    assert response.status_code == 413
    assert response.json() == {"detail": BODY_TOO_LARGE_DETAIL}
    assert sent <= DIARY_AUTH_MAX_BODY + chunk_size
    assert sent < total


async def test_other_v1_routes_have_a_bounded_default(client):
    response = await client.post(
        "/api/v1/join",
        content=b"x" * (V1_DEFAULT_MAX_BODY + 1),
        headers={"Content-Type": "application/json"},
    )

    assert response.status_code == 413
    assert response.json() == {"detail": BODY_TOO_LARGE_DETAIL}


def test_a_maximum_timetable_import_fits_the_default_with_json_escaping():
    body = json.dumps({"text": "я" * 20_000, "replace": False}).encode()

    assert len(body) > DIARY_AUTH_MAX_BODY
    assert len(body) < V1_DEFAULT_MAX_BODY


def test_valid_maximum_diary_credentials_fit_the_narrower_ceiling():
    login = {
        "login": "😀" * 200,
        "password": "😀" * 200,
        "provider": "netschool",
        "region": "zabaikalsky",
        "school_id": 2_000_000_000,
    }
    petersburg = {
        "provider": "petersburg",
        "login": "😀" * 200,
        "credential": {"token": "a" * 2047 + "." + "a" * 2047 + "."},
    }
    netschool = {
        "provider": "netschool",
        "login": "😀" * 200,
        "region": "zabaikalsky",
        "school_id": 2_000_000_000,
        "credential": {
            "at": "a" * 512,
            "cookies": {"NSSESSIONID": "n" * 128, "ESRNSec": "e" * 2048},
            "ver": "v" * 32,
            "time_out": 2_147_483_647,
        },
    }

    bodies = (login, petersburg, netschool)
    assert all(len(json.dumps(body).encode()) < DIARY_AUTH_MAX_BODY for body in bodies)
