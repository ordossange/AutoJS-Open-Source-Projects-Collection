#!/usr/bin/env python3
"""小能手 APK v2.65 脚本解密工具"""
import hashlib, sys, os
from Crypto.Cipher import AES
from Crypto.Util.Padding import pad, unpad

CONSTANT = b"seBmfdYSRu2ysWEl"
PACKAGE = "xkzzuo.xnss.comm"
VERSION = "2.65"
MAIN_SCRIPT = "main.js"
VERSION_CODE = 1
BUILD_ID = "145F750F-66"
NAME = "小能手"

def derive_key():
    key_str = PACKAGE + VERSION + MAIN_SCRIPT + str(VERSION_CODE)
    iv_str = BUILD_ID + NAME
    md5_key = hashlib.md5(key_str.encode('utf-8')).hexdigest()
    md5_iv = hashlib.md5(iv_str.encode('utf-8')).hexdigest()
    key_bytes = md5_key.encode('ascii')
    iv_bytes = md5_iv[:16].encode('ascii')
    cipher = AES.new(key_bytes, AES.MODE_CBC, iv_bytes)
    mKey = cipher.encrypt(pad(CONSTANT, AES.block_size))
    return mKey, iv_bytes

def decrypt_file(filepath):
    mKey, iv = derive_key()
    with open(filepath, 'rb') as f:
        data = f.read()
    # Check magic header
    if data[:5] != b'\x77\x01\x17\x7f\x12':
        print(f"Warning: {filepath} does not have expected magic header")
    cipher = AES.new(mKey, AES.MODE_CBC, iv)
    raw = cipher.decrypt(data[8:])
    # Output raw decrypted data (Java serialized Rhino object)
    return raw

if __name__ == '__main__':
    if len(sys.argv) < 2:
        print("Usage: python3 decrypt.py <encrypted.js>")
        sys.exit(1)
    result = decrypt_file(sys.argv[1])
    outpath = sys.argv[1].replace('.js', '_decrypted.ser')
    with open(outpath, 'wb') as f:
        f.write(result)
    print(f"Decrypted to {outpath} ({len(result)} bytes)")
    # Show first 200 chars as hex dump
    print(f"First 64 bytes: {result[:64].hex()}")
