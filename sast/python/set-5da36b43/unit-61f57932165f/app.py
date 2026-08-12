"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Helper that issues the opaque token embedded in a password-reset link sent
to the account's e-mail address.
"""

import secrets


def generate_reset_token(length: int = 32) -> str:
    """Create a password-reset token.

    Builds an opaque string whose size follows ``length`` and returns it.
    The reset link carries the token as its query parameter, so the value
    is URL-safe.
    """
    return secrets.token_urlsafe(length)
