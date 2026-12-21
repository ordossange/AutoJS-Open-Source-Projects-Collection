package androidx.core.transition;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;

/* JADX INFO: compiled from: Transition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u001aÍ\u0001\u0010\f\u001a\u00020\u000b*\u00020\u00002#\b\u0006\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u00012#\b\u0006\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u00012#\b\u0006\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u00012#\b\u0006\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u00012#\b\u0006\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0086\b¢\u0006\u0004\b\f\u0010\r\u001a9\u0010\u000f\u001a\u00020\u000b*\u00020\u00002#\b\u0004\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0086\b¢\u0006\u0004\b\u000f\u0010\u0010\u001a9\u0010\u0011\u001a\u00020\u000b*\u00020\u00002#\b\u0004\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0086\b¢\u0006\u0004\b\u0011\u0010\u0010\u001a9\u0010\u0012\u001a\u00020\u000b*\u00020\u00002#\b\u0004\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0086\b¢\u0006\u0004\b\u0012\u0010\u0010\u001a9\u0010\u0013\u001a\u00020\u000b*\u00020\u00002#\b\u0004\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0086\b¢\u0006\u0004\b\u0013\u0010\u0010\u001a9\u0010\u0014\u001a\u00020\u000b*\u00020\u00002#\b\u0004\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0086\b¢\u0006\u0004\b\u0014\u0010\u0010¨\u0006\u0015"}, d2 = {"Landroid/transition/Transition;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", AppMeasurementSdk.ConditionalUserProperty.NAME, "transition", "", "onEnd", "onStart", "onCancel", "onResume", "onPause", "Landroid/transition/Transition$TransitionListener;", "addListener", "(Landroid/transition/Transition;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroid/transition/Transition$TransitionListener;", "action", "doOnCancel", "(Landroid/transition/Transition;Lkotlin/jvm/functions/Function1;)Landroid/transition/Transition$TransitionListener;", "doOnEnd", "doOnPause", "doOnResume", "doOnStart", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TransitionKt {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static /* synthetic */ android.transition.Transition.TransitionListener addListener$default(android.transition.Transition r2, kotlin.jvm.functions.Function1 r3, kotlin.jvm.functions.Function1 r4, kotlin.jvm.functions.Function1 r5, kotlin.jvm.functions.Function1 r6, kotlin.jvm.functions.Function1 r7, int r8, java.lang.Object r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r9 = r8 & 1
            if (r9 == 0) goto Ld
            androidx.core.transition.TransitionKt$addListener$1 r3 = androidx.core.transition.TransitionKt.AnonymousClass1.INSTANCE
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
        Ld:
            r9 = r8 & 2
            if (r9 == 0) goto L15
            androidx.core.transition.TransitionKt$addListener$2 r4 = androidx.core.transition.TransitionKt.AnonymousClass2.INSTANCE
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
        L15:
            r9 = r4
            r4 = r8 & 4
            if (r4 == 0) goto L1f
            androidx.core.transition.TransitionKt$addListener$3 r4 = androidx.core.transition.TransitionKt.AnonymousClass3.INSTANCE
            r5 = r4
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
        L1f:
            r0 = r5
            r4 = r8 & 8
            if (r4 == 0) goto L29
            androidx.core.transition.TransitionKt$addListener$4 r4 = androidx.core.transition.TransitionKt.AnonymousClass4.INSTANCE
            r6 = r4
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
        L29:
            r4 = r8 & 16
            if (r4 == 0) goto L32
            androidx.core.transition.TransitionKt$addListener$5 r4 = androidx.core.transition.TransitionKt.AnonymousClass5.INSTANCE
            r7 = r4
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
        L32:
            androidx.core.transition.TransitionKt$addListener$listener$1 r1 = new androidx.core.transition.TransitionKt$addListener$listener$1
            r4 = r1
            r5 = r3
            r8 = r0
            r4.<init>(r5, r6, r7, r8, r9)
            android.transition.Transition$TransitionListener r1 = (android.transition.Transition.TransitionListener) r1
            r2.addListener(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.transition.TransitionKt.addListener$default(android.transition.Transition, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, int, java.lang.Object):android.transition.Transition$TransitionListener");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final android.transition.Transition.TransitionListener addListener(android.transition.Transition r7, kotlin.jvm.functions.Function1<? super android.transition.Transition, kotlin.Unit> r8, kotlin.jvm.functions.Function1<? super android.transition.Transition, kotlin.Unit> r9, kotlin.jvm.functions.Function1<? super android.transition.Transition, kotlin.Unit> r10, kotlin.jvm.functions.Function1<? super android.transition.Transition, kotlin.Unit> r11, kotlin.jvm.functions.Function1<? super android.transition.Transition, kotlin.Unit> r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.transition.TransitionKt$addListener$listener$1 r6 = new androidx.core.transition.TransitionKt$addListener$listener$1
            r0 = r6
            r1 = r8
            r2 = r11
            r3 = r12
            r4 = r10
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            android.transition.Transition$TransitionListener r6 = (android.transition.Transition.TransitionListener) r6
            r7.addListener(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.transition.TransitionKt.addListener(android.transition.Transition, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):android.transition.Transition$TransitionListener");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final android.transition.Transition.TransitionListener doOnEnd(android.transition.Transition r1, kotlin.jvm.functions.Function1<? super android.transition.Transition, kotlin.Unit> r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.transition.TransitionKt$doOnEnd$$inlined$addListener$default$1 r0 = new androidx.core.transition.TransitionKt$doOnEnd$$inlined$addListener$default$1
            r0.<init>(r2)
            android.transition.Transition$TransitionListener r0 = (android.transition.Transition.TransitionListener) r0
            r1.addListener(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.transition.TransitionKt.doOnEnd(android.transition.Transition, kotlin.jvm.functions.Function1):android.transition.Transition$TransitionListener");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final android.transition.Transition.TransitionListener doOnStart(android.transition.Transition r1, kotlin.jvm.functions.Function1<? super android.transition.Transition, kotlin.Unit> r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.transition.TransitionKt$doOnStart$$inlined$addListener$default$1 r0 = new androidx.core.transition.TransitionKt$doOnStart$$inlined$addListener$default$1
            r0.<init>(r2)
            android.transition.Transition$TransitionListener r0 = (android.transition.Transition.TransitionListener) r0
            r1.addListener(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.transition.TransitionKt.doOnStart(android.transition.Transition, kotlin.jvm.functions.Function1):android.transition.Transition$TransitionListener");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final android.transition.Transition.TransitionListener doOnCancel(android.transition.Transition r1, kotlin.jvm.functions.Function1<? super android.transition.Transition, kotlin.Unit> r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.transition.TransitionKt$doOnCancel$$inlined$addListener$default$1 r0 = new androidx.core.transition.TransitionKt$doOnCancel$$inlined$addListener$default$1
            r0.<init>(r2)
            android.transition.Transition$TransitionListener r0 = (android.transition.Transition.TransitionListener) r0
            r1.addListener(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.transition.TransitionKt.doOnCancel(android.transition.Transition, kotlin.jvm.functions.Function1):android.transition.Transition$TransitionListener");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final android.transition.Transition.TransitionListener doOnResume(android.transition.Transition r1, kotlin.jvm.functions.Function1<? super android.transition.Transition, kotlin.Unit> r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.transition.TransitionKt$doOnResume$$inlined$addListener$default$1 r0 = new androidx.core.transition.TransitionKt$doOnResume$$inlined$addListener$default$1
            r0.<init>(r2)
            android.transition.Transition$TransitionListener r0 = (android.transition.Transition.TransitionListener) r0
            r1.addListener(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.transition.TransitionKt.doOnResume(android.transition.Transition, kotlin.jvm.functions.Function1):android.transition.Transition$TransitionListener");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final android.transition.Transition.TransitionListener doOnPause(android.transition.Transition r1, kotlin.jvm.functions.Function1<? super android.transition.Transition, kotlin.Unit> r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.transition.TransitionKt$doOnPause$$inlined$addListener$default$1 r0 = new androidx.core.transition.TransitionKt$doOnPause$$inlined$addListener$default$1
            r0.<init>(r2)
            android.transition.Transition$TransitionListener r0 = (android.transition.Transition.TransitionListener) r0
            r1.addListener(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.transition.TransitionKt.doOnPause(android.transition.Transition, kotlin.jvm.functions.Function1):android.transition.Transition$TransitionListener");
    }
}
