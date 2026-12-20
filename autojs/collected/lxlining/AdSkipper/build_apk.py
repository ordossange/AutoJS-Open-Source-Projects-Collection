#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
手工编译 AdSkipper 为独立 APK(不依赖 Gradle):
  1. 解压 build-tools / platform
  2. aapt2 编译资源 -> .flat
  3. aapt2 链接资源 + manifest,并生成 R.java -> unsigned.apk
  4. javac 编译 Java 源码(含 R.java)
  5. d8 将 class 转 classes.dex
  6. 注入 classes.dex 到 unsigned.apk
  7. zipalign 对齐
  8. 生成调试 keystore 并 apksigner 签名 -> AdSkipper.apk
"""
import zipfile, os, subprocess, glob, sys

ROOT = os.path.dirname(os.path.abspath(__file__))  # 仓库根目录(app/ 的上一级)
SRC  = os.path.join(ROOT, "app/src/main/java")
RES  = os.path.join(ROOT, "app/src/main/res")
MAN  = os.path.join(ROOT, "app/src/main/AndroidManifest.xml")
BUILD = os.path.dirname(os.path.abspath(__file__))

BT_ZIP = os.path.join(BUILD, "bt.zip")
PLAT_ZIP = os.path.join(BUILD, "plat.zip")
BT_OLD_ZIP = os.path.join(BUILD, "bt_old.zip")
BT  = os.path.join(BUILD, "bt_unzip")
PLAT = os.path.join(BUILD, "plat_unzip")
BT_OLD = os.path.join(BUILD, "bt_old_unzip")

def step(msg): print("\n=== " + msg + " ===", flush=True)

# ---------- 1. 解压 ----------
step("解压 build-tools(r34 原生工具) / platform / build-tools(r29 用于 d8/apksigner,兼容 Java8)")
for z, d in [(BT_ZIP, BT), (PLAT_ZIP, PLAT), (BT_OLD_ZIP, BT_OLD)]:
    if not os.path.exists(d):
        os.makedirs(d, exist_ok=True)
        with zipfile.ZipFile(z) as f:
            f.extractall(d)
        print("  extracted", z)

def find(pattern, base):
    r = glob.glob(os.path.join(base, "**", pattern), recursive=True)
    if not r:
        raise SystemExit("找不到: " + pattern)
    return r[0]

aapt2    = find("aapt2.exe", BT)
zipalign = find("zipalign.exe", BT)
d8bat    = find("d8.bat", BT)
apksigbat = find("apksigner.bat", BT)
androidjar = find("android.jar", PLAT)
print("aapt2     =", aapt2)
print("zipalign  =", zipalign)
print("d8.bat    =", d8bat)
print("apksigner =", apksigbat)
print("android   =", androidjar)

# d8 / apksigner 使用 r29(兼容 Java 8);r29 的 .bat 找不到 java,改为直接调主类
d8jar    = find("d8.jar", BT_OLD)
toolcp   = os.path.join(os.path.dirname(d8jar), "*")
print("d8.jar    =", d8jar)
print("toolcp    =", toolcp)

# ---------- 2. aapt2 编译资源 ----------
step("aapt2 编译资源")
compiled = os.path.join(BUILD, "compiled_res")
os.makedirs(compiled, exist_ok=True)
subprocess.run([aapt2, "compile", "--dir", RES, "-o", compiled], check=True)

# ---------- 3. aapt2 链接 + 生成 R.java ----------
step("aapt2 链接 -> unsigned.apk + R.java")
unsigned = os.path.join(BUILD, "unsigned.apk")
if os.path.exists(unsigned): os.remove(unsigned)
r_dir = os.path.join(BUILD, "r_gen")
os.makedirs(r_dir, exist_ok=True)
flats = glob.glob(os.path.join(compiled, "*.flat"))
subprocess.run([aapt2, "link",
                "--manifest", MAN,
                "-I", androidjar,
                "-o", unsigned,
                "--java", r_dir] + flats, check=True)
r_java = glob.glob(os.path.join(r_dir, "**", "R.java"), recursive=True)
print("  R.java:", r_java)

# ---------- 4. javac ----------
step("javac 编译 Java 源码(含 R.java)")
out = os.path.join(BUILD, "out_classes")
os.makedirs(out, exist_ok=True)
srcs = glob.glob(os.path.join(SRC, "**", "*.java"), recursive=True) + r_java
print("  java files:", len(srcs))
subprocess.run(["javac", "-encoding", "UTF-8", "-source", "1.8", "-target", "1.8",
                "-cp", androidjar, "-d", out] + srcs, check=True)

# ---------- 5. d8 -> dex ----------
step("d8 生成 classes.dex")
jar = os.path.join(BUILD, "classes.jar")
if os.path.exists(jar): os.remove(jar)
subprocess.run(["jar", "cf", jar, "-C", out, "."], check=True)
dexout = os.path.join(BUILD, "dexout")
os.makedirs(dexout, exist_ok=True)
subprocess.run(["java", "-cp", toolcp, "com.android.tools.r8.D8",
                "--output", dexout, jar], check=True)
dex = os.path.join(dexout, "classes.dex")
if not os.path.exists(dex):
    raise SystemExit("classes.dex 未生成: " + dex)

# ---------- 6. 注入 classes.dex ----------
step("注入 classes.dex")
with zipfile.ZipFile(unsigned, "a") as z:
    z.write(dex, "classes.dex")

# ---------- 7. zipalign ----------
step("zipalign 对齐")
aligned = os.path.join(BUILD, "aligned.apk")
if os.path.exists(aligned): os.remove(aligned)
subprocess.run([zipalign, "-p", "4", unsigned, aligned], check=True)

# ---------- 8. 签名 ----------
step("生成调试 keystore 并签名")
ks = os.path.join(BUILD, "debug.keystore")
if not os.path.exists(ks):
    subprocess.run(["keytool", "-genkeypair", "-v",
                    "-keystore", ks, "-alias", "androiddebugkey",
                    "-keyalg", "RSA", "-keysize", "2048", "-validity", "10000",
                    "-storepass", "android", "-keypass", "android",
                    "-dname", "CN=AdSkipper"], check=True)
final = os.path.join(BUILD, "AdSkipper.apk")
if os.path.exists(final): os.remove(final)
subprocess.run(["java", "-cp", toolcp, "com.android.apksigner.ApkSignerTool", "sign",
                "--ks", ks, "--ks-key-alias", "androiddebugkey",
                "--ks-pass", "pass:android", "--key-pass", "pass:android",
                "--out", final, aligned], check=True)

step("校验")
subprocess.run(["java", "-cp", toolcp, "com.android.apksigner.ApkSignerTool", "verify", final], check=True)

print("\n完成! APK =>", final)
