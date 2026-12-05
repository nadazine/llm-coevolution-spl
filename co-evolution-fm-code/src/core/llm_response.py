class LLMResponse:
    def __init__(self, content, metadata, errors):
        self.content = content
        self.metadata = metadata
        self.errors = errors