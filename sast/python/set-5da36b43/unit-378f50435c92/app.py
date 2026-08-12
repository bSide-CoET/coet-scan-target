"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Flask endpoint that deletes a financial report from the report store.
"""

from flask import Flask, request, session, jsonify

app = Flask(__name__)
reports = {}

USER_ROLES = {"alice": "admin", "bob": "member"}


@app.route("/admin/reports/<report_id>", methods=["DELETE"])
def delete_report(report_id):
    """Delete a financial report (an admin-only action).

    Establishes the caller's role, and when that role is ``admin`` drops the
    report named in the URL from the ``reports`` map and answers with the id
    it removed. Callers without the role get HTTP 403 and the store is left
    untouched.
    """
    current_user = session.get("user")
    if USER_ROLES.get(current_user) == "admin":
        reports.pop(report_id, None)
        return jsonify({"deleted": report_id})
    return jsonify({"error": "forbidden"}), 403
