#!/usr/bin/env python

import tensorflow as tf
import numpy as np
import json

print("Tensorflow: ", tf.__version__)
print("Numpy: ", np.__version__)

import argparse

parser = argparse.ArgumentParser(description='Process some integers.')
parser.add_argument('input', help='the input jsons file')
parser.add_argument('output', help='output tfrecord')
parser.add_argument('--limit', help='limit', default=10, type=int)
parser.add_argument('--dtype', help='dtype', default='int32')

args = parser.parse_args()
input = args.input
output = args.output
LIMIT = args.limit

if args.dtype == 'uint16':
    DTYPE=tf.uint16
elif args.dtype == 'int32':
    DTYPE=tf.int32
else:
    raise Error("missing dtype")

# tfopts = tf.io.TFRecordOptions(
#     compression_type='GZIP'
# )
with tf.io.TFRecordWriter(output, 'GZIP') as rw, open(input) as f:
    print('Processing %d records' % LIMIT)
    for i, line in zip(range(LIMIT), f):
        print(' Record %d%% (%d/%d)' % (i/LIMIT*100, i, LIMIT), end='\r', flush=True)
        arr = json.loads(line)
        if len(arr) == 0: continue
        if max(arr) < 0:
            raise Error('Bad array')
        c = tf.constant(arr, dtype=DTYPE)
        bytes = tf.io.serialize_tensor(c)
        rw.write(bytes.numpy())
    print('Record 100%% (%d/%d)' % (LIMIT, LIMIT))
