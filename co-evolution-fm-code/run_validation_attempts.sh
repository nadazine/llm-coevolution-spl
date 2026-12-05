#!/bin/bash

LOGS_ROOT="$(pwd)/logs"
PROMPT_COUNT_SCRIPT="$(pwd)/count_validation_attempt.py"

for log_subdir in "$LOGS_ROOT"/*/; do
    echo "Processing $log_subdir"

    find "$log_subdir" -type d -name "run_*" | while read -r run_dir; do
        e_index=1
        run=$(basename "$run_dir")
        run_number=$(echo "$run" | sed 's/^run_//')
        model=$(basename "$(dirname "$run_dir")")

        find "$run_dir" -type f -name "app.*.log" | sort | while read -r log_file; do
            validation_attempt=$(python3 "$PROMPT_COUNT_SCRIPT" "$log_file")
            OUTPUT_CSV="$LOGS_ROOT/$log_subdir/results.csv"
            [[ -f "$OUTPUT_CSV" ]] && rm "$OUTPUT_CSV"
            echo "evolution,validation_attempt,model,run" > "$OUTPUT_CSV"

            if [[ "$validation_attempt" -ne -1 ]]; then
                echo "E$e_index,$validation_attempt,$model,$run_number" >> "$OUTPUT_CSV"
            else
                echo "Ignored (validation_attempt = -1)"
            fi
            ((e_index++))
        done
    done
done

echo "Log analysis completed. Results saved to $OUTPUT_CSV."
