package com.trello.rxlifecycle2.android;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class ActivityEvent {
    private static final /* synthetic */ ActivityEvent[] $VALUES;
    public static final ActivityEvent CREATE;
    public static final ActivityEvent DESTROY;
    public static final ActivityEvent PAUSE;
    public static final ActivityEvent RESUME;
    public static final ActivityEvent START;
    public static final ActivityEvent STOP;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private ActivityEvent(java.lang.String r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.trello.rxlifecycle2.android.ActivityEvent.<init>(java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.trello.rxlifecycle2.android.ActivityEvent valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.trello.rxlifecycle2.android.ActivityEvent> r0 = com.trello.rxlifecycle2.android.ActivityEvent.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.trello.rxlifecycle2.android.ActivityEvent r1 = (com.trello.rxlifecycle2.android.ActivityEvent) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.trello.rxlifecycle2.android.ActivityEvent.valueOf(java.lang.String):com.trello.rxlifecycle2.android.ActivityEvent");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.trello.rxlifecycle2.android.ActivityEvent[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.trello.rxlifecycle2.android.ActivityEvent[] r0 = com.trello.rxlifecycle2.android.ActivityEvent.$VALUES
            java.lang.Object r0 = r0.clone()
            com.trello.rxlifecycle2.android.ActivityEvent[] r0 = (com.trello.rxlifecycle2.android.ActivityEvent[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.trello.rxlifecycle2.android.ActivityEvent.values():com.trello.rxlifecycle2.android.ActivityEvent[]");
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
            com.trello.rxlifecycle2.android.ActivityEvent r0 = new com.trello.rxlifecycle2.android.ActivityEvent
            java.lang.String r1 = "CREATE"
            r2 = 0
            r0.<init>(r1, r2)
            com.trello.rxlifecycle2.android.ActivityEvent.CREATE = r0
            com.trello.rxlifecycle2.android.ActivityEvent r1 = new com.trello.rxlifecycle2.android.ActivityEvent
            java.lang.String r2 = "START"
            r3 = 1
            r1.<init>(r2, r3)
            com.trello.rxlifecycle2.android.ActivityEvent.START = r1
            com.trello.rxlifecycle2.android.ActivityEvent r2 = new com.trello.rxlifecycle2.android.ActivityEvent
            java.lang.String r3 = "RESUME"
            r4 = 2
            r2.<init>(r3, r4)
            com.trello.rxlifecycle2.android.ActivityEvent.RESUME = r2
            com.trello.rxlifecycle2.android.ActivityEvent r3 = new com.trello.rxlifecycle2.android.ActivityEvent
            java.lang.String r4 = "PAUSE"
            r5 = 3
            r3.<init>(r4, r5)
            com.trello.rxlifecycle2.android.ActivityEvent.PAUSE = r3
            com.trello.rxlifecycle2.android.ActivityEvent r4 = new com.trello.rxlifecycle2.android.ActivityEvent
            java.lang.String r5 = "STOP"
            r6 = 4
            r4.<init>(r5, r6)
            com.trello.rxlifecycle2.android.ActivityEvent.STOP = r4
            com.trello.rxlifecycle2.android.ActivityEvent r5 = new com.trello.rxlifecycle2.android.ActivityEvent
            java.lang.String r6 = "DESTROY"
            r7 = 5
            r5.<init>(r6, r7)
            com.trello.rxlifecycle2.android.ActivityEvent.DESTROY = r5
            com.trello.rxlifecycle2.android.ActivityEvent[] r0 = new com.trello.rxlifecycle2.android.ActivityEvent[]{r0, r1, r2, r3, r4, r5}
            com.trello.rxlifecycle2.android.ActivityEvent.$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.trello.rxlifecycle2.android.ActivityEvent.<clinit>():void");
    }
}
