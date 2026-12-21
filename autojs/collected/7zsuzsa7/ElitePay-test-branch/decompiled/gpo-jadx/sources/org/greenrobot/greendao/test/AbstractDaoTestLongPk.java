package org.greenrobot.greendao.test;

import org.greenrobot.greendao.AbstractDao;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractDaoTestLongPk<D extends AbstractDao<T, Long>, T> extends AbstractDaoTestSinglePk<D, T, Long> {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.greenrobot.greendao.test.AbstractDaoTestSinglePk
    protected /* bridge */ /* synthetic */ java.lang.Long createRandomPk() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Long r0 = r1.createRandomPk()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestLongPk.createRandomPk():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AbstractDaoTestLongPk(java.lang.Class<D> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestLongPk.<init>(java.lang.Class):void");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.greenrobot.greendao.test.AbstractDaoTestSinglePk
    protected java.lang.Long createRandomPk() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Random r0 = r2.random
            long r0 = r0.nextLong()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestLongPk.createRandomPk():java.lang.Long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void testAssignPk() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.InternalUnitTestDaoAccess<T, K> r0 = r3.daoAccess
            boolean r0 = r0.isEntityUpdateable()
            if (r0 == 0) goto L6d
            r0 = 0
            java.lang.Object r1 = r3.createEntity(r0)
            if (r1 == 0) goto L52
            java.lang.Object r0 = r3.createEntity(r0)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r2 = r3.dao
            r2.insert(r1)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r2 = r3.dao
            r2.insert(r0)
            org.greenrobot.greendao.InternalUnitTestDaoAccess<T, K> r2 = r3.daoAccess
            java.lang.Object r1 = r2.getKey(r1)
            java.lang.Long r1 = (java.lang.Long) r1
            assertNotNull(r1)
            org.greenrobot.greendao.InternalUnitTestDaoAccess<T, K> r2 = r3.daoAccess
            java.lang.Object r0 = r2.getKey(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            assertNotNull(r0)
            boolean r2 = r1.equals(r0)
            assertFalse(r2)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r2 = r3.dao
            java.lang.Object r1 = r2.load(r1)
            assertNotNull(r1)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r1 = r3.dao
            java.lang.Object r0 = r1.load(r0)
            assertNotNull(r0)
            goto L81
        L52:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Skipping testAssignPk for "
            r0.<init>(r1)
            java.lang.Class<D extends org.greenrobot.greendao.AbstractDao<T, K>> r1 = r3.daoClass
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " (createEntity returned null for null key)"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            org.greenrobot.greendao.DaoLog.d(r0)
            goto L81
        L6d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Skipping testAssignPk for not updateable "
            r0.<init>(r1)
            java.lang.Class<D extends org.greenrobot.greendao.AbstractDao<T, K>> r1 = r3.daoClass
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            org.greenrobot.greendao.DaoLog.d(r0)
        L81:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestLongPk.testAssignPk():void");
    }
}
