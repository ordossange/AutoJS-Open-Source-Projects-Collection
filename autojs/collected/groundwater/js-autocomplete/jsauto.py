import time
import tensorflow as tf
import numpy as np
import json

with open('data/ENCODINGS.json') as f:
    char2enc_map = json.load(f)

char2enc_map
char2enc_map['id199'] = 199
enc2char_map = dict([[val, key] for key, val in char2enc_map.items()])
enc2char_map[char2enc_map['TEMPLATE_LEFT']] = '`...${'
enc2char_map[char2enc_map['TEMPLATE_MIDDLE']] = '}...${'
enc2char_map[char2enc_map['TEMPLATE_RIGHT']] = '}...`'
enc2char_map[char2enc_map['String']] = '"..."'
enc2char_map[char2enc_map['EOF']] = '/* EOF */'
enc2char_map[char2enc_map['START']] = '/* START */'


def np2str(a):
    return " ".join(map(lambda x: enc2char_map[x], a))


class Data:
    def __init__(this, val):
        this.val = val

    def cast(this, dtype):
        this.val = tf.cast(this.val, dtype=dtype)
        return this

    def flatten(this):
        this.val = this.val[:, 0].numpy()
        return this

    def inflate(this):
        this.val = tf.cast(tf.round((this.val-.1) * 250.0), tf.int64)
        return this

    def deflate(this):
        this.val = tf.cast(np.asarray(
            this.val, dtype=np.float64) / 250.0 + .1, tf.float64).numpy()
        return this

    def decode(this):
        this.val = np2str(np.asarray(this.val, dtype=np.int64))
        return this

    def squeeze(this):
        this.val = this.val[:, 0]
        return this

    def equals(this, x):
        assert x == this.val
        return this

    def numpy(this):
        this.val = this.val.numpy()
        return this

    def argmax(this):
        this.val = tf.argmax(this.val, axis=1)
        return this

    def map(this, f):
        this.val = f(this.val)

    def __str__(this):
        return str(this.val)

    def __repr__(this):
        return this.__str__()

    def __getitem__(this, key):
        this.val = this.val[key]
        return this


def now():
    return time.strftime('%m-%d-%H:%M.%S')
