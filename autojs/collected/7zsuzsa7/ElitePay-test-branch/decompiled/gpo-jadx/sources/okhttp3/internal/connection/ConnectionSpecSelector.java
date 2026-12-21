package okhttp3.internal.connection;

import java.util.List;
import okhttp3.ConnectionSpec;

/* JADX INFO: loaded from: classes2.dex */
public final class ConnectionSpecSelector {
    private final List<ConnectionSpec> connectionSpecs;
    private boolean isFallback;
    private boolean isFallbackPossible;
    private int nextModeIndex;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ConnectionSpecSelector(java.util.List<okhttp3.ConnectionSpec> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 0
            r1.nextModeIndex = r0
            r1.connectionSpecs = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.ConnectionSpecSelector.<init>(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public okhttp3.ConnectionSpec configureSecureSocket(javax.net.ssl.SSLSocket r5) throws java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.nextModeIndex
            java.util.List<okhttp3.ConnectionSpec> r1 = r4.connectionSpecs
            int r1 = r1.size()
        Ld:
            if (r0 >= r1) goto L25
            java.util.List<okhttp3.ConnectionSpec> r2 = r4.connectionSpecs
            java.lang.Object r2 = r2.get(r0)
            okhttp3.ConnectionSpec r2 = (okhttp3.ConnectionSpec) r2
            boolean r3 = r2.isCompatible(r5)
            if (r3 == 0) goto L22
            int r0 = r0 + 1
            r4.nextModeIndex = r0
            goto L26
        L22:
            int r0 = r0 + 1
            goto Ld
        L25:
            r2 = 0
        L26:
            if (r2 == 0) goto L36
            boolean r0 = r4.isFallbackPossible(r5)
            r4.isFallbackPossible = r0
            okhttp3.internal.Internal r0 = okhttp3.internal.Internal.instance
            boolean r1 = r4.isFallback
            r0.apply(r2, r5, r1)
            return r2
        L36:
            java.net.UnknownServiceException r0 = new java.net.UnknownServiceException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unable to find acceptable protocols. isFallback="
            r1.<init>(r2)
            boolean r2 = r4.isFallback
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", modes="
            java.lang.StringBuilder r1 = r1.append(r2)
            java.util.List<okhttp3.ConnectionSpec> r2 = r4.connectionSpecs
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", supported protocols="
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String[] r5 = r5.getEnabledProtocols()
            java.lang.String r5 = java.util.Arrays.toString(r5)
            java.lang.StringBuilder r5 = r1.append(r5)
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.ConnectionSpecSelector.configureSecureSocket(javax.net.ssl.SSLSocket):okhttp3.ConnectionSpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean connectionFailed(java.io.IOException r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r4.isFallback = r0
            boolean r1 = r4.isFallbackPossible
            r2 = 0
            if (r1 != 0) goto Le
            return r2
        Le:
            boolean r1 = r5 instanceof java.net.ProtocolException
            if (r1 == 0) goto L13
            return r2
        L13:
            boolean r1 = r5 instanceof java.io.InterruptedIOException
            if (r1 == 0) goto L18
            return r2
        L18:
            boolean r1 = r5 instanceof javax.net.ssl.SSLHandshakeException
            if (r1 == 0) goto L25
            java.lang.Throwable r3 = r5.getCause()
            boolean r3 = r3 instanceof java.security.cert.CertificateException
            if (r3 == 0) goto L25
            return r2
        L25:
            boolean r3 = r5 instanceof javax.net.ssl.SSLPeerUnverifiedException
            if (r3 == 0) goto L2a
            return r2
        L2a:
            if (r1 != 0) goto L32
            boolean r5 = r5 instanceof javax.net.ssl.SSLProtocolException
            if (r5 == 0) goto L31
            goto L32
        L31:
            r0 = r2
        L32:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.ConnectionSpecSelector.connectionFailed(java.io.IOException):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isFallbackPossible(javax.net.ssl.SSLSocket r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.nextModeIndex
        L7:
            java.util.List<okhttp3.ConnectionSpec> r1 = r2.connectionSpecs
            int r1 = r1.size()
            if (r0 >= r1) goto L22
            java.util.List<okhttp3.ConnectionSpec> r1 = r2.connectionSpecs
            java.lang.Object r1 = r1.get(r0)
            okhttp3.ConnectionSpec r1 = (okhttp3.ConnectionSpec) r1
            boolean r1 = r1.isCompatible(r3)
            if (r1 == 0) goto L1f
            r3 = 1
            return r3
        L1f:
            int r0 = r0 + 1
            goto L7
        L22:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.ConnectionSpecSelector.isFallbackPossible(javax.net.ssl.SSLSocket):boolean");
    }
}
