import os

from openai import OpenAI
from pydantic import ValidationError

from src.core.llm_response import LLMResponse
from src.utils.config_reader import ConfigReader
from src.config.log_config import logger

config = ConfigReader()

class LLMService:
    def __init__(self, model_name, temperature, pydantic_model):
        api_key = os.getenv("API_KEY")
        api_base = os.getenv("API_BASE")
        self.client = OpenAI(
            api_key=api_key,
            base_url=api_base,
            timeout=300
        )
        self.pydantic_model = pydantic_model
        self.model_name = model_name
        self.temperature = temperature
        self.conversation_history = []

        model_provider = model_name.split("/")[0]
        self.use_system_message = config.get(model_provider.upper() + "_SYSTEM_MESSAGE_USE", fallback=True)
        message = (
            "# Role \n"
            "- You are an AI assistant specialized in the co-evolution of feature models and their corresponding code"
        )
        role = "system" if self.use_system_message else "user"
        self.update_conversation_history(role, message)

    def update_conversation_history(self, role, content):
        self.conversation_history.append({"role": role, "content": content})

    def send_request(self, prompt):
        self.update_conversation_history("user", prompt)

        params = {
            "model": self.model_name,
            "messages": self.conversation_history,
            "extra_body": {"guided_json": self.pydantic_model.model_json_schema()}
        }
        if self.temperature is not None:
            logger.info(f"With temperature:" + str(self.temperature))
            params["temperature"] = self.temperature

        chat_response = self.client.chat.completions.create(**params)

        generated_text = chat_response.choices[0].message.content
        usage = chat_response.usage

        self.update_conversation_history("assistant", generated_text)
        logger.info("Response received from LLM.")

        metadata = {
            "token_count": usage.total_tokens,
            "prompt_tokens": usage.prompt_tokens,
            "completion_tokens": usage.completion_tokens
        }

        parsed_object = None
        errors = None

        try:
            parsed_object = self.pydantic_model.model_validate_json(generated_text)
            logger.info(f"Response parsed")
        except ValidationError as e:
            logger.error(f"Failed to validate response: {e}")
            errors = f"Failed to validate response: {e}"

        return LLMResponse(content=parsed_object, metadata=metadata,errors=errors)