package androidx.core.util;

import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidXConsumer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"T", "Lkotlin/coroutines/Continuation;", "Landroidx/core/util/Consumer;", "asAndroidXConsumer", "(Lkotlin/coroutines/Continuation;)Landroidx/core/util/Consumer;", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidXConsumerKt {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final <T> androidx.core.util.Consumer<T> asAndroidXConsumer(kotlin.coroutines.Continuation<? super T> r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.util.AndroidXContinuationConsumer r0 = new androidx.core.util.AndroidXContinuationConsumer
            r0.<init>(r1)
            androidx.core.util.Consumer r0 = (androidx.core.util.Consumer) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.util.AndroidXConsumerKt.asAndroidXConsumer(kotlin.coroutines.Continuation):androidx.core.util.Consumer");
    }
}
