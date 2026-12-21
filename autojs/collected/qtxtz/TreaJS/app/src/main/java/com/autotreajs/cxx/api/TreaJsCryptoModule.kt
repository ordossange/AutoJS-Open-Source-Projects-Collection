package com.autotreajs.cxx.api

import java.security.MessageDigest
import java.security.SecureRandom
import javax.crypto.Cipher
import javax.crypto.spec.IvParameterSpec
import javax.crypto.spec.SecretKeySpec

/**
 * TreaJsCryptoModule - 加密/哈希API
 *
 * 兼容性: Android 7 (API 24) - Android 15
 * 使用 javax.crypto 标准库，无额外依赖
 */
class TreaJsCryptoModule {

    // ---- 哈希 ----

    fun md5(input: String): String {
        return hash(input, "MD5")
    }

    fun sha1(input: String): String {
        return hash(input, "SHA-1")
    }

    fun sha256(input: String): String {
        return hash(input, "SHA-256")
    }

    fun sha512(input: String): String {
        return hash(input, "SHA-512")
    }

    fun hash(input: String, algorithm: String): String {
        return try {
            val digest = MessageDigest.getInstance(algorithm)
            val bytes = digest.digest(input.toByteArray(charset("UTF-8")))
            bytes.joinToString("") { "%02x".format(it) }
        } catch (e: Exception) {
            ""
        }
    }

    fun hashBytes(bytes: ByteArray, algorithm: String): ByteArray {
        return try {
            val digest = MessageDigest.getInstance(algorithm)
            digest.digest(bytes)
        } catch (e: Exception) {
            ByteArray(0)
        }
    }

    // ---- 随机数 ----

    /** 生成十六进制随机字符串 */
    fun randomString(length: Int): String {
        val random = SecureRandom()
        val bytes = ByteArray((length + 1) / 2)
        random.nextBytes(bytes)
        return bytes.joinToString("") { "%02x".format(it) }.take(length)
    }

    /** 生成指定范围随机整数 */
    fun randomInt(bound: Int): Int {
        return SecureRandom().nextInt(bound)
    }

    /** 生成 UUID */
    fun uuid(): String {
        return java.util.UUID.randomUUID().toString()
    }

    // ---- AES 加解密 ----

    /**
     * AES/CBC/PKCS5Padding 加密
     * @param data 明文 (UTF-8)
     * @param key AES 密钥 (16/24/32 字节)
     * @param iv 向量 (16 字节), 为空则使用全零向量
     * @return Base64 密文
     */
    fun aesEncrypt(data: String, key: String, iv: String = ""): String {
        return try {
            val keyBytes = key.toByteArray(charset("UTF-8")).copyOf(32) // pad to 256-bit
            val ivBytes = if (iv.isEmpty()) ByteArray(16) else iv.toByteArray(charset("UTF-8")).copyOf(16)
            val cipher = Cipher.getInstance("AES/CBC/PKCS5Padding")
            cipher.init(Cipher.ENCRYPT_MODE, SecretKeySpec(keyBytes, "AES"), IvParameterSpec(ivBytes))
            val encrypted = cipher.doFinal(data.toByteArray(charset("UTF-8")))
            android.util.Base64.encodeToString(encrypted, android.util.Base64.NO_WRAP)
        } catch (e: Exception) {
            ""
        }
    }

    /**
     * AES/CBC/PKCS5Padding 解密
     * @param data Base64 密文
     * @param key AES 密钥
     * @param iv 向量
     * @return UTF-8 明文
     */
    fun aesDecrypt(data: String, key: String, iv: String = ""): String {
        return try {
            val keyBytes = key.toByteArray(charset("UTF-8")).copyOf(32)
            val ivBytes = if (iv.isEmpty()) ByteArray(16) else iv.toByteArray(charset("UTF-8")).copyOf(16)
            val cipher = Cipher.getInstance("AES/CBC/PKCS5Padding")
            cipher.init(Cipher.DECRYPT_MODE, SecretKeySpec(keyBytes, "AES"), IvParameterSpec(ivBytes))
            val decrypted = cipher.doFinal(android.util.Base64.decode(data, android.util.Base64.DEFAULT))
            String(decrypted, charset("UTF-8"))
        } catch (e: Exception) {
            ""
        }
    }

    // ---- Base64 ----

    fun base64Encode(data: String): String {
        return android.util.Base64.encodeToString(
            data.toByteArray(charset("UTF-8")), android.util.Base64.NO_WRAP
        )
    }

    fun base64Decode(data: String): String {
        return try {
            String(android.util.Base64.decode(data, android.util.Base64.DEFAULT), charset("UTF-8"))
        } catch (_: Exception) {
            ""
        }
    }

    fun base64EncodeBytes(bytes: ByteArray): String {
        return android.util.Base64.encodeToString(bytes, android.util.Base64.NO_WRAP)
    }

    fun base64DecodeBytes(data: String): ByteArray {
        return android.util.Base64.decode(data, android.util.Base64.DEFAULT)
    }

    // --- JS绑定用 ---

    fun createJsObject(): Any {
        val module = this
        return object {
            fun md5(s: String) = module.md5(s)
            fun sha1(s: String) = module.sha1(s)
            fun sha256(s: String) = module.sha256(s)
            fun sha512(s: String) = module.sha512(s)
            fun random(len: Int) = module.randomString(len)
            fun uuid() = module.uuid()
            fun base64Encode(s: String) = module.base64Encode(s)
            fun base64Decode(s: String) = module.base64Decode(s)
            fun aesEncrypt(data: String, key: String, iv: String = "") = module.aesEncrypt(data, key, iv)
            fun aesDecrypt(data: String, key: String, iv: String = "") = module.aesDecrypt(data, key, iv)
        }
    }
}
