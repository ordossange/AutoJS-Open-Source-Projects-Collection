package androidx.core.util;

import kotlin.Metadata;

/* JADX INFO: compiled from: Runnable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlin/coroutines/Continuation;", "", "Ljava/lang/Runnable;", "asRunnable", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Runnable;", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RunnableKt {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final java.lang.Runnable asRunnable(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.util.ContinuationRunnable r0 = new androidx.core.util.ContinuationRunnable
            r0.<init>(r1)
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.util.RunnableKt.asRunnable(kotlin.coroutines.Continuation):java.lang.Runnable");
    }
}
