package io.reactivex.parallel;

import io.reactivex.functions.BiFunction;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class ParallelFailureHandling implements BiFunction<Long, Throwable, ParallelFailureHandling> {
    private static final /* synthetic */ ParallelFailureHandling[] $VALUES;
    public static final ParallelFailureHandling ERROR;
    public static final ParallelFailureHandling RETRY;
    public static final ParallelFailureHandling SKIP;
    public static final ParallelFailureHandling STOP;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: apply, reason: avoid collision after fix types in other method */
    public io.reactivex.parallel.ParallelFailureHandling apply2(java.lang.Long r2, java.lang.Throwable r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.parallel.ParallelFailureHandling.apply2(java.lang.Long, java.lang.Throwable):io.reactivex.parallel.ParallelFailureHandling");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static io.reactivex.parallel.ParallelFailureHandling valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<io.reactivex.parallel.ParallelFailureHandling> r0 = io.reactivex.parallel.ParallelFailureHandling.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            io.reactivex.parallel.ParallelFailureHandling r1 = (io.reactivex.parallel.ParallelFailureHandling) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.parallel.ParallelFailureHandling.valueOf(java.lang.String):io.reactivex.parallel.ParallelFailureHandling");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static io.reactivex.parallel.ParallelFailureHandling[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.parallel.ParallelFailureHandling[] r0 = io.reactivex.parallel.ParallelFailureHandling.$VALUES
            java.lang.Object r0 = r0.clone()
            io.reactivex.parallel.ParallelFailureHandling[] r0 = (io.reactivex.parallel.ParallelFailureHandling[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.parallel.ParallelFailureHandling.values():io.reactivex.parallel.ParallelFailureHandling[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.functions.BiFunction
    public /* bridge */ /* synthetic */ io.reactivex.parallel.ParallelFailureHandling apply(java.lang.Long r2, java.lang.Throwable r3) throws java.lang.Exception {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Long r2 = (java.lang.Long) r2
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            io.reactivex.parallel.ParallelFailureHandling r2 = r1.apply2(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.parallel.ParallelFailureHandling.apply(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private ParallelFailureHandling(java.lang.String r2, int r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.parallel.ParallelFailureHandling.<init>(java.lang.String, int):void");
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
            io.reactivex.parallel.ParallelFailureHandling r0 = new io.reactivex.parallel.ParallelFailureHandling
            java.lang.String r1 = "STOP"
            r2 = 0
            r0.<init>(r1, r2)
            io.reactivex.parallel.ParallelFailureHandling.STOP = r0
            io.reactivex.parallel.ParallelFailureHandling r1 = new io.reactivex.parallel.ParallelFailureHandling
            java.lang.String r2 = "ERROR"
            r3 = 1
            r1.<init>(r2, r3)
            io.reactivex.parallel.ParallelFailureHandling.ERROR = r1
            io.reactivex.parallel.ParallelFailureHandling r2 = new io.reactivex.parallel.ParallelFailureHandling
            java.lang.String r3 = "SKIP"
            r4 = 2
            r2.<init>(r3, r4)
            io.reactivex.parallel.ParallelFailureHandling.SKIP = r2
            io.reactivex.parallel.ParallelFailureHandling r3 = new io.reactivex.parallel.ParallelFailureHandling
            java.lang.String r4 = "RETRY"
            r5 = 3
            r3.<init>(r4, r5)
            io.reactivex.parallel.ParallelFailureHandling.RETRY = r3
            io.reactivex.parallel.ParallelFailureHandling[] r0 = new io.reactivex.parallel.ParallelFailureHandling[]{r0, r1, r2, r3}
            io.reactivex.parallel.ParallelFailureHandling.$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.parallel.ParallelFailureHandling.<clinit>():void");
    }
}
