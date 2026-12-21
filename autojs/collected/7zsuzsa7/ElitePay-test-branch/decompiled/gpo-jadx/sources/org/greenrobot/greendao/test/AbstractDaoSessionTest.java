package org.greenrobot.greendao.test;

import org.greenrobot.greendao.AbstractDaoMaster;
import org.greenrobot.greendao.AbstractDaoSession;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractDaoSessionTest<T extends AbstractDaoMaster, S extends AbstractDaoSession> extends DbTest {
    protected T daoMaster;
    private final Class<T> daoMasterClass;
    protected S daoSession;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AbstractDaoSessionTest(java.lang.Class<T> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1.<init>(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoSessionTest.<init>(java.lang.Class):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AbstractDaoSessionTest(java.lang.Class<T> r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r3)
            r1.daoMasterClass = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoSessionTest.<init>(java.lang.Class, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.greenrobot.greendao.test.DbTest
    protected void setUp() throws java.lang.Exception {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.setUp()
            java.lang.Class<T extends org.greenrobot.greendao.AbstractDaoMaster> r0 = r6.daoMasterClass     // Catch: java.lang.Exception -> L4e
            r1 = 1
            java.lang.Class[] r2 = new java.lang.Class[r1]     // Catch: java.lang.Exception -> L4e
            java.lang.Class<org.greenrobot.greendao.database.Database> r3 = org.greenrobot.greendao.database.Database.class
            r4 = 0
            r2[r4] = r3     // Catch: java.lang.Exception -> L4e
            java.lang.reflect.Constructor r0 = r0.getConstructor(r2)     // Catch: java.lang.Exception -> L4e
            org.greenrobot.greendao.database.Database r2 = r6.db     // Catch: java.lang.Exception -> L4e
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Exception -> L4e
            java.lang.Object r0 = r0.newInstance(r2)     // Catch: java.lang.Exception -> L4e
            org.greenrobot.greendao.AbstractDaoMaster r0 = (org.greenrobot.greendao.AbstractDaoMaster) r0     // Catch: java.lang.Exception -> L4e
            r6.daoMaster = r0     // Catch: java.lang.Exception -> L4e
            java.lang.Class<T extends org.greenrobot.greendao.AbstractDaoMaster> r0 = r6.daoMasterClass     // Catch: java.lang.Exception -> L4e
            java.lang.String r2 = "createAllTables"
            r3 = 2
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch: java.lang.Exception -> L4e
            java.lang.Class<org.greenrobot.greendao.database.Database> r5 = org.greenrobot.greendao.database.Database.class
            r3[r4] = r5     // Catch: java.lang.Exception -> L4e
            java.lang.Class r5 = java.lang.Boolean.TYPE     // Catch: java.lang.Exception -> L4e
            r3[r1] = r5     // Catch: java.lang.Exception -> L4e
            java.lang.reflect.Method r0 = ucu082.y1W6L6.hAAsG3.getMethod(r0, r2, r3)     // Catch: java.lang.Exception -> L4e
            org.greenrobot.greendao.database.Database r1 = r6.db     // Catch: java.lang.Exception -> L4e
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Exception -> L4e
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}     // Catch: java.lang.Exception -> L4e
            r2 = 0
            r0.invoke(r2, r1)     // Catch: java.lang.Exception -> L4e
            T extends org.greenrobot.greendao.AbstractDaoMaster r0 = r6.daoMaster
            org.greenrobot.greendao.AbstractDaoSession r0 = r0.newSession()
            r6.daoSession = r0
            return
        L4e:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Could not prepare DAO session test"
            r1.<init>(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.test.AbstractDaoSessionTest.setUp():void");
    }
}
