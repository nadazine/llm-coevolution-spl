#!/bin/bash

source ./src/config/.env

docker run -d --gpus all \
	-v /tmp/huggingface:/root/.cache/huggingface \
	--env HUGGING_FACE_HUB_TOKEN=$API_KEY \
	-p 8000:8000 \
	--ipc=host \
	vllm/vllm-openai:v0.7.3 \
	--model $MODEL_NAME \
	--tensor_parallel_size 4\
	--no-enable-prefix-caching