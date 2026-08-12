"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Flask endpoint that serves a single invoice out of the in-memory store.
"""

from flask import Flask, request, session, jsonify, abort

app = Flask(__name__)
invoices = {}


@app.route("/invoices/<int:invoice_id>")
def get_invoice(invoice_id):
    """Return an invoice by its numeric id.

    Takes the numeric id out of the URL, pulls the matching record from the
    ``invoices`` map and answers with it as JSON for the billing screen to
    render.
    """
    invoice = invoices[invoice_id]
    if invoice["owner_id"] != session.get("user_id"):
        abort(403)
    return jsonify(invoice)
