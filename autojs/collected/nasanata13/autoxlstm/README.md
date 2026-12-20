# autoxlstm

Automatic architecture configuration for [xLSTM](https://github.com/NX-AI/xlstm) models — analogous to Hugging Face's `AutoConfig`, but for xLSTM.

`autoxlstm` picks the sLSTM/mLSTM block ratio, head count, and per-head matrix dimension automatically based on:

- **Task type**: coding/math need sLSTM's sequential state tracking; text-generation/time-series favor mLSTM's parallel throughput.
- **Live GPU memory profiling**: an empirical stress-test (sacrificial tensor allocation, catching `torch.cuda.OutOfMemoryError`) finds the largest safe matrix dimension before building the config, instead of guessing from a static formula.

## Install

```bash
pip install -e .

## usage
```python
from autoxlstm import AutoXLSTMConfig

config = AutoXLSTMConfig().create(
    task_type="coding",
    context_length=2048,
    embedding_dim=512,
)

from xlstm import xLSTMBlockStack
model = xLSTMBlockStack(config)
```

## Package Layout

|File | Responsibility|
|:---:|:-------------:|
|engine.py | AutoXLSTMConfig orchestrator|
|profiler.py | GPU inspection + OOM stress-test|
|policies.py | task type → block-ratio (xlstm[N:1]) → slstm_at|
|dims.py | pure num_heads/head_dim resolution|
|validators.py | fail-fast input validation|
|exceptions.py | custom error hierarchy|
|constants.py | all tunable defaults|
