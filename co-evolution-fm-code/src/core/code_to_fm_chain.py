import re
import xml.etree.ElementTree as ET

from src.core.base_chain import BaseChain
from pydantic import BaseModel
from src.core.code_to_fm_prompt_json import CodeToFMPromptJSON
from src.core.validation import Validation
from src.config.log_config import logger

class CodeToFM(BaseModel):
    explanations: str
    result: str

class CodeToFMChain(BaseChain):
    def build_prompt(self):
        code_to_fm_prompt = CodeToFMPromptJSON(self.informations)
        return code_to_fm_prompt.build_prompt()

    def build_refine_prompt(self, errors):
        code_to_fm_prompt = CodeToFMPromptJSON(self.informations)
        return code_to_fm_prompt.build_refine_prompt(errors)

    def generate(self, response, input_folder, output_folder):
        pass

    def get_pydantic_model(self):
        return CodeToFM


    def validate(self, response, output_folder):
        if not response.result or response.result.strip() == "":
            return Validation(
                success=False,
                errors="The 'result' field is empty. Expected a valid XML string."
            )

        logger.info(response.result)

        xml_content = response.result.strip()

        try:
            ET.fromstring(xml_content)
            return Validation(success=True, errors=None)

        except ET.ParseError as e:
            error_msg = str(e)
            match = re.search(r'line (\d+), column (\d+)', error_msg)
            if match:
                line_num = int(match.group(1))
                col_num = int(match.group(2))
                xml_lines = xml_content.splitlines()
                if 0 < line_num <= len(xml_lines):
                    context_line = xml_lines[line_num - 1]
                    marked_line = (
                            context_line[:col_num - 1]
                            + "<<PROBLEM HERE>>"
                            + context_line[col_num - 1:]
                    )

                    enhanced_msg = (
                        f"Malformed XML detected in 'result' at line {line_num}, column {col_num}:\n"
                        f"{marked_line}\n"
                        f"Original error: {error_msg}"
                    )
                else:
                    enhanced_msg = f"Malformed XML detected in 'result': {error_msg} (line {line_num} not found)"
            else:
                enhanced_msg = f"Malformed XML detected in 'result': {error_msg}"

            return Validation(success=False, errors=enhanced_msg)

        except Exception as e:
            return Validation(
                success=False,
                errors=f"Unexpected error during XML validation: {e}"
            )

