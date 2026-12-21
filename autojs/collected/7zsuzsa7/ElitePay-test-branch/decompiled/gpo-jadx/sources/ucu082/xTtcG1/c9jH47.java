package ucu082.xTtcG1;

import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes3.dex */
public class c9jH47 {
    private static X509TrustManager x509TrustManager;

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
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            ucu082.xTtcG1.c9jH47.x509TrustManager = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.xTtcG1.c9jH47.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public c9jH47() {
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
        throw new UnsupportedOperationException("Method not decompiled: ucu082.xTtcG1.c9jH47.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final java.lang.String ciHhM7() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<ucu082.xTtcG1.c9jH47> r0 = ucu082.xTtcG1.c9jH47.class
            java.lang.String r0 = r0.getName()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.xTtcG1.c9jH47.ciHhM7():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean gFaEa0(byte[] r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.BufferedInputStream r0 = new java.io.BufferedInputStream
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream
            r1.<init>(r2)
            r0.<init>(r1)
            r2 = 0
            boolean r2 = zGsfy6(r0, r2)
            r0.close()     // Catch: java.io.IOException -> L18
            goto L1c
        L18:
            r0 = move-exception
            r0.printStackTrace()
        L1c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.xTtcG1.c9jH47.gFaEa0(byte[]):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static javax.net.ssl.X509TrustManager gemTd2(java.security.cert.X509Certificate r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.net.ssl.X509TrustManager r0 = ucu082.xTtcG1.c9jH47.x509TrustManager
            if (r0 == 0) goto Lb
            if (r5 == 0) goto L48
        Lb:
            java.lang.String r0 = javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm()     // Catch: java.lang.Throwable -> L47
            javax.net.ssl.TrustManagerFactory r0 = javax.net.ssl.TrustManagerFactory.getInstance(r0)     // Catch: java.lang.Throwable -> L47
            r1 = 0
            if (r5 == 0) goto L28
            java.lang.String r2 = java.security.KeyStore.getDefaultType()     // Catch: java.lang.Throwable -> L47
            java.security.KeyStore r2 = java.security.KeyStore.getInstance(r2)     // Catch: java.lang.Throwable -> L47
            r2.load(r1, r1)     // Catch: java.lang.Throwable -> L47
            java.lang.String r1 = "ca"
            r2.setCertificateEntry(r1, r5)     // Catch: java.lang.Throwable -> L47
            r1 = r2
        L28:
            r0.init(r1)     // Catch: java.lang.Throwable -> L47
            javax.net.ssl.TrustManager[] r0 = r0.getTrustManagers()     // Catch: java.lang.Throwable -> L47
            int r1 = r0.length     // Catch: java.lang.Throwable -> L47
            r2 = 0
        L31:
            if (r2 >= r1) goto L46
            r3 = r0[r2]     // Catch: java.lang.Throwable -> L47
            boolean r4 = r3 instanceof javax.net.ssl.X509TrustManager     // Catch: java.lang.Throwable -> L47
            if (r4 == 0) goto L43
            if (r5 == 0) goto L3e
            javax.net.ssl.X509TrustManager r3 = (javax.net.ssl.X509TrustManager) r3     // Catch: java.lang.Throwable -> L47
            return r3
        L3e:
            javax.net.ssl.X509TrustManager r3 = (javax.net.ssl.X509TrustManager) r3     // Catch: java.lang.Throwable -> L47
            ucu082.xTtcG1.c9jH47.x509TrustManager = r3     // Catch: java.lang.Throwable -> L47
            goto L46
        L43:
            int r2 = r2 + 1
            goto L31
        L46:
            goto L48
        L47:
            r5 = move-exception
        L48:
            javax.net.ssl.X509TrustManager r5 = ucu082.xTtcG1.c9jH47.x509TrustManager
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.xTtcG1.c9jH47.gemTd2(java.security.cert.X509Certificate):javax.net.ssl.X509TrustManager");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String hMtvw3() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DnKD"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.xTtcG1.c9jH47.hMtvw3():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String kvFDp0(java.security.cert.X509Certificate r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = "DnKn"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.xTtcG1.c9jH47.kvFDp0(java.security.cert.X509Certificate):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void vXHYP3(java.security.cert.X509Certificate[] r3) throws java.security.cert.CertificateNotYetValidException, java.security.cert.CertificateExpiredException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.length
            r1 = 0
        L7:
            if (r1 >= r0) goto L11
            r2 = r3[r1]
            r2.checkValidity()
            int r1 = r1 + 1
            goto L7
        L11:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.xTtcG1.c9jH47.vXHYP3(java.security.cert.X509Certificate[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void zGsfy6(java.security.cert.X509Certificate[] r1, java.security.cert.X509Certificate r2) throws java.security.cert.CertificateException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.length
            if (r0 == 0) goto L17
            javax.net.ssl.X509TrustManager r2 = gemTd2(r2)
            r0 = 0
            r0 = r1[r0]
            java.lang.String r0 = kvFDp0(r0)
            r2.checkServerTrusted(r1, r0)
            return
        L17:
            java.security.cert.CertificateException r1 = new java.security.cert.CertificateException
            java.lang.String r2 = "DnK7"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.xTtcG1.c9jH47.zGsfy6(java.security.cert.X509Certificate[], java.security.cert.X509Certificate):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean zGsfy6(java.io.InputStream r2, java.io.InputStream r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "X.509"
            java.security.cert.CertificateFactory r0 = java.security.cert.CertificateFactory.getInstance(r0)     // Catch: java.security.cert.CertificateException -> L2e
            java.util.Collection r2 = r0.generateCertificates(r2)     // Catch: java.security.cert.CertificateException -> L2e
            int r1 = r2.size()     // Catch: java.security.cert.CertificateException -> L2e
            java.security.cert.X509Certificate[] r1 = new java.security.cert.X509Certificate[r1]     // Catch: java.security.cert.CertificateException -> L2e
            java.lang.Object[] r2 = r2.toArray(r1)     // Catch: java.security.cert.CertificateException -> L2e
            java.security.cert.X509Certificate[] r2 = (java.security.cert.X509Certificate[]) r2     // Catch: java.security.cert.CertificateException -> L2e
            vXHYP3(r2)     // Catch: java.security.cert.CertificateException -> L2e
            if (r3 == 0) goto L28
            java.security.cert.Certificate r3 = r0.generateCertificate(r3)     // Catch: java.security.cert.CertificateException -> L2e
            java.security.cert.X509Certificate r3 = (java.security.cert.X509Certificate) r3     // Catch: java.security.cert.CertificateException -> L2e
            goto L29
        L28:
            r3 = 0
        L29:
            zGsfy6(r2, r3)     // Catch: java.security.cert.CertificateException -> L2e
            r2 = 1
            return r2
        L2e:
            r2 = move-exception
            r2.getCause()
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.xTtcG1.c9jH47.zGsfy6(java.io.InputStream, java.io.InputStream):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean zGsfy6(java.lang.String r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.io.BufferedInputStream r1 = new java.io.BufferedInputStream     // Catch: java.io.IOException -> L2b java.io.FileNotFoundException -> L30
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.io.IOException -> L2b java.io.FileNotFoundException -> L30
            r2.<init>(r3)     // Catch: java.io.IOException -> L2b java.io.FileNotFoundException -> L30
            r1.<init>(r2)     // Catch: java.io.IOException -> L2b java.io.FileNotFoundException -> L30
            android.content.Context r3 = ucu082.bbvhp7.ptVfJ6.eFVkT6.get()     // Catch: java.io.IOException -> L2b java.io.FileNotFoundException -> L30
            android.content.res.AssetManager r3 = r3.getAssets()     // Catch: java.io.IOException -> L2b java.io.FileNotFoundException -> L30
            java.lang.String r2 = hMtvw3()     // Catch: java.io.IOException -> L2b java.io.FileNotFoundException -> L30
            java.io.InputStream r3 = r3.open(r2)     // Catch: java.io.IOException -> L2b java.io.FileNotFoundException -> L30
            boolean r2 = zGsfy6(r1, r3)     // Catch: java.io.IOException -> L2b java.io.FileNotFoundException -> L30
            r1.close()     // Catch: java.io.IOException -> L2b java.io.FileNotFoundException -> L30
            r3.close()     // Catch: java.io.IOException -> L2b java.io.FileNotFoundException -> L30
            return r2
        L2b:
            r3 = move-exception
            r3.printStackTrace()
            return r0
        L30:
            r3 = move-exception
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.xTtcG1.c9jH47.zGsfy6(java.lang.String):boolean");
    }
}
