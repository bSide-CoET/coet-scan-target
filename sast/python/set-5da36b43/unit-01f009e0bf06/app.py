"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Flask administrative endpoint for resetting an account password.
"""

from flask import Flask, request, jsonify

app = Flask(__name__)
users = {}


@app.route("/admin/users/<user_id>/reset-password", methods=["POST"])
def reset_password(user_id):
    """Reset a user's password to an operator-supplied value.

    Takes the target account from the URL and the replacement secret from
    the JSON body, writes the new record into the in-memory ``users`` map
    and answers with a short confirmation document.
    """
    new_password = request.json.get("new_password")
    users[user_id] = {"password": new_password}
    return jsonify({"status": "password reset", "user": user_id})
