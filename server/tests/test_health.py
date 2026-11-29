"""The self-check the tick runs after its digests and sweeps, before the diary
keep-alive: four checks, their states, and the alert rule.

The outside world is faked at its three seams: the proxy's client
(``health._proxy_client``), GitHub's (``health._github_client``) and Vercel's
own environment variables. Nothing here reaches the network, and nothing here
sends a message: ``run`` is handed a sender that records what it was given.

What the owner would notice first is pinned hardest: one message on a change,
none per tick, a reminder every six hours, nothing at all for ``unknown``, and
a Telegram that refuses never failing the run.
"""

from __future__ import annotations

import asyncio
from collections.abc import AsyncIterator, Callable
from datetime import UTC, datetime, timedelta
from typing import Any

import httpx
import pytest
from sqlalchemy import select, update
from sqlalchemy import text as sa_text

from app.config import Deployment, Settings, deployment
from app.crypto import seal
from app.db import EXPECTED_REVISION
from app.models import DiarySession, HealthCheck
from app.providers.diary.http import USER_AGENT
from app.providers.netschool import regions
from app.security import hash_token, new_token
from app.services import health
from app.services.health import FAILING, OK, UNKNOWN, Previous, Result, Step, decide

OWNER = 1000  # OWNER_IDS in conftest
PROXY = "http://user:hunter2@proxy.example:3128"
COMMIT = "a" * 40
MAIN = "b" * 40
T0 = datetime(2026, 10, 6, 12, 0)


def _now() -> datetime:
    return datetime.now(UTC).replace(tzinfo=None)


@pytest.fixture(autouse=True)
def forget_main_s_head(monkeypatch):
    """The ETag cache is the process's; each test starts without one."""
    monkeypatch.setattr(health, "_main_head", None)


class Sent:
    """A sender that records each batch and answers as it is told to."""

    def __init__(self, answer: str = "delivered") -> None:
        self.batches: list[list[tuple[int, str]]] = []
        self.answer = answer

    async def __call__(self, messages):
        self.batches.append(list(messages))
        if self.answer == "raises":
            raise RuntimeError("Telegram is down")
        return [self.answer == "delivered"] * len(messages)

    @property
    def texts(self) -> list[str]:
        return [text for batch in self.batches for _, text in batch]


async def _rows(session) -> dict[str, HealthCheck]:
    session.expire_all()
    return {row.name: row for row in await session.scalars(select(HealthCheck))}


@pytest.fixture
async def stamped(session) -> AsyncIterator[Callable[[str], Any]]:
    """Put an ``alembic_version`` in the test database, and take it away
    after: the autouse ``drop_all`` does not know alembic's table."""

    async def stamp(revision: str) -> None:
        await session.execute(sa_text("DROP TABLE IF EXISTS alembic_version"))
        await session.execute(
            sa_text("CREATE TABLE alembic_version (version_num VARCHAR(32) NOT NULL)")
        )
        await session.execute(
            sa_text("INSERT INTO alembic_version (version_num) VALUES (:v)"), {"v": revision}
        )
        await session.commit()

    yield stamp
    await session.execute(sa_text("DROP TABLE IF EXISTS alembic_version"))
    await session.commit()


def _fake_proxy(monkeypatch, handler) -> list[str]:
    """Answer the proxy check with ``handler``; returns the proxies it was built with."""
    built: list[str] = []

    def client(proxy: str, timeout: float) -> httpx.AsyncClient:
        built.append(proxy)
        return httpx.AsyncClient(transport=httpx.MockTransport(handler), timeout=timeout)

    monkeypatch.setattr(health, "_proxy_client", client)
    return built


def _fake_github(monkeypatch, handler) -> list[httpx.Request]:
    """Answer GitHub with ``handler``; returns the requests it was asked."""
    asked: list[httpx.Request] = []

    async def recording(request: httpx.Request) -> httpx.Response:
        asked.append(request)
        answer = handler(request)
        return await answer if asyncio.iscoroutine(answer) else answer

    def client(timeout: float) -> httpx.AsyncClient:
        return httpx.AsyncClient(
            base_url=health.GITHUB_API, transport=httpx.MockTransport(recording), timeout=timeout
        )

    monkeypatch.setattr(health, "_github_client", client)
    return asked


def _fake_routes(monkeypatch, handler) -> list[tuple[str | None, httpx.Request]]:
    """Answer every region's probe with ``handler(proxy, request)``; returns each
    probe's proxy and request."""
    asked: list[tuple[str | None, httpx.Request]] = []

    def client(proxy: str | None, timeout: float) -> httpx.AsyncClient:
        async def recording(request: httpx.Request) -> httpx.Response:
            asked.append((proxy, request))
            answer = handler(proxy, request)
            return await answer if asyncio.iscoroutine(answer) else answer

        return httpx.AsyncClient(transport=httpx.MockTransport(recording), timeout=timeout)

    monkeypatch.setattr(health, "_route_client", client)
    return asked


def _live(region: str | None, provider: str = "netschool", **over) -> DiarySession:
    return DiarySession(
        token_hash=hash_token(new_token()),
        upstream_token=seal("{}"),
        login="parent@example.com",
        provider=provider,
        region=region,
        **over,
    )


def _commit(sha: str, moved_at: datetime, etag: str = 'W/"one"') -> httpx.Response:
    return httpx.Response(
        200,
        json={"sha": sha, "commit": {"committer": {"date": f"{moved_at:%Y-%m-%dT%H:%M:%S}Z"}}},
        headers={"etag": etag},
    )


@pytest.fixture
def production(monkeypatch) -> Settings:
    """A production deployment on Vercel, as the platform describes it."""
    monkeypatch.setenv("VERCEL_ENV", "production")
    monkeypatch.setenv("VERCEL_GIT_COMMIT_SHA", COMMIT)
    monkeypatch.setenv("VERCEL_GIT_REPO_OWNER", "lumenpearson")
    monkeypatch.setenv("VERCEL_GIT_REPO_SLUG", "lessons")
    return Settings(VERCEL="1")


# --------------------------------------------------------------------------
# The rule
# --------------------------------------------------------------------------


def test_a_check_that_starts_failing_is_told_once():
    first = decide(None, Result(FAILING, "x"), T0)
    assert (first.status, first.since, first.alert) == (FAILING, T0, "down")

    after_ok = decide(Previous(OK, T0 - timedelta(days=2), None), Result(FAILING), T0)
    assert (after_ok.since, after_ok.alert) == (T0, "down")


def test_a_failure_is_not_told_again_on_every_tick():
    told = Previous(FAILING, T0, T0)
    later = decide(told, Result(FAILING), T0 + timedelta(minutes=5))
    assert (later.status, later.since, later.alert) == (FAILING, T0, None)


def test_a_failure_six_hours_after_the_last_alert_is_told_again():
    told = Previous(FAILING, T0, T0)
    almost = decide(told, Result(FAILING), T0 + timedelta(hours=6) - timedelta(seconds=1))
    assert almost.alert is None

    again = decide(told, Result(FAILING), T0 + timedelta(hours=6))
    assert (again.alert, again.lasted, again.since) == ("reminder", timedelta(hours=6), T0)


def test_a_recovery_is_told_once_with_how_long_it_lasted():
    back = decide(Previous(FAILING, T0, T0), Result(OK), T0 + timedelta(minutes=40))
    assert (back.status, back.since, back.alert, back.lasted) == (
        OK, T0 + timedelta(minutes=40), "up", timedelta(minutes=40),
    )

    settled = decide(Previous(OK, back.since, None), Result(OK), T0 + timedelta(hours=1))
    assert (settled.since, settled.alert) == (back.since, None)


def test_unknown_never_alerts_and_moves_no_period():
    assert decide(None, Result(UNKNOWN), T0).alert is None
    for previous in (Previous(OK, T0, None), Previous(FAILING, T0, T0)):
        step = decide(previous, Result(UNKNOWN), T0 + timedelta(hours=7))
        assert (step.status, step.since, step.alert) == (UNKNOWN, T0, None)


def test_a_failure_that_went_unknown_is_reported_whole_when_it_comes_back():
    """GitHub stopped answering in the middle of a late deploy, then the
    deploy landed: the «up» says how long the whole failure lasted."""
    went_unknown = Previous(UNKNOWN, T0, T0)
    back = decide(went_unknown, Result(OK), T0 + timedelta(hours=2))
    assert (back.alert, back.lasted) == ("up", timedelta(hours=2))


def test_a_failure_that_went_unknown_and_failed_again_is_not_told_twice():
    went_unknown = Previous(UNKNOWN, T0, T0)
    again = decide(went_unknown, Result(FAILING), T0 + timedelta(minutes=10))
    assert (again.status, again.since, again.alert) == (FAILING, T0, None)


def test_a_failure_the_owner_never_heard_of_is_told_next_tick_and_has_no_recovery():
    """Its alert did not get through, so the claim was given back: the next
    tick tells it, and a recovery before then says nothing at all."""
    unheard = Previous(FAILING, T0, None)
    assert decide(unheard, Result(FAILING), T0 + timedelta(minutes=5)).alert == "down"
    assert decide(unheard, Result(OK), T0 + timedelta(minutes=5)).alert is None


def test_the_messages_are_the_design_s_and_escape_the_reason():
    up = Step(OK, T0, "up", timedelta(minutes=40))
    assert health.message("diary_proxy", up, "") == (
        "🟢 Прокси дневника снова работает, простой 40 мин"
    )

    down = Step(FAILING, T0, "down")
    assert health.message("diary_proxy", down, "no answer: <ProxyError> & co") == (
        "🔴 Прокси дневника не отвечает\n"
        "<code>no answer: &lt;ProxyError&gt; &amp; co</code>"
    )

    reminder = Step(FAILING, T0, "reminder", timedelta(hours=6))
    assert health.message("deploy", reminder, "") == (
        "🔴 Продакшен не на последнем коммите основной ветки — уже 6 ч"
    )
    assert health.message("schema", Step(OK, T0), "at 0019") == ""
    assert set(health.WORDS) == set(health.CHECKS)


# --------------------------------------------------------------------------
# The checks
# --------------------------------------------------------------------------


async def test_the_schema_check_reads_the_revision_warmup_reads(session, stamped):
    unknown = await health.check_schema(session)
    assert unknown.status == UNKNOWN

    await stamped(EXPECTED_REVISION)
    assert (await health.check_schema(session)).status == OK

    await stamped("0001")
    failing = await health.check_schema(session)
    assert failing.status == FAILING
    assert "0001" in failing.reason and EXPECTED_REVISION in failing.reason


async def test_a_database_ahead_of_the_code_reads_ok_as_warmup_does(session, stamped):
    """#360: every additive revision is applied before the merge that needs
    it (``CLAUDE.md``, "Run the migration BEFORE the merge"), so the database
    sits briefly *ahead* of the running code on almost every migration. That
    window is the documented procedure working, not an outage - exactly what
    ``api/public.py:_drift_detail`` already tells ``/api/v1/warmup``'s reader
    - so the tick must not alert on it either. *Behind* stays the outage it
    always was."""
    ahead = f"{int(EXPECTED_REVISION) + 1:04d}"
    await stamped(ahead)
    result = await health.check_schema(session)
    assert result.status == OK
    assert result.reason == (
        f"database at {ahead}, ahead of code at {EXPECTED_REVISION}: migrated before its merge"
    )

    await stamped("0001")
    behind = await health.check_schema(session)
    assert behind.status == FAILING
    assert behind.reason == f"database at 0001, code at {EXPECTED_REVISION}"

    await stamped(EXPECTED_REVISION)
    equal = await health.check_schema(session)
    assert equal.status == OK
    assert equal.reason == f"at {EXPECTED_REVISION}"


def test_the_v2_check_is_the_mount_s_own_record():
    assert health.check_v2(True).status == OK
    assert health.check_v2(False).status == FAILING


async def test_the_proxy_check_takes_any_answer_and_times_it(monkeypatch):
    seen: list[httpx.Request] = []

    def answer(request: httpx.Request) -> httpx.Response:
        seen.append(request)
        return httpx.Response(405)

    built = _fake_proxy(monkeypatch, answer)
    result = await health.check_diary_proxy(Settings(DIARY_PROXY_URL=PROXY))

    assert (result.status, result.reason) == (OK, "HTTP 405")
    assert result.round_trip_ms is not None and result.round_trip_ms >= 0
    assert built == [PROXY]
    assert [(r.method, str(r.url)) for r in seen] == [("HEAD", "https://dnevnik2.petersburgedu.ru/")]


async def test_a_proxy_that_does_not_answer_is_failing_and_its_password_is_never_said(
    monkeypatch,
):
    def refuse(request: httpx.Request) -> httpx.Response:
        raise httpx.ProxyError(f"407 Proxy Authentication Required from {PROXY}")

    _fake_proxy(monkeypatch, refuse)
    result = await health.check_diary_proxy(Settings(DIARY_PROXY_URL=PROXY))

    assert result.status == FAILING
    assert result.reason == "no answer through the proxy: ProxyError"
    assert "hunter2" not in result.reason


async def test_a_proxy_slower_than_its_budget_is_failing(monkeypatch):
    async def stall(request: httpx.Request) -> httpx.Response:
        await asyncio.sleep(5)
        return httpx.Response(200)

    _fake_proxy(monkeypatch, stall)
    result = await health.check_diary_proxy(Settings(DIARY_PROXY_URL=PROXY), timeout=0.05)

    assert result.status == FAILING
    assert result.reason == "no answer through the proxy: TimeoutError"


async def test_without_a_usable_proxy_there_is_nothing_to_check(monkeypatch):
    built = _fake_proxy(monkeypatch, lambda request: httpx.Response(200))

    empty = await health.check_diary_proxy(Settings(DIARY_PROXY_URL=""))
    unusable = await health.check_diary_proxy(Settings(DIARY_PROXY_URL="ftp://user:x@host:21"))

    assert (empty.status, unusable.status) == (UNKNOWN, UNKNOWN)
    assert "x@host" not in unusable.reason
    assert built == []


async def test_the_deploy_check_is_ok_on_main_s_head(monkeypatch, production):
    _fake_github(monkeypatch, lambda request: _commit(COMMIT, _now() - timedelta(days=1)))
    result = await health.check_deploy(production, _now())
    assert (result.status, result.reason) == (OK, f"running default branch head {COMMIT[:7]}")


async def test_a_deploy_inside_its_grace_is_ok_and_one_past_it_is_failing(monkeypatch, production):
    now = _now()
    _fake_github(monkeypatch, lambda request: _commit(MAIN, now - timedelta(minutes=5)))
    assert (await health.check_deploy(production, now)).status == OK

    health._main_head = None
    _fake_github(monkeypatch, lambda request: _commit(MAIN, now - timedelta(minutes=20)))
    late = await health.check_deploy(production, now)
    assert late.status == FAILING
    assert COMMIT[:7] in late.reason and MAIN[:7] in late.reason


async def test_the_deploy_check_is_unknown_off_production(monkeypatch, production):
    asked = _fake_github(monkeypatch, lambda request: _commit(COMMIT, _now()))

    off_vercel = await health.check_deploy(Settings(VERCEL=""), _now())
    monkeypatch.setenv("VERCEL_ENV", "preview")
    preview = await health.check_deploy(production, _now())
    monkeypatch.setenv("VERCEL_ENV", "production")
    monkeypatch.delenv("VERCEL_GIT_COMMIT_SHA")
    unexposed = await health.check_deploy(production, _now())

    assert [off_vercel.status, preview.status, unexposed.status] == [UNKNOWN] * 3
    assert asked == []


@pytest.mark.parametrize(
    "answer",
    [
        lambda request: httpx.Response(403, json={"message": "API rate limit exceeded"}),
        lambda request: httpx.Response(200, json={"message": "not a commit"}),
        lambda request: (_ for _ in ()).throw(httpx.ConnectError("no route")),
    ],
    ids=["rate-limited", "not-a-commit", "no-answer"],
)
async def test_a_github_that_refuses_or_does_not_answer_is_unknown_never_failing(
    monkeypatch, production, answer
):
    _fake_github(monkeypatch, answer)
    result = await health.check_deploy(production, _now())
    assert result.status == UNKNOWN


async def test_an_unchanged_main_is_asked_with_its_etag_and_answered_304(monkeypatch, production):
    moved = _now() - timedelta(days=1)

    def answer(request: httpx.Request) -> httpx.Response:
        if request.headers.get("if-none-match") == 'W/"one"':
            return httpx.Response(304)
        return _commit(COMMIT, moved)

    asked = _fake_github(monkeypatch, answer)
    first = await health.check_deploy(production, _now())
    second = await health.check_deploy(production, _now())

    assert (first.status, second.status) == (OK, OK)
    assert [r.headers.get("if-none-match") for r in asked] == [None, 'W/"one"']
    assert asked[0].url.path == "/repos/lumenpearson/lessons/commits/HEAD"


async def test_the_deploy_check_sends_a_bearer_token_when_one_is_set(monkeypatch, production):
    asked = _fake_github(monkeypatch, lambda request: _commit(COMMIT, _now() - timedelta(days=1)))
    token = "ghp_" + "x" * 36
    with_token = Settings(VERCEL="1", GITHUB_READ_TOKEN=token)

    await health.check_deploy(with_token, _now())
    assert asked[-1].headers.get("authorization") == f"Bearer {token}"

    health._main_head = None
    await health.check_deploy(production, _now())
    assert "authorization" not in asked[-1].headers


async def test_a_github_rate_limit_with_no_token_names_itself_and_never_leaks_one(
    monkeypatch, production
):
    _fake_github(
        monkeypatch,
        lambda request: httpx.Response(403, json={"message": "API rate limit exceeded"}),
    )
    anonymous = await health.check_deploy(production, _now())
    assert anonymous.status == UNKNOWN
    assert "(anonymous; set GITHUB_READ_TOKEN)" in anonymous.reason

    health._main_head = None
    secret = "ghp_" + "s" * 36
    with_token = Settings(VERCEL="1", GITHUB_READ_TOKEN=secret)
    authorized = await health.check_deploy(with_token, _now())
    assert "(anonymous; set GITHUB_READ_TOKEN)" not in authorized.reason
    assert secret not in authorized.reason
    assert secret not in anonymous.reason


@pytest.mark.parametrize("status", [401, 403])
async def test_an_expired_github_token_is_unknown_and_names_itself(monkeypatch, production, status):
    """A fine-grained token expires rather than falling back to anonymous
    access, so GitHub refuses the request that carried it with 401 or 403 -
    a different, fixable reason from the shared rate limit above, and the
    check stays ``unknown`` either way."""
    secret = "github_pat_" + "e" * 30
    with_token = Settings(VERCEL="1", GITHUB_READ_TOKEN=secret)
    _fake_github(
        monkeypatch, lambda request: httpx.Response(status, json={"message": "Bad credentials"})
    )

    refused = await health.check_deploy(with_token, _now())

    assert refused.status == UNKNOWN
    assert f"GitHub answered HTTP {status} (the token was refused)" in refused.reason
    assert "(anonymous; set GITHUB_READ_TOKEN)" not in refused.reason
    assert secret not in refused.reason


def test_the_deployment_is_what_vercel_says_and_nothing_else():
    said = deployment(
        {
            "VERCEL_ENV": "production",
            "VERCEL_GIT_COMMIT_SHA": f" {COMMIT}\n",
            "VERCEL_GIT_REPO_OWNER": "lumenpearson",
            "VERCEL_GIT_REPO_SLUG": "lessons",
            "VERCEL_REGION": "fra1",
        }
    )
    assert (said.environment, said.commit, said.repository, said.region) == (
        "production", COMMIT, "lumenpearson/lessons", "fra1",
    )
    assert deployment({"VERCEL_GIT_REPO_OWNER": "lumenpearson"}).repository == ""
    assert deployment({}) == Deployment(environment="", commit="", repository="", region="")


# --------------------------------------------------------------------------
# One run
# --------------------------------------------------------------------------


async def test_a_run_keeps_one_row_per_check_and_the_tick_before(session):
    sent = Sent()
    statuses = await health.run(session, Settings(), v2_mounted=True, send=sent)

    assert statuses == {"schema": UNKNOWN, "v2": OK, "diary_proxy": UNKNOWN, "deploy": UNKNOWN}
    first = await _rows(session)
    assert set(first) == set(health.CHECKS)
    assert all(row.previous_checked_at is None for row in first.values())
    checked = first["v2"].checked_at

    await health.run(session, Settings(), v2_mounted=True, send=sent)
    second = await _rows(session)
    assert second["v2"].previous_checked_at == checked
    assert second["v2"].since == first["v2"].since
    assert sent.batches == []


async def test_one_message_on_a_change_both_ways_and_none_per_tick(session):
    sent = Sent()
    for _ in range(3):
        await health.run(session, Settings(), v2_mounted=False, send=sent)
    assert sent.batches == [[(OWNER, "🔴 v2 не загрузился: /api/v2 и /api/rpc отвечают 503\n"
                                     "<code>not loaded: /api/v2 and /api/rpc answer 503</code>")]]

    await session.execute(
        update(HealthCheck)
        .where(HealthCheck.name == "v2")
        .values(since=_now() - timedelta(minutes=40))
    )
    await session.commit()
    for _ in range(2):
        await health.run(session, Settings(), v2_mounted=True, send=sent)

    assert sent.texts[1:] == ["🟢 v2 снова загружен, простой 40 мин"]
    assert (await _rows(session))["v2"].last_alert_at is None


async def test_a_check_still_failing_six_hours_on_is_told_again(session):
    sent = Sent()
    await health.run(session, Settings(), v2_mounted=False, send=sent)
    await session.execute(
        update(HealthCheck)
        .where(HealthCheck.name == "v2")
        .values(
            since=_now() - timedelta(hours=6, minutes=1),
            last_alert_at=_now() - timedelta(hours=6, minutes=1),
        )
    )
    await session.commit()

    await health.run(session, Settings(), v2_mounted=False, send=sent)
    await health.run(session, Settings(), v2_mounted=False, send=sent)

    assert len(sent.texts) == 2
    assert sent.texts[1].startswith(
        "🔴 v2 не загрузился: /api/v2 и /api/rpc отвечают 503 — уже 6 ч"
    )


@pytest.mark.parametrize("answer", ["raises", "refused"])
async def test_a_send_that_fails_fails_nothing_and_is_tried_again_next_tick(session, answer):
    failing = Sent(answer)
    statuses = await health.run(session, Settings(), v2_mounted=False, send=failing)

    assert statuses["v2"] == FAILING
    assert len(failing.batches) == 1
    assert (await _rows(session))["v2"].last_alert_at is None

    working = Sent()
    await health.run(session, Settings(), v2_mounted=False, send=working)
    assert len(working.batches) == 1
    assert (await _rows(session))["v2"].last_alert_at is not None


async def test_an_alert_one_of_two_owners_got_is_told_and_not_repeated(session):
    """One owner has blocked the bot: the other was told, which is what the
    alert is for, so the claim stands and the next tick says nothing."""

    class OneOfTwo(Sent):
        async def __call__(self, messages):
            self.batches.append(list(messages))
            return [True, False]

    sent = OneOfTwo()
    settings = Settings(OWNER_IDS="1000,1001")
    await health.run(session, settings, v2_mounted=False, send=sent)
    await health.run(session, settings, v2_mounted=False, send=sent)

    assert [[owner for owner, _ in batch] for batch in sent.batches] == [[1000, 1001]]
    assert (await _rows(session))["v2"].last_alert_at is not None


async def test_two_ticks_running_together_tell_the_owner_once(session):
    await health.run(session, Settings(), v2_mounted=True, send=Sent())
    now = _now()

    assert await health.claim_alert(session, "v2", None, now)
    assert not await health.claim_alert(session, "v2", None, now)
    assert await health.claim_alert(session, "v2", now, None)


async def test_with_no_owner_nothing_is_claimed_or_sent(session):
    sent = Sent()
    await health.run(session, Settings(OWNER_IDS=""), v2_mounted=False, send=sent)

    assert sent.batches == []
    assert (await _rows(session))["v2"].last_alert_at is None


async def test_a_tick_out_of_time_asks_nobody_and_says_so(monkeypatch, session, production):
    proxies = _fake_proxy(monkeypatch, lambda request: httpx.Response(200))
    asked = _fake_github(monkeypatch, lambda request: _commit(COMMIT, _now()))
    settings = Settings(VERCEL="1", DIARY_PROXY_URL=PROXY)
    long_ago = asyncio.get_running_loop().time() - 100

    statuses = await health.run(session, settings, v2_mounted=True, started=long_ago, send=Sent())

    assert (statuses["diary_proxy"], statuses["deploy"]) == (UNKNOWN, UNKNOWN)
    assert (proxies, asked) == ([], [])
    rows = await _rows(session)
    assert rows["deploy"].reason == "the tick ran out of time before this check"


async def test_a_proxy_that_times_out_with_its_full_budget_stays_failing(monkeypatch, session):
    """Through ``_within`` and ``run``, not a direct call: a check that gets
    its whole budget and still times out is a real failure, not an artifact
    of the tick's clamp (round 2 review, Minor). ``CHECK_TIMEOUT_SECONDS`` is
    patched down rather than the test waiting out the real five seconds, the
    same way the existing direct-call test patches ``timeout=0.05``."""
    monkeypatch.setattr(health, "CHECK_TIMEOUT_SECONDS", 0.05)

    async def stall(request: httpx.Request) -> httpx.Response:
        await asyncio.sleep(5)
        return httpx.Response(200)

    _fake_proxy(monkeypatch, stall)
    settings = Settings(DIARY_PROXY_URL=PROXY)

    statuses = await health.run(session, settings, v2_mounted=True, send=Sent())

    assert statuses["diary_proxy"] == FAILING
    row = (await _rows(session))["diary_proxy"]
    assert row.status == FAILING
    assert row.reason == "no answer through the proxy: TimeoutError"


async def test_a_proxy_that_times_out_in_a_clamped_budget_is_unknown_not_failing(
    monkeypatch, session
):
    """A tick that has little of its own budget left must not read a merely
    slow proxy as actually down (review finding A, Ruling 3)."""

    async def stall(request: httpx.Request) -> httpx.Response:
        await asyncio.sleep(5)
        return httpx.Response(200)

    _fake_proxy(monkeypatch, stall)
    loop = asyncio.get_running_loop()
    # Well under CHECK_TIMEOUT_SECONDS of the checks' own window is left.
    started = loop.time() - (health.HEALTH_HARD_STOP_SECONDS - health.SEND_RESERVE_SECONDS - 0.3)
    settings = Settings(DIARY_PROXY_URL=PROXY)

    statuses = await health.run(session, settings, v2_mounted=True, started=started, send=Sent())

    assert statuses["diary_proxy"] == UNKNOWN
    row = (await _rows(session))["diary_proxy"]
    assert row.status == UNKNOWN
    assert row.reason.startswith("the tick left this check only ")
    assert row.reason.endswith(" s")
    left = float(row.reason.removeprefix("the tick left this check only ").removesuffix(" s"))
    assert 0 < left < health.CHECK_TIMEOUT_SECONDS


async def test_a_send_still_reaches_the_owner_when_only_the_sends_reserve_is_left(session):
    """The checks' window (``HEALTH_HARD_STOP_SECONDS - SEND_RESERVE_SECONDS``)
    can be spent while the sends' own bound is not: the alert must still go
    out inside that reserve (review finding A, Ruling 2)."""
    await health.run(session, Settings(), v2_mounted=False, send=Sent())
    old_alert_at = _now() - timedelta(hours=6, minutes=1)
    await session.execute(
        update(HealthCheck)
        .where(HealthCheck.name == "v2")
        .values(since=old_alert_at, last_alert_at=old_alert_at)
    )
    await session.commit()

    sent = Sent()
    loop = asyncio.get_running_loop()
    # The checks' deadline has already passed; the sends' deadline (24 s
    # further on) has not.
    started = loop.time() - 24

    statuses = await health.run(session, Settings(), v2_mounted=False, started=started, send=sent)

    assert statuses["v2"] == FAILING
    assert sent.batches, "the reminder should still have gone out inside the reserve"
    assert sent.texts[0].startswith("🔴 v2 не загрузился")
    row = (await _rows(session))["v2"]
    assert row.last_alert_at is not None
    assert row.last_alert_at != old_alert_at


async def test_an_alert_with_no_time_left_at_all_is_neither_claimed_nor_sent(session):
    sent = Sent()
    long_ago = asyncio.get_running_loop().time() - 100

    statuses = await health.run(session, Settings(), v2_mounted=False, started=long_ago, send=sent)

    assert statuses["v2"] == FAILING
    assert sent.batches == []
    assert (await _rows(session))["v2"].last_alert_at is None


async def test_an_up_with_no_time_left_clears_the_claim_and_tells_nothing(session):
    """The no-time path used to leave ``last_alert_at`` exactly as it was on
    an «up»: the row already read ``ok``, so the next tick that *did* have
    time computed "how long it was down" from this tick's ``since`` instead
    of the real outage - a forty-minute failure reported as the few minutes
    since. Clearing the claim here, the same compare-and-set the normal path
    uses, means a later tick starts clean rather than re-announcing a
    recovery whose claim was never settled."""
    await health.run(session, Settings(), v2_mounted=False, send=Sent())
    assert (await _rows(session))["v2"].last_alert_at is not None

    recovered = Sent()
    long_ago = asyncio.get_running_loop().time() - 100
    statuses = await health.run(
        session, Settings(), v2_mounted=True, started=long_ago, send=recovered
    )

    assert statuses["v2"] == OK
    assert recovered.batches == []
    row = (await _rows(session))["v2"]
    assert row.status == OK
    assert row.last_alert_at is None

    next_tick = Sent()
    again = await health.run(session, Settings(), v2_mounted=True, send=next_tick)
    assert again["v2"] == OK
    assert next_tick.batches == []


async def test_a_reminder_whose_send_reaches_nobody_gives_its_claim_back(session):
    await health.run(session, Settings(), v2_mounted=False, send=Sent())
    old_alert_at = _now() - timedelta(hours=6, minutes=1)
    await session.execute(
        update(HealthCheck)
        .where(HealthCheck.name == "v2")
        .values(since=old_alert_at, last_alert_at=old_alert_at)
    )
    await session.commit()

    failing = Sent("refused")
    await health.run(session, Settings(), v2_mounted=False, send=failing)

    assert len(failing.batches) == 1
    assert (await _rows(session))["v2"].last_alert_at == old_alert_at


async def test_an_up_whose_send_reaches_nobody_is_not_given_back(session):
    await health.run(session, Settings(), v2_mounted=False, send=Sent())
    await session.execute(
        update(HealthCheck)
        .where(HealthCheck.name == "v2")
        .values(since=_now() - timedelta(minutes=40))
    )
    await session.commit()

    failing = Sent("refused")
    await health.run(session, Settings(), v2_mounted=True, send=failing)

    assert len(failing.batches) == 1
    assert (await _rows(session))["v2"].last_alert_at is None


async def test_a_check_that_raises_is_unknown_and_the_run_goes_on(monkeypatch, session):
    async def broken(*args, **kwargs):
        raise RuntimeError("a bug")

    monkeypatch.setattr(health, "check_schema", broken)
    monkeypatch.setattr(health, "check_diary_proxy", broken)

    statuses = await health.run(session, Settings(), v2_mounted=True, send=Sent())

    assert statuses == {"schema": UNKNOWN, "v2": OK, "diary_proxy": UNKNOWN, "deploy": UNKNOWN}
    rows = await _rows(session)
    assert rows["schema"].reason == "the check raised RuntimeError"
    assert rows["diary_proxy"].reason == "the check raised RuntimeError"


# --------------------------------------------------------------------------
# A region's own route (#406)
# --------------------------------------------------------------------------


@pytest.mark.parametrize(("key", "proxied"), [("zabaikalsky", True), ("amur", False)])
async def test_a_region_is_probed_by_its_own_route(monkeypatch, key, proxied):
    asked = _fake_routes(monkeypatch, lambda proxy, request: httpx.Response(200, json={}))
    result = await health.check_diary_region(regions.get(key), Settings(DIARY_PROXY_URL=PROXY))
    way = "through the proxy" if proxied else "directly"
    assert (result.status, result.reason) == (OK, f"HTTP 200 {way}")
    ((proxy, request),) = asked
    assert proxy == (PROXY if proxied else None)
    assert str(request.url) == f"{regions.get(key).origin}/webapi/logindata"
    # What a family's call looks like, so a WAF that refuses httpx's own user
    # agent cannot read as the route failing.
    assert request.headers["user-agent"] == USER_AGENT
    assert request.headers["x-requested-with"] == "XMLHttpRequest"


@pytest.mark.parametrize(
    "refusal",
    [
        httpx.Response(403, text="Request forbidden"),
        httpx.Response(
            200, text="<p>Доступ к сайту ограничен</p>", headers={"content-type": "text/html"}
        ),
    ],
    ids=["403", "waf-page"],
)
async def test_a_region_that_refuses_this_address_is_failing(monkeypatch, refusal):
    _fake_routes(monkeypatch, lambda proxy, request: refusal)
    result = await health.check_diary_region(regions.get("amur"), Settings(DIARY_PROXY_URL=PROXY))
    assert result.status == FAILING
    assert result.reason == f"refused directly: HTTP {refusal.status_code}"
    assert result.hint == health.HINT_DIRECT


async def test_a_refused_region_tunnel_tells_the_owner_to_check_the_proxy(session, monkeypatch):
    session.add(_live("zabaikalsky"))
    await session.commit()
    _fake_proxy(monkeypatch, lambda request: httpx.Response(200))

    def refuse(proxy, request):
        raise httpx.ProxyError(f"403 Forbidden from {PROXY}")

    asked = _fake_routes(monkeypatch, refuse)
    sent = Sent()
    statuses = await health.run(
        session, Settings(DIARY_PROXY_URL=PROXY), v2_mounted=True, send=sent
    )

    assert (statuses["diary_proxy"], statuses["diary_region:zabaikalsky"]) == (OK, FAILING)
    ((proxy, _),) = asked
    assert proxy == PROXY
    (alert,) = sent.texts
    assert "Проверьте правила доступа (ACL) и авторизацию на прокси" in alert
    assert "via_proxy" not in alert
    assert "<code>proxy refused the tunnel: ProxyError</code>" in alert
    reason = (await _rows(session))["diary_region:zabaikalsky"].reason
    assert reason == "proxy refused the tunnel: ProxyError"
    assert "hunter2" not in alert


async def test_a_region_slower_than_its_budget_is_failing_and_says_it_timed_out(monkeypatch):
    async def stall(proxy, request):
        await asyncio.sleep(5)
        return httpx.Response(200)

    _fake_routes(monkeypatch, stall)
    result = await health.check_diary_region(regions.get("amur"), Settings(), timeout=0.05)
    assert (result.status, result.timed_out) == (FAILING, True)
    assert result.reason == "no answer directly: TimeoutError"


async def test_the_regions_in_use_are_the_bound_and_the_signed_in_ones_the_list_serves(
    session, school_class
):
    school_class.diary_provider, school_class.diary_region = "netschool", "amur"
    session.add_all(
        [
            _live("zabaikalsky"),
            _live("tula"),  # takes no password
            _live("atlantis"),  # off the allow-list
            _live("komi", expired_at=_now()),
            _live(None, provider="petersburg"),
        ]
    )
    await session.commit()
    assert [region.key for region in await health.regions_in_use(session)] == [
        "amur",
        "zabaikalsky",
    ]


async def test_each_region_in_use_has_its_row_and_tells_the_owner_once(
    session, school_class, monkeypatch
):
    school_class.diary_provider, school_class.diary_region = "netschool", "amur"
    session.add(_live("zabaikalsky"))
    await session.commit()
    _fake_proxy(monkeypatch, lambda request: httpx.Response(200))
    _fake_routes(
        monkeypatch,
        lambda proxy, request: httpx.Response(403)
        if request.url.host == "region.obramur.ru"
        else httpx.Response(200, json={}),
    )
    sent = Sent()
    settings = Settings(DIARY_PROXY_URL=PROXY)

    first = await health.run(session, settings, v2_mounted=True, send=sent)
    second = await health.run(session, settings, v2_mounted=True, send=sent)

    assert (first["diary_region:amur"], first["diary_region:zabaikalsky"]) == (FAILING, OK)
    assert second == first
    assert sent.texts == [
        "🔴 «Сетевой город» · Амурская область: сервер региона недоступен\n"
        "Регион мог закрыть доступ с адреса сервера — проверьте его через прокси и, "
        "если отвечает, включите via_proxy в regions.py.\n"
        "<code>refused directly: HTTP 403</code>"
    ]


async def test_a_region_failing_through_the_proxy_says_what_to_do_and_its_recovery_does_not(
    session, monkeypatch
):
    """The owner's decision of 11 October 2026: «down» says what to do, by the
    route the failing probe took, between the first line and the reason; «up»
    says nothing of it."""
    session.add(_live("zabaikalsky"))
    await session.commit()
    _fake_proxy(monkeypatch, lambda request: httpx.Response(200))
    refusing = {"now": True}

    def answer(proxy, request):
        return httpx.Response(403) if refusing["now"] else httpx.Response(200, json={})

    _fake_routes(monkeypatch, answer)
    sent = Sent()
    settings = Settings(DIARY_PROXY_URL=PROXY)

    await health.run(session, settings, v2_mounted=True, send=sent)
    refusing["now"] = False
    await health.run(session, settings, v2_mounted=True, send=sent)

    down, up = sent.texts
    assert down.splitlines() == [
        "🔴 «Сетевой город» · Забайкальский край: сервер региона недоступен",
        "Регион мог закрыть доступ с адреса прокси — переведите его на прямой маршрут "
        "(via_proxy в regions.py).",
        "<code>refused through the proxy: HTTP 403</code>",
    ]
    assert up.startswith("🟢 «Сетевой город» · Забайкальский край: сервер региона снова доступен")
    assert "via_proxy" not in up


async def test_a_region_s_reminder_carries_the_route_s_hint_too(session, monkeypatch):
    """Ruling 15: «up» carries no hint, but «reminder» does — `health.py` reads
    the hint for `step.alert in ("down", "reminder")`, never for «down» alone.
    Narrowing that to «down» only would leave the owner with no reminder of
    what to do about a region still failing six hours on."""
    session.add(_live("zabaikalsky"))
    session.add(
        HealthCheck(
            name="diary_region:zabaikalsky",
            status=FAILING,
            reason="refused through the proxy: HTTP 403",
            since=T0,
            checked_at=T0,
            last_alert_at=T0,  # decide(): told, and now - told is days, past REMINDER_EVERY.
        )
    )
    await session.commit()
    _fake_proxy(monkeypatch, lambda request: httpx.Response(200))
    _fake_routes(monkeypatch, lambda proxy, request: httpx.Response(403))
    sent = Sent()
    settings = Settings(DIARY_PROXY_URL=PROXY)

    await health.run(session, settings, v2_mounted=True, send=sent)

    (text,) = sent.texts
    lines = text.splitlines()
    assert lines[0].startswith(
        "🔴 «Сетевой город» · Забайкальский край: сервер региона недоступен — уже"
    )
    assert lines[1] == health.HINT_PROXIED
    assert lines[-1] == "<code>refused through the proxy: HTTP 403</code>"


async def test_a_region_no_longer_in_use_loses_its_row(session, school_class, monkeypatch):
    school_class.diary_provider, school_class.diary_region = "netschool", "amur"
    await session.commit()
    await health.run(session, Settings(), v2_mounted=True, send=Sent())
    assert "diary_region:amur" in await _rows(session)

    school_class.diary_provider = school_class.diary_region = None
    await session.commit()
    await health.run(session, Settings(), v2_mounted=True, send=Sent())

    assert not any(name.startswith(health.REGION_CHECK) for name in await _rows(session))


async def test_with_the_proxy_down_its_regions_wait_rather_than_alert_one_by_one(
    session, monkeypatch
):
    session.add_all([_live("zabaikalsky"), _live("komi"), _live("amur")])
    await session.commit()

    def down(request):
        raise httpx.ProxyError("502 Bad Gateway")

    def through_a_dead_proxy(proxy, request):
        if proxy is not None:
            raise httpx.ProxyError("502 Bad Gateway")
        return httpx.Response(200, json={})

    _fake_proxy(monkeypatch, down)
    _fake_routes(monkeypatch, through_a_dead_proxy)
    sent = Sent()
    settings = Settings(DIARY_PROXY_URL=PROXY)

    statuses = await health.run(session, settings, v2_mounted=True, send=sent)

    assert statuses["diary_proxy"] == FAILING
    assert [statuses[f"diary_region:{key}"] for key in ("komi", "zabaikalsky", "amur")] == [
        UNKNOWN,
        UNKNOWN,
        OK,
    ]
    assert [text.splitlines()[0] for text in sent.texts] == ["🔴 Прокси дневника не отвечает"]


async def test_with_the_proxy_down_a_direct_region_s_own_refusal_still_alerts(
    session, monkeypatch
):
    """Ruling 11's downgrade is read from the region's own route
    (`proxy_for(...) is not None` in `health._results`), never from the
    proxy's own status alone: dropping that guard would read `amur`, which
    never takes the proxy, as unknown too, silencing a direct region that is
    genuinely refusing this address while the proxy happens to be down."""
    session.add_all([_live("zabaikalsky"), _live("komi"), _live("amur")])
    await session.commit()

    def down(request):
        raise httpx.ProxyError("502 Bad Gateway")

    def through_a_dead_proxy_amur_refuses(proxy, request):
        if proxy is not None:
            raise httpx.ProxyError("502 Bad Gateway")
        if request.url.host == "region.obramur.ru":
            return httpx.Response(403)
        return httpx.Response(200, json={})

    _fake_proxy(monkeypatch, down)
    _fake_routes(monkeypatch, through_a_dead_proxy_amur_refuses)
    sent = Sent()
    settings = Settings(DIARY_PROXY_URL=PROXY)

    statuses = await health.run(session, settings, v2_mounted=True, send=sent)

    assert statuses["diary_proxy"] == FAILING
    assert [statuses[f"diary_region:{key}"] for key in ("komi", "zabaikalsky", "amur")] == [
        UNKNOWN,
        UNKNOWN,
        FAILING,
    ]
    assert [text.splitlines()[0] for text in sent.texts] == [
        "🔴 Прокси дневника не отвечает",
        "🔴 «Сетевой город» · Амурская область: сервер региона недоступен",
    ]
    assert sent.texts[1].splitlines()[1] == health.HINT_DIRECT


@pytest.mark.parametrize("egress", ["direct", "relay"])
async def test_the_proxy_check_waits_when_the_egress_sends_nothing_through_it(
    monkeypatch, egress
):
    built = _fake_proxy(monkeypatch, lambda request: httpx.Response(200))
    result = await health.check_diary_proxy(Settings(DIARY_PROXY_URL=PROXY, DIARY_EGRESS=egress))
    assert (result.status, result.reason) == (
        UNKNOWN,
        f"DIARY_EGRESS is {egress}: no diary goes through the proxy",
    )
    assert built == []


async def test_a_failing_region_query_leaves_the_region_rows_alone(session, monkeypatch):
    session.add(
        HealthCheck(
            name="diary_region:amur", status=FAILING, reason="refused directly: HTTP 403",
            since=T0, checked_at=T0, last_alert_at=T0,
        )
    )
    await session.commit()

    async def broken(session):
        raise RuntimeError("a bug")

    monkeypatch.setattr(health, "regions_in_use", broken)
    statuses = await health.run(session, Settings(), v2_mounted=True, send=Sent())

    assert set(statuses) == set(health.CHECKS)
    row = (await _rows(session))["diary_region:amur"]
    assert (row.status, row.checked_at) == (FAILING, T0)


def test_every_region_s_row_name_fits_the_column():
    width = HealthCheck.__table__.c.name.type.length
    assert all(
        len(health.region_check(r.key)) <= width for r in regions.listed(password_only=False)
    )


async def test_every_region_in_use_is_probed_at_once_inside_the_checks_budget(
    session, monkeypatch
):
    """Ruling 12: at most 17 diary probes a tick — Petersburg through the proxy
    and the sixteen regions that take a password — all at once, so a tick in
    which every one hangs still ends at one probe's budget, shortened here."""
    served = regions.listed()
    assert len(served) == 16
    session.add_all(_live(region.key) for region in served)
    await session.commit()

    async def hang(*args):
        await asyncio.sleep(10)

    proxies = _fake_proxy(monkeypatch, hang)
    asked = _fake_routes(monkeypatch, hang)
    monkeypatch.setattr(health, "CHECK_TIMEOUT_SECONDS", 0.2)
    loop = asyncio.get_running_loop()
    began = loop.time()

    await health.run(session, Settings(DIARY_PROXY_URL=PROXY), v2_mounted=True, send=Sent())

    assert loop.time() - began < 2
    assert len(proxies) + len(asked) == 17
    assert sum(proxy is not None for proxy, _ in asked) == 11
