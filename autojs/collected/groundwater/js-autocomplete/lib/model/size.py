#!/usr/bin/env python

import tensorflow as tf
import numpy as np
import json
tf.enable_eager_execution()

print("Tensorflow: ", tf.__version__)
print("Numpy: ", np.__version__)

import argparse

parser = argparse.ArgumentParser(description='Process some integers.')
parser.add_argument('input', help='the input jsons file')

args = parser.parse_args()
input = args.input

def toInt16(rec):
    return tf.io.parse_tensor(rec, out_type=tf.uint16)

rr = tf.data.TFRecordDataset(input, compression_type="GZIP")
i = 0
for o in rr:
    i = i + 1
print(i)
