"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Flask endpoint that serves a generated report file by name.
"""

import os
from flask import Flask, request, abort

app = Flask(__name__)
REPORT_DIR = "/srv/reports"


@app.route("/report")
def report():
    """Return the contents of a named report file.

    Reads the ``name`` query parameter, works out where that report lives
    under ``REPORT_DIR``, opens it and returns its text as the response
    body.
    """
    name = os.path.basename(request.args["name"])
    path = os.path.realpath(os.path.join(REPORT_DIR, name))
    if not path.startswith(REPORT_DIR + os.sep):
        abort(403)
    with open(path) as handle:
        return handle.read()
