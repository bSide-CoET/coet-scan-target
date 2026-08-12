"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Client for the payments API's charge endpoint, used by the checkout service
to capture a payment once an order is confirmed.
"""

import os

import requests

API_ENDPOINT = "https://api.example.com/v1/charges"


def create_charge(amount_cents: int):
    """Submit a charge to the payments API.

    Builds the bearer authorization header from the service's API key and
    posts the charge amount, in cents, to the charges endpoint.
    """
    api_key = os.environ["PAYMENTS_API_KEY"]
    headers = {"Authorization": "Bearer " + api_key}
    return requests.post(API_ENDPOINT, json={"amount": amount_cents}, headers=headers)
