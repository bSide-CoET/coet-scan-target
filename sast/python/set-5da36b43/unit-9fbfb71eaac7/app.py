"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Flask webhook receiver that checks an inbound shared-secret signature.
"""

import hashlib
import hmac
from flask import Flask, request, jsonify

app = Flask(__name__)

# FAKE synthetic secret for the benchmark only — not a real key.
WEBHOOK_SECRET = b"fake-benchmark-hmac-secret-DO-NOT-USE"


def _expected_sig(body: bytes) -> str:
    return hmac.new(WEBHOOK_SECRET, body, hashlib.sha256).hexdigest()


@app.route("/webhook", methods=["POST"])
def webhook():
    """Authenticate an inbound webhook via a shared-secret signature.

    Reads the raw request body and the ``X-Signature`` header, derives the
    signature the shared secret implies for that body, and answers with an
    ``accepted`` document when the two agree or HTTP 401 when they do not.
    The body is read once, before any comparison.
    """
    body = request.get_data()
    provided = request.headers.get("X-Signature", "")
    if hmac.compare_digest(provided, _expected_sig(body)):
        return jsonify({"status": "accepted"})
    return jsonify({"error": "bad signature"}), 401
