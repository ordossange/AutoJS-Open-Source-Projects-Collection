package android.view.contextaware;

import kotlin.Metadata;

/* JADX INFO: compiled from: ContextAware.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a?\u0010\u0006\u001a\u00078\u0000¢\u0006\u0002\b\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u001e\b\u0004\u0010\u0005\u001a\u0018\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u0004\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\u00040\u0002H\u0086H¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"R", "Landroidx/activity/contextaware/ContextAware;", "Lkotlin/Function1;", "Landroid/content/Context;", "Lkotlin/jvm/JvmSuppressWildcards;", "onContextAvailable", "withContextAvailable", "(Landroidx/activity/contextaware/ContextAware;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "activity_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ContextAwareKt {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final <R> java.lang.Object withContextAvailable(android.view.contextaware.ContextAware r3, kotlin.jvm.functions.Function1<android.content.Context, R> r4, kotlin.coroutines.Continuation<R> r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r3.peekAvailableContext()
            if (r0 == 0) goto L10
            java.lang.Object r3 = r4.invoke(r0)
            return r3
        L10:
            kotlinx.coroutines.CancellableContinuationImpl r0 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r5)
            r2 = 1
            r0.<init>(r1, r2)
            r0.initCancellability()
            r1 = r0
            kotlinx.coroutines.CancellableContinuation r1 = (kotlinx.coroutines.CancellableContinuation) r1
            androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$listener$1 r2 = new androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$listener$1
            r2.<init>(r1, r4)
            r4 = r2
            androidx.activity.contextaware.OnContextAvailableListener r4 = (android.view.contextaware.OnContextAvailableListener) r4
            r3.addOnContextAvailableListener(r4)
            androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$1 r4 = new androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$1
            r4.<init>(r3, r2)
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r1.invokeOnCancellation(r4)
            java.lang.Object r3 = r0.getResult()
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r4) goto L42
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r5)
        L42:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.contextaware.ContextAwareKt.withContextAvailable(androidx.activity.contextaware.ContextAware, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final <R> java.lang.Object withContextAvailable$$forInline(android.view.contextaware.ContextAware r4, kotlin.jvm.functions.Function1<android.content.Context, R> r5, kotlin.coroutines.Continuation<R> r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r4.peekAvailableContext()
            if (r0 == 0) goto L10
            java.lang.Object r4 = r5.invoke(r0)
            return r4
        L10:
            r0 = 0
            kotlin.jvm.internal.InlineMarker.mark(r0)
            kotlinx.coroutines.CancellableContinuationImpl r0 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r6)
            r2 = 1
            r0.<init>(r1, r2)
            r0.initCancellability()
            r1 = r0
            kotlinx.coroutines.CancellableContinuation r1 = (kotlinx.coroutines.CancellableContinuation) r1
            androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$listener$1 r3 = new androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$listener$1
            r3.<init>(r1, r5)
            r5 = r3
            androidx.activity.contextaware.OnContextAvailableListener r5 = (android.view.contextaware.OnContextAvailableListener) r5
            r4.addOnContextAvailableListener(r5)
            androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$1 r5 = new androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$1
            r5.<init>(r4, r3)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r1.invokeOnCancellation(r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            java.lang.Object r4 = r0.getResult()
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r4 != r5) goto L48
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r6)
        L48:
            kotlin.jvm.internal.InlineMarker.mark(r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.contextaware.ContextAwareKt.withContextAvailable$$forInline(androidx.activity.contextaware.ContextAware, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
