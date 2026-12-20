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

parser = argparse.ArgumentParser(
    description='Process some integers.', 
    formatter_class=argparse.ArgumentDefaultsHelpFormatter)
parser.add_argument('--encoding', type=str)
parser.add_argument('file', type=str)

args = parser.parse_args()

def parse_rec(rec):
    return tf.io.parse_tensor(rec, out_type=tf.uint16)

data = tf.data.TFRecordDataset(args.file, compression_type="GZIP")
data = data.map(parse_rec)

with open(args.encoding) as f:
    encodings = json.load(f)

codes = {}
for token in encodings:
    codes[encodings[token]] = token

import time
for d in data.shuffle(10000):
    m = map(lambda x: codes[x], d.numpy())
    # m = map(lambda x: str(x), d.numpy())
    l = list(m)
    s = " ".join(l)
    print(s)
    time.sleep(1)
