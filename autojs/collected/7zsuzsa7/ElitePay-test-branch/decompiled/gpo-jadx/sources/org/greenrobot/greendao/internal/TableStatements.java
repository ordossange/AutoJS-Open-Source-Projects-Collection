package org.greenrobot.greendao.internal;

import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;

/* JADX INFO: loaded from: classes2.dex */
public class TableStatements {
    private final String[] allColumns;
    private DatabaseStatement countStatement;
    private final Database db;
    private DatabaseStatement deleteStatement;
    private DatabaseStatement insertOrReplaceStatement;
    private DatabaseStatement insertStatement;
    private final String[] pkColumns;
    private volatile String selectAll;
    private volatile String selectByKey;
    private volatile String selectByRowId;
    private volatile String selectKeys;
    private final String tablename;
    private DatabaseStatement updateStatement;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public TableStatements(org.greenrobot.greendao.database.Database r2, java.lang.String r3, java.lang.String[] r4, java.lang.String[] r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.db = r2
            r1.tablename = r3
            r1.allColumns = r4
            r1.pkColumns = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.TableStatements.<init>(org.greenrobot.greendao.database.Database, java.lang.String, java.lang.String[], java.lang.String[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.database.DatabaseStatement getInsertStatement() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.database.DatabaseStatement r0 = r3.insertStatement
            if (r0 != 0) goto L2c
            java.lang.String r0 = "INSERT INTO "
            java.lang.String r1 = r3.tablename
            java.lang.String[] r2 = r3.allColumns
            java.lang.String r0 = org.greenrobot.greendao.internal.SqlUtils.createSqlInsert(r0, r1, r2)
            org.greenrobot.greendao.database.Database r1 = r3.db
            org.greenrobot.greendao.database.DatabaseStatement r0 = r1.compileStatement(r0)
            monitor-enter(r3)
            org.greenrobot.greendao.database.DatabaseStatement r1 = r3.insertStatement     // Catch: java.lang.Throwable -> L29
            if (r1 != 0) goto L20
            r3.insertStatement = r0     // Catch: java.lang.Throwable -> L29
        L20:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L29
            org.greenrobot.greendao.database.DatabaseStatement r1 = r3.insertStatement
            if (r1 == r0) goto L2c
            r0.close()
            goto L2c
        L29:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L29
            throw r0
        L2c:
            org.greenrobot.greendao.database.DatabaseStatement r0 = r3.insertStatement
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.TableStatements.getInsertStatement():org.greenrobot.greendao.database.DatabaseStatement");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.database.DatabaseStatement getInsertOrReplaceStatement() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.database.DatabaseStatement r0 = r3.insertOrReplaceStatement
            if (r0 != 0) goto L2c
            java.lang.String r0 = "INSERT OR REPLACE INTO "
            java.lang.String r1 = r3.tablename
            java.lang.String[] r2 = r3.allColumns
            java.lang.String r0 = org.greenrobot.greendao.internal.SqlUtils.createSqlInsert(r0, r1, r2)
            org.greenrobot.greendao.database.Database r1 = r3.db
            org.greenrobot.greendao.database.DatabaseStatement r0 = r1.compileStatement(r0)
            monitor-enter(r3)
            org.greenrobot.greendao.database.DatabaseStatement r1 = r3.insertOrReplaceStatement     // Catch: java.lang.Throwable -> L29
            if (r1 != 0) goto L20
            r3.insertOrReplaceStatement = r0     // Catch: java.lang.Throwable -> L29
        L20:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L29
            org.greenrobot.greendao.database.DatabaseStatement r1 = r3.insertOrReplaceStatement
            if (r1 == r0) goto L2c
            r0.close()
            goto L2c
        L29:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L29
            throw r0
        L2c:
            org.greenrobot.greendao.database.DatabaseStatement r0 = r3.insertOrReplaceStatement
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.TableStatements.getInsertOrReplaceStatement():org.greenrobot.greendao.database.DatabaseStatement");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.database.DatabaseStatement getDeleteStatement() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.database.DatabaseStatement r0 = r2.deleteStatement
            if (r0 != 0) goto L2a
            java.lang.String r0 = r2.tablename
            java.lang.String[] r1 = r2.pkColumns
            java.lang.String r0 = org.greenrobot.greendao.internal.SqlUtils.createSqlDelete(r0, r1)
            org.greenrobot.greendao.database.Database r1 = r2.db
            org.greenrobot.greendao.database.DatabaseStatement r0 = r1.compileStatement(r0)
            monitor-enter(r2)
            org.greenrobot.greendao.database.DatabaseStatement r1 = r2.deleteStatement     // Catch: java.lang.Throwable -> L27
            if (r1 != 0) goto L1e
            r2.deleteStatement = r0     // Catch: java.lang.Throwable -> L27
        L1e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L27
            org.greenrobot.greendao.database.DatabaseStatement r1 = r2.deleteStatement
            if (r1 == r0) goto L2a
            r0.close()
            goto L2a
        L27:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L27
            throw r0
        L2a:
            org.greenrobot.greendao.database.DatabaseStatement r0 = r2.deleteStatement
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.TableStatements.getDeleteStatement():org.greenrobot.greendao.database.DatabaseStatement");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.database.DatabaseStatement getUpdateStatement() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.database.DatabaseStatement r0 = r3.updateStatement
            if (r0 != 0) goto L2c
            java.lang.String r0 = r3.tablename
            java.lang.String[] r1 = r3.allColumns
            java.lang.String[] r2 = r3.pkColumns
            java.lang.String r0 = org.greenrobot.greendao.internal.SqlUtils.createSqlUpdate(r0, r1, r2)
            org.greenrobot.greendao.database.Database r1 = r3.db
            org.greenrobot.greendao.database.DatabaseStatement r0 = r1.compileStatement(r0)
            monitor-enter(r3)
            org.greenrobot.greendao.database.DatabaseStatement r1 = r3.updateStatement     // Catch: java.lang.Throwable -> L29
            if (r1 != 0) goto L20
            r3.updateStatement = r0     // Catch: java.lang.Throwable -> L29
        L20:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L29
            org.greenrobot.greendao.database.DatabaseStatement r1 = r3.updateStatement
            if (r1 == r0) goto L2c
            r0.close()
            goto L2c
        L29:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L29
            throw r0
        L2c:
            org.greenrobot.greendao.database.DatabaseStatement r0 = r3.updateStatement
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.TableStatements.getUpdateStatement():org.greenrobot.greendao.database.DatabaseStatement");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.database.DatabaseStatement getCountStatement() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.database.DatabaseStatement r0 = r2.countStatement
            if (r0 != 0) goto L17
            java.lang.String r0 = r2.tablename
            java.lang.String r0 = org.greenrobot.greendao.internal.SqlUtils.createSqlCount(r0)
            org.greenrobot.greendao.database.Database r1 = r2.db
            org.greenrobot.greendao.database.DatabaseStatement r0 = r1.compileStatement(r0)
            r2.countStatement = r0
        L17:
            org.greenrobot.greendao.database.DatabaseStatement r0 = r2.countStatement
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.TableStatements.getCountStatement():org.greenrobot.greendao.database.DatabaseStatement");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String getSelectAll() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r4.selectAll
            if (r0 != 0) goto L16
            java.lang.String r0 = r4.tablename
            java.lang.String[] r1 = r4.allColumns
            r2 = 0
            java.lang.String r3 = "T"
            java.lang.String r0 = org.greenrobot.greendao.internal.SqlUtils.createSqlSelect(r0, r3, r1, r2)
            r4.selectAll = r0
        L16:
            java.lang.String r0 = r4.selectAll
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.TableStatements.getSelectAll():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String getSelectKeys() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r4.selectKeys
            if (r0 != 0) goto L16
            java.lang.String r0 = r4.tablename
            java.lang.String[] r1 = r4.pkColumns
            r2 = 0
            java.lang.String r3 = "T"
            java.lang.String r0 = org.greenrobot.greendao.internal.SqlUtils.createSqlSelect(r0, r3, r1, r2)
            r4.selectKeys = r0
        L16:
            java.lang.String r0 = r4.selectKeys
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.TableStatements.getSelectKeys():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String getSelectByKey() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r3.selectByKey
            if (r0 != 0) goto L24
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = r3.getSelectAll()
            r0.<init>(r1)
            java.lang.String r1 = "WHERE "
            r0.append(r1)
            java.lang.String r1 = "T"
            java.lang.String[] r2 = r3.pkColumns
            org.greenrobot.greendao.internal.SqlUtils.appendColumnsEqValue(r0, r1, r2)
            java.lang.String r0 = r0.toString()
            r3.selectByKey = r0
        L24:
            java.lang.String r0 = r3.selectByKey
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.TableStatements.getSelectByKey():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String getSelectByRowId() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r2.selectByRowId
            if (r0 != 0) goto L22
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.getSelectAll()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "WHERE ROWID=?"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2.selectByRowId = r0
        L22:
            java.lang.String r0 = r2.selectByRowId
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.TableStatements.getSelectByRowId():java.lang.String");
    }
}
