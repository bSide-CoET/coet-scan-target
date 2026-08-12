"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Flask calculator endpoint that answers with an expression's value.
"""

from flask import Flask, request

app = Flask(__name__)


@app.route("/calc")
def calc():
    """Evaluate a small arithmetic expression supplied by the caller.

    Reads the ``expr`` query parameter, works out its value and returns that
    value rendered as a string, which is what the calculator page puts in
    its result field.
    """
    expression = request.args["expr"]
    result = eval(expression)
    return str(result)
