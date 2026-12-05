from src.core.prompt import Prompt

class CodeToFMPromptJSON(Prompt):
    def build_prompt(self):
        prompt = (
            "# Task:\n"
            "- Analyze the given code changes and co-evolve the feature model with it.\n"
            "# Input:\n"
            f"- Code Diff:\n{self.informations['code_diff']}\n"
            f"- Commit Metadata:\n- Commit Name: {self.informations['meta_data']['commit']}\n"
            f"- Original Feature Model:\n{self.informations['fm1']}\n"
            "# Output:\n"
            "- Return your output as a valid JSON object with the following structure:\n"
            "{\n"
            "  \"explanations\": \"[Brief explanation for the co-evolution decisions]\",\n"
            "  \"result\": \"[The feature model in valid XML format]\n"
            "}\n"
        )
        return prompt