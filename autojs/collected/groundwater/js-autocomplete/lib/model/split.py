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
# parser.add_argument('--slices', help='take N slices', default=10, type=int)
# parser.add_argument('--size', help='slice size', default=10, type=int)
parser.add_argument('--shuffle', help='shuffle (N buffer0', default=1, type=int)
parser.add_argument('output', help='output file (or - for stdout)', default='-')

cores = multiprocessing.cpu_count()

args = parser.parse_args()
input = args.input
skip = args.skip
take = args.take
# slices=args.slices
# size = args.size
output = args.output
shuffle = args.shuffle

def toInt16(rec):
    return tf.io.parse_tensor(rec, out_type=tf.uint16)

rr = tf.data.TFRecordDataset(input, compression_type="GZIP")
rr = rr.map(toInt16, num_parallel_calls=cores)

def gen():
    j = 0
    for t in rr:
        max_slices = min(slices, t.shape[0])
        for i in range(1, max_slices):
            if i<size:
                out = tf.zeros((size - i), dtype=tf.uint16)
                out = tf.concat([out, t[:i]], axis=0)
                yield out
            else:
                yield t[i-size:i]
            print(' Record %d%% (%d/%d)' % (j/take*100, j, take), end='\r', flush=True)
            j = j + 1

sd = tf.data.TFRecordDataset(input, compression_type="GZIP")
sd = sd.skip(skip)
sd = sd.shuffle(shuffle)
sd = sd.take(take)

if output == '-':
    for o in sd:
        print(tf.io.parse_tensor(o, out_type=tf.uint16).numpy())
else:
    tfopts = tf.io.TFRecordOptions(tf.io.TFRecordCompressionType.GZIP)
    with tf.io.TFRecordWriter(output, tfopts) as f:
        for o in sd:
            f.write(o.numpy())
