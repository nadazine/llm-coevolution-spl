import os

from src.core.base_chain import BaseChain
from src.core.fm_to_code_generation_json import FMToCodeGenerationJSON
from pydantic import BaseModel
from typing import List, Optional
from src.core.fm_to_code_prompt_json import FMToCodePromptJSON
from src.core.validation import Validation


class FileContent(BaseModel):
    file: str
    content: Optional[str] = None

class CodeEvolutionResult(BaseModel):
    new_classes: List[FileContent]
    modified_classes: List[FileContent]
    removed_classes: List[FileContent]

class FMToCode(BaseModel):
    explanations: str
    result: CodeEvolutionResult


class FMToCodeChain(BaseChain):
    def build_prompt(self):
        fm_to_code_prompt = FMToCodePromptJSON(self.informations)
        return fm_to_code_prompt.build_prompt()

    def build_refine_prompt(self, errors):
        fm_to_code_prompt = FMToCodePromptJSON(self.informations)
        return fm_to_code_prompt.build_refine_prompt(errors)

    def generate(self, response, input_folder, output_folder):
        return FMToCodeGenerationJSON().generate(response,input_folder, output_folder)

    def get_pydantic_model(self):
        return FMToCode


    def is_valid_path(self, path, output_folder):
        try:
            file_path = os.path.abspath(os.path.join(output_folder, path))
            output_folder_abs = os.path.abspath(output_folder)

            if not file_path.startswith(output_folder_abs):
                return False

            dir_path = os.path.dirname(file_path)
            while not os.path.exists(dir_path):
                dir_path = os.path.dirname(dir_path)

            return os.access(dir_path, os.W_OK)

        except Exception as e:
            return False


    def validate(self, response, output_folder):
        errors = []

        if not response.result:
            return Validation(False, "'result' is missing from the response.")

        for section_name in ["new_classes", "modified_classes"]:
            files = getattr(response.result, section_name, [])
            for file_obj in files:
                file_path = file_obj.file
                content = file_obj.content

                file_is_empty = not file_path or not file_path.strip()
                content_is_empty = not content or not content.strip()

                if file_is_empty and content_is_empty:
                    continue

                if file_is_empty and not content_is_empty:
                    errors.append(f"Missing file path for a content block in '{section_name}'.")
                elif not file_is_empty and content_is_empty:
                    errors.append(f"File '{file_path}' in '{section_name}' has empty content.")
                elif not self.is_valid_path(file_path, output_folder):
                    errors.append(f"File path '{file_path}' in '{section_name}' is not valid or safe.")

        for removed_file in response.result.removed_classes or []:
            file_path = removed_file.file
            if file_path and file_path.strip() and not self.is_valid_path(file_path, output_folder):
                errors.append(f"File path '{file_path}' in 'removed_classes' is not valid or safe.")

        if errors:
            error_message = "\n".join(errors)
            return Validation(False, f"Issues found in code generation output:\n{error_message}")

        return Validation(True, None)


