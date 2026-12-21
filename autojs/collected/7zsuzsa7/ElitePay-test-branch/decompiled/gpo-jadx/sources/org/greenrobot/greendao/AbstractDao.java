package org.greenrobot.greendao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.identityscope.IdentityScope;
import org.greenrobot.greendao.identityscope.IdentityScopeLong;
import org.greenrobot.greendao.internal.DaoConfig;
import org.greenrobot.greendao.internal.TableStatements;
import org.greenrobot.greendao.rx.RxDao;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractDao<T, K> {
    protected final DaoConfig config;
    protected final Database db;
    protected final IdentityScope<K, T> identityScope;
    protected final IdentityScopeLong<T> identityScopeLong;
    protected final boolean isStandardSQLite;
    protected final int pkOrdinal;
    private volatile RxDao<T, K> rxDao;
    private volatile RxDao<T, K> rxDaoPlain;
    protected final AbstractDaoSession session;
    protected final TableStatements statements;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void attachEntity(T r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.attachEntity(java.lang.Object):void");
    }

    protected abstract void bindValues(SQLiteStatement sQLiteStatement, T t);

    protected abstract void bindValues(DatabaseStatement databaseStatement, T t);

    protected abstract K getKey(T t);

    protected abstract boolean hasKey(T t);

    protected abstract boolean isEntityUpdateable();

    protected abstract T readEntity(Cursor cursor, int i);

    protected abstract void readEntity(Cursor cursor, T t, int i);

    protected abstract K readKey(Cursor cursor, int i);

    protected abstract K updateKeyAfterInsert(T t, long j);

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AbstractDao(org.greenrobot.greendao.internal.DaoConfig r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.<init>(org.greenrobot.greendao.internal.DaoConfig):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AbstractDao(org.greenrobot.greendao.internal.DaoConfig r2, org.greenrobot.greendao.AbstractDaoSession r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.config = r2
            r1.session = r3
            org.greenrobot.greendao.database.Database r3 = r2.db
            r1.db = r3
            java.lang.Object r3 = r3.getRawDatabase()
            boolean r3 = r3 instanceof android.database.sqlite.SQLiteDatabase
            r1.isStandardSQLite = r3
            org.greenrobot.greendao.identityscope.IdentityScope r3 = r2.getIdentityScope()
            r1.identityScope = r3
            boolean r0 = r3 instanceof org.greenrobot.greendao.identityscope.IdentityScopeLong
            if (r0 == 0) goto L27
            org.greenrobot.greendao.identityscope.IdentityScopeLong r3 = (org.greenrobot.greendao.identityscope.IdentityScopeLong) r3
            r1.identityScopeLong = r3
            goto L2a
        L27:
            r3 = 0
            r1.identityScopeLong = r3
        L2a:
            org.greenrobot.greendao.internal.TableStatements r3 = r2.statements
            r1.statements = r3
            org.greenrobot.greendao.Property r3 = r2.pkProperty
            if (r3 == 0) goto L37
            org.greenrobot.greendao.Property r2 = r2.pkProperty
            int r2 = r2.ordinal
            goto L38
        L37:
            r2 = -1
        L38:
            r1.pkOrdinal = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.<init>(org.greenrobot.greendao.internal.DaoConfig, org.greenrobot.greendao.AbstractDaoSession):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.AbstractDaoSession getSession() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.AbstractDaoSession r0 = r1.session
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.getSession():org.greenrobot.greendao.AbstractDaoSession");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    org.greenrobot.greendao.internal.TableStatements getStatements() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.internal.DaoConfig r0 = r1.config
            org.greenrobot.greendao.internal.TableStatements r0 = r0.statements
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.getStatements():org.greenrobot.greendao.internal.TableStatements");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String getTablename() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.internal.DaoConfig r0 = r1.config
            java.lang.String r0 = r0.tablename
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.getTablename():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.Property[] getProperties() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.internal.DaoConfig r0 = r1.config
            org.greenrobot.greendao.Property[] r0 = r0.properties
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.getProperties():org.greenrobot.greendao.Property[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.Property getPkProperty() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.internal.DaoConfig r0 = r1.config
            org.greenrobot.greendao.Property r0 = r0.pkProperty
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.getPkProperty():org.greenrobot.greendao.Property");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String[] getAllColumns() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.internal.DaoConfig r0 = r1.config
            java.lang.String[] r0 = r0.allColumns
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.getAllColumns():java.lang.String[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String[] getPkColumns() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.internal.DaoConfig r0 = r1.config
            java.lang.String[] r0 = r0.pkColumns
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.getPkColumns():java.lang.String[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String[] getNonPkColumns() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.internal.DaoConfig r0 = r1.config
            java.lang.String[] r0 = r0.nonPkColumns
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.getNonPkColumns():java.lang.String[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public T load(K r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.assertSinglePk()
            if (r4 != 0) goto Lc
            r4 = 0
            return r4
        Lc:
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r0 = r3.identityScope
            if (r0 == 0) goto L17
            java.lang.Object r0 = r0.get(r4)
            if (r0 == 0) goto L17
            return r0
        L17:
            org.greenrobot.greendao.internal.TableStatements r0 = r3.statements
            java.lang.String r0 = r0.getSelectByKey()
            r1 = 1
            java.lang.String[] r1 = new java.lang.String[r1]
            r2 = 0
            java.lang.String r4 = r4.toString()
            r1[r2] = r4
            org.greenrobot.greendao.database.Database r4 = r3.db
            android.database.Cursor r4 = r4.rawQuery(r0, r1)
            java.lang.Object r4 = r3.loadUniqueAndCloseCursor(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.load(java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public T loadByRowId(long r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            java.lang.String[] r0 = new java.lang.String[r0]
            r1 = 0
            java.lang.String r3 = java.lang.Long.toString(r3)
            r0[r1] = r3
            org.greenrobot.greendao.database.Database r3 = r2.db
            org.greenrobot.greendao.internal.TableStatements r4 = r2.statements
            java.lang.String r4 = r4.getSelectByRowId()
            android.database.Cursor r3 = r3.rawQuery(r4, r0)
            java.lang.Object r3 = r2.loadUniqueAndCloseCursor(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.loadByRowId(long):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected T loadUniqueAndCloseCursor(android.database.Cursor r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r1.loadUnique(r2)     // Catch: java.lang.Throwable -> Ld
            r2.close()
            return r0
        Ld:
            r0 = move-exception
            r2.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.loadUniqueAndCloseCursor(android.database.Cursor):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected T loadUnique(android.database.Cursor r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.moveToFirst()
            if (r0 != 0) goto Ld
            r4 = 0
            return r4
        Ld:
            boolean r0 = r4.isLast()
            if (r0 == 0) goto L1a
            r0 = 0
            r1 = 1
            java.lang.Object r4 = r3.loadCurrent(r4, r0, r1)
            return r4
        L1a:
            org.greenrobot.greendao.DaoException r0 = new org.greenrobot.greendao.DaoException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected unique result, but count was "
            r1.<init>(r2)
            int r4 = r4.getCount()
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.loadUnique(android.database.Cursor):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<T> loadAll() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.database.Database r0 = r3.db
            org.greenrobot.greendao.internal.TableStatements r1 = r3.statements
            java.lang.String r1 = r1.getSelectAll()
            r2 = 0
            android.database.Cursor r0 = r0.rawQuery(r1, r2)
            java.util.List r0 = r3.loadAllAndCloseCursor(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.loadAll():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean detach(T r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r0 = r2.identityScope
            if (r0 == 0) goto L14
            java.lang.Object r0 = r2.getKeyVerified(r3)
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r1 = r2.identityScope
            boolean r3 = r1.detach(r0, r3)
            return r3
        L14:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.detach(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void detachAll() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r0 = r1.identityScope
            if (r0 == 0) goto Lc
            r0.clear()
        Lc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.detachAll():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected java.util.List<T> loadAllAndCloseCursor(android.database.Cursor r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r0 = r1.loadAllFromCursor(r2)     // Catch: java.lang.Throwable -> Ld
            r2.close()
            return r0
        Ld:
            r0 = move-exception
            r2.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.loadAllAndCloseCursor(android.database.Cursor):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void insertInTx(java.lang.Iterable<T> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isEntityUpdateable()
            r1.insertInTx(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.insertInTx(java.lang.Iterable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void insertInTx(T... r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r2 = java.util.Arrays.asList(r2)
            boolean r0 = r1.isEntityUpdateable()
            r1.insertInTx(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.insertInTx(java.lang.Object[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void insertInTx(java.lang.Iterable<T> r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.internal.TableStatements r0 = r1.statements
            org.greenrobot.greendao.database.DatabaseStatement r0 = r0.getInsertStatement()
            r1.executeInsertInTx(r0, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.insertInTx(java.lang.Iterable, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void insertOrReplaceInTx(java.lang.Iterable<T> r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.internal.TableStatements r0 = r1.statements
            org.greenrobot.greendao.database.DatabaseStatement r0 = r0.getInsertOrReplaceStatement()
            r1.executeInsertInTx(r0, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.insertOrReplaceInTx(java.lang.Iterable, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void insertOrReplaceInTx(java.lang.Iterable<T> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isEntityUpdateable()
            r1.insertOrReplaceInTx(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.insertOrReplaceInTx(java.lang.Iterable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void insertOrReplaceInTx(T... r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r2 = java.util.Arrays.asList(r2)
            boolean r0 = r1.isEntityUpdateable()
            r1.insertOrReplaceInTx(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.insertOrReplaceInTx(java.lang.Object[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void executeInsertInTx(org.greenrobot.greendao.database.DatabaseStatement r6, java.lang.Iterable<T> r7, boolean r8) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.database.Database r0 = r5.db
            r0.beginTransaction()
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L7a
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r0 = r5.identityScope     // Catch: java.lang.Throwable -> L77
            if (r0 == 0) goto L12
            r0.lock()     // Catch: java.lang.Throwable -> L77
        L12:
            boolean r0 = r5.isStandardSQLite     // Catch: java.lang.Throwable -> L6e
            r1 = 0
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r6.getRawStatement()     // Catch: java.lang.Throwable -> L6e
            android.database.sqlite.SQLiteStatement r0 = (android.database.sqlite.SQLiteStatement) r0     // Catch: java.lang.Throwable -> L6e
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L6e
        L21:
            boolean r2 = r7.hasNext()     // Catch: java.lang.Throwable -> L6e
            if (r2 == 0) goto L5b
            java.lang.Object r2 = r7.next()     // Catch: java.lang.Throwable -> L6e
            r5.bindValues(r0, r2)     // Catch: java.lang.Throwable -> L6e
            if (r8 == 0) goto L38
            long r3 = r0.executeInsert()     // Catch: java.lang.Throwable -> L6e
            r5.updateKeyAfterInsertAndAttach(r2, r3, r1)     // Catch: java.lang.Throwable -> L6e
            goto L21
        L38:
            r0.execute()     // Catch: java.lang.Throwable -> L6e
            goto L21
        L3c:
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L6e
        L40:
            boolean r0 = r7.hasNext()     // Catch: java.lang.Throwable -> L6e
            if (r0 == 0) goto L5b
            java.lang.Object r0 = r7.next()     // Catch: java.lang.Throwable -> L6e
            r5.bindValues(r6, r0)     // Catch: java.lang.Throwable -> L6e
            if (r8 == 0) goto L57
            long r2 = r6.executeInsert()     // Catch: java.lang.Throwable -> L6e
            r5.updateKeyAfterInsertAndAttach(r0, r2, r1)     // Catch: java.lang.Throwable -> L6e
            goto L40
        L57:
            r6.execute()     // Catch: java.lang.Throwable -> L6e
            goto L40
        L5b:
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r7 = r5.identityScope     // Catch: java.lang.Throwable -> L77
            if (r7 == 0) goto L62
            r7.unlock()     // Catch: java.lang.Throwable -> L77
        L62:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L77
            org.greenrobot.greendao.database.Database r6 = r5.db     // Catch: java.lang.Throwable -> L7a
            r6.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L7a
            org.greenrobot.greendao.database.Database r6 = r5.db
            r6.endTransaction()
            return
        L6e:
            r7 = move-exception
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r8 = r5.identityScope     // Catch: java.lang.Throwable -> L77
            if (r8 == 0) goto L76
            r8.unlock()     // Catch: java.lang.Throwable -> L77
        L76:
            throw r7     // Catch: java.lang.Throwable -> L77
        L77:
            r7 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L77
            throw r7     // Catch: java.lang.Throwable -> L7a
        L7a:
            r6 = move-exception
            org.greenrobot.greendao.database.Database r7 = r5.db
            r7.endTransaction()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.executeInsertInTx(org.greenrobot.greendao.database.DatabaseStatement, java.lang.Iterable, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public long insert(T r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.internal.TableStatements r0 = r2.statements
            org.greenrobot.greendao.database.DatabaseStatement r0 = r0.getInsertStatement()
            r1 = 1
            long r0 = r2.executeInsert(r3, r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.insert(java.lang.Object):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public long insertWithoutSettingPk(T r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.internal.TableStatements r0 = r2.statements
            org.greenrobot.greendao.database.DatabaseStatement r0 = r0.getInsertOrReplaceStatement()
            r1 = 0
            long r0 = r2.executeInsert(r3, r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.insertWithoutSettingPk(java.lang.Object):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public long insertOrReplace(T r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.internal.TableStatements r0 = r2.statements
            org.greenrobot.greendao.database.DatabaseStatement r0 = r0.getInsertOrReplaceStatement()
            r1 = 1
            long r0 = r2.executeInsert(r3, r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.insertOrReplace(java.lang.Object):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private long executeInsert(T r3, org.greenrobot.greendao.database.DatabaseStatement r4, boolean r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.database.Database r0 = r2.db
            boolean r0 = r0.isDbLockedByCurrentThread()
            if (r0 == 0) goto L12
            long r0 = r2.insertInsideTx(r3, r4)
            goto L25
        L12:
            org.greenrobot.greendao.database.Database r0 = r2.db
            r0.beginTransaction()
            long r0 = r2.insertInsideTx(r3, r4)     // Catch: java.lang.Throwable -> L2c
            org.greenrobot.greendao.database.Database r4 = r2.db     // Catch: java.lang.Throwable -> L2c
            r4.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L2c
            org.greenrobot.greendao.database.Database r4 = r2.db
            r4.endTransaction()
        L25:
            if (r5 == 0) goto L2b
            r4 = 1
            r2.updateKeyAfterInsertAndAttach(r3, r0, r4)
        L2b:
            return r0
        L2c:
            r3 = move-exception
            org.greenrobot.greendao.database.Database r4 = r2.db
            r4.endTransaction()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.executeInsert(java.lang.Object, org.greenrobot.greendao.database.DatabaseStatement, boolean):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private long insertInsideTx(T r3, org.greenrobot.greendao.database.DatabaseStatement r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r4)
            boolean r0 = r2.isStandardSQLite     // Catch: java.lang.Throwable -> L22
            if (r0 == 0) goto L19
            java.lang.Object r0 = r4.getRawStatement()     // Catch: java.lang.Throwable -> L22
            android.database.sqlite.SQLiteStatement r0 = (android.database.sqlite.SQLiteStatement) r0     // Catch: java.lang.Throwable -> L22
            r2.bindValues(r0, r3)     // Catch: java.lang.Throwable -> L22
            long r0 = r0.executeInsert()     // Catch: java.lang.Throwable -> L22
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L22
            return r0
        L19:
            r2.bindValues(r4, r3)     // Catch: java.lang.Throwable -> L22
            long r0 = r4.executeInsert()     // Catch: java.lang.Throwable -> L22
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L22
            return r0
        L22:
            r3 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L22
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.insertInsideTx(java.lang.Object, org.greenrobot.greendao.database.DatabaseStatement):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void updateKeyAfterInsertAndAttach(T r3, long r4, boolean r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -1
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 == 0) goto L13
            java.lang.Object r4 = r2.updateKeyAfterInsert(r3, r4)
            r2.attachEntity(r4, r3, r6)
            goto L18
        L13:
            java.lang.String r3 = "Could not insert row (executeInsert returned -1)"
            org.greenrobot.greendao.DaoLog.w(r3)
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.updateKeyAfterInsertAndAttach(java.lang.Object, long, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void save(T r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.hasKey(r2)
            if (r0 == 0) goto Lf
            r1.update(r2)
            goto L12
        Lf:
            r1.insert(r2)
        L12:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.save(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void saveInTx(T... r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r2 = java.util.Arrays.asList(r2)
            r1.saveInTx(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.saveInTx(java.lang.Object[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void saveInTx(java.lang.Iterable<T> r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Iterator r0 = r5.iterator()
            r1 = 0
            r2 = r1
        Lb:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L21
            java.lang.Object r3 = r0.next()
            boolean r3 = r4.hasKey(r3)
            if (r3 == 0) goto L1e
            int r1 = r1 + 1
            goto Lb
        L1e:
            int r2 = r2 + 1
            goto Lb
        L21:
            if (r1 <= 0) goto L68
            if (r2 <= 0) goto L68
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r2)
            java.util.Iterator r5 = r5.iterator()
        L33:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L4b
            java.lang.Object r2 = r5.next()
            boolean r3 = r4.hasKey(r2)
            if (r3 == 0) goto L47
            r0.add(r2)
            goto L33
        L47:
            r1.add(r2)
            goto L33
        L4b:
            org.greenrobot.greendao.database.Database r5 = r4.db
            r5.beginTransaction()
            r4.updateInTx(r0)     // Catch: java.lang.Throwable -> L61
            r4.insertInTx(r1)     // Catch: java.lang.Throwable -> L61
            org.greenrobot.greendao.database.Database r5 = r4.db     // Catch: java.lang.Throwable -> L61
            r5.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L61
            org.greenrobot.greendao.database.Database r5 = r4.db
            r5.endTransaction()
            goto L73
        L61:
            r5 = move-exception
            org.greenrobot.greendao.database.Database r0 = r4.db
            r0.endTransaction()
            throw r5
        L68:
            if (r2 <= 0) goto L6e
            r4.insertInTx(r5)
            goto L73
        L6e:
            if (r1 <= 0) goto L73
            r4.updateInTx(r5)
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.saveInTx(java.lang.Iterable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected java.util.List<T> loadAllFromCursor(android.database.Cursor r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r7.getCount()
            if (r0 != 0) goto L11
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            return r7
        L11:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            boolean r2 = r7 instanceof android.database.CrossProcessCursor
            r3 = 0
            if (r2 == 0) goto L52
            r2 = r7
            android.database.CrossProcessCursor r2 = (android.database.CrossProcessCursor) r2
            android.database.CursorWindow r2 = r2.getWindow()
            if (r2 == 0) goto L53
            int r4 = r2.getNumRows()
            if (r4 != r0) goto L31
            org.greenrobot.greendao.internal.FastCursor r7 = new org.greenrobot.greendao.internal.FastCursor
            r7.<init>(r2)
            r4 = 1
            goto L54
        L31:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Window vs. result size: "
            r4.<init>(r5)
            int r5 = r2.getNumRows()
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = "/"
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            org.greenrobot.greendao.DaoLog.d(r4)
            goto L53
        L52:
            r2 = 0
        L53:
            r4 = r3
        L54:
            boolean r5 = r7.moveToFirst()
            if (r5 == 0) goto L90
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r5 = r6.identityScope
            if (r5 == 0) goto L66
            r5.lock()
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r5 = r6.identityScope
            r5.reserveRoom(r0)
        L66:
            if (r4 != 0) goto L72
            if (r2 == 0) goto L72
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r0 = r6.identityScope     // Catch: java.lang.Throwable -> L87
            if (r0 == 0) goto L72
            r6.loadAllUnlockOnWindowBounds(r7, r2, r1)     // Catch: java.lang.Throwable -> L87
            goto L7f
        L72:
            java.lang.Object r0 = r6.loadCurrent(r7, r3, r3)     // Catch: java.lang.Throwable -> L87
            r1.add(r0)     // Catch: java.lang.Throwable -> L87
            boolean r0 = r7.moveToNext()     // Catch: java.lang.Throwable -> L87
            if (r0 != 0) goto L72
        L7f:
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r7 = r6.identityScope
            if (r7 == 0) goto L90
            r7.unlock()
            goto L90
        L87:
            r7 = move-exception
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r0 = r6.identityScope
            if (r0 == 0) goto L8f
            r0.unlock()
        L8f:
            throw r7
        L90:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.loadAllFromCursor(android.database.Cursor):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void loadAllUnlockOnWindowBounds(android.database.Cursor r4, android.database.CursorWindow r5, java.util.List<T> r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.getStartPosition()
            int r5 = r5.getNumRows()
            int r0 = r0 + r5
            r5 = 0
            r1 = r5
        L10:
            java.lang.Object r2 = r3.loadCurrent(r4, r5, r5)
            r6.add(r2)
            int r2 = r1 + 1
            if (r2 < r0) goto L2d
            android.database.CursorWindow r0 = r3.moveToNextUnlocked(r4)
            if (r0 != 0) goto L22
            goto L33
        L22:
            int r2 = r0.getStartPosition()
            int r0 = r0.getNumRows()
            int r2 = r2 + r0
            r0 = r2
            goto L34
        L2d:
            boolean r2 = r4.moveToNext()
            if (r2 != 0) goto L34
        L33:
            return
        L34:
            int r1 = r1 + 2
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.loadAllUnlockOnWindowBounds(android.database.Cursor, android.database.CursorWindow, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private android.database.CursorWindow moveToNextUnlocked(android.database.Cursor r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r0 = r1.identityScope
            r0.unlock()
            boolean r0 = r2.moveToNext()     // Catch: java.lang.Throwable -> L23
            if (r0 == 0) goto L1c
            android.database.CrossProcessCursor r2 = (android.database.CrossProcessCursor) r2     // Catch: java.lang.Throwable -> L23
            android.database.CursorWindow r2 = r2.getWindow()     // Catch: java.lang.Throwable -> L23
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r0 = r1.identityScope
            r0.lock()
            return r2
        L1c:
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r2 = r1.identityScope
            r2.lock()
            r2 = 0
            return r2
        L23:
            r2 = move-exception
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r0 = r1.identityScope
            r0.lock()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.moveToNextUnlocked(android.database.Cursor):android.database.CursorWindow");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final T loadCurrent(android.database.Cursor r4, int r5, boolean r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.identityscope.IdentityScopeLong<T> r0 = r3.identityScopeLong
            r1 = 0
            if (r0 == 0) goto L42
            if (r5 == 0) goto L16
            int r0 = r3.pkOrdinal
            int r0 = r0 + r5
            boolean r0 = r4.isNull(r0)
            if (r0 == 0) goto L16
            return r1
        L16:
            int r0 = r3.pkOrdinal
            int r0 = r0 + r5
            long r0 = r4.getLong(r0)
            org.greenrobot.greendao.identityscope.IdentityScopeLong<T> r2 = r3.identityScopeLong
            if (r6 == 0) goto L26
            java.lang.Object r2 = r2.get2(r0)
            goto L2a
        L26:
            java.lang.Object r2 = r2.get2NoLock(r0)
        L2a:
            if (r2 == 0) goto L2d
            return r2
        L2d:
            java.lang.Object r4 = r3.readEntity(r4, r5)
            r3.attachEntity(r4)
            if (r6 == 0) goto L3c
            org.greenrobot.greendao.identityscope.IdentityScopeLong<T> r5 = r3.identityScopeLong
            r5.put2(r0, r4)
            goto L41
        L3c:
            org.greenrobot.greendao.identityscope.IdentityScopeLong<T> r5 = r3.identityScopeLong
            r5.put2NoLock(r0, r4)
        L41:
            return r4
        L42:
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r0 = r3.identityScope
            if (r0 == 0) goto L67
            java.lang.Object r0 = r3.readKey(r4, r5)
            if (r5 == 0) goto L4f
            if (r0 != 0) goto L4f
            return r1
        L4f:
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r1 = r3.identityScope
            if (r6 == 0) goto L58
            java.lang.Object r1 = r1.get(r0)
            goto L5c
        L58:
            java.lang.Object r1 = r1.getNoLock(r0)
        L5c:
            if (r1 == 0) goto L5f
            return r1
        L5f:
            java.lang.Object r4 = r3.readEntity(r4, r5)
            r3.attachEntity(r0, r4, r6)
            return r4
        L67:
            if (r5 == 0) goto L70
            java.lang.Object r6 = r3.readKey(r4, r5)
            if (r6 != 0) goto L70
            return r1
        L70:
            java.lang.Object r4 = r3.readEntity(r4, r5)
            r3.attachEntity(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.loadCurrent(android.database.Cursor, int, boolean):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final <O> O loadCurrentOther(org.greenrobot.greendao.AbstractDao<O, ?> r2, android.database.Cursor r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            java.lang.Object r2 = r2.loadCurrent(r3, r4, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.loadCurrentOther(org.greenrobot.greendao.AbstractDao, android.database.Cursor, int):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<T> queryRaw(java.lang.String r4, java.lang.String... r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.database.Database r0 = r3.db
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            org.greenrobot.greendao.internal.TableStatements r2 = r3.statements
            java.lang.String r2 = r2.getSelectAll()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            android.database.Cursor r4 = r0.rawQuery(r4, r5)
            java.util.List r4 = r3.loadAllAndCloseCursor(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.queryRaw(java.lang.String, java.lang.String[]):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.Query<T> queryRawCreate(java.lang.String r2, java.lang.Object... r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r3 = java.util.Arrays.asList(r3)
            org.greenrobot.greendao.query.Query r2 = r1.queryRawCreateListArgs(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.queryRawCreate(java.lang.String, java.lang.Object[]):org.greenrobot.greendao.query.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.Query<T> queryRawCreateListArgs(java.lang.String r3, java.util.Collection<java.lang.Object> r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            org.greenrobot.greendao.internal.TableStatements r1 = r2.statements
            java.lang.String r1 = r1.getSelectAll()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r3 = r3.toString()
            java.lang.Object[] r4 = r4.toArray()
            org.greenrobot.greendao.query.Query r3 = org.greenrobot.greendao.query.Query.internalCreate(r2, r3, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.queryRawCreateListArgs(java.lang.String, java.util.Collection):org.greenrobot.greendao.query.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void deleteAll() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.database.Database r0 = r3.db
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "DELETE FROM '"
            r1.<init>(r2)
            org.greenrobot.greendao.internal.DaoConfig r2 = r3.config
            java.lang.String r2 = r2.tablename
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = "'"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.execSQL(r1)
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r0 = r3.identityScope
            if (r0 == 0) goto L2a
            r0.clear()
        L2a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.deleteAll():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void delete(T r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.assertSinglePk()
            java.lang.Object r2 = r1.getKeyVerified(r2)
            r1.deleteByKey(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.delete(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void deleteByKey(K r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.assertSinglePk()
            org.greenrobot.greendao.internal.TableStatements r0 = r2.statements
            org.greenrobot.greendao.database.DatabaseStatement r0 = r0.getDeleteStatement()
            org.greenrobot.greendao.database.Database r1 = r2.db
            boolean r1 = r1.isDbLockedByCurrentThread()
            if (r1 == 0) goto L1f
            monitor-enter(r0)
            r2.deleteByKeyInsideSynchronized(r3, r0)     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            goto L33
        L1c:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            throw r3
        L1f:
            org.greenrobot.greendao.database.Database r1 = r2.db
            r1.beginTransaction()
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L3e
            r2.deleteByKeyInsideSynchronized(r3, r0)     // Catch: java.lang.Throwable -> L3b
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3b
            org.greenrobot.greendao.database.Database r0 = r2.db     // Catch: java.lang.Throwable -> L3e
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L3e
            org.greenrobot.greendao.database.Database r0 = r2.db
            r0.endTransaction()
        L33:
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r0 = r2.identityScope
            if (r0 == 0) goto L3a
            r0.remove(r3)
        L3a:
            return
        L3b:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3b
            throw r3     // Catch: java.lang.Throwable -> L3e
        L3e:
            r3 = move-exception
            org.greenrobot.greendao.database.Database r0 = r2.db
            r0.endTransaction()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.deleteByKey(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void deleteByKeyInsideSynchronized(K r5, org.greenrobot.greendao.database.DatabaseStatement r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5 instanceof java.lang.Long
            r1 = 1
            if (r0 == 0) goto L14
            java.lang.Long r5 = (java.lang.Long) r5
            long r2 = r5.longValue()
            r6.bindLong(r1, r2)
            goto L1d
        L14:
            if (r5 == 0) goto L21
            java.lang.String r5 = r5.toString()
            r6.bindString(r1, r5)
        L1d:
            r6.execute()
            return
        L21:
            org.greenrobot.greendao.DaoException r5 = new org.greenrobot.greendao.DaoException
            java.lang.String r6 = "Cannot delete entity, key is null"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.deleteByKeyInsideSynchronized(java.lang.Object, org.greenrobot.greendao.database.DatabaseStatement):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void deleteInTxInternal(java.lang.Iterable<T> r4, java.lang.Iterable<K> r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.assertSinglePk()
            org.greenrobot.greendao.internal.TableStatements r0 = r3.statements
            org.greenrobot.greendao.database.DatabaseStatement r0 = r0.getDeleteStatement()
            org.greenrobot.greendao.database.Database r1 = r3.db
            r1.beginTransaction()
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L81
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r1 = r3.identityScope     // Catch: java.lang.Throwable -> L7e
            if (r1 == 0) goto L21
            r1.lock()     // Catch: java.lang.Throwable -> L7e
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L7e
            r1.<init>()     // Catch: java.lang.Throwable -> L7e
            goto L22
        L21:
            r1 = 0
        L22:
            if (r4 == 0) goto L41
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L3f
        L28:
            boolean r2 = r4.hasNext()     // Catch: java.lang.Throwable -> L3f
            if (r2 == 0) goto L41
            java.lang.Object r2 = r4.next()     // Catch: java.lang.Throwable -> L3f
            java.lang.Object r2 = r3.getKeyVerified(r2)     // Catch: java.lang.Throwable -> L3f
            r3.deleteByKeyInsideSynchronized(r2, r0)     // Catch: java.lang.Throwable -> L3f
            if (r1 == 0) goto L28
            r1.add(r2)     // Catch: java.lang.Throwable -> L3f
            goto L28
        L3f:
            r4 = move-exception
            goto L5a
        L41:
            if (r5 == 0) goto L62
            java.util.Iterator r4 = r5.iterator()     // Catch: java.lang.Throwable -> L3f
        L47:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L3f
            if (r5 == 0) goto L62
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L3f
            r3.deleteByKeyInsideSynchronized(r5, r0)     // Catch: java.lang.Throwable -> L3f
            if (r1 == 0) goto L47
            r1.add(r5)     // Catch: java.lang.Throwable -> L3f
            goto L47
        L5a:
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r5 = r3.identityScope     // Catch: java.lang.Throwable -> L7e
            if (r5 == 0) goto L61
            r5.unlock()     // Catch: java.lang.Throwable -> L7e
        L61:
            throw r4     // Catch: java.lang.Throwable -> L7e
        L62:
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r4 = r3.identityScope     // Catch: java.lang.Throwable -> L7e
            if (r4 == 0) goto L69
            r4.unlock()     // Catch: java.lang.Throwable -> L7e
        L69:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L7e
            org.greenrobot.greendao.database.Database r4 = r3.db     // Catch: java.lang.Throwable -> L81
            r4.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L81
            if (r1 == 0) goto L78
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r4 = r3.identityScope     // Catch: java.lang.Throwable -> L81
            if (r4 == 0) goto L78
            r4.remove(r1)     // Catch: java.lang.Throwable -> L81
        L78:
            org.greenrobot.greendao.database.Database r4 = r3.db
            r4.endTransaction()
            return
        L7e:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L7e
            throw r4     // Catch: java.lang.Throwable -> L81
        L81:
            r4 = move-exception
            org.greenrobot.greendao.database.Database r5 = r3.db
            r5.endTransaction()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.deleteInTxInternal(java.lang.Iterable, java.lang.Iterable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void deleteInTx(java.lang.Iterable<T> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.deleteInTxInternal(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.deleteInTx(java.lang.Iterable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void deleteInTx(T... r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r2 = java.util.Arrays.asList(r2)
            r0 = 0
            r1.deleteInTxInternal(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.deleteInTx(java.lang.Object[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void deleteByKeyInTx(java.lang.Iterable<K> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.deleteInTxInternal(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.deleteByKeyInTx(java.lang.Iterable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void deleteByKeyInTx(K... r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.util.List r2 = java.util.Arrays.asList(r2)
            r1.deleteInTxInternal(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.deleteByKeyInTx(java.lang.Object[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void refresh(T r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Expected unique result, but count was "
            java.lang.String r1 = "Entity does not exist in the database anymore: "
            r8.assertSinglePk()
            java.lang.Object r2 = r8.getKeyVerified(r9)
            org.greenrobot.greendao.internal.TableStatements r3 = r8.statements
            java.lang.String r3 = r3.getSelectByKey()
            r4 = 1
            java.lang.String[] r5 = new java.lang.String[r4]
            java.lang.String r6 = r2.toString()
            r7 = 0
            r5[r7] = r6
            org.greenrobot.greendao.database.Database r6 = r8.db
            android.database.Cursor r3 = r6.rawQuery(r3, r5)
            boolean r5 = r3.moveToFirst()     // Catch: java.lang.Throwable -> L74
            if (r5 == 0) goto L53
            boolean r1 = r3.isLast()     // Catch: java.lang.Throwable -> L74
            if (r1 == 0) goto L3c
            r8.readEntity(r3, r9, r7)     // Catch: java.lang.Throwable -> L74
            r8.attachEntity(r2, r9, r4)     // Catch: java.lang.Throwable -> L74
            r3.close()
            return
        L3c:
            org.greenrobot.greendao.DaoException r9 = new org.greenrobot.greendao.DaoException     // Catch: java.lang.Throwable -> L74
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L74
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L74
            int r0 = r3.getCount()     // Catch: java.lang.Throwable -> L74
            java.lang.StringBuilder r0 = r1.append(r0)     // Catch: java.lang.Throwable -> L74
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L74
            r9.<init>(r0)     // Catch: java.lang.Throwable -> L74
            throw r9     // Catch: java.lang.Throwable -> L74
        L53:
            org.greenrobot.greendao.DaoException r0 = new org.greenrobot.greendao.DaoException     // Catch: java.lang.Throwable -> L74
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L74
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L74
            java.lang.Class r9 = r9.getClass()     // Catch: java.lang.Throwable -> L74
            java.lang.StringBuilder r9 = r4.append(r9)     // Catch: java.lang.Throwable -> L74
            java.lang.String r1 = " with key "
            java.lang.StringBuilder r9 = r9.append(r1)     // Catch: java.lang.Throwable -> L74
            java.lang.StringBuilder r9 = r9.append(r2)     // Catch: java.lang.Throwable -> L74
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> L74
            r0.<init>(r9)     // Catch: java.lang.Throwable -> L74
            throw r0     // Catch: java.lang.Throwable -> L74
        L74:
            r9 = move-exception
            r3.close()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.refresh(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void update(T r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.assertSinglePk()
            org.greenrobot.greendao.internal.TableStatements r0 = r3.statements
            org.greenrobot.greendao.database.DatabaseStatement r0 = r0.getUpdateStatement()
            org.greenrobot.greendao.database.Database r1 = r3.db
            boolean r1 = r1.isDbLockedByCurrentThread()
            r2 = 1
            if (r1 == 0) goto L2e
            monitor-enter(r0)
            boolean r1 = r3.isStandardSQLite     // Catch: java.lang.Throwable -> L2b
            if (r1 == 0) goto L26
            java.lang.Object r1 = r0.getRawStatement()     // Catch: java.lang.Throwable -> L2b
            android.database.sqlite.SQLiteStatement r1 = (android.database.sqlite.SQLiteStatement) r1     // Catch: java.lang.Throwable -> L2b
            r3.updateInsideSynchronized(r4, r1, r2)     // Catch: java.lang.Throwable -> L2b
            goto L29
        L26:
            r3.updateInsideSynchronized(r4, r0, r2)     // Catch: java.lang.Throwable -> L2b
        L29:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2b
            goto L42
        L2b:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2b
            throw r4
        L2e:
            org.greenrobot.greendao.database.Database r1 = r3.db
            r1.beginTransaction()
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L46
            r3.updateInsideSynchronized(r4, r0, r2)     // Catch: java.lang.Throwable -> L43
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L43
            org.greenrobot.greendao.database.Database r4 = r3.db     // Catch: java.lang.Throwable -> L46
            r4.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L46
            org.greenrobot.greendao.database.Database r4 = r3.db
            r4.endTransaction()
        L42:
            return
        L43:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L43
            throw r4     // Catch: java.lang.Throwable -> L46
        L46:
            r4 = move-exception
            org.greenrobot.greendao.database.Database r0 = r3.db
            r0.endTransaction()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.update(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.QueryBuilder<T> queryBuilder() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.query.QueryBuilder r0 = org.greenrobot.greendao.query.QueryBuilder.internalCreate(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.queryBuilder():org.greenrobot.greendao.query.QueryBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void updateInsideSynchronized(T r5, org.greenrobot.greendao.database.DatabaseStatement r6, boolean r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.bindValues(r6, r5)
            org.greenrobot.greendao.internal.DaoConfig r0 = r4.config
            java.lang.String[] r0 = r0.allColumns
            int r0 = r0.length
            int r0 = r0 + 1
            java.lang.Object r1 = r4.getKey(r5)
            boolean r2 = r1 instanceof java.lang.Long
            if (r2 == 0) goto L22
            r2 = r1
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
            r6.bindLong(r0, r2)
            goto L2b
        L22:
            if (r1 == 0) goto L32
            java.lang.String r2 = r1.toString()
            r6.bindString(r0, r2)
        L2b:
            r6.execute()
            r4.attachEntity(r1, r5, r7)
            return
        L32:
            org.greenrobot.greendao.DaoException r5 = new org.greenrobot.greendao.DaoException
            java.lang.String r6 = "Cannot update entity without key - was it inserted before?"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.updateInsideSynchronized(java.lang.Object, org.greenrobot.greendao.database.DatabaseStatement, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void updateInsideSynchronized(T r5, android.database.sqlite.SQLiteStatement r6, boolean r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.bindValues(r6, r5)
            org.greenrobot.greendao.internal.DaoConfig r0 = r4.config
            java.lang.String[] r0 = r0.allColumns
            int r0 = r0.length
            int r0 = r0 + 1
            java.lang.Object r1 = r4.getKey(r5)
            boolean r2 = r1 instanceof java.lang.Long
            if (r2 == 0) goto L22
            r2 = r1
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
            r6.bindLong(r0, r2)
            goto L2b
        L22:
            if (r1 == 0) goto L32
            java.lang.String r2 = r1.toString()
            r6.bindString(r0, r2)
        L2b:
            r6.execute()
            r4.attachEntity(r1, r5, r7)
            return
        L32:
            org.greenrobot.greendao.DaoException r5 = new org.greenrobot.greendao.DaoException
            java.lang.String r6 = "Cannot update entity without key - was it inserted before?"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.updateInsideSynchronized(java.lang.Object, android.database.sqlite.SQLiteStatement, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final void attachEntity(K r2, T r3, boolean r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.attachEntity(r3)
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r0 = r1.identityScope
            if (r0 == 0) goto L17
            if (r2 == 0) goto L17
            if (r4 == 0) goto L14
            r0.put(r2, r3)
            goto L17
        L14:
            r0.putNoLock(r2, r3)
        L17:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.attachEntity(java.lang.Object, java.lang.Object, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void updateInTx(java.lang.Iterable<T> r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.internal.TableStatements r0 = r4.statements
            org.greenrobot.greendao.database.DatabaseStatement r0 = r0.getUpdateStatement()
            org.greenrobot.greendao.database.Database r1 = r4.db
            r1.beginTransaction()
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L67 java.lang.RuntimeException -> L6e
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r1 = r4.identityScope     // Catch: java.lang.Throwable -> L64
            if (r1 == 0) goto L18
            r1.lock()     // Catch: java.lang.Throwable -> L64
        L18:
            boolean r1 = r4.isStandardSQLite     // Catch: java.lang.Throwable -> L5b
            r2 = 0
            if (r1 == 0) goto L35
            java.lang.Object r1 = r0.getRawStatement()     // Catch: java.lang.Throwable -> L5b
            android.database.sqlite.SQLiteStatement r1 = (android.database.sqlite.SQLiteStatement) r1     // Catch: java.lang.Throwable -> L5b
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L5b
        L27:
            boolean r3 = r5.hasNext()     // Catch: java.lang.Throwable -> L5b
            if (r3 == 0) goto L47
            java.lang.Object r3 = r5.next()     // Catch: java.lang.Throwable -> L5b
            r4.updateInsideSynchronized(r3, r1, r2)     // Catch: java.lang.Throwable -> L5b
            goto L27
        L35:
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L5b
        L39:
            boolean r1 = r5.hasNext()     // Catch: java.lang.Throwable -> L5b
            if (r1 == 0) goto L47
            java.lang.Object r1 = r5.next()     // Catch: java.lang.Throwable -> L5b
            r4.updateInsideSynchronized(r1, r0, r2)     // Catch: java.lang.Throwable -> L5b
            goto L39
        L47:
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r5 = r4.identityScope     // Catch: java.lang.Throwable -> L64
            if (r5 == 0) goto L4e
            r5.unlock()     // Catch: java.lang.Throwable -> L64
        L4e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L64
            org.greenrobot.greendao.database.Database r5 = r4.db     // Catch: java.lang.Throwable -> L67 java.lang.RuntimeException -> L6e
            r5.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L67 java.lang.RuntimeException -> L6e
            org.greenrobot.greendao.database.Database r5 = r4.db
            r5.endTransaction()
            r5 = 0
            goto L74
        L5b:
            r5 = move-exception
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r1 = r4.identityScope     // Catch: java.lang.Throwable -> L64
            if (r1 == 0) goto L63
            r1.unlock()     // Catch: java.lang.Throwable -> L64
        L63:
            throw r5     // Catch: java.lang.Throwable -> L64
        L64:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L64
            throw r5     // Catch: java.lang.Throwable -> L67 java.lang.RuntimeException -> L6e
        L67:
            r5 = move-exception
            org.greenrobot.greendao.database.Database r0 = r4.db
            r0.endTransaction()
            throw r5
        L6e:
            r5 = move-exception
            org.greenrobot.greendao.database.Database r0 = r4.db     // Catch: java.lang.RuntimeException -> L78
            r0.endTransaction()     // Catch: java.lang.RuntimeException -> L78
        L74:
            if (r5 != 0) goto L77
            return
        L77:
            throw r5
        L78:
            r0 = move-exception
            java.lang.String r1 = "Could not end transaction (rethrowing initial exception)"
            org.greenrobot.greendao.DaoLog.w(r1, r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.updateInTx(java.lang.Iterable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void updateInTx(T... r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r2 = java.util.Arrays.asList(r2)
            r1.updateInTx(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.updateInTx(java.lang.Object[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void assertSinglePk() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.internal.DaoConfig r0 = r3.config
            java.lang.String[] r0 = r0.pkColumns
            int r0 = r0.length
            r1 = 1
            if (r0 != r1) goto Le
            return
        Le:
            org.greenrobot.greendao.DaoException r0 = new org.greenrobot.greendao.DaoException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r2 = " ("
            java.lang.StringBuilder r1 = r1.append(r2)
            org.greenrobot.greendao.internal.DaoConfig r2 = r3.config
            java.lang.String r2 = r2.tablename
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ") does not have a single-column primary key"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.assertSinglePk():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public long count() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.internal.TableStatements r0 = r2.statements
            org.greenrobot.greendao.database.DatabaseStatement r0 = r0.getCountStatement()
            long r0 = r0.simpleQueryForLong()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.count():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected K getKeyVerified(T r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r1.getKey(r2)
            if (r0 != 0) goto L1d
            if (r2 != 0) goto L15
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r0 = "Entity may not be null"
            r2.<init>(r0)
            throw r2
        L15:
            org.greenrobot.greendao.DaoException r2 = new org.greenrobot.greendao.DaoException
            java.lang.String r0 = "Entity has no key"
            r2.<init>(r0)
            throw r2
        L1d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.getKeyVerified(java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.rx.RxDao<T, K> rxPlain() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.rx.RxDao<T, K> r0 = r1.rxDaoPlain
            if (r0 != 0) goto L10
            org.greenrobot.greendao.rx.RxDao r0 = new org.greenrobot.greendao.rx.RxDao
            r0.<init>(r1)
            r1.rxDaoPlain = r0
        L10:
            org.greenrobot.greendao.rx.RxDao<T, K> r0 = r1.rxDaoPlain
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.rxPlain():org.greenrobot.greendao.rx.RxDao");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.rx.RxDao<T, K> rx() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.rx.RxDao<T, K> r0 = r2.rxDao
            if (r0 != 0) goto L14
            org.greenrobot.greendao.rx.RxDao r0 = new org.greenrobot.greendao.rx.RxDao
            rx.Scheduler r1 = rx.schedulers.Schedulers.io()
            r0.<init>(r2, r1)
            r2.rxDao = r0
        L14:
            org.greenrobot.greendao.rx.RxDao<T, K> r0 = r2.rxDao
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.rx():org.greenrobot.greendao.rx.RxDao");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.database.Database getDatabase() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.database.Database r0 = r1.db
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.getDatabase():org.greenrobot.greendao.database.Database");
    }
}
