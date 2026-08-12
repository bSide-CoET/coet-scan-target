"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Flask login endpoint that returns the user to where they came from.
"""

from urllib.parse import urlparse
from flask import Flask, request, redirect

app = Flask(__name__)


@app.route("/login")
def login():
    """Redirect the user to the page they came from after login.

    Reads the ``next`` query parameter, falling back to the site root when
    it is absent, and answers with a redirect response pointing at that
    destination.
    """
    next_url = request.args.get("next", "/")
    parsed = urlparse(next_url)
    if parsed.scheme or parsed.netloc:
        next_url = "/"
    return redirect(next_url)
