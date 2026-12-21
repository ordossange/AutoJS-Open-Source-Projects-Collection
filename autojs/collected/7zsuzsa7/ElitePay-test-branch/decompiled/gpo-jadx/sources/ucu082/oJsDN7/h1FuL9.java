package ucu082.oJsDN7;

/* JADX INFO: loaded from: classes3.dex */
public class h1FuL9 {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public h1FuL9() {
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
        throw new UnsupportedOperationException("Method not decompiled: ucu082.oJsDN7.h1FuL9.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String yId621(java.lang.String r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.net.SocketFactory r0 = javax.net.ssl.SSLSocketFactory.getDefault()
            javax.net.ssl.SSLSocketFactory r0 = (javax.net.ssl.SSLSocketFactory) r0
            r1 = 0
            java.net.Socket r2 = r0.createSocket(r2, r3)     // Catch: java.lang.Exception -> L21
            javax.net.ssl.SSLSocket r2 = (javax.net.ssl.SSLSocket) r2     // Catch: java.lang.Exception -> L21
            r2.startHandshake()     // Catch: java.lang.Exception -> L1e
            java.lang.Exception r3 = new java.lang.Exception     // Catch: java.lang.Exception -> L1e
            java.lang.String r0 = "handshake should not have finished successfully"
            r3.<init>(r0)     // Catch: java.lang.Exception -> L1e
            goto L24
        L1e:
            r3 = move-exception
            r1 = r2
            goto L23
        L21:
            r2 = move-exception
            r3 = r2
        L23:
            r2 = r1
        L24:
            r2.close()     // Catch: java.lang.Throwable -> L28
        L27:
            goto L2a
        L28:
            r2 = move-exception
            goto L27
        L2a:
            java.lang.Class r2 = r3.getClass()
            java.lang.String r2 = r2.getCanonicalName()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.oJsDN7.h1FuL9.yId621(java.lang.String, int):java.lang.String");
    }
}
