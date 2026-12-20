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
parser.add_argument('--take', help='take N record', default=1, type=int)
parser.add_argument('--slices', help='take N slices', default=10, type=int)
parser.add_argument('--size', help='slice size', default=10, type=int)
parser.add_argument('--shuffle', help='shuffle (N buffer)', default=1, type=int)
parser.add_argument('--batch', help='batch N', default=0, type=int)
parser.add_argument('output', help='output file (or - for stdout)', nargs='?', default='-')

cores = multiprocessing.cpu_count()

args = parser.parse_args()
input = args.input
skip = args.skip
take = args.take
slices=args.slices
size = args.size
output = args.output
shuffle = args.shuffle
batch = args.batch

def toInt16(rec):
    return tf.io.parse_tensor(rec, out_type=tf.uint16)

sd = tf.data.TFRecordDataset(input, compression_type="GZIP")
sd = sd.map(toInt16, num_parallel_calls=cores)
if take > 0: sd = sd.take(take)
if skip > 0: sd = sd.skip(skip)

@tf.function
def slice_records(rec):
    z = tf.concat([tf.zeros(size, dtype=tf.uint16), rec], axis=0)
    n = tf.math.minimum(tf.size(rec), slices)
    return tf.map_fn(lambda i: z[i:i+size], tf.range(n), dtype=tf.uint16)

@tf.function
def smoosh_datasets(rec):
    return tf.data.Dataset.from_tensor_slices(rec)

sd = sd.map(slice_records, num_parallel_calls=cores)
sd = sd.flat_map(smoosh_datasets)
if batch > 0: sd = sd.batch(batch)

if output == '-':
    for o in sd:
        print(o.numpy())
else:
    tfopts = tf.io.TFRecordOptions(tf.io.TFRecordCompressionType.GZIP)
    with tf.io.TFRecordWriter(output, tfopts) as f:
        for i, o in enumerate(sd):
            if i % 2**10 ==0: print('Records: %d' % (i), end="\r", flush=True)
            f.write(tf.io.serialize_tensor(o).numpy())
