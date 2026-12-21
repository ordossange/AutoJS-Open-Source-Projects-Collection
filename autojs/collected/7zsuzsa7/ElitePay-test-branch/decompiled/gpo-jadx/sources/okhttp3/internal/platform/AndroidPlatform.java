package okhttp3.internal.platform;

import java.lang.reflect.Method;
import java.net.Socket;
import okhttp3.internal.tls.CertificateChainCleaner;

/* JADX INFO: loaded from: classes2.dex */
class AndroidPlatform extends Platform {
    private static final int MAX_LOG_LENGTH = 4000;
    private final CloseGuard closeGuard;
    private final OptionalMethod<Socket> getAlpnSelectedProtocol;
    private final OptionalMethod<Socket> setAlpnProtocols;
    private final OptionalMethod<Socket> setHostname;
    private final OptionalMethod<Socket> setUseSessionTickets;
    private final Class<?> sslParametersClass;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AndroidPlatform(java.lang.Class<?> r2, okhttp3.internal.platform.OptionalMethod<java.net.Socket> r3, okhttp3.internal.platform.OptionalMethod<java.net.Socket> r4, okhttp3.internal.platform.OptionalMethod<java.net.Socket> r5, okhttp3.internal.platform.OptionalMethod<java.net.Socket> r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            okhttp3.internal.platform.AndroidPlatform$CloseGuard r0 = okhttp3.internal.platform.AndroidPlatform.CloseGuard.get()
            r1.closeGuard = r0
            r1.sslParametersClass = r2
            r1.setUseSessionTickets = r3
            r1.setHostname = r4
            r1.getAlpnSelectedProtocol = r5
            r1.setAlpnProtocols = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.<init>(java.lang.Class, okhttp3.internal.platform.OptionalMethod, okhttp3.internal.platform.OptionalMethod, okhttp3.internal.platform.OptionalMethod, okhttp3.internal.platform.OptionalMethod):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // okhttp3.internal.platform.Platform
    public void connectSocket(java.net.Socket r2, java.net.InetSocketAddress r3, int r4) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.connect(r3, r4)     // Catch: java.lang.SecurityException -> L9 java.lang.AssertionError -> L15
            return
        L9:
            r2 = move-exception
            java.io.IOException r3 = new java.io.IOException
            java.lang.String r4 = "Exception in connect"
            r3.<init>(r4)
            r3.initCause(r2)
            throw r3
        L15:
            r2 = move-exception
            boolean r3 = okhttp3.internal.Util.isAndroidGetsocknameError(r2)
            if (r3 == 0) goto L22
            java.io.IOException r3 = new java.io.IOException
            r3.<init>(r2)
            throw r3
        L22:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.connectSocket(java.net.Socket, java.net.InetSocketAddress, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // okhttp3.internal.platform.Platform
    public javax.net.ssl.X509TrustManager trustManager(javax.net.ssl.SSLSocketFactory r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<?> r0 = r4.sslParametersClass
            java.lang.String r1 = "sslParameters"
            java.lang.Object r0 = readFieldOrNull(r5, r0, r1)
            if (r0 != 0) goto L28
            java.lang.String r0 = "com.google.android.gms.org.conscrypt.SSLParametersImpl"
            java.lang.Class r2 = r5.getClass()     // Catch: java.lang.ClassNotFoundException -> L23
            java.lang.ClassLoader r2 = r2.getClassLoader()     // Catch: java.lang.ClassNotFoundException -> L23
            r3 = 0
            java.lang.Class r0 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r0, r3, r2)     // Catch: java.lang.ClassNotFoundException -> L23
            java.lang.Object r0 = readFieldOrNull(r5, r0, r1)     // Catch: java.lang.ClassNotFoundException -> L23
            goto L28
        L23:
            javax.net.ssl.X509TrustManager r5 = super.trustManager(r5)
            return r5
        L28:
            java.lang.Class<javax.net.ssl.X509TrustManager> r5 = javax.net.ssl.X509TrustManager.class
            java.lang.String r1 = "x509TrustManager"
            java.lang.Object r5 = readFieldOrNull(r0, r5, r1)
            javax.net.ssl.X509TrustManager r5 = (javax.net.ssl.X509TrustManager) r5
            if (r5 == 0) goto L35
            return r5
        L35:
            java.lang.Class<javax.net.ssl.X509TrustManager> r5 = javax.net.ssl.X509TrustManager.class
            java.lang.String r1 = "trustManager"
            java.lang.Object r5 = readFieldOrNull(r0, r5, r1)
            javax.net.ssl.X509TrustManager r5 = (javax.net.ssl.X509TrustManager) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.trustManager(javax.net.ssl.SSLSocketFactory):javax.net.ssl.X509TrustManager");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // okhttp3.internal.platform.Platform
    public void configureTlsExtensions(javax.net.ssl.SSLSocket r3, java.lang.String r4, java.util.List<okhttp3.Protocol> r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 == 0) goto L1e
            okhttp3.internal.platform.OptionalMethod<java.net.Socket> r0 = r2.setUseSessionTickets
            r1 = 1
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r0.invokeOptionalWithoutCheckedException(r3, r1)
            okhttp3.internal.platform.OptionalMethod<java.net.Socket> r0 = r2.setHostname
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            r0.invokeOptionalWithoutCheckedException(r3, r4)
        L1e:
            okhttp3.internal.platform.OptionalMethod<java.net.Socket> r4 = r2.setAlpnProtocols
            if (r4 == 0) goto L35
            boolean r4 = r4.isSupported(r3)
            if (r4 == 0) goto L35
            byte[] r4 = concatLengthPrefixed(r5)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            okhttp3.internal.platform.OptionalMethod<java.net.Socket> r5 = r2.setAlpnProtocols
            r5.invokeWithoutCheckedException(r3, r4)
        L35:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.configureTlsExtensions(javax.net.ssl.SSLSocket, java.lang.String, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // okhttp3.internal.platform.Platform
    public java.lang.String getSelectedProtocol(javax.net.ssl.SSLSocket r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.platform.OptionalMethod<java.net.Socket> r0 = r3.getAlpnSelectedProtocol
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            boolean r0 = r0.isSupported(r4)
            if (r0 != 0) goto L12
            return r1
        L12:
            okhttp3.internal.platform.OptionalMethod<java.net.Socket> r0 = r3.getAlpnSelectedProtocol
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.Object r4 = r0.invokeWithoutCheckedException(r4, r2)
            byte[] r4 = (byte[]) r4
            byte[] r4 = (byte[]) r4
            if (r4 == 0) goto L28
            java.lang.String r1 = new java.lang.String
            java.nio.charset.Charset r0 = okhttp3.internal.Util.UTF_8
            r1.<init>(r4, r0)
        L28:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.getSelectedProtocol(javax.net.ssl.SSLSocket):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // okhttp3.internal.platform.Platform
    public void log(int r6, java.lang.String r7, java.lang.Throwable r8) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 5
            if (r6 != r0) goto L9
            goto La
        L9:
            r0 = 3
        La:
            r6 = 10
            if (r8 == 0) goto L27
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r7 = r1.append(r7)
            java.lang.StringBuilder r7 = r7.append(r6)
            java.lang.String r8 = android.util.Log.getStackTraceString(r8)
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r7 = r7.toString()
        L27:
            int r8 = r7.length()
            r1 = 0
        L2c:
            if (r1 >= r8) goto L4d
            int r2 = r7.indexOf(r6, r1)
            r3 = -1
            if (r2 == r3) goto L36
            goto L37
        L36:
            r2 = r8
        L37:
            int r3 = r1 + 4000
            int r3 = java.lang.Math.min(r2, r3)
            java.lang.String r4 = "OkHttp"
            java.lang.String r1 = r7.substring(r1, r3)
            android.util.Log.println(r0, r4, r1)
            if (r3 < r2) goto L4b
            int r1 = r3 + 1
            goto L2c
        L4b:
            r1 = r3
            goto L37
        L4d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.log(int, java.lang.String, java.lang.Throwable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // okhttp3.internal.platform.Platform
    public java.lang.Object getStackTraceForCloseable(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.platform.AndroidPlatform$CloseGuard r0 = r1.closeGuard
            java.lang.Object r2 = r0.createAndOpen(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.getStackTraceForCloseable(java.lang.String):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // okhttp3.internal.platform.Platform
    public void logCloseableLeak(java.lang.String r2, java.lang.Object r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.platform.AndroidPlatform$CloseGuard r0 = r1.closeGuard
            boolean r3 = r0.warnIfOpen(r3)
            if (r3 != 0) goto L12
            r3 = 5
            r0 = 0
            r1.log(r3, r2, r0)
        L12:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.logCloseableLeak(java.lang.String, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // okhttp3.internal.platform.Platform
    public boolean isCleartextTrafficPermitted(java.lang.String r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "android.security.NetworkSecurityPolicy"
            java.lang.Class r0 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r0)     // Catch: java.lang.Throwable -> L37 java.lang.Throwable -> L3d
            java.lang.String r1 = "getInstance"
            r2 = 0
            java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L37 java.lang.Throwable -> L3d
            java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.getMethod(r0, r1, r3)     // Catch: java.lang.Throwable -> L37 java.lang.Throwable -> L3d
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L37 java.lang.Throwable -> L3d
            r4 = 0
            java.lang.Object r1 = r1.invoke(r4, r3)     // Catch: java.lang.Throwable -> L37 java.lang.Throwable -> L3d
            java.lang.String r3 = "isCleartextTrafficPermitted"
            r4 = 1
            java.lang.Class[] r4 = new java.lang.Class[r4]     // Catch: java.lang.Throwable -> L37 java.lang.Throwable -> L3d
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            r4[r2] = r5     // Catch: java.lang.Throwable -> L37 java.lang.Throwable -> L3d
            java.lang.reflect.Method r0 = ucu082.y1W6L6.hAAsG3.getMethod(r0, r3, r4)     // Catch: java.lang.Throwable -> L37 java.lang.Throwable -> L3d
            java.lang.Object[] r2 = new java.lang.Object[]{r7}     // Catch: java.lang.Throwable -> L37 java.lang.Throwable -> L3d
            java.lang.Object r0 = r0.invoke(r1, r2)     // Catch: java.lang.Throwable -> L37 java.lang.Throwable -> L3d
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L37 java.lang.Throwable -> L3d
            boolean r7 = r0.booleanValue()     // Catch: java.lang.Throwable -> L37 java.lang.Throwable -> L3d
            return r7
        L37:
            java.lang.AssertionError r7 = new java.lang.AssertionError
            r7.<init>()
            throw r7
        L3d:
            boolean r7 = super.isCleartextTrafficPermitted(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.isCleartextTrafficPermitted(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // okhttp3.internal.platform.Platform
    public okhttp3.internal.tls.CertificateChainCleaner buildCertificateChainCleaner(javax.net.ssl.X509TrustManager r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "android.net.http.X509TrustManagerExtensions"
            java.lang.Class r0 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r0)     // Catch: java.lang.Exception -> L3b
            r1 = 1
            java.lang.Class[] r2 = new java.lang.Class[r1]     // Catch: java.lang.Exception -> L3b
            java.lang.Class<javax.net.ssl.X509TrustManager> r3 = javax.net.ssl.X509TrustManager.class
            r4 = 0
            r2[r4] = r3     // Catch: java.lang.Exception -> L3b
            java.lang.reflect.Constructor r2 = r0.getConstructor(r2)     // Catch: java.lang.Exception -> L3b
            java.lang.Object[] r3 = new java.lang.Object[]{r8}     // Catch: java.lang.Exception -> L3b
            java.lang.Object r2 = r2.newInstance(r3)     // Catch: java.lang.Exception -> L3b
            java.lang.String r3 = "checkServerTrusted"
            r5 = 3
            java.lang.Class[] r5 = new java.lang.Class[r5]     // Catch: java.lang.Exception -> L3b
            java.lang.Class<java.security.cert.X509Certificate[]> r6 = java.security.cert.X509Certificate[].class
            r5[r4] = r6     // Catch: java.lang.Exception -> L3b
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            r5[r1] = r4     // Catch: java.lang.Exception -> L3b
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            r4 = 2
            r5[r4] = r1     // Catch: java.lang.Exception -> L3b
            java.lang.reflect.Method r0 = ucu082.y1W6L6.hAAsG3.getMethod(r0, r3, r5)     // Catch: java.lang.Exception -> L3b
            okhttp3.internal.platform.AndroidPlatform$AndroidCertificateChainCleaner r1 = new okhttp3.internal.platform.AndroidPlatform$AndroidCertificateChainCleaner     // Catch: java.lang.Exception -> L3b
            r1.<init>(r2, r0)     // Catch: java.lang.Exception -> L3b
            return r1
        L3b:
            okhttp3.internal.tls.CertificateChainCleaner r8 = super.buildCertificateChainCleaner(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.buildCertificateChainCleaner(javax.net.ssl.X509TrustManager):okhttp3.internal.tls.CertificateChainCleaner");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static okhttp3.internal.platform.Platform buildIfSupported() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<byte[]> r0 = byte[].class
            r1 = 0
            java.lang.String r2 = "com.android.org.conscrypt.SSLParametersImpl"
            java.lang.Class r2 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r2)     // Catch: java.lang.ClassNotFoundException -> L10
        Le:
            r4 = r2
            goto L17
        L10:
            java.lang.String r2 = "org.apache.harmony.xnet.provider.jsse.SSLParametersImpl"
            java.lang.Class r2 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r2)     // Catch: java.lang.ClassNotFoundException -> L58
            goto Le
        L17:
            okhttp3.internal.platform.OptionalMethod r5 = new okhttp3.internal.platform.OptionalMethod     // Catch: java.lang.ClassNotFoundException -> L58
            java.lang.String r2 = "setUseSessionTickets"
            r3 = 1
            java.lang.Class[] r6 = new java.lang.Class[r3]     // Catch: java.lang.ClassNotFoundException -> L58
            java.lang.Class r7 = java.lang.Boolean.TYPE     // Catch: java.lang.ClassNotFoundException -> L58
            r8 = 0
            r6[r8] = r7     // Catch: java.lang.ClassNotFoundException -> L58
            r5.<init>(r1, r2, r6)     // Catch: java.lang.ClassNotFoundException -> L58
            okhttp3.internal.platform.OptionalMethod r6 = new okhttp3.internal.platform.OptionalMethod     // Catch: java.lang.ClassNotFoundException -> L58
            java.lang.String r2 = "setHostname"
            java.lang.Class[] r7 = new java.lang.Class[r3]     // Catch: java.lang.ClassNotFoundException -> L58
            java.lang.Class<java.lang.String> r9 = java.lang.String.class
            r7[r8] = r9     // Catch: java.lang.ClassNotFoundException -> L58
            r6.<init>(r1, r2, r7)     // Catch: java.lang.ClassNotFoundException -> L58
            java.lang.String r2 = "android.net.Network"
            ucu082.hLCCf3.fsTFw1.uHXDQ6(r2)     // Catch: java.lang.ClassNotFoundException -> L4e
            okhttp3.internal.platform.OptionalMethod r2 = new okhttp3.internal.platform.OptionalMethod     // Catch: java.lang.ClassNotFoundException -> L4e
            java.lang.String r7 = "getAlpnSelectedProtocol"
            java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch: java.lang.ClassNotFoundException -> L4e
            r2.<init>(r0, r7, r9)     // Catch: java.lang.ClassNotFoundException -> L4e
            okhttp3.internal.platform.OptionalMethod r7 = new okhttp3.internal.platform.OptionalMethod     // Catch: java.lang.ClassNotFoundException -> L4f
            java.lang.String r9 = "setAlpnProtocols"
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch: java.lang.ClassNotFoundException -> L4f
            r3[r8] = r0     // Catch: java.lang.ClassNotFoundException -> L4f
            r7.<init>(r1, r9, r3)     // Catch: java.lang.ClassNotFoundException -> L4f
            r8 = r7
            goto L50
        L4e:
            r2 = r1
        L4f:
            r8 = r1
        L50:
            r7 = r2
            okhttp3.internal.platform.AndroidPlatform r0 = new okhttp3.internal.platform.AndroidPlatform     // Catch: java.lang.ClassNotFoundException -> L58
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8)     // Catch: java.lang.ClassNotFoundException -> L58
            return r0
        L58:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.buildIfSupported():okhttp3.internal.platform.Platform");
    }

    static final class AndroidCertificateChainCleaner extends CertificateChainCleaner {
        private final Method checkServerTrusted;
        private final Object x509TrustManagerExtensions;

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
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.AndroidCertificateChainCleaner.hashCode():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        AndroidCertificateChainCleaner(java.lang.Object r2, java.lang.reflect.Method r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.x509TrustManagerExtensions = r2
                r1.checkServerTrusted = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.AndroidCertificateChainCleaner.<init>(java.lang.Object, java.lang.reflect.Method):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okhttp3.internal.tls.CertificateChainCleaner
        public java.util.List<java.security.cert.Certificate> clean(java.util.List<java.security.cert.Certificate> r4, java.lang.String r5) throws javax.net.ssl.SSLPeerUnverifiedException {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r4.size()     // Catch: java.lang.IllegalAccessException -> L22 java.lang.reflect.InvocationTargetException -> L29
                java.security.cert.X509Certificate[] r0 = new java.security.cert.X509Certificate[r0]     // Catch: java.lang.IllegalAccessException -> L22 java.lang.reflect.InvocationTargetException -> L29
                java.lang.Object[] r4 = r4.toArray(r0)     // Catch: java.lang.IllegalAccessException -> L22 java.lang.reflect.InvocationTargetException -> L29
                java.security.cert.X509Certificate[] r4 = (java.security.cert.X509Certificate[]) r4     // Catch: java.lang.IllegalAccessException -> L22 java.lang.reflect.InvocationTargetException -> L29
                java.lang.reflect.Method r0 = r3.checkServerTrusted     // Catch: java.lang.IllegalAccessException -> L22 java.lang.reflect.InvocationTargetException -> L29
                java.lang.Object r1 = r3.x509TrustManagerExtensions     // Catch: java.lang.IllegalAccessException -> L22 java.lang.reflect.InvocationTargetException -> L29
                java.lang.String r2 = "RSA"
                java.lang.Object[] r4 = new java.lang.Object[]{r4, r2, r5}     // Catch: java.lang.IllegalAccessException -> L22 java.lang.reflect.InvocationTargetException -> L29
                java.lang.Object r4 = r0.invoke(r1, r4)     // Catch: java.lang.IllegalAccessException -> L22 java.lang.reflect.InvocationTargetException -> L29
                java.util.List r4 = (java.util.List) r4     // Catch: java.lang.IllegalAccessException -> L22 java.lang.reflect.InvocationTargetException -> L29
                return r4
            L22:
                r4 = move-exception
                java.lang.AssertionError r5 = new java.lang.AssertionError
                r5.<init>(r4)
                throw r5
            L29:
                r4 = move-exception
                javax.net.ssl.SSLPeerUnverifiedException r5 = new javax.net.ssl.SSLPeerUnverifiedException
                java.lang.String r0 = r4.getMessage()
                r5.<init>(r0)
                r5.initCause(r4)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.AndroidCertificateChainCleaner.clean(java.util.List, java.lang.String):java.util.List");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean equals(java.lang.Object r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r2 = r2 instanceof okhttp3.internal.platform.AndroidPlatform.AndroidCertificateChainCleaner
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.AndroidCertificateChainCleaner.equals(java.lang.Object):boolean");
        }
    }

    static final class CloseGuard {
        private final Method getMethod;
        private final Method openMethod;
        private final Method warnIfOpenMethod;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        CloseGuard(java.lang.reflect.Method r2, java.lang.reflect.Method r3, java.lang.reflect.Method r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.getMethod = r2
                r1.openMethod = r3
                r1.warnIfOpenMethod = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.CloseGuard.<init>(java.lang.reflect.Method, java.lang.reflect.Method, java.lang.reflect.Method):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        java.lang.Object createAndOpen(java.lang.String r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.reflect.Method r0 = r3.getMethod
                r1 = 0
                if (r0 == 0) goto L1b
                r2 = 0
                java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> L1b
                java.lang.Object r0 = r0.invoke(r1, r2)     // Catch: java.lang.Exception -> L1b
                java.lang.reflect.Method r2 = r3.openMethod     // Catch: java.lang.Exception -> L1b
                java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: java.lang.Exception -> L1b
                r2.invoke(r0, r4)     // Catch: java.lang.Exception -> L1b
                return r0
            L1b:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.CloseGuard.createAndOpen(java.lang.String):java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        boolean warnIfOpen(java.lang.Object r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                if (r4 == 0) goto L10
                java.lang.reflect.Method r1 = r3.warnIfOpenMethod     // Catch: java.lang.Exception -> L10
                java.lang.Object[] r2 = new java.lang.Object[r0]     // Catch: java.lang.Exception -> L10
                r1.invoke(r4, r2)     // Catch: java.lang.Exception -> L10
                r0 = 1
            L10:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.CloseGuard.warnIfOpen(java.lang.Object):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static okhttp3.internal.platform.AndroidPlatform.CloseGuard get() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = "dalvik.system.CloseGuard"
                java.lang.Class r0 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r0)     // Catch: java.lang.Exception -> L2a
                java.lang.String r1 = "get"
                r2 = 0
                java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch: java.lang.Exception -> L2a
                java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.getMethod(r0, r1, r3)     // Catch: java.lang.Exception -> L2a
                java.lang.String r3 = "open"
                r4 = 1
                java.lang.Class[] r4 = new java.lang.Class[r4]     // Catch: java.lang.Exception -> L2a
                java.lang.Class<java.lang.String> r5 = java.lang.String.class
                r4[r2] = r5     // Catch: java.lang.Exception -> L2a
                java.lang.reflect.Method r3 = ucu082.y1W6L6.hAAsG3.getMethod(r0, r3, r4)     // Catch: java.lang.Exception -> L2a
                java.lang.String r4 = "warnIfOpen"
                java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch: java.lang.Exception -> L2a
                java.lang.reflect.Method r0 = ucu082.y1W6L6.hAAsG3.getMethod(r0, r4, r2)     // Catch: java.lang.Exception -> L2a
                goto L2d
            L2a:
                r1 = 0
                r0 = r1
                r3 = r0
            L2d:
                okhttp3.internal.platform.AndroidPlatform$CloseGuard r2 = new okhttp3.internal.platform.AndroidPlatform$CloseGuard
                r2.<init>(r1, r3, r0)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.CloseGuard.get():okhttp3.internal.platform.AndroidPlatform$CloseGuard");
        }
    }
}
