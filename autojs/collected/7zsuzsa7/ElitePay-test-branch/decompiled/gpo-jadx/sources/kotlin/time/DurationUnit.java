package kotlin.time;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: DurationUnitJvm.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lkotlin/time/DurationUnit;", "", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "<init>", "(Ljava/lang/String;ILjava/util/concurrent/TimeUnit;)V", "Ljava/util/concurrent/TimeUnit;", "getTimeUnit$kotlin_stdlib", "()Ljava/util/concurrent/TimeUnit;", "NANOSECONDS", "MICROSECONDS", "MILLISECONDS", "SECONDS", "MINUTES", "HOURS", "DAYS", "kotlin-stdlib"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DurationUnit {
    private static final /* synthetic */ DurationUnit[] $VALUES;
    public static final DurationUnit DAYS;
    public static final DurationUnit HOURS;
    public static final DurationUnit MICROSECONDS;
    public static final DurationUnit MILLISECONDS;
    public static final DurationUnit MINUTES;
    public static final DurationUnit NANOSECONDS;
    public static final DurationUnit SECONDS;
    private final TimeUnit timeUnit;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final /* synthetic */ kotlin.time.DurationUnit[] $values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.NANOSECONDS
            kotlin.time.DurationUnit r1 = kotlin.time.DurationUnit.MICROSECONDS
            kotlin.time.DurationUnit r2 = kotlin.time.DurationUnit.MILLISECONDS
            kotlin.time.DurationUnit r3 = kotlin.time.DurationUnit.SECONDS
            kotlin.time.DurationUnit r4 = kotlin.time.DurationUnit.MINUTES
            kotlin.time.DurationUnit r5 = kotlin.time.DurationUnit.HOURS
            kotlin.time.DurationUnit r6 = kotlin.time.DurationUnit.DAYS
            kotlin.time.DurationUnit[] r0 = new kotlin.time.DurationUnit[]{r0, r1, r2, r3, r4, r5, r6}
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.DurationUnit.$values():kotlin.time.DurationUnit[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static kotlin.time.DurationUnit valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<kotlin.time.DurationUnit> r0 = kotlin.time.DurationUnit.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            kotlin.time.DurationUnit r1 = (kotlin.time.DurationUnit) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.DurationUnit.valueOf(java.lang.String):kotlin.time.DurationUnit");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static kotlin.time.DurationUnit[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlin.time.DurationUnit[] r0 = kotlin.time.DurationUnit.$VALUES
            java.lang.Object r0 = r0.clone()
            kotlin.time.DurationUnit[] r0 = (kotlin.time.DurationUnit[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.DurationUnit.values():kotlin.time.DurationUnit[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private DurationUnit(java.lang.String r2, int r3, java.util.concurrent.TimeUnit r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            r1.timeUnit = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.DurationUnit.<init>(java.lang.String, int, java.util.concurrent.TimeUnit):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final java.util.concurrent.TimeUnit getTimeUnit$kotlin_stdlib() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.TimeUnit r0 = r1.timeUnit
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.DurationUnit.getTimeUnit$kotlin_stdlib():java.util.concurrent.TimeUnit");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlin.time.DurationUnit r0 = new kotlin.time.DurationUnit
            r1 = 0
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.NANOSECONDS
            java.lang.String r3 = "NANOSECONDS"
            r0.<init>(r3, r1, r2)
            kotlin.time.DurationUnit.NANOSECONDS = r0
            kotlin.time.DurationUnit r0 = new kotlin.time.DurationUnit
            r1 = 1
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MICROSECONDS
            java.lang.String r3 = "MICROSECONDS"
            r0.<init>(r3, r1, r2)
            kotlin.time.DurationUnit.MICROSECONDS = r0
            kotlin.time.DurationUnit r0 = new kotlin.time.DurationUnit
            r1 = 2
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.lang.String r3 = "MILLISECONDS"
            r0.<init>(r3, r1, r2)
            kotlin.time.DurationUnit.MILLISECONDS = r0
            kotlin.time.DurationUnit r0 = new kotlin.time.DurationUnit
            r1 = 3
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.SECONDS
            java.lang.String r3 = "SECONDS"
            r0.<init>(r3, r1, r2)
            kotlin.time.DurationUnit.SECONDS = r0
            kotlin.time.DurationUnit r0 = new kotlin.time.DurationUnit
            r1 = 4
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MINUTES
            java.lang.String r3 = "MINUTES"
            r0.<init>(r3, r1, r2)
            kotlin.time.DurationUnit.MINUTES = r0
            kotlin.time.DurationUnit r0 = new kotlin.time.DurationUnit
            r1 = 5
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.HOURS
            java.lang.String r3 = "HOURS"
            r0.<init>(r3, r1, r2)
            kotlin.time.DurationUnit.HOURS = r0
            kotlin.time.DurationUnit r0 = new kotlin.time.DurationUnit
            r1 = 6
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.DAYS
            java.lang.String r3 = "DAYS"
            r0.<init>(r3, r1, r2)
            kotlin.time.DurationUnit.DAYS = r0
            kotlin.time.DurationUnit[] r0 = $values()
            kotlin.time.DurationUnit.$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.DurationUnit.<clinit>():void");
    }
}
