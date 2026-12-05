import yaml

class ConfigReader:
    def __init__(self, config_path="src/config/config.yml"):
        with open(config_path, 'r') as file:
            self.config = yaml.safe_load(file)

    def get(self, key, fallback=None):
        return self.config.get(key, fallback)
