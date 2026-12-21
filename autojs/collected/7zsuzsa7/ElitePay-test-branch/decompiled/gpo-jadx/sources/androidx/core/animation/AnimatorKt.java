package androidx.core.animation;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;

/* JADX INFO: compiled from: Animator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u001a¨\u0001\u0010\u000b\u001a\u00020\n*\u00020\u00002#\b\u0006\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u00012#\b\u0006\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u00012#\b\u0006\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u00012#\b\u0006\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0086\b¢\u0006\u0004\b\u000b\u0010\f\u001a[\u0010\u0010\u001a\u00020\u000f*\u00020\u00002#\b\u0002\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u00012#\b\u0002\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a9\u0010\u0013\u001a\u00020\n*\u00020\u00002#\b\u0004\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0086\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a9\u0010\u0015\u001a\u00020\n*\u00020\u00002#\b\u0004\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0086\b¢\u0006\u0004\b\u0015\u0010\u0014\u001a4\u0010\u0016\u001a\u00020\u000f*\u00020\u00002!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a9\u0010\u0018\u001a\u00020\n*\u00020\u00002#\b\u0004\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0086\b¢\u0006\u0004\b\u0018\u0010\u0014\u001a4\u0010\u0019\u001a\u00020\u000f*\u00020\u00002!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0019\u0010\u0017\u001a9\u0010\u001a\u001a\u00020\n*\u00020\u00002#\b\u0004\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0086\b¢\u0006\u0004\b\u001a\u0010\u0014¨\u0006\u001b"}, d2 = {"Landroid/animation/Animator;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", AppMeasurementSdk.ConditionalUserProperty.NAME, "animator", "", "onEnd", "onStart", "onCancel", "onRepeat", "Landroid/animation/Animator$AnimatorListener;", "addListener", "(Landroid/animation/Animator;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroid/animation/Animator$AnimatorListener;", "onResume", "onPause", "Landroid/animation/Animator$AnimatorPauseListener;", "addPauseListener", "(Landroid/animation/Animator;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroid/animation/Animator$AnimatorPauseListener;", "action", "doOnCancel", "(Landroid/animation/Animator;Lkotlin/jvm/functions/Function1;)Landroid/animation/Animator$AnimatorListener;", "doOnEnd", "doOnPause", "(Landroid/animation/Animator;Lkotlin/jvm/functions/Function1;)Landroid/animation/Animator$AnimatorPauseListener;", "doOnRepeat", "doOnResume", "doOnStart", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AnimatorKt {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final android.animation.Animator.AnimatorPauseListener doOnResume(android.animation.Animator r2, kotlin.jvm.functions.Function1<? super android.animation.Animator, kotlin.Unit> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = 2
            android.animation.Animator$AnimatorPauseListener r2 = addPauseListener$default(r2, r3, r0, r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.animation.AnimatorKt.doOnResume(android.animation.Animator, kotlin.jvm.functions.Function1):android.animation.Animator$AnimatorPauseListener");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final android.animation.Animator.AnimatorPauseListener doOnPause(android.animation.Animator r2, kotlin.jvm.functions.Function1<? super android.animation.Animator, kotlin.Unit> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = 1
            android.animation.Animator$AnimatorPauseListener r2 = addPauseListener$default(r2, r0, r3, r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.animation.AnimatorKt.doOnPause(android.animation.Animator, kotlin.jvm.functions.Function1):android.animation.Animator$AnimatorPauseListener");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static /* synthetic */ android.animation.Animator.AnimatorListener addListener$default(android.animation.Animator r1, kotlin.jvm.functions.Function1 r2, kotlin.jvm.functions.Function1 r3, kotlin.jvm.functions.Function1 r4, kotlin.jvm.functions.Function1 r5, int r6, java.lang.Object r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r7 = r6 & 1
            if (r7 == 0) goto Ld
            androidx.core.animation.AnimatorKt$addListener$1 r2 = androidx.core.animation.AnimatorKt.AnonymousClass1.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
        Ld:
            r7 = r6 & 2
            if (r7 == 0) goto L15
            androidx.core.animation.AnimatorKt$addListener$2 r3 = androidx.core.animation.AnimatorKt.AnonymousClass2.INSTANCE
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
        L15:
            r7 = r6 & 4
            if (r7 == 0) goto L1d
            androidx.core.animation.AnimatorKt$addListener$3 r4 = androidx.core.animation.AnimatorKt.AnonymousClass3.INSTANCE
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
        L1d:
            r6 = r6 & 8
            if (r6 == 0) goto L25
            androidx.core.animation.AnimatorKt$addListener$4 r5 = androidx.core.animation.AnimatorKt.AnonymousClass4.INSTANCE
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
        L25:
            androidx.core.animation.AnimatorKt$addListener$listener$1 r6 = new androidx.core.animation.AnimatorKt$addListener$listener$1
            r6.<init>(r5, r2, r4, r3)
            android.animation.Animator$AnimatorListener r6 = (android.animation.Animator.AnimatorListener) r6
            r1.addListener(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.animation.AnimatorKt.addListener$default(android.animation.Animator, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, int, java.lang.Object):android.animation.Animator$AnimatorListener");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final android.animation.Animator.AnimatorListener addListener(android.animation.Animator r1, kotlin.jvm.functions.Function1<? super android.animation.Animator, kotlin.Unit> r2, kotlin.jvm.functions.Function1<? super android.animation.Animator, kotlin.Unit> r3, kotlin.jvm.functions.Function1<? super android.animation.Animator, kotlin.Unit> r4, kotlin.jvm.functions.Function1<? super android.animation.Animator, kotlin.Unit> r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.animation.AnimatorKt$addListener$listener$1 r0 = new androidx.core.animation.AnimatorKt$addListener$listener$1
            r0.<init>(r5, r2, r4, r3)
            android.animation.Animator$AnimatorListener r0 = (android.animation.Animator.AnimatorListener) r0
            r1.addListener(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.animation.AnimatorKt.addListener(android.animation.Animator, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):android.animation.Animator$AnimatorListener");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static /* synthetic */ android.animation.Animator.AnimatorPauseListener addPauseListener$default(android.animation.Animator r1, kotlin.jvm.functions.Function1 r2, kotlin.jvm.functions.Function1 r3, int r4, java.lang.Object r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5 = r4 & 1
            if (r5 == 0) goto Ld
            androidx.core.animation.AnimatorKt$addPauseListener$1 r2 = androidx.core.animation.AnimatorKt.C00321.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
        Ld:
            r4 = r4 & 2
            if (r4 == 0) goto L15
            androidx.core.animation.AnimatorKt$addPauseListener$2 r3 = androidx.core.animation.AnimatorKt.C00332.INSTANCE
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
        L15:
            android.animation.Animator$AnimatorPauseListener r1 = addPauseListener(r1, r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.animation.AnimatorKt.addPauseListener$default(android.animation.Animator, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, int, java.lang.Object):android.animation.Animator$AnimatorPauseListener");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final android.animation.Animator.AnimatorPauseListener addPauseListener(android.animation.Animator r1, kotlin.jvm.functions.Function1<? super android.animation.Animator, kotlin.Unit> r2, kotlin.jvm.functions.Function1<? super android.animation.Animator, kotlin.Unit> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.animation.AnimatorKt$addPauseListener$listener$1 r0 = new androidx.core.animation.AnimatorKt$addPauseListener$listener$1
            r0.<init>(r3, r2)
            android.animation.Animator$AnimatorPauseListener r0 = (android.animation.Animator.AnimatorPauseListener) r0
            r1.addPauseListener(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.animation.AnimatorKt.addPauseListener(android.animation.Animator, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):android.animation.Animator$AnimatorPauseListener");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final android.animation.Animator.AnimatorListener doOnEnd(android.animation.Animator r1, kotlin.jvm.functions.Function1<? super android.animation.Animator, kotlin.Unit> r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.animation.AnimatorKt$doOnEnd$$inlined$addListener$default$1 r0 = new androidx.core.animation.AnimatorKt$doOnEnd$$inlined$addListener$default$1
            r0.<init>(r2)
            android.animation.Animator$AnimatorListener r0 = (android.animation.Animator.AnimatorListener) r0
            r1.addListener(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.animation.AnimatorKt.doOnEnd(android.animation.Animator, kotlin.jvm.functions.Function1):android.animation.Animator$AnimatorListener");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final android.animation.Animator.AnimatorListener doOnStart(android.animation.Animator r1, kotlin.jvm.functions.Function1<? super android.animation.Animator, kotlin.Unit> r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.animation.AnimatorKt$doOnStart$$inlined$addListener$default$1 r0 = new androidx.core.animation.AnimatorKt$doOnStart$$inlined$addListener$default$1
            r0.<init>(r2)
            android.animation.Animator$AnimatorListener r0 = (android.animation.Animator.AnimatorListener) r0
            r1.addListener(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.animation.AnimatorKt.doOnStart(android.animation.Animator, kotlin.jvm.functions.Function1):android.animation.Animator$AnimatorListener");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final android.animation.Animator.AnimatorListener doOnCancel(android.animation.Animator r1, kotlin.jvm.functions.Function1<? super android.animation.Animator, kotlin.Unit> r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.animation.AnimatorKt$doOnCancel$$inlined$addListener$default$1 r0 = new androidx.core.animation.AnimatorKt$doOnCancel$$inlined$addListener$default$1
            r0.<init>(r2)
            android.animation.Animator$AnimatorListener r0 = (android.animation.Animator.AnimatorListener) r0
            r1.addListener(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.animation.AnimatorKt.doOnCancel(android.animation.Animator, kotlin.jvm.functions.Function1):android.animation.Animator$AnimatorListener");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final android.animation.Animator.AnimatorListener doOnRepeat(android.animation.Animator r1, kotlin.jvm.functions.Function1<? super android.animation.Animator, kotlin.Unit> r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.animation.AnimatorKt$doOnRepeat$$inlined$addListener$default$1 r0 = new androidx.core.animation.AnimatorKt$doOnRepeat$$inlined$addListener$default$1
            r0.<init>(r2)
            android.animation.Animator$AnimatorListener r0 = (android.animation.Animator.AnimatorListener) r0
            r1.addListener(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.animation.AnimatorKt.doOnRepeat(android.animation.Animator, kotlin.jvm.functions.Function1):android.animation.Animator$AnimatorListener");
    }
}
