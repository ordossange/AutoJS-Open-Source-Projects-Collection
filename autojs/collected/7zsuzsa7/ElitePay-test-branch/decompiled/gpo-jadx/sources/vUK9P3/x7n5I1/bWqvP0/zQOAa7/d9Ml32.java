package vUK9P3.x7n5I1.bWqvP0.zQOAa7;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class d9Ml32 {
    public static String ALGO;
    private static Context context;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static {
        /*
            r1 = 0
            java.lang.String r0 = "nPD9"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.x7n5I1.bWqvP0.zQOAa7.d9Ml32.ALGO = r0
            goto Le
        La:
            r0 = 1
            if (r0 == 0) goto La
            goto Le
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.zQOAa7.d9Ml32.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public d9Ml32() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.zQOAa7.d9Ml32.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String aIzMS4(byte[] r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
            r1 = 0
            r2 = r1
        Lc:
            int r3 = r7.length
            if (r2 >= r3) goto L37
            r3 = r7[r2]
            int r3 = r3 >>> 4
            r3 = r3 & 15
            r4 = r1
        L16:
            if (r3 < 0) goto L23
            r5 = 9
            if (r3 > r5) goto L23
            int r3 = r3 + 48
            char r3 = (char) r3
            r0.append(r3)
            goto L29
        L23:
            int r3 = r3 + 87
            char r3 = (char) r3
            r0.append(r3)
        L29:
            r3 = r7[r2]
            r3 = r3 & 15
            int r5 = r4 + 1
            r6 = 1
            if (r4 < r6) goto L35
            int r2 = r2 + 1
            goto Lc
        L35:
            r4 = r5
            goto L16
        L37:
            java.lang.String r7 = r0.toString()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.zQOAa7.d9Ml32.aIzMS4(byte[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String dR2gQ8(java.lang.String r3) throws java.security.NoSuchAlgorithmException, java.io.UnsupportedEncodingException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nPDr"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)
            java.lang.String r1 = "nPDX"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            byte[] r1 = r3.getBytes(r1)
            r2 = 0
            int r3 = r3.length()
            r0.update(r1, r2, r3)
            byte[] r3 = r0.digest()
            java.lang.String r3 = aIzMS4(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.zQOAa7.d9Ml32.dR2gQ8(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String e(javax.crypto.SecretKey r2, java.lang.String r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = vUK9P3.x7n5I1.bWqvP0.zQOAa7.d9Ml32.ALGO     // Catch: java.lang.Exception -> L23 java.security.InvalidKeyException -> L28 javax.crypto.BadPaddingException -> L2d javax.crypto.IllegalBlockSizeException -> L32 javax.crypto.NoSuchPaddingException -> L37 java.security.NoSuchAlgorithmException -> L3c
            javax.crypto.Cipher r0 = javax.crypto.Cipher.getInstance(r0)     // Catch: java.lang.Exception -> L23 java.security.InvalidKeyException -> L28 javax.crypto.BadPaddingException -> L2d javax.crypto.IllegalBlockSizeException -> L32 javax.crypto.NoSuchPaddingException -> L37 java.security.NoSuchAlgorithmException -> L3c
            r1 = 1
            r0.init(r1, r2)     // Catch: java.lang.Exception -> L23 java.security.InvalidKeyException -> L28 javax.crypto.BadPaddingException -> L2d javax.crypto.IllegalBlockSizeException -> L32 javax.crypto.NoSuchPaddingException -> L37 java.security.NoSuchAlgorithmException -> L3c
            java.nio.charset.Charset r2 = okhttp3.internal.Util.UTF_8     // Catch: java.lang.Exception -> L23 java.security.InvalidKeyException -> L28 javax.crypto.BadPaddingException -> L2d javax.crypto.IllegalBlockSizeException -> L32 javax.crypto.NoSuchPaddingException -> L37 java.security.NoSuchAlgorithmException -> L3c
            byte[] r2 = r3.getBytes(r2)     // Catch: java.lang.Exception -> L23 java.security.InvalidKeyException -> L28 javax.crypto.BadPaddingException -> L2d javax.crypto.IllegalBlockSizeException -> L32 javax.crypto.NoSuchPaddingException -> L37 java.security.NoSuchAlgorithmException -> L3c
            byte[] r2 = r0.doFinal(r2)     // Catch: java.lang.Exception -> L23 java.security.InvalidKeyException -> L28 javax.crypto.BadPaddingException -> L2d javax.crypto.IllegalBlockSizeException -> L32 javax.crypto.NoSuchPaddingException -> L37 java.security.NoSuchAlgorithmException -> L3c
            r0 = 2
            byte[] r2 = android.util.Base64.encode(r2, r0)     // Catch: java.lang.Exception -> L23 java.security.InvalidKeyException -> L28 javax.crypto.BadPaddingException -> L2d javax.crypto.IllegalBlockSizeException -> L32 javax.crypto.NoSuchPaddingException -> L37 java.security.NoSuchAlgorithmException -> L3c
            java.lang.String r2 = android.util.Base64.encodeToString(r2, r0)     // Catch: java.lang.Exception -> L23 java.security.InvalidKeyException -> L28 javax.crypto.BadPaddingException -> L2d javax.crypto.IllegalBlockSizeException -> L32 javax.crypto.NoSuchPaddingException -> L37 java.security.NoSuchAlgorithmException -> L3c
            return r2
        L23:
            r2 = move-exception
            r2.printStackTrace()
            goto L40
        L28:
            r2 = move-exception
            r2.printStackTrace()
            goto L40
        L2d:
            r2 = move-exception
            r2.printStackTrace()
            goto L40
        L32:
            r2 = move-exception
            r2.printStackTrace()
            goto L40
        L37:
            r2 = move-exception
            r2.printStackTrace()
            goto L40
        L3c:
            r2 = move-exception
            r2.printStackTrace()
        L40:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.zQOAa7.d9Ml32.e(javax.crypto.SecretKey, java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String ebKRS7(java.lang.String r7) throws java.lang.Exception {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 12
            byte[] r1 = new byte[r0]
            java.security.SecureRandom r2 = new java.security.SecureRandom
            r2.<init>()
            r2.nextBytes(r1)
            java.lang.String r2 = "nPDK"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            javax.crypto.Cipher r2 = javax.crypto.Cipher.getInstance(r2)
            javax.crypto.spec.GCMParameterSpec r3 = new javax.crypto.spec.GCMParameterSpec
            r4 = 128(0x80, float:1.8E-43)
            r3.<init>(r4, r1)
            java.lang.String r4 = nB02H1()
            r5 = 16
            r6 = 0
            java.lang.String r4 = r4.substring(r6, r5)
            javax.crypto.SecretKey r4 = jpRNW0(r4)
            r5 = 1
            r2.init(r5, r4, r3)
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r7 = r7.getBytes(r3)
            byte[] r7 = r2.doFinal(r7)
            int r2 = r7.length
            int r0 = r0 + r2
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
            r0.put(r1)
            r0.put(r7)
            byte[] r7 = r0.array()
            java.lang.String r7 = android.util.Base64.encodeToString(r7, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.zQOAa7.d9Ml32.ebKRS7(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String hVdr81(java.lang.String r4) throws java.security.GeneralSecurityException, java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = vUK9P3.x7n5I1.bWqvP0.zQOAa7.d9Ml32.context
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            android.content.Context r1 = vUK9P3.x7n5I1.bWqvP0.zQOAa7.d9Ml32.context
            java.lang.String r1 = r1.getPackageName()
            r2 = 64
            r3 = 0
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r1, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L19
            goto L1e
        L19:
            r0 = move-exception
            r0.printStackTrace()
            r0 = r3
        L1e:
            android.content.pm.Signature[] r0 = r0.signatures
            r1 = 0
            r0 = r0[r1]
            byte[] r0 = r0.toByteArray()
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream
            r2.<init>(r0)
            java.lang.String r0 = "X509"
            java.security.cert.CertificateFactory r3 = java.security.cert.CertificateFactory.getInstance(r0)     // Catch: java.security.cert.CertificateException -> L33
            goto L37
        L33:
            r0 = move-exception
            r0.printStackTrace()
        L37:
            java.security.cert.Certificate r0 = r3.generateCertificate(r2)     // Catch: java.security.cert.CertificateException -> L3e
            java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0     // Catch: java.security.cert.CertificateException -> L3e
            goto L42
        L3e:
            r0 = move-exception
            r0.printStackTrace()
        L42:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = nB02H1()
            r3 = 12
            java.lang.String r2 = r2.substring(r1, r3)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r1 = r4.substring(r1, r3)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            javax.crypto.SecretKey r0 = jpRNW0(r0)
            java.lang.String r4 = e(r0, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.zQOAa7.d9Ml32.hVdr81(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void init(android.content.Context r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r1 = r1.getApplicationContext()
            vUK9P3.x7n5I1.bWqvP0.zQOAa7.d9Ml32.context = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.zQOAa7.d9Ml32.init(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static javax.crypto.SecretKey jpRNW0(java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.crypto.spec.SecretKeySpec r0 = new javax.crypto.spec.SecretKeySpec
            byte[] r1 = r4.getBytes()
            byte[] r4 = r4.getBytes()
            int r4 = r4.length
            java.lang.String r2 = "nPDJ"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r3 = 0
            r0.<init>(r1, r3, r4, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.zQOAa7.d9Ml32.jpRNW0(java.lang.String):javax.crypto.SecretKey");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String nB02H1() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = vUK9P3.x7n5I1.bWqvP0.zQOAa7.d9Ml32.context
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            android.content.Context r1 = vUK9P3.x7n5I1.bWqvP0.zQOAa7.d9Ml32.context
            java.lang.String r1 = r1.getPackageName()
            r2 = 64
            r3 = 0
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r1, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L19
            goto L1e
        L19:
            r0 = move-exception
            r0.printStackTrace()
            r0 = r3
        L1e:
            android.content.pm.Signature[] r0 = r0.signatures
            r1 = 0
            r0 = r0[r1]
            byte[] r0 = r0.toByteArray()
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream
            r1.<init>(r0)
            java.lang.String r0 = "X509"
            java.security.cert.CertificateFactory r0 = java.security.cert.CertificateFactory.getInstance(r0)     // Catch: java.security.cert.CertificateException -> L3c
            if (r0 == 0) goto L40
            java.security.cert.Certificate r0 = r0.generateCertificate(r1)     // Catch: java.security.cert.CertificateException -> L3c
            java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0     // Catch: java.security.cert.CertificateException -> L3c
            r3 = r0
            goto L40
        L3c:
            r0 = move-exception
            r0.printStackTrace()
        L40:
            java.security.PublicKey r0 = r3.getPublicKey()
            java.security.interfaces.RSAPublicKey r0 = (java.security.interfaces.RSAPublicKey) r0
            java.math.BigInteger r0 = r0.getModulus()
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.zQOAa7.d9Ml32.nB02H1():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String vE91v1(java.lang.String r5) throws java.lang.Exception {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            byte[] r5 = android.util.Base64.decode(r5, r0)
            java.nio.ByteBuffer r5 = java.nio.ByteBuffer.wrap(r5)
            r1 = 12
            byte[] r1 = new byte[r1]
            r5.get(r1)
            int r2 = r5.remaining()
            byte[] r2 = new byte[r2]
            r5.get(r2)
            java.lang.String r5 = "nPDH"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            javax.crypto.Cipher r5 = javax.crypto.Cipher.getInstance(r5)
            javax.crypto.spec.GCMParameterSpec r3 = new javax.crypto.spec.GCMParameterSpec
            r4 = 128(0x80, float:1.8E-43)
            r3.<init>(r4, r1)
            java.lang.String r1 = nB02H1()
            r4 = 16
            java.lang.String r0 = r1.substring(r0, r4)
            javax.crypto.SecretKey r0 = jpRNW0(r0)
            r1 = 2
            r5.init(r1, r0, r3)
            byte[] r5 = r5.doFinal(r2)
            java.lang.String r0 = new java.lang.String
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8
            r0.<init>(r5, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.zQOAa7.d9Ml32.vE91v1(java.lang.String):java.lang.String");
    }
}
