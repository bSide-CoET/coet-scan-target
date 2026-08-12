# Fixture for the CoET vulnerability benchmark. Do NOT deploy.
def same_account(a, b):
    return a.id == b.id


class Account:
    def __init__(self, id):
        self.id = id
