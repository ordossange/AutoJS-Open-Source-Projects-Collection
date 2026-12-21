package ucu082.bYuyu6;

import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes3.dex */
public class q0Oft7 {
    private static SSLSocketFactory sslSocketFactory;
    private static final Object sslSocketFactoryLock;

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
            ucu082.bYuyu6.q0Oft7.sslSocketFactory = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            ucu082.bYuyu6.q0Oft7.sslSocketFactoryLock = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.bYuyu6.q0Oft7.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public q0Oft7() {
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
        throw new UnsupportedOperationException("Method not decompiled: ucu082.bYuyu6.q0Oft7.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void hRO2h8(javax.net.ssl.HttpsURLConnection r1, javax.net.ssl.SSLSocketFactory r2) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.net.URL r0 = r1.getURL()
            java.lang.String r0 = r0.getHost()
            javax.net.ssl.SSLSocketFactory r0 = m2oVn3(r0)
            if (r0 != 0) goto L17
            r1.setSSLSocketFactory(r2)
            return
        L17:
            r1.setSSLSocketFactory(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.bYuyu6.q0Oft7.hRO2h8(javax.net.ssl.HttpsURLConnection, javax.net.ssl.SSLSocketFactory):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static javax.net.ssl.SSLSocketFactory m2oVn3(java.lang.String r2) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DnJn"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L1f
            java.lang.String r0 = "DnJD"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L1f
            r2 = 0
            return r2
        L1f:
            java.lang.Object r2 = ucu082.bYuyu6.q0Oft7.sslSocketFactoryLock
            monitor-enter(r2)
            javax.net.ssl.SSLSocketFactory r0 = ucu082.bYuyu6.q0Oft7.sslSocketFactory     // Catch: java.lang.Throwable -> L45
            if (r0 == 0) goto L2a
            javax.net.ssl.SSLSocketFactory r0 = ucu082.bYuyu6.q0Oft7.sslSocketFactory     // Catch: java.lang.Throwable -> L45
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            return r0
        L2a:
            javax.net.ssl.SSLSocketFactory r0 = ucu082.jFUJo4.sM8wp0.oVnAu3()     // Catch: java.lang.Throwable -> L45
            ucu082.bYuyu6.q0Oft7.sslSocketFactory = r0     // Catch: java.lang.Throwable -> L45
            javax.net.ssl.SSLSocketFactory r0 = ucu082.bYuyu6.q0Oft7.sslSocketFactory     // Catch: java.lang.Throwable -> L45
            if (r0 == 0) goto L38
            javax.net.ssl.SSLSocketFactory r0 = ucu082.bYuyu6.q0Oft7.sslSocketFactory     // Catch: java.lang.Throwable -> L45
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            return r0
        L38:
            java.lang.String r0 = "could not initialize MixPanel secure connection in order to load MixpanelAPI"
            ucu082.bbvhp7.zQOAa7.uJvvk4.aNpOl9(r0)     // Catch: java.lang.Throwable -> L45
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L45
            java.lang.String r1 = "could not initialize MixPanel secure connection"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L45
            throw r0     // Catch: java.lang.Throwable -> L45
        L45:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.bYuyu6.q0Oft7.m2oVn3(java.lang.String):javax.net.ssl.SSLSocketFactory");
    }
}
