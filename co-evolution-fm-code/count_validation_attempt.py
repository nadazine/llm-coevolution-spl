import re
import sys

def count_validation_attempt(filepath):
    total_prompts = 0
    pattern = re.compile(r"Total prompts sent:\s*(\d+)")

    try:
        with open(filepath, 'r', encoding='utf-8') as f:
            for line in f:
                match = pattern.search(line)
                if match:
                    total_prompts += int(match.group(1))
    except Exception as e:
        print(f"Error reading {filepath} : {e}", file=sys.stderr)
        return -1
    if total_prompts==0:
        return -1
    return total_prompts-1

if __name__ == "__main__":
    if len(sys.argv) < 2:
        print("Usage: python file.py <file_folder>")
        sys.exit(1)

    log_file = sys.argv[1]
    print(count_validation_attempt(log_file))
