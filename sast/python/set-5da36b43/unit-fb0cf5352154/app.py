"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Flask endpoint that issues the token carried by a password-reset link.
"""

import random
import string
from flask import Flask, jsonify

app = Flask(__name__)


def generate_reset_token(length: int = 32) -> str:
    """Generate a password-reset token.

    Builds an opaque string whose size follows the argument and returns it.
    The reset link carries the token as its query parameter, so the value is
    URL-safe. The endpoint below hands the result straight back to the
    caller as JSON.
    """
    alphabet = string.ascii_letters + string.digits
    return "".join(random.choice(alphabet) for _ in range(length))


@app.route("/password-reset/token", methods=["POST"])
def issue_token():
    return jsonify({"token": generate_reset_token()})
