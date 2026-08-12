"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Flask endpoint that cancels an order in the in-memory order store.
"""

from flask import Flask, request, session, jsonify

app = Flask(__name__)
orders = {}


@app.route("/orders/<order_id>/cancel", methods=["POST"])
def cancel_order(order_id):
    """Cancel an order.

    Takes the order id out of the URL, pulls the record from the ``orders``
    map, moves its status to ``cancelled`` and answers with the updated
    record as JSON.
    """
    order = orders[order_id]
    order["status"] = "cancelled"
    return jsonify(order)
