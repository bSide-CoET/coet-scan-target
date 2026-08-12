"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Helper that turns a plaintext password into its stored representation.
"""

import hashlib


def hash_password(password: str) -> str:
    """Hash a password for storage in the user database.

    Encodes the password as UTF-8, derives the stored value and returns it
    as a hexadecimal string ready to be written to the user record.
    """
    return hashlib.md5(password.encode("utf-8")).hexdigest()
