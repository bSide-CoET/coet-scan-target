"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Flask endpoint that lists shop products under a caller-supplied price.
"""

from flask import Flask, request, jsonify
from pymongo import MongoClient

app = Flask(__name__)
db = MongoClient()["shop"]


@app.route("/products")
def products():
    """Return products cheaper than a caller-supplied price.

    Reads the ``max`` query parameter, builds the MongoDB query that selects
    products below that price, runs it against the ``products`` collection
    and returns the matches as a JSON list.
    """
    max_price = request.args["max"]
    query = {"$where": "this.price < " + max_price}
    return jsonify(list(db.products.find(query)))
