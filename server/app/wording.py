"""The Russian the bot and the services both put into a message.

Calendar names, the message budget, a date said aloud and the day card. The
bot draws all of them, and so does something that is not the bot: the
morning digest in ``services/reminders`` is the day card under «☀️ Доброе
утро!», the evening one and the task reminders date their rows in the same
words and keep to the same budget, and the paste grammar in
``services/timetable_io`` writes the same weekday names.

They lived in ``app.bot.render``, and those services imported them from
there — so the layer the API shares with the bot reached up into the bot's
own package, and every endpoint that imports or exports a timetable did too
(#205). A service may not import ``app.bot``; this module sits below both,
beside ``schedule``, and imports nothing but ``models`` and ``schedule``.
``app.bot.render`` imports every public name here back, so a
``from app.bot.render import …`` anywhere reads the same objects it always did.
"""

from __future__ import annotations

from collections.abc import Iterable
from datetime import date as Date
from html import escape

from app.models import DayKind, EventKind, Role
from app.schedule import DayOffReason, ResolvedDay

MONTHS_GENITIVE = [
    "января",
    "февраля",
    "марта",
    "апреля",
    "мая",
    "июня",
    "июля",
    "августа",
    "сентября",
    "октября",
    "ноября",
    "декабря",
]

#: Nominative, for a heading that names the month rather than a date in it:
#: «Сентябрь 2026», not «сентября».
MONTHS_NOMINATIVE = [
    "Январь",
    "Февраль",
    "Март",
    "Апрель",
    "Май",
    "Июнь",
    "Июль",
    "Август",
    "Сентябрь",
    "Октябрь",
    "Ноябрь",
    "Декабрь",
]

WEEKDAYS = [
    "понедельник",
    "вторник",
    "среда",
    "четверг",
    "пятница",
    "суббота",
    "воскресенье",
]

WEEKDAYS_SHORT = ["Пн", "Вт", "Ср", "Чт", "Пт", "Сб", "Вс"]

EVENT_ICONS = {
    EventKind.EVENT: "🎉",
    EventKind.CANTEEN: "🍽",
    EventKind.EXAM: "📋",
    EventKind.TRIP: "🚌",
    EventKind.MEETING: "👥",
}

DAY_KIND_LABELS = {
    DayKind.HOLIDAY: "🏖 Каникулы / выходной",
    DayKind.SHORTENED: "⏱ Сокращённые уроки",
    DayKind.REMOTE: "💻 Дистанционное обучение",
    DayKind.SELF_STUDY: "📖 Самоподготовка",
    DayKind.DAY_OFF: "🌿 Отгул",
}


def plural(count: int, one: str, few: str, many: str) -> str:
    """«1 урок», «2 урока», «5 уроков» — Russian has three plural forms, not two."""
    tail = count % 100
    if 11 <= tail <= 19:
        form = many
    else:
        tail %= 10
        form = one if tail == 1 else few if 2 <= tail <= 4 else many
    return f"{count} {form}"


def duration(minutes: int) -> str:
    """«1 ч 12 мин», «45 мин», «2 ч» — whole minutes, never seconds.

    Here rather than in the bot's week view, where it was written: the
    self-check's alerts say how long a failure lasted in the same words, and
    ``services/`` may not import the bot.
    """
    hours, rest = divmod(max(minutes, 0), 60)
    parts = []
    if hours:
        parts.append(plural(hours, "ч", "ч", "ч"))
    if rest or not hours:
        parts.append(f"{rest} мин")
    return " ".join(parts)


# --------------------------------------------------------------------------
# Message budgets
# --------------------------------------------------------------------------
#
# A message Telegram will not deliver is a screen that says nothing: the
# ceiling is 4096 characters after entity parsing, and the whole message is
# refused rather than clipped. Every renderer that grows with the data has to
# carry a budget, and these are the three tools for it.
#
# They used to live in ``manage_render``, which is downstream of
# ``app.bot.render``, so the four management pages had them and nothing else
# could. That is how the day view, the access list, the task list and the
# diary's four renderers each ended up without one: the fix was written twice
# and reached neither ``render_day`` nor anything in ``diary_render``.

#: What one message may grow to.
#:
#: Telegram's ceiling is «1-4096 characters **after entities parsing**», which
#: is the Bot API's own wording for `sendMessage`'s `text`: it counts what it
#: parses, so `<b>` costs nothing and `&amp;` counts as the one «&» it becomes.
#: An earlier version of this comment said the margin was there because
#: Telegram counts the tags. It does not, and that mistake cost a day — it is
#: what `_export_parts` in `handlers/manage` was built to defend against, and
#: that turned six messages into thirty-four and walked into the flood limit.
#:
#: Everything here measures the raw string, tags and entities included, so it
#: is *conservative*: a page cut at 3900 raw is comfortably under 4096 parsed.
#: That is deliberate and cheaper than parsing twice to find out — but it means
#: a number in this file is a budget and never a measurement of what Telegram
#: will count. The margin itself is for a navigation hint a handler may append.
#:
#: There is one way the raw count reads *lower* than Telegram's, and it is the
#: reason this number must not be tidied up towards 4096: Telegram counts UTF-16
#: code units, and every emoji outside the BMP — «📝», «📥», «🗓», most of the
#: ones these cards are built from — is two of them where Python sees one. The
#: tags a raw count includes and a parsed count does not are worth far more
#: than that in every page measured so far, so the slack has never been spent;
#: nothing measures it, and at 4096 the first page to prove otherwise would not
#: be clipped, it would be refused.
MESSAGE_LIMIT = 3900


def more_line(total: int, shown: int) -> list[str]:
    hidden = total - shown
    return [f"… и ещё {hidden}"] if hidden > 0 else []


def clamp(lines: list[str], limit: int = MESSAGE_LIMIT) -> str:
    """Join lines, dropping the tail that would not fit and saying how many.

    Cutting from the end rather than shortening every line: the rows are
    ordered by what matters most (the nearest date, the newest change), so the
    ones that survive are the ones worth reading.
    """
    kept: list[str] = []
    used = 0
    for position, line in enumerate(lines):
        cost = len(line) + 1
        if used + cost > limit:
            rest = len(lines) - position
            kept.append("… и ещё " + plural(rest, "строка", "строки", "строк"))
            break
        kept.append(line)
        used += cost
    return "\n".join(kept)


def cut(text: str, limit: int) -> str:
    """One long free-text value, shortened for a list where it is one row.

    Called on the raw value and never on the escaped one: cutting after
    escaping can leave «&am», which is a message Telegram refuses of its own.
    """
    text = " ".join(text.split())
    return text if len(text) <= limit else text[: limit - 1].rstrip() + "…"


def human_date(day: Date, today: Date | None = None) -> str:
    """«сегодня, 9 сентября (вторник)» — the form people actually read."""
    label = f"{day.day} {MONTHS_GENITIVE[day.month - 1]} ({WEEKDAYS[day.weekday()]})"
    if today is None:
        return label
    delta = (day - today).days
    if delta == 0:
        return f"сегодня, {label}"
    if delta == 1:
        return f"завтра, {label}"
    if delta == -1:
        return f"вчера, {label}"
    return label


def relative_day_name(day: Date, today: Date) -> str:
    """«на завтра» / «на понедельник» / «на 15 сентября»."""
    delta = (day - today).days
    if delta == 1:
        return "на завтра"
    if 2 <= delta <= 7:
        return f"на {WEEKDAYS[day.weekday()]}"
    return f"на {day.day} {MONTHS_GENITIVE[day.month - 1]}"


#: An assignment in the day view, before it is shortened.
#:
#: Generous on purpose, and not the digest's 400: this is one day, and the
#: point of opening it is to read the assignment rather than to be told there is
#: one. The cut exists for the other end — ``schemas`` accepts 4000 characters
#: for an assignment and the column is uncapped, so a single pasted essay used to
#: take the whole day over Telegram's ceiling, on «сегодня», on «завтра», on
#: the ‹ › pager, in the calendar card and in the morning digest at once, and
#: `/today` is a plain answer with no callback to apologise on.
DAY_HOMEWORK_TEXT_MAX = 1000


#: Why a day is empty, in the words the reader can act on.
#:
#: «Уроков нет» is true of all four and useless for three: somebody looking at
#: a blank Tuesday in November wants to know whether it is the holidays, a
#: public holiday, or a day the timetable simply has nothing on — and those
#: are three different things to do next.
_OFF_REASON_LINES: dict[DayOffReason, str] = {
    DayOffReason.OUT_OF_YEAR: "Учебный год окончен — уроков нет.",
    DayOffReason.BETWEEN_TERMS: "Каникулы между периодами — уроков нет.",
    DayOffReason.PUBLIC_HOLIDAY: "Праздничный день — уроков нет.",
}


def _no_lessons_because(day: ResolvedDay) -> str:
    return _OFF_REASON_LINES.get(day.off_reason, "Уроков нет.") if day.off_reason else "Уроков нет."


def render_day(day: ResolvedDay, today: Date) -> str:
    lines = [f"<b>{escape(human_date(day.date, today)).capitalize()}</b>"]

    kind_label = DAY_KIND_LABELS.get(day.kind)
    if kind_label:
        lines.append(kind_label)
    if day.holiday:
        # Escaped like everything else that is not this file's own text. These
        # titles are ours rather than typed by anybody, but the rule is about
        # where a string is written rather than about who wrote it — «женщин и
        # девочек» is fine today and the next name added may not be.
        lines.append(f"🎉 {escape(day.holiday.title)}")
    if day.note:
        lines.append(f"<i>{escape(day.note)}</i>")

    if not day.lessons:
        lines.append("")
        lines.append(_no_lessons_because(day))
    else:
        lines.append("")
        for lesson in day.lessons:
            time_range = f"{lesson.starts_at:%H:%M}–{lesson.ends_at:%H:%M}"
            subject = escape(lesson.subject)
            if lesson.is_cancelled:
                row = f"{lesson.index}. <s>{subject}</s> — отменён"
            else:
                marks = " 🔁" if lesson.is_replaced else ""
                row = f"{lesson.index}. <b>{subject}</b>{marks}"
            extras = []
            if lesson.room and not lesson.is_cancelled:
                extras.append(f"каб. {escape(lesson.room)}")
            if lesson.teacher and not lesson.is_cancelled:
                extras.append(escape(lesson.teacher))
            suffix = f" · {' · '.join(extras)}" if extras else ""
            lines.append(f"<code>{time_range}</code>  {row}{suffix}")
            if lesson.note:
                lines.append(f"     <i>{escape(lesson.note)}</i>")

    if day.events:
        lines.append("")
        lines.append("<b>События</b>")
        for event in day.events:
            icon = EVENT_ICONS.get(event.kind, "•")
            where = f" · {escape(event.location)}" if event.location else ""
            lines.append(
                f"{icon} <code>{event.starts_at:%H:%M}–{event.ends_at:%H:%M}</code> "
                f"{escape(event.title)}{where}"
            )

    if day.homework:
        lines.append("")
        lines.append("<b>Домашнее задание</b>")
        for item in day.homework:
            text = escape(cut(item.text, DAY_HOMEWORK_TEXT_MAX))
            lines.append(f"📝 <b>{escape(item.subject)}</b>: {text}")

    return clamp(lines)


# ---------------------------------------------------------------------------
# What v1 and v2 both answer with
#
# A service refuses with an exception carrying facts, never a sentence, and
# each shell words it. Where v1's endpoint and v2's error table word one
# refusal alike — v2's message is v1's sentence wherever v1 had one
# (docs/specs/2026-10-05-server-v2-design.md, decision 5) — the sentence is
# here, once, so the two cannot drift. Some are English, as v1's generic
# answers always were.
# ---------------------------------------------------------------------------

#: A deployment without ``DIARY_SECRET``, on every door: v1's 503 and v2's
#: ``DIARY_DISABLED`` alike.
DIARY_DISABLED_DETAIL = "Дневник на этом сервере выключен."

#: ``services/diary.register``'s refusals, as v1's ``POST /diary/session`` and
#: v2's ``CreateDiarySession`` word them: too many attempts on the diary's two
#: doors, a «Сетевой город» region this server does not serve with a password,
#: and a session the diary would not take from this server, which is not the
#: password and so is never «войдите снова».
DIARY_THROTTLED_DETAIL = "Слишком много попыток входа. Попробуйте позже."
#: One signed-in session spent its shared v1/v2 provider-call budget.
DIARY_READ_THROTTLED_DETAIL = "Слишком много запросов к дневнику. Попробуйте позже."
DIARY_REGION_NOT_SERVED_DETAIL = "Unknown or unsupported region for «Сетевой город»"
DIARY_SESSION_REFUSED_DETAIL = "Дневник не принял эту сессию с нашего сервера — дело не в пароле."

#: A pupil id this session's diary does not list, on every read of one pupil:
#: v1's 404 and v2's ``RESOURCE_NOT_FOUND`` alike.
UNKNOWN_STUDENT_DETAIL = "Unknown student"

#: ``services/diary_corrections.correct``'s refusals, as v1's
#: ``PUT /diary/students/{id}/overrides`` and v2's ``BatchUpdateCorrections``
#: word them: a child who can have no corrections (v2's
#: ``CORRECTIONS_UNAVAILABLE``), and a target, a field or an empty value the
#: overlay would never apply (v2's ``VALIDATION_FAILED``, on that part of the
#: correction). The app reads each of v1's 422s on that route as «Это поле
#: нельзя исправить».
CORRECTIONS_UNAVAILABLE_DETAIL = "Для этого ученика правки недоступны"
CORRECTION_TARGET_REFUSED_DETAIL = "Эту запись нельзя исправить"
CORRECTION_FIELD_REFUSED_DETAIL = "Это поле нельзя исправить"
CORRECTION_VALUE_EMPTY_DETAIL = "Это поле не может быть пустым"

#: v1's ``PUT /diary/students/{id}/overrides`` (a ``409``) and v2's
#: ``BatchUpdateCorrections`` when a correction they change was taken off by
#: another write between their read and their commit (#654): a reset or a
#: clear by somebody else who sees the child. Not made again, as a
#: substitution and a day's mark are not (#384). A correction is named by its
#: target and field rather than an id, so the sentence says what is there now.
CORRECTION_GONE_DETAIL = "this field has no correction"

#: v1's ``POST /join`` and v2's ``CreateDevice``, for each refusal of
#: ``services/join.py``: too many wrong codes, a code that names nothing, a
#: class that takes personal codes only, and a class at its phone limit.
JOIN_THROTTLED_DETAIL = "Too many join attempts"
JOIN_UNKNOWN_CODE_DETAIL = "Unknown join code"
JOIN_INVITE_ONLY_DETAIL = "Этот класс принимает только по личному приглашению из бота"
JOIN_DEVICE_LIMIT_DETAIL = (
    "К классу подключено слишком много телефонов. Возьмите личный код в боте "
    "(«📱 Подключить телефон») или попросите администратора отключить старые телефоны"
)

#: v1's ``/manage/subjects`` and v2's ``SubjectService``: an id that names no
#: subject of the class, a name the class already has (ignoring case), a
#: rename that would put two assignments on one subject and one day, and a
#: subject the weekly template still teaches.
UNKNOWN_SUBJECT_DETAIL = "Unknown subject"
SUBJECT_EXISTS_DETAIL = "a subject with that name is already in this class"


def subject_rename_clash_detail(days: Iterable[Date]) -> str:
    return "homework under both names on the same day: " + ", ".join(
        day.isoformat() for day in days
    )


def subject_in_use_detail(lessons: int) -> str:
    return f"{lessons} lesson(s) still use this subject"


#: v1's ``/manage/devices`` and v2's ``ClassDeviceService``: an id that names
#: no phone of the class, and an unlink of a phone no account is behind.
UNKNOWN_DEVICE_DETAIL = "Unknown device"
CLASS_DEVICE_NOT_LINKED_DETAIL = "device is not linked"


#: v1's ``/manage/bells`` and v2's ``BellService``: an id that names no
#: schedule of the class, ``is_default`` false, a default that rings nothing
#: (v1's ``PUT /days`` refuses a day pointed at one in the same words), and
#: the two schedules a delete must leave: the class default, and one special
#: days point at.
UNKNOWN_BELL_SCHEDULE_DETAIL = "Unknown bell schedule"
BELL_DEFAULT_REQUIRED_DETAIL = "make another schedule the default instead"
EMPTY_BELL_SCHEDULE_DETAIL = "в этом расписании звонков нет ни одного урока"
BELL_SCHEDULE_IS_DEFAULT_DETAIL = "this is the class default; make another one the default first"


def bell_schedule_in_use_detail(days: int) -> str:
    return f"{days} special day(s) still use this schedule"


#: v1's ``/manage/timetable/import`` and v2's ``ImportTimetable``: a paste with
#: neither a weekday header nor a «== Звонки ==» block.
TIMETABLE_PASTE_EMPTY_DETAIL = "no weekday header and no bells block found in the text"

#: v1's ``PATCH /manage/class`` and v2's ``UpdateClass``: a zone this
#: deployment does not offer.
UNKNOWN_TIMEZONE_DETAIL = "unknown timezone"


#: v1's ``/manage/requests`` and v2's ``AccessRequestService``: an id that names
#: no open request of the class — answered already, another class's, or none.
UNKNOWN_ACCESS_REQUEST_DETAIL = "Unknown request"

#: Why ``services/access.approve_request`` refused a grant, by the ``why`` its
#: refusal carries: a role at or above the grantor's own, and a member who is
#: the grantor's peer or senior. The English is v1's 403 and v2's
#: ``ROLE_GRANT_REFUSED``; the Russian is the bot's alert on «✅ Одобрить».
GRANT_REFUSED_DETAILS = {
    "role_too_high": "cannot grant a role at or above your own",
    "member_senior": "cannot change this member's role",
}
GRANT_REFUSED_ALERTS = {
    "role_too_high": "Нельзя выдать роль выше вашей",
    "member_senior": "Нельзя менять роль этого пользователя",
}


def approval_notice(class_name: str, role: Role, *, already: bool) -> str:
    """What whoever asked is told in Telegram once their request is answered yes.

    ``role`` is the role they hold now. ``already`` says they held it, or a
    higher one, before the answer: a request for editor approved after an owner
    made them an admin raises nobody, and telling an admin «Доступ выдан:
    Редактор» told them the wrong role (#368). The bot, v1 and v2 send these
    words alike. The class name is escaped: it is typed by an admin, and a
    class really can be called «9<А», which Telegram answers by refusing the
    whole message rather than the one tag.
    """
    name = escape(class_name)
    if already:
        return (
            f"✅ Запрос доступа в классе <b>{name}</b> закрыт: "
            f"у вас уже роль <b>{role.title_ru}</b>."
        )
    return f"✅ Доступ выдан: <b>{role.title_ru}</b> в классе <b>{name}</b>. Откройте /start."


#: v1's ``GET /directory/school-regions`` and v2's ``ListSchoolRegions``, the
#: anonymous school directory: too many searches, no ``DADATA_TOKEN``, today's
#: anonymous share spent, and the directory failing. Each names the way on,
#: the region list, because picking the region from it always works.
DIRECTORY_THROTTLED_DETAIL = (
    "Слишком много поисков подряд. Выберите регион из списка или попробуйте позже."
)
DIRECTORY_DISABLED_DETAIL = "Поиск школ не настроен — выберите регион из списка"
DIRECTORY_SPENT_DETAIL = "Поиск школ на сегодня исчерпан — выберите регион из списка"
DIRECTORY_UPSTREAM_DETAIL = "Поиск школ сейчас недоступен — выберите регион из списка"


#: v1's ``/tasks/{id}`` and v2's ``GetTask``, ``UpdateTask`` and ``DeleteTask``:
#: no task of this person's has that id. Somebody else's task and a task that
#: never existed are the same answer, so an id never reveals that a classmate
#: keeps a list.
UNKNOWN_TASK_DETAIL = "Unknown task"

#: v1's ``POST /homework/{id}/done`` and ``DELETE /homework/{id}``, and v2's
#: homework ticks and ``HomeworkService``: no homework of this class has that
#: id.
UNKNOWN_HOMEWORK_DETAIL = "Unknown homework"

#: v1's ``DELETE /events/{id}`` and v2's ``EventService``: no event of this
#: class has that id.
UNKNOWN_EVENT_DETAIL = "Unknown event"

#: v1's ``current_class`` and v2's gate: the class a phone joined was deleted.
#: v1's ``/manage/class`` says it too of a class deleted between a write's
#: read and its commit (#384), and so do ``/manage/terms/scheme`` and
#: ``/me``, v2's ``UpdateTermScheme`` and ``UnlinkMe`` (#654).
CLASS_GONE_DETAIL = "Class no longer exists"

#: v2's ``SubstitutionService``: no substitution of this class has that id;
#: and v1's ``PUT /overrides`` when the substitution it changes was deleted
#: by another write between its read and its commit (#384). v1 names a
#: substitution by its date and number, and otherwise never answers 404.
UNKNOWN_SUBSTITUTION_DETAIL = "Unknown substitution"

#: A date with no mark of the class: v1's ``PUT /days`` when the mark it
#: changes was taken off by another write between its read and its commit
#: (#384), and the first half of v2's ``UpdateDay`` refusal of a date nobody
#: marked, which goes on to name ``allow_missing``.
DAY_NOT_MARKED_DETAIL = "this date has no mark"

#: v1's ``PUT /days`` and v2's ``UpdateDay``: a ``bell_schedule_id`` that names
#: no bell schedule of this class, and a shortened day that names none. A
#: schedule that rings nothing is ``EMPTY_BELL_SCHEDULE_DETAIL``, above.
SCHEDULE_NOT_IN_CLASS_DETAIL = "bell_schedule_id is not in this class"
SHORTENED_NEEDS_SCHEDULE_DETAIL = "a shortened day needs the bell schedule it rings"


def no_bell_detail(index: int) -> str:
    """v1's ``PUT /overrides`` and v2's ``CreateSubstitution``: a lesson number
    the day rings no bell for. The bot says it in a sentence of its own, which
    names «🔔 Звонки»."""
    return f"нет звонка для урока №{index} в этот день"


def lesson_not_on_timetable_detail(index: int, *, cancelling: bool) -> str:
    """v1's ``PUT /overrides``, v2's substitutions and the bot's «🔄 Замены»:
    cancelling, or replacing without a subject, a lesson the day's template
    does not have."""
    if cancelling:
        return f"в этот день нет урока №{index}, отменять нечего"
    return f"в этот день нет урока №{index}: замене без предмета нечего заменять"


#: v1's ``POST`` and ``PATCH /tasks`` and v2's ``CreateTask`` and
#: ``UpdateTask``: a task's ``homework_id`` names homework of another class, or
#: none. It names the field, never the value.
HOMEWORK_NOT_IN_CLASS_DETAIL = "homework_id is not in this class"


# --------------------------------------------------------------------------
# What the class is told
#
# When something of the class's is written from a phone, through the service
# that writes it: v1's ``/homework``, ``/overrides``, ``/events`` and ``/days``,
# and v2's ``HomeworkService``, ``SubstitutionService``, ``EventService`` and
# ``DayService``. Everything typed is escaped here; an assignment's text
# arrives cut already (``notify.shorten``), because cutting after escaping can
# leave «&am», a message Telegram refuses whole. The bot's own flows word
# theirs for a chat.
# --------------------------------------------------------------------------


def homework_saved_notice(verb: str, subject: str, when: str, text: str) -> str:
    """«📝 Задание добавлено: …» or «… обновлено: …», and the text below it."""
    return f"📝 Задание {verb}: <b>{escape(subject)}</b> {escape(when)}\n{escape(text)}"


def homework_deleted_notice(subject: str, when: str) -> str:
    return f"🗑 Задание удалено: <b>{escape(subject)}</b> {escape(when)}"


def event_notice(
    title: str, when: str, span: str, location: str | None, *, changed: bool = False
) -> str:
    """«📅 Событие: …» for a new event, and «📅 Событие изменено: …» for one
    changed (v2's ``UpdateEvent``; v1 changed none), with its times and its
    place when it has one, on the day it is on now."""
    head = "📅 Событие изменено" if changed else "📅 Событие"
    place = f", {escape(location)}" if location else ""
    return f"{head}: <b>{escape(title)}</b> {escape(when)}, {span}{place}"


def event_cancelled_notice(title: str, when: str) -> str:
    return f"🗑 Событие отменено: <b>{escape(title)}</b> {escape(when)}"


#: The kind of a marked day, said in the middle of v1's sentence and of its
#: line in the journal: the three kinds v1 and v2 mark a day with.
DAY_SET_LABELS = {
    DayKind.HOLIDAY: "выходной",
    DayKind.SHORTENED: "сокращённые уроки",
    DayKind.REMOTE: "дистанционное обучение",
}


def day_set_notice(when: str, label: str, note: str | None) -> str:
    """«📆 … — выходной.», with the note below it when the day has one."""
    text = f"📆 {escape(when)} — {label}."
    return f"{text}\n{escape(note)}" if note else text


def day_cleared_notice(when: str) -> str:
    return f"📆 {escape(when)} — обычный учебный день."


def substitution_replaced_notice(
    index: int, when: str, what: str, room: str | None, note: str | None
) -> str:
    """«🔁 Замена …: урок №N — …», with the room and, below, the note when
    there are any. ``what`` is the subject, or «кабинет/учитель» for a change
    of room or teacher alone."""
    text = f"🔁 Замена {escape(when)}: урок №{index} — <b>{escape(what)}</b>"
    if room:
        text += f", каб. {escape(room)}"
    return f"{text}\n{escape(note)}" if note else text


def substitution_cancelled_notice(index: int, when: str, note: str | None) -> str:
    text = f"🚫 Урок №{index} {escape(when)} отменён."
    return f"{text}\n{escape(note)}" if note else text


def substitution_cleared_notice(index: int, when: str) -> str:
    return f"♻️ Урок №{index} {escape(when)} снова идёт по расписанию."
