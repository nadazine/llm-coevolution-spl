import os
import shutil
import re
from src.config.log_config import logger

class FmToCodeGeneration:
    @staticmethod
    def generate(parsed_response, input_folder, output_folder):
        if os.path.exists(output_folder):
            shutil.rmtree(output_folder)
        shutil.copytree(input_folder, output_folder)

        errors = []

        remove_files = re.findall(r'<remove>\s*// Filename: (.*?)\s*</remove>', parsed_response)
        for f in remove_files:
            full_path = os.path.join(output_folder, f.strip())
            try:
                os.remove(full_path)
                logger.info(f"Removed: {full_path}")
            except Exception as e:
                errors.append(f"Error removing {f}: {e}")

        code_blocks = re.findall(r'<code>(.*?)</code>', parsed_response, re.DOTALL)
        for block in code_blocks:
            filename_match = re.search(r'Filename: (.*)', block)
            if not filename_match:
                errors.append("Missing filename in code block")
                continue

            filename = filename_match.group(1).strip()
            file_path = os.path.join(output_folder, filename)
            os.makedirs(os.path.dirname(file_path), exist_ok=True)
            try:
                with open(file_path, "w") as f:
                    f.write(block.strip())
                logger.info(f"Written: {file_path}")
            except Exception as e:
                errors.append(f"Error writing {filename}: {e}")

        return errors
