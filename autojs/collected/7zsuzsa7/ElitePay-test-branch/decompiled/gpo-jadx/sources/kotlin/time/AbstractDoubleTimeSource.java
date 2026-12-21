package kotlin.time;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.time.TimeSource;

/* JADX INFO: compiled from: TimeSources.kt */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Using AbstractDoubleTimeSource is no longer recommended, use AbstractLongTimeSource instead.")
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH$¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lkotlin/time/AbstractDoubleTimeSource;", "Lkotlin/time/TimeSource$WithComparableMarks;", "Lkotlin/time/DurationUnit;", "unit", "<init>", "(Lkotlin/time/DurationUnit;)V", "Lkotlin/time/ComparableTimeMark;", "markNow", "()Lkotlin/time/ComparableTimeMark;", "", "read", "()D", "Lkotlin/time/DurationUnit;", "getUnit", "()Lkotlin/time/DurationUnit;", "DoubleTimeMark", "kotlin-stdlib"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class AbstractDoubleTimeSource implements TimeSource.WithComparableMarks {
    private final DurationUnit unit;

    protected abstract double read();

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AbstractDoubleTimeSource(kotlin.time.DurationUnit r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "unit"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1.<init>()
            r1.unit = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractDoubleTimeSource.<init>(kotlin.time.DurationUnit):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // kotlin.time.TimeSource
    public /* bridge */ /* synthetic */ kotlin.time.TimeMark markNow() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlin.time.ComparableTimeMark r0 = r1.markNow()
            kotlin.time.TimeMark r0 = (kotlin.time.TimeMark) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractDoubleTimeSource.markNow():kotlin.time.TimeMark");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final kotlin.time.DurationUnit getUnit() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlin.time.DurationUnit r0 = r1.unit
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractDoubleTimeSource.getUnit():kotlin.time.DurationUnit");
    }

    /* JADX INFO: compiled from: TimeSources.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\"\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u0006H\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001e\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0001H\u0096\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0006H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!\u0082\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006\""}, d2 = {"Lkotlin/time/AbstractDoubleTimeSource$DoubleTimeMark;", "Lkotlin/time/ComparableTimeMark;", "", "startedAt", "Lkotlin/time/AbstractDoubleTimeSource;", "timeSource", "Lkotlin/time/Duration;", TypedValues.CycleType.S_WAVE_OFFSET, "<init>", "(DLkotlin/time/AbstractDoubleTimeSource;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "elapsedNow-UwyO8pc", "()J", "elapsedNow", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "minus-UwyO8pc", "(Lkotlin/time/ComparableTimeMark;)J", "minus", TypedValues.TransitionType.S_DURATION, "plus-LRDsOJo", "(J)Lkotlin/time/ComparableTimeMark;", "plus", "", "toString", "()Ljava/lang/String;", "J", "D", "Lkotlin/time/AbstractDoubleTimeSource;", "kotlin-stdlib"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class DoubleTimeMark implements ComparableTimeMark {
        private final long offset;
        private final double startedAt;
        private final AbstractDoubleTimeSource timeSource;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public /* synthetic */ DoubleTimeMark(double r2, kotlin.time.AbstractDoubleTimeSource r4, long r5, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r4, r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractDoubleTimeSource.DoubleTimeMark.<init>(double, kotlin.time.AbstractDoubleTimeSource, long, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private DoubleTimeMark(double r2, kotlin.time.AbstractDoubleTimeSource r4, long r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = "timeSource"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                r1.<init>()
                r1.startedAt = r2
                r1.timeSource = r4
                r1.offset = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractDoubleTimeSource.DoubleTimeMark.<init>(double, kotlin.time.AbstractDoubleTimeSource, long):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(kotlin.time.ComparableTimeMark r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                kotlin.time.ComparableTimeMark r2 = (kotlin.time.ComparableTimeMark) r2
                int r2 = r1.compareTo2(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractDoubleTimeSource.DoubleTimeMark.compareTo(java.lang.Object):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // kotlin.time.ComparableTimeMark
        /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
        public int compareTo2(kotlin.time.ComparableTimeMark r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r2 = kotlin.time.ComparableTimeMark.DefaultImpls.compareTo(r1, r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractDoubleTimeSource.DoubleTimeMark.compareTo2(kotlin.time.ComparableTimeMark):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // kotlin.time.TimeMark
        public boolean hasNotPassedNow() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = kotlin.time.ComparableTimeMark.DefaultImpls.hasNotPassedNow(r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractDoubleTimeSource.DoubleTimeMark.hasNotPassedNow():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // kotlin.time.TimeMark
        public boolean hasPassedNow() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = kotlin.time.ComparableTimeMark.DefaultImpls.hasPassedNow(r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractDoubleTimeSource.DoubleTimeMark.hasPassedNow():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
        /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name */
        public kotlin.time.ComparableTimeMark mo1436minusLRDsOJo(long r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                kotlin.time.ComparableTimeMark r2 = kotlin.time.ComparableTimeMark.DefaultImpls.m1441minusLRDsOJo(r1, r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractDoubleTimeSource.DoubleTimeMark.mo1436minusLRDsOJo(long):kotlin.time.ComparableTimeMark");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // kotlin.time.TimeMark
        /* JADX INFO: renamed from: minus-LRDsOJo */
        public /* bridge */ /* synthetic */ kotlin.time.TimeMark mo1436minusLRDsOJo(long r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                kotlin.time.ComparableTimeMark r2 = r1.mo1436minusLRDsOJo(r2)
                kotlin.time.TimeMark r2 = (kotlin.time.TimeMark) r2
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractDoubleTimeSource.DoubleTimeMark.mo1436minusLRDsOJo(long):kotlin.time.TimeMark");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // kotlin.time.TimeMark
        /* JADX INFO: renamed from: plus-LRDsOJo */
        public /* bridge */ /* synthetic */ kotlin.time.TimeMark mo1438plusLRDsOJo(long r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                kotlin.time.ComparableTimeMark r2 = r1.mo1438plusLRDsOJo(r2)
                kotlin.time.TimeMark r2 = (kotlin.time.TimeMark) r2
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractDoubleTimeSource.DoubleTimeMark.mo1438plusLRDsOJo(long):kotlin.time.TimeMark");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // kotlin.time.TimeMark
        /* JADX INFO: renamed from: elapsedNow-UwyO8pc, reason: not valid java name */
        public long mo1435elapsedNowUwyO8pc() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                kotlin.time.AbstractDoubleTimeSource r0 = r4.timeSource
                double r0 = r0.read()
                double r2 = r4.startedAt
                double r0 = r0 - r2
                kotlin.time.AbstractDoubleTimeSource r2 = r4.timeSource
                kotlin.time.DurationUnit r2 = r2.getUnit()
                long r0 = kotlin.time.DurationKt.toDuration(r0, r2)
                long r2 = r4.offset
                long r0 = kotlin.time.Duration.m1481minusLRDsOJo(r0, r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractDoubleTimeSource.DoubleTimeMark.mo1435elapsedNowUwyO8pc():long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
        /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
        public kotlin.time.ComparableTimeMark mo1438plusLRDsOJo(long r9) {
            /*
                r8 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                kotlin.time.AbstractDoubleTimeSource$DoubleTimeMark r7 = new kotlin.time.AbstractDoubleTimeSource$DoubleTimeMark
                double r1 = r8.startedAt
                kotlin.time.AbstractDoubleTimeSource r3 = r8.timeSource
                long r4 = r8.offset
                long r4 = kotlin.time.Duration.m1482plusLRDsOJo(r4, r9)
                r6 = 0
                r0 = r7
                r0.<init>(r1, r3, r4, r6)
                kotlin.time.ComparableTimeMark r7 = (kotlin.time.ComparableTimeMark) r7
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractDoubleTimeSource.DoubleTimeMark.mo1438plusLRDsOJo(long):kotlin.time.ComparableTimeMark");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // kotlin.time.ComparableTimeMark
        /* JADX INFO: renamed from: minus-UwyO8pc, reason: not valid java name */
        public long mo1437minusUwyO8pc(kotlin.time.ComparableTimeMark r7) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = "other"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                boolean r0 = r7 instanceof kotlin.time.AbstractDoubleTimeSource.DoubleTimeMark
                if (r0 == 0) goto L61
                kotlin.time.AbstractDoubleTimeSource r0 = r6.timeSource
                r1 = r7
                kotlin.time.AbstractDoubleTimeSource$DoubleTimeMark r1 = (kotlin.time.AbstractDoubleTimeSource.DoubleTimeMark) r1
                kotlin.time.AbstractDoubleTimeSource r2 = r1.timeSource
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
                if (r0 == 0) goto L61
                long r2 = r6.offset
                long r4 = r1.offset
                boolean r7 = kotlin.time.Duration.m1451equalsimpl0(r2, r4)
                if (r7 == 0) goto L34
                long r2 = r6.offset
                boolean r7 = kotlin.time.Duration.m1478isInfiniteimpl(r2)
                if (r7 == 0) goto L34
                kotlin.time.Duration$Companion r7 = kotlin.time.Duration.INSTANCE
                long r0 = r7.m1548getZEROUwyO8pc()
                return r0
            L34:
                long r2 = r6.offset
                long r4 = r1.offset
                long r2 = kotlin.time.Duration.m1481minusLRDsOJo(r2, r4)
                double r4 = r6.startedAt
                double r0 = r1.startedAt
                double r4 = r4 - r0
                kotlin.time.AbstractDoubleTimeSource r7 = r6.timeSource
                kotlin.time.DurationUnit r7 = r7.getUnit()
                long r0 = kotlin.time.DurationKt.toDuration(r4, r7)
                long r4 = kotlin.time.Duration.m1498unaryMinusUwyO8pc(r2)
                boolean r7 = kotlin.time.Duration.m1451equalsimpl0(r0, r4)
                if (r7 == 0) goto L5c
                kotlin.time.Duration$Companion r7 = kotlin.time.Duration.INSTANCE
                long r0 = r7.m1548getZEROUwyO8pc()
                goto L60
            L5c:
                long r0 = kotlin.time.Duration.m1482plusLRDsOJo(r0, r2)
            L60:
                return r0
            L61:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Subtracting or comparing time marks from different time sources is not possible: "
                r1.<init>(r2)
                java.lang.StringBuilder r1 = r1.append(r6)
                java.lang.String r2 = " and "
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.StringBuilder r7 = r1.append(r7)
                java.lang.String r7 = r7.toString()
                r0.<init>(r7)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractDoubleTimeSource.DoubleTimeMark.mo1437minusUwyO8pc(kotlin.time.ComparableTimeMark):long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // kotlin.time.ComparableTimeMark
        public boolean equals(java.lang.Object r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r5 instanceof kotlin.time.AbstractDoubleTimeSource.DoubleTimeMark
                if (r0 == 0) goto L2a
                kotlin.time.AbstractDoubleTimeSource r0 = r4.timeSource
                r1 = r5
                kotlin.time.AbstractDoubleTimeSource$DoubleTimeMark r1 = (kotlin.time.AbstractDoubleTimeSource.DoubleTimeMark) r1
                kotlin.time.AbstractDoubleTimeSource r1 = r1.timeSource
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                if (r0 == 0) goto L2a
                kotlin.time.ComparableTimeMark r5 = (kotlin.time.ComparableTimeMark) r5
                long r0 = r4.mo1437minusUwyO8pc(r5)
                kotlin.time.Duration$Companion r5 = kotlin.time.Duration.INSTANCE
                long r2 = r5.m1548getZEROUwyO8pc()
                boolean r5 = kotlin.time.Duration.m1451equalsimpl0(r0, r2)
                if (r5 == 0) goto L2a
                r5 = 1
                goto L2b
            L2a:
                r5 = 0
            L2b:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractDoubleTimeSource.DoubleTimeMark.equals(java.lang.Object):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // kotlin.time.ComparableTimeMark
        public int hashCode() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                double r0 = r4.startedAt
                kotlin.time.AbstractDoubleTimeSource r2 = r4.timeSource
                kotlin.time.DurationUnit r2 = r2.getUnit()
                long r0 = kotlin.time.DurationKt.toDuration(r0, r2)
                long r2 = r4.offset
                long r0 = kotlin.time.Duration.m1482plusLRDsOJo(r0, r2)
                int r0 = kotlin.time.Duration.m1474hashCodeimpl(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractDoubleTimeSource.DoubleTimeMark.hashCode():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.String toString() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "DoubleTimeMark("
                r0.<init>(r1)
                double r1 = r3.startedAt
                java.lang.StringBuilder r0 = r0.append(r1)
                kotlin.time.AbstractDoubleTimeSource r1 = r3.timeSource
                kotlin.time.DurationUnit r1 = r1.getUnit()
                java.lang.String r1 = kotlin.time.DurationUnitKt.shortName(r1)
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = " + "
                java.lang.StringBuilder r0 = r0.append(r1)
                long r1 = r3.offset
                java.lang.String r1 = kotlin.time.Duration.m1495toStringimpl(r1)
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", "
                java.lang.StringBuilder r0 = r0.append(r1)
                kotlin.time.AbstractDoubleTimeSource r1 = r3.timeSource
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractDoubleTimeSource.DoubleTimeMark.toString():java.lang.String");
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
    @Override // kotlin.time.TimeSource.WithComparableMarks, kotlin.time.TimeSource
    public kotlin.time.ComparableTimeMark markNow() {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlin.time.AbstractDoubleTimeSource$DoubleTimeMark r7 = new kotlin.time.AbstractDoubleTimeSource$DoubleTimeMark
            double r1 = r8.read()
            kotlin.time.Duration$Companion r0 = kotlin.time.Duration.INSTANCE
            long r4 = r0.m1548getZEROUwyO8pc()
            r6 = 0
            r0 = r7
            r3 = r8
            r0.<init>(r1, r3, r4, r6)
            kotlin.time.ComparableTimeMark r7 = (kotlin.time.ComparableTimeMark) r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractDoubleTimeSource.markNow():kotlin.time.ComparableTimeMark");
    }
}
