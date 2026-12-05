# LLM-based Co-Evolution of Configurable Software Systems

[![Paper](https://img.shields.io/badge/SPLC'25-paper-b31b1b.svg)](https://anr.hal.science/hal-05090995/)
[![DOI](https://img.shields.io/badge/Zenodo-10.5281%2Fzenodo.15635260-blue.svg)](https://doi.org/10.5281/zenodo.15635260)
[![License: MIT](https://img.shields.io/badge/License-MIT-green.svg)](LICENSE)
![Python 3.10+](https://img.shields.io/badge/python-3.10%2B-blue.svg)

Code, dataset and results for the paper **"LLM-based Co-Evolution of Configurable Software Systems"**, published at the *29th ACM International Systems and Software Product Line Conference (SPLC 2025)*, A Coruña, Spain ([DOI 10.1145/3744915.3748460](https://doi.org/10.1145/3744915.3748460)).

## TL;DR

Software product lines use a **feature model (FM)** to describe their variability. When the system evolves, the FM and the source code must **co-evolve**: doing it by hand is tedious and error-prone, and little automated support exists.

We study the extent to which open-source **LLMs** can automate this co-evolution, in **both directions**:

- **Code → FM**: the source code changed between two versions; the LLM updates the feature model accordingly.
- **FM → code**: the feature model changed; the LLM generates the corresponding code template (file creation, renaming, deletion).

The approach is evaluated on the seven evolution steps of the **RobocodeSPL** product line with six open-source LLMs (Phi-3-mini, Qwen2.5-Coder 7B/14B/32B, Llama-3.1-8B, DeepSeek-R1-Distill-Qwen-14B) served with vLLM. Generated FMs and code structures are compared to the expected ones with the **SFTM** tree-matching algorithm (precision, recall, F1).

```
version n ─┐                                                            ┌─► updated FM     (code → FM)
           ├─► data extraction ─► prompt generation ─► LLM ─► validation ─► modification ─┤
version n+1┘         (git diff, FM, structure)          ▲        │                        └─► code template (FM → code)
                                                        └────────┘ retry on invalid output
                                                                         │
                                                     SFTM vs. ground truth (truth/) ─► precision · recall · F1
```

## Repository structure

| Path | Content |
|---|---|
| `co-evolution-fm-code/` | The co-evolution tool (Python) |
| `co-evolution-fm-code/run_co_evolution.py` | Entry point: one co-evolution step between two commits, in one direction |
| `co-evolution-fm-code/src/core/` | Data extraction (Git), prompts, LLM client, validation loop, code-to-FM and FM-to-code chains |
| `co-evolution-fm-code/src/config/config.yml` | Global settings (feature model file name, max retries, log/result names, `.env` location) |
| `co-evolution-fm-code/run_vllm.sh` | Starts the LLM with the `vllm/vllm-openai:v0.7.3` Docker image |
| `co-evolution-fm-code/run_co_evolution.sh` | Full pipeline: vLLM, both co-evolution directions, SFTM similarity |
| `co-evolution-fm-code/run_co_evolution_code_fm.sh`, `run_co_evolution_fm_code.sh` | Runs all evolution steps in one direction (temperatures, runs, model) |
| `co-evolution-fm-code/run_similarity-code-fm.sh`, `run_similarity-fm-code.sh` | Compares outputs to the ground truth with SFTM and writes `results.csv` |
| `co-evolution-fm-code/generate_structure_xml_format.py` | Converts a generated project tree to XML (FM → code evaluation) |
| `co-evolution-fm-code/run_validation_attempts.sh`, `count_validation_attempt.py` | Counts validation attempts (prompts sent) from the logs |
| `co-evolution-fm-code/truth/` | Ground truth: expected FMs (`model*.xml`) and project structures (`structure*.xml`) per version |
| `co-evolution-fm-code/results/rq1-part2/`, `rq1-part2-logs/` | Results and logs of the code → FM experiments with the six LLMs (RQ1) |
| `co-evolution-fm-code/results/rq2-part2/`, `rq2-part2-logs/` | Results and logs of the FM → code experiments with the six LLMs (RQ2) |
| `case-study/` | RobocodeSPL case study: 8 snapshots (`robocode-case-study-final-<commit>/`) and the working copy `robocode-case-study-final/` |
| `case-study/robocode-case-study-final.bundle` | Git history of `robocode-case-study-final/`, required by the tool (see below) |
| `my-sftm-csharp/` | Adapted copy of SFTM (C#) with a command-line `Program.cs`; `publish/` holds the self-contained Linux x64 build used by the scripts |

The per-folder READMEs give more details: [`co-evolution-fm-code/README.md`](co-evolution-fm-code/README.md), [`case-study/README.md`](case-study/README.md), [`my-sftm-csharp/README.md`](my-sftm-csharp/README.md).

## Getting started

Experiments were run on a Grid'5000 node (AMD EPYC 7513, 512 GiB RAM, 4× NVIDIA A100-SXM4-40GB, Debian 11). `run_vllm.sh` starts vLLM with `--tensor_parallel_size 4`, i.e. 4 GPUs; adapt it and the model size to your hardware. You also need Docker with GPU support, `git`, `curl` and `jq`.

```bash
git clone https://github.com/nadazine/llm-coevolution-spl.git
cd llm-coevolution-spl

# 1. restore the Git history of the case study (needed by the tool)
cd case-study/robocode-case-study-final
git init -q
git fetch -q --update-head-ok ../robocode-case-study-final.bundle 'refs/*:refs/*'
git symbolic-ref HEAD refs/heads/main
git reset -q
cd ../../co-evolution-fm-code

# 2. Python dependencies
python3 -m venv .venv && source .venv/bin/activate
pip install -r requirements.txt
```

Create `co-evolution-fm-code/src/config/.env` (never commit it):

```env
API_KEY=Your_API_KEY            # passed to vLLM as HUGGING_FACE_HUB_TOKEN
API_BASE=http://localhost:8000/v1
MODEL_NAME=Qwen/Qwen2.5-Coder-7B-Instruct
```

> The restored `robocode-case-study-final/` is a nested Git repository: do not `git add` it from the top-level repository.

All scripts must be launched **from `co-evolution-fm-code/`** (they use relative paths to `src/config/`, `../case-study/` and `../my-sftm-csharp/`).

### Run the full pipeline

```bash
bash run_co_evolution.sh
```

It starts vLLM (unless already running), runs both co-evolution directions and computes the SFTM metrics. Outputs go to `results/results-code-fm/` and `results/results-fm-code/`, logs to `logs/`.

### Run steps individually

```bash
bash run_vllm.sh                    # start the LLM server (Docker, vLLM v0.7.3)
bash run_co_evolution_code_fm.sh    # code -> FM
bash run_co_evolution_fm_code.sh    # FM -> code
bash run_similarity-code-fm.sh      # SFTM metrics, code -> FM
bash run_similarity-fm-code.sh      # SFTM metrics, FM -> code
bash run_validation_attempts.sh     # count validation attempts from logs/
```

Temperatures (`TEMPERATURES`), number of runs (`NUM_RUNS`) and the commits of the evolution steps (`COMMITS`) are set at the top of `run_co_evolution_code_fm.sh` and `run_co_evolution_fm_code.sh`.

A single step can be run directly:

```bash
python3 run_co_evolution.py \
  --modelname "$MODEL_NAME" \
  --temperature 0.2 \
  --folder "$(pwd)/../case-study/robocode-case-study-final" \
  --commitone e1cb2c48772cb7425909a5938f5b1cb08cdc7bc7 \
  --committwo ff0fce2ade593204c62930330a2831abb22f9bcc \
  --direction code_diff        # or fm_diff for FM -> code
```

`RESULTS_FOLDER` and `LOGS_FOLDER` environment variables override the output folders set in `src/config/config.yml`.

## Evaluation with SFTM

Generated artifacts are compared with the ground truth in `truth/` using [SFTM](https://github.com/lssol/sftm-csharp) (Similarity-based Flexible Tree Matching):

- **code → FM**: the generated FM (`result_<c1>_<c2>.xml`) against `truth/model<n>.xml`;
- **FM → code**: the generated project tree, converted to XML by `generate_structure_xml_format.py`, against `truth/structure<n>.xml`.

The scripts call the prebuilt binary `my-sftm-csharp/publish/my-sftm-csharp <source.xml> <target.xml>`, which prints a JSON object with `precision`, `recall`, `f1_score`, `true_positives`, `false_positives` and `false_negatives`. To rebuild it (the project targets `netcoreapp3.1`):

```bash
cd my-sftm-csharp
dotnet publish -c Release -r linux-x64 --self-contained true -o ./publish
```

Each `results.csv` has the columns `evolution,model,temp,run,precision,recall,f1_score`; `results_with_stats.csv` adds the number of prompts sent (`total_prompt`).

## Citation

```bibtex
@inproceedings{zine2025llm,
  title     = {LLM-based Co-Evolution of Configurable Software Systems},
  author    = {Zine, Nada and Quinton, Cl{\'e}ment and Rouvoy, Romain},
  booktitle = {Proceedings of the 29th ACM International Systems and Software Product Line Conference - Volume A (SPLC-A '25)},
  address   = {A Coru{\~n}a, Spain},
  publisher = {ACM},
  year      = {2025},
  numpages  = {12},
  doi       = {10.1145/3744915.3748460}
}
```

## Credits and licenses

- The code of this repository is released under the [MIT License](LICENSE).
- `case-study/` is adapted from [RobocodeSPL_teaching](https://github.com/but4reuse/RobocodeSPL_teaching) (BUT4Reuse); `robocode/libs/robocode.jar` comes from [Robocode](https://robocode.sourceforge.io/). These third-party parts remain under their original licenses.
- `my-sftm-csharp/` is an adapted copy of [lssol/sftm-csharp](https://github.com/lssol/sftm-csharp) by Brisset et al. ([paper](https://arxiv.org/abs/2004.12821)); it remains under its original license. `my-sftm-csharp/publish/` also contains redistributed .NET runtime and NuGet libraries (AngleSharp, HtmlAgilityPack, MoreLinq, NEST, Elasticsearch.Net) under their own licenses.

## Authors

[Nada Zine](https://nadazine.github.io), Clément Quinton, Romain Rouvoy — Univ. Lille, CNRS, Inria, Centrale Lille, UMR 9189 CRIStAL, France.
