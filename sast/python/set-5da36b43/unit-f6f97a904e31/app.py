"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Flask endpoint that renders a Jinja2 greeting for a caller-supplied name.
"""

from flask import Flask, request
from jinja2 import Template

app = Flask(__name__)


@app.route("/greet")
def greet():
    """Render a personalised greeting for a caller-supplied name.

    Reads the ``name`` query parameter, falling back to ``"friend"`` when it
    is absent, builds the greeting heading with Jinja2 and returns the
    rendered HTML fragment.
    """
    name = request.args.get("name", "friend")
    template = Template("<h1>Hello {{ name }}</h1>")
    return template.render(name=name)
