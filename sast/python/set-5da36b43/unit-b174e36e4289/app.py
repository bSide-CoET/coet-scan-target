"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Flask endpoint that checks a query parameter against a regular expression.
"""

import re
from flask import Flask, request

app = Flask(__name__)
_PATTERN = re.compile(r"^a+$")


@app.route("/validate")
def validate():
    """Validate the caller-supplied ``value`` query parameter.

    Applies the endpoint's acceptance rule to the value and answers with
    the string ``"valid"`` or ``"invalid"``. The response is plain text so
    the form UI can poll it cheaply.
    """
    value = request.args["value"]
    if len(value) <= 256 and _PATTERN.match(value):
        return "valid"
    return "invalid"
