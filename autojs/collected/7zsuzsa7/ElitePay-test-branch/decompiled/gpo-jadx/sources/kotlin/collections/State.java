package kotlin.collections;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: AbstractIterator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lkotlin/collections/State;", "", "<init>", "(Ljava/lang/String;I)V", "Ready", "NotReady", "Done", "Failed", "kotlin-stdlib"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class State {
    private static final /* synthetic */ State[] $VALUES;
    public static final State Done;
    public static final State Failed;
    public static final State NotReady;
    public static final State Ready;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final /* synthetic */ kotlin.collections.State[] $values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlin.collections.State r0 = kotlin.collections.State.Ready
            kotlin.collections.State r1 = kotlin.collections.State.NotReady
            kotlin.collections.State r2 = kotlin.collections.State.Done
            kotlin.collections.State r3 = kotlin.collections.State.Failed
            kotlin.collections.State[] r0 = new kotlin.collections.State[]{r0, r1, r2, r3}
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.State.$values():kotlin.collections.State[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static kotlin.collections.State valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<kotlin.collections.State> r0 = kotlin.collections.State.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            kotlin.collections.State r1 = (kotlin.collections.State) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.State.valueOf(java.lang.String):kotlin.collections.State");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static kotlin.collections.State[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlin.collections.State[] r0 = kotlin.collections.State.$VALUES
            java.lang.Object r0 = r0.clone()
            kotlin.collections.State[] r0 = (kotlin.collections.State[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.State.values():kotlin.collections.State[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private State(java.lang.String r2, int r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.State.<init>(java.lang.String, int):void");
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
            kotlin.collections.State r0 = new kotlin.collections.State
            java.lang.String r1 = "Ready"
            r2 = 0
            r0.<init>(r1, r2)
            kotlin.collections.State.Ready = r0
            kotlin.collections.State r0 = new kotlin.collections.State
            java.lang.String r1 = "NotReady"
            r2 = 1
            r0.<init>(r1, r2)
            kotlin.collections.State.NotReady = r0
            kotlin.collections.State r0 = new kotlin.collections.State
            java.lang.String r1 = "Done"
            r2 = 2
            r0.<init>(r1, r2)
            kotlin.collections.State.Done = r0
            kotlin.collections.State r0 = new kotlin.collections.State
            java.lang.String r1 = "Failed"
            r2 = 3
            r0.<init>(r1, r2)
            kotlin.collections.State.Failed = r0
            kotlin.collections.State[] r0 = $values()
            kotlin.collections.State.$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.State.<clinit>():void");
    }
}
