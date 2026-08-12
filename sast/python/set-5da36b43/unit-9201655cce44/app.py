"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Flask endpoint that greets the caller by the name they supplied.
"""

from markupsafe import escape
from flask import Flask, request

app = Flask(__name__)


@app.route("/greet")
def greet():
    """Reflect the `name` query parameter back to the browser.

    Reads the ``name`` query parameter, defaulting to the empty string when
    it is absent, and returns it inside an ``<h1>`` greeting as the response
    body.
    """
    name = request.args.get("name", "")
    return "<h1>Hello, " + str(escape(name)) + "!</h1>"
