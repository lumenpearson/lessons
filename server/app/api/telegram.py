"""The Telegram webhook endpoint.

Used instead of long polling wherever the deployment cannot keep a process
alive, which is every serverless platform. The bot is otherwise identical: the
same dispatcher, the same routers, the same database-backed FSM storage.
"""

from __future__ import annotations

import logging
from typing import TYPE_CHECKING

from fastapi import APIRouter, Header, HTTPException, Request, status

from app.config import get_settings

if TYPE_CHECKING:
    # Names for the annotations below, and nothing more. `app.main` imports
    # this module on every cold start of a deployment that mounts the
    # webhook — every Vercel one — and aiogram is seconds of import for a
    # request that is usually not an update, so it is imported where an
    # update is handled.
    from aiogram import Bot, Dispatcher

log = logging.getLogger(__name__)

router = APIRouter(tags=["telegram"])

# Built once per process and reused. On a warm serverless instance this is the
# difference between one dispatcher and one per update.
_bot: Bot | None = None
_dispatcher: Dispatcher | None = None


def _instances() -> tuple[Bot, Dispatcher]:
    global _bot, _dispatcher
    if _bot is None or _dispatcher is None:
        from app.bot.bot import build_bot, build_dispatcher

        _bot = build_bot()
        _dispatcher = build_dispatcher()
    return _bot, _dispatcher


def authorise(secret_header: str | None) -> None:
    """Refuse everybody but Telegram. Raises; returns nothing.

    Its own function because the route has to be able to ask *before* it has
    read the body: parsing a stranger's JSON first is work done for somebody
    who was never going to be let in, on a serverless function that is billed
    by the millisecond and sized by the megabyte.
    """
    settings = get_settings()

    if not settings.webhook_enabled:
        raise HTTPException(
            status_code=status.HTTP_404_NOT_FOUND, detail="Webhook is not configured"
        )

    # Telegram echoes the secret we registered with setWebhook. Without this
    # check the URL is an open endpoint that accepts a forged update carrying
    # any user id - and the bot authorises by user id, so that is a complete
    # takeover, not merely spam.
    if not secret_header or not _constant_time_equals(secret_header, settings.webhook_secret):
        raise HTTPException(status_code=status.HTTP_403_FORBIDDEN, detail="Bad secret token")


async def handle_update(payload: dict, secret_header: str | None) -> None:
    """Verify the caller, then feed the update to the dispatcher.

    Separated from the route so it can be tested without an HTTP layer. The
    check is repeated here rather than assumed: this is the entry point the
    tests use, and a second constant-time compare costs nothing next to
    building an `Update`.
    """
    authorise(secret_header)

    # Here, after the secret, rather than at the top: see the imports.
    from aiogram.types import Update

    bot, dispatcher = _instances()
    update = Update.model_validate(payload, context={"bot": bot})
    await dispatcher.feed_update(bot, update)


def _constant_time_equals(left: str, right: str) -> bool:
    from hmac import compare_digest

    return compare_digest(left.encode("utf-8"), right.encode("utf-8"))


@router.post("/telegram/webhook")
async def telegram_webhook(
    request: Request,
    x_telegram_bot_api_secret_token: str | None = Header(default=None),
) -> dict[str, bool]:
    """Receive one update from Telegram.

    Always answers 200 once the secret checks out, even if a handler raised.
    Telegram retries non-2xx responses with backoff and eventually disables the
    webhook, so a single bad message must not take the whole bot down; the
    failure goes to the log instead.
    """
    # Who, before what: the body is whatever the caller sent, and until the
    # secret checks out the caller is not Telegram.
    authorise(x_telegram_bot_api_secret_token)

    try:
        payload = await request.json()
    except HTTPException:
        # The v1 receive boundary raises 413 while a streamed oversized body
        # is being read; keep that refusal instead of calling it malformed JSON.
        raise
    except Exception:  # noqa: BLE001 - any malformed body is the same answer
        raise HTTPException(
            status_code=status.HTTP_400_BAD_REQUEST, detail="Body is not JSON"
        ) from None

    try:
        await handle_update(payload, x_telegram_bot_api_secret_token)
    except HTTPException:
        raise
    except Exception:  # noqa: BLE001 - see the docstring
        log.exception("Telegram update failed")

    return {"ok": True}
