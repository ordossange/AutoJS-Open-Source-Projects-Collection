package org.greenrobot.greendao.test;

import java.util.Set;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractDaoTestSinglePk<D extends AbstractDao<T, K>, T, K> extends AbstractDaoTest<D, T, K> {
    private Property pkColumn;
    protected Set<K> usedPks;

    protected abstract T createEntity(K k);

    protected abstract K createRandomPk();

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AbstractDaoTestSinglePk(java.lang.Class<D> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            r1.usedPks = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.<init>(java.lang.Class):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.greenrobot.greendao.test.AbstractDaoTest, org.greenrobot.greendao.test.DbTest
    protected void setUp() throws java.lang.Exception {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.setUp()
            org.greenrobot.greendao.InternalUnitTestDaoAccess<T, K> r0 = r5.daoAccess
            org.greenrobot.greendao.Property[] r0 = r0.getProperties()
            int r1 = r0.length
            r2 = 0
        L10:
            if (r2 >= r1) goto L2a
            r3 = r0[r2]
            boolean r4 = r3.primaryKey
            if (r4 == 0) goto L27
            org.greenrobot.greendao.Property r4 = r5.pkColumn
            if (r4 != 0) goto L1f
            r5.pkColumn = r3
            goto L27
        L1f:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Test does not work with multiple PK columns"
            r0.<init>(r1)
            throw r0
        L27:
            int r2 = r2 + 1
            goto L10
        L2a:
            org.greenrobot.greendao.Property r0 = r5.pkColumn
            if (r0 == 0) goto L2f
            return
        L2f:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Test does not work without a PK column"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.setUp():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void testInsertAndLoad() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r3.nextPk()
            java.lang.Object r1 = r3.createEntity(r0)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r2 = r3.dao
            r2.insert(r1)
            org.greenrobot.greendao.InternalUnitTestDaoAccess<T, K> r2 = r3.daoAccess
            java.lang.Object r2 = r2.getKey(r1)
            assertEquals(r0, r2)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r2 = r3.dao
            java.lang.Object r0 = r2.load(r0)
            assertNotNull(r0)
            org.greenrobot.greendao.InternalUnitTestDaoAccess<T, K> r2 = r3.daoAccess
            java.lang.Object r1 = r2.getKey(r1)
            org.greenrobot.greendao.InternalUnitTestDaoAccess<T, K> r2 = r3.daoAccess
            java.lang.Object r0 = r2.getKey(r0)
            assertEquals(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.testInsertAndLoad():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void testInsertInTx() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            D extends org.greenrobot.greendao.AbstractDao<T, K> r0 = r4.dao
            r0.deleteAll()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
        L10:
            r2 = 20
            if (r1 >= r2) goto L1e
            java.lang.Object r2 = r4.createEntityWithRandomPk()
            r0.add(r2)
            int r1 = r1 + 1
            goto L10
        L1e:
            D extends org.greenrobot.greendao.AbstractDao<T, K> r1 = r4.dao
            r1.insertInTx(r0)
            int r0 = r0.size()
            long r0 = (long) r0
            D extends org.greenrobot.greendao.AbstractDao<T, K> r2 = r4.dao
            long r2 = r2.count()
            assertEquals(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.testInsertInTx():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void testCount() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            D extends org.greenrobot.greendao.AbstractDao<T, K> r0 = r4.dao
            r0.deleteAll()
            D extends org.greenrobot.greendao.AbstractDao<T, K> r0 = r4.dao
            long r0 = r0.count()
            r2 = 0
            assertEquals(r2, r0)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r0 = r4.dao
            java.lang.Object r1 = r4.createEntityWithRandomPk()
            r0.insert(r1)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r0 = r4.dao
            long r0 = r0.count()
            r2 = 1
            assertEquals(r2, r0)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r0 = r4.dao
            java.lang.Object r1 = r4.createEntityWithRandomPk()
            r0.insert(r1)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r0 = r4.dao
            long r0 = r0.count()
            r2 = 2
            assertEquals(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.testCount():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void testInsertTwice() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r2.nextPk()
            java.lang.Object r0 = r2.createEntity(r0)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r1 = r2.dao
            r1.insert(r0)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r1 = r2.dao     // Catch: android.database.SQLException -> L1c
            r1.insert(r0)     // Catch: android.database.SQLException -> L1c
            java.lang.String r0 = "Inserting twice should not work"
            fail(r0)     // Catch: android.database.SQLException -> L1c
        L1c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.testInsertTwice():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void testInsertOrReplaceTwice() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r6.createEntityWithRandomPk()
            D extends org.greenrobot.greendao.AbstractDao<T, K> r1 = r6.dao
            long r1 = r1.insert(r0)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r3 = r6.dao
            long r3 = r3.insertOrReplace(r0)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r0 = r6.dao
            org.greenrobot.greendao.Property r0 = r0.getPkProperty()
            java.lang.Class<?> r0 = r0.type
            java.lang.Class<java.lang.Long> r5 = java.lang.Long.class
            if (r0 != r5) goto L24
            assertEquals(r1, r3)
        L24:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.testInsertOrReplaceTwice():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void testInsertOrReplaceInTx() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            D extends org.greenrobot.greendao.AbstractDao<T, K> r0 = r5.dao
            r0.deleteAll()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
        L15:
            r3 = 20
            if (r2 >= r3) goto L2a
            java.lang.Object r3 = r5.createEntityWithRandomPk()
            int r4 = r2 % 2
            if (r4 != 0) goto L24
            r0.add(r3)
        L24:
            r1.add(r3)
            int r2 = r2 + 1
            goto L15
        L2a:
            D extends org.greenrobot.greendao.AbstractDao<T, K> r2 = r5.dao
            r2.insertOrReplaceInTx(r0)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r0 = r5.dao
            r0.insertOrReplaceInTx(r1)
            int r0 = r1.size()
            long r0 = (long) r0
            D extends org.greenrobot.greendao.AbstractDao<T, K> r2 = r5.dao
            long r2 = r2.count()
            assertEquals(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.testInsertOrReplaceInTx():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void testDelete() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r3.nextPk()
            D extends org.greenrobot.greendao.AbstractDao<T, K> r1 = r3.dao
            r1.deleteByKey(r0)
            java.lang.Object r1 = r3.createEntity(r0)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r2 = r3.dao
            r2.insert(r1)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r1 = r3.dao
            java.lang.Object r1 = r1.load(r0)
            assertNotNull(r1)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r1 = r3.dao
            r1.deleteByKey(r0)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r1 = r3.dao
            java.lang.Object r0 = r1.load(r0)
            assertNull(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.testDelete():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void testDeleteAll() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
        Lb:
            r2 = 10
            if (r1 >= r2) goto L19
            java.lang.Object r2 = r5.createEntityWithRandomPk()
            r0.add(r2)
            int r1 = r1 + 1
            goto Lb
        L19:
            D extends org.greenrobot.greendao.AbstractDao<T, K> r1 = r5.dao
            r1.insertInTx(r0)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r1 = r5.dao
            r1.deleteAll()
            D extends org.greenrobot.greendao.AbstractDao<T, K> r1 = r5.dao
            long r1 = r1.count()
            r3 = 0
            assertEquals(r3, r1)
            java.util.Iterator r0 = r0.iterator()
        L32:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L4f
            java.lang.Object r1 = r0.next()
            org.greenrobot.greendao.InternalUnitTestDaoAccess<T, K> r2 = r5.daoAccess
            java.lang.Object r1 = r2.getKey(r1)
            assertNotNull(r1)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r2 = r5.dao
            java.lang.Object r1 = r2.load(r1)
            assertNull(r1)
            goto L32
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.testDeleteAll():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void testDeleteInTx() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            r2 = r1
        Lc:
            r3 = 10
            if (r2 >= r3) goto L1a
            java.lang.Object r3 = r5.createEntityWithRandomPk()
            r0.add(r3)
            int r2 = r2 + 1
            goto Lc
        L1a:
            D extends org.greenrobot.greendao.AbstractDao<T, K> r2 = r5.dao
            r2.insertInTx(r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.Object r1 = r0.get(r1)
            r2.add(r1)
            r1 = 3
            java.lang.Object r1 = r0.get(r1)
            r2.add(r1)
            r1 = 4
            java.lang.Object r1 = r0.get(r1)
            r2.add(r1)
            r1 = 8
            java.lang.Object r1 = r0.get(r1)
            r2.add(r1)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r1 = r5.dao
            r1.deleteInTx(r2)
            int r0 = r0.size()
            int r1 = r2.size()
            int r0 = r0 - r1
            long r0 = (long) r0
            D extends org.greenrobot.greendao.AbstractDao<T, K> r3 = r5.dao
            long r3 = r3.count()
            assertEquals(r0, r3)
            java.util.Iterator r0 = r2.iterator()
        L60:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L7d
            java.lang.Object r1 = r0.next()
            org.greenrobot.greendao.InternalUnitTestDaoAccess<T, K> r2 = r5.daoAccess
            java.lang.Object r1 = r2.getKey(r1)
            assertNotNull(r1)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r2 = r5.dao
            java.lang.Object r1 = r2.load(r1)
            assertNull(r1)
            goto L60
        L7d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.testDeleteInTx():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void testDeleteByKeyInTx() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            r2 = r1
        Lc:
            r3 = 10
            if (r2 >= r3) goto L1a
            java.lang.Object r3 = r5.createEntityWithRandomPk()
            r0.add(r3)
            int r2 = r2 + 1
            goto Lc
        L1a:
            D extends org.greenrobot.greendao.AbstractDao<T, K> r2 = r5.dao
            r2.insertInTx(r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            org.greenrobot.greendao.InternalUnitTestDaoAccess<T, K> r3 = r5.daoAccess
            java.lang.Object r1 = r0.get(r1)
            java.lang.Object r1 = r3.getKey(r1)
            r2.add(r1)
            org.greenrobot.greendao.InternalUnitTestDaoAccess<T, K> r1 = r5.daoAccess
            r3 = 3
            java.lang.Object r3 = r0.get(r3)
            java.lang.Object r1 = r1.getKey(r3)
            r2.add(r1)
            org.greenrobot.greendao.InternalUnitTestDaoAccess<T, K> r1 = r5.daoAccess
            r3 = 4
            java.lang.Object r3 = r0.get(r3)
            java.lang.Object r1 = r1.getKey(r3)
            r2.add(r1)
            org.greenrobot.greendao.InternalUnitTestDaoAccess<T, K> r1 = r5.daoAccess
            r3 = 8
            java.lang.Object r3 = r0.get(r3)
            java.lang.Object r1 = r1.getKey(r3)
            r2.add(r1)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r1 = r5.dao
            r1.deleteByKeyInTx(r2)
            int r0 = r0.size()
            int r1 = r2.size()
            int r0 = r0 - r1
            long r0 = (long) r0
            D extends org.greenrobot.greendao.AbstractDao<T, K> r3 = r5.dao
            long r3 = r3.count()
            assertEquals(r0, r3)
            java.util.Iterator r0 = r2.iterator()
        L78:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L8f
            java.lang.Object r1 = r0.next()
            assertNotNull(r1)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r2 = r5.dao
            java.lang.Object r1 = r2.load(r1)
            assertNull(r1)
            goto L78
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.testDeleteByKeyInTx():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void testRowId() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r4.createEntityWithRandomPk()
            java.lang.Object r1 = r4.createEntityWithRandomPk()
            D extends org.greenrobot.greendao.AbstractDao<T, K> r2 = r4.dao
            long r2 = r2.insert(r0)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r0 = r4.dao
            long r0 = r0.insert(r1)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L1f
            r0 = 1
            goto L20
        L1f:
            r0 = 0
        L20:
            assertTrue(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.testRowId():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void testLoadAll() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            D extends org.greenrobot.greendao.AbstractDao<T, K> r0 = r3.dao
            r0.deleteAll()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
        L10:
            r2 = 15
            if (r1 >= r2) goto L22
            java.lang.Object r2 = r3.nextPk()
            java.lang.Object r2 = r3.createEntity(r2)
            r0.add(r2)
            int r1 = r1 + 1
            goto L10
        L22:
            D extends org.greenrobot.greendao.AbstractDao<T, K> r1 = r3.dao
            r1.insertInTx(r0)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r1 = r3.dao
            java.util.List r1 = r1.loadAll()
            int r0 = r0.size()
            int r1 = r1.size()
            assertEquals(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.testLoadAll():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void testQuery() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            D extends org.greenrobot.greendao.AbstractDao<T, K> r0 = r7.dao
            java.lang.Object r1 = r7.createEntityWithRandomPk()
            r0.insert(r1)
            java.lang.Object r0 = r7.nextPk()
            D extends org.greenrobot.greendao.AbstractDao<T, K> r1 = r7.dao
            java.lang.Object r2 = r7.createEntity(r0)
            r1.insert(r2)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r1 = r7.dao
            java.lang.Object r2 = r7.createEntityWithRandomPk()
            r1.insert(r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "WHERE "
            r1.<init>(r2)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r2 = r7.dao
            java.lang.String[] r2 = r2.getPkColumns()
            r3 = 0
            r2 = r2[r3]
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = "=?"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            D extends org.greenrobot.greendao.AbstractDao<T, K> r2 = r7.dao
            r4 = 1
            java.lang.String[] r5 = new java.lang.String[r4]
            java.lang.String r6 = r0.toString()
            r5[r3] = r6
            java.util.List r1 = r2.queryRaw(r1, r5)
            int r2 = r1.size()
            assertEquals(r4, r2)
            org.greenrobot.greendao.InternalUnitTestDaoAccess<T, K> r2 = r7.daoAccess
            java.lang.Object r1 = r1.get(r3)
            java.lang.Object r1 = r2.getKey(r1)
            assertEquals(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.testQuery():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void testUpdate() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            D extends org.greenrobot.greendao.AbstractDao<T, K> r0 = r4.dao
            r0.deleteAll()
            java.lang.Object r0 = r4.createEntityWithRandomPk()
            D extends org.greenrobot.greendao.AbstractDao<T, K> r1 = r4.dao
            r1.insert(r0)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r1 = r4.dao
            r1.update(r0)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r0 = r4.dao
            long r0 = r0.count()
            r2 = 1
            assertEquals(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.testUpdate():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void testReadWithOffset() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r4.nextPk()
            java.lang.Object r1 = r4.createEntity(r0)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r2 = r4.dao
            r2.insert(r1)
            java.lang.String r1 = "42"
            r2 = 5
            android.database.Cursor r1 = r4.queryWithDummyColumnsInFront(r2, r1, r0)
            org.greenrobot.greendao.InternalUnitTestDaoAccess<T, K> r3 = r4.daoAccess     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r2 = r3.readEntity(r1, r2)     // Catch: java.lang.Throwable -> L2c
            org.greenrobot.greendao.InternalUnitTestDaoAccess<T, K> r3 = r4.daoAccess     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r2 = r3.getKey(r2)     // Catch: java.lang.Throwable -> L2c
            assertEquals(r0, r2)     // Catch: java.lang.Throwable -> L2c
            r1.close()
            return
        L2c:
            r0 = move-exception
            r1.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.testReadWithOffset():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void testLoadPkWithOffset() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 10
            r1.runLoadPkTest(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.testLoadPkWithOffset():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void testLoadPk() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.runLoadPkTest(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.testLoadPk():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void testSave() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.checkKeyIsNullable()
            if (r0 != 0) goto Lc
            return
        Lc:
            D extends org.greenrobot.greendao.AbstractDao<T, K> r0 = r4.dao
            r0.deleteAll()
            r0 = 0
            java.lang.Object r0 = r4.createEntity(r0)
            if (r0 == 0) goto L2d
            D extends org.greenrobot.greendao.AbstractDao<T, K> r1 = r4.dao
            r1.save(r0)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r1 = r4.dao
            r1.save(r0)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r0 = r4.dao
            long r0 = r0.count()
            r2 = 1
            assertEquals(r2, r0)
        L2d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.testSave():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void testSaveInTx() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5.checkKeyIsNullable()
            if (r0 != 0) goto Lc
            return
        Lc:
            D extends org.greenrobot.greendao.AbstractDao<T, K> r0 = r5.dao
            r0.deleteAll()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
        L1c:
            r3 = 20
            if (r2 >= r3) goto L32
            r3 = 0
            java.lang.Object r3 = r5.createEntity(r3)
            int r4 = r2 % 2
            if (r4 != 0) goto L2c
            r0.add(r3)
        L2c:
            r1.add(r3)
            int r2 = r2 + 1
            goto L1c
        L32:
            D extends org.greenrobot.greendao.AbstractDao<T, K> r2 = r5.dao
            r2.saveInTx(r0)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r0 = r5.dao
            r0.saveInTx(r1)
            int r0 = r1.size()
            long r0 = (long) r0
            D extends org.greenrobot.greendao.AbstractDao<T, K> r2 = r5.dao
            long r2 = r2.count()
            assertEquals(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.testSaveInTx():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void runLoadPkTest(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r3.nextPk()
            java.lang.Object r1 = r3.createEntity(r0)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r2 = r3.dao
            r2.insert(r1)
            java.lang.String r1 = "42"
            android.database.Cursor r1 = r3.queryWithDummyColumnsInFront(r4, r1, r0)
            org.greenrobot.greendao.InternalUnitTestDaoAccess<T, K> r2 = r3.daoAccess     // Catch: java.lang.Throwable -> L25
            java.lang.Object r4 = r2.readKey(r1, r4)     // Catch: java.lang.Throwable -> L25
            assertEquals(r0, r4)     // Catch: java.lang.Throwable -> L25
            r1.close()
            return
        L25:
            r4 = move-exception
            r1.close()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.runLoadPkTest(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected android.database.Cursor queryWithDummyColumnsInFront(int r6, java.lang.String r7, K r8) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SELECT "
            r0.<init>(r1)
            r1 = 0
            r2 = r1
        Le:
            if (r2 >= r6) goto L1c
            java.lang.StringBuilder r3 = r0.append(r7)
            java.lang.String r4 = ","
            r3.append(r4)
            int r2 = r2 + 1
            goto Le
        L1c:
            D extends org.greenrobot.greendao.AbstractDao<T, K> r2 = r5.dao
            java.lang.String[] r2 = r2.getAllColumns()
            java.lang.String r3 = "T"
            java.lang.StringBuilder r2 = org.greenrobot.greendao.internal.SqlUtils.appendColumns(r0, r3, r2)
            java.lang.String r3 = " FROM "
            r2.append(r3)
            r2 = 34
            java.lang.StringBuilder r3 = r0.append(r2)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r4 = r5.dao
            java.lang.String r4 = r4.getTablename()
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r3 = " T"
            r2.append(r3)
            r2 = 1
            if (r8 == 0) goto L6c
            java.lang.String r3 = " WHERE "
            r0.append(r3)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r3 = r5.dao
            java.lang.String[] r3 = r3.getPkColumns()
            int r3 = r3.length
            assertEquals(r2, r3)
            D extends org.greenrobot.greendao.AbstractDao<T, K> r3 = r5.dao
            java.lang.String[] r3 = r3.getPkColumns()
            r3 = r3[r1]
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r4 = "="
            r3.append(r4)
            android.database.DatabaseUtils.appendValueToSql(r0, r8)
        L6c:
            java.lang.String r0 = r0.toString()
            org.greenrobot.greendao.database.Database r3 = r5.db
            r4 = 0
            android.database.Cursor r0 = r3.rawQuery(r0, r4)
            boolean r3 = r0.moveToFirst()
            assertTrue(r3)
        L7e:
            if (r1 >= r6) goto L8c
            java.lang.String r3 = r0.getString(r1)     // Catch: java.lang.RuntimeException -> L8a
            assertEquals(r7, r3)     // Catch: java.lang.RuntimeException -> L8a
            int r1 = r1 + 1
            goto L7e
        L8a:
            r6 = move-exception
            goto L96
        L8c:
            if (r8 == 0) goto L9a
            int r6 = r0.getCount()     // Catch: java.lang.RuntimeException -> L8a
            assertEquals(r2, r6)     // Catch: java.lang.RuntimeException -> L8a
            goto L9a
        L96:
            r0.close()
            throw r6
        L9a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.queryWithDummyColumnsInFront(int, java.lang.String, java.lang.Object):android.database.Cursor");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected boolean checkKeyIsNullable() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.Object r0 = r1.createEntity(r0)
            if (r0 != 0) goto L13
            java.lang.String r0 = "Test is not available for entities with non-null keys"
            org.greenrobot.greendao.DaoLog.d(r0)
            r0 = 0
            return r0
        L13:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.checkKeyIsNullable():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected K nextPk() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            r1 = 100000(0x186a0, float:1.4013E-40)
            if (r0 >= r1) goto L1b
            java.lang.Object r1 = r3.createRandomPk()
            java.util.Set<K> r2 = r3.usedPks
            boolean r2 = r2.add(r1)
            if (r2 == 0) goto L18
            return r1
        L18:
            int r0 = r0 + 1
            goto L6
        L1b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Could not find a new PK"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.nextPk():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected T createEntityWithRandomPk() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r1.nextPk()
            java.lang.Object r0 = r1.createEntity(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoTestSinglePk.createEntityWithRandomPk():java.lang.Object");
    }
}
