#!/bin/bash

source ./src/config/.env

RESULT_DIR="$(pwd)/results/results-code-fm"
TRUTH_DIR="$(pwd)/truth"
SFTM_BIN="$(pwd)/../my-sftm-csharp/publish/my-sftm-csharp"

declare -A EVOLUTION_MAP=(
    ["e1cb2c48772cb7425909a5938f5b1cb08cdc7bc7_ff0fce2ade593204c62930330a2831abb22f9bcc"]="E1"
    ["ff0fce2ade593204c62930330a2831abb22f9bcc_bfd769a139a94ffeef4918dd9efbda31cc426acc"]="E2"
    ["bfd769a139a94ffeef4918dd9efbda31cc426acc_b6105b1550a05844377edd59297a009b915ae696"]="E3"
    ["b6105b1550a05844377edd59297a009b915ae696_b55d065ff5b578d8b369782cf83cbf7ad5ec0d50"]="E4"
    ["b55d065ff5b578d8b369782cf83cbf7ad5ec0d50_be2a027e128c73baa59b2ff4acfa19dbd80dcc47"]="E5"
    ["be2a027e128c73baa59b2ff4acfa19dbd80dcc47_eb4858aa6cc1544e7a7de77b3547bd4d6e22eda7"]="E6"
    ["eb4858aa6cc1544e7a7de77b3547bd4d6e22eda7_f31512425de3f60bf904a353758345f18681dbe7"]="E7"
)

declare -A MODEL_MAP=(
    ["e1cb2c48772cb7425909a5938f5b1cb08cdc7bc7_ff0fce2ade593204c62930330a2831abb22f9bcc"]="model2.xml"
    ["ff0fce2ade593204c62930330a2831abb22f9bcc_bfd769a139a94ffeef4918dd9efbda31cc426acc"]="model3.xml"
    ["bfd769a139a94ffeef4918dd9efbda31cc426acc_b6105b1550a05844377edd59297a009b915ae696"]="model4.xml"
    ["b6105b1550a05844377edd59297a009b915ae696_b55d065ff5b578d8b369782cf83cbf7ad5ec0d50"]="model5.xml"
    ["b55d065ff5b578d8b369782cf83cbf7ad5ec0d50_be2a027e128c73baa59b2ff4acfa19dbd80dcc47"]="model6.xml"
    ["be2a027e128c73baa59b2ff4acfa19dbd80dcc47_eb4858aa6cc1544e7a7de77b3547bd4d6e22eda7"]="model7.xml"
    ["eb4858aa6cc1544e7a7de77b3547bd4d6e22eda7_f31512425de3f60bf904a353758345f18681dbe7"]="model8.xml"
)

for result_folder in "$RESULT_DIR"/results_*/; do
    result_folder_name=$(basename "$result_folder")
    echo "Processing result folder: $result_folder_name"
    OUTPUT_CSV="$RESULT_DIR/$result_folder_name/results.csv"
    [[ -f "$OUTPUT_CSV" ]] && rm "$OUTPUT_CSV"
    echo "evolution,model,temp,run,precision,recall,f1_score" > "$OUTPUT_CSV"
    for exp_dir in "$result_folder"*/; do
        exp_name=$(basename "$exp_dir")
        echo "Processing experiment: $exp_name"

        for run_dir in "$exp_dir"/run_*/; do
            run_name=$(basename "$run_dir")
            run_number=$(echo "$run_name" | sed 's/^run_//')
            echo "  Processing run: $run_name"

            for xml_file in "$run_dir"/*.xml; do
                [[ -f "$xml_file" ]] || continue

                filename=$(basename "$xml_file")
                commit_id=$(echo "$filename" | sed -E 's/result_(.*)\.xml/\1/')

                if [[ -n "${EVOLUTION_MAP[$commit_id]}" ]]; then
                    evolution_num=${EVOLUTION_MAP[$commit_id]}
                    model_file=${MODEL_MAP[$commit_id]}
                    truth_file="$TRUTH_DIR/$model_file"

                    if [[ "$exp_name" =~ ^temp_([0-9]+(\.[0-9]+)?)$ ]]; then
                        temperature="${BASH_REMATCH[1]}"
                        model=$MODEL_NAME
                    else
                        temperature="0.6"
                        model="$exp_name"
                    fi

                    if [[ -f "$truth_file" ]]; then
                        tmp_file=$(mktemp)
                        sed -e 's/^[ \t]*//g' \
                            -e 's/[ \t]*$//g' \
                            -e 's/[ \t]\{2,\}/ /g' \
                            -e '/^\s*$/d' "$xml_file" > "$tmp_file"
                        mv "$tmp_file" "$xml_file"

                        output=$("$SFTM_BIN" "$xml_file" "$truth_file" 2>/dev/null)
                        precision=$(echo "$output" | jq -r '.precision')
                        recall=$(echo "$output" | jq -r '.recall')
                        f1_score=$(echo "$output" | jq -r '.f1_score')

                        echo "$evolution_num,$model,$temperature,$run_number,$precision,$recall,$f1_score" >> "$OUTPUT_CSV"
                    else
                        echo "Warning: Ground truth file not found: $truth_file"
                    fi
                else
                    echo "Warning: No evolution mapping found for $xml_file"
                fi
            done
        done
    done
done

echo "Analysis completed. Results saved to $OUTPUT_CSV."
