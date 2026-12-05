import subprocess
from src.config.log_config import logger

class GitUtils:
    @staticmethod
    def run_git_command(command, cwd):
        try:
            result = subprocess.run(command, cwd=cwd, stdout=subprocess.PIPE, stderr=subprocess.PIPE, text=True, encoding='latin1', check=True)
            return result.stdout.strip()

        except Exception as e:
            logger.error(f"An error occurred while running the git command: {str(e)}")
            return None
