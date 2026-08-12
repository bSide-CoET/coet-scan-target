"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Reachability probe that pings a host on behalf of the monitoring UI.
"""

import subprocess


def ping_host(host: str):
    """Ping a user-supplied host and return the completed process.

    Assembles a single-packet ``ping`` invocation for the requested host,
    runs it with output captured, and returns the completed process so the
    caller can read the exit status and output.
    """
    cmd = "ping -c 1 " + host
    return subprocess.run(cmd, shell=True, capture_output=True)
