"""Bounded reads for responses from third-party HTTP services."""

from __future__ import annotations

import asyncio
from typing import Any

import httpx

_DECODED_CHUNK_BYTES = 64 * 1024


class ResponseTooLarge(httpx.HTTPError):
    """The upstream response exceeded the endpoint's decoded-byte budget."""


async def bounded_request(
    client: httpx.AsyncClient,
    method: str,
    url: httpx.URL | str,
    *,
    max_bytes: int,
    deadline: float,
    **kwargs: Any,
) -> httpx.Response:
    """Send one request and buffer no more than ``max_bytes`` decoded bytes.

    HTTPX's phase timeouts restart whenever a peer makes progress. The outer
    timeout is therefore an absolute lifetime for headers and body together.
    ``aiter_bytes`` applies Content-Encoding before yielding, so a compressed
    answer is charged for the bytes its JSON/text parser would retain.
    """
    if max_bytes < 1:
        raise ValueError("max_bytes must be positive")
    if deadline <= 0:
        raise ValueError("deadline must be positive")

    async with asyncio.timeout(deadline):
        request = client.build_request(method, url, **kwargs)
        response = await client.send(request, stream=True)
        try:
            if _declared_too_large(response.headers, max_bytes):
                raise ResponseTooLarge(
                    f"upstream response exceeds {max_bytes} bytes", request=request
                )

            body = bytearray()
            async for chunk in response.aiter_bytes(chunk_size=_DECODED_CHUNK_BYTES):
                if len(body) + len(chunk) > max_bytes:
                    raise ResponseTooLarge(
                        f"upstream response exceeds {max_bytes} bytes", request=request
                    )
                body.extend(chunk)

            return httpx.Response(
                response.status_code,
                headers=response.headers,
                content=bytes(body),
                request=response.request,
                extensions=dict(response.extensions),
                history=response.history,
            )
        finally:
            await response.aclose()


def _declared_too_large(headers: httpx.Headers, max_bytes: int) -> bool:
    """Use every parseable Content-Length value as an early refusal."""
    for value in headers.get_list("content-length"):
        for item in value.split(","):
            try:
                if int(item.strip()) > max_bytes:
                    return True
            except ValueError:
                # The streaming count remains authoritative when the peer's
                # declaration is malformed.
                continue
    return False
