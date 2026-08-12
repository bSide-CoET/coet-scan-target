"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Flask endpoint that pre-allocates the row buffer a report render will fill.
"""

from flask import Flask, request, jsonify

app = Flask(__name__)

MAX_ROWS = 1000


@app.route("/report/rows", methods=["GET"])
def allocate_rows():
    """Pre-allocate a working buffer sized by the caller.

    Reads the ``count`` query parameter as an integer, builds that many
    placeholder row dictionaries and answers with the number of rows that
    were allocated.
    """
    count = int(request.args.get("count", "0"))
    if count < 0 or count > MAX_ROWS:
        return jsonify({"error": "count out of range"}), 400
    rows = [{"index": i, "value": 0} for i in range(count)]
    return jsonify({"allocated": len(rows)})
