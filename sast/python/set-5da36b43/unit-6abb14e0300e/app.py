"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Flask registration endpoint backed by an in-memory user table.
"""

import hashlib
from flask import Flask, request, jsonify

app = Flask(__name__)
users = {}


@app.route("/register", methods=["POST"])
def register():
    """Register a new account.

    Reads the username and password from the JSON body, derives the value
    that will stand in for the password, records it against the username in
    the ``users`` map and answers with a short status document.
    """
    username = request.json.get("username")
    password = request.json.get("password")
    pw_hash = hashlib.sha256(password.encode()).hexdigest()
    users[username] = pw_hash
    return jsonify({"status": "registered"})
