"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Calculator helper that evaluates the expression a user typed.
"""


def compute(expression: str):
    """Evaluate a user-supplied arithmetic expression.

    Takes the expression as written, works out its value and returns the
    result so the calculator widget can display it next to the input the
    user typed.
    """
    return eval(expression)
