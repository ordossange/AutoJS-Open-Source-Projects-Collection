package com.trello.rxlifecycle2.android;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class FragmentEvent {
    private static final /* synthetic */ FragmentEvent[] $VALUES;
    public static final FragmentEvent ATTACH;
    public static final FragmentEvent CREATE;
    public static final FragmentEvent CREATE_VIEW;
    public static final FragmentEvent DESTROY;
    public static final FragmentEvent DESTROY_VIEW;
    public static final FragmentEvent DETACH;
    public static final FragmentEvent PAUSE;
    public static final FragmentEvent RESUME;
    public static final FragmentEvent START;
    public static final FragmentEvent STOP;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private FragmentEvent(java.lang.String r2, int r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.trello.rxlifecycle2.android.FragmentEvent.<init>(java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.trello.rxlifecycle2.android.FragmentEvent valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.trello.rxlifecycle2.android.FragmentEvent> r0 = com.trello.rxlifecycle2.android.FragmentEvent.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.trello.rxlifecycle2.android.FragmentEvent r1 = (com.trello.rxlifecycle2.android.FragmentEvent) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.trello.rxlifecycle2.android.FragmentEvent.valueOf(java.lang.String):com.trello.rxlifecycle2.android.FragmentEvent");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.trello.rxlifecycle2.android.FragmentEvent[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.trello.rxlifecycle2.android.FragmentEvent[] r0 = com.trello.rxlifecycle2.android.FragmentEvent.$VALUES
            java.lang.Object r0 = r0.clone()
            com.trello.rxlifecycle2.android.FragmentEvent[] r0 = (com.trello.rxlifecycle2.android.FragmentEvent[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.trello.rxlifecycle2.android.FragmentEvent.values():com.trello.rxlifecycle2.android.FragmentEvent[]");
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
            com.trello.rxlifecycle2.android.FragmentEvent r0 = new com.trello.rxlifecycle2.android.FragmentEvent
            java.lang.String r1 = "ATTACH"
            r2 = 0
            r0.<init>(r1, r2)
            com.trello.rxlifecycle2.android.FragmentEvent.ATTACH = r0
            com.trello.rxlifecycle2.android.FragmentEvent r1 = new com.trello.rxlifecycle2.android.FragmentEvent
            java.lang.String r2 = "CREATE"
            r3 = 1
            r1.<init>(r2, r3)
            com.trello.rxlifecycle2.android.FragmentEvent.CREATE = r1
            com.trello.rxlifecycle2.android.FragmentEvent r2 = new com.trello.rxlifecycle2.android.FragmentEvent
            java.lang.String r3 = "CREATE_VIEW"
            r4 = 2
            r2.<init>(r3, r4)
            com.trello.rxlifecycle2.android.FragmentEvent.CREATE_VIEW = r2
            com.trello.rxlifecycle2.android.FragmentEvent r3 = new com.trello.rxlifecycle2.android.FragmentEvent
            java.lang.String r4 = "START"
            r5 = 3
            r3.<init>(r4, r5)
            com.trello.rxlifecycle2.android.FragmentEvent.START = r3
            com.trello.rxlifecycle2.android.FragmentEvent r4 = new com.trello.rxlifecycle2.android.FragmentEvent
            java.lang.String r5 = "RESUME"
            r6 = 4
            r4.<init>(r5, r6)
            com.trello.rxlifecycle2.android.FragmentEvent.RESUME = r4
            com.trello.rxlifecycle2.android.FragmentEvent r5 = new com.trello.rxlifecycle2.android.FragmentEvent
            java.lang.String r6 = "PAUSE"
            r7 = 5
            r5.<init>(r6, r7)
            com.trello.rxlifecycle2.android.FragmentEvent.PAUSE = r5
            com.trello.rxlifecycle2.android.FragmentEvent r6 = new com.trello.rxlifecycle2.android.FragmentEvent
            java.lang.String r7 = "STOP"
            r8 = 6
            r6.<init>(r7, r8)
            com.trello.rxlifecycle2.android.FragmentEvent.STOP = r6
            com.trello.rxlifecycle2.android.FragmentEvent r7 = new com.trello.rxlifecycle2.android.FragmentEvent
            java.lang.String r8 = "DESTROY_VIEW"
            r9 = 7
            r7.<init>(r8, r9)
            com.trello.rxlifecycle2.android.FragmentEvent.DESTROY_VIEW = r7
            com.trello.rxlifecycle2.android.FragmentEvent r8 = new com.trello.rxlifecycle2.android.FragmentEvent
            java.lang.String r9 = "DESTROY"
            r10 = 8
            r8.<init>(r9, r10)
            com.trello.rxlifecycle2.android.FragmentEvent.DESTROY = r8
            com.trello.rxlifecycle2.android.FragmentEvent r9 = new com.trello.rxlifecycle2.android.FragmentEvent
            java.lang.String r10 = "DETACH"
            r11 = 9
            r9.<init>(r10, r11)
            com.trello.rxlifecycle2.android.FragmentEvent.DETACH = r9
            com.trello.rxlifecycle2.android.FragmentEvent[] r0 = new com.trello.rxlifecycle2.android.FragmentEvent[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9}
            com.trello.rxlifecycle2.android.FragmentEvent.$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.trello.rxlifecycle2.android.FragmentEvent.<clinit>():void");
    }
}
