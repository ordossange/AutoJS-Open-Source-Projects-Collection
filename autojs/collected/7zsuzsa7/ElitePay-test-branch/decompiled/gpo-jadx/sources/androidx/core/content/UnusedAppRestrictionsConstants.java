package androidx.core.content;

/* JADX INFO: loaded from: classes.dex */
public final class UnusedAppRestrictionsConstants {
    public static final int API_30 = 4;
    public static final int API_30_BACKPORT = 3;
    public static final int API_31 = 5;
    public static final int DISABLED = 2;
    public static final int ERROR = 0;
    public static final int FEATURE_NOT_AVAILABLE = 1;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private UnusedAppRestrictionsConstants() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.UnusedAppRestrictionsConstants.<init>():void");
    }
}
