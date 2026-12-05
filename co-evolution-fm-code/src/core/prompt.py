from abc import ABC, abstractmethod


class Prompt(ABC):
    def __init__(self, informations):
        self.informations = informations

    @abstractmethod
    def build_prompt(self):
        pass

    def build_refine_prompt(self, errors):
        refined_prompt = (
        "- The previous response had errors. Please refine your answer based on the issues below, and regenerate the entire response again."
        "# Issues:\n"
        f"{errors}"
        )
        return refined_prompt