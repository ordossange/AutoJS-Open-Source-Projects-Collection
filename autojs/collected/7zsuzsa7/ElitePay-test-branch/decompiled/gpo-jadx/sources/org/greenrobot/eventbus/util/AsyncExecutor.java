package org.greenrobot.eventbus.util;

import java.lang.reflect.Constructor;
import java.util.concurrent.Executor;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes2.dex */
public class AsyncExecutor {
    private final EventBus eventBus;
    private final Constructor<?> failureEventConstructor;
    private final Object scope;
    private final Executor threadPool;

    public interface RunnableEx {
        void run() throws Exception;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* synthetic */ AsyncExecutor(java.util.concurrent.Executor r2, org.greenrobot.eventbus.EventBus r3, java.lang.Class r4, java.lang.Object r5, org.greenrobot.eventbus.util.AsyncExecutor.AnonymousClass1 r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.util.AsyncExecutor.<init>(java.util.concurrent.Executor, org.greenrobot.eventbus.EventBus, java.lang.Class, java.lang.Object, org.greenrobot.eventbus.util.AsyncExecutor$1):void");
    }

    public static class Builder {
        private EventBus eventBus;
        private Class<?> failureEventType;
        private Executor threadPool;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ Builder(org.greenrobot.eventbus.util.AsyncExecutor.AnonymousClass1 r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.util.AsyncExecutor.Builder.<init>(org.greenrobot.eventbus.util.AsyncExecutor$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Builder() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.util.AsyncExecutor.Builder.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public org.greenrobot.eventbus.util.AsyncExecutor.Builder threadPool(java.util.concurrent.Executor r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.threadPool = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.util.AsyncExecutor.Builder.threadPool(java.util.concurrent.Executor):org.greenrobot.eventbus.util.AsyncExecutor$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public org.greenrobot.eventbus.util.AsyncExecutor.Builder failureEventType(java.lang.Class<?> r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.failureEventType = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.util.AsyncExecutor.Builder.failureEventType(java.lang.Class):org.greenrobot.eventbus.util.AsyncExecutor$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public org.greenrobot.eventbus.util.AsyncExecutor.Builder eventBus(org.greenrobot.eventbus.EventBus r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.eventBus = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.util.AsyncExecutor.Builder.eventBus(org.greenrobot.eventbus.EventBus):org.greenrobot.eventbus.util.AsyncExecutor$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public org.greenrobot.eventbus.util.AsyncExecutor build() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                org.greenrobot.eventbus.util.AsyncExecutor r0 = r1.buildForScope(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.util.AsyncExecutor.Builder.build():org.greenrobot.eventbus.util.AsyncExecutor");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public org.greenrobot.eventbus.util.AsyncExecutor buildForScope(java.lang.Object r8) {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.greenrobot.eventbus.EventBus r0 = r7.eventBus
                if (r0 != 0) goto Lf
                org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
                r7.eventBus = r0
            Lf:
                java.util.concurrent.Executor r0 = r7.threadPool
                if (r0 != 0) goto L19
                java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newCachedThreadPool()
                r7.threadPool = r0
            L19:
                java.lang.Class<?> r0 = r7.failureEventType
                if (r0 != 0) goto L21
                java.lang.Class<org.greenrobot.eventbus.util.ThrowableFailureEvent> r0 = org.greenrobot.eventbus.util.ThrowableFailureEvent.class
                r7.failureEventType = r0
            L21:
                org.greenrobot.eventbus.util.AsyncExecutor r0 = new org.greenrobot.eventbus.util.AsyncExecutor
                java.util.concurrent.Executor r2 = r7.threadPool
                org.greenrobot.eventbus.EventBus r3 = r7.eventBus
                java.lang.Class<?> r4 = r7.failureEventType
                r6 = 0
                r1 = r0
                r5 = r8
                r1.<init>(r2, r3, r4, r5, r6)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.util.AsyncExecutor.Builder.buildForScope(java.lang.Object):org.greenrobot.eventbus.util.AsyncExecutor");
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
    public static org.greenrobot.eventbus.util.AsyncExecutor.Builder builder() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.eventbus.util.AsyncExecutor$Builder r0 = new org.greenrobot.eventbus.util.AsyncExecutor$Builder
            r1 = 0
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.util.AsyncExecutor.builder():org.greenrobot.eventbus.util.AsyncExecutor$Builder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.greenrobot.eventbus.util.AsyncExecutor create() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.eventbus.util.AsyncExecutor$Builder r0 = new org.greenrobot.eventbus.util.AsyncExecutor$Builder
            r1 = 0
            r0.<init>(r1)
            org.greenrobot.eventbus.util.AsyncExecutor r0 = r0.build()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.util.AsyncExecutor.create():org.greenrobot.eventbus.util.AsyncExecutor");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private AsyncExecutor(java.util.concurrent.Executor r2, org.greenrobot.eventbus.EventBus r3, java.lang.Class<?> r4, java.lang.Object r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.threadPool = r2
            r1.eventBus = r3
            r1.scope = r5
            r2 = 1
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch: java.lang.NoSuchMethodException -> L1d
            java.lang.Class<java.lang.Throwable> r3 = java.lang.Throwable.class
            r5 = 0
            r2[r5] = r3     // Catch: java.lang.NoSuchMethodException -> L1d
            java.lang.reflect.Constructor r2 = r4.getConstructor(r2)     // Catch: java.lang.NoSuchMethodException -> L1d
            r1.failureEventConstructor = r2     // Catch: java.lang.NoSuchMethodException -> L1d
            return
        L1d:
            r2 = move-exception
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r4 = "Failure event class must have a constructor with one parameter of type Throwable"
            r3.<init>(r4, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.util.AsyncExecutor.<init>(java.util.concurrent.Executor, org.greenrobot.eventbus.EventBus, java.lang.Class, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void execute(org.greenrobot.eventbus.util.AsyncExecutor.RunnableEx r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.Executor r0 = r2.threadPool
            org.greenrobot.eventbus.util.AsyncExecutor$$ExternalSyntheticLambda0 r1 = new org.greenrobot.eventbus.util.AsyncExecutor$$ExternalSyntheticLambda0
            r1.<init>(r2, r3)
            r0.execute(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.util.AsyncExecutor.execute(org.greenrobot.eventbus.util.AsyncExecutor$RunnableEx):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$execute$0$org-greenrobot-eventbus-util-AsyncExecutor, reason: not valid java name */
    /* synthetic */ void m1697lambda$execute$0$orggreenroboteventbusutilAsyncExecutor(org.greenrobot.eventbus.util.AsyncExecutor.RunnableEx r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5.run()     // Catch: java.lang.Exception -> L9
            goto L25
        L9:
            r5 = move-exception
            java.lang.reflect.Constructor<?> r0 = r4.failureEventConstructor     // Catch: java.lang.Exception -> L26
            java.lang.Object[] r1 = new java.lang.Object[]{r5}     // Catch: java.lang.Exception -> L26
            java.lang.Object r5 = r0.newInstance(r1)     // Catch: java.lang.Exception -> L26
            boolean r0 = r5 instanceof org.greenrobot.eventbus.util.HasExecutionScope
            if (r0 == 0) goto L20
            r0 = r5
            org.greenrobot.eventbus.util.HasExecutionScope r0 = (org.greenrobot.eventbus.util.HasExecutionScope) r0
            java.lang.Object r1 = r4.scope
            r0.setExecutionScope(r1)
        L20:
            org.greenrobot.eventbus.EventBus r0 = r4.eventBus
            r0.post(r5)
        L25:
            return
        L26:
            r0 = move-exception
            org.greenrobot.eventbus.EventBus r1 = r4.eventBus
            org.greenrobot.eventbus.Logger r1 = r1.getLogger()
            java.util.logging.Level r2 = java.util.logging.Level.SEVERE
            java.lang.String r3 = "Original exception:"
            r1.log(r2, r3, r5)
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.String r1 = "Could not create failure event"
            r5.<init>(r1, r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.util.AsyncExecutor.m1697lambda$execute$0$orggreenroboteventbusutilAsyncExecutor(org.greenrobot.eventbus.util.AsyncExecutor$RunnableEx):void");
    }
}
