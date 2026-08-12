"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Helper that turns a plaintext password into its stored representation.
"""

import hashlib
import os


def hash_password(password: str) -> str:
    """Hash a password for storage in the user database.

    Encodes the password as UTF-8, derives the stored value and returns it
    as a hexadecimal string ready to be written to the user record.
    """
    salt = os.urandom(16)
    digest = hashlib.pbkdf2_hmac("sha256", password.encode("utf-8"), salt, 200_000)
    return salt.hex() + ":" + digest.hex()
