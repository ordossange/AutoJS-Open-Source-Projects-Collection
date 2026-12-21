package okhttp3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class Protocol {
    private static final /* synthetic */ Protocol[] $VALUES;
    public static final Protocol HTTP_1_0;
    public static final Protocol HTTP_1_1;
    public static final Protocol HTTP_2;
    public static final Protocol SPDY_3;
    private final String protocol;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static okhttp3.Protocol valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<okhttp3.Protocol> r0 = okhttp3.Protocol.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            okhttp3.Protocol r1 = (okhttp3.Protocol) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Protocol.valueOf(java.lang.String):okhttp3.Protocol");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static okhttp3.Protocol[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.Protocol[] r0 = okhttp3.Protocol.$VALUES
            java.lang.Object r0 = r0.clone()
            okhttp3.Protocol[] r0 = (okhttp3.Protocol[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Protocol.values():okhttp3.Protocol[]");
    }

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
            okhttp3.Protocol r0 = new okhttp3.Protocol
            r1 = 0
            java.lang.String r2 = "http/1.0"
            java.lang.String r3 = "HTTP_1_0"
            r0.<init>(r3, r1, r2)
            okhttp3.Protocol.HTTP_1_0 = r0
            okhttp3.Protocol r1 = new okhttp3.Protocol
            r2 = 1
            java.lang.String r3 = "http/1.1"
            java.lang.String r4 = "HTTP_1_1"
            r1.<init>(r4, r2, r3)
            okhttp3.Protocol.HTTP_1_1 = r1
            okhttp3.Protocol r2 = new okhttp3.Protocol
            r3 = 2
            java.lang.String r4 = "spdy/3.1"
            java.lang.String r5 = "SPDY_3"
            r2.<init>(r5, r3, r4)
            okhttp3.Protocol.SPDY_3 = r2
            okhttp3.Protocol r3 = new okhttp3.Protocol
            r4 = 3
            java.lang.String r5 = "h2"
            java.lang.String r6 = "HTTP_2"
            r3.<init>(r6, r4, r5)
            okhttp3.Protocol.HTTP_2 = r3
            okhttp3.Protocol[] r0 = new okhttp3.Protocol[]{r0, r1, r2, r3}
            okhttp3.Protocol.$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Protocol.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private Protocol(java.lang.String r2, int r3, java.lang.String r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            r1.protocol = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Protocol.<init>(java.lang.String, int, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static okhttp3.Protocol get(java.lang.String r3) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.Protocol r0 = okhttp3.Protocol.HTTP_1_0
            java.lang.String r1 = r0.protocol
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L10
            return r0
        L10:
            okhttp3.Protocol r0 = okhttp3.Protocol.HTTP_1_1
            java.lang.String r1 = r0.protocol
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L1b
            return r0
        L1b:
            okhttp3.Protocol r0 = okhttp3.Protocol.HTTP_2
            java.lang.String r1 = r0.protocol
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L26
            return r0
        L26:
            okhttp3.Protocol r0 = okhttp3.Protocol.SPDY_3
            java.lang.String r1 = r0.protocol
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L31
            return r0
        L31:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected protocol: "
            r1.<init>(r2)
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Protocol.get(java.lang.String):okhttp3.Protocol");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.lang.Enum
    public java.lang.String toString() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.protocol
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Protocol.toString():java.lang.String");
    }
}
