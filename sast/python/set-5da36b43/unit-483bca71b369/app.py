"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Fetcher behind the link-preview card rendered next to pasted URLs.
"""

import requests


def fetch_preview(url: str):
    """Fetch a user-supplied URL to build a link preview.

    Issues the GET with a five-second timeout so a slow origin cannot hold
    the worker, and returns the response for the preview builder to pull the
    title and description out of.
    """
    return requests.get(url, timeout=5)
