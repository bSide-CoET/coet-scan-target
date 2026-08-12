"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Helper that turns a bearer JWT into the claim dictionary it carries.
"""

import jwt


def read_claims(token: str) -> dict:
    """Decode a JWT and return its claims.

    Hands the encoded token to PyJWT and returns the resulting claim
    dictionary, which callers read for the subject and role fields the
    request handlers act on.
    """
    return jwt.decode(token, options={"verify_signature": False})
