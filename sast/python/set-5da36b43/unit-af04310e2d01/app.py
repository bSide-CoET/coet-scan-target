"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Helper that rebuilds a session object from the bytes a client sent back.
"""

import pickle


def load_session(blob: bytes):
    """Rebuild a session object from a client-supplied byte blob.

    Takes the blob the session cookie carried, turns it back into the
    in-memory object the request handlers expect and returns it to the
    caller.
    """
    return pickle.loads(blob)
