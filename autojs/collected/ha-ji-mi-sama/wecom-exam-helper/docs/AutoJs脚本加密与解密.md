# AutoJs 脚本加密格式与解密（学习笔记）

> 本文是逆向分析记录，仅供学习/安全研究。涉及的第三方 App 内容未随仓库分发。

分析对象是 AutoJs6（`org.autojs.autojs6`）以及旧版 AutoJs/AutoX（`com.stardust.autojs`）打包出来的脚本文件。

## 文件格式

加密脚本 = 8 字节文件头 + AES 密文。

文件头（旧版 AutoJs4/AutoX，字节 `77 01 17 7f 12 13` + 2 字节类型）：
- 前 5 ~ 6 字节是 magic：`77 01 17 7f 12 13`
- 第 6 字节：18 = `ENCRYPTED_SOURCE`（明文是 JS 源码），19 = `ENCRYPTED_SNAPSHOT`（明文是 Java 序列化的 Rhino 编译对象，以 `AC ED 00 05` 开头）
- 其余是 flags

AutoJs6 的文件头是一个 6 字节 `BLOCK` + 2 字节 flags（大端），flags 位含义：
`1=UI 模式 / 2=AUTO / 8=NODEJS / 64=BUN / 128=QUICKJS`。

解密从偏移 8 开始。

## 算法

`AES/CBC/PKCS5Padding`（旧版写 `PKCS7Padding`）。

### AutoJs4 / 旧版 AutoJs（`com.stardust.autojs.engine.encryption.ScriptEncryption.initFingerprint`）

```python
base = md5(packageName + versionName + mainScriptFile + versionCode)   # 32 hex
iv   = md5(buildId + name)[:16]                                        # 16 字符
mkey = AES-CBC-PKCS7(key=base, iv=iv).encrypt("seBmfdYSRu2ysWEl")      # 32 字节
plain = AES-CBC-PKCS7(key=mkey, iv=iv).decrypt(file[8:])
```

- 注意：Java 的 PKCS7Padding 对 16 字节明文会**补满一整块**，所以 16 字节常量加密后是 **32 字节**（AES-256），不是 16 字节。
- `"seBmfdYSRu2ysWEl"` 是旧版里硬编码的常量。
- `buildId + name` 的 name 就是 project.json 的 `name`。

### AutoJs6（`org.autojs.autojs.engine.encryption.ScriptEncryption` + `AssetsProjectLauncher.initKey`）

```python
key = md5(packageName + versionName + mainScriptFileName)   # 32 hex，直接当 AES key
iv  = md5(buildId + name)[:16]                              # 16 字符
plain = AES-CBC-PKCS7(key=key, iv=iv).decrypt(file[8:])
```

## 解出来是什么

- `ENCRYPTED_SOURCE` → 直接是 JS 源码文本。
- `ENCRYPTED_SNAPSHOT` → Java 序列化的 Rhino `InterpretedFunction`（含 `InterpreterData` 字节码 + 字符串常量表）。
  - 没有源码文本，只能从常量池里提取字符串（题库关键词、界面文案、API 名如 `findOnce` / `click` / `swipe`）。

## 定位方法

1. 反编译目标 APK，搜 `ScriptEncryption`、`EncryptedScriptFileHeader` 之类的类；
2. 看 `initKey` / `initFingerprint` 的入参（packageName/versionName/mainScriptFileName/versionCode/buildId/name）；
3. 这些字段就在 APK 的 `assets/project/project.json` 里。
