#!/usr/bin/env bash
# 一键构建：拉 zygisk.hpp -> 编 agent dex -> 编 zygisk .so -> 打包 Magisk module zip
#
# 依赖环境变量：
#   ANDROID_NDK  例如 ~/Library/Android/sdk/ndk/27.0.12077973
#   ANDROID_SDK  例如 ~/Library/Android/sdk   （用于找 d8 / android.jar）
set -euo pipefail

ROOT="$(cd "$(dirname "$0")" && pwd)"
NATIVE="$ROOT/native"
AGENT="$ROOT/agent"
MODULE="$ROOT/module"
DIST="$ROOT/dist"
BUILD="$ROOT/.build"

: "${ANDROID_NDK:?请设置 ANDROID_NDK 指向 NDK 目录}"
: "${ANDROID_SDK:?请设置 ANDROID_SDK 指向 SDK 目录}"

ABIS=("arm64-v8a")            # 需要 32 位再加 "armeabi-v7a"
API=26                        # Zygisk 最低 API
ZYGISK_HPP_URL="https://raw.githubusercontent.com/topjohnwu/zygisk-module-sample/master/module/jni/zygisk.hpp"

mkdir -p "$BUILD" "$DIST"

# --- 0. zygisk.hpp ---------------------------------------------------
if [ ! -f "$NATIVE/zygisk.hpp" ]; then
  echo ">> fetch zygisk.hpp"
  curl -fsSL "$ZYGISK_HPP_URL" -o "$NATIVE/zygisk.hpp"
fi

# --- 1. agent dex ----------------------------------------------------
echo ">> build agent dex"
ANDROID_JAR="$(ls "$ANDROID_SDK"/platforms/android-*/android.jar | sort -V | tail -1)"
D8="$(ls "$ANDROID_SDK"/build-tools/*/d8 | sort -V | tail -1)"
CLASSES="$BUILD/agent-classes"
rm -rf "$CLASSES"; mkdir -p "$CLASSES"
find "$AGENT/src" -name '*.java' > "$BUILD/agent_srcs.txt"
javac -source 8 -target 8 \
  -bootclasspath "$ANDROID_JAR" \
  -d "$CLASSES" @"$BUILD/agent_srcs.txt"
"$D8" --release --min-api "$API" \
  --output "$BUILD" \
  $(find "$CLASSES" -name '*.class')
cp "$BUILD/classes.dex" "$MODULE/agent/classes.dex"

# --- 2. zygisk .so per ABI ------------------------------------------
for abi in "${ABIS[@]}"; do
  echo ">> build so ($abi)"
  OUT="$BUILD/native-$abi"
  cmake -S "$NATIVE" -B "$OUT" \
    -DCMAKE_TOOLCHAIN_FILE="$ANDROID_NDK/build/cmake/android.toolchain.cmake" \
    -DANDROID_ABI="$abi" \
    -DANDROID_PLATFORM="android-$API" \
    -DCMAKE_BUILD_TYPE=MinSizeRel >/dev/null
  cmake --build "$OUT" >/dev/null
  mkdir -p "$MODULE/zygisk"
  cp "$OUT/libzygisk.so" "$MODULE/zygisk/$abi.so"
done

# --- 3. 打包 module zip ---------------------------------------------
echo ">> package zip"
ZIP="$DIST/zygisk_nodeinfo.zip"
rm -f "$ZIP"
( cd "$MODULE" && zip -r -X "$ZIP" . -x '*.gitkeep' >/dev/null )
echo ">> done: $ZIP"
