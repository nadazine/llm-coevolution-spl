import subprocess
import sys

from src.config.log_config import logger
from src.utils.config_reader import ConfigReader
from src.utils.git_utils import GitUtils

config = ConfigReader()

FEATURE_MODEL_NAME = ConfigReader().get("FEATURE_MODEL_NAME", fallback="model.xml")

class GitService:
    def __init__(self, project_root_path):
        self.project_root_path = project_root_path

    def get_metadata(self, commit_one, commit_two):
        metadata = {}
        try:
            commit_message = self.get_commits_between(commit_one, commit_two)
            metadata["commit"] = commit_message.strip()
        except Exception as e:
            print(f"Error retrieving commit message: {e}")
            metadata["commit"] = "Unknown"

        return metadata

    def get_commits_between(self, commit_one, commit_two):
        command = ['git', 'log', '--format=%B', f'{commit_one}..{commit_two}']
        return GitUtils.run_git_command(command, cwd=self.project_root_path).strip()

    def get_project_structure(self, commit):
        command = ['git', 'ls-tree', '-r', '--name-only', commit]
        return GitUtils.run_git_command(command, cwd=self.project_root_path).splitlines()

    def get_most_recent_commit(self, commits):
        try:
            commits_ordered = subprocess.check_output(
                ["git", "-C", self.project_root_path, "log", "--pretty=format:%H", "--reverse"],
                universal_newlines=True
            ).splitlines()
        except subprocess.CalledProcessError:
            logger.error(f"Error getting commits from: {self.project_root_path}")
            return None

        for commit in commits_ordered:
            for c in commits:
                if commit == c:
                    return commit
        return None

    def get_commit_date(self, commit_hash):
        try:
            result = subprocess.run(
                ["git", "-C", self.project_root_path, "show", "-s", "--format=%ci", commit_hash],
                stdout=subprocess.PIPE,
                stderr=subprocess.PIPE,
                text=True,
                check=True
            )
            return result.stdout.strip()
        except subprocess.CalledProcessError as e:
            logger.error(f"Error when getting the date of the commit {commit_hash}: {e}")
            sys.exit(1)

    def get_diff_between_commits(self, commit_one, commit_two):
        try:
            command = ['git', 'diff', commit_one, commit_two, '--', ':(exclude)'+ FEATURE_MODEL_NAME]
            diff_output = GitUtils.run_git_command(command, cwd=self.project_root_path)
            return diff_output
        except Exception as e:
            logger.error(f"Error retrieving diff between {commit_one} and {commit_two}: {e}")
            return None

    def get_fm(self, commit):
        try:
            command = ["git", "show", f"{commit}:{FEATURE_MODEL_NAME}"]
            fm_content = GitUtils.run_git_command(command, cwd=self.project_root_path)
            return fm_content
        except Exception as e:
            logger.error(f"Error when getting fm1 {commit}: {e}")
            return None

    def get_fm_diff(self, commit_one, commit_two):
        try:
            command = ["git", "diff", commit_one, commit_two, "--", FEATURE_MODEL_NAME]
            fm_diff = GitUtils.run_git_command(command, cwd=self.project_root_path)
            return fm_diff
        except Exception as e:
            logger.error(f"Error when getting fm diff between {commit_one} and {commit_two}: {e}")
            return None
