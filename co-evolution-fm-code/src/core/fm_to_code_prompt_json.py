from src.core.prompt import Prompt

class FMToCodePromptJSON(Prompt):
    def build_prompt(self):
        prompt = (
            "# Task:\n"
            "- Analyze the given feature model changes and co-evolve the code with it.\n"
            "# Input:\n"
            "- Project structure before modifications:\n"
            f"{self.informations['project_structure']}\n"
            "- Feature model diff:\n"
            f"{self.informations['fm_diff']}\n"
            "- Commit metadata:\n"
            f"{self.informations['meta_data']['commit']}\n"
            "# Instructions:\n"
            "- All Java code must be fully functional and ready to be integrated.\n"
            "- Only include classes relevant to the feature model diff.\n"
            "# Output:\n"
            "- Return your output as a valid JSON object with the following structure:\n"
            "{\n"
            "  \"explanations\": \"[Brief reasoning for the co-evolution decisions]\",\n"
            "  \"result\": {\n"
            "    \"new_classes\": [\n"
            "      {\"file\": \"path/to/NewClass1.java\", \"content\": \"[Full content of the new class]\"}\n"
            "    ],\n"
            "    \"modified_classes\": [\n"
            "      {\"file\": \"path/to/ModifiedClass1.java\", \"content\": \"[Full updated content of the class]\"}\n"
            "    ],\n"
            "    \"removed_classes\": [\n"
            "      {\"file\": \"path/to/RemovedClass1.java\"}\n"
            "    ]\n"
            "  }\n"
            "}\n"
            "# Examples:\n"
            "- Example of code from the project before the evolution:\n"
            f"{self.informations['c1']}\n"
        )
        return prompt
