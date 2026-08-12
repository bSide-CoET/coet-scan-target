"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Directory lookup that resolves a login name to its LDAP entry.
"""

import ldap
from ldap.filter import escape_filter_chars


def find_user(conn, username: str):
    """Search the directory for a user entry by login name.

    Builds a ``uid`` filter for the requested login name and runs it as a
    subtree search below the people branch, returning whatever entries the
    directory reports. The base DN is fixed for the deployment, so only the
    filter varies per call.
    """
    base_dn = "ou=people,dc=example,dc=com"
    search_filter = "(uid=" + escape_filter_chars(username) + ")"
    return conn.search_s(base_dn, ldap.SCOPE_SUBTREE, search_filter)
