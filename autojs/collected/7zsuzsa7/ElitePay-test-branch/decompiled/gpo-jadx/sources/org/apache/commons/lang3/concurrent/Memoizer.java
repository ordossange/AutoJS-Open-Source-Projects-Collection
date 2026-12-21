package org.apache.commons.lang3.concurrent;

import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes2.dex */
public class Memoizer<I, O> implements Computable<I, O> {
    private final ConcurrentMap<I, Future<O>> cache;
    private final Computable<I, O> computable;
    private final boolean recalculate;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Memoizer(org.apache.commons.lang3.concurrent.Computable<I, O> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.<init>(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.concurrent.Memoizer.<init>(org.apache.commons.lang3.concurrent.Computable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Memoizer(org.apache.commons.lang3.concurrent.Computable<I, O> r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.cache = r0
            r1.computable = r2
            r1.recalculate = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.concurrent.Memoizer.<init>(org.apache.commons.lang3.concurrent.Computable, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.apache.commons.lang3.concurrent.Computable
    public O compute(I r4) throws java.lang.InterruptedException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.ConcurrentMap<I, java.util.concurrent.Future<O>> r0 = r3.cache
            java.lang.Object r0 = r0.get(r4)
            java.util.concurrent.Future r0 = (java.util.concurrent.Future) r0
            if (r0 != 0) goto L27
            org.apache.commons.lang3.concurrent.Memoizer$$ExternalSyntheticLambda0 r0 = new org.apache.commons.lang3.concurrent.Memoizer$$ExternalSyntheticLambda0
            r0.<init>(r3, r4)
            java.util.concurrent.FutureTask r1 = new java.util.concurrent.FutureTask
            r1.<init>(r0)
            java.util.concurrent.ConcurrentMap<I, java.util.concurrent.Future<O>> r0 = r3.cache
            java.lang.Object r0 = r0.putIfAbsent(r4, r1)
            java.util.concurrent.Future r0 = (java.util.concurrent.Future) r0
            if (r0 != 0) goto L27
            r1.run()
            r0 = r1
        L27:
            java.lang.Object r4 = r0.get()     // Catch: java.util.concurrent.ExecutionException -> L2c java.util.concurrent.CancellationException -> L3f
            return r4
        L2c:
            r1 = move-exception
            boolean r2 = r3.recalculate
            if (r2 == 0) goto L36
            java.util.concurrent.ConcurrentMap<I, java.util.concurrent.Future<O>> r2 = r3.cache
            r2.remove(r4, r0)
        L36:
            java.lang.Throwable r4 = r1.getCause()
            java.lang.RuntimeException r4 = r3.launderException(r4)
            throw r4
        L3f:
            java.util.concurrent.ConcurrentMap<I, java.util.concurrent.Future<O>> r1 = r3.cache
            r1.remove(r4, r0)
            goto L5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.concurrent.Memoizer.compute(java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$compute$0$org-apache-commons-lang3-concurrent-Memoizer, reason: not valid java name */
    /* synthetic */ java.lang.Object m1692lambda$compute$0$orgapachecommonslang3concurrentMemoizer(java.lang.Object r2) throws java.lang.Exception {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.apache.commons.lang3.concurrent.Computable<I, O> r0 = r1.computable
            java.lang.Object r2 = r0.compute(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.concurrent.Memoizer.m1692lambda$compute$0$orgapachecommonslang3concurrentMemoizer(java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.RuntimeException launderException(java.lang.Throwable r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3 instanceof java.lang.RuntimeException
            if (r0 == 0) goto Lc
            java.lang.RuntimeException r3 = (java.lang.RuntimeException) r3
            return r3
        Lc:
            boolean r0 = r3 instanceof java.lang.Error
            if (r0 == 0) goto L13
            java.lang.Error r3 = (java.lang.Error) r3
            throw r3
        L13:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Unchecked exception"
            r0.<init>(r1, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.concurrent.Memoizer.launderException(java.lang.Throwable):java.lang.RuntimeException");
    }
}
