#!/bin/bash
# Script to launch all steps sequentially

source ./src/config/.env

echo "Installing Python requirements..."
pip install -r requirements.txt

check_vllm_ready() {
    echo "Waiting for vLLM to be ready at $API_BASE..."
    MAX_WAIT=120
    WAITED=0
    until curl -s "$API_BASE" > /dev/null; do
        if [ "$WAITED" -ge "$MAX_WAIT" ]; then
            echo "vLLM not ready after $MAX_WAIT seconds. Exiting."
            exit 1
        fi
        echo "vLLM not ready yet. Waiting 10s..."
        sleep 10
        WAITED=$((WAITED + 10))
    done
    echo "vLLM is ready!"
}

if pgrep -f "vllm" > /dev/null; then
    echo "vLLM is already running, skipping run_vllm.sh..."
else
    echo "Launching run_vllm..."
    bash run_vllm.sh
fi

check_vllm_ready

echo "Launching run_co_evolution_code_fm.sh..."
bash run_co_evolution_code_fm.sh

echo "Launching run_co_evolution_fm_code.sh..."
bash run_co_evolution_fm_code.sh

echo "Launching run_similarity-code-fm.sh..."
bash run_similarity-code-fm.sh

echo "Launching run_similarity-fm-code.sh..."
bash run_similarity-fm-code.sh

echo "All steps completed!"
