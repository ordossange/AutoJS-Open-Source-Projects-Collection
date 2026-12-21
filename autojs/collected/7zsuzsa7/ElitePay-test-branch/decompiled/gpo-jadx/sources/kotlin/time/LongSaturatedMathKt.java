package kotlin.time;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;

/* JADX INFO: compiled from: longSaturatedMath.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a*\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\"\u0010\n\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a\"\u0010\f\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\t\u001a\"\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\t\u001a\"\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\t\u001a\"\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\t\u001a\u0014\u0010\u0017\u001a\u00020\u0016*\u00020\u0000H\u0082\b¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, d2 = {"", "longNs", "Lkotlin/time/Duration;", TypedValues.TransitionType.S_DURATION, "durationNs", "checkInfiniteSumDefined-PjuGub4", "(JJJ)J", "checkInfiniteSumDefined", "saturatingAdd-pTJri5U", "(JJ)J", "saturatingAdd", "saturatingAddInHalves-pTJri5U", "saturatingAddInHalves", "valueNs", "originNs", "saturatingDiff", "value1Ns", "value2Ns", "saturatingFiniteDiff", "origin1Ns", "origin2Ns", "saturatingOriginsDiff", "", "isSaturated", "(J)Z", "kotlin-stdlib"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LongSaturatedMathKt {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final boolean isSaturated(long r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            long r2 = r2 - r0
            long r2 = r2 | r0
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto L14
            r2 = 1
            goto L15
        L14:
            r2 = 0
        L15:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.LongSaturatedMathKt.isSaturated(long):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: saturatingAdd-pTJri5U, reason: not valid java name */
    public static final long m1574saturatingAddpTJri5U(long r8, long r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r4 = kotlin.time.Duration.m1466getInWholeNanosecondsimpl(r10)
            r0 = 1
            long r2 = r8 - r0
            long r2 = r2 | r0
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 != 0) goto L1e
            r0 = r8
            r2 = r10
            long r8 = m1573checkInfiniteSumDefinedPjuGub4(r0, r2, r4)
            return r8
        L1e:
            long r2 = r4 - r0
            long r0 = r0 | r2
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 != 0) goto L2a
            long r8 = m1575saturatingAddInHalvespTJri5U(r8, r10)
            return r8
        L2a:
            long r10 = r8 + r4
            long r0 = r8 ^ r10
            long r2 = r4 ^ r10
            long r0 = r0 & r2
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L3e
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r8 >= 0) goto L3d
            r6 = -9223372036854775808
        L3d:
            return r6
        L3e:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.LongSaturatedMathKt.m1574saturatingAddpTJri5U(long, long):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: checkInfiniteSumDefined-PjuGub4, reason: not valid java name */
    private static final long m1573checkInfiniteSumDefinedPjuGub4(long r1, long r3, long r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r3 = kotlin.time.Duration.m1478isInfiniteimpl(r3)
            if (r3 == 0) goto L1c
            long r3 = r1 ^ r5
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 < 0) goto L14
            goto L1c
        L14:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Summing infinities of different signs"
            r1.<init>(r2)
            throw r1
        L1c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.LongSaturatedMathKt.m1573checkInfiniteSumDefinedPjuGub4(long, long, long):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: saturatingAddInHalves-pTJri5U, reason: not valid java name */
    private static final long m1575saturatingAddInHalvespTJri5U(long r6, long r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2
            long r0 = kotlin.time.Duration.m1449divUwyO8pc(r8, r0)
            long r2 = kotlin.time.Duration.m1466getInWholeNanosecondsimpl(r0)
            r4 = 1
            long r2 = r2 - r4
            long r2 = r2 | r4
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L25
            double r6 = (double) r6
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.NANOSECONDS
            double r8 = kotlin.time.Duration.m1489toDoubleimpl(r8, r0)
            double r6 = r6 + r8
            long r6 = (long) r6
            return r6
        L25:
            long r6 = m1574saturatingAddpTJri5U(r6, r0)
            long r8 = kotlin.time.Duration.m1481minusLRDsOJo(r8, r0)
            long r6 = m1574saturatingAddpTJri5U(r6, r8)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.LongSaturatedMathKt.m1575saturatingAddInHalvespTJri5U(long, long):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final long saturatingDiff(long r4, long r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            long r2 = r6 - r0
            long r0 = r0 | r2
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L1e
            kotlin.time.DurationUnit r4 = kotlin.time.DurationUnit.DAYS
            long r4 = kotlin.time.DurationKt.toDuration(r6, r4)
            long r4 = kotlin.time.Duration.m1498unaryMinusUwyO8pc(r4)
            return r4
        L1e:
            long r4 = saturatingFiniteDiff(r4, r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.LongSaturatedMathKt.saturatingDiff(long, long):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final long saturatingOriginsDiff(long r6, long r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            long r2 = r8 - r0
            long r2 = r2 | r0
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L29
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 != 0) goto L1e
            kotlin.time.Duration$Companion r6 = kotlin.time.Duration.INSTANCE
            long r6 = r6.m1548getZEROUwyO8pc()
            return r6
        L1e:
            kotlin.time.DurationUnit r6 = kotlin.time.DurationUnit.DAYS
            long r6 = kotlin.time.DurationKt.toDuration(r8, r6)
            long r6 = kotlin.time.Duration.m1498unaryMinusUwyO8pc(r6)
            return r6
        L29:
            long r2 = r6 - r0
            long r0 = r0 | r2
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L37
            kotlin.time.DurationUnit r8 = kotlin.time.DurationUnit.DAYS
            long r6 = kotlin.time.DurationKt.toDuration(r6, r8)
            return r6
        L37:
            long r6 = saturatingFiniteDiff(r6, r8)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.LongSaturatedMathKt.saturatingOriginsDiff(long, long):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final long saturatingFiniteDiff(long r6, long r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r6 - r8
            long r2 = r0 ^ r6
            long r4 = r0 ^ r8
            long r4 = ~r4
            long r2 = r2 & r4
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto L34
            r0 = 1000000(0xf4240, float:1.401298E-39)
            long r0 = (long) r0
            long r2 = r6 / r0
            long r4 = r8 / r0
            long r2 = r2 - r4
            long r6 = r6 % r0
            long r8 = r8 % r0
            long r6 = r6 - r8
            kotlin.time.Duration$Companion r8 = kotlin.time.Duration.INSTANCE
            kotlin.time.DurationUnit r8 = kotlin.time.DurationUnit.MILLISECONDS
            long r8 = kotlin.time.DurationKt.toDuration(r2, r8)
            kotlin.time.Duration$Companion r0 = kotlin.time.Duration.INSTANCE
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.NANOSECONDS
            long r6 = kotlin.time.DurationKt.toDuration(r6, r0)
            long r6 = kotlin.time.Duration.m1482plusLRDsOJo(r8, r6)
            return r6
        L34:
            kotlin.time.Duration$Companion r6 = kotlin.time.Duration.INSTANCE
            kotlin.time.DurationUnit r6 = kotlin.time.DurationUnit.NANOSECONDS
            long r6 = kotlin.time.DurationKt.toDuration(r0, r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.LongSaturatedMathKt.saturatingFiniteDiff(long, long):long");
    }
}
