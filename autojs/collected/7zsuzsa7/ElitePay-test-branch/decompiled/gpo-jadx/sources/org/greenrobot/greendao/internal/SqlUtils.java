package org.greenrobot.greendao.internal;

/* JADX INFO: loaded from: classes2.dex */
public class SqlUtils {
    private static final char[] HEX_ARRAY;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public SqlUtils() {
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
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.SqlUtils.<init>():void");
    }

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
            java.lang.String r0 = "0123456789ABCDEF"
            char[] r0 = r0.toCharArray()
            org.greenrobot.greendao.internal.SqlUtils.HEX_ARRAY = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.SqlUtils.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.StringBuilder appendProperty(java.lang.StringBuilder r1, java.lang.String r2, org.greenrobot.greendao.Property r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L10
            java.lang.StringBuilder r2 = r1.append(r2)
            r0 = 46
            r2.append(r0)
        L10:
            r2 = 34
            java.lang.StringBuilder r0 = r1.append(r2)
            java.lang.String r3 = r3.columnName
            java.lang.StringBuilder r3 = r0.append(r3)
            r3.append(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.SqlUtils.appendProperty(java.lang.StringBuilder, java.lang.String, org.greenrobot.greendao.Property):java.lang.StringBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.StringBuilder appendColumn(java.lang.StringBuilder r2, java.lang.String r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 34
            java.lang.StringBuilder r1 = r2.append(r0)
            java.lang.StringBuilder r3 = r1.append(r3)
            r3.append(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.SqlUtils.appendColumn(java.lang.StringBuilder, java.lang.String):java.lang.StringBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.StringBuilder appendColumn(java.lang.StringBuilder r1, java.lang.String r2, java.lang.String r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r2 = r1.append(r2)
            java.lang.String r0 = ".\""
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.StringBuilder r2 = r2.append(r3)
            r3 = 34
            r2.append(r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.SqlUtils.appendColumn(java.lang.StringBuilder, java.lang.String, java.lang.String):java.lang.StringBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.StringBuilder appendColumns(java.lang.StringBuilder r3, java.lang.String r4, java.lang.String[] r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.length
            r1 = 0
        L7:
            if (r1 >= r0) goto L1a
            r2 = r5[r1]
            appendColumn(r3, r4, r2)
            int r2 = r0 + (-1)
            if (r1 >= r2) goto L17
            r2 = 44
            r3.append(r2)
        L17:
            int r1 = r1 + 1
            goto L7
        L1a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.SqlUtils.appendColumns(java.lang.StringBuilder, java.lang.String, java.lang.String[]):java.lang.StringBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.StringBuilder appendColumns(java.lang.StringBuilder r5, java.lang.String[] r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.length
            r1 = 0
        L7:
            if (r1 >= r0) goto L24
            r2 = 34
            java.lang.StringBuilder r3 = r5.append(r2)
            r4 = r6[r1]
            java.lang.StringBuilder r3 = r3.append(r4)
            r3.append(r2)
            int r2 = r0 + (-1)
            if (r1 >= r2) goto L21
            r2 = 44
            r5.append(r2)
        L21:
            int r1 = r1 + 1
            goto L7
        L24:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.SqlUtils.appendColumns(java.lang.StringBuilder, java.lang.String[]):java.lang.StringBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.StringBuilder appendPlaceholders(java.lang.StringBuilder r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            if (r0 >= r3) goto L1a
            int r1 = r3 + (-1)
            if (r0 >= r1) goto L12
            java.lang.String r1 = "?,"
            r2.append(r1)
            goto L17
        L12:
            r1 = 63
            r2.append(r1)
        L17:
            int r0 = r0 + 1
            goto L6
        L1a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.SqlUtils.appendPlaceholders(java.lang.StringBuilder, int):java.lang.StringBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.StringBuilder appendColumnsEqualPlaceholders(java.lang.StringBuilder r3, java.lang.String[] r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            int r1 = r4.length
            if (r0 >= r1) goto L21
            r1 = r4[r0]
            java.lang.StringBuilder r1 = appendColumn(r3, r1)
            java.lang.String r2 = "=?"
            r1.append(r2)
            int r1 = r4.length
            int r1 = r1 + (-1)
            if (r0 >= r1) goto L1e
            r1 = 44
            r3.append(r1)
        L1e:
            int r0 = r0 + 1
            goto L6
        L21:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.SqlUtils.appendColumnsEqualPlaceholders(java.lang.StringBuilder, java.lang.String[]):java.lang.StringBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.StringBuilder appendColumnsEqValue(java.lang.StringBuilder r3, java.lang.String r4, java.lang.String[] r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            int r1 = r5.length
            if (r0 >= r1) goto L21
            r1 = r5[r0]
            java.lang.StringBuilder r1 = appendColumn(r3, r4, r1)
            java.lang.String r2 = "=?"
            r1.append(r2)
            int r1 = r5.length
            int r1 = r1 + (-1)
            if (r0 >= r1) goto L1e
            r1 = 44
            r3.append(r1)
        L1e:
            int r0 = r0 + 1
            goto L6
        L21:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.SqlUtils.appendColumnsEqValue(java.lang.StringBuilder, java.lang.String, java.lang.String[]):java.lang.StringBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String createSqlInsert(java.lang.String r1, java.lang.String r2, java.lang.String[] r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r1 = 34
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = "\" ("
            r1.append(r2)
            appendColumns(r0, r3)
            java.lang.String r1 = ") VALUES ("
            r0.append(r1)
            int r1 = r3.length
            appendPlaceholders(r0, r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.SqlUtils.createSqlInsert(java.lang.String, java.lang.String, java.lang.String[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String createSqlSelect(java.lang.String r1, java.lang.String r2, java.lang.String[] r3, boolean r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L42
            int r0 = r2.length()
            if (r0 < 0) goto L42
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            if (r4 == 0) goto L14
            java.lang.String r4 = "SELECT DISTINCT "
            goto L16
        L14:
            java.lang.String r4 = "SELECT "
        L16:
            r0.<init>(r4)
            java.lang.StringBuilder r3 = appendColumns(r0, r2, r3)
            java.lang.String r4 = " FROM "
            r3.append(r4)
            r3 = 34
            java.lang.StringBuilder r4 = r0.append(r3)
            java.lang.StringBuilder r1 = r4.append(r1)
            java.lang.StringBuilder r1 = r1.append(r3)
            r3 = 32
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r2)
            r1.append(r3)
            java.lang.String r1 = r0.toString()
            return r1
        L42:
            org.greenrobot.greendao.DaoException r1 = new org.greenrobot.greendao.DaoException
            java.lang.String r2 = "Table alias required"
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.SqlUtils.createSqlSelect(java.lang.String, java.lang.String, java.lang.String[], boolean):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String createSqlSelectCountStar(java.lang.String r2, java.lang.String r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SELECT COUNT(*) FROM \""
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            java.lang.String r1 = "\" "
            r2.append(r1)
            if (r3 == 0) goto L20
            java.lang.StringBuilder r2 = r0.append(r3)
            r3 = 32
            r2.append(r3)
        L20:
            java.lang.String r2 = r0.toString()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.SqlUtils.createSqlSelectCountStar(java.lang.String, java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String createSqlDelete(java.lang.String r2, java.lang.String[] r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "\""
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 34
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DELETE FROM "
            r0.<init>(r1)
            r0.append(r2)
            if (r3 == 0) goto L31
            int r1 = r3.length
            if (r1 <= 0) goto L31
            java.lang.String r1 = " WHERE "
            r0.append(r1)
            appendColumnsEqValue(r0, r2, r3)
        L31:
            java.lang.String r2 = r0.toString()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.SqlUtils.createSqlDelete(java.lang.String, java.lang.String[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String createSqlUpdate(java.lang.String r3, java.lang.String[] r4, java.lang.String[] r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "\""
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            r0 = 34
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "UPDATE "
            r0.<init>(r1)
            java.lang.StringBuilder r1 = r0.append(r3)
            java.lang.String r2 = " SET "
            r1.append(r2)
            appendColumnsEqualPlaceholders(r0, r4)
            java.lang.String r4 = " WHERE "
            r0.append(r4)
            appendColumnsEqValue(r0, r3, r5)
            java.lang.String r3 = r0.toString()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.SqlUtils.createSqlUpdate(java.lang.String, java.lang.String[], java.lang.String[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String createSqlCount(java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SELECT COUNT(*) FROM \""
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 34
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.SqlUtils.createSqlCount(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String escapeBlobArgument(byte[] r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "X'"
            r0.<init>(r1)
            java.lang.String r2 = toHex(r2)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 39
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.SqlUtils.escapeBlobArgument(byte[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String toHex(byte[] r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.length
            int r0 = r0 * 2
            char[] r0 = new char[r0]
            r1 = 0
        Lb:
            int r2 = r6.length
            if (r1 >= r2) goto L27
            r2 = r6[r1]
            r3 = r2 & 255(0xff, float:3.57E-43)
            int r4 = r1 * 2
            char[] r5 = org.greenrobot.greendao.internal.SqlUtils.HEX_ARRAY
            int r3 = r3 >>> 4
            char r3 = r5[r3]
            r0[r4] = r3
            int r4 = r4 + 1
            r2 = r2 & 15
            char r2 = r5[r2]
            r0[r4] = r2
            int r1 = r1 + 1
            goto Lb
        L27:
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.SqlUtils.toHex(byte[]):java.lang.String");
    }
}
