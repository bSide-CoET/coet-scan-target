# Fixture for the CoET vulnerability benchmark. Do NOT deploy.
def format_status(code):
    label = "unknown"
    label = lookup(code)
    return label


def lookup(code):
    return {200: "ok", 404: "missing"}.get(code, "error")
