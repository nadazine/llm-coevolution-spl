#!/bin/bash

source ./src/config/.env

FOLDER="$(pwd)/../case-study/robocode-case-study-final"

#TEMPERATURES=(0.0 0.2 0.5 0.8 1.0)
TEMPERATURES=(0.0 0.2)
MODELS=$MODEL_NAME
NUM_RUNS=3
COMMITS=("e1cb2c48772cb7425909a5938f5b1cb08cdc7bc7" \
         "ff0fce2ade593204c62930330a2831abb22f9bcc" \
         "bfd769a139a94ffeef4918dd9efbda31cc426acc" \
         "b6105b1550a05844377edd59297a009b915ae696" \
         "b55d065ff5b578d8b369782cf83cbf7ad5ec0d50" \
         "be2a027e128c73baa59b2ff4acfa19dbd80dcc47" \
         "eb4858aa6cc1544e7a7de77b3547bd4d6e22eda7" \
         "f31512425de3f60bf904a353758345f18681dbe7"
         )

TIMESTAMP=$(date +%Y-%m-%d_%H-%M-%S)
RESULTS_ROOT_DIR="results/results-code-fm"
LOGS_ROOT_DIR="logs"
RESULTS_DIR="$RESULTS_ROOT_DIR/results_$TIMESTAMP"
LOGS_DIR="$LOGS_ROOT_DIR/logs_$TIMESTAMP"
mkdir -p "$RESULTS_DIR" "$LOGS_DIR"

LOG_FILE="$LOGS_DIR/exec.log"
exec > "$LOG_FILE" 2>&1

if [ ! -f "requirements.txt" ]; then
    echo "Error: Cannot find requirements file"
    exit 1
fi

pip3 install -r requirements.txt > "$LOGS_DIR/pip_install.log" 2>&1

if [ ! -f "run_co_evolution.py" ]; then
    echo "Error: Cannot find main file"
    exit 1
fi

run_experiment() {
    local VAR_TYPE=$1
    local VAR_VALUE=$2
    local FLAG=$3

    BASE_VAR_TYPE="${VAR_TYPE##*/}"
    BASE_VAR_VALUE="${VAR_VALUE##*/}"
    EXPERIMENT_RESULTS_DIR="$RESULTS_DIR/${BASE_VAR_TYPE}_${BASE_VAR_VALUE}"
    EXPERIMENT_LOGS_DIR="$LOGS_DIR/${BASE_VAR_TYPE}_${BASE_VAR_VALUE}"
    mkdir -p "$EXPERIMENT_RESULTS_DIR" "$EXPERIMENT_LOGS_DIR"

    local experiment_time=0

    if [ ${#COMMITS[@]} -lt 2 ]; then
        echo "Not enough commit to compare"
        return 1
    fi

    for ((j=1; j<=NUM_RUNS; j++)); do
        echo "Run number $j"

        for ((i=0; i<$((${#COMMITS[@]} - 1)); i++)); do
            COMMIT_ONE="${COMMITS[i]}"
            COMMIT_TWO="${COMMITS[i+1]}"
            echo "Starting co evolution of commits: $COMMIT_ONE → $COMMIT_TWO"

            RUN_RESULTS_DIR="$EXPERIMENT_RESULTS_DIR/run_$j"
            RUN_LOGS_DIR="$EXPERIMENT_LOGS_DIR/run_$j"
            mkdir -p "$RUN_RESULTS_DIR" "$RUN_LOGS_DIR"

            start_time=$(date +%s)

            RESULTS_FOLDER="$RUN_RESULTS_DIR"
            LOGS_FOLDER="$RUN_LOGS_DIR"

            if [ "$VAR_TYPE" = "model" ]; then
                RESULTS_FOLDER="$RESULTS_FOLDER" LOGS_FOLDER="$LOGS_FOLDER" \
                python3 run_co_evolution.py --modelname "$MODELS" --folder "$FOLDER" \
                --commitone "$COMMIT_ONE" --committwo "$COMMIT_TWO" --direction "code_diff" > "$RUN_LOGS_DIR/run_test.log" 2>&1
            else
                RESULTS_FOLDER="$RESULTS_FOLDER" LOGS_FOLDER="$LOGS_FOLDER" \
                python3 run_co_evolution.py "$FLAG" "$VAR_VALUE" --folder "$FOLDER" \
                --commitone "$COMMIT_ONE" --committwo "$COMMIT_TWO" --direction "code_diff" --modelname "$MODELS" > "$RUN_LOGS_DIR/run_test.log" 2>&1
            fi

            end_time=$(date +%s)
            run_time=$((end_time - start_time))
            experiment_time=$((experiment_time + run_time))

            echo "Run $j for ($COMMIT_ONE, $COMMIT_TWO) completed in $run_time seconds."
        done
    done

    echo "Total time for $VAR_TYPE=$VAR_VALUE: $experiment_time seconds."
}


for TEMP in "${TEMPERATURES[@]}"; do
    run_experiment "temp" "$TEMP" "--temperature"
done

for MODEL in "${MODELS[@]}"; do
    run_experiment "model" "$MODEL" "--modelname"
done


echo "All experiments completed. Results saved in $RESULTS_DIR and logs in $LOGS_DIR."

# Gestion des logs
echo "Checking and compressing old log directories..."
LOG_DIR="$(pwd)/logs"

if [ -d "$LOG_DIR" ]; then
    find "$LOG_DIR" -mindepth 1 -maxdepth 1 -type d -mtime +7 | while read OLDEST_LOG_DIR; do
        ARCHIVE_NAME="${OLDEST_LOG_DIR}.tar.gz"

        tar -czf "$ARCHIVE_NAME" -C "$(dirname "$OLDEST_LOG_DIR")" "$(basename "$OLDEST_LOG_DIR")"

        if [ $? -eq 0 ]; then
            echo "Compressed: $ARCHIVE_NAME"
            rm -rf "$OLDEST_LOG_DIR"
            echo "Original folder deleted: $OLDEST_LOG_DIR"
        else
            echo "Compression failed for: $OLDEST_LOG_DIR"
        fi
    done
else
    echo "Log directory not found."
fi