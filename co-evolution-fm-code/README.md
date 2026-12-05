# LLM-based Co-Evolution of Configurable Systems

This project enables **automated co-evolution of feature models and source code** using **Large Language Models (LLMs)**. It automates bidirectional transformations:
- From **Code to Feature Model**
- From **Feature Model to Code**

The approach is evaluated on the **RobocodeSPL** case study and uses the **SFTM** algorithm to assess the quality of co-evolution. The results discussed in the paper are in the `results` folder

## Requirements

To run this project, ensure the following dependencies are installed:

* [Python 3.9.2+](https://www.python.org/)
* [Docker](https://www.docker.com/)

### Hardware

Our experiments were conducted on a node provided by the [Grid5000](https://www.grid5000.fr/) platform, with the following specifications:

* **CPU**: AMD EPYC 7513 (Zen 3)
* **Memory**: 512GiB RAM
* **GPU**: 4× NVIDIA A100-SXM4-40GB (40GiB each)
* **OS**: Debian 11 (Bullseye), Linux kernel 5.10.0-28-amd64

Below is the list of LLMs tested in our study, with their respective families and parameter sizes:

| **LLM Model**                  | **Model Family** | **Size** |
| ------------------------------ | ---------------- | ----- |
| `Phi-3-mini-128k-instruct`     | microsoft        | 3.82B |
| `Qwen2.5-Coder-7B-Instruct`    | qwen             | 7.62B |
| `Llama-3.1-8B-Instruct`        | meta-llama       | 8.03B |
| `DeepSeek-R1-Distill-Qwen-14B` | deepseek-ai      | 14.8B |
| `Qwen2.5-Coder-14B-Instruct`   | qwen             | 14.8B |
| `Qwen2.5-Coder-32B-Instruct`   | qwen             | 32.8B |

You are free to use any LLM, but ensure to choose the model size based on your hardware. 

## Setup

### 1. Environment Configuration

Create a `.env` file in src/config with your API credentials and model info and edit the file:

```env
API_KEY=Your_API_KEY
API_BASE=Your_API_BASE (e.g. "http://localhost:8000/v1")
MODEL_NAME=Your_MODEL_NAME (e.g. "Qwen/Qwen2.5-Coder-7B-Instruct")
```

You can find the full model name of your chosen LLM on [Hugging Face](https://huggingface.co/) and generate the API key from the same site.

### 2. Launch the Full Pipeline

```bash
bash run_co_evolution.sh
```

This will:

* Launch the LLM using VLLM
* Perform co-evolution in both directions
* Compute similarity metrics with SFTM
* Save results to the `results/` folder

## Detailed Usage

You can also execute steps individually:

```bash
# Start LLM
bash run_vllm.sh

# Co-evolution: Code -> Feature Model
bash run_co_evolution_code_fm.sh

# Co-evolution: Feature Model -> Code
bash run_co_evolution_fm_code.sh

# Similarity co-evolution Code -> Feature Model
bash run_similarity-code-fm.sh

# Similarity co-evolution Feature Model -> Code
bash run_similarity-fm-code.sh
```

## Expected Output

After execution, the results will be available in either the `results/results-code-fm` or `results/results-fm-code` directory, depending on the selected co-evolution direction.
Each of these directories will contain multiple subfolders, based on the parameters set in the `run_co_evolution_code_fm.sh` and `run_co_evolution_fm_code.sh` scripts — such as the number of runs, temperatures, models, etc.
Inside each main folder, you’ll also find a `results.csv` file. This file contains the final metrics computed using the SFTM algorithm for all the different configurations.

## Dataset: RobocodeSPL

The case study is based on [RobocodeSPL](https://github.com/but4reuse/RobocodeSPL_teaching), adapted in the `../case-study/` folder. It includes **7 versions** of the SPL:
For full details, see [`case-study/README.md`](../case-study/README.md).

## Similarity Tool: SFTM

We use [SFTM (Similarity-based Flexible Tree Matching)](https://github.com/lssol/sftm-csharp) to assess the similarity of feature models and code before and after evolution.
SFTM is included under `../my-sftm-csharp/`. For full details, see [`my-sftm-csharp/README.md`](../my-sftm-csharp/README.md).

## Citation

If you use this project in your research, please cite the following paper:

```bibtex
@inproceedings{zine2025llm,
  title={LLM-based Co-Evolution of Configurable Software Systems},
  author={Zine, Nada and Quinton, Cl{\'e}ment and Rouvoy, Romain},
  booktitle={SPLC'25 – International Systems and Software Product Line Conference},
  year={2025}
}
```

## Contact

For any questions, please contact:
[nada.zine@inria.fr](mailto:nada.zine@inria.fr)