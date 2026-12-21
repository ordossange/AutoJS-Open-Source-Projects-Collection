package androidx.core.app;

/* JADX INFO: loaded from: classes.dex */
public final class NotificationCompatExtras {
    public static final String EXTRA_ACTION_EXTRAS = "android.support.actionExtras";
    public static final String EXTRA_GROUP_KEY = "android.support.groupKey";
    public static final String EXTRA_GROUP_SUMMARY = "android.support.isGroupSummary";
    public static final String EXTRA_LOCAL_ONLY = "android.support.localOnly";
    public static final String EXTRA_REMOTE_INPUTS = "android.support.remoteInputs";
    public static final String EXTRA_SORT_KEY = "android.support.sortKey";

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private NotificationCompatExtras() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompatExtras.<init>():void");
    }
}
