package org.greenrobot.greendao.query;

import java.lang.ref.WeakReference;
import java.util.Map;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.query.AbstractQuery;

/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractQueryData<T, Q extends AbstractQuery<T>> {
    final AbstractDao<T, ?> dao;
    final String[] initialValues;
    final Map<Long, WeakReference<Q>> queriesForThreads;
    final String sql;

    protected abstract Q createQuery();

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    AbstractQueryData(org.greenrobot.greendao.AbstractDao<T, ?> r2, java.lang.String r3, java.lang.String[] r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.dao = r2
            r1.sql = r3
            r1.initialValues = r4
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r1.queriesForThreads = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.AbstractQueryData.<init>(org.greenrobot.greendao.AbstractDao, java.lang.String, java.lang.String[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    Q forCurrentThread(Q r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.Thread r1 = r5.ownerThread
            if (r0 != r1) goto L19
            java.lang.String[] r0 = r4.initialValues
            java.lang.String[] r1 = r5.parameters
            java.lang.String[] r2 = r4.initialValues
            int r2 = r2.length
            r3 = 0
            java.lang.System.arraycopy(r0, r3, r1, r3, r2)
            return r5
        L19:
            org.greenrobot.greendao.query.AbstractQuery r5 = r4.forCurrentThread()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.AbstractQueryData.forCurrentThread(org.greenrobot.greendao.query.AbstractQuery):org.greenrobot.greendao.query.AbstractQuery");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    Q forCurrentThread() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            long r0 = r0.getId()
            java.util.Map<java.lang.Long, java.lang.ref.WeakReference<Q extends org.greenrobot.greendao.query.AbstractQuery<T>>> r2 = r6.queriesForThreads
            monitor-enter(r2)
            java.util.Map<java.lang.Long, java.lang.ref.WeakReference<Q extends org.greenrobot.greendao.query.AbstractQuery<T>>> r3 = r6.queriesForThreads     // Catch: java.lang.Throwable -> L4b
            java.lang.Long r4 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r3 = r3.get(r4)     // Catch: java.lang.Throwable -> L4b
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3     // Catch: java.lang.Throwable -> L4b
            if (r3 == 0) goto L25
            java.lang.Object r3 = r3.get()     // Catch: java.lang.Throwable -> L4b
            org.greenrobot.greendao.query.AbstractQuery r3 = (org.greenrobot.greendao.query.AbstractQuery) r3     // Catch: java.lang.Throwable -> L4b
            goto L26
        L25:
            r3 = 0
        L26:
            if (r3 != 0) goto L3e
            r6.gc()     // Catch: java.lang.Throwable -> L4b
            org.greenrobot.greendao.query.AbstractQuery r3 = r6.createQuery()     // Catch: java.lang.Throwable -> L4b
            java.util.Map<java.lang.Long, java.lang.ref.WeakReference<Q extends org.greenrobot.greendao.query.AbstractQuery<T>>> r4 = r6.queriesForThreads     // Catch: java.lang.Throwable -> L4b
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L4b
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference     // Catch: java.lang.Throwable -> L4b
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L4b
            r4.put(r0, r1)     // Catch: java.lang.Throwable -> L4b
            goto L49
        L3e:
            java.lang.String[] r0 = r6.initialValues     // Catch: java.lang.Throwable -> L4b
            java.lang.String[] r1 = r3.parameters     // Catch: java.lang.Throwable -> L4b
            java.lang.String[] r4 = r6.initialValues     // Catch: java.lang.Throwable -> L4b
            int r4 = r4.length     // Catch: java.lang.Throwable -> L4b
            r5 = 0
            java.lang.System.arraycopy(r0, r5, r1, r5, r4)     // Catch: java.lang.Throwable -> L4b
        L49:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L4b
            return r3
        L4b:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L4b
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.AbstractQueryData.forCurrentThread():org.greenrobot.greendao.query.AbstractQuery");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void gc() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.Long, java.lang.ref.WeakReference<Q extends org.greenrobot.greendao.query.AbstractQuery<T>>> r0 = r3.queriesForThreads
            monitor-enter(r0)
            java.util.Map<java.lang.Long, java.lang.ref.WeakReference<Q extends org.greenrobot.greendao.query.AbstractQuery<T>>> r1 = r3.queriesForThreads     // Catch: java.lang.Throwable -> L30
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L30
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L30
        L12:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L2e
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L30
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> L30
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> L30
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2     // Catch: java.lang.Throwable -> L30
            java.lang.Object r2 = r2.get()     // Catch: java.lang.Throwable -> L30
            if (r2 != 0) goto L12
            r1.remove()     // Catch: java.lang.Throwable -> L30
            goto L12
        L2e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
            return
        L30:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.AbstractQueryData.gc():void");
    }
}
