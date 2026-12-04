"""Bounded reads for responses from third-party HTTP services."""

from __future__ import annotations

import asyncio
import zlib
from typing import Any

import httpx

_WIRE_CHUNK_BYTES = 64 * 1024


class ResponseTooLarge(httpx.RequestError):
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
    """Send one request with a ``max_bytes`` wire and decoded body budget.

    HTTPX's phase timeouts restart whenever a peer makes progress. The outer
    timeout is therefore an absolute lifetime for headers and body together.
    Compressed responses use a decoder whose output allocation is limited by
    the remaining body budget.
    """
    if max_bytes < 1:
        raise ValueError("max_bytes must be positive")
    if deadline <= 0:
        raise ValueError("deadline must be positive")

    async with asyncio.timeout(deadline):
        request = client.build_request(method, url, **kwargs)
        request.headers["accept-encoding"] = "gzip, deflate"
        response = await client.send(request, stream=True, follow_redirects=False)
        try:
            if _declared_too_large(response.headers, max_bytes):
                raise ResponseTooLarge(
                    f"upstream response exceeds {max_bytes} bytes", request=request
                )

            body = await _read_body(response, max_bytes)
            headers = httpx.Headers(response.headers)
            # The replacement response already contains the decoded bytes.
            for name in ("content-encoding", "content-length", "transfer-encoding"):
                headers.pop(name, None)

            return httpx.Response(
                response.status_code,
                headers=headers,
                content=body,
                request=response.request,
                extensions=dict(response.extensions),
                history=response.history,
            )
        finally:
            await response.aclose()


async def _read_body(response: httpx.Response, max_bytes: int) -> bytes:
    request = response.request
    if request.method == "HEAD" or response.status_code in {204, 304}:
        return b""

    def too_large() -> ResponseTooLarge:
        return ResponseTooLarge(f"upstream response exceeds {max_bytes} bytes", request=request)

    if response.is_stream_consumed:
        # An injected transport can supply an already materialized response.
        if len(response.content) > max_bytes:
            raise too_large()
        return response.content

    encoding = response.headers.get("content-encoding", "").lower().strip()
    if encoding in ("gzip", "x-gzip"):
        decoder = zlib.decompressobj(zlib.MAX_WBITS | 16)
    elif encoding == "deflate":
        decoder = zlib.decompressobj()
    elif encoding in ("", "identity"):
        decoder = None
    else:
        raise httpx.DecodingError("Unsupported upstream content encoding", request=request)

    body = bytearray()
    wire_bytes = 0
    async for raw in response.aiter_raw(chunk_size=min(_WIRE_CHUNK_BYTES, max_bytes + 1)):
        first_chunk = wire_bytes == 0
        wire_bytes += len(raw)
        if wire_bytes > max_bytes:
            raise too_large()

        remaining = max_bytes - len(body)
        if decoder is not None:
            try:
                try:
                    chunk = decoder.decompress(raw, remaining + 1)
                except zlib.error:
                    if encoding != "deflate" or not first_chunk:
                        raise
                    # Some providers use raw DEFLATE without a zlib wrapper.
                    decoder = zlib.decompressobj(-zlib.MAX_WBITS)
                    chunk = decoder.decompress(raw, remaining + 1)
            except zlib.error as error:
                raise httpx.DecodingError(
                    "Invalid upstream compressed response", request=request
                ) from error
        else:
            chunk = raw
        if len(chunk) > remaining:
            raise too_large()
        body.extend(chunk)

    if decoder is not None and (not decoder.eof or decoder.unused_data):
        raise httpx.DecodingError(
            "Incomplete or trailing upstream compressed data", request=request
        )
    return bytes(body)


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
