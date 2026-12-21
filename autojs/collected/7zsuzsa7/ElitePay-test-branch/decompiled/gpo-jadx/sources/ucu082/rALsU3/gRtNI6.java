package ucu082.rALsU3;

/* JADX INFO: loaded from: classes3.dex */
public class gRtNI6 {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public gRtNI6() {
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
        throw new UnsupportedOperationException("Method not decompiled: ucu082.rALsU3.gRtNI6.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.io.InputStream asD7F6(java.lang.Class<?> r1, java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.InputStream r0 = asD7F6(r2)
            if (r0 == 0) goto Lc
            return r0
        Lc:
            java.io.InputStream r1 = r1.getResourceAsStream(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.rALsU3.gRtNI6.asD7F6(java.lang.Class, java.lang.String):java.io.InputStream");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.io.InputStream asD7F6(java.lang.ClassLoader r1, java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.InputStream r0 = asD7F6(r2)
            if (r0 == 0) goto Lc
            return r0
        Lc:
            java.io.InputStream r1 = r1.getResourceAsStream(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.rALsU3.gRtNI6.asD7F6(java.lang.ClassLoader, java.lang.String):java.io.InputStream");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.io.InputStream asD7F6(java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r0 = ucu082.rALsU3.uDLHN7.bn91t5()
            r1 = 0
            if (r0 != 0) goto Ld
            return r1
        Ld:
            java.util.Iterator r0 = r0.iterator()
        L11:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L50
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            boolean r2 = r4.endsWith(r2)
            if (r2 == 0) goto L4f
            android.content.Context r0 = ucu082.bbvhp7.ptVfJ6.eFVkT6.get()
            if (r0 != 0) goto L2f
            ucu082.g2xWf3.xCpTN8 r0 = new ucu082.g2xWf3.xCpTN8
            r0.<init>(r4)
            return r0
        L2f:
            android.content.Context r0 = ucu082.bbvhp7.ptVfJ6.eFVkT6.get()
            android.content.res.AssetManager r0 = r0.getAssets()
            java.lang.String r2 = r4.toLowerCase()     // Catch: java.lang.Exception -> L4d
            java.lang.String r3 = "assets/"
            int r2 = r2.indexOf(r3)     // Catch: java.lang.Exception -> L4d
            int r2 = r2 + 7
            java.lang.String r4 = r4.substring(r2)     // Catch: java.lang.Exception -> L4d
            java.io.InputStream r1 = r0.open(r4)     // Catch: java.lang.Exception -> L4d
            goto L4e
        L4d:
            r4 = move-exception
        L4e:
            return r1
        L4f:
            goto L11
        L50:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.rALsU3.gRtNI6.asD7F6(java.lang.String):java.io.InputStream");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.io.InputStream getInputStream(java.net.URLConnection r3) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.net.URL r0 = r3.getURL()
            if (r0 != 0) goto L10
            java.io.InputStream r3 = r3.getInputStream()
            return r3
        L10:
            java.lang.String r0 = r0.getFile()
            if (r0 != 0) goto L1b
            java.io.InputStream r3 = r3.getInputStream()
            return r3
        L1b:
            java.lang.String r1 = "Dn2n"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            int r1 = r0.indexOf(r1)
            r2 = -1
            if (r1 != r2) goto L2d
            java.io.InputStream r3 = r3.getInputStream()
            return r3
        L2d:
            int r1 = r1 + 1
            java.lang.String r0 = r0.substring(r1)
            java.io.InputStream r0 = asD7F6(r0)
            if (r0 == 0) goto L3a
            return r0
        L3a:
            java.io.InputStream r3 = r3.getInputStream()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.rALsU3.gRtNI6.getInputStream(java.net.URLConnection):java.io.InputStream");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.io.InputStream sH53n9(java.net.URL r1) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 == 0) goto L10
            java.net.URLConnection r1 = r1.openConnection()
            java.io.InputStream r1 = getInputStream(r1)
            return r1
        L10:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "Dn2D"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.rALsU3.gRtNI6.sH53n9(java.net.URL):java.io.InputStream");
    }
}
