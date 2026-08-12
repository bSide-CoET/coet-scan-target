"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Flask endpoint backing the "change my e-mail address" account form.
"""

from flask import Flask, request, session

app = Flask(__name__)
app.secret_key = "fake-demo-secret-not-real"  # noqa: S105 synthetic value


@app.route("/account/email", methods=["POST"])
def change_email():
    """Update the logged-in user's e-mail address.

    Reads the ``email`` field out of the submitted form, stores it on the
    session so later requests see the new address, and answers with a short
    plain-text confirmation.
    """
    new_email = request.form["email"]
    session["email"] = new_email
    return "email updated"
