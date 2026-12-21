package vUK9P3.x7n5I1.bWqvP0.xeE7L2.hGvFz8;

/* JADX INFO: loaded from: classes2.dex */
public class o5btp8 {
    private static final String CLIENT_AGREEMENT;
    private static final String CLIENT_TRUST_KEY;
    private static final String CLIENT_TRUST_KEYSTORE;
    private static final String CLIENT_TRUST_MANAGER;
    private static final String CLIENT_TRUST_PROVIDER;
    public static String SELF_CERT_PWD;
    public static String TRUST_CA_PWD;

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
            java.lang.String r0 = "nQn"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.x7n5I1.bWqvP0.xeE7L2.hGvFz8.o5btp8.CLIENT_AGREEMENT = r0
            java.lang.String r0 = "nQD"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.x7n5I1.bWqvP0.xeE7L2.hGvFz8.o5btp8.CLIENT_TRUST_KEY = r0
            java.lang.String r0 = "nQ7"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.x7n5I1.bWqvP0.xeE7L2.hGvFz8.o5btp8.CLIENT_TRUST_KEYSTORE = r0
            java.lang.String r0 = "nQ8"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.x7n5I1.bWqvP0.xeE7L2.hGvFz8.o5btp8.CLIENT_TRUST_MANAGER = r0
            java.lang.String r0 = "nQe"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.x7n5I1.bWqvP0.xeE7L2.hGvFz8.o5btp8.CLIENT_TRUST_PROVIDER = r0
            java.lang.String r0 = "nQm"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.x7n5I1.bWqvP0.xeE7L2.hGvFz8.o5btp8.SELF_CERT_PWD = r0
            java.lang.String r0 = "nQI"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.x7n5I1.bWqvP0.xeE7L2.hGvFz8.o5btp8.TRUST_CA_PWD = r0
            goto L3e
        L3a:
            r0 = 1
            if (r0 == 0) goto L3a
            goto L3e
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.hGvFz8.o5btp8.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public o5btp8() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.hGvFz8.o5btp8.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static javax.net.ssl.SSLSocketFactory hzAiM1(java.io.InputStream... r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.String r1 = "X.509"
            java.lang.String r2 = "BC"
            java.security.cert.CertificateFactory r1 = java.security.cert.CertificateFactory.getInstance(r1, r2)     // Catch: java.lang.Exception -> L5b
            java.lang.String r2 = "BKS"
            java.security.KeyStore r2 = java.security.KeyStore.getInstance(r2)     // Catch: java.lang.Exception -> L5b
            r2.load(r0)     // Catch: java.lang.Exception -> L5b
            int r3 = r9.length     // Catch: java.lang.Exception -> L5b
            r4 = 0
            r5 = r4
        L1a:
            if (r4 >= r3) goto L39
            r6 = r9[r4]     // Catch: java.lang.Exception -> L5b
            int r7 = r5 + 1
            java.lang.String r5 = java.lang.Integer.toString(r5)     // Catch: java.lang.Exception -> L5b
            java.security.cert.Certificate r8 = r1.generateCertificate(r6)     // Catch: java.lang.Exception -> L5b
            r2.setCertificateEntry(r5, r8)     // Catch: java.lang.Exception -> L5b
            if (r6 == 0) goto L35
            r6.close()     // Catch: java.io.IOException -> L31 java.lang.Exception -> L5b
            goto L35
        L31:
            r5 = move-exception
            r5.printStackTrace()     // Catch: java.lang.Exception -> L5b
        L35:
            int r4 = r4 + 1
            r5 = r7
            goto L1a
        L39:
            java.lang.String r9 = "TLS"
            javax.net.ssl.SSLContext r9 = javax.net.ssl.SSLContext.getInstance(r9)     // Catch: java.lang.Exception -> L5b
            java.lang.String r1 = javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm()     // Catch: java.lang.Exception -> L5b
            javax.net.ssl.TrustManagerFactory r1 = javax.net.ssl.TrustManagerFactory.getInstance(r1)     // Catch: java.lang.Exception -> L5b
            r1.init(r2)     // Catch: java.lang.Exception -> L5b
            javax.net.ssl.TrustManager[] r1 = r1.getTrustManagers()     // Catch: java.lang.Exception -> L5b
            java.security.SecureRandom r2 = new java.security.SecureRandom     // Catch: java.lang.Exception -> L5b
            r2.<init>()     // Catch: java.lang.Exception -> L5b
            r9.init(r0, r1, r2)     // Catch: java.lang.Exception -> L5b
            javax.net.ssl.SSLSocketFactory r9 = r9.getSocketFactory()     // Catch: java.lang.Exception -> L5b
            return r9
        L5b:
            r9 = move-exception
            r9.printStackTrace()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.hGvFz8.o5btp8.hzAiM1(java.io.InputStream[]):javax.net.ssl.SSLSocketFactory");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static javax.net.ssl.SSLSocketFactory rhgAr6() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = vUK9P3.x7n5I1.bWqvP0.zQOAa7.hDp6U6.getContext()     // Catch: java.lang.Exception -> L91
            android.content.res.Resources r0 = r0.getResources()     // Catch: java.lang.Exception -> L91
            int r1 = vUK9P3.x7n5I1.bWqvP0.R.raw.capk     // Catch: java.lang.Exception -> L91
            java.io.InputStream r0 = r0.openRawResource(r1)     // Catch: java.lang.Exception -> L91
            java.lang.String r1 = "PKCS12"
            java.security.KeyStore r1 = java.security.KeyStore.getInstance(r1)     // Catch: java.lang.Exception -> L91
            java.lang.String r2 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.hGvFz8.o5btp8.SELF_CERT_PWD     // Catch: java.lang.Exception -> L91
            char[] r2 = r2.toCharArray()     // Catch: java.lang.Exception -> L91
            r1.load(r0, r2)     // Catch: java.lang.Exception -> L91
            java.lang.String r2 = javax.net.ssl.KeyManagerFactory.getDefaultAlgorithm()     // Catch: java.lang.Exception -> L91
            javax.net.ssl.KeyManagerFactory r2 = javax.net.ssl.KeyManagerFactory.getInstance(r2)     // Catch: java.lang.Exception -> L91
            java.lang.String r3 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.hGvFz8.o5btp8.SELF_CERT_PWD     // Catch: java.lang.Exception -> L91
            char[] r3 = r3.toCharArray()     // Catch: java.lang.Exception -> L91
            r2.init(r1, r3)     // Catch: java.lang.Exception -> L91
            if (r0 == 0) goto L3d
            r0.close()     // Catch: java.io.IOException -> L39 java.lang.Exception -> L91
            goto L3d
        L39:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Exception -> L91
        L3d:
            java.lang.String r0 = "BKS"
            java.security.KeyStore r0 = java.security.KeyStore.getInstance(r0)     // Catch: java.lang.Exception -> L91
            android.content.Context r1 = vUK9P3.x7n5I1.bWqvP0.zQOAa7.hDp6U6.getContext()     // Catch: java.lang.Exception -> L91
            android.content.res.Resources r1 = r1.getResources()     // Catch: java.lang.Exception -> L91
            int r3 = vUK9P3.x7n5I1.bWqvP0.R.raw.cabks     // Catch: java.lang.Exception -> L91
            java.io.InputStream r1 = r1.openRawResource(r3)     // Catch: java.lang.Exception -> L91
            java.lang.String r3 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.hGvFz8.o5btp8.TRUST_CA_PWD     // Catch: java.lang.Exception -> L91
            char[] r3 = r3.toCharArray()     // Catch: java.lang.Exception -> L91
            r0.load(r1, r3)     // Catch: java.lang.Exception -> L91
            java.lang.String r1 = "TLS"
            javax.net.ssl.SSLContext r1 = javax.net.ssl.SSLContext.getInstance(r1)     // Catch: java.lang.Exception -> L91
            java.lang.String r3 = javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm()     // Catch: java.lang.Exception -> L91
            javax.net.ssl.TrustManagerFactory r3 = javax.net.ssl.TrustManagerFactory.getInstance(r3)     // Catch: java.lang.Exception -> L91
            r3.init(r0)     // Catch: java.lang.Exception -> L91
            java.lang.String r4 = javax.net.ssl.KeyManagerFactory.getDefaultAlgorithm()     // Catch: java.lang.Exception -> L91
            javax.net.ssl.KeyManagerFactory r4 = javax.net.ssl.KeyManagerFactory.getInstance(r4)     // Catch: java.lang.Exception -> L91
            java.lang.String r5 = vUK9P3.x7n5I1.bWqvP0.xeE7L2.hGvFz8.o5btp8.SELF_CERT_PWD     // Catch: java.lang.Exception -> L91
            char[] r5 = r5.toCharArray()     // Catch: java.lang.Exception -> L91
            r4.init(r0, r5)     // Catch: java.lang.Exception -> L91
            javax.net.ssl.KeyManager[] r0 = r2.getKeyManagers()     // Catch: java.lang.Exception -> L91
            javax.net.ssl.TrustManager[] r2 = r3.getTrustManagers()     // Catch: java.lang.Exception -> L91
            java.security.SecureRandom r3 = new java.security.SecureRandom     // Catch: java.lang.Exception -> L91
            r3.<init>()     // Catch: java.lang.Exception -> L91
            r1.init(r0, r2, r3)     // Catch: java.lang.Exception -> L91
            javax.net.ssl.SSLSocketFactory r0 = r1.getSocketFactory()     // Catch: java.lang.Exception -> L91
            return r0
        L91:
            r0 = move-exception
            r0.printStackTrace()
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.hGvFz8.o5btp8.rhgAr6():javax.net.ssl.SSLSocketFactory");
    }
}
