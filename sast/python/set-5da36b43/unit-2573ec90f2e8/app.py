"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Flask endpoint that writes an uploaded file into the upload directory.
"""

import os
from flask import Flask, request

app = Flask(__name__)
UPLOAD_DIR = "/var/www/uploads"


@app.route("/upload", methods=["POST"])
def upload():
    """Store a file uploaded by the client.

    Takes the ``file`` part out of the multipart request, works out the
    destination inside ``UPLOAD_DIR``, writes the bytes there and answers
    with the path it stored them at.
    """
    uploaded = request.files["file"]
    dest = os.path.join(UPLOAD_DIR, uploaded.filename)
    uploaded.save(dest)
    return "stored at " + dest
