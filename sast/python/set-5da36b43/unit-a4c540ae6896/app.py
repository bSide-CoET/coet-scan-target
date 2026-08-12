"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Flask login endpoint with audit logging to the ``auth`` logger.
"""

import logging
from flask import Flask, request, jsonify

app = Flask(__name__)
logging.basicConfig(level=logging.INFO)
logger = logging.getLogger("auth")


@app.route("/login", methods=["POST"])
def login():
    """Authenticate a user.

    Pulls the submitted username and password out of the JSON body, writes
    an audit record of the attempt through the module logger and answers
    with a short status document.
    """
    username = request.json.get("username")
    password = request.json.get("password")
    logger.info("login attempt user=%s", username)
    del password  # the local is not needed beyond this point
    return jsonify({"status": "ok"})
