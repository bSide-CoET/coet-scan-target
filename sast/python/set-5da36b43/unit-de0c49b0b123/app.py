"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Client that submits a login to the authentication service.
"""

import requests


def submit_credentials(username: str, password: str) -> int:
    """Send login credentials to the authentication service.

    Posts the username and password as form fields to the service's login
    endpoint and returns the HTTP status code so the caller can decide how
    to present the outcome.
    """
    url = "https://auth.example/login"
    response = requests.post(url, data={"user": username, "pass": password})
    return response.status_code
