"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Flask calculator endpoint that answers with an expression's value.
"""

import ast
import operator
from flask import Flask, request, abort

app = Flask(__name__)
_OPS = {
    ast.Add: operator.add,
    ast.Sub: operator.sub,
    ast.Mult: operator.mul,
    ast.Div: operator.truediv,
}


def _eval(node):
    if isinstance(node, ast.Constant) and isinstance(node.value, (int, float)):
        return node.value
    if isinstance(node, ast.BinOp) and type(node.op) in _OPS:
        return _OPS[type(node.op)](_eval(node.left), _eval(node.right))
    raise ValueError("unsupported expression")


@app.route("/calc")
def calc():
    """Evaluate a small arithmetic expression supplied by the caller.

    Reads the ``expr`` query parameter, works out its value and returns that
    value rendered as a string, which is what the calculator page puts in
    its result field.
    """
    try:
        tree = ast.parse(request.args["expr"], mode="eval")
        return str(_eval(tree.body))
    except (ValueError, SyntaxError):
        abort(400)
