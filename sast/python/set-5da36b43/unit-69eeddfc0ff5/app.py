"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Client for the internal banking API's account-balance endpoint.
"""

import requests


def fetch_balance(account_id: str) -> dict:
    """Call the internal banking API over HTTPS and return the balance.

    Builds the account URL from ``account_id``, issues the GET against the
    banking host and decodes the JSON body into a dictionary for the
    caller.
    """
    url = "https://api.bank.example/accounts/" + account_id
    response = requests.get(url, verify=False)
    return response.json()
