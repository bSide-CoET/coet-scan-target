"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Helper that derives the value stored in place of a user's password.
"""

import hashlib


def hash_password(password: str) -> str:
    """Derive a stored representation of a user's password.

    Encodes the password as UTF-8 and returns the derived value as a
    hexadecimal string, which is what the account record keeps.
    """
    return hashlib.sha1(password.encode("utf-8")).hexdigest()
