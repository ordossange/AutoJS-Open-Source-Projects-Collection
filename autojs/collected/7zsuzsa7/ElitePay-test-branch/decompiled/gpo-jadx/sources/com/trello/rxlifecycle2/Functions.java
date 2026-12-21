package com.trello.rxlifecycle2;

import io.reactivex.Completable;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;

/* JADX INFO: loaded from: classes2.dex */
final class Functions {
    static final Function<Object, Completable> CANCEL_COMPLETABLE;
    static final Function<Throwable, Boolean> RESUME_FUNCTION;
    static final Predicate<Boolean> SHOULD_COMPLETE;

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
            com.trello.rxlifecycle2.Functions$1 r0 = new com.trello.rxlifecycle2.Functions$1
            r0.<init>()
            com.trello.rxlifecycle2.Functions.RESUME_FUNCTION = r0
            com.trello.rxlifecycle2.Functions$2 r0 = new com.trello.rxlifecycle2.Functions$2
            r0.<init>()
            com.trello.rxlifecycle2.Functions.SHOULD_COMPLETE = r0
            com.trello.rxlifecycle2.Functions$3 r0 = new com.trello.rxlifecycle2.Functions$3
            r0.<init>()
            com.trello.rxlifecycle2.Functions.CANCEL_COMPLETABLE = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.trello.rxlifecycle2.Functions.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private Functions() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            java.lang.AssertionError r0 = new java.lang.AssertionError
            java.lang.String r1 = "No instances!"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.trello.rxlifecycle2.Functions.<init>():void");
    }
}
