#!/usr/bin/env python
 
import tensorflow as tf
import numpy as np
import json
import time
import pickle
import multiprocessing

print('Numpy:', np.__version__)
print('Tensorflow:', tf.__version__)

import argparse

def now():
    return time.strftime('%m-%d-%H:%M.%S')

timestamp = now()

parser = argparse.ArgumentParser(
    description='Process some integers.', 
    formatter_class=argparse.ArgumentDefaultsHelpFormatter)
parser.add_argument('--batch-size', type=int, default=128)
parser.add_argument('--checkpoint', type=str,)
parser.add_argument('--no-checkpoint', action='store_true')
parser.add_argument('--epoch-size', type=int, default=100)
parser.add_argument('--epochs', type=int, default=1)
parser.add_argument('--gpu', action='store_true', help="crash if GPU not detected")
parser.add_argument('--history', type=str, default='history.pickle')
parser.add_argument('--parallel', type=int, default=multiprocessing.cpu_count())
parser.add_argument('--patience', type=int, default=3)
parser.add_argument('--prefetch', type=int, default=128)
parser.add_argument('--restore', type=str)
parser.add_argument('--save', type=str)
parser.add_argument('--export', type=str)
parser.add_argument('--skip', type=int, default=0)
parser.add_argument('--slices-per-file', type=int, default=1024)
parser.add_argument('--slices-size', type=int, default=128)
parser.add_argument('--tensorboard', type=str)
parser.add_argument('--train', type=str)
parser.add_argument('--train-raw', type=str)
parser.add_argument('--validation', type=str)
parser.add_argument('--validation-steps', type=int, default=1)
parser.add_argument('--take', type=int,)
parser.add_argument('--evaluate', type=str, nargs=2, metavar=("DATASET", "OUTPUT"))
parser.add_argument('--predict', type=str, nargs=2, metavar=("DATASET", "OUTPUT"))
parser.add_argument('--model', type=str, default="v1")
parser.add_argument('--trace', type=str)
parser.add_argument('--metrics', action='append')
parser.add_argument('--eager', action="store_true")
parser.add_argument('--dtype', type=str, default='int32')

args = parser.parse_args()

if args.dtype == 'int32':
    DTYPE = tf.int32
elif args.dtype == 'uint16':
    DTYPE = tf.uint16
else:
    raise Error("Unknown dtype %" % args.dtype)

if args.eager:
    tf.enable_eager_execution()

# Crash if we're expecting a GPU but none are available
if args.gpu and not tf.test.gpu_device_name():
    raise Exception("GPU Not Enabled But Required")

TAKE             = args.take
LINE_LENGTH      = args.slices_size
SLICES           = args.slices_per_file
VALIDATION       = args.validation
VALIDATION_STEPS = args.validation_steps
BATCH_SIZE       = args.batch_size
PREFETCH         = args.prefetch
PARALLEL         = args.parallel
EPOCHS           = args.epochs
TRAIN_DATA       = args.train
RESTORE          = args.restore
SAVE             = args.save
EXPORT           = args.export
CHECKPOINT       = args.checkpoint
EPOCH_SIZE       = args.epoch_size
TENSORBOARD      = args.tensorboard
PATIENCE         = args.patience
HISTORY          = args.history
SKIP             = args.skip
MODEL            = args.model
TRACE            = args.trace
METRICS          = args.metrics or []
TRAIN_RAW        = args.train_raw

SIZE             = LINE_LENGTH
SHUFFLE_BUFFER   = BATCH_SIZE*2

## --- Model --- ##

from importlib import import_module
MakeModel = import_module("models." + MODEL).MakeModel

# from models.v4 import MakeModel
# tf.keras.backend.set_floatx('float16')
# tf.keras.backend.set_epsilon(1e-4)

# https://www.tensorflow.org/guide/distribute_strategy#using_tfdistributestrategy_with_keras
# strategy = tf.distribute.MirroredStrategy()
# with strategy.scope():
model = MakeModel(
    LINE_LENGTH,
    BATCH_SIZE ,
    DROPOUT = 0.2,
)

# -- Disabled due to mixed precision problems -- #
#
def top(y_true, y_pred): 
    return tf.metrics.sparse_categorical_accuracy(y_true, y_pred)
def top5(y_true, y_pred): 
    return tf.metrics.sparse_top_k_categorical_accuracy(
        y_true,
        y_pred,
        k=5)
def top10(y_true, y_pred): 
    return tf.metrics.sparse_top_k_categorical_accuracy(
        y_true,
        y_pred,
        k=10)
def top100(y_true, y_pred): 
    return tf.metrics.sparse_top_k_categorical_accuracy(
        y_true,
        y_pred,
        k=100)

compile_kwargs = {}
if TRACE:
    run_options = tf.RunOptions(trace_level=tf.RunOptions.FULL_TRACE)
    run_metadata= tf.RunMetadata()
    compile_kwargs['options'] = run_options
    compile_kwargs['run_metadata'] = run_metadata

model.compile(
    loss = 'sparse_categorical_crossentropy',
    optimizer='adam',
    metrics=[*METRICS, top5, top10, top100],
    **compile_kwargs)

if RESTORE:
    print("Restoring weights from %s" % RESTORE)
    model.load_weights(
        RESTORE,
    )

print(model.summary())

STEPS_PER_EPOCH=int(EPOCH_SIZE/BATCH_SIZE)
DATASET_SIZE=EPOCH_SIZE

# @tf.function
def slice_records(rec):
    """
    Create $SLICES slices of size $(SIZE).

    ```python
    SIZE=3
    SLICES=3
    x = [1, 2, 3, 4, 5, 6]
    slice_records(x)
    # [[0, 0, 1], [0, 1, 2], [1, 2, 3]]
    ```
    """
    rec = tf.io.parse_tensor(rec, out_type=DTYPE)
    z = tf.concat([tf.zeros(SIZE + 1, dtype=DTYPE), rec], axis=0)
    if SLICES > 0:
        n = tf.math.minimum(tf.size(rec), SLICES)
    else:
        print("No SLICE limit")
        n = tf.size(rec)
    return tf.map_fn(lambda i: z[i:i+SIZE+1], tf.range(n), dtype=DTYPE)

def smoosh_datasets(rec):
    return tf.data.Dataset.from_tensor_slices(rec)

def split(rec):
    return rec[:-1], rec[-1]

def gendata():
    ds = tf.data.TFRecordDataset(TRAIN_DATA, compression_type="GZIP")
    for rec in ds:
        n = tf.math.minimum(tf.size(rec), SLICES)
        rec = tf.cast(tf.io.parse_tensor(rec, out_type=DTYPE), dtype=tf.float16)
        rec = tf.concat([tf.zeros(SIZE + 1, dtype=tf.float16), rec], axis=0)
        for i in range(n):
            yield rec[i:i+SIZE], rec[i+SIZE]

def train_w_slices():
    data = tf.data.TFRecordDataset(TRAIN_DATA, compression_type="GZIP")
    data = data.map(slice_records, num_parallel_calls=PARALLEL)
    data = data.flat_map(smoosh_datasets)
    data = data.map(split, num_parallel_calls=PARALLEL)
    return data

def raw(rec):
    rec = tf.io.parse_tensor(rec, out_type=DTYPE)
    return rec[:-1], rec[-1]

def train_raw():
    data = tf.data.TFRecordDataset(TRAIN_RAW, compression_type="GZIP")
    data = data.map(raw, num_parallel_calls=PARALLEL)
    return data

if TRAIN_DATA or TRAIN_RAW:
    if TRAIN_RAW:
        print("Training with raw data: %s" % TRAIN_RAW)
        data = train_raw()
    elif TRAIN_DATA:
        print("Training with sliceable data %s" % TRAIN_DATA)
        data = train_w_slices()
    else:
        raise Error("Canno train")
    
    kwargs = {}

    if VALIDATION:
        kwargs['validation_steps'] = VALIDATION_STEPS
        kwargs['validation_data'] = (tf.data.TFRecordDataset(VALIDATION, compression_type="GZIP")
                .map(slice_records, num_parallel_calls=PARALLEL)
                .flat_map(smoosh_datasets)
                .map(split, num_parallel_calls=PARALLEL)
                .prefetch(PREFETCH)
                .repeat()
                .shuffle(SHUFFLE_BUFFER)
                .batch(BATCH_SIZE))
    
    training = (data
                .prefetch(PREFETCH)
                .repeat()
                .shuffle(SHUFFLE_BUFFER)
                .batch(BATCH_SIZE)
                .skip(SKIP))

    cb = []
    es = tf.keras.callbacks.EarlyStopping(patience=PATIENCE)
    if TENSORBOARD:
        cb.append(tf.keras.callbacks.TensorBoard(TENSORBOARD))
    if (not args.no_checkpoint) and CHECKPOINT:
        cb.append(tf.keras.callbacks.ModelCheckpoint(CHECKPOINT))

    if STEPS_PER_EPOCH == 0:
        raise Exception("Please specify --epoch-size N; N>0")

    print("Training Model")
    history = model.fit(training,
        epochs=EPOCHS,
        steps_per_epoch=STEPS_PER_EPOCH,
        callbacks=cb,
        **kwargs)
    if HISTORY:
        print('History saved to %s' % HISTORY)
        with open(HISTORY, 'wb') as f:
            pickle.dump(history.history, f)

if SAVE:
    print('Model weights saved to %s' % SAVE)
    model.save_weights(
        SAVE,
        overwrite=True,
    )

if EXPORT:
    print('Exporting model to %s' % EXPORT)
    model.save(
        EXPORT,
        overwrite=True,
    )

from tensorflow.python.client import timeline
if TRACE:
    tl = timeline.Timeline(run_metadata.step_stats)
    ctf = tl.generate_chrome_trace_format()
    print("Saved trace to %s" % TRACE)
    with open(TRACE, 'w') as f:
        f.write(ctf)

# https://stackoverflow.com/questions/27050108/convert-numpy-type-to-python
class MyEncoder(json.JSONEncoder):
    def default(self, obj):
        if isinstance(obj, np.integer):
            return int(obj)
        elif isinstance(obj, np.floating):
            return float(obj)
        elif isinstance(obj, np.ndarray):
            return obj.tolist()
        else:
            return super(MyEncoder, self).default(obj)

if args.evaluate:
    DATASET, OUTPUT = args.evaluate

    data = tf.data.TFRecordDataset(DATASET, compression_type="GZIP")
    data = data.map(slice_records, num_parallel_calls=PARALLEL)
    data = data.flat_map(smoosh_datasets)
    data = data.map(split, num_parallel_calls=PARALLEL)
    data = (data
        .prefetch(PREFETCH)
        .batch(BATCH_SIZE))

    metrics = model.evaluate(
        data,
        verbose=1,
        steps=1
    )

    print("\nSaving metrics to %s" % OUTPUT)
    if OUTPUT.endswith(".json"):
        with open(OUTPUT, 'w') as f:
            json.dump(metrics, f, cls=MyEncoder)
    elif OUTPUT.endswith(".pickle"):
        with open(OUTPUT, 'wb') as f:
            pickle.dump(metrics, f)
    else:
        print(metrics)

# @tf.function
def slice_records_predict(rec):
    rec = tf.io.parse_tensor(rec, out_type=DTYPE)
    z = tf.concat([tf.zeros(SIZE, dtype=DTYPE), rec], axis=0)
    n = tf.math.minimum(tf.size(rec), SLICES)
    return tf.map_fn(lambda i: z[i:i+SIZE], tf.range(n), dtype=DTYPE)

if args.predict:
    DATASET, OUTPUT = args.predict

    data = tf.data.TFRecordDataset(DATASET, compression_type="GZIP")
    data = data.map(slice_records_predict, num_parallel_calls=PARALLEL)
    data = data.flat_map(smoosh_datasets)
    data = (data
        .prefetch(PREFETCH)
        .batch(BATCH_SIZE))

    out = model.predict(
        data,
        verbose=1,
        steps=1
    )

    print("\nSaving predictions to %s" % OUTPUT)
    if OUTPUT.endswith(".json"):
        with open(OUTPUT, 'w') as f:
            json.dump(out, f, cls=MyEncoder)
    elif OUTPUT.endswith(".pickle"):
        with open(OUTPUT, 'wb') as f:
            pickle.dump(out, f)
    else:
        print(out)
