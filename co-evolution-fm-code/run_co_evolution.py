import sys
import argparse
import os
from src.config.log_config import logger
from src.core.code_to_fm_chain import CodeToFMChain
from src.core.data_extractor import DataExtractor
from src.core.fm_to_code_chain import FMToCodeChain
from src.core.git_service import GitService
from src.utils.config_reader import ConfigReader
from src.utils.file_utils import save_to_xml

config = ConfigReader()

RESULTS_FOLDER = os.environ.get("RESULTS_FOLDER", ConfigReader().get("RESULTS_FOLDER_NAME", fallback="results"))
LOG_DIRECTORY = os.environ.get("LOGS_FOLDER", ConfigReader().get("LOG_DIRECTORY", fallback="logs"))
MAX_RETRIES = int(ConfigReader().get("MAX_RETRIES", fallback=3))
RESULT_FILE_NAME = ConfigReader().get("RESULT_FILE_NAME")
os.makedirs(RESULTS_FOLDER, exist_ok=True)
os.makedirs(LOG_DIRECTORY, exist_ok=True)

def parse_arguments():
    parser = argparse.ArgumentParser(description="Co-evolution of the code and the feature model with LLM")
    parser.add_argument("--modelname", type=str, help="LLM model name", required=True)
    parser.add_argument("--temperature", type=float, help="LLM model temperature")
    parser.add_argument("--folder", type=str, help="Folder with the GitHub project", required=True)
    parser.add_argument("--commitone", type=str, help="First commit to compare", required=True)
    parser.add_argument("--committwo", type=str, help="Second commit to compare", required=True)
    parser.add_argument("--direction", type=str, choices=["code_diff", "fm_diff"], help="Direction to co-evoluate", required=True)
    return parser.parse_args()

def start_co_evolution(args):
    title = args.commitone + "_" + args.committwo
    data_extractor = DataExtractor(args.folder)
    input_folder = args.folder+"-"+args.commitone
    output_folder = os.path.join(RESULTS_FOLDER, title)
    if args.direction == "code_diff":
        informations = data_extractor.extract_code_to_fm_data(args.commitone, args.committwo)
        process = CodeToFMChain(informations = informations,model_name=args.modelname, temperature=args.temperature, max_retries=MAX_RETRIES,input_folder=input_folder, output_folder=output_folder, commit_one= args.commitone, commit_two= args.committwo)
        result = process.run()
        if result and result["parsed_response"]:
            save_to_xml(RESULTS_FOLDER, RESULT_FILE_NAME, result["parsed_response"], title)
        else:
            save_to_xml(RESULTS_FOLDER, RESULT_FILE_NAME, "", title)

    else:
        #args.direction == "fm_diff":
        informations = data_extractor.extract_fm_to_code_data(args.commitone, args.committwo)
        process = FMToCodeChain(informations = informations,model_name=args.modelname, temperature=args.temperature, max_retries=MAX_RETRIES,input_folder=input_folder, output_folder=output_folder, commit_one= args.commitone, commit_two= args.committwo)
        process.run()


def main():
    args = parse_arguments()
    if not os.path.isdir(args.folder):
        logger.error(f"{args.folder} does not exist.")
        sys.exit(1)

    git_service = GitService(args.folder)

    commit_one_date = git_service.get_commit_date(args.commitone)
    commit_two_date = git_service.get_commit_date(args.committwo)

    if commit_two_date < commit_one_date:
        logger.error(f"Commit two {args.committwo} is older than commit one {args.commitone}.")
        sys.exit(1)

    logger.info("Application started.")
    try:
        start_co_evolution(args)
    except Exception as e:
        logger.error(f"Error during co-evolution: {e}")

if __name__ == "__main__":
    main()