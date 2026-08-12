"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

User lookup helper backed by a SQLite connection.
"""

import sqlite3


def get_user_by_name(conn: sqlite3.Connection, username: str):
    """Look up a user row by username.

    Builds the SELECT against the ``users`` table, runs it on a cursor taken
    from the given connection and returns the first matching row as an
    ``(id, username, email)`` tuple, or ``None`` when there is no match.
    """
    cursor = conn.cursor()
    query = "SELECT id, username, email FROM users WHERE username = '%s'" % username
    cursor.execute(query)
    return cursor.fetchone()
