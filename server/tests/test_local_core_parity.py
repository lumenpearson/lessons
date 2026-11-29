"""The standalone JSON corpus also runs through the real database-backed resolver."""

from __future__ import annotations

import json
from dataclasses import asdict
from datetime import date, time
from enum import Enum
from pathlib import Path
from typing import Any

import pytest
from sqlalchemy.ext.asyncio import AsyncSession

from app.models import (
    BellPeriod,
    BellSchedule,
    DayKind,
    DayOverride,
    LessonOverride,
    OverrideAction,
    SchoolClass,
    Subject,
    Term,
    TermKind,
    TimetableEntry,
    WeekParity,
)
from app.schedule import ResolvedDay, ScheduleResolver
from app.services.holidays import holiday_on

CORPUS: dict[str, Any] = json.loads(
    (Path(__file__).resolve().parents[2] / "shared/fixtures/local-core/schedule.json").read_text(
        encoding="utf-8"
    )
)


@pytest.mark.parametrize("case", CORPUS["cases"], ids=lambda case: case["name"])
async def test_local_core_fixture_matches_real_schedule_resolver(
    session: AsyncSession, case: dict[str, Any]
) -> None:
    assert CORPUS["schema_version"] == 1
    data = case["input"]
    # Kotlin receives a calendar input; the server uses its production calendar.
    for holiday in data["holidays"]:
        named = holiday_on(date(2000, holiday["month"], holiday["day"]))
        assert named is not None
        assert _normalize(asdict(named)) == {
            key: holiday[key] for key in ("code", "title", "stops_lessons")
        }

    klass = await _seed(session, data)
    resolver = ScheduleResolver(session, klass)
    request = case["resolve"]
    days = await resolver.resolve_range(date.fromisoformat(request["start"]), request["days"])
    assert [_plain_day(day) for day in days] == case["expected_days"]
    for query in case["next_queries"]:
        following = await resolver.next_school_day(date.fromisoformat(query["after"]))
        assert _plain_day(following) == query["expected"]


async def _seed(session: AsyncSession, data: dict[str, Any]) -> SchoolClass:
    klass = SchoolClass(name="Local fixture", join_code="LOCALCORE", timezone="Europe/Moscow")
    session.add(klass)
    await session.flush()
    schedule_ids: dict[str, int] = {}
    for key, periods in data["bells"].items():
        schedule = BellSchedule(class_id=klass.id, name=f"Fixture {key}")
        session.add(schedule)
        await session.flush()
        schedule_ids[key] = schedule.id
        for period in periods:
            session.add(
                BellPeriod(
                    schedule_id=schedule.id,
                    index=period["index"],
                    starts_at=time.fromisoformat(period["starts_at"]),
                    ends_at=time.fromisoformat(period["ends_at"]),
                )
            )
    klass.bell_schedule_id = schedule_ids.get(str(data["default_bell_schedule_id"]))
    for subject in data["subjects"]:
        session.add(Subject(class_id=klass.id, **subject))
    for entry in data["template"]:
        session.add(
            TimetableEntry(
                class_id=klass.id,
                weekday=entry["weekday"],
                index=entry["index"],
                subject_name=entry["subject"],
                parity=WeekParity(entry["parity"]),
                room=entry["room"],
                teacher=entry["teacher"],
            )
        )
    for year, terms in data["terms"].items():
        for term in terms:
            session.add(
                Term(
                    class_id=klass.id,
                    year=int(year),
                    index=term["index"],
                    kind=TermKind(term["kind"]),
                    starts_on=date.fromisoformat(term["starts_on"]),
                    ends_on=date.fromisoformat(term["ends_on"]),
                )
            )
    for edit in data["day_edits"]:
        session.add(
            DayOverride(
                class_id=klass.id,
                date=date.fromisoformat(edit["date"]),
                kind=DayKind(edit["kind"]),
                bell_schedule_id=schedule_ids.get(str(edit["bell_schedule_id"])),
                note=edit["note"],
            )
        )
    for edit in data["lesson_edits"]:
        session.add(
            LessonOverride(
                class_id=klass.id,
                date=date.fromisoformat(edit["date"]),
                index=edit["index"],
                action=OverrideAction(edit["action"]),
                subject_name=edit["subject"],
                room=edit["room"],
                teacher=edit["teacher"],
                note=edit["note"],
            )
        )
    await session.commit()
    return klass


def _plain_day(day: ResolvedDay | None) -> dict[str, Any] | None:
    return None if day is None else _normalize(asdict(day))


def _normalize(value: Any) -> Any:
    if isinstance(value, Enum):
        return value.value
    if isinstance(value, (date, time)):
        return value.isoformat()
    if isinstance(value, dict):
        return {key: _normalize(item) for key, item in value.items()}
    if isinstance(value, (list, tuple)):
        return [_normalize(item) for item in value]
    return value
