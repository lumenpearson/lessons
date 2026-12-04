"""Bound v1 request bodies before FastAPI parses them.

FastAPI resolves typed bodies before an endpoint runs, so a limit inside an
endpoint is too late: Starlette has already accumulated the complete body.
This middleware counts the ASGI receive stream instead.  ``Content-Length``
can refuse a declared oversized body without reading it, but is never trusted
for acceptance; streamed and falsely declared bodies cross the same counter.
"""

from __future__ import annotations

from fastapi import HTTPException
from starlette.responses import JSONResponse
from starlette.types import ASGIApp, Message, Receive, Scope, Send

# First-party v1 schemas peak at the 20,000-character timetable import.  Four
# MiB matches the established v2 transport ceiling and leaves ample room for
# JSON escaping and Telegram update metadata without leaving a v1 parser an
# attacker-controlled, unbounded allocation.
V1_DEFAULT_MAX_BODY = 4 * 1024 * 1024

# These anonymous routes accept only short credentials.  The largest valid
# shape is a Petersburg JWT capped at 4 KiB; 16 KiB also leaves room for JSON
# escaping while keeping pre-authentication allocations small.
DIARY_AUTH_MAX_BODY = 16 * 1024
DIARY_AUTH_PATHS = frozenset({"/api/v1/diary/login", "/api/v1/diary/session"})

BODY_TOO_LARGE_STATUS = 413
BODY_TOO_LARGE_DETAIL = "Request body is too large"


class _BodyTooLarge(HTTPException):
    def __init__(self) -> None:
        super().__init__(status_code=BODY_TOO_LARGE_STATUS, detail=BODY_TOO_LARGE_DETAIL)


def limit_for_path(path: str) -> int | None:
    """Return the v1 body ceiling for ``path``, or ``None`` outside v1."""
    if path in DIARY_AUTH_PATHS:
        return DIARY_AUTH_MAX_BODY
    if path == "/api/v1" or path.startswith("/api/v1/"):
        return V1_DEFAULT_MAX_BODY
    return None


def _declared_too_large(scope: Scope, limit: int) -> bool:
    """Whether any usable Content-Length already exceeds ``limit``.

    A missing, malformed, duplicated or dishonest header cannot bypass the
    streaming counter below.  This check is only an early refusal.
    """
    for name, value in scope.get("headers", []):
        if name.lower() != b"content-length":
            continue
        try:
            if int(value) > limit:
                return True
        except ValueError:
            continue
    return False


async def _too_large(scope: Scope, receive: Receive, send: Send) -> None:
    await JSONResponse(
        {"detail": BODY_TOO_LARGE_DETAIL}, status_code=BODY_TOO_LARGE_STATUS
    )(scope, receive, send)


class V1BodyLimitMiddleware:
    """Apply route-appropriate byte ceilings to every v1 request body."""

    def __init__(self, app: ASGIApp) -> None:
        self.app = app

    async def __call__(self, scope: Scope, receive: Receive, send: Send) -> None:
        if scope["type"] != "http":
            await self.app(scope, receive, send)
            return

        limit = limit_for_path(scope.get("path", ""))
        if limit is None:
            await self.app(scope, receive, send)
            return
        if _declared_too_large(scope, limit):
            await _too_large(scope, receive, send)
            return

        received = 0

        async def counted_receive() -> Message:
            nonlocal received
            message = await receive()
            if message["type"] == "http.request":
                received += len(message.get("body", b""))
                if received > limit:
                    # FastAPI deliberately lets HTTPException escape body
                    # parsing, so this becomes a 413 before the endpoint and
                    # its post-parse limiter can run.
                    raise _BodyTooLarge
            return message

        await self.app(scope, counted_receive, send)
