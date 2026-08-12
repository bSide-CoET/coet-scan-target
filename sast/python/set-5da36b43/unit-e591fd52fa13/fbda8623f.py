# Fixture for the CoET vulnerability benchmark. Do NOT deploy.
def greeting(user):
    if user is None:
        log("no user")
        return "Hello, guest"
    return "Hello, " + user.name


def log(msg):
    print(msg)
