"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Fetcher behind the link-preview card rendered next to pasted URLs.
"""

from urllib.parse import urlparse

import requests

ALLOWED_HOSTS = {"images.example.com", "cdn.example.com"}


def fetch_preview(url: str):
    """Fetch a user-supplied URL to build a link preview.

    Issues the GET with a five-second timeout so a slow origin cannot hold
    the worker, and returns the response for the preview builder to pull the
    title and description out of.
    """
    parsed = urlparse(url)
    if parsed.scheme != "https" or parsed.hostname not in ALLOWED_HOSTS:
        raise ValueError("URL host is not allowed")
    return requests.get(url, timeout=5)
