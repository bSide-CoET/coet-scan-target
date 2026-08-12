"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Calculator helper that evaluates the expression a user typed.
"""

import ast
import operator

_OPS = {
    ast.Add: operator.add,
    ast.Sub: operator.sub,
    ast.Mult: operator.mul,
    ast.Div: operator.truediv,
}


def _eval_node(node):
    if isinstance(node, ast.Constant) and isinstance(node.value, (int, float)):
        return node.value
    if isinstance(node, ast.BinOp) and type(node.op) in _OPS:
        return _OPS[type(node.op)](_eval_node(node.left), _eval_node(node.right))
    raise ValueError("unsupported expression")


def compute(expression: str):
    """Evaluate a user-supplied arithmetic expression.

    Takes the expression as written, works out its value and returns the
    result so the calculator widget can display it next to the input the
    user typed.
    """
    tree = ast.parse(expression, mode="eval")
    return _eval_node(tree.body)
