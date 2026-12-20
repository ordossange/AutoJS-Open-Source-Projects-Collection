#!/usr/bin/env python

import tensorflow as tf
import numpy as np
import json
import multiprocessing

print("Tensorflow: ", tf.__version__)
print("Numpy: ", np.__version__)

import argparse

parser = argparse.ArgumentParser(description='Process some integers.')
parser.add_argument('input', help='the input jsons file')
parser.add_argument('--skip', help='skip N record', default=0, type=int)
parser.add_argument('--take', help='take N record', default=0, type=int)
parser.add_argument('--slices', help='take N slices', default=0, type=int)
parser.add_argument('--size', help='slice size', default=10, type=int)
parser.add_argument('--shuffle', help='shuffle (N buffer0', default=0, type=int)
parser.add_argument('output', help='output file (or - for stdout)', nargs='?', default='-')

cores = multiprocessing.cpu_count()

args = parser.parse_args()
input = args.input
skip = args.skip
take = args.take
SLICES = args.slices
SIZE = args.size
output = args.output
shuffle = args.shuffle

PARALLEL=4
DTYPE = tf.uint16

def toInt16(rec):
    return tf.io.parse_tensor(rec, out_type=tf.uint16)

rr = tf.data.TFRecordDataset(input, compression_type="GZIP")
rr = rr.map(toInt16, num_parallel_calls=cores)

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

# def gendata():
#     ds = tf.data.TFRecordDataset(TRAIN_DATA, compression_type="GZIP")
#     for rec in ds:
#         n = tf.math.minimum(tf.size(rec), SLICES)
#         rec = tf.cast(tf.io.parse_tensor(rec, out_type=DTYPE), dtype=tf.float16)
#         rec = tf.concat([tf.zeros(SIZE + 1, dtype=tf.float16), rec], axis=0)
#         for i in range(n):
#             yield rec[i:i+SIZE], rec[i+SIZE]

print("Opening %s" % input)
data = tf.data.TFRecordDataset(input, compression_type="GZIP")
if take > 0:
    data = data.take(take)
if skip > 0:
    data = data.skip(skip)
if shuffle > 0:
    data = data.shuffle(shuffle)
data = data.map(slice_records, num_parallel_calls=PARALLEL)
data = data.flat_map(smoosh_datasets)
# data = data.map(split, num_parallel_calls=PARALLEL)

# def gen():
#     j = 0
#     for t in rr:
#         if slices > 0:
#             max_slices = min(slices, t.shape[0])
#         else:
#             max_slices = t.shape[0]
#         for i in range(1, max_slices):
#             if i<size:
#                 out = tf.zeros((size - i), dtype=tf.uint16)
#                 out = tf.concat([out, t[:i]], axis=0)
#                 yield out
#             else:
#                 yield t[i-size:i]
#         print(' Record %d%% (%d/%d)' % (j/take*100, j, take), end='\r', flush=True)
#         j = j + 1

if output == '-':
    for o in data:
        print(o)
else:
    with tf.io.TFRecordWriter(output, 'GZIP') as f:
        j = 0
        for o in data:
            print(' Record %d' % j, end='\r', flush=True)
            f.write(tf.io.serialize_tensor(o).numpy())
            j=j+1
        print("Recorded %d records" % j)
