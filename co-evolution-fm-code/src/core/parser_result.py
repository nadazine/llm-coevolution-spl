class ParserResult:
    def __init__(self, result=None, errors=None):
        self.result = result
        self.errors = errors or []

    def is_success(self):
        return len(self.errors) == 0
