package kotlinx.coroutines.scheduling;

import kotlin.Metadata;

/* JADX INFO: compiled from: Tasks.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\"\u0014\u0010\u0001\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0004\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005\"\u0014\u0010\u0007\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\b\"\u0014\u0010\n\u001a\u00020\t8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u0014\u0010\f\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0005\"\u0014\u0010\r\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0002\"\u0014\u0010\u000e\u001a\u00020\u00038\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0005\"\u0014\u0010\u000f\u001a\u00020\u00038\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0005\"\u0014\u0010\u0010\u001a\u00020\t8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000b\"\u0016\u0010\u0012\u001a\u00020\u00118\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\"\u0019\u0010\u0016\u001a\u00020\u0015*\u00020\u00148À\u0002X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lkotlinx/coroutines/scheduling/TaskContext;", "BlockingContext", "Lkotlinx/coroutines/scheduling/TaskContext;", "", "CORE_POOL_SIZE", "I", "", "DEFAULT_SCHEDULER_NAME", "Ljava/lang/String;", "", "IDLE_WORKER_KEEP_ALIVE_NS", "J", "MAX_POOL_SIZE", "NonBlockingContext", "TASK_NON_BLOCKING", "TASK_PROBABLY_BLOCKING", "WORK_STEALING_TIME_RESOLUTION_NS", "Lkotlinx/coroutines/scheduling/SchedulerTimeSource;", "schedulerTimeSource", "Lkotlinx/coroutines/scheduling/SchedulerTimeSource;", "Lkotlinx/coroutines/scheduling/Task;", "", "isBlocking", "(Lkotlinx/coroutines/scheduling/Task;)Z", "kotlinx-coroutines-core"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class TasksKt {
    public static final TaskContext BlockingContext;
    public static final int CORE_POOL_SIZE;
    public static final String DEFAULT_SCHEDULER_NAME = "DefaultDispatcher";
    public static final long IDLE_WORKER_KEEP_ALIVE_NS;
    public static final int MAX_POOL_SIZE;
    public static final TaskContext NonBlockingContext;
    public static final int TASK_NON_BLOCKING = 0;
    public static final int TASK_PROBABLY_BLOCKING = 1;
    public static final long WORK_STEALING_TIME_RESOLUTION_NS;
    public static SchedulerTimeSource schedulerTimeSource;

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
            r7 = 12
            r8 = 0
            java.lang.String r0 = "kotlinx.coroutines.scheduler.resolution.ns"
            r1 = 100000(0x186a0, double:4.94066E-319)
            r3 = 0
            r5 = 0
            long r0 = kotlinx.coroutines.internal.SystemPropsKt.systemProp$default(r0, r1, r3, r5, r7, r8)
            kotlinx.coroutines.scheduling.TasksKt.WORK_STEALING_TIME_RESOLUTION_NS = r0
            int r0 = kotlinx.coroutines.internal.SystemPropsKt.getAVAILABLE_PROCESSORS()
            r1 = 2
            int r3 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r1)
            r6 = 8
            r7 = 0
            java.lang.String r2 = "kotlinx.coroutines.scheduler.core.pool.size"
            r4 = 1
            r5 = 0
            int r0 = kotlinx.coroutines.internal.SystemPropsKt.systemProp$default(r2, r3, r4, r5, r6, r7)
            kotlinx.coroutines.scheduling.TasksKt.CORE_POOL_SIZE = r0
            r5 = 4
            r6 = 0
            java.lang.String r1 = "kotlinx.coroutines.scheduler.max.pool.size"
            r2 = 2097150(0x1ffffe, float:2.938733E-39)
            r3 = 0
            r4 = 2097150(0x1ffffe, float:2.938733E-39)
            int r0 = kotlinx.coroutines.internal.SystemPropsKt.systemProp$default(r1, r2, r3, r4, r5, r6)
            kotlinx.coroutines.scheduling.TasksKt.MAX_POOL_SIZE = r0
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            r8 = 12
            r9 = 0
            java.lang.String r1 = "kotlinx.coroutines.scheduler.keep.alive.sec"
            r2 = 60
            r4 = 0
            r6 = 0
            long r1 = kotlinx.coroutines.internal.SystemPropsKt.systemProp$default(r1, r2, r4, r6, r8, r9)
            long r0 = r0.toNanos(r1)
            kotlinx.coroutines.scheduling.TasksKt.IDLE_WORKER_KEEP_ALIVE_NS = r0
            kotlinx.coroutines.scheduling.NanoTimeSource r0 = kotlinx.coroutines.scheduling.NanoTimeSource.INSTANCE
            kotlinx.coroutines.scheduling.SchedulerTimeSource r0 = (kotlinx.coroutines.scheduling.SchedulerTimeSource) r0
            kotlinx.coroutines.scheduling.TasksKt.schedulerTimeSource = r0
            kotlinx.coroutines.scheduling.TaskContextImpl r0 = new kotlinx.coroutines.scheduling.TaskContextImpl
            r1 = 0
            r0.<init>(r1)
            kotlinx.coroutines.scheduling.TaskContext r0 = (kotlinx.coroutines.scheduling.TaskContext) r0
            kotlinx.coroutines.scheduling.TasksKt.NonBlockingContext = r0
            kotlinx.coroutines.scheduling.TaskContextImpl r0 = new kotlinx.coroutines.scheduling.TaskContextImpl
            r1 = 1
            r0.<init>(r1)
            kotlinx.coroutines.scheduling.TaskContext r0 = (kotlinx.coroutines.scheduling.TaskContext) r0
            kotlinx.coroutines.scheduling.TasksKt.BlockingContext = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.TasksKt.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final boolean isBlocking(kotlinx.coroutines.scheduling.Task r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlinx.coroutines.scheduling.TaskContext r1 = r1.taskContext
            int r1 = r1.getTaskMode()
            r0 = 1
            if (r1 != r0) goto Lf
            goto L10
        Lf:
            r0 = 0
        L10:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.TasksKt.isBlocking(kotlinx.coroutines.scheduling.Task):boolean");
    }
}
