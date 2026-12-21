package com.github.miachm.sods;

import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.ShortBufferException;
import javax.crypto.AEADBadTagException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.io.ByteArrayOutputStream;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;

import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

/**
 * ODF package encryption and decryption (AES-256-CBC and legacy Blowfish CFB).
 * <p>
 * Replacement of the SODS 1.10.1 class of the same name (roadmap D244, Q146 (a)). The original PBKDF2 called
 * {@code Mac.doFinal} with a new array in every round; on Android each call crosses into native code, and a package
 * with an own salt per entry took about 23 s to open on an API 24 emulator (100,000 rounds for every entry). This
 * version derives the key with the platform's {@code PBKDF2WithHmacSHA1And8bit} where it exists and otherwise with
 * a loop that reuses one Mac and its buffers. A cipher or digest the device does not provide fails with an
 * {@link OperationNotSupportedException} naming it (roadmap D247) instead of passing for a wrong password; everything
 * else is unchanged. Classes of the sods-shaded project precede the SODS jar in the shaded jar, so this class replaces
 * the original one.
 * <p>
 * zh-CN: SODS 1.10.1 同名类的替换 (路线图 D244, Q146 (a)). 原 PBKDF2 每一轮都用新数组调用 {@code Mac.doFinal},
 * 在 Android 上每次都进入本机代码, 每个条目各有盐值的加密包在 API 24 模拟器上打开约需 23 s (每个条目 100,000 轮).
 * 本版本在平台提供 {@code PBKDF2WithHmacSHA1And8bit} 时用它派生密钥, 否则用复用同一个 Mac 与缓冲区的循环. 设备不提供的加密或摘要算法
 * 以写明算法名的 {@link OperationNotSupportedException} 失败 (路线图 D247), 不再当作密码错误; 其余不变.
 * sods-shaded 工程自身的类在合并 jar 中先于 SODS jar, 因此本类取代原类.
 *
 * @see <a href="https://docs.oasis-open.org/office/v1.2/os/OpenDocument-v1.2-os-part3.html">ODF Part 3</a>
 */
class OdfEncryption {

    static final String CHECKSUM_TYPE_SHA256_1K =
            "urn:oasis:names:tc:opendocument:xmlns:manifest:1.0#sha256-1k";
    static final String ALGORITHM_AES256_CBC = "http://www.w3.org/2001/04/xmlenc#aes256-cbc";
    static final String START_KEY_SHA256 = "http://www.w3.org/2000/09/xmldsig#sha256";
    private static final int GCM_TAG_BITS = 128;

    private static final int AES_ITERATIONS = 100000;
    private static final int SALT_LENGTH = 16;
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    private OdfEncryption() {
    }

    static boolean shouldEncryptEntry(String path, String password) {
        if (password == null || password.isEmpty()) {
            return false;
        }
        if (path == null || path.endsWith("/")) {
            return false;
        }
        return !"mimetype".equals(path) && !"META-INF/manifest.xml".equals(path);
    }

    static byte[] decrypt(byte[] encrypted, OdfEncryptionMetadata meta, String password)
            throws WrongPasswordException {
        if (password == null || password.isEmpty()) {
            throw new WrongPasswordException("Document is password protected");
        }
        validateSupportedLegacyEncryption(meta);
        if (meta.salt == null || meta.initialisationVector == null) {
            throw new WrongPasswordException("Encrypted entry is missing salt or IV in manifest");
        }
        boolean aes = meta.isAesCbc();
        String transformation = aes ? "AES/CBC/ISO10126Padding" : "Blowfish/CFB/NoPadding";
        try {
            byte[] salt = Base64.getDecoder().decode(meta.salt);
            byte[] iv = Base64.getDecoder().decode(meta.initialisationVector);
            byte[] startKey = digestPassword(password, aes);
            SecretKeySpec key = deriveKey(startKey, salt, meta.iterationCount, meta.derivedKeySize, aes);

            Cipher cipher = Cipher.getInstance(transformation);
            cipher.init(Cipher.DECRYPT_MODE, key, new IvParameterSpec(iv));
            byte[] deflated = cipher.doFinal(encrypted);

            if (!checksumMatches(deflated, meta.checksum, aes)) {
                throw new WrongPasswordException("Incorrect password");
            }

            return inflate(deflated, meta.originalSize);
        } catch (WrongPasswordException e) {
            throw e;
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
            throw unavailable(meta, transformation, e);
        } catch (Exception e) {
            throw new WrongPasswordException("Incorrect password");
        }
    }

    static byte[] decryptEncryptedPackage(byte[] encryptedPackage, OdfEncryptionMetadata meta, String password)
            throws WrongPasswordException {
        if (password == null || password.isEmpty()) {
            throw new WrongPasswordException("Document is password protected");
        }
        validateSupportedPackageEncryption(meta);
        try {
            byte[] salt = Base64.getDecoder().decode(meta.salt);
            byte[] iv = Base64.getDecoder().decode(meta.initialisationVector);
            byte[] startKey = digestPassword(password, true);
            byte[] key = argon2id(startKey, salt, meta.argon2Iterations, meta.argon2Memory,
                    meta.argon2Lanes, meta.derivedKeySize);

            byte[] encrypted = encryptedPackage;
            if (startsWith(encryptedPackage, iv)) {
                encrypted = new byte[encryptedPackage.length - iv.length];
                System.arraycopy(encryptedPackage, iv.length, encrypted, 0, encrypted.length);
            }

            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.DECRYPT_MODE, new SecretKeySpec(key, "AES"), new GCMParameterSpec(GCM_TAG_BITS, iv));
            byte[] deflated = cipher.doFinal(encrypted);
            return inflate(deflated, meta.originalSize);
        } catch (AEADBadTagException e) {
            throw new WrongPasswordException("Incorrect password");
        } catch (WrongPasswordException e) {
            throw e;
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
            throw unavailable(meta, "AES/GCM/NoPadding", e);
        } catch (Exception e) {
            throw new WrongPasswordException("Incorrect password");
        }
    }

    static EncryptResult encrypt(byte[] plaintext, String password) {
        try {
            byte[] deflated = deflate(plaintext);
            boolean aes = true;
            byte[] startKey = digestPassword(password, aes);
            String checksum = checksum(deflated, aes);

            byte[] salt = new byte[SALT_LENGTH];
            SECURE_RANDOM.nextBytes(salt);
            SecretKeySpec key = deriveKey(startKey, salt, AES_ITERATIONS, 32, aes);

            byte[] iv = new byte[16];
            SECURE_RANDOM.nextBytes(iv);
            Cipher cipher = Cipher.getInstance("AES/CBC/ISO10126Padding");
            cipher.init(Cipher.ENCRYPT_MODE, key, new IvParameterSpec(iv));
            byte[] ciphertext = cipher.doFinal(deflated, 0, deflated.length);

            OdfEncryptionMetadata.Builder metaBuilder = new OdfEncryptionMetadata.Builder();
            metaBuilder.originalSize = plaintext.length;
            metaBuilder.checksum = checksum;
            metaBuilder.checksumType = CHECKSUM_TYPE_SHA256_1K;
            metaBuilder.algorithmName = ALGORITHM_AES256_CBC;
            metaBuilder.initialisationVector = Base64.getEncoder().encodeToString(iv);
            metaBuilder.keyDerivationName = "PBKDF2";
            metaBuilder.salt = Base64.getEncoder().encodeToString(salt);
            metaBuilder.iterationCount = AES_ITERATIONS;
            metaBuilder.derivedKeySize = 32;
            metaBuilder.startKeyGenerationName = START_KEY_SHA256;
            metaBuilder.startKeySize = 32;
            OdfEncryptionMetadata metadata = metaBuilder.build();

            return new EncryptResult(ciphertext, metadata);
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
            throw new OperationNotSupportedException("The ODF encryption algorithm " + ALGORITHM_AES256_CBC
                    + " (AES/CBC/ISO10126Padding) is not available on this device: " + e.getMessage());
        } catch (Exception e) {
            throw new GenerateOdsException(e);
        }
    }

    static class EncryptResult {
        final byte[] ciphertext;
        final OdfEncryptionMetadata metadata;

        EncryptResult(byte[] ciphertext, OdfEncryptionMetadata metadata) {
            this.ciphertext = ciphertext;
            this.metadata = metadata;
        }
    }

    private static byte[] digestPassword(String password, boolean aes) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance(aes ? "SHA-256" : "SHA-1");
        return md.digest(password.getBytes(StandardCharsets.UTF_8));
    }

    private static byte[] argon2id(byte[] startKey, byte[] salt, int iterations, int memory, int lanes, int keyBytes) {
        return Kdf.argon2id(startKey, salt, iterations, memory, lanes, keyBytes);
    }

    private static SecretKeySpec deriveKey(byte[] startKey, byte[] salt, int iterations, int keyBytes, boolean aes)
            throws NoSuchAlgorithmException, InvalidKeyException {
        byte[] dk = pbkdf2HmacSha1(startKey, salt, iterations, keyBytes);
        return new SecretKeySpec(dk, aes ? "AES" : "Blowfish");
    }

    /** Android name of PBKDF2 with HMAC-SHA1 that takes the low 8 bits of each password char (API 19+). */
    private static final String PBKDF2_8BIT = "PBKDF2WithHmacSHA1And8bit";

    /** {@code null} until the first derivation, then whether {@link #PBKDF2_8BIT} exists. */
    private static volatile Boolean pbkdf2Factory8bit;

    // PBKDF2 (RFC 2898) with HMAC-SHA1, used by every ODF 1.2 package (AES and legacy Blowfish).
    private static byte[] pbkdf2HmacSha1(byte[] password, byte[] salt, int iterationCount, int keyLength)
            throws NoSuchAlgorithmException, InvalidKeyException {
        byte[] derived = pbkdf2WithFactory(password, salt, iterationCount, keyLength);
        return derived != null ? derived : pbkdf2WithMac(password, salt, iterationCount, keyLength);
    }

    /**
     * The start key is binary, so it goes in as chars that carry one byte each; only the 8-bit variant keeps them
     * (the standard {@code PBKDF2WithHmacSHA1} encodes the chars as UTF-8). Returns {@code null} where the variant
     * does not exist (desktop JVMs).
     */
    private static byte[] pbkdf2WithFactory(byte[] password, byte[] salt, int iterationCount, int keyLength) {
        if (Boolean.FALSE.equals(pbkdf2Factory8bit)) return null;
        SecretKeyFactory factory;
        try {
            factory = SecretKeyFactory.getInstance(PBKDF2_8BIT);
        } catch (NoSuchAlgorithmException e) {
            pbkdf2Factory8bit = Boolean.FALSE;
            return null;
        }
        char[] chars = new char[password.length];
        for (int i = 0; i < password.length; i++) {
            chars[i] = (char) (password[i] & 0xFF);
        }
        PBEKeySpec spec = new PBEKeySpec(chars, salt, iterationCount, keyLength * 8);
        try {
            byte[] key = factory.generateSecret(spec).getEncoded();
            if (key == null || key.length != keyLength) return null;
            pbkdf2Factory8bit = Boolean.TRUE;
            return key;
        } catch (InvalidKeySpecException | RuntimeException e) {
            return null;
        } finally {
            spec.clearPassword();
            Arrays.fill(chars, '\0');
        }
    }

    // One Mac initialised once; each round reuses the output buffer instead of allocating a new array.
    private static byte[] pbkdf2WithMac(byte[] password, byte[] salt, int iterationCount, int keyLength)
            throws NoSuchAlgorithmException, InvalidKeyException {
        Mac hmac = Mac.getInstance("HmacSHA1");
        hmac.init(new SecretKeySpec(password, "HmacSHA1"));
        int hmacLen = hmac.getMacLength();
        int blocks = (keyLength + hmacLen - 1) / hmacLen;
        byte[] dk = new byte[keyLength];
        byte[] u = new byte[hmacLen];
        byte[] t = new byte[hmacLen];
        try {
            for (int i = 1; i <= blocks; i++) {
                hmac.update(salt);
                hmac.update(new byte[]{(byte) (i >>> 24), (byte) (i >>> 16), (byte) (i >>> 8), (byte) i});
                hmac.doFinal(u, 0);
                System.arraycopy(u, 0, t, 0, hmacLen);
                for (int j = 1; j < iterationCount; j++) {
                    hmac.update(u);
                    hmac.doFinal(u, 0);
                    for (int k = 0; k < hmacLen; k++) {
                        t[k] ^= u[k];
                    }
                }
                int offset = (i - 1) * hmacLen;
                System.arraycopy(t, 0, dk, offset, Math.min(hmacLen, keyLength - offset));
            }
        } catch (ShortBufferException e) {
            throw new IllegalStateException(e);
        }
        return dk;
    }

    private static byte[] deflate(byte[] data) {
        Deflater deflater = new Deflater(Deflater.DEFLATED, true);
        deflater.setInput(data);
        deflater.finish();
        ByteArrayOutputStream baos = new ByteArrayOutputStream(Math.max(data.length, 64));
        byte[] buffer = new byte[4096];
        while (!deflater.finished()) {
            int count = deflater.deflate(buffer);
            baos.write(buffer, 0, count);
        }
        deflater.end();
        return baos.toByteArray();
    }

    private static void validateSupportedLegacyEncryption(OdfEncryptionMetadata meta) {
        if (!meta.isPbkdf2()) {
            throw unsupported(meta, "key derivation function", meta.keyDerivationName);
        }
        if (!meta.isAesCbc() && !meta.isBlowfishCfb()) {
            throw unsupported(meta, "encryption algorithm", meta.algorithmName);
        }
    }

    private static void validateSupportedPackageEncryption(OdfEncryptionMetadata meta) {
        if (!meta.isArgon2id()) {
            throw unsupported(meta, "key derivation function", meta.keyDerivationName);
        }
        if (!meta.isAesGcm()) {
            throw unsupported(meta, "encryption algorithm", meta.algorithmName);
        }
        if (meta.derivedKeySize != 32) {
            throw unsupported(meta, "AES-GCM key size", String.valueOf(meta.derivedKeySize));
        }
    }

    private static OperationNotSupportedException unavailable(OdfEncryptionMetadata meta, String transformation, Exception cause) {
        return new OperationNotSupportedException("The ODF encryption algorithm " + meta.algorithmName + " (" + transformation
                + ") is not available on this device: " + cause.getMessage());
    }

    private static OperationNotSupportedException unsupported(OdfEncryptionMetadata meta, String field, String value) {
        return new OperationNotSupportedException("Unsupported ODF encryption " + field + ": " + value
                + " (algorithm=" + meta.algorithmName + ", key-derivation=" + meta.keyDerivationName + ")");
    }

    private static boolean startsWith(byte[] data, byte[] prefix) {
        if (data == null || prefix == null || data.length < prefix.length) {
            return false;
        }
        for (int i = 0; i < prefix.length; i++) {
            if (data[i] != prefix[i]) {
                return false;
            }
        }
        return true;
    }

    private static byte[] inflate(byte[] deflated, int originalSize) throws DataFormatException {
        Inflater inflater = new Inflater(true);
        inflater.setInput(deflated);
        if (originalSize > 0) {
            byte[] output = new byte[originalSize];
            int inflated = inflater.inflate(output);
            inflater.end();
            if (inflated != originalSize) {
                byte[] trimmed = new byte[inflated];
                System.arraycopy(output, 0, trimmed, 0, inflated);
                return trimmed;
            }
            return output;
        }
        // originalSize unknown (manifest size attribute absent); inflate into a growing buffer
        ByteArrayOutputStream baos = new ByteArrayOutputStream(deflated.length * 4);
        byte[] buf = new byte[4096];
        int n;
        while ((n = inflater.inflate(buf)) > 0) {
            baos.write(buf, 0, n);
        }
        inflater.end();
        return baos.toByteArray();
    }

    private static String checksum(byte[] deflated, boolean aes) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance(aes ? "SHA-256" : "SHA-1");
        int len = Math.min(deflated.length, 1024);
        md.update(deflated, 0, len);
        return Base64.getEncoder().encodeToString(md.digest());
    }

    private static boolean checksumMatches(byte[] deflated, String expected, boolean aes)
            throws NoSuchAlgorithmException {
        if (expected == null) {
            return true;  // checksum is optional in ODF 1.0/1.1; skip validation when absent
        }
        return checksum(deflated, aes).equals(expected);
    }
}
