package kotlin.concurrent;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Timer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u001aT\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0019\b\u0004\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0087\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001aV\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0019\b\u0004\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0087\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u0011\u001a!\u0010\u0012\u001a\u00020\r2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001aT\u0010\u0012\u001a\u00020\r2\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0019\b\u0004\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u000f\u001aV\u0010\u0012\u001a\u00020\r2\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0019\b\u0004\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0011\u001a.\u0010\u0014\u001a\u00020\t2\u0019\b\u0004\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a:\u0010\u0017\u001a\u00020\t*\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00042\u0019\b\u0004\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001aB\u0010\u0017\u001a\u00020\t*\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0019\b\u0004\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0019\u001a:\u0010\u0017\u001a\u00020\t*\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00062\u0019\b\u0004\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u001b\u001aB\u0010\u0017\u001a\u00020\t*\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0019\b\u0004\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u001c\u001aB\u0010\u001d\u001a\u00020\t*\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0019\b\u0004\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0087\bø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u0019\u001aB\u0010\u001d\u001a\u00020\t*\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0019\b\u0004\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0087\bø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001c\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001e"}, d2 = {"", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "daemon", "Ljava/util/Date;", "startAt", "", TypedValues.CycleType.S_WAVE_PERIOD, "Lkotlin/Function1;", "Ljava/util/TimerTask;", "", "Lkotlin/ExtensionFunctionType;", "action", "Ljava/util/Timer;", "fixedRateTimer", "(Ljava/lang/String;ZLjava/util/Date;JLkotlin/jvm/functions/Function1;)Ljava/util/Timer;", "initialDelay", "(Ljava/lang/String;ZJJLkotlin/jvm/functions/Function1;)Ljava/util/Timer;", "timer", "(Ljava/lang/String;Z)Ljava/util/Timer;", "timerTask", "(Lkotlin/jvm/functions/Function1;)Ljava/util/TimerTask;", "time", "schedule", "(Ljava/util/Timer;Ljava/util/Date;Lkotlin/jvm/functions/Function1;)Ljava/util/TimerTask;", "(Ljava/util/Timer;Ljava/util/Date;JLkotlin/jvm/functions/Function1;)Ljava/util/TimerTask;", "delay", "(Ljava/util/Timer;JLkotlin/jvm/functions/Function1;)Ljava/util/TimerTask;", "(Ljava/util/Timer;JJLkotlin/jvm/functions/Function1;)Ljava/util/TimerTask;", "scheduleAtFixedRate", "kotlin-stdlib"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TimersKt {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final java.util.TimerTask schedule(java.util.Timer r1, long r2, kotlin.jvm.functions.Function1<? super java.util.TimerTask, kotlin.Unit> r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            kotlin.concurrent.TimersKt$timerTask$1 r0 = new kotlin.concurrent.TimersKt$timerTask$1
            r0.<init>(r4)
            java.util.TimerTask r0 = (java.util.TimerTask) r0
            r1.schedule(r0, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.concurrent.TimersKt.schedule(java.util.Timer, long, kotlin.jvm.functions.Function1):java.util.TimerTask");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final java.util.TimerTask schedule(java.util.Timer r1, java.util.Date r2, kotlin.jvm.functions.Function1<? super java.util.TimerTask, kotlin.Unit> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "time"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            kotlin.concurrent.TimersKt$timerTask$1 r0 = new kotlin.concurrent.TimersKt$timerTask$1
            r0.<init>(r3)
            java.util.TimerTask r0 = (java.util.TimerTask) r0
            r1.schedule(r0, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.concurrent.TimersKt.schedule(java.util.Timer, java.util.Date, kotlin.jvm.functions.Function1):java.util.TimerTask");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final java.util.TimerTask schedule(java.util.Timer r7, long r8, long r10, kotlin.jvm.functions.Function1<? super java.util.TimerTask, kotlin.Unit> r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            kotlin.concurrent.TimersKt$timerTask$1 r0 = new kotlin.concurrent.TimersKt$timerTask$1
            r0.<init>(r12)
            java.util.TimerTask r0 = (java.util.TimerTask) r0
            r1 = r7
            r2 = r0
            r3 = r8
            r5 = r10
            r1.schedule(r2, r3, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.concurrent.TimersKt.schedule(java.util.Timer, long, long, kotlin.jvm.functions.Function1):java.util.TimerTask");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final java.util.TimerTask schedule(java.util.Timer r1, java.util.Date r2, long r3, kotlin.jvm.functions.Function1<? super java.util.TimerTask, kotlin.Unit> r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "time"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            kotlin.concurrent.TimersKt$timerTask$1 r0 = new kotlin.concurrent.TimersKt$timerTask$1
            r0.<init>(r5)
            java.util.TimerTask r0 = (java.util.TimerTask) r0
            r1.schedule(r0, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.concurrent.TimersKt.schedule(java.util.Timer, java.util.Date, long, kotlin.jvm.functions.Function1):java.util.TimerTask");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final java.util.TimerTask scheduleAtFixedRate(java.util.Timer r7, long r8, long r10, kotlin.jvm.functions.Function1<? super java.util.TimerTask, kotlin.Unit> r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            kotlin.concurrent.TimersKt$timerTask$1 r0 = new kotlin.concurrent.TimersKt$timerTask$1
            r0.<init>(r12)
            java.util.TimerTask r0 = (java.util.TimerTask) r0
            r1 = r7
            r2 = r0
            r3 = r8
            r5 = r10
            r1.scheduleAtFixedRate(r2, r3, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.concurrent.TimersKt.scheduleAtFixedRate(java.util.Timer, long, long, kotlin.jvm.functions.Function1):java.util.TimerTask");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final java.util.TimerTask scheduleAtFixedRate(java.util.Timer r1, java.util.Date r2, long r3, kotlin.jvm.functions.Function1<? super java.util.TimerTask, kotlin.Unit> r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "time"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            kotlin.concurrent.TimersKt$timerTask$1 r0 = new kotlin.concurrent.TimersKt$timerTask$1
            r0.<init>(r5)
            java.util.TimerTask r0 = (java.util.TimerTask) r0
            r1.scheduleAtFixedRate(r0, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.concurrent.TimersKt.scheduleAtFixedRate(java.util.Timer, java.util.Date, long, kotlin.jvm.functions.Function1):java.util.TimerTask");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final java.util.Timer timer(java.lang.String r1, boolean r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 != 0) goto Ld
            java.util.Timer r1 = new java.util.Timer
            r1.<init>(r2)
            goto L13
        Ld:
            java.util.Timer r0 = new java.util.Timer
            r0.<init>(r1, r2)
            r1 = r0
        L13:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.concurrent.TimersKt.timer(java.lang.String, boolean):java.util.Timer");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.Timer timer$default(java.lang.String r6, boolean r7, long r8, long r10, kotlin.jvm.functions.Function1 r12, int r13, java.lang.Object r14) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r14 = r13 & 1
            if (r14 == 0) goto La
            r6 = 0
        La:
            r14 = r13 & 2
            if (r14 == 0) goto Lf
            r7 = 0
        Lf:
            r13 = r13 & 4
            if (r13 == 0) goto L15
            r8 = 0
        L15:
            r2 = r8
            java.lang.String r8 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r8)
            java.util.Timer r6 = timer(r6, r7)
            kotlin.concurrent.TimersKt$timerTask$1 r7 = new kotlin.concurrent.TimersKt$timerTask$1
            r7.<init>(r12)
            r1 = r7
            java.util.TimerTask r1 = (java.util.TimerTask) r1
            r0 = r6
            r4 = r10
            r0.schedule(r1, r2, r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.concurrent.TimersKt.timer$default(java.lang.String, boolean, long, long, kotlin.jvm.functions.Function1, int, java.lang.Object):java.util.Timer");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final java.util.Timer timer(java.lang.String r7, boolean r8, long r9, long r11, kotlin.jvm.functions.Function1<? super java.util.TimerTask, kotlin.Unit> r13) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.util.Timer r7 = timer(r7, r8)
            kotlin.concurrent.TimersKt$timerTask$1 r8 = new kotlin.concurrent.TimersKt$timerTask$1
            r8.<init>(r13)
            r2 = r8
            java.util.TimerTask r2 = (java.util.TimerTask) r2
            r1 = r7
            r3 = r9
            r5 = r11
            r1.schedule(r2, r3, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.concurrent.TimersKt.timer(java.lang.String, boolean, long, long, kotlin.jvm.functions.Function1):java.util.Timer");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.Timer timer$default(java.lang.String r1, boolean r2, java.util.Date r3, long r4, kotlin.jvm.functions.Function1 r6, int r7, java.lang.Object r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r8 = r7 & 1
            if (r8 == 0) goto La
            r1 = 0
        La:
            r7 = r7 & 2
            if (r7 == 0) goto Lf
            r2 = 0
        Lf:
            java.lang.String r7 = "startAt"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r7)
            java.lang.String r7 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r7)
            java.util.Timer r1 = timer(r1, r2)
            kotlin.concurrent.TimersKt$timerTask$1 r2 = new kotlin.concurrent.TimersKt$timerTask$1
            r2.<init>(r6)
            java.util.TimerTask r2 = (java.util.TimerTask) r2
            r1.schedule(r2, r3, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.concurrent.TimersKt.timer$default(java.lang.String, boolean, java.util.Date, long, kotlin.jvm.functions.Function1, int, java.lang.Object):java.util.Timer");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final java.util.Timer timer(java.lang.String r1, boolean r2, java.util.Date r3, long r4, kotlin.jvm.functions.Function1<? super java.util.TimerTask, kotlin.Unit> r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "startAt"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.Timer r1 = timer(r1, r2)
            kotlin.concurrent.TimersKt$timerTask$1 r2 = new kotlin.concurrent.TimersKt$timerTask$1
            r2.<init>(r6)
            java.util.TimerTask r2 = (java.util.TimerTask) r2
            r1.schedule(r2, r3, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.concurrent.TimersKt.timer(java.lang.String, boolean, java.util.Date, long, kotlin.jvm.functions.Function1):java.util.Timer");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.Timer fixedRateTimer$default(java.lang.String r6, boolean r7, long r8, long r10, kotlin.jvm.functions.Function1 r12, int r13, java.lang.Object r14) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r14 = r13 & 1
            if (r14 == 0) goto La
            r6 = 0
        La:
            r14 = r13 & 2
            if (r14 == 0) goto Lf
            r7 = 0
        Lf:
            r13 = r13 & 4
            if (r13 == 0) goto L15
            r8 = 0
        L15:
            r2 = r8
            java.lang.String r8 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r8)
            java.util.Timer r6 = timer(r6, r7)
            kotlin.concurrent.TimersKt$timerTask$1 r7 = new kotlin.concurrent.TimersKt$timerTask$1
            r7.<init>(r12)
            r1 = r7
            java.util.TimerTask r1 = (java.util.TimerTask) r1
            r0 = r6
            r4 = r10
            r0.scheduleAtFixedRate(r1, r2, r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.concurrent.TimersKt.fixedRateTimer$default(java.lang.String, boolean, long, long, kotlin.jvm.functions.Function1, int, java.lang.Object):java.util.Timer");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final java.util.Timer fixedRateTimer(java.lang.String r7, boolean r8, long r9, long r11, kotlin.jvm.functions.Function1<? super java.util.TimerTask, kotlin.Unit> r13) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.util.Timer r7 = timer(r7, r8)
            kotlin.concurrent.TimersKt$timerTask$1 r8 = new kotlin.concurrent.TimersKt$timerTask$1
            r8.<init>(r13)
            r2 = r8
            java.util.TimerTask r2 = (java.util.TimerTask) r2
            r1 = r7
            r3 = r9
            r5 = r11
            r1.scheduleAtFixedRate(r2, r3, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.concurrent.TimersKt.fixedRateTimer(java.lang.String, boolean, long, long, kotlin.jvm.functions.Function1):java.util.Timer");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.Timer fixedRateTimer$default(java.lang.String r1, boolean r2, java.util.Date r3, long r4, kotlin.jvm.functions.Function1 r6, int r7, java.lang.Object r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r8 = r7 & 1
            if (r8 == 0) goto La
            r1 = 0
        La:
            r7 = r7 & 2
            if (r7 == 0) goto Lf
            r2 = 0
        Lf:
            java.lang.String r7 = "startAt"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r7)
            java.lang.String r7 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r7)
            java.util.Timer r1 = timer(r1, r2)
            kotlin.concurrent.TimersKt$timerTask$1 r2 = new kotlin.concurrent.TimersKt$timerTask$1
            r2.<init>(r6)
            java.util.TimerTask r2 = (java.util.TimerTask) r2
            r1.scheduleAtFixedRate(r2, r3, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.concurrent.TimersKt.fixedRateTimer$default(java.lang.String, boolean, java.util.Date, long, kotlin.jvm.functions.Function1, int, java.lang.Object):java.util.Timer");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final java.util.Timer fixedRateTimer(java.lang.String r1, boolean r2, java.util.Date r3, long r4, kotlin.jvm.functions.Function1<? super java.util.TimerTask, kotlin.Unit> r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "startAt"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.Timer r1 = timer(r1, r2)
            kotlin.concurrent.TimersKt$timerTask$1 r2 = new kotlin.concurrent.TimersKt$timerTask$1
            r2.<init>(r6)
            java.util.TimerTask r2 = (java.util.TimerTask) r2
            r1.scheduleAtFixedRate(r2, r3, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.concurrent.TimersKt.fixedRateTimer(java.lang.String, boolean, java.util.Date, long, kotlin.jvm.functions.Function1):java.util.Timer");
    }

    /* JADX INFO: renamed from: kotlin.concurrent.TimersKt$timerTask$1, reason: invalid class name */
    /* JADX INFO: compiled from: Timer.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"kotlin/concurrent/TimersKt$timerTask$1", "Ljava/util/TimerTask;", "", "run", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 8, 0}, xi = 176)
    public static final class AnonymousClass1 extends TimerTask {
        final /* synthetic */ Function1<TimerTask, Unit> $action;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public AnonymousClass1(kotlin.jvm.functions.Function1<? super java.util.TimerTask, kotlin.Unit> r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.$action = r2
                r1.<init>()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.concurrent.TimersKt.AnonymousClass1.<init>(kotlin.jvm.functions.Function1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                kotlin.jvm.functions.Function1<java.util.TimerTask, kotlin.Unit> r0 = r1.$action
                r0.invoke(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.concurrent.TimersKt.AnonymousClass1.run():void");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final java.util.TimerTask timerTask(kotlin.jvm.functions.Function1<? super java.util.TimerTask, kotlin.Unit> r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            kotlin.concurrent.TimersKt$timerTask$1 r0 = new kotlin.concurrent.TimersKt$timerTask$1
            r0.<init>(r1)
            java.util.TimerTask r0 = (java.util.TimerTask) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.concurrent.TimersKt.timerTask(kotlin.jvm.functions.Function1):java.util.TimerTask");
    }
}
