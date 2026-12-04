"""The byte and lifetime boundary shared by third-party HTTP clients."""

from __future__ import annotations

import asyncio
import gzip
import zlib
from collections.abc import AsyncIterator

import httpx
import pytest

from app import upstream_http
from app.upstream_http import ResponseTooLarge, bounded_request


class _ObservedStream(httpx.AsyncByteStream):
    def __init__(self, *chunks: bytes) -> None:
        self.chunks = chunks
        self.started = False
        self.closed = False

    async def __aiter__(self) -> AsyncIterator[bytes]:
        self.started = True
        for chunk in self.chunks:
            yield chunk

    async def aclose(self) -> None:
        self.closed = True


class _ProgressingStream(httpx.AsyncByteStream):
    def __init__(self) -> None:
        self.closed = False

    async def __aiter__(self) -> AsyncIterator[bytes]:
        while True:
            await asyncio.sleep(0)
            yield b"x"

    async def aclose(self) -> None:
        self.closed = True


@pytest.mark.parametrize(
    ("encoding", "window_bits"),
    [("gzip", zlib.MAX_WBITS | 16), ("deflate", zlib.MAX_WBITS), ("deflate", -zlib.MAX_WBITS)],
)
async def test_normal_compressed_response_is_decoded_once(
    encoding: str, window_bits: int, monkeypatch: pytest.MonkeyPatch
) -> None:
    monkeypatch.setattr(upstream_http, "_WIRE_CHUNK_BYTES", 8)
    document = b'{"school":"Example"}'
    compressor = zlib.compressobj(wbits=window_bits)
    compressed = compressor.compress(document) + compressor.flush()
    stream = _ObservedStream(compressed[:5], compressed[5:])

    def answer(request: httpx.Request) -> httpx.Response:
        return httpx.Response(
            200,
            headers={
                "content-encoding": encoding,
                "set-cookie": "session=rotated; Path=/",
            },
            stream=stream,
        )

    async with httpx.AsyncClient(transport=httpx.MockTransport(answer)) as client:
        response = await bounded_request(
            client, "GET", "https://upstream.test/", max_bytes=128, deadline=1
        )

    assert response.json() == {"school": "Example"}
    assert response.cookies.get("session") == "rotated"
    assert response.headers["content-length"] == str(len(document))
    assert "content-encoding" not in response.headers
    assert stream.closed is True


async def test_declared_oversize_is_refused_before_body_read() -> None:
    stream = _ObservedStream(b"small")

    def answer(request: httpx.Request) -> httpx.Response:
        return httpx.Response(200, headers={"content-length": "101"}, stream=stream)

    async with httpx.AsyncClient(transport=httpx.MockTransport(answer)) as client:
        with pytest.raises(ResponseTooLarge):
            await bounded_request(
                client, "GET", "https://upstream.test/", max_bytes=100, deadline=1
            )

    assert stream.started is False
    assert stream.closed is True


async def test_decoded_oversize_is_refused_after_decompression() -> None:
    decoded = b"a" * 101
    encoded = gzip.compress(decoded)
    stream = _ObservedStream(encoded)

    def answer(request: httpx.Request) -> httpx.Response:
        return httpx.Response(
            200,
            headers={"content-encoding": "gzip", "content-length": str(len(encoded))},
            stream=stream,
        )

    async with httpx.AsyncClient(transport=httpx.MockTransport(answer)) as client:
        with pytest.raises(ResponseTooLarge):
            await bounded_request(
                client, "GET", "https://upstream.test/", max_bytes=100, deadline=1
            )

    assert stream.closed is True


async def test_progressing_body_still_meets_absolute_deadline() -> None:
    stream = _ProgressingStream()

    def answer(request: httpx.Request) -> httpx.Response:
        return httpx.Response(200, stream=stream)

    async with httpx.AsyncClient(transport=httpx.MockTransport(answer)) as client:
        with pytest.raises(TimeoutError):
            await bounded_request(
                client,
                "GET",
                "https://upstream.test/",
                max_bytes=1024 * 1024,
                deadline=0.01,
            )

    assert stream.closed is True


async def test_bounded_response_preserves_normal_http_behavior() -> None:
    seen: list[httpx.Request] = []

    def answer(request: httpx.Request) -> httpx.Response:
        seen.append(request)
        return httpx.Response(
            200,
            json={"answer": "ok"},
            headers={"set-cookie": "session=rotated; Path=/"},
        )

    async with httpx.AsyncClient(transport=httpx.MockTransport(answer)) as client:
        response = await bounded_request(
            client,
            "POST",
            "https://upstream.test/read",
            json={"question": "ready"},
            max_bytes=1024,
            deadline=1,
        )

    assert response.json() == {"answer": "ok"}
    assert response.cookies.get("session") == "rotated"
    assert [(request.method, request.url.path) for request in seen] == [("POST", "/read")]
