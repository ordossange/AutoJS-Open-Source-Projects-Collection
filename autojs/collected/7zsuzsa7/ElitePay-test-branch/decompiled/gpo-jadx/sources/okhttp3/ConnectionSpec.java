package okhttp3;

/* JADX INFO: loaded from: classes2.dex */
public final class ConnectionSpec {
    private static final CipherSuite[] APPROVED_CIPHER_SUITES;
    public static final ConnectionSpec CLEARTEXT;
    public static final ConnectionSpec COMPATIBLE_TLS;
    public static final ConnectionSpec MODERN_TLS;
    final String[] cipherSuites;
    final boolean supportsTlsExtensions;
    final boolean tls;
    final String[] tlsVersions;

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
            r0 = 15
            okhttp3.CipherSuite[] r0 = new okhttp3.CipherSuite[r0]
            okhttp3.CipherSuite r1 = okhttp3.CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256
            r2 = 0
            r0[r2] = r1
            okhttp3.CipherSuite r1 = okhttp3.CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256
            r3 = 1
            r0[r3] = r1
            okhttp3.CipherSuite r1 = okhttp3.CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384
            r4 = 2
            r0[r4] = r1
            okhttp3.CipherSuite r1 = okhttp3.CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384
            r5 = 3
            r0[r5] = r1
            okhttp3.CipherSuite r1 = okhttp3.CipherSuite.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256
            r6 = 4
            r0[r6] = r1
            r1 = 5
            okhttp3.CipherSuite r7 = okhttp3.CipherSuite.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256
            r0[r1] = r7
            r1 = 6
            okhttp3.CipherSuite r7 = okhttp3.CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA
            r0[r1] = r7
            r1 = 7
            okhttp3.CipherSuite r7 = okhttp3.CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA
            r0[r1] = r7
            r1 = 8
            okhttp3.CipherSuite r7 = okhttp3.CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA
            r0[r1] = r7
            r1 = 9
            okhttp3.CipherSuite r7 = okhttp3.CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA
            r0[r1] = r7
            r1 = 10
            okhttp3.CipherSuite r7 = okhttp3.CipherSuite.TLS_RSA_WITH_AES_128_GCM_SHA256
            r0[r1] = r7
            r1 = 11
            okhttp3.CipherSuite r7 = okhttp3.CipherSuite.TLS_RSA_WITH_AES_256_GCM_SHA384
            r0[r1] = r7
            r1 = 12
            okhttp3.CipherSuite r7 = okhttp3.CipherSuite.TLS_RSA_WITH_AES_128_CBC_SHA
            r0[r1] = r7
            r1 = 13
            okhttp3.CipherSuite r7 = okhttp3.CipherSuite.TLS_RSA_WITH_AES_256_CBC_SHA
            r0[r1] = r7
            r1 = 14
            okhttp3.CipherSuite r7 = okhttp3.CipherSuite.TLS_RSA_WITH_3DES_EDE_CBC_SHA
            r0[r1] = r7
            okhttp3.ConnectionSpec.APPROVED_CIPHER_SUITES = r0
            okhttp3.ConnectionSpec$Builder r1 = new okhttp3.ConnectionSpec$Builder
            r1.<init>(r3)
            okhttp3.ConnectionSpec$Builder r0 = r1.cipherSuites(r0)
            okhttp3.TlsVersion[] r1 = new okhttp3.TlsVersion[r6]
            okhttp3.TlsVersion r6 = okhttp3.TlsVersion.TLS_1_3
            r1[r2] = r6
            okhttp3.TlsVersion r6 = okhttp3.TlsVersion.TLS_1_2
            r1[r3] = r6
            okhttp3.TlsVersion r6 = okhttp3.TlsVersion.TLS_1_1
            r1[r4] = r6
            okhttp3.TlsVersion r4 = okhttp3.TlsVersion.TLS_1_0
            r1[r5] = r4
            okhttp3.ConnectionSpec$Builder r0 = r0.tlsVersions(r1)
            okhttp3.ConnectionSpec$Builder r0 = r0.supportsTlsExtensions(r3)
            okhttp3.ConnectionSpec r0 = r0.build()
            okhttp3.ConnectionSpec.MODERN_TLS = r0
            okhttp3.ConnectionSpec$Builder r1 = new okhttp3.ConnectionSpec$Builder
            r1.<init>(r0)
            okhttp3.TlsVersion[] r0 = new okhttp3.TlsVersion[r3]
            okhttp3.TlsVersion r4 = okhttp3.TlsVersion.TLS_1_0
            r0[r2] = r4
            okhttp3.ConnectionSpec$Builder r0 = r1.tlsVersions(r0)
            okhttp3.ConnectionSpec$Builder r0 = r0.supportsTlsExtensions(r3)
            okhttp3.ConnectionSpec r0 = r0.build()
            okhttp3.ConnectionSpec.COMPATIBLE_TLS = r0
            okhttp3.ConnectionSpec$Builder r0 = new okhttp3.ConnectionSpec$Builder
            r0.<init>(r2)
            okhttp3.ConnectionSpec r0 = r0.build()
            okhttp3.ConnectionSpec.CLEARTEXT = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.ConnectionSpec.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    ConnectionSpec(okhttp3.ConnectionSpec.Builder r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            boolean r0 = r2.tls
            r1.tls = r0
            java.lang.String[] r0 = r2.cipherSuites
            r1.cipherSuites = r0
            java.lang.String[] r0 = r2.tlsVersions
            r1.tlsVersions = r0
            boolean r2 = r2.supportsTlsExtensions
            r1.supportsTlsExtensions = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.ConnectionSpec.<init>(okhttp3.ConnectionSpec$Builder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isTls() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.tls
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.ConnectionSpec.isTls():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<okhttp3.CipherSuite> cipherSuites() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String[] r0 = r5.cipherSuites
            if (r0 != 0) goto Lb
            r0 = 0
            return r0
        Lb:
            java.util.ArrayList r0 = new java.util.ArrayList
            java.lang.String[] r1 = r5.cipherSuites
            int r1 = r1.length
            r0.<init>(r1)
            java.lang.String[] r1 = r5.cipherSuites
            int r2 = r1.length
            r3 = 0
        L17:
            if (r3 >= r2) goto L25
            r4 = r1[r3]
            okhttp3.CipherSuite r4 = okhttp3.CipherSuite.forJavaName(r4)
            r0.add(r4)
            int r3 = r3 + 1
            goto L17
        L25:
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.ConnectionSpec.cipherSuites():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<okhttp3.TlsVersion> tlsVersions() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String[] r0 = r5.tlsVersions
            if (r0 != 0) goto Lb
            r0 = 0
            return r0
        Lb:
            java.util.ArrayList r0 = new java.util.ArrayList
            java.lang.String[] r1 = r5.tlsVersions
            int r1 = r1.length
            r0.<init>(r1)
            java.lang.String[] r1 = r5.tlsVersions
            int r2 = r1.length
            r3 = 0
        L17:
            if (r3 >= r2) goto L25
            r4 = r1[r3]
            okhttp3.TlsVersion r4 = okhttp3.TlsVersion.forJavaName(r4)
            r0.add(r4)
            int r3 = r3 + 1
            goto L17
        L25:
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.ConnectionSpec.tlsVersions():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean supportsTlsExtensions() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.supportsTlsExtensions
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.ConnectionSpec.supportsTlsExtensions():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void apply(javax.net.ssl.SSLSocket r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.ConnectionSpec r3 = r1.supportedSpec(r2, r3)
            java.lang.String[] r0 = r3.tlsVersions
            if (r0 == 0) goto L10
            r2.setEnabledProtocols(r0)
        L10:
            java.lang.String[] r3 = r3.cipherSuites
            if (r3 == 0) goto L17
            r2.setEnabledCipherSuites(r3)
        L17:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.ConnectionSpec.apply(javax.net.ssl.SSLSocket, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private okhttp3.ConnectionSpec supportedSpec(javax.net.ssl.SSLSocket r5, boolean r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String[] r0 = r4.cipherSuites
            if (r0 == 0) goto L16
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            java.lang.String[] r2 = r5.getEnabledCipherSuites()
            java.lang.Object[] r0 = okhttp3.internal.Util.intersect(r1, r0, r2)
            java.lang.String[] r0 = (java.lang.String[]) r0
            goto L1a
        L16:
            java.lang.String[] r0 = r5.getEnabledCipherSuites()
        L1a:
            java.lang.String[] r1 = r4.tlsVersions
            if (r1 == 0) goto L2b
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            java.lang.String[] r3 = r5.getEnabledProtocols()
            java.lang.Object[] r1 = okhttp3.internal.Util.intersect(r2, r1, r3)
            java.lang.String[] r1 = (java.lang.String[]) r1
            goto L2f
        L2b:
            java.lang.String[] r1 = r5.getEnabledProtocols()
        L2f:
            if (r6 == 0) goto L42
            java.lang.String[] r5 = r5.getSupportedCipherSuites()
            java.lang.String r6 = "TLS_FALLBACK_SCSV"
            int r5 = okhttp3.internal.Util.indexOf(r5, r6)
            r2 = -1
            if (r5 == r2) goto L42
            java.lang.String[] r0 = okhttp3.internal.Util.concat(r0, r6)
        L42:
            okhttp3.ConnectionSpec$Builder r5 = new okhttp3.ConnectionSpec$Builder
            r5.<init>(r4)
            okhttp3.ConnectionSpec$Builder r5 = r5.cipherSuites(r0)
            okhttp3.ConnectionSpec$Builder r5 = r5.tlsVersions(r1)
            okhttp3.ConnectionSpec r5 = r5.build()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.ConnectionSpec.supportedSpec(javax.net.ssl.SSLSocket, boolean):okhttp3.ConnectionSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isCompatible(javax.net.ssl.SSLSocket r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.tls
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            java.lang.String[] r0 = r3.tlsVersions
            if (r0 == 0) goto L1a
            java.lang.String[] r2 = r4.getEnabledProtocols()
            boolean r0 = nonEmptyIntersection(r0, r2)
            if (r0 != 0) goto L1a
            return r1
        L1a:
            java.lang.String[] r0 = r3.cipherSuites
            if (r0 == 0) goto L29
            java.lang.String[] r4 = r4.getEnabledCipherSuites()
            boolean r4 = nonEmptyIntersection(r0, r4)
            if (r4 != 0) goto L29
            return r1
        L29:
            r4 = 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.ConnectionSpec.isCompatible(javax.net.ssl.SSLSocket):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean nonEmptyIntersection(java.lang.String[] r5, java.lang.String[] r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r5 == 0) goto L23
            if (r6 == 0) goto L23
            int r1 = r5.length
            if (r1 == 0) goto L23
            int r1 = r6.length
            if (r1 != 0) goto L11
            goto L23
        L11:
            int r1 = r5.length
            r2 = r0
        L13:
            if (r2 >= r1) goto L23
            r3 = r5[r2]
            int r3 = okhttp3.internal.Util.indexOf(r6, r3)
            r4 = -1
            if (r3 == r4) goto L20
            r5 = 1
            return r5
        L20:
            int r2 = r2 + 1
            goto L13
        L23:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.ConnectionSpec.nonEmptyIntersection(java.lang.String[], java.lang.String[]):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5 instanceof okhttp3.ConnectionSpec
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            r0 = 1
            if (r5 != r4) goto Lf
            return r0
        Lf:
            okhttp3.ConnectionSpec r5 = (okhttp3.ConnectionSpec) r5
            boolean r2 = r4.tls
            boolean r3 = r5.tls
            if (r2 == r3) goto L18
            return r1
        L18:
            if (r2 == 0) goto L37
            java.lang.String[] r2 = r4.cipherSuites
            java.lang.String[] r3 = r5.cipherSuites
            boolean r2 = java.util.Arrays.equals(r2, r3)
            if (r2 != 0) goto L25
            return r1
        L25:
            java.lang.String[] r2 = r4.tlsVersions
            java.lang.String[] r3 = r5.tlsVersions
            boolean r2 = java.util.Arrays.equals(r2, r3)
            if (r2 != 0) goto L30
            return r1
        L30:
            boolean r2 = r4.supportsTlsExtensions
            boolean r5 = r5.supportsTlsExtensions
            if (r2 == r5) goto L37
            return r1
        L37:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.ConnectionSpec.equals(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int hashCode() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.tls
            if (r0 == 0) goto L23
            java.lang.String[] r0 = r2.cipherSuites
            int r0 = java.util.Arrays.hashCode(r0)
            r1 = 527(0x20f, float:7.38E-43)
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.lang.String[] r0 = r2.tlsVersions
            int r0 = java.util.Arrays.hashCode(r0)
            int r1 = r1 + r0
            int r1 = r1 * 31
            boolean r0 = r2.supportsTlsExtensions
            r0 = r0 ^ 1
            int r1 = r1 + r0
            goto L25
        L23:
            r1 = 17
        L25:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.ConnectionSpec.hashCode():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String toString() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.tls
            if (r0 != 0) goto Lc
            java.lang.String r0 = "ConnectionSpec()"
            return r0
        Lc:
            java.lang.String[] r0 = r4.cipherSuites
            java.lang.String r1 = "[all enabled]"
            if (r0 == 0) goto L1b
            java.util.List r0 = r4.cipherSuites()
            java.lang.String r0 = r0.toString()
            goto L1c
        L1b:
            r0 = r1
        L1c:
            java.lang.String[] r2 = r4.tlsVersions
            if (r2 == 0) goto L28
            java.util.List r1 = r4.tlsVersions()
            java.lang.String r1 = r1.toString()
        L28:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "ConnectionSpec(cipherSuites="
            r2.<init>(r3)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r2 = ", tlsVersions="
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", supportsTlsExtensions="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r4.supportsTlsExtensions
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ")"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.ConnectionSpec.toString():java.lang.String");
    }

    public static final class Builder {
        String[] cipherSuites;
        boolean supportsTlsExtensions;
        boolean tls;
        String[] tlsVersions;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Builder(boolean r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.tls = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.ConnectionSpec.Builder.<init>(boolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Builder(okhttp3.ConnectionSpec r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                boolean r0 = r2.tls
                r1.tls = r0
                java.lang.String[] r0 = r2.cipherSuites
                r1.cipherSuites = r0
                java.lang.String[] r0 = r2.tlsVersions
                r1.tlsVersions = r0
                boolean r2 = r2.supportsTlsExtensions
                r1.supportsTlsExtensions = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.ConnectionSpec.Builder.<init>(okhttp3.ConnectionSpec):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.ConnectionSpec.Builder allEnabledCipherSuites() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r2.tls
                if (r0 == 0) goto Ld
                r0 = 0
                r2.cipherSuites = r0
                return r2
            Ld:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "no cipher suites for cleartext connections"
                r0.<init>(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.ConnectionSpec.Builder.allEnabledCipherSuites():okhttp3.ConnectionSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.ConnectionSpec.Builder cipherSuites(okhttp3.CipherSuite... r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r3.tls
                if (r0 == 0) goto L1e
                int r0 = r4.length
                java.lang.String[] r0 = new java.lang.String[r0]
                r1 = 0
            Ld:
                int r2 = r4.length
                if (r1 >= r2) goto L19
                r2 = r4[r1]
                java.lang.String r2 = r2.javaName
                r0[r1] = r2
                int r1 = r1 + 1
                goto Ld
            L19:
                okhttp3.ConnectionSpec$Builder r4 = r3.cipherSuites(r0)
                return r4
            L1e:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r0 = "no cipher suites for cleartext connections"
                r4.<init>(r0)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.ConnectionSpec.Builder.cipherSuites(okhttp3.CipherSuite[]):okhttp3.ConnectionSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.ConnectionSpec.Builder cipherSuites(java.lang.String... r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.tls
                if (r0 == 0) goto L1d
                int r0 = r2.length
                if (r0 == 0) goto L15
                java.lang.Object r2 = r2.clone()
                java.lang.String[] r2 = (java.lang.String[]) r2
                r1.cipherSuites = r2
                return r1
            L15:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "At least one cipher suite is required"
                r2.<init>(r0)
                throw r2
            L1d:
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.String r0 = "no cipher suites for cleartext connections"
                r2.<init>(r0)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.ConnectionSpec.Builder.cipherSuites(java.lang.String[]):okhttp3.ConnectionSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.ConnectionSpec.Builder allEnabledTlsVersions() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r2.tls
                if (r0 == 0) goto Ld
                r0 = 0
                r2.tlsVersions = r0
                return r2
            Ld:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "no TLS versions for cleartext connections"
                r0.<init>(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.ConnectionSpec.Builder.allEnabledTlsVersions():okhttp3.ConnectionSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.ConnectionSpec.Builder tlsVersions(okhttp3.TlsVersion... r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r3.tls
                if (r0 == 0) goto L1e
                int r0 = r4.length
                java.lang.String[] r0 = new java.lang.String[r0]
                r1 = 0
            Ld:
                int r2 = r4.length
                if (r1 >= r2) goto L19
                r2 = r4[r1]
                java.lang.String r2 = r2.javaName
                r0[r1] = r2
                int r1 = r1 + 1
                goto Ld
            L19:
                okhttp3.ConnectionSpec$Builder r4 = r3.tlsVersions(r0)
                return r4
            L1e:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r0 = "no TLS versions for cleartext connections"
                r4.<init>(r0)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.ConnectionSpec.Builder.tlsVersions(okhttp3.TlsVersion[]):okhttp3.ConnectionSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.ConnectionSpec.Builder tlsVersions(java.lang.String... r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.tls
                if (r0 == 0) goto L1d
                int r0 = r2.length
                if (r0 == 0) goto L15
                java.lang.Object r2 = r2.clone()
                java.lang.String[] r2 = (java.lang.String[]) r2
                r1.tlsVersions = r2
                return r1
            L15:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "At least one TLS version is required"
                r2.<init>(r0)
                throw r2
            L1d:
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.String r0 = "no TLS versions for cleartext connections"
                r2.<init>(r0)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.ConnectionSpec.Builder.tlsVersions(java.lang.String[]):okhttp3.ConnectionSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.ConnectionSpec.Builder supportsTlsExtensions(boolean r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.tls
                if (r0 == 0) goto Lc
                r1.supportsTlsExtensions = r2
                return r1
            Lc:
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.String r0 = "no TLS extensions for cleartext connections"
                r2.<init>(r0)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.ConnectionSpec.Builder.supportsTlsExtensions(boolean):okhttp3.ConnectionSpec$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public okhttp3.ConnectionSpec build() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.ConnectionSpec r0 = new okhttp3.ConnectionSpec
                r0.<init>(r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.ConnectionSpec.Builder.build():okhttp3.ConnectionSpec");
        }
    }
}
