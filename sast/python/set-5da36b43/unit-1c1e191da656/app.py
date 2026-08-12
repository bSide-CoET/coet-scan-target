"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Flask endpoint that divides two query parameters and reports the result or
an error status.
"""

import logging
from flask import Flask, request

app = Flask(__name__)
logger = logging.getLogger(__name__)


@app.route("/divide")
def divide():
    """Divide two query parameters and return the result.

    Parses ``a`` and ``b`` as integers and answers with their quotient as a
    string. When the parse or the division raises, the handler catches the
    exception and answers with HTTP 500.
    """
    try:
        return str(int(request.args["a"]) / int(request.args["b"]))
    except Exception:
        logger.exception("divide failed")
        return "internal server error", 500
