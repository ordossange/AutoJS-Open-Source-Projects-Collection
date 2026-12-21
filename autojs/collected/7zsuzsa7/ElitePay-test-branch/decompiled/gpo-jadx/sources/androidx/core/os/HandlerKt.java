package androidx.core.os;

import kotlin.Metadata;
import mx_com.mixpanel.android.mpmetrics.MPDbAdapter;

/* JADX INFO: compiled from: Handler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a8\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0004\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0086\b¢\u0006\u0004\b\t\u0010\n\u001a8\u0010\f\u001a\u00020\b*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0004\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0086\b¢\u0006\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Landroid/os/Handler;", "", "uptimeMillis", "", MPDbAdapter.KEY_TOKEN, "Lkotlin/Function0;", "", "action", "Ljava/lang/Runnable;", "postAtTime", "(Landroid/os/Handler;JLjava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Runnable;", "delayInMillis", "postDelayed", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HandlerKt {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final java.lang.Runnable postDelayed(android.os.Handler r1, long r2, java.lang.Object r4, kotlin.jvm.functions.Function0<kotlin.Unit> r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.os.HandlerKt$postDelayed$runnable$1 r0 = new androidx.core.os.HandlerKt$postDelayed$runnable$1
            r0.<init>(r5)
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            if (r4 != 0) goto L12
            r1.postDelayed(r0, r2)
            goto L15
        L12:
            androidx.core.os.HandlerCompat.postDelayed(r1, r0, r4, r2)
        L15:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.HandlerKt.postDelayed(android.os.Handler, long, java.lang.Object, kotlin.jvm.functions.Function0):java.lang.Runnable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static /* synthetic */ java.lang.Runnable postDelayed$default(android.os.Handler r1, long r2, java.lang.Object r4, kotlin.jvm.functions.Function0 r5, int r6, java.lang.Object r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r6 = r6 & 2
            if (r6 == 0) goto La
            r4 = 0
        La:
            androidx.core.os.HandlerKt$postDelayed$runnable$1 r6 = new androidx.core.os.HandlerKt$postDelayed$runnable$1
            r6.<init>(r5)
            java.lang.Runnable r6 = (java.lang.Runnable) r6
            if (r4 != 0) goto L17
            r1.postDelayed(r6, r2)
            goto L1a
        L17:
            androidx.core.os.HandlerCompat.postDelayed(r1, r6, r4, r2)
        L1a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.HandlerKt.postDelayed$default(android.os.Handler, long, java.lang.Object, kotlin.jvm.functions.Function0, int, java.lang.Object):java.lang.Runnable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final java.lang.Runnable postAtTime(android.os.Handler r1, long r2, java.lang.Object r4, kotlin.jvm.functions.Function0<kotlin.Unit> r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.os.HandlerKt$postAtTime$runnable$1 r0 = new androidx.core.os.HandlerKt$postAtTime$runnable$1
            r0.<init>(r5)
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r1.postAtTime(r0, r4, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.HandlerKt.postAtTime(android.os.Handler, long, java.lang.Object, kotlin.jvm.functions.Function0):java.lang.Runnable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static /* synthetic */ java.lang.Runnable postAtTime$default(android.os.Handler r1, long r2, java.lang.Object r4, kotlin.jvm.functions.Function0 r5, int r6, java.lang.Object r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r6 = r6 & 2
            if (r6 == 0) goto La
            r4 = 0
        La:
            androidx.core.os.HandlerKt$postAtTime$runnable$1 r6 = new androidx.core.os.HandlerKt$postAtTime$runnable$1
            r6.<init>(r5)
            java.lang.Runnable r6 = (java.lang.Runnable) r6
            r1.postAtTime(r6, r4, r2)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.HandlerKt.postAtTime$default(android.os.Handler, long, java.lang.Object, kotlin.jvm.functions.Function0, int, java.lang.Object):java.lang.Runnable");
    }
}
