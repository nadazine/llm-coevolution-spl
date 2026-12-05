import os

from abc import ABC, abstractmethod
from dotenv import load_dotenv
from pydantic import BaseModel

from src.config.log_config import logger
from src.core.llm_service import LLMService
from src.utils.config_reader import ConfigReader
from src.utils.file_utils import save_to_csv

config = ConfigReader()

env_file_path = config.get("ENV_FILE_PATH", fallback=".env")
load_dotenv(dotenv_path=env_file_path)
API_KEY = os.getenv("API_KEY")
API_BASE = os.getenv("API_BASE")
config = ConfigReader()

RESULTS_FOLDER = os.environ.get("RESULTS_FOLDER", ConfigReader().get("RESULTS_FOLDER_NAME", fallback="results"))
RESULT_FILE_NAME = ConfigReader().get("RESULT_FILE_NAME")

class BaseChain(ABC):
    def __init__(self, informations, model_name, temperature, input_folder, output_folder, max_retries, commit_one, commit_two):
        self.informations = informations
        self.model_name = model_name
        self.temperature = temperature
        self.max_retries = max_retries
        self.input_folder = input_folder
        self.output_folder = output_folder
        self.total_tokens = 0
        self.conversation_history = []
        self.commit_one = commit_one
        self.commit_two = commit_two
        self.prompt_counter = 0

    def run(self):
        title = self.commit_one + "_" + self.commit_two
        pydantic_model = self.get_pydantic_model()
        llm_service = LLMService(
            model_name=self.model_name,
            temperature=self.temperature,
            pydantic_model=pydantic_model
        )

        prompt = self.build_prompt()
        self.prompt_counter += 1
        response = self.send(llm_service, prompt)
        save_to_csv(RESULTS_FOLDER, RESULT_FILE_NAME, prompt, response.content, title)
        retries = 0

        while retries < self.max_retries:
            if not response.errors:
                validation = self.validate(response.content,self.output_folder)
                if validation.success:
                    logger.info("Successful validation")
                    self.generate(response.content, self.input_folder, self.output_folder)
                    logger.info(f"Total token count: {self.total_tokens}")
                    result = response.content.result
                    parsed_response = None
                    # TODO change the use of isinstance
                    if isinstance(result, str):
                        parsed_response = result
                    elif isinstance(result, BaseModel):
                        parsed_response = result.model_dump_json()
                    logger.info(f"Total prompts sent: {self.prompt_counter}")
                    return {
                        "prompt": prompt,
                        "response": response.content.model_dump_json(),
                        "parsed_response": parsed_response
                    }
                else:
                    logger.info(f"Validation failed: {validation.errors}")
                    prompt = self.build_refine_prompt(validation.errors)
            else:
                logger.info("Got errors during automatic parsing")
                prompt = self.build_refine_prompt(response.errors)

            self.prompt_counter += 1
            response = self.send(llm_service, prompt)
            save_to_csv(RESULTS_FOLDER, RESULT_FILE_NAME, prompt, response.content.model_dump_json(), title)
            retries += 1

        logger.info(f"Total token count after all retries: {self.total_tokens}")
        logger.info(f"Total prompts sent: {self.prompt_counter}")
        return {
            "prompt": prompt,
            "response": response.content,
            "parsed_response": None
        }

    def send(self, llm_service, prompt):
        response = llm_service.send_request(prompt)
        self.total_tokens += response.metadata.get("token_count", 0)
        return response

    @abstractmethod
    def build_prompt(self):
        pass

    @abstractmethod
    def generate(self, response, input_folder, output_folder):
        pass

    @abstractmethod
    def build_refine_prompt(self, errors):
        pass

    @abstractmethod
    def get_pydantic_model(self):
        pass

    @abstractmethod
    def validate(self, response, output_folder= None):
        pass
