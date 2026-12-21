package org.greenrobot.greendao.query;

import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.InternalQueryDaoAccess;

/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractQuery<T> {
    protected final AbstractDao<T, ?> dao;
    protected final InternalQueryDaoAccess<T> daoAccess;
    protected final Thread ownerThread;
    protected final String[] parameters;
    protected final String sql;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected static java.lang.String[] toStringArray(java.lang.Object[] r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length
            java.lang.String[] r1 = new java.lang.String[r0]
            r2 = 0
        L9:
            if (r2 >= r0) goto L1c
            r3 = r4[r2]
            if (r3 == 0) goto L16
            java.lang.String r3 = r3.toString()
            r1[r2] = r3
            goto L19
        L16:
            r3 = 0
            r1[r2] = r3
        L19:
            int r2 = r2 + 1
            goto L9
        L1c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.AbstractQuery.toStringArray(java.lang.Object[]):java.lang.String[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected AbstractQuery(org.greenrobot.greendao.AbstractDao<T, ?> r2, java.lang.String r3, java.lang.String[] r4) {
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
            org.greenrobot.greendao.InternalQueryDaoAccess r0 = new org.greenrobot.greendao.InternalQueryDaoAccess
            r0.<init>(r2)
            r1.daoAccess = r0
            r1.sql = r3
            r1.parameters = r4
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            r1.ownerThread = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.AbstractQuery.<init>(org.greenrobot.greendao.AbstractDao, java.lang.String, java.lang.String[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.AbstractQuery<T> setParameter(int r2, java.lang.Object r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.checkThread()
            if (r3 == 0) goto L13
            java.lang.String[] r0 = r1.parameters
            java.lang.String r3 = r3.toString()
            r0[r2] = r3
            goto L18
        L13:
            java.lang.String[] r3 = r1.parameters
            r0 = 0
            r3[r2] = r0
        L18:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.AbstractQuery.setParameter(int, java.lang.Object):org.greenrobot.greendao.query.AbstractQuery");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.AbstractQuery<T> setParameter(int r3, java.util.Date r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 == 0) goto L10
            long r0 = r4.getTime()
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            goto L11
        L10:
            r4 = 0
        L11:
            org.greenrobot.greendao.query.AbstractQuery r3 = r2.setParameter(r3, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.AbstractQuery.setParameter(int, java.util.Date):org.greenrobot.greendao.query.AbstractQuery");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.AbstractQuery<T> setParameter(int r2, java.lang.Boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L10
            boolean r3 = r3.booleanValue()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L11
        L10:
            r3 = 0
        L11:
            org.greenrobot.greendao.query.AbstractQuery r2 = r1.setParameter(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.AbstractQuery.setParameter(int, java.lang.Boolean):org.greenrobot.greendao.query.AbstractQuery");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void checkThread() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.Thread r1 = r2.ownerThread
            if (r0 != r1) goto Le
            return
        Le:
            org.greenrobot.greendao.DaoException r0 = new org.greenrobot.greendao.DaoException
            java.lang.String r1 = "Method may be called only in owner thread, use forCurrentThread to get an instance for this thread"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.AbstractQuery.checkThread():void");
    }
}
