package kotlin.time;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.time.TimeSource;

/* JADX INFO: compiled from: TimeSources.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH$¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lkotlin/time/AbstractLongTimeSource;", "Lkotlin/time/TimeSource$WithComparableMarks;", "Lkotlin/time/DurationUnit;", "unit", "<init>", "(Lkotlin/time/DurationUnit;)V", "Lkotlin/time/ComparableTimeMark;", "markNow", "()Lkotlin/time/ComparableTimeMark;", "", "read", "()J", "Lkotlin/time/DurationUnit;", "getUnit", "()Lkotlin/time/DurationUnit;", "LongTimeMark", "kotlin-stdlib"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class AbstractLongTimeSource implements TimeSource.WithComparableMarks {
    private final DurationUnit unit;

    protected abstract long read();

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AbstractLongTimeSource(kotlin.time.DurationUnit r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractLongTimeSource.<init>(kotlin.time.DurationUnit):void");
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
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractLongTimeSource.markNow():kotlin.time.TimeMark");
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
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractLongTimeSource.getUnit():kotlin.time.DurationUnit");
    }

    /* JADX INFO: compiled from: TimeSources.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\"\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u0006H\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u0006H\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000bJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0001H\u0096\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u0006H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"\u0082\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006#"}, d2 = {"Lkotlin/time/AbstractLongTimeSource$LongTimeMark;", "Lkotlin/time/ComparableTimeMark;", "", "startedAt", "Lkotlin/time/AbstractLongTimeSource;", "timeSource", "Lkotlin/time/Duration;", TypedValues.CycleType.S_WAVE_OFFSET, "<init>", "(JLkotlin/time/AbstractLongTimeSource;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "effectiveDuration-UwyO8pc$kotlin_stdlib", "()J", "effectiveDuration", "elapsedNow-UwyO8pc", "elapsedNow", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "minus-UwyO8pc", "(Lkotlin/time/ComparableTimeMark;)J", "minus", TypedValues.TransitionType.S_DURATION, "plus-LRDsOJo", "(J)Lkotlin/time/ComparableTimeMark;", "plus", "", "toString", "()Ljava/lang/String;", "J", "Lkotlin/time/AbstractLongTimeSource;", "kotlin-stdlib"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class LongTimeMark implements ComparableTimeMark {
        private final long offset;
        private final long startedAt;
        private final AbstractLongTimeSource timeSource;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public /* synthetic */ LongTimeMark(long r2, kotlin.time.AbstractLongTimeSource r4, long r5, kotlin.jvm.internal.DefaultConstructorMarker r7) {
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
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractLongTimeSource.LongTimeMark.<init>(long, kotlin.time.AbstractLongTimeSource, long, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private LongTimeMark(long r2, kotlin.time.AbstractLongTimeSource r4, long r5) {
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
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractLongTimeSource.LongTimeMark.<init>(long, kotlin.time.AbstractLongTimeSource, long):void");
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
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractLongTimeSource.LongTimeMark.compareTo(java.lang.Object):int");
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
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractLongTimeSource.LongTimeMark.compareTo2(kotlin.time.ComparableTimeMark):int");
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
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractLongTimeSource.LongTimeMark.hasNotPassedNow():boolean");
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
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractLongTimeSource.LongTimeMark.hasPassedNow():boolean");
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
        /* JADX INFO: renamed from: minus-LRDsOJo */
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
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractLongTimeSource.LongTimeMark.mo1436minusLRDsOJo(long):kotlin.time.ComparableTimeMark");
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
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractLongTimeSource.LongTimeMark.mo1436minusLRDsOJo(long):kotlin.time.TimeMark");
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
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractLongTimeSource.LongTimeMark.mo1438plusLRDsOJo(long):kotlin.time.TimeMark");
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
        /* JADX INFO: renamed from: elapsedNow-UwyO8pc */
        public long mo1435elapsedNowUwyO8pc() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                long r0 = r4.offset
                boolean r0 = kotlin.time.Duration.m1478isInfiniteimpl(r0)
                if (r0 == 0) goto L14
                long r0 = r4.offset
                long r0 = kotlin.time.Duration.m1498unaryMinusUwyO8pc(r0)
                goto L2d
            L14:
                kotlin.time.AbstractLongTimeSource r0 = r4.timeSource
                long r0 = r0.read()
                long r2 = r4.startedAt
                long r0 = r0 - r2
                kotlin.time.AbstractLongTimeSource r2 = r4.timeSource
                kotlin.time.DurationUnit r2 = r2.getUnit()
                long r0 = kotlin.time.DurationKt.toDuration(r0, r2)
                long r2 = r4.offset
                long r0 = kotlin.time.Duration.m1481minusLRDsOJo(r0, r2)
            L2d:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractLongTimeSource.LongTimeMark.mo1435elapsedNowUwyO8pc():long");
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
        /* JADX INFO: renamed from: plus-LRDsOJo */
        public kotlin.time.ComparableTimeMark mo1438plusLRDsOJo(long r9) {
            /*
                r8 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                kotlin.time.AbstractLongTimeSource$LongTimeMark r7 = new kotlin.time.AbstractLongTimeSource$LongTimeMark
                long r1 = r8.startedAt
                kotlin.time.AbstractLongTimeSource r3 = r8.timeSource
                long r4 = r8.offset
                long r4 = kotlin.time.Duration.m1482plusLRDsOJo(r4, r9)
                r6 = 0
                r0 = r7
                r0.<init>(r1, r3, r4, r6)
                kotlin.time.ComparableTimeMark r7 = (kotlin.time.ComparableTimeMark) r7
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractLongTimeSource.LongTimeMark.mo1438plusLRDsOJo(long):kotlin.time.ComparableTimeMark");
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
        /* JADX INFO: renamed from: minus-UwyO8pc */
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
                boolean r0 = r7 instanceof kotlin.time.AbstractLongTimeSource.LongTimeMark
                if (r0 == 0) goto L61
                kotlin.time.AbstractLongTimeSource r0 = r6.timeSource
                r1 = r7
                kotlin.time.AbstractLongTimeSource$LongTimeMark r1 = (kotlin.time.AbstractLongTimeSource.LongTimeMark) r1
                kotlin.time.AbstractLongTimeSource r2 = r1.timeSource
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
                long r4 = r6.startedAt
                long r0 = r1.startedAt
                long r4 = r4 - r0
                kotlin.time.AbstractLongTimeSource r7 = r6.timeSource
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
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractLongTimeSource.LongTimeMark.mo1437minusUwyO8pc(kotlin.time.ComparableTimeMark):long");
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
                boolean r0 = r5 instanceof kotlin.time.AbstractLongTimeSource.LongTimeMark
                if (r0 == 0) goto L2a
                kotlin.time.AbstractLongTimeSource r0 = r4.timeSource
                r1 = r5
                kotlin.time.AbstractLongTimeSource$LongTimeMark r1 = (kotlin.time.AbstractLongTimeSource.LongTimeMark) r1
                kotlin.time.AbstractLongTimeSource r1 = r1.timeSource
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
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractLongTimeSource.LongTimeMark.equals(java.lang.Object):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: effectiveDuration-UwyO8pc$kotlin_stdlib, reason: not valid java name */
        public final long m1439effectiveDurationUwyO8pc$kotlin_stdlib() {
            /*
                r10 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                long r0 = r10.offset
                boolean r0 = kotlin.time.Duration.m1478isInfiniteimpl(r0)
                if (r0 == 0) goto L10
                long r0 = r10.offset
                return r0
            L10:
                kotlin.time.AbstractLongTimeSource r0 = r10.timeSource
                kotlin.time.DurationUnit r0 = r0.getUnit()
                kotlin.time.DurationUnit r1 = kotlin.time.DurationUnit.MILLISECONDS
                java.lang.Enum r1 = (java.lang.Enum) r1
                int r1 = r0.compareTo(r1)
                if (r1 < 0) goto L2d
                long r1 = r10.startedAt
                long r0 = kotlin.time.DurationKt.toDuration(r1, r0)
                long r2 = r10.offset
                long r0 = kotlin.time.Duration.m1482plusLRDsOJo(r0, r2)
                return r0
            L2d:
                r1 = 1
                kotlin.time.DurationUnit r3 = kotlin.time.DurationUnit.MILLISECONDS
                long r1 = kotlin.time.DurationUnitKt.convertDurationUnit(r1, r3, r0)
                long r3 = r10.startedAt
                long r5 = r3 / r1
                long r3 = r3 % r1
                long r1 = r10.offset
                long r7 = kotlin.time.Duration.m1467getInWholeSecondsimpl(r1)
                int r1 = kotlin.time.Duration.m1469getNanosecondsComponentimpl(r1)
                r2 = 1000000(0xf4240, float:1.401298E-39)
                int r9 = r1 / r2
                int r1 = r1 % r2
                long r2 = kotlin.time.DurationKt.toDuration(r3, r0)
                kotlin.time.Duration$Companion r0 = kotlin.time.Duration.INSTANCE
                kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.NANOSECONDS
                long r0 = kotlin.time.DurationKt.toDuration(r1, r0)
                long r0 = kotlin.time.Duration.m1482plusLRDsOJo(r2, r0)
                kotlin.time.Duration$Companion r2 = kotlin.time.Duration.INSTANCE
                long r2 = (long) r9
                long r5 = r5 + r2
                kotlin.time.DurationUnit r2 = kotlin.time.DurationUnit.MILLISECONDS
                long r2 = kotlin.time.DurationKt.toDuration(r5, r2)
                long r0 = kotlin.time.Duration.m1482plusLRDsOJo(r0, r2)
                kotlin.time.Duration$Companion r2 = kotlin.time.Duration.INSTANCE
                kotlin.time.DurationUnit r2 = kotlin.time.DurationUnit.SECONDS
                long r2 = kotlin.time.DurationKt.toDuration(r7, r2)
                long r0 = kotlin.time.Duration.m1482plusLRDsOJo(r0, r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractLongTimeSource.LongTimeMark.m1439effectiveDurationUwyO8pc$kotlin_stdlib():long");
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
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                long r0 = r2.m1439effectiveDurationUwyO8pc$kotlin_stdlib()
                int r0 = kotlin.time.Duration.m1474hashCodeimpl(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractLongTimeSource.LongTimeMark.hashCode():int");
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
                java.lang.String r1 = "LongTimeMark("
                r0.<init>(r1)
                long r1 = r3.startedAt
                java.lang.StringBuilder r0 = r0.append(r1)
                kotlin.time.AbstractLongTimeSource r1 = r3.timeSource
                kotlin.time.DurationUnit r1 = r1.getUnit()
                java.lang.String r1 = kotlin.time.DurationUnitKt.shortName(r1)
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = " + "
                java.lang.StringBuilder r0 = r0.append(r1)
                long r1 = r3.offset
                java.lang.String r1 = kotlin.time.Duration.m1495toStringimpl(r1)
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = " (="
                java.lang.StringBuilder r0 = r0.append(r1)
                long r1 = r3.m1439effectiveDurationUwyO8pc$kotlin_stdlib()
                java.lang.String r1 = kotlin.time.Duration.m1495toStringimpl(r1)
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = "), "
                java.lang.StringBuilder r0 = r0.append(r1)
                kotlin.time.AbstractLongTimeSource r1 = r3.timeSource
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractLongTimeSource.LongTimeMark.toString():java.lang.String");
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
            kotlin.time.AbstractLongTimeSource$LongTimeMark r7 = new kotlin.time.AbstractLongTimeSource$LongTimeMark
            long r1 = r8.read()
            kotlin.time.Duration$Companion r0 = kotlin.time.Duration.INSTANCE
            long r4 = r0.m1548getZEROUwyO8pc()
            r6 = 0
            r0 = r7
            r3 = r8
            r0.<init>(r1, r3, r4, r6)
            kotlin.time.ComparableTimeMark r7 = (kotlin.time.ComparableTimeMark) r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.AbstractLongTimeSource.markNow():kotlin.time.ComparableTimeMark");
    }
}
