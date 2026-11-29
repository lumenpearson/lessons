"""Async SQLAlchemy engine, session factory and schema bootstrap."""

from __future__ import annotations

from collections.abc import AsyncIterator
from contextlib import asynccontextmanager
from typing import Any

from sqlalchemy import event
from sqlalchemy.ext.asyncio import AsyncSession, async_sessionmaker, create_async_engine
from sqlalchemy.orm import DeclarativeBase

from app.config import get_settings
from app.database_url import normalise_database_url


class Base(DeclarativeBase):
    pass


_settings = get_settings()

# A pasted provider URL is rewritten rather than rejected: see database_url.py
# for what libpq accepts and asyncpg does not.
_url, _connect_args = normalise_database_url(_settings.database_url)

# SQLite has one write lock per file, and a connection that finds it taken
# waits the driver's busy timeout — five seconds — and then raises «database is
# locked». Over aiosqlite a transaction keeps the lock across every await
# between its first write and its commit, so a hundred concurrent requests
# queue behind whichever ones the event loop gets to last: on a slow Windows
# checkout the burst test of the directory's limiter waited past five seconds
# about one run in two and failed on the lock rather than on the limit (#212).
# Thirty seconds is a wait, not a failure; Postgres, which production runs, has
# no such lock to wait on.
SQLITE_BUSY_TIMEOUT_SECONDS = 30.0
if _url.startswith("sqlite"):
    _connect_args = {"timeout": SQLITE_BUSY_TIMEOUT_SECONDS, **_connect_args}

engine = create_async_engine(
    _url,
    echo=False,
    future=True,
    connect_args=_connect_args,
    # Serverless instances come and go, and a pooler closes idle connections
    # from its side; without this the first query after an idle spell fails on
    # a socket the pool still believes is good.
    pool_pre_ping=True,
)
SessionLocal = async_sessionmaker(engine, expire_on_commit=False, class_=AsyncSession)


if engine.dialect.name == "sqlite":

    @event.listens_for(engine.sync_engine, "connect")
    def _sqlite_enforce_foreign_keys(dbapi_connection, connection_record) -> None:
        """SQLite ignores foreign keys unless asked, per connection.

        Every ``ondelete="CASCADE"`` in ``models.py`` is a no-op without this,
        so deleting a class left its timetable, bells and device tokens behind
        as orphans that nothing could reach or clean up. Postgres needs no
        equivalent.
        """
        cursor = dbapi_connection.cursor()
        try:
            cursor.execute("PRAGMA foreign_keys=ON")
        finally:
            cursor.close()

        # SQLite's built-in ``lower()`` folds ASCII and nothing else, so
        # «Алгебра» did not match «алгебра» in the bot's homework search -
        # on the development file only, because Postgres folds Cyrillic
        # properly and production is Postgres. A search that behaves one way
        # for the developer and another for the class is a search nobody can
        # reason about, so the builtin is replaced with Python's, which knows
        # the whole alphabet. SQLite allows overriding it; the cost is a
        # Python call per row, and the rows here are one class's homework.
        dbapi_connection.create_function("lower", 1, _unicode_lower)
        dbapi_connection.create_function("upper", 1, _unicode_upper)

    @event.listens_for(engine.sync_engine, "reset")
    def _sqlite_rollback_failed_commit(dbapi_connection, _connection_record, reset_state) -> None:
        """A refused COMMIT can leave a write open despite SQLAlchemy's reset (#378)."""
        if (
            reset_state.asyncio_safe
            and not reset_state.terminate_only
            and reset_state.transaction_was_reset
            and dbapi_connection.driver_connection.in_transaction
        ):
            dbapi_connection.rollback()

    @event.listens_for(engine.sync_engine, "savepoint")
    def _sqlite_savepoint_inside_a_transaction(conn, name) -> None:
        """Begin the transaction a savepoint assumes, when nothing has yet (#373).

        pysqlite, and aiosqlite over it, sends ``BEGIN`` before an INSERT, an
        UPDATE or a DELETE and before nothing else. A ``begin_nested()`` that
        was the session's first write therefore sent its ``SAVEPOINT`` with no
        transaction open, SQLite made the savepoint the transaction, and its
        ``RELEASE`` committed it: the write outlived the ``rollback()`` after
        it, and a route or a handler that dropped its own commit kept its
        write anyway, so no test could catch one that did. ``homework.upsert``,
        ``subjects._adopt``, ``terms.ensure``, ``reminders``,
        ``linking.issue_link_code`` and ``tasks.toggle_homework_done`` all
        write that way. On Postgres the release has never been a commit.

        Here, at the savepoint, and not at the session's first statement as
        SQLAlchemy's recipe for the driver begins it. Under that recipe a read
        keeps its lock until its transaction ends, and the bot reads in its
        middleware before every handler, whose FSM storage then commits the
        conversation on a connection of its own: with the rollback journal
        that commit waits on the read for the whole busy timeout and fails
        «database is locked», and with WAL it goes through and the handler's
        own write after it fails at once, its snapshot older than the commit.
        A test session that has read sees no later request's write either.
        Postgres at READ COMMITTED does none of that, and the driver's own
        reads, which hold nothing once answered, are the half of its handling
        that already agreed with it. ``tests/test_sqlite_transactions.py``
        holds both halves.

        A transaction begun here keeps its locks until it ends, even when the
        savepoint only read, which is new: before, a read held nothing once
        answered. The reminders tick builds its digests inside a savepoint
        that writes nothing, so it commits before the sweep it runs on a
        connection of its own (``api/cron.py``); and while a digest is being
        sent, a write from another connection to the same file can be refused
        «database is locked» at once, which on a developer's SQLite fails that
        tick and the next one catches up. Postgres takes no such lock.
        """
        if not conn.connection.driver_connection.in_transaction:
            conn.exec_driver_sql("BEGIN")


def _unicode_lower(value):
    """``None`` in, ``None`` out - SQL semantics, not Python's."""
    return value.lower() if isinstance(value, str) else value


def _unicode_upper(value):
    return value.upper() if isinstance(value, str) else value


async def init_db() -> None:
    """Create tables that do not exist yet.

    The schema is small and additive; if it ever needs destructive changes,
    introduce Alembic rather than extending this function.
    """
    # Both imports register mappers. The FSM table lives beside the storage
    # that uses it rather than in models.py, and importing only models here
    # meant a fresh Postgres bootstrapped by scripts.init_db had every table
    # but fsm_states - so the first multi-step conversation in the bot died
    # on "relation does not exist". The tests never saw it because collecting
    # test_fsm_storage.py imported the module before create_all ran.
    from app import fsm_storage, models  # noqa: F401

    async with engine.begin() as conn:
        await conn.run_sync(Base.metadata.create_all)


@asynccontextmanager
async def session_scope() -> AsyncIterator[AsyncSession]:
    """Transactional session for background/bot code."""
    async with SessionLocal() as session:
        try:
            yield session
            await session.commit()
        except Exception:
            await session.rollback()
            raise


def rows_affected(result: Any) -> int:
    """How many rows a DELETE or an UPDATE actually touched.

    Eleven places asked `result.rowcount or 0`, and every one of them was a
    sweep or a conditional write reporting what it had done. One name for it
    reads better than eleven copies of the same `or 0`.

    It also gives the cast a single home. `AsyncSession.execute` is typed as
    returning `Result[Any]`, which declares no `rowcount`; what comes back from
    a DML statement is a `CursorResult`, which does. That gap is SQLAlchemy's
    stubs, not ours - but it is the only thing standing between this project
    and a clean `attr-defined` check, and that check is worth having: it is
    what would have caught `Term.days`, the missing attribute that crashed
    «🗓 Четверти» on every press in production.

    `None` becomes 0: a driver is allowed not to report a count, and «не знаю»
    is closer to nought swept than to a crash in a cron tick.
    """
    return getattr(result, "rowcount", None) or 0


#: The Alembic revision this code needs the database to be at.
#:
#: Hardcoded rather than read from ``migrations/`` because that directory is
#: not in the serverless bundle — alembic is deliberately absent from
#: requirements.txt, since migrations are run from a workstation and never from
#: inside a request. A constant that has to be kept in step by hand would rot,
#: so ``tests/test_schema_version.py`` pins it to the real head and fails the
#: build if a new revision lands without updating it.
EXPECTED_REVISION = "0019"


async def current_revision(session: AsyncSession) -> str | None:
    """What revision the database actually reports, or ``None``.

    ``None`` means the question could not be answered — most often a local
    SQLite bootstrapped by ``create_all``, which never gets an
    ``alembic_version`` table. That is a normal state for development, so it is
    reported as «unknown» rather than treated as a fault.

    Swallowing the error is not enough on Postgres: a statement that raises
    leaves its transaction aborted, and every statement after it on the same
    session fails with ``InFailedSQLTransactionError`` no matter what it asks.
    So the session is rolled back before the answer is returned, and this
    function is safe to call anywhere rather than only last. It was only ever
    harmless because ``/api/v1/warmup`` happens to ask it last — a fact about
    that caller, which the next one will not know.
    """
    from sqlalchemy import text as sa_text

    try:
        result = await session.execute(sa_text("SELECT version_num FROM alembic_version"))
        row = result.first()
    except Exception:  # noqa: BLE001 - a missing table is an answer, not a crash
        await session.rollback()
        return None
    return str(row[0]) if row else None
