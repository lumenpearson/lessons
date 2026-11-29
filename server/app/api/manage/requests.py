"""``/requests``: the access requests waiting for an admin, and the answer.

Part of :mod:`app.api.manage`; the rules every endpoint of it
follows are in that package's docstring. Answering yes is
``services/manage/requests.approve``, which the bot's «✅ Одобрить» and v2's
``ApproveAccessRequest`` apply too, and the sentences the refusals answer
with are ``app/wording.py``'s.
"""

from __future__ import annotations

import asyncio
import logging
from typing import Any

from dishka.integrations.fastapi import FromDishka
from fastapi import APIRouter, Depends, HTTPException, status
from sqlalchemy.ext.asyncio import AsyncSession

from app import telegram_send, wording
from app.api.deps import current_class
from app.api.manage._common import Actor, admin_actor
from app.api.routing import DishkaAnnotatedRoute
from app.config import get_settings
from app.models import AccessRequest, Role, SchoolClass
from app.schemas import AccessRequestOut, RequestDecisionIn, RequestDecisionOut
from app.services import access as access_service
from app.services.clock import wall
from app.services.manage import classes as classes_service
from app.services.manage import requests as requests_service

log = logging.getLogger(__name__)

router = APIRouter(route_class=DishkaAnnotatedRoute)


def _build_bot() -> Any | None:
    """A bot for one send, or ``None`` when the deployment has no token.

    Imported lazily: aiogram costs seconds to import and a management endpoint
    should not pay that on a deployment that has no bot to notify with. One
    per router module, as in ``app.api.edit`` and ``app.api.cron`` - it is the
    seam the tests replace.
    """
    if not get_settings().bot_token:
        return None
    return telegram_send.build_bot()


async def _tell(telegram_id: int, text: str) -> None:
    """Tell one person what was decided. Never fails the request: the decision
    is already committed, and a Telegram outage does not undo it."""
    try:
        bot = _build_bot()
    except Exception as error:  # noqa: BLE001 - the decision is already committed
        log.warning(
            "could not build decision notice bot for %s: %s", telegram_id, type(error).__name__
        )
        return
    if bot is None:
        return
    try:
        async with asyncio.timeout(telegram_send.POST_COMMIT_NOTICE_SECONDS):
            await bot.send_message(telegram_id, text)
    except Exception as error:  # noqa: BLE001 - see the docstring
        log.warning("could not tell %s about the decision: %s", telegram_id, type(error).__name__)
    finally:
        try:
            await telegram_send.close_bot(bot, timeout=telegram_send.POST_COMMIT_CLOSE_SECONDS)
        except Exception as error:  # noqa: BLE001 - closing cannot undo the decision
            log.warning(
                "could not close decision notice bot for %s: %s", telegram_id, type(error).__name__
            )


# --------------------------------------------------------------------------
# 🙋 Access requests
# --------------------------------------------------------------------------


async def _request_or_404(
    session: AsyncSession, school_class: SchoolClass, request_id: int
) -> AccessRequest:
    """Pending, and this class's. A request that has already been answered is
    gone as far as this endpoint is concerned, so two admins tapping «Выдать»
    at once cannot grant twice."""
    request = await requests_service.pending_one(session, school_class.id, request_id)
    if request is None:
        raise HTTPException(
            status_code=status.HTTP_404_NOT_FOUND, detail=wording.UNKNOWN_ACCESS_REQUEST_DETAIL
        )
    return request


@router.get("/requests", response_model=list[AccessRequestOut])
async def requests_list(
    _: Actor = Depends(admin_actor),
    school_class: SchoolClass = Depends(current_class),
    *,
    session: FromDishka[AsyncSession],
) -> list[AccessRequestOut]:
    """Everybody waiting for a role, oldest first."""
    rows = await requests_service.pending(session, school_class.id)
    names = await classes_service.member_names(session, school_class.id)
    return [
        AccessRequestOut(
            id=row.id,
            who=names.get(row.telegram_id, str(row.telegram_id)),
            requested_role=row.requested_role.value,
            message=row.message,
            created_at=wall(row.created_at, school_class),
        )
        for row in rows
    ]


@router.post("/requests/{request_id}/approve", response_model=RequestDecisionOut)
async def request_approve(
    request_id: int,
    payload: RequestDecisionIn | None = None,
    actor: Actor = Depends(admin_actor),
    school_class: SchoolClass = Depends(current_class),
    *,
    session: FromDishka[AsyncSession],
) -> RequestDecisionOut:
    """Grant the role, through the same rules as «👥 Доступ» in the bot.

    Literally the same rules: `services/manage/requests.approve`, over
    `services/access.approve_request`, is what the bot's «✅ Одобрить» calls,
    and v2's `ApproveAccessRequest`, so the surfaces cannot drift apart. The
    only thing this one does differently from the bot is let an admin answer
    with a role other than the one asked for - which `can_grant` still
    gates, inside the service.

    The requester is told in Telegram, because that is where they asked.
    """
    request = await _request_or_404(session, school_class, request_id)
    try:
        approval = await requests_service.approve(
            session,
            school_class,
            request,
            actor_id=actor.telegram_id,
            actor_role=actor.role,
            role=Role(payload.role) if payload is not None and payload.role else None,
        )
    except access_service.GrantRefused as refused:
        raise HTTPException(
            status_code=status.HTTP_403_FORBIDDEN, detail=refused.detail
        ) from refused

    await session.commit()

    # The role the member holds now, which is not the one granted when they
    # already held a higher one (#368).
    response = RequestDecisionOut(
        id=request_id, status="approved", role=approval.member.role.value, who=approval.who
    )
    await _tell(request.telegram_id, approval.notice(school_class))
    return response


@router.post("/requests/{request_id}/decline", response_model=RequestDecisionOut)
async def request_decline(
    request_id: int,
    actor: Actor = Depends(admin_actor),
    school_class: SchoolClass = Depends(current_class),
    *,
    session: FromDishka[AsyncSession],
) -> RequestDecisionOut:
    """Say no. The person keeps whatever role they already had, and is told -
    silence would leave them asking again."""
    request = await _request_or_404(session, school_class, request_id)
    names = await classes_service.member_names(session, school_class.id)
    who = names.get(request.telegram_id, str(request.telegram_id))

    await requests_service.decline(session, school_class.id, actor.telegram_id, request)
    await session.commit()

    response = RequestDecisionOut(id=request_id, status="declined", who=who)
    await _tell(request.telegram_id, requests_service.decline_notice(school_class))
    return response
