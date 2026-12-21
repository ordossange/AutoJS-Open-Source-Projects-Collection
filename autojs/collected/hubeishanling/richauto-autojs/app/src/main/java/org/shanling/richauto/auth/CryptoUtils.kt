package org.shanling.richauto.auth

import android.util.Base64
import java.security.KeyFactory
import java.security.interfaces.RSAPrivateKey
import java.security.interfaces.RSAPublicKey
import java.security.spec.PKCS8EncodedKeySpec
import java.security.spec.X509EncodedKeySpec
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.spec.SecretKeySpec

/**
 * 加密工具类
 * 实现与前端相同的加密方式：AES + RSA 混合加密
 */
object CryptoUtils {

    private const val AES_ALGORITHM = "AES"
    private const val AES_TRANSFORMATION = "AES/ECB/PKCS5Padding"
    private const val RSA_ALGORITHM = "RSA"
    private const val RSA_TRANSFORMATION = "RSA/ECB/PKCS1Padding"
    private const val AES_KEY_SIZE = 256

    /**
     * 生成随机 AES 密钥（32 字节）
     */
    fun generateAesKey(): ByteArray {
        val keyGenerator = KeyGenerator.getInstance(AES_ALGORITHM)
        keyGenerator.init(AES_KEY_SIZE)
        val secretKey = keyGenerator.generateKey()
        return secretKey.encoded
    }

    /**
     * 将字节数组转换为 Base64 字符串
     */
    fun encryptBase64(data: ByteArray): String {
        return Base64.encodeToString(data, Base64.NO_WRAP)
    }

    /**
     * 将 Base64 字符串转换为字节数组
     */
    fun decryptBase64(data: String): ByteArray {
        return Base64.decode(data, Base64.NO_WRAP)
    }

    /**
     * 使用 AES 密钥加密数据
     */
    fun encryptWithAes(data: String, aesKey: ByteArray): String {
        val cipher = Cipher.getInstance(AES_TRANSFORMATION)
        val secretKey = SecretKeySpec(aesKey, AES_ALGORITHM)
        cipher.init(Cipher.ENCRYPT_MODE, secretKey)
        val encrypted = cipher.doFinal(data.toByteArray(Charsets.UTF_8))
        return Base64.encodeToString(encrypted, Base64.NO_WRAP)
    }

    /**
     * 使用 AES 密钥解密数据
     */
    fun decryptWithAes(encryptedData: String, aesKey: ByteArray): String {
        val cipher = Cipher.getInstance(AES_TRANSFORMATION)
        val secretKey = SecretKeySpec(aesKey, AES_ALGORITHM)
        cipher.init(Cipher.DECRYPT_MODE, secretKey)
        val decrypted = cipher.doFinal(Base64.decode(encryptedData, Base64.NO_WRAP))
        return String(decrypted, Charsets.UTF_8)
    }

    /**
     * 使用 RSA 公钥加密数据
     * @param data 要加密的数据
     * @param publicKeyStr RSA 公钥字符串（PEM 格式）
     */
    fun encryptWithRsa(data: String, publicKeyStr: String): String {
        val publicKey = getPublicKey(publicKeyStr)
        val cipher = Cipher.getInstance(RSA_TRANSFORMATION)
        cipher.init(Cipher.ENCRYPT_MODE, publicKey)
        val encrypted = cipher.doFinal(data.toByteArray(Charsets.UTF_8))
        return Base64.encodeToString(encrypted, Base64.NO_WRAP)
    }

    /**
     * 从 PEM 格式的公钥字符串获取 PublicKey 对象
     */
    private fun getPublicKey(publicKeyStr: String): RSAPublicKey {
        // 移除 PEM 格式的头部和尾部
        val key = publicKeyStr
            .replace("-----BEGIN PUBLIC KEY-----", "")
            .replace("-----END PUBLIC KEY-----", "")
            .replace("\n", "")
            .replace("\r", "")
            .replace(" ", "")

        val keyBytes = Base64.decode(key, Base64.NO_WRAP)
        val keySpec = X509EncodedKeySpec(keyBytes)
        val keyFactory = KeyFactory.getInstance(RSA_ALGORITHM)
        return keyFactory.generatePublic(keySpec) as RSAPublicKey
    }

    /**
     * 使用 RSA 私钥解密数据
     * @param encryptedData 加密的数据（Base64 字符串）
     * @param privateKeyStr RSA 私钥字符串（PEM 格式或 Base64 字符串）
     * @return 解密后的字符串
     */
    fun decryptWithRsa(encryptedData: String, privateKeyStr: String): String {
        val privateKey = getPrivateKey(privateKeyStr)
        val cipher = Cipher.getInstance(RSA_TRANSFORMATION)
        cipher.init(Cipher.DECRYPT_MODE, privateKey)
        val decrypted = cipher.doFinal(Base64.decode(encryptedData, Base64.NO_WRAP))
        return String(decrypted, Charsets.UTF_8)
    }

    /**
     * 从 PEM 格式的私钥字符串获取 PrivateKey 对象
     */
    private fun getPrivateKey(privateKeyStr: String): RSAPrivateKey {
        // 移除 PEM 格式的头部和尾部
        val key = privateKeyStr
            .replace("-----BEGIN PRIVATE KEY-----
REDACTED
-----END PRIVATE KEY-----", "")
            .replace("-----BEGIN PRIVATE KEY-----
REDACTED
-----END PRIVATE KEY-----", "")
            .replace("\n", "")
            .replace("\r", "")
            .replace(" ", "")

        val keyBytes = Base64.decode(key, Base64.NO_WRAP)
        val keySpec = PKCS8EncodedKeySpec(keyBytes)
        val keyFactory = KeyFactory.getInstance(RSA_ALGORITHM)
        return keyFactory.generatePrivate(keySpec) as RSAPrivateKey
    }

    /**
     * 生成随机字符串（32 位）
     */
    fun generateRandomString(): String {
        val chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789"
        return (1..32)
            .map { chars.random() }
            .joinToString("")
    }

    /**
     * 将随机字符串转换为 AES 密钥（UTF-8 编码，32 字节）
     */
    fun generateAesKeyFromString(): ByteArray {
        val randomString = generateRandomString()
        return randomString.toByteArray(Charsets.UTF_8)
    }
}



