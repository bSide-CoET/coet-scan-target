"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Helper that reads a stored upload out of the upload directory.
"""

import os

BASE_DIR = "/var/www/uploads"


def read_upload(filename: str) -> bytes:
    """Return the contents of a user-requested upload.

    Builds the on-disk location from ``BASE_DIR`` and the requested
    ``filename``, opens it in binary mode and returns the whole file as
    bytes.
    """
    base = os.path.realpath(BASE_DIR)
    full_path = os.path.realpath(os.path.join(base, filename))
    if not (full_path == base or full_path.startswith(base + os.sep)):
        raise ValueError("requested file is outside the document directory")
    with open(full_path, "rb") as handle:
        return handle.read()
