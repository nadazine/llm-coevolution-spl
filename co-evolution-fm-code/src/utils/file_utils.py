import re

from src.config.log_config import logger
from src.utils.config_reader import ConfigReader

import difflib
import pandas as pd
import os

config = ConfigReader()

feature_model_name = config.get("FEATURE_MODEL_NAME", fallback="model.xml")

def save_to_csv(folder, filename, prompt, result, title):
    os.makedirs(folder, exist_ok=True)
    csv_file_path = os.path.join(folder, f"{filename}.csv")

    row = {
        "commits": title if title is not None else "",
        "prompt": prompt if prompt is not None else "",
        "result": result if result is not None else ""
    }
    df = pd.DataFrame([row])

    #.replace("\n", " ").replace("\r", " ")

    if os.path.exists(csv_file_path):
        df.to_csv(csv_file_path, mode='a', header=False, index=False, encoding="utf-8")
    else:
        df.to_csv(csv_file_path, index=False, encoding="utf-8")

    logger.info(f"Saved file to {csv_file_path}")

def save_to_xml(folder, filename, content, title):
    os.makedirs(folder, exist_ok=True)

    file_path = os.path.join(folder, f"{filename}_{title}.xml")
    with open(file_path, "w", encoding="utf-8") as file:
        file.write(content + "\n")

    logger.info(f"XML file saved: {file_path}")
    return file_path

def save_to_txt(folder, filename, content, title):
    os.makedirs(folder, exist_ok=True)

    file_path = os.path.join(folder, f"{filename}_{title}.txt")
    with open(file_path, "w", encoding="utf-8") as file:
        file.write(content + "\n")

    logger.info(f"TXT file saved: {file_path}")
    return file_path

def get_fm_diff(fm1_path, fm2_path):
    if not os.path.exists(fm1_path) or not os.path.exists(fm2_path):
        logger.error(f"One or both feature model files do not exist: {fm1_path}, {fm2_path}")
        return None
    try:
        with open(fm1_path, 'r', encoding='utf-8') as file1, open(fm2_path, 'r', encoding='utf-8') as file2:
            fm1_lines = file1.readlines()
            fm2_lines = file2.readlines()

        diff = difflib.unified_diff(fm1_lines, fm2_lines, fromfile=fm1_path, tofile=fm2_path, lineterm='')

        diff_output = ''.join(diff)

        if not diff_output.strip():
            return None

        return diff_output

    except Exception as e:
        logger.error(f"Error computing feature model diff: {e}")
        return None

def remove_useless_characters(text):
    text = re.sub(r'\n{2,}', '\n', text)
    text = text.strip()
    text = re.sub(r'\s+', ' ', text)
    return text

