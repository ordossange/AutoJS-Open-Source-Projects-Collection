package org.greenrobot.greendao.query;

import java.util.List;
import org.greenrobot.greendao.AbstractDao;

/* JADX INFO: loaded from: classes2.dex */
public class QueryBuilder<T> {
    public static boolean LOG_SQL;
    public static boolean LOG_VALUES;
    private final AbstractDao<T, ?> dao;
    private boolean distinct;
    private final List<Join<T, ?>> joins;
    private Integer limit;
    private Integer offset;
    private StringBuilder orderBuilder;
    private String stringOrderCollation;
    private final String tablePrefix;
    private final List<Object> values;
    private final WhereCollector<T> whereCollector;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T2> org.greenrobot.greendao.query.QueryBuilder<T2> internalCreate(org.greenrobot.greendao.AbstractDao<T2, ?> r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.query.QueryBuilder r0 = new org.greenrobot.greendao.query.QueryBuilder
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.internalCreate(org.greenrobot.greendao.AbstractDao):org.greenrobot.greendao.query.QueryBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected QueryBuilder(org.greenrobot.greendao.AbstractDao<T, ?> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "T"
            r1.<init>(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.<init>(org.greenrobot.greendao.AbstractDao):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected QueryBuilder(org.greenrobot.greendao.AbstractDao<T, ?> r2, java.lang.String r3) {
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
            r1.tablePrefix = r3
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.values = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.joins = r0
            org.greenrobot.greendao.query.WhereCollector r0 = new org.greenrobot.greendao.query.WhereCollector
            r0.<init>(r2, r3)
            r1.whereCollector = r0
            java.lang.String r2 = " COLLATE NOCASE"
            r1.stringOrderCollation = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.<init>(org.greenrobot.greendao.AbstractDao, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void checkOrderBuilder() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = r2.orderBuilder
            if (r0 != 0) goto L11
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r2.orderBuilder = r0
            goto L1e
        L11:
            int r0 = r0.length()
            if (r0 <= 0) goto L1e
            java.lang.StringBuilder r0 = r2.orderBuilder
            java.lang.String r1 = ","
            r0.append(r1)
        L1e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.checkOrderBuilder():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.QueryBuilder<T> distinct() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1.distinct = r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.distinct():org.greenrobot.greendao.query.QueryBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.QueryBuilder<T> preferLocalizedStringOrder() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.AbstractDao<T, ?> r0 = r1.dao
            org.greenrobot.greendao.database.Database r0 = r0.getDatabase()
            java.lang.Object r0 = r0.getRawDatabase()
            boolean r0 = r0 instanceof android.database.sqlite.SQLiteDatabase
            if (r0 == 0) goto L17
            java.lang.String r0 = " COLLATE LOCALIZED"
            r1.stringOrderCollation = r0
        L17:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.preferLocalizedStringOrder():org.greenrobot.greendao.query.QueryBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.QueryBuilder<T> stringOrderCollation(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L1d
            java.lang.String r0 = " "
            boolean r1 = r3.startsWith(r0)
            if (r1 == 0) goto L10
            goto L1d
        L10:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r3 = r3.toString()
        L1d:
            r2.stringOrderCollation = r3
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.stringOrderCollation(java.lang.String):org.greenrobot.greendao.query.QueryBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.QueryBuilder<T> where(org.greenrobot.greendao.query.WhereCondition r2, org.greenrobot.greendao.query.WhereCondition... r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.query.WhereCollector<T> r0 = r1.whereCollector
            r0.add(r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.where(org.greenrobot.greendao.query.WhereCondition, org.greenrobot.greendao.query.WhereCondition[]):org.greenrobot.greendao.query.QueryBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.QueryBuilder<T> whereOr(org.greenrobot.greendao.query.WhereCondition r2, org.greenrobot.greendao.query.WhereCondition r3, org.greenrobot.greendao.query.WhereCondition... r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.query.WhereCollector<T> r0 = r1.whereCollector
            org.greenrobot.greendao.query.WhereCondition r2 = r1.or(r2, r3, r4)
            r3 = 0
            org.greenrobot.greendao.query.WhereCondition[] r3 = new org.greenrobot.greendao.query.WhereCondition[r3]
            r0.add(r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.whereOr(org.greenrobot.greendao.query.WhereCondition, org.greenrobot.greendao.query.WhereCondition, org.greenrobot.greendao.query.WhereCondition[]):org.greenrobot.greendao.query.QueryBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.WhereCondition or(org.greenrobot.greendao.query.WhereCondition r3, org.greenrobot.greendao.query.WhereCondition r4, org.greenrobot.greendao.query.WhereCondition... r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.query.WhereCollector<T> r0 = r2.whereCollector
            java.lang.String r1 = " OR "
            org.greenrobot.greendao.query.WhereCondition r3 = r0.combineWhereConditions(r1, r3, r4, r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.or(org.greenrobot.greendao.query.WhereCondition, org.greenrobot.greendao.query.WhereCondition, org.greenrobot.greendao.query.WhereCondition[]):org.greenrobot.greendao.query.WhereCondition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.WhereCondition and(org.greenrobot.greendao.query.WhereCondition r3, org.greenrobot.greendao.query.WhereCondition r4, org.greenrobot.greendao.query.WhereCondition... r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.query.WhereCollector<T> r0 = r2.whereCollector
            java.lang.String r1 = " AND "
            org.greenrobot.greendao.query.WhereCondition r3 = r0.combineWhereConditions(r1, r3, r4, r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.and(org.greenrobot.greendao.query.WhereCondition, org.greenrobot.greendao.query.WhereCondition, org.greenrobot.greendao.query.WhereCondition[]):org.greenrobot.greendao.query.WhereCondition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public <J> org.greenrobot.greendao.query.Join<T, J> join(java.lang.Class<J> r2, org.greenrobot.greendao.Property r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.AbstractDao<T, ?> r0 = r1.dao
            org.greenrobot.greendao.Property r0 = r0.getPkProperty()
            org.greenrobot.greendao.query.Join r2 = r1.join(r0, r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.join(java.lang.Class, org.greenrobot.greendao.Property):org.greenrobot.greendao.query.Join");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public <J> org.greenrobot.greendao.query.Join<T, J> join(org.greenrobot.greendao.Property r3, java.lang.Class<J> r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.AbstractDao<T, ?> r0 = r2.dao
            org.greenrobot.greendao.AbstractDaoSession r0 = r0.getSession()
            org.greenrobot.greendao.AbstractDao r4 = r0.getDao(r4)
            org.greenrobot.greendao.Property r0 = r4.getPkProperty()
            java.lang.String r1 = r2.tablePrefix
            org.greenrobot.greendao.query.Join r3 = r2.addJoin(r1, r3, r4, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.join(org.greenrobot.greendao.Property, java.lang.Class):org.greenrobot.greendao.query.Join");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public <J> org.greenrobot.greendao.query.Join<T, J> join(org.greenrobot.greendao.Property r2, java.lang.Class<J> r3, org.greenrobot.greendao.Property r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.AbstractDao<T, ?> r0 = r1.dao
            org.greenrobot.greendao.AbstractDaoSession r0 = r0.getSession()
            org.greenrobot.greendao.AbstractDao r3 = r0.getDao(r3)
            java.lang.String r0 = r1.tablePrefix
            org.greenrobot.greendao.query.Join r2 = r1.addJoin(r0, r2, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.join(org.greenrobot.greendao.Property, java.lang.Class, org.greenrobot.greendao.Property):org.greenrobot.greendao.query.Join");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public <J> org.greenrobot.greendao.query.Join<T, J> join(org.greenrobot.greendao.query.Join<?, T> r2, org.greenrobot.greendao.Property r3, java.lang.Class<J> r4, org.greenrobot.greendao.Property r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.AbstractDao<T, ?> r0 = r1.dao
            org.greenrobot.greendao.AbstractDaoSession r0 = r0.getSession()
            org.greenrobot.greendao.AbstractDao r4 = r0.getDao(r4)
            java.lang.String r2 = r2.tablePrefix
            org.greenrobot.greendao.query.Join r2 = r1.addJoin(r2, r3, r4, r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.join(org.greenrobot.greendao.query.Join, org.greenrobot.greendao.Property, java.lang.Class, org.greenrobot.greendao.Property):org.greenrobot.greendao.query.Join");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private <J> org.greenrobot.greendao.query.Join<T, J> addJoin(java.lang.String r8, org.greenrobot.greendao.Property r9, org.greenrobot.greendao.AbstractDao<J, ?> r10, org.greenrobot.greendao.Property r11) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "J"
            r0.<init>(r1)
            java.util.List<org.greenrobot.greendao.query.Join<T, ?>> r1 = r7.joins
            int r1 = r1.size()
            int r1 = r1 + 1
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r6 = r0.toString()
            org.greenrobot.greendao.query.Join r0 = new org.greenrobot.greendao.query.Join
            r1 = r0
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            java.util.List<org.greenrobot.greendao.query.Join<T, ?>> r8 = r7.joins
            r8.add(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.addJoin(java.lang.String, org.greenrobot.greendao.Property, org.greenrobot.greendao.AbstractDao, org.greenrobot.greendao.Property):org.greenrobot.greendao.query.Join");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.QueryBuilder<T> orderAsc(org.greenrobot.greendao.Property... r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = " ASC"
            r1.orderAscOrDesc(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.orderAsc(org.greenrobot.greendao.Property[]):org.greenrobot.greendao.query.QueryBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.QueryBuilder<T> orderDesc(org.greenrobot.greendao.Property... r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = " DESC"
            r1.orderAscOrDesc(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.orderDesc(org.greenrobot.greendao.Property[]):org.greenrobot.greendao.query.QueryBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void orderAscOrDesc(java.lang.String r5, org.greenrobot.greendao.Property... r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.length
            r1 = 0
        L7:
            if (r1 >= r0) goto L2e
            r2 = r6[r1]
            r4.checkOrderBuilder()
            java.lang.StringBuilder r3 = r4.orderBuilder
            r4.append(r3, r2)
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            java.lang.Class<?> r2 = r2.type
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L26
            java.lang.String r2 = r4.stringOrderCollation
            if (r2 == 0) goto L26
            java.lang.StringBuilder r3 = r4.orderBuilder
            r3.append(r2)
        L26:
            java.lang.StringBuilder r2 = r4.orderBuilder
            r2.append(r5)
            int r1 = r1 + 1
            goto L7
        L2e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.orderAscOrDesc(java.lang.String, org.greenrobot.greendao.Property[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.QueryBuilder<T> orderCustom(org.greenrobot.greendao.Property r2, java.lang.String r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.checkOrderBuilder()
            java.lang.StringBuilder r0 = r1.orderBuilder
            java.lang.StringBuilder r2 = r1.append(r0, r2)
            r0 = 32
            r2.append(r0)
            java.lang.StringBuilder r2 = r1.orderBuilder
            r2.append(r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.orderCustom(org.greenrobot.greendao.Property, java.lang.String):org.greenrobot.greendao.query.QueryBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.QueryBuilder<T> orderRaw(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.checkOrderBuilder()
            java.lang.StringBuilder r0 = r1.orderBuilder
            r0.append(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.orderRaw(java.lang.String):org.greenrobot.greendao.query.QueryBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected java.lang.StringBuilder append(java.lang.StringBuilder r3, org.greenrobot.greendao.Property r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.query.WhereCollector<T> r0 = r2.whereCollector
            r0.checkProperty(r4)
            java.lang.String r0 = r2.tablePrefix
            java.lang.StringBuilder r0 = r3.append(r0)
            r1 = 46
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 39
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r4 = r4.columnName
            java.lang.StringBuilder r4 = r0.append(r4)
            r4.append(r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.append(java.lang.StringBuilder, org.greenrobot.greendao.Property):java.lang.StringBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.QueryBuilder<T> limit(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.limit = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.limit(int):org.greenrobot.greendao.query.QueryBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.QueryBuilder<T> offset(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.offset = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.offset(int):org.greenrobot.greendao.query.QueryBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.Query<T> build() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = r5.createSelectBuilder()
            int r1 = r5.checkAddLimit(r0)
            int r2 = r5.checkAddOffset(r0)
            java.lang.String r0 = r0.toString()
            r5.checkLog(r0)
            org.greenrobot.greendao.AbstractDao<T, ?> r3 = r5.dao
            java.util.List<java.lang.Object> r4 = r5.values
            java.lang.Object[] r4 = r4.toArray()
            org.greenrobot.greendao.query.Query r0 = org.greenrobot.greendao.query.Query.create(r3, r0, r4, r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.build():org.greenrobot.greendao.query.Query");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.CursorQuery buildCursor() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = r5.createSelectBuilder()
            int r1 = r5.checkAddLimit(r0)
            int r2 = r5.checkAddOffset(r0)
            java.lang.String r0 = r0.toString()
            r5.checkLog(r0)
            org.greenrobot.greendao.AbstractDao<T, ?> r3 = r5.dao
            java.util.List<java.lang.Object> r4 = r5.values
            java.lang.Object[] r4 = r4.toArray()
            org.greenrobot.greendao.query.CursorQuery r0 = org.greenrobot.greendao.query.CursorQuery.create(r3, r0, r4, r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.buildCursor():org.greenrobot.greendao.query.CursorQuery");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.StringBuilder createSelectBuilder() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.AbstractDao<T, ?> r0 = r4.dao
            java.lang.String r0 = r0.getTablename()
            java.lang.String r1 = r4.tablePrefix
            org.greenrobot.greendao.AbstractDao<T, ?> r2 = r4.dao
            java.lang.String[] r2 = r2.getAllColumns()
            boolean r3 = r4.distinct
            java.lang.String r0 = org.greenrobot.greendao.internal.SqlUtils.createSqlSelect(r0, r1, r2, r3)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            java.lang.String r0 = r4.tablePrefix
            r4.appendJoinsAndWheres(r1, r0)
            java.lang.StringBuilder r0 = r4.orderBuilder
            if (r0 == 0) goto L38
            int r0 = r0.length()
            if (r0 <= 0) goto L38
            java.lang.String r0 = " ORDER BY "
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.StringBuilder r2 = r4.orderBuilder
            r0.append(r2)
        L38:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.createSelectBuilder():java.lang.StringBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int checkAddLimit(java.lang.StringBuilder r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Integer r0 = r1.limit
            if (r0 == 0) goto L1e
            java.lang.String r0 = " LIMIT ?"
            r2.append(r0)
            java.util.List<java.lang.Object> r2 = r1.values
            java.lang.Integer r0 = r1.limit
            r2.add(r0)
            java.util.List<java.lang.Object> r2 = r1.values
            int r2 = r2.size()
            int r2 = r2 + (-1)
            goto L1f
        L1e:
            r2 = -1
        L1f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.checkAddLimit(java.lang.StringBuilder):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int checkAddOffset(java.lang.StringBuilder r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Integer r0 = r1.offset
            if (r0 == 0) goto L2a
            java.lang.Integer r0 = r1.limit
            if (r0 == 0) goto L22
            java.lang.String r0 = " OFFSET ?"
            r2.append(r0)
            java.util.List<java.lang.Object> r2 = r1.values
            java.lang.Integer r0 = r1.offset
            r2.add(r0)
            java.util.List<java.lang.Object> r2 = r1.values
            int r2 = r2.size()
            int r2 = r2 + (-1)
            goto L2b
        L22:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "Offset cannot be set without limit"
            r2.<init>(r0)
            throw r2
        L2a:
            r2 = -1
        L2b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.checkAddOffset(java.lang.StringBuilder):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.DeleteQuery<T> buildDelete() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<org.greenrobot.greendao.query.Join<T, ?>> r0 = r5.joins
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L64
            org.greenrobot.greendao.AbstractDao<T, ?> r0 = r5.dao
            java.lang.String r0 = r0.getTablename()
            r1 = 0
            java.lang.String r1 = org.greenrobot.greendao.internal.SqlUtils.createSqlDelete(r0, r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            java.lang.String r1 = r5.tablePrefix
            r5.appendJoinsAndWheres(r2, r1)
            java.lang.String r1 = r2.toString()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r5.tablePrefix
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = ".\""
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "\""
            r3.<init>(r4)
            java.lang.StringBuilder r0 = r3.append(r0)
            java.lang.String r3 = "\".\""
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r1.replace(r2, r0)
            r5.checkLog(r0)
            org.greenrobot.greendao.AbstractDao<T, ?> r1 = r5.dao
            java.util.List<java.lang.Object> r2 = r5.values
            java.lang.Object[] r2 = r2.toArray()
            org.greenrobot.greendao.query.DeleteQuery r0 = org.greenrobot.greendao.query.DeleteQuery.create(r1, r0, r2)
            return r0
        L64:
            org.greenrobot.greendao.DaoException r0 = new org.greenrobot.greendao.DaoException
            java.lang.String r1 = "JOINs are not supported for DELETE queries"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.buildDelete():org.greenrobot.greendao.query.DeleteQuery");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.CountQuery<T> buildCount() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.AbstractDao<T, ?> r0 = r3.dao
            java.lang.String r0 = r0.getTablename()
            java.lang.String r1 = r3.tablePrefix
            java.lang.String r0 = org.greenrobot.greendao.internal.SqlUtils.createSqlSelectCountStar(r0, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            java.lang.String r0 = r3.tablePrefix
            r3.appendJoinsAndWheres(r1, r0)
            java.lang.String r0 = r1.toString()
            r3.checkLog(r0)
            org.greenrobot.greendao.AbstractDao<T, ?> r1 = r3.dao
            java.util.List<java.lang.Object> r2 = r3.values
            java.lang.Object[] r2 = r2.toArray()
            org.greenrobot.greendao.query.CountQuery r0 = org.greenrobot.greendao.query.CountQuery.create(r1, r0, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.buildCount():org.greenrobot.greendao.query.CountQuery");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void checkLog(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = org.greenrobot.greendao.query.QueryBuilder.LOG_SQL
            if (r0 == 0) goto L1b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Built SQL for query: "
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r3 = r3.toString()
            org.greenrobot.greendao.DaoLog.d(r3)
        L1b:
            boolean r3 = org.greenrobot.greendao.query.QueryBuilder.LOG_VALUES
            if (r3 == 0) goto L33
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "Values for query: "
            r3.<init>(r0)
            java.util.List<java.lang.Object> r0 = r2.values
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            org.greenrobot.greendao.DaoLog.d(r3)
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.checkLog(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void appendJoinsAndWheres(java.lang.StringBuilder r6, java.lang.String r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<java.lang.Object> r0 = r5.values
            r0.clear()
            java.util.List<org.greenrobot.greendao.query.Join<T, ?>> r0 = r5.joins
            java.util.Iterator r0 = r0.iterator()
        L10:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L5a
            java.lang.Object r1 = r0.next()
            org.greenrobot.greendao.query.Join r1 = (org.greenrobot.greendao.query.Join) r1
            java.lang.String r2 = " JOIN "
            r6.append(r2)
            r2 = 34
            java.lang.StringBuilder r3 = r6.append(r2)
            org.greenrobot.greendao.AbstractDao<DST, ?> r4 = r1.daoDestination
            java.lang.String r4 = r4.getTablename()
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r2 = r3.append(r2)
            r3 = 32
            r2.append(r3)
            java.lang.String r2 = r1.tablePrefix
            java.lang.StringBuilder r2 = r6.append(r2)
            java.lang.String r3 = " ON "
            r2.append(r3)
            java.lang.String r2 = r1.sourceTablePrefix
            org.greenrobot.greendao.Property r3 = r1.joinPropertySource
            java.lang.StringBuilder r2 = org.greenrobot.greendao.internal.SqlUtils.appendProperty(r6, r2, r3)
            r3 = 61
            r2.append(r3)
            java.lang.String r2 = r1.tablePrefix
            org.greenrobot.greendao.Property r1 = r1.joinPropertyDestination
            org.greenrobot.greendao.internal.SqlUtils.appendProperty(r6, r2, r1)
            goto L10
        L5a:
            org.greenrobot.greendao.query.WhereCollector<T> r0 = r5.whereCollector
            boolean r0 = r0.isEmpty()
            r1 = r0 ^ 1
            java.lang.String r2 = " WHERE "
            if (r0 != 0) goto L70
            r6.append(r2)
            org.greenrobot.greendao.query.WhereCollector<T> r0 = r5.whereCollector
            java.util.List<java.lang.Object> r3 = r5.values
            r0.appendWhereClause(r6, r7, r3)
        L70:
            java.util.List<org.greenrobot.greendao.query.Join<T, ?>> r7 = r5.joins
            java.util.Iterator r7 = r7.iterator()
        L76:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto La0
            java.lang.Object r0 = r7.next()
            org.greenrobot.greendao.query.Join r0 = (org.greenrobot.greendao.query.Join) r0
            org.greenrobot.greendao.query.WhereCollector<DST> r3 = r0.whereCollector
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L76
            if (r1 != 0) goto L91
            r6.append(r2)
            r1 = 1
            goto L96
        L91:
            java.lang.String r3 = " AND "
            r6.append(r3)
        L96:
            org.greenrobot.greendao.query.WhereCollector<DST> r3 = r0.whereCollector
            java.lang.String r0 = r0.tablePrefix
            java.util.List<java.lang.Object> r4 = r5.values
            r3.appendWhereClause(r6, r0, r4)
            goto L76
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.appendJoinsAndWheres(java.lang.StringBuilder, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<T> list() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.query.Query r0 = r1.build()
            java.util.List r0 = r0.list()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.list():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.rx.RxQuery<T> rx() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.query.Query r0 = r1.build()
            org.greenrobot.greendao.rx.RxQuery r0 = r0.__InternalRx()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.rx():org.greenrobot.greendao.rx.RxQuery");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.rx.RxQuery<T> rxPlain() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.query.Query r0 = r1.build()
            org.greenrobot.greendao.rx.RxQuery r0 = r0.__internalRxPlain()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.rxPlain():org.greenrobot.greendao.rx.RxQuery");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.LazyList<T> listLazy() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.query.Query r0 = r1.build()
            org.greenrobot.greendao.query.LazyList r0 = r0.listLazy()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.listLazy():org.greenrobot.greendao.query.LazyList");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.LazyList<T> listLazyUncached() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.query.Query r0 = r1.build()
            org.greenrobot.greendao.query.LazyList r0 = r0.listLazyUncached()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.listLazyUncached():org.greenrobot.greendao.query.LazyList");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.CloseableListIterator<T> listIterator() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.query.Query r0 = r1.build()
            org.greenrobot.greendao.query.CloseableListIterator r0 = r0.listIterator()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.listIterator():org.greenrobot.greendao.query.CloseableListIterator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public T unique() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.query.Query r0 = r1.build()
            java.lang.Object r0 = r0.unique()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.unique():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public T uniqueOrThrow() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.query.Query r0 = r1.build()
            java.lang.Object r0 = r0.uniqueOrThrow()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.uniqueOrThrow():java.lang.Object");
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
            org.greenrobot.greendao.query.CountQuery r0 = r2.buildCount()
            long r0 = r0.count()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.QueryBuilder.count():long");
    }
}
