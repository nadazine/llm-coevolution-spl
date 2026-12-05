# LLM-based Co-Evolution of Configurable Systems: Case study RobocodeSPL

This repository contains an adapted version of the [Robocode SPL teaching repository](https://github.com/but4reuse/RobocodeSPL_teaching), tailored for our case study. The dataset captures the evolution of RobocodeSPL across several versions.
This dataset is used for the evaluation of our LLM-based Automated Co-Evolution

## Overview

The dataset follows seven distinct versions (v1 – v7), each representing realistic changes in the SPL, such as feature additions, removals, and refactorings.

## Versions

| Versions | Git Hash Range                                                                                      | Description                                                                                                                                           |
|----------|------------------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------|
| v1       | `e1cb2c48772cb7425909a5938f5b1cb08cdc7bc7` → `ff0fce2ade593204c62930330a2831abb22f9bcc`                                                                                | Refactorization: Renamed features:<br/>- `QuietMovement` → `NoMovement`<br/>- `Strongest` → `StrongestSelectEnemy`<br/>- `NoFireGun` → `CeaseFireGun` |
| v2       | `ff0fce2ade593204c62930330a2831abb22f9bcc` → `bfd769a139a94ffeef4918dd9efbda31cc426acc`                                                                                | Generalization: Added 7 new radar features                                                                                                            |
| v3       | `bfd769a139a94ffeef4918dd9efbda31cc426acc` → `b6105b1550a05844377edd59297a009b915ae696`                                                                                | Arbitrary: Added 2 new SelectEnemy features:<br/>`LeaderSelectEnemy`, `LastScannedSelectEnemy`<br/>➖ Removed `ClosestSelectEnemy`                     |
| v4       | `b6105b1550a05844377edd59297a009b915ae696` → `b55d065ff5b578d8b369782cf83cbf7ad5ec0d50`                                                                                | Generalization: Added 10 new targeting features                                                                                                       |
| v5       | `b55d065ff5b578d8b369782cf83cbf7ad5ec0d50` → `be2a027e128c73baa59b2ff4acfa19dbd80dcc47`                                                                                | Generalization: Added 24 new movement features                                                                                                        |
| v6       | `be2a027e128c73baa59b2ff4acfa19dbd80dcc47` → `eb4858aa6cc1544e7a7de77b3547bd4d6e22eda7`                                                                                | Generalization: Added 7 new gun features                                                                                                              |
| v7       | `eb4858aa6cc1544e7a7de77b3547bd4d6e22eda7` → `f31512425de3f60bf904a353758345f18681dbe7`                                                                                | Specialization: Removed 3 movement features:<br/>`MinimumRiskMovement`, `RaikoMovement`, `BasicPerpendicularMovement`                                 |

## Git history of `robocode-case-study-final/`

The co-evolution scripts read the versions above directly from the Git history of `robocode-case-study-final/` (`git diff`, `git show`, `git ls-tree`, `git log`).
Since a nested `.git` directory cannot be stored inside another Git repository, this history is shipped as a Git bundle, `robocode-case-study-final.bundle`.
Restore it once before running the pipeline:

```bash
cd case-study/robocode-case-study-final
git init -q
git fetch -q --update-head-ok ../robocode-case-study-final.bundle 'refs/*:refs/*'
git symbolic-ref HEAD refs/heads/main
git reset -q
git log --oneline   # 8 commits, from e1cb2c4 to f315124
```

The `robocode-case-study-final-<commit>/` folders are snapshots of the project at each of these commits.
