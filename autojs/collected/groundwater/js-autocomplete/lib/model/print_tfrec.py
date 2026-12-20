#!/usr/bin/env python

import tensorflow as tf
import numpy as np
import json
# tf.enable_eager_execution()

print("Tensorflow: ", tf.__version__)
print("Numpy: ", np.__version__)

import argparse

parser = argparse.ArgumentParser(description='Process some integers.')
parser.add_argument('input', help='the input jsons file')
parser.add_argument('--skip', help='skip N record', default=0, type=int)
parser.add_argument('--take', help='take N record', default=1, type=int)
parser.add_argument('--encoding', type=str)

args = parser.parse_args()
input = args.input
skip = args.skip
take = args.take

with open(args.encoding) as f:
    encodings = json.load(f)

def toInt16(rec):
    return tf.io.parse_tensor(rec, out_type=tf.uint16)

rr = tf.data.TFRecordDataset(input, compression_type="GZIP")
# rr = rr.map(toInt16)
rr = rr.skip(skip)
rr = rr.take(take)
for o in rr:
    out = map(
        lambda  x: encodings[str(x)],
        tf.io.parse_tensor(o, out_type=tf.uint16).numpy()
    )
    print("".join(out))
