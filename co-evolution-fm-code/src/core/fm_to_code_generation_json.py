import os
import shutil
from pathlib import Path
from src.config.log_config import logger

class FMToCodeGenerationJSON:
    @staticmethod
    def generate(parsed_response, input_folder, output_folder):
        input_folder = Path(input_folder).resolve()
        output_folder = Path(output_folder).resolve()

        if output_folder.exists():
            shutil.rmtree(output_folder)
        shutil.copytree(input_folder, output_folder)

        result = parsed_response.result
        errors = []

        for item in result.removed_classes:
            filepath = output_folder / item.file
            try:
                os.remove(filepath)
                logger.info(f"Removed: {filepath}")
            except Exception as e:
                errors.append(f"Error removing {filepath}: {e}")

        for category in ["new_classes", "modified_classes"]:
            for item in getattr(result, category):
                filepath = output_folder / item.file
                content = item.content if item.content else ""
                os.makedirs(filepath.parent, exist_ok=True)
                try:
                    with open(filepath, "w") as f:
                        f.write(content.strip())
                    logger.info(f"Written ({category[:-1]}): {filepath}")
                except Exception as e:
                    errors.append(f"Error writing {filepath}: {e}")

        return errors
