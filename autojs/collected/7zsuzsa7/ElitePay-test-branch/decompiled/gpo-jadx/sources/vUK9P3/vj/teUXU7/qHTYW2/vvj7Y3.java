package vUK9P3.vj.teUXU7.qHTYW2;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;

/* JADX INFO: loaded from: classes2.dex */
public class vvj7Y3 {
    private static final String ALGORITHM;
    private static final String CHARSET;
    public static final String NAME;
    private static final String TRANSFORMATION;
    private static Context context;
    private static vvj7Y3 sHelper;
    private static SharedPreferences sp;
    private SharedPreferences.Editor editor;
    private Gson mGson;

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
            java.lang.String r0 = "DnQG"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.ALGORITHM = r0
            java.lang.String r0 = "DnQZ"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.CHARSET = r0
            java.lang.String r0 = "DnQz"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.NAME = r0
            java.lang.String r0 = "DnQh"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.TRANSFORMATION = r0
            goto L26
        L22:
            r0 = 1
            if (r0 == 0) goto L22
            goto L26
        L26:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private vvj7Y3() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String ehRLm0(java.lang.String r5) throws java.lang.Exception {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = nB02H1()
            r1 = 0
            r2 = 16
            java.lang.String r0 = r0.substring(r1, r2)
            java.lang.String r1 = nB02H1()
            r2 = 17
            r3 = 33
            java.lang.String r1 = r1.substring(r2, r3)
            javax.crypto.spec.SecretKeySpec r2 = new javax.crypto.spec.SecretKeySpec
            java.lang.String r3 = "DnQq"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            byte[] r0 = r0.getBytes(r3)
            java.lang.String r4 = "DnQV"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            r2.<init>(r0, r4)
            javax.crypto.spec.IvParameterSpec r0 = new javax.crypto.spec.IvParameterSpec
            byte[] r1 = r1.getBytes(r3)
            r0.<init>(r1)
            java.lang.String r1 = "DnQv"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            javax.crypto.Cipher r1 = javax.crypto.Cipher.getInstance(r1)
            r4 = 1
            r1.init(r4, r2, r0)
            byte[] r5 = r5.getBytes(r3)
            byte[] r5 = r1.doFinal(r5)
            r0 = 2
            java.lang.String r5 = android.util.Base64.encodeToString(r5, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.ehRLm0(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String gMtuj7(java.lang.String r5) throws java.lang.Exception {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = nB02H1()
            r1 = 0
            r2 = 16
            java.lang.String r0 = r0.substring(r1, r2)
            java.lang.String r1 = nB02H1()
            r2 = 17
            r3 = 33
            java.lang.String r1 = r1.substring(r2, r3)
            javax.crypto.spec.SecretKeySpec r2 = new javax.crypto.spec.SecretKeySpec
            java.lang.String r3 = "DnQp"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            byte[] r0 = r0.getBytes(r3)
            java.lang.String r4 = "DnQy"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            r2.<init>(r0, r4)
            javax.crypto.spec.IvParameterSpec r0 = new javax.crypto.spec.IvParameterSpec
            byte[] r1 = r1.getBytes(r3)
            r0.<init>(r1)
            java.lang.String r1 = "DnQl"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            javax.crypto.Cipher r1 = javax.crypto.Cipher.getInstance(r1)
            r4 = 2
            r1.init(r4, r2, r0)
            byte[] r5 = android.util.Base64.decode(r5, r4)
            byte[] r5 = r1.doFinal(r5)
            java.lang.String r0 = new java.lang.String
            r0.<init>(r5, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.gMtuj7(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean getBoolean(java.lang.String r1, boolean r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = getStringValue(r1)
            if (r1 == 0) goto L10
            boolean r2 = java.lang.Boolean.parseBoolean(r1)     // Catch: java.lang.Exception -> L10
        L10:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getBoolean(java.lang.String, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static double getDouble(java.lang.String r1, double r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = getStringValue(r1)
            if (r1 == 0) goto L10
            double r2 = java.lang.Double.parseDouble(r1)     // Catch: java.lang.NumberFormatException -> L10
        L10:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getDouble(java.lang.String, double):double");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static float getFloat(android.content.Context r1, java.lang.String r2, float r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = getStringValue(r2)
            if (r1 == 0) goto L10
            float r3 = java.lang.Float.parseFloat(r1)     // Catch: java.lang.NumberFormatException -> L10
        L10:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getFloat(android.content.Context, java.lang.String, float):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3 getInstance() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3 r0 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.sHelper
            if (r0 != 0) goto L10
            vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3 r0 = new vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3
            r0.<init>()
            vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.sHelper = r0
        L10:
            vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3 r0 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.sHelper
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getInstance():vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static long getLong(android.content.Context r1, java.lang.String r2, long r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = getStringValue(r2)
            if (r1 == 0) goto L10
            long r3 = java.lang.Long.parseLong(r1)     // Catch: java.lang.NumberFormatException -> L10
        L10:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getLong(android.content.Context, java.lang.String, long):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String getStringValue(java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DnQM"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            android.content.Context r1 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.context     // Catch: java.lang.Exception -> L2a
            java.lang.String r2 = "EcpayConfig"
            r3 = 0
            android.content.SharedPreferences r1 = r1.getSharedPreferences(r2, r3)     // Catch: java.lang.Exception -> L2a
            vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.sp = r1     // Catch: java.lang.Exception -> L2a
            r2 = 0
            java.lang.String r4 = ucu082.iVZTT7.cO4yr1.getString(r1, r4, r2)     // Catch: java.lang.Exception -> L2a
            if (r4 == 0) goto L29
            boolean r1 = r4.equals(r0)     // Catch: java.lang.Exception -> L2a
            if (r1 == 0) goto L24
            goto L29
        L24:
            java.lang.String r4 = gMtuj7(r4)     // Catch: java.lang.Exception -> L2a
            return r4
        L29:
            return r0
        L2a:
            r4 = move-exception
            java.lang.String r1 = "DnQk"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = "DnQg"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            android.util.Log.e(r1, r2, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getStringValue(java.lang.String):java.lang.String");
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
            android.content.Context r0 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.context
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            android.content.Context r1 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.context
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.nB02H1():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void clear() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.SharedPreferences$Editor r0 = r1.editor
            android.content.SharedPreferences$Editor r0 = r0.clear()
            r0.commit()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.clear():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean contains(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.SharedPreferences r0 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.sp
            boolean r2 = r0.contains(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.contains(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean getBooleanValue(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            boolean r2 = getBoolean(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getBooleanValue(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public <T> java.util.HashMap<java.lang.String, T> getHashmapData(java.lang.String r5, java.lang.Class<T> r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.SharedPreferences r0 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.sp
            java.lang.String r1 = "DnQd"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r5 = ucu082.iVZTT7.cO4yr1.getString(r0, r5, r1)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            boolean r1 = android.text.TextUtils.isEmpty(r5)
            if (r1 == 0) goto L1d
            return r0
        L1d:
            com.google.gson.JsonParser r1 = new com.google.gson.JsonParser
            r1.<init>()
            com.google.gson.JsonElement r5 = r1.parse(r5)
            com.google.gson.JsonObject r5 = r5.getAsJsonObject()
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L32:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L58
            java.lang.Object r1 = r5.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
            java.lang.String r1 = r1.toString()
            com.google.gson.Gson r3 = r4.mGson
            java.lang.Object r1 = r3.fromJson(r1, r6)
            r0.put(r2, r1)
            goto L32
        L58:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getHashmapData(java.lang.String, java.lang.Class):java.util.HashMap");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public long getLongValue(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.SharedPreferences r0 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.sp
            java.lang.String r1 = "DnQa"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            ucu082.iVZTT7.cO4yr1.getString(r0, r3, r1)
            android.content.SharedPreferences r0 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.sp     // Catch: java.lang.Exception -> L34 java.lang.NumberFormatException -> L3b
            r1 = 0
            java.lang.String r3 = ucu082.iVZTT7.cO4yr1.getString(r0, r3, r1)     // Catch: java.lang.Exception -> L34 java.lang.NumberFormatException -> L3b
            java.lang.String r0 = "DnQS"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            if (r3 == 0) goto L2f
            boolean r1 = r3.equals(r0)     // Catch: java.lang.Exception -> L34 java.lang.NumberFormatException -> L3b
            if (r1 == 0) goto L26
            goto L2f
        L26:
            java.lang.String r3 = gMtuj7(r3)     // Catch: java.lang.Exception -> L34 java.lang.NumberFormatException -> L3b
            long r0 = java.lang.Long.parseLong(r3)     // Catch: java.lang.Exception -> L34 java.lang.NumberFormatException -> L3b
            return r0
        L2f:
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Exception -> L34 java.lang.NumberFormatException -> L3b
            return r0
        L34:
            r3 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r3)
            throw r0
        L3b:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getLongValue(java.lang.String):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3 init(android.content.Context r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.context = r3
            com.google.gson.Gson r3 = new com.google.gson.Gson
            r3.<init>()
            r2.mGson = r3
            android.content.Context r3 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.context
            java.lang.String r0 = "DnQu"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r1 = 0
            android.content.SharedPreferences r3 = r3.getSharedPreferences(r0, r1)
            vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.sp = r3
            android.content.SharedPreferences$Editor r3 = r3.edit()
            r2.editor = r3
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.init(android.content.Context):vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void putBooleanValue(java.lang.String r2, java.lang.Boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.SharedPreferences r0 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.sp
            android.content.SharedPreferences$Editor r0 = r0.edit()
            r1.editor = r0
            boolean r3 = r3.booleanValue()
            r0.putBoolean(r2, r3)
            android.content.SharedPreferences$Editor r2 = r1.editor
            r2.commit()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.putBooleanValue(java.lang.String, java.lang.Boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void putEncryptStringValue(java.lang.String r2, java.lang.String r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.SharedPreferences r2 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.sp
            android.content.SharedPreferences$Editor r2 = r2.edit()
            r1.editor = r2
            r2.commit()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.putEncryptStringValue(java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public <T> boolean putHashmapData(java.lang.String r2, java.util.HashMap<java.lang.String, T> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L1f
            int r0 = r3.size()
            if (r0 <= 0) goto L1f
            com.google.gson.Gson r0 = r1.mGson
            java.lang.String r3 = r0.toJson(r3)
            android.content.SharedPreferences$Editor r0 = r1.editor
            r0.putString(r2, r3)
            android.content.SharedPreferences$Editor r2 = r1.editor
            r2.commit()
            r2 = 1
            goto L20
        L1f:
            r2 = 0
        L20:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.putHashmapData(java.lang.String, java.util.HashMap):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void putLongValue(java.lang.String r2, long r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.SharedPreferences r0 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.sp
            android.content.SharedPreferences$Editor r0 = r0.edit()
            r1.editor = r0
            r0.putLong(r2, r3)
            android.content.SharedPreferences$Editor r2 = r1.editor
            r2.commit()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.putLongValue(java.lang.String, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void putStringValue(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r5 = ehRLm0(r5)     // Catch: java.lang.Exception -> L20
            android.content.Context r0 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.context     // Catch: java.lang.Exception -> L20
            java.lang.String r1 = "EcpayConfig"
            r2 = 0
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r1, r2)     // Catch: java.lang.Exception -> L20
            vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.sp = r0     // Catch: java.lang.Exception -> L20
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Exception -> L20
            android.content.SharedPreferences$Editor r4 = r0.putString(r4, r5)     // Catch: java.lang.Exception -> L20
            r4.apply()     // Catch: java.lang.Exception -> L20
            goto L24
        L20:
            r4 = move-exception
            r4.printStackTrace()
        L24:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.putStringValue(java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void remove(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.SharedPreferences$Editor r0 = r1.editor
            r0.remove(r2)
            android.content.SharedPreferences$Editor r2 = r1.editor
            r2.commit()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.remove(java.lang.String):void");
    }
}
