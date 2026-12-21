package okhttp3.internal.platform;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class JdkWithJettyBootPlatform extends Platform {
    private final Class<?> clientProviderClass;
    private final Method getMethod;
    private final Method putMethod;
    private final Method removeMethod;
    private final Class<?> serverProviderClass;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public JdkWithJettyBootPlatform(java.lang.reflect.Method r2, java.lang.reflect.Method r3, java.lang.reflect.Method r4, java.lang.Class<?> r5, java.lang.Class<?> r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.putMethod = r2
            r1.getMethod = r3
            r1.removeMethod = r4
            r1.clientProviderClass = r5
            r1.serverProviderClass = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.JdkWithJettyBootPlatform.<init>(java.lang.reflect.Method, java.lang.reflect.Method, java.lang.reflect.Method, java.lang.Class, java.lang.Class):void");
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
    public void configureTlsExtensions(javax.net.ssl.SSLSocket r4, java.lang.String r5, java.util.List<okhttp3.Protocol> r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r5 = alpnProtocolNames(r6)
            java.lang.Class<okhttp3.internal.platform.Platform> r6 = okhttp3.internal.platform.Platform.class
            java.lang.ClassLoader r6 = r6.getClassLoader()     // Catch: java.lang.IllegalAccessException -> L30 java.lang.reflect.InvocationTargetException -> L32
            r0 = 2
            java.lang.Class[] r0 = new java.lang.Class[r0]     // Catch: java.lang.IllegalAccessException -> L30 java.lang.reflect.InvocationTargetException -> L32
            java.lang.Class<?> r1 = r3.clientProviderClass     // Catch: java.lang.IllegalAccessException -> L30 java.lang.reflect.InvocationTargetException -> L32
            r2 = 0
            r0[r2] = r1     // Catch: java.lang.IllegalAccessException -> L30 java.lang.reflect.InvocationTargetException -> L32
            java.lang.Class<?> r1 = r3.serverProviderClass     // Catch: java.lang.IllegalAccessException -> L30 java.lang.reflect.InvocationTargetException -> L32
            r2 = 1
            r0[r2] = r1     // Catch: java.lang.IllegalAccessException -> L30 java.lang.reflect.InvocationTargetException -> L32
            okhttp3.internal.platform.JdkWithJettyBootPlatform$JettyNegoProvider r1 = new okhttp3.internal.platform.JdkWithJettyBootPlatform$JettyNegoProvider     // Catch: java.lang.IllegalAccessException -> L30 java.lang.reflect.InvocationTargetException -> L32
            r1.<init>(r5)     // Catch: java.lang.IllegalAccessException -> L30 java.lang.reflect.InvocationTargetException -> L32
            java.lang.Object r5 = java.lang.reflect.Proxy.newProxyInstance(r6, r0, r1)     // Catch: java.lang.IllegalAccessException -> L30 java.lang.reflect.InvocationTargetException -> L32
            java.lang.reflect.Method r6 = r3.putMethod     // Catch: java.lang.IllegalAccessException -> L30 java.lang.reflect.InvocationTargetException -> L32
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r5}     // Catch: java.lang.IllegalAccessException -> L30 java.lang.reflect.InvocationTargetException -> L32
            r5 = 0
            r6.invoke(r5, r4)     // Catch: java.lang.IllegalAccessException -> L30 java.lang.reflect.InvocationTargetException -> L32
            return
        L30:
            r4 = move-exception
            goto L33
        L32:
            r4 = move-exception
        L33:
            java.lang.AssertionError r5 = new java.lang.AssertionError
            r5.<init>(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.JdkWithJettyBootPlatform.configureTlsExtensions(javax.net.ssl.SSLSocket, java.lang.String, java.util.List):void");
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
    public void afterHandshake(javax.net.ssl.SSLSocket r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.reflect.Method r0 = r2.removeMethod     // Catch: java.lang.Throwable -> L10
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: java.lang.Throwable -> L10
            r1 = 0
            r0.invoke(r1, r3)     // Catch: java.lang.Throwable -> L10
            return
        L10:
            java.lang.AssertionError r3 = new java.lang.AssertionError
            r3.<init>()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.JdkWithJettyBootPlatform.afterHandshake(javax.net.ssl.SSLSocket):void");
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
            java.lang.reflect.Method r0 = r3.getMethod     // Catch: java.lang.Throwable -> L31
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: java.lang.Throwable -> L31
            r1 = 0
            java.lang.Object r4 = r0.invoke(r1, r4)     // Catch: java.lang.Throwable -> L31
            java.lang.reflect.InvocationHandler r4 = java.lang.reflect.Proxy.getInvocationHandler(r4)     // Catch: java.lang.Throwable -> L31
            okhttp3.internal.platform.JdkWithJettyBootPlatform$JettyNegoProvider r4 = (okhttp3.internal.platform.JdkWithJettyBootPlatform.JettyNegoProvider) r4     // Catch: java.lang.Throwable -> L31
            boolean r0 = r4.unsupported     // Catch: java.lang.Throwable -> L31
            if (r0 != 0) goto L29
            java.lang.String r0 = r4.selected     // Catch: java.lang.Throwable -> L31
            if (r0 != 0) goto L29
            okhttp3.internal.platform.Platform r4 = okhttp3.internal.platform.Platform.get()     // Catch: java.lang.Throwable -> L31
            java.lang.String r0 = "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?"
            r2 = 4
            r4.log(r2, r0, r1)     // Catch: java.lang.Throwable -> L31
            return r1
        L29:
            boolean r0 = r4.unsupported     // Catch: java.lang.Throwable -> L31
            if (r0 == 0) goto L2e
            goto L30
        L2e:
            java.lang.String r1 = r4.selected     // Catch: java.lang.Throwable -> L31
        L30:
            return r1
        L31:
            java.lang.AssertionError r4 = new java.lang.AssertionError
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.JdkWithJettyBootPlatform.getSelectedProtocol(javax.net.ssl.SSLSocket):java.lang.String");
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
            java.lang.String r0 = "org.eclipse.jetty.alpn.ALPN"
            java.lang.Class r0 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r0)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r1 = "org.eclipse.jetty.alpn.ALPN$Provider"
            java.lang.Class r1 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r1)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r2 = "org.eclipse.jetty.alpn.ALPN$ClientProvider"
            java.lang.Class r7 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r2)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r2 = "org.eclipse.jetty.alpn.ALPN$ServerProvider"
            java.lang.Class r8 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r2)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r2 = "put"
            r3 = 2
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch: java.lang.Throwable -> L4f
            java.lang.Class<javax.net.ssl.SSLSocket> r4 = javax.net.ssl.SSLSocket.class
            r5 = 0
            r3[r5] = r4     // Catch: java.lang.Throwable -> L4f
            r4 = 1
            r3[r4] = r1     // Catch: java.lang.Throwable -> L4f
            java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.getMethod(r0, r2, r3)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r2 = "get"
            java.lang.Class[] r3 = new java.lang.Class[r4]     // Catch: java.lang.Throwable -> L4f
            java.lang.Class<javax.net.ssl.SSLSocket> r6 = javax.net.ssl.SSLSocket.class
            r3[r5] = r6     // Catch: java.lang.Throwable -> L4f
            java.lang.reflect.Method r2 = ucu082.y1W6L6.hAAsG3.getMethod(r0, r2, r3)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r3 = "remove"
            java.lang.Class[] r4 = new java.lang.Class[r4]     // Catch: java.lang.Throwable -> L4f
            java.lang.Class<javax.net.ssl.SSLSocket> r6 = javax.net.ssl.SSLSocket.class
            r4[r5] = r6     // Catch: java.lang.Throwable -> L4f
            java.lang.reflect.Method r6 = ucu082.y1W6L6.hAAsG3.getMethod(r0, r3, r4)     // Catch: java.lang.Throwable -> L4f
            okhttp3.internal.platform.JdkWithJettyBootPlatform r0 = new okhttp3.internal.platform.JdkWithJettyBootPlatform     // Catch: java.lang.Throwable -> L4f
            r3 = r0
            r4 = r1
            r5 = r2
            r3.<init>(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L4f
            return r0
        L4f:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.JdkWithJettyBootPlatform.buildIfSupported():okhttp3.internal.platform.Platform");
    }

    private static class JettyNegoProvider implements InvocationHandler {
        private final List<String> protocols;
        String selected;
        boolean unsupported;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public JettyNegoProvider(java.util.List<java.lang.String> r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.protocols = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.JdkWithJettyBootPlatform.JettyNegoProvider.<init>(java.util.List):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.lang.reflect.InvocationHandler
        public java.lang.Object invoke(java.lang.Object r6, java.lang.reflect.Method r7, java.lang.Object[] r8) throws java.lang.Throwable {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r6 = r7.getName()
                java.lang.Class r0 = r7.getReturnType()
                if (r8 != 0) goto L11
                java.lang.String[] r8 = okhttp3.internal.Util.EMPTY_STRING_ARRAY
            L11:
                java.lang.String r1 = "supports"
                boolean r1 = r6.equals(r1)
                r2 = 1
                if (r1 == 0) goto L23
                java.lang.Class r1 = java.lang.Boolean.TYPE
                if (r1 != r0) goto L23
                java.lang.Boolean r6 = java.lang.Boolean.valueOf(r2)
                return r6
            L23:
                java.lang.String r1 = "unsupported"
                boolean r1 = r6.equals(r1)
                r3 = 0
                if (r1 == 0) goto L33
                java.lang.Class r1 = java.lang.Void.TYPE
                if (r1 != r0) goto L33
                r5.unsupported = r2
                return r3
            L33:
                java.lang.String r1 = "protocols"
                boolean r1 = r6.equals(r1)
                if (r1 == 0) goto L41
                int r1 = r8.length
                if (r1 != 0) goto L41
                java.util.List<java.lang.String> r6 = r5.protocols
                return r6
            L41:
                java.lang.String r1 = "selectProtocol"
                boolean r1 = r6.equals(r1)
                r4 = 0
                if (r1 != 0) goto L52
                java.lang.String r1 = "select"
                boolean r1 = r6.equals(r1)
                if (r1 == 0) goto L8b
            L52:
                java.lang.Class<java.lang.String> r1 = java.lang.String.class
                if (r1 != r0) goto L8b
                int r0 = r8.length
                if (r0 != r2) goto L8b
                r0 = r8[r4]
                boolean r1 = r0 instanceof java.util.List
                if (r1 == 0) goto L8b
                java.util.List r0 = (java.util.List) r0
                int r6 = r0.size()
                r7 = r4
            L66:
                if (r7 >= r6) goto L80
                java.util.List<java.lang.String> r8 = r5.protocols
                java.lang.Object r1 = r0.get(r7)
                boolean r8 = r8.contains(r1)
                if (r8 == 0) goto L7d
                java.lang.Object r6 = r0.get(r7)
                java.lang.String r6 = (java.lang.String) r6
                r5.selected = r6
                return r6
            L7d:
                int r7 = r7 + 1
                goto L66
            L80:
                java.util.List<java.lang.String> r6 = r5.protocols
                java.lang.Object r6 = r6.get(r4)
                java.lang.String r6 = (java.lang.String) r6
                r5.selected = r6
                return r6
            L8b:
                java.lang.String r0 = "protocolSelected"
                boolean r0 = r6.equals(r0)
                if (r0 != 0) goto L9b
                java.lang.String r0 = "selected"
                boolean r6 = r6.equals(r0)
                if (r6 == 0) goto La5
            L9b:
                int r6 = r8.length
                if (r6 != r2) goto La5
                r6 = r8[r4]
                java.lang.String r6 = (java.lang.String) r6
                r5.selected = r6
                return r3
            La5:
                java.lang.Object r6 = r7.invoke(r5, r8)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.JdkWithJettyBootPlatform.JettyNegoProvider.invoke(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):java.lang.Object");
        }
    }
}
