import logging
import os
import datetime

from src.utils.config_reader import ConfigReader

config = ConfigReader()

log_directory = os.environ.get("LOGS_FOLDER", config.get("LOG_DIRECTORY", fallback="logs"))

log_base_name = config.get("LOG_FILE_NAME", fallback="app.log")
timestamp = datetime.datetime.now().strftime("%Y-%m-%d_%H-%M-%S")
log_file = os.path.join(log_directory, f"{log_base_name}_{timestamp}.log")

if not os.path.exists(log_directory):
    os.makedirs(log_directory)

logging.basicConfig(
    filename=log_file,
    level=logging.INFO,
    format="%(asctime)s - %(levelname)s - %(message)s",
    datefmt="%Y-%m-%d %H:%M:%S",
)

logger = logging.getLogger(__name__)