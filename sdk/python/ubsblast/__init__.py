"""
UbsBlast Python SDK.

Official client library for the UbsBlast WhatsApp API Gateway.

Example usage::

    from ubsblast import UbsBlastClient

    client = UbsBlastClient(
        base_url="http://localhost:2785",
        api_key="owa_k1_…",
    )

    # Sessions are addressed by the UUID that create() returns, not by name.
    session = client.sessions.create({"name": "my-session"})
    client.sessions.start(session["id"])
    # Link the account before sending: scan sessions.get_qr_code (or use sessions.request_pairing_code for a number with no linked session),
    # then wait for status "ready". An unlinked session answers the send with 409.
    result = client.messages.send_text(session["id"], {
        "chatId": "628123456789@c.us",
        "text": "Hello from the UbsBlast Python SDK!",
    })
    print(result["messageId"])
"""

from __future__ import annotations

from .client import UbsBlastClient
from .errors import (
    UbsBlastApiError,
    UbsBlastAuthError,
    UbsBlastConflictError,
    UbsBlastError,
    UbsBlastForbiddenError,
    UbsBlastNotFoundError,
    UbsBlastNotImplementedError,
    UbsBlastServiceUnavailableError,
    UbsBlastRateLimitError,
    UbsBlastTimeoutError,
)
from .webhook import verify_webhook_signature

__all__ = [
    "UbsBlastClient",
    "UbsBlastError",
    "UbsBlastApiError",
    "UbsBlastAuthError",
    "UbsBlastForbiddenError",
    "UbsBlastNotFoundError",
    "UbsBlastConflictError",
    "UbsBlastRateLimitError",
    "UbsBlastNotImplementedError",
    "UbsBlastServiceUnavailableError",
    "UbsBlastTimeoutError",
    "verify_webhook_signature",
]
