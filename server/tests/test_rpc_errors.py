"""The one error table, held to ``errors.proto`` and to ``docs/api.md``.

``rpc/errors.py`` maps every refusal to a canonical code, an ``ErrorReason``,
the metadata the proto names for that reason, and the shell's own sentence;
``rest/errors.py`` writes it as Google's JSON error body. Both are read here
against the files that promise them, so that a reason moved to another code,
a metadata key the proto does not name, or a status the documentation does not
list fails here rather than on a phone.
"""

from __future__ import annotations

import ast
import json
import logging
import re
from pathlib import Path

from connectrpc.code import Code

from app.contract.google.rpc.error_details_pb import ErrorInfo, RetryInfo
from app.contract.lessons.v2.errors_pb import ErrorReason
from app.providers import dadata
from app.providers.diary.errors import (
    BadCredentials,
    DiaryError,
    NoStudents,
    SessionExpired,
    UnexpectedResponse,
    UpstreamUnavailable,
)
from app.rest.errors import STATUS, error_response
from app.rpc import errors
from app.rpc.errors import CODES, Refusal, connect_error, validate
from app.schemas import BellScheduleIn, JoinRequest, SubjectIn
from app.security import Throttled
from app.services import access as access_service
from app.services import clock, join, quota, window
from app.services import diary as diary_service
from app.services import diary_corrections as diary_corrections_service
from app.services import directory as directory_service
from app.services import homework as homework_service
from app.services import schools as schools_service
from app.services import substitutions as substitutions_service
from app.services import tasks as tasks_service
from app.services import terms as terms_service
from app.services.manage import bells as bells_service
from app.services.manage import classes as classes_service
from app.services.manage import devices as devices_service
from app.services.manage import special_days as special_days_service
from app.services.manage import subjects as subjects_service
from app.services.manage import timetable as timetable_service

SERVER = Path(__file__).resolve().parents[1]
ERRORS_PROTO = SERVER.parent / "proto" / "lessons" / "v2" / "errors.proto"
API_DOC = SERVER.parent / "docs" / "api.md"
RPC = SERVER / "app" / "rpc"

#: The stages still to come that bring a reason. A stage leaves this set in
#: the commit that produces the last reason it brings, and a reason still
#: listed under it in ``LATER`` then fails below
#: (``docs/specs/2026-10-05-server-v2-3b-plan.md``, Ruling 2). Empty since
#: 3b-8, whose ``CORRECTIONS_UNAVAILABLE`` was the last reason of
#: ``errors.proto`` that nothing produced; a stage that adds one names itself
#: here first.
STAGES: set[str] = set()

#: The reasons no served method produces yet, and the stage that brings each.
#: A reason leaves this table in the commit whose handler raises it.
LATER: dict[str, str] = {}


#: Each row of ``errors.TABLE`` and the test that raises its exception through
#: a served method and reads the refusal back on both transports, as a file
#: under ``tests/`` and a function in it; or the stage, one of ``STAGES``,
#: that will serve a method raising it. A row added to the table without
#: either fails below.
HELD_BY: dict[type[Exception], tuple[str, str] | str] = {
    join.JoinThrottled: ("test_v2_devices.py", "test_v1_and_v2_draw_on_one_budget"),
    join.JoinCodeUnknown: (
        "test_v2_devices.py",
        "test_a_wrong_code_is_refused_in_v1_s_words_and_stays_counted",
    ),
    join.ClassInviteOnly: (
        "test_v2_devices.py",
        "test_an_invite_only_class_refuses_its_code_and_does_not_count_it",
    ),
    join.DeviceLimitReached: (
        "test_v2_devices.py",
        "test_a_full_class_refuses_its_code_with_the_limit_and_does_not_count_it",
    ),
    join.PersonalDeviceLimitReached: (
        "test_v2_devices.py",
        "test_a_personal_account_at_its_device_limit_is_refused_with_that_limit",
    ),
    window.YearOutOfBounds: (
        "test_v2_window.py",
        "test_a_year_outside_the_bounds_is_refused_on_its_field",
    ),
    devices_service.DeviceNotLinked: (
        "test_v2_class_devices.py",
        "test_unlinking_a_phone_with_nothing_to_unlink_is_refused_in_v1_s_words",
    ),
    subjects_service.SubjectExists: (
        "test_v2_subject_writes.py",
        "test_a_name_the_class_has_in_any_case_is_refused_as_existing",
    ),
    subjects_service.HomeworkClash: (
        "test_v2_subject_writes.py",
        "test_a_rename_onto_a_name_with_homework_the_same_day_is_a_clash",
    ),
    subjects_service.SubjectInUse: (
        "test_v2_subject_writes.py",
        "test_a_subject_the_timetable_teaches_is_refused_as_in_use",
    ),
    bells_service.ScheduleEmpty: (
        "test_v2_bell_writes.py",
        "test_a_schedule_that_rings_nothing_cannot_become_the_default",
    ),
    bells_service.DefaultRequired: (
        "test_v2_bell_writes.py",
        "test_a_masked_is_default_left_out_is_refused_and_the_class_keeps_its_default",
    ),
    bells_service.ScheduleIsDefault: (
        "test_v2_bell_writes.py",
        "test_the_default_and_a_schedule_days_use_are_refused_as_in_use",
    ),
    bells_service.ScheduleInUse: (
        "test_v2_bell_writes.py",
        "test_the_default_and_a_schedule_days_use_are_refused_as_in_use",
    ),
    timetable_service.PasteEmpty: (
        "test_v2_timetable.py",
        "test_a_paste_with_no_day_in_it_is_refused_on_its_text",
    ),
    classes_service.UnknownTimezone: (
        "test_v2_class.py",
        "test_an_unknown_zone_is_refused_on_its_field_in_v1_s_words",
    ),
    classes_service.NameMismatch: (
        "test_v2_class.py",
        "test_a_confirmation_that_is_not_the_name_is_refused_on_its_field",
    ),
    terms_service.TermError: (
        "test_v2_terms.py",
        "test_a_term_the_year_cannot_hold_is_refused_in_the_service_s_words",
    ),
    access_service.GrantRefused: (
        "test_v2_access_request_writes.py",
        "test_a_role_at_or_above_the_grantor_s_own_is_refused_and_tells_nobody",
    ),
    directory_service.DirectoryThrottled: (
        "test_v2_school_regions.py",
        "test_v1_and_v2_draw_on_one_budget",
    ),
    schools_service.SearchError: (
        "test_v2_school_regions.py",
        "test_a_short_query_is_refused_on_its_field_and_not_counted",
    ),
    directory_service.DirectoryDisabled: (
        "test_v2_school_regions.py",
        "test_without_a_key_the_search_is_disabled_in_v1_s_words",
    ),
    quota.AllowanceSpent: (
        "test_v2_school_regions.py",
        "test_a_spent_share_says_until_when",
    ),
    directory_service.DirectoryUnavailable: (
        "test_v2_school_regions.py",
        "test_a_failing_directory_is_unavailable_and_what_it_counted_stays",
    ),
    dadata.NotConfigured: (
        "test_v2_schools.py",
        "test_without_a_key_the_search_is_disabled_in_v1_s_words",
    ),
    dadata.DirectoryError: (
        "test_v2_schools.py",
        "test_a_failing_directory_is_unavailable_in_v1_s_words",
    ),
    tasks_service.HomeworkNotInClass: (
        "test_v2_tasks.py",
        "test_a_task_naming_homework_of_another_class_is_refused_on_its_field",
    ),
    clock.WindowRefused: (
        "test_v2_homework.py",
        "test_a_window_v1_refuses_is_refused_on_the_field_at_fault",
    ),
    homework_service.HomeworkExists: (
        "test_v2_homework_create.py",
        "test_a_subject_that_already_has_homework_that_day_is_refused_as_existing",
    ),
    special_days_service.ScheduleNotInClass: (
        "test_v2_days.py",
        "test_a_shortened_day_rings_a_schedule_of_its_own_class_that_rings_something",
    ),
    special_days_service.ShortenedNeedsSchedule: (
        "test_v2_days.py",
        "test_a_shortened_day_rings_a_schedule_of_its_own_class_that_rings_something",
    ),
    substitutions_service.NoLessonOnDay: (
        "test_v2_substitution_create.py",
        "test_a_day_that_draws_no_lessons_is_refused_with_why",
    ),
    substitutions_service.NoBellForLesson: (
        "test_v2_substitution_create.py",
        "test_a_number_the_day_rings_no_bell_for_is_refused",
    ),
    substitutions_service.LessonNotOnTimetable: (
        "test_v2_substitution_create.py",
        "test_cancelling_or_a_bare_room_where_the_template_has_no_lesson_is_refused",
    ),
    substitutions_service.SubstitutionExists: (
        "test_v2_substitution_create.py",
        "test_a_lesson_that_already_has_a_substitution_that_day_is_refused_as_existing",
    ),
    diary_service.DiaryDisabled: (
        "test_v2_diary_sessions.py",
        "test_without_the_secret_the_diary_is_disabled_on_both_methods",
    ),
    Throttled: ("test_v2_diary_sessions.py", "test_v1_and_v2_draw_on_one_budget"),
    diary_service.RegionNotServed: (
        "test_v2_diary_sessions.py",
        "test_a_region_this_server_does_not_serve_is_refused_before_anything_is_counted",
    ),
    BadCredentials: (
        "test_v2_diary_sessions.py",
        "test_a_session_the_diary_will_not_take_from_here_is_rejected_and_counted",
    ),
    NoStudents: (
        "test_v2_diary_sessions.py",
        "test_an_account_with_no_pupil_is_refused_and_counted",
    ),
    UpstreamUnavailable: (
        "test_v2_diary_sessions.py",
        "test_a_diary_that_does_not_answer_is_unavailable_and_not_counted",
    ),
    UnexpectedResponse: (
        "test_v2_diary_sessions.py",
        "test_an_answer_nobody_can_read_is_unreadable_and_counted",
    ),
    DiaryError: (
        "test_v2_diary_sessions.py",
        "test_a_failure_no_row_names_is_unreadable_and_counted",
    ),
    SessionExpired: (
        "test_v2_diary_reads.py",
        "test_a_session_the_diary_ended_is_reauth_and_stays_ended",
    ),
    diary_service.UnknownStudent: (
        "test_v2_diary_reads.py",
        "test_an_id_this_diary_does_not_list_reaches_nothing",
    ),
    diary_corrections_service.CorrectionsUnavailable: (
        "test_v2_diary_corrections.py",
        "test_a_pupil_the_diary_lists_outside_its_numbering_can_have_none_written",
    ),
}


def _proto_reasons() -> dict[str, str]:
    """Each value of ``ErrorReason`` and the comment above it, joined."""
    found: dict[str, str] = {}
    comment: list[str] = []
    for line in ERRORS_PROTO.read_text(encoding="utf-8").splitlines():
        stripped = line.strip()
        if stripped.startswith("//"):
            comment.append(stripped.removeprefix("//").strip())
            continue
        value = re.fullmatch(r"([A-Z_]+) = \d+;", stripped)
        if value and value.group(1) != "ERROR_REASON_UNSPECIFIED":
            found[value.group(1)] = " ".join(comment)
        comment = []
    return found


def _proto_metadata(comment: str) -> set[str]:
    """The keys a reason's comment names after «metadata», up to its colon or full stop."""
    match = re.search(r"metadata (.*?)(?::\s|\.\s|\.$|$)", comment)
    return set(re.findall(r"`([a-z_]+)`", match.group(1))) if match else set()


def _refusals_in_app_rpc() -> list[tuple[str, str, set[str]]]:
    """Every ``Refusal(ErrorReason.X, …, key=…)`` written under ``app/rpc``:
    where it is, its reason, and its metadata keys."""
    found = []
    for path in sorted(RPC.rglob("*.py")):
        for node in ast.walk(ast.parse(path.read_text(encoding="utf-8"))):
            if not (isinstance(node, ast.Call) and getattr(node.func, "id", None) == "Refusal"):
                continue
            first = node.args[0] if node.args else None
            assert isinstance(first, ast.Attribute), f"{path.name}:{node.lineno} names no reason"
            keys = {kw.arg for kw in node.keywords if kw.arg and kw.arg != "violations"}
            found.append((f"{path.name}:{node.lineno}", first.attr, keys))
    return found


def test_every_reason_is_under_the_code_errors_proto_gives_it() -> None:
    reasons = _proto_reasons()
    assert len(reasons) == 33
    table = {reason.name: code.name for reason, code in CODES.items()}
    assert table == {name: comment.split(".")[0] for name, comment in reasons.items()}


def test_every_refusal_carries_only_the_metadata_errors_proto_names() -> None:
    reasons = _proto_reasons()
    wrong = [
        f"{where}: {reason} carries {sorted(keys - _proto_metadata(reasons[reason]))}"
        for where, reason, keys in _refusals_in_app_rpc()
        if not keys <= _proto_metadata(reasons[reason])
    ]
    assert wrong == []


def test_the_metadata_reader_reads_what_it_is_written_for() -> None:
    """Held here rather than trusted: a reader that found nothing would pass
    the test above for ever."""
    reasons = _proto_reasons()
    assert _proto_metadata(reasons["THROTTLED"]) == {"retry_after_seconds"}
    assert _proto_metadata(reasons["RESOURCE_IN_USE"]) == {"resource", "used_by", "count"}
    assert _proto_metadata(reasons["DIRECTORY_SPENT"]) == {"retry_after_seconds"}
    assert _proto_metadata(reasons["VALIDATION_FAILED"]) == set()


def test_every_reason_is_produced_or_waits_for_a_later_stage() -> None:
    produced = {reason for _where, reason, _keys in _refusals_in_app_rpc()}
    every = set(_proto_reasons())
    assert produced & set(LATER) == set(), "a reason this stage produces is still listed as later"
    assert every - produced - set(LATER) == set(), "a reason nothing produces and nothing awaits"
    assert set(LATER) <= every
    assert set(LATER.values()) <= STAGES


def test_every_row_of_the_table_names_the_test_that_reads_it_back() -> None:
    """The design's first table test (decision 5): every row raises its
    exception through a real method and is read back on both paths. The
    reading back is the named test's; this holds that no row is without one.
    A test module may not import another (``test_test_imports.py``), so the
    named function is found by parsing its file."""
    assert set(HELD_BY) == set(errors.TABLE)
    missing = []
    for exception, held in HELD_BY.items():
        if isinstance(held, str):
            assert held in STAGES, (exception.__name__, held)
            continue
        assert isinstance(held, tuple), (exception.__name__, held)
        file_name, function = held
        tree = ast.parse((SERVER / "tests" / file_name).read_text(encoding="utf-8"))
        defined = {
            node.name
            for node in tree.body
            if isinstance(node, ast.FunctionDef | ast.AsyncFunctionDef)
        }
        if function not in defined:
            missing.append(f"{exception.__name__}: {file_name}::{function}")
    assert missing == []


def test_a_refusal_is_its_code_its_reason_and_the_details_the_proto_promises() -> None:
    error = connect_error(
        Refusal(ErrorReason.THROTTLED, "Too many join attempts", retry_after_seconds=7)
    )
    assert error.code is Code.RESOURCE_EXHAUSTED
    assert error.message == "Too many join attempts"
    values = [detail.value() for detail in error.details]
    assert values[0] == ErrorInfo(
        reason="THROTTLED", domain="lessons.app", metadata={"retry_after_seconds": "7"}
    )
    assert isinstance(values[1], RetryInfo)
    assert values[1].retry_delay.seconds == 7


def test_an_unknown_failure_is_internal_and_says_nothing_of_itself(caplog) -> None:
    with caplog.at_level(logging.ERROR, logger="app.rpc.errors"):
        error = connect_error(RuntimeError("password=hunter2 leaked into a message"))
    assert error.code is Code.INTERNAL
    assert error.message == errors.INTERNAL_MESSAGE
    assert list(error.details) == []
    assert "hunter2" not in error.message
    assert any(record.exc_info for record in caplog.records)


def test_a_refusal_that_cannot_be_worded_is_internal_rather_than_a_raise(caplog) -> None:
    # Every failure of every call goes through connect_error, so a raise here
    # would turn a refusal into a dropped connection.
    unwordable = Refusal(ErrorReason.THROTTLED, "Too many", retry_after_seconds="soon")
    with caplog.at_level(logging.ERROR, logger="app.rpc.errors"):
        error = connect_error(unwordable)
    assert error.code is Code.INTERNAL
    assert error.message == errors.INTERNAL_MESSAGE
    assert any(record.exc_info for record in caplog.records)


def test_validation_names_the_field_and_never_the_value() -> None:
    secret = "Pa55w0rd-s3cret-" * 3
    try:
        validate(JoinRequest, {"code": secret, "device_name": None})
    except Refusal as refusal:
        assert refusal.reason is ErrorReason.VALIDATION_FAILED
        assert [field for field, _ in refusal.violations] == ["code"]
        assert secret not in refusal.message
        assert all(secret not in description for _, description in refusal.violations)
    else:
        raise AssertionError("a 48-character code was accepted")


def test_validation_names_a_nested_field_by_its_request_path() -> None:
    """``CreateSubject`` validates its ``subject`` with v1's ``SubjectIn``; a
    violation names ``subject.name``, the field as the request spells it."""
    try:
        validate(SubjectIn, {"name": "   "}, at="subject.")
    except Refusal as refusal:
        assert [field for field, _ in refusal.violations] == ["subject.name"]
        assert refusal.message == "invalid request field: subject.name"
    else:
        raise AssertionError("a blank name was accepted")


def test_a_model_level_violation_names_the_message_it_sits_in() -> None:
    """``BellScheduleIn`` refuses repeated lesson numbers in a validator of the
    whole model, whose error has no location of its own: it names
    ``schedule``, the message, and never ``schedule.`` with nothing after it."""
    rows = [
        {"index": 1, "starts_at": "09:00", "ends_at": "09:40"},
        {"index": 1, "starts_at": "10:00", "ends_at": "10:40"},
    ]
    try:
        validate(BellScheduleIn, {"name": "Суббота", "periods": rows}, at="schedule.")
    except Refusal as refusal:
        assert [field for field, _ in refusal.violations] == ["schedule"]
        assert refusal.message == "invalid request field: schedule"
    else:
        raise AssertionError("repeated lesson numbers were accepted")


def test_rest_writes_google_s_error_body_through_the_type_registry() -> None:
    response = error_response(
        connect_error(Refusal(ErrorReason.ROLE_REQUIRED, "admin role required", role="ROLE_ADMIN"))
    )
    assert response.status_code == 403
    assert json.loads(response.body) == {
        "error": {
            "code": 403,
            "message": "admin role required",
            "status": "PERMISSION_DENIED",
            "details": [
                {
                    "@type": "type.googleapis.com/google.rpc.ErrorInfo",
                    "reason": "ROLE_REQUIRED",
                    "domain": "lessons.app",
                    "metadata": {"role": "ROLE_ADMIN"},
                }
            ],
        }
    }


def test_rest_sends_retry_after_and_the_retry_info_beside_it() -> None:
    response = error_response(
        connect_error(
            Refusal(ErrorReason.THROTTLED, "Too many join attempts", retry_after_seconds=7)
        )
    )
    assert response.status_code == 429
    assert response.headers["Retry-After"] == "7"
    details = json.loads(response.body)["error"]["details"]
    assert {"@type": "type.googleapis.com/google.rpc.RetryInfo", "retryDelay": "7s"} in details


def test_rest_names_the_scheme_on_a_401_and_the_field_on_a_400() -> None:
    unauthenticated = error_response(
        connect_error(Refusal(ErrorReason.DEVICE_TOKEN_INVALID, "Invalid token"))
    )
    assert unauthenticated.status_code == 401
    assert unauthenticated.headers["WWW-Authenticate"] == "Bearer"

    invalid = error_response(
        connect_error(
            Refusal(ErrorReason.VALIDATION_FAILED, "bad year", violations=[("year", "bad year")])
        )
    )
    assert invalid.status_code == 400
    details = json.loads(invalid.body)["error"]["details"]
    assert {
        "@type": "type.googleapis.com/google.rpc.BadRequest",
        "fieldViolations": [{"field": "year", "description": "bad year"}],
    } in details


def test_the_status_table_is_docs_api_md_s() -> None:
    """Every code v2 sends has the status ``docs/api.md`` gives it, INTERNAL included."""
    section = API_DOC.read_text(encoding="utf-8").split("## v2: the contract", 1)[1]
    documented: dict[str, int] = {}
    for codes, status in re.findall(r"^\| ((?:`[A-Z_]+`(?:, )?)+) \| (\d{3}) \|$", section, re.M):
        for code in re.findall(r"`([A-Z_]+)`", codes):
            documented[code] = int(status)
    sent = {code.name for code in CODES.values()} | {"INTERNAL", "UNIMPLEMENTED"}
    assert sent <= set(documented), sorted(sent - set(documented))
    assert {code: STATUS[Code[code]] for code in documented} == documented
