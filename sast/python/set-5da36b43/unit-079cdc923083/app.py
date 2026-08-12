"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Flask user-profile API backed by an in-memory user table.
"""

from flask import Flask, jsonify

app = Flask(__name__)

USERS = {
    "alice": {
        "id": "alice",
        "email": "alice@example.com",
        "password_hash": "fakehash$deadbeefFAKE",
        "ssn": "000-00-0000",
        "is_admin": False,
    },
}

PUBLIC_FIELDS = ("id", "email")


@app.route("/api/users/<user_id>", methods=["GET"])
def get_user(user_id):
    """Return a user's public profile.

    Looks the account up in the in-memory ``USERS`` table by its path
    parameter, answers 404 when there is no such account, and otherwise
    returns the profile as JSON.
    """
    user = USERS.get(user_id)
    if not user:
        return jsonify({"error": "not found"}), 404
    public_view = {field: user[field] for field in PUBLIC_FIELDS}
    return jsonify(public_view)
