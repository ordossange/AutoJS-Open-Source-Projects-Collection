package org.greenrobot.greendao.query;

import java.util.List;
import org.greenrobot.greendao.AbstractDao;

/* JADX INFO: loaded from: classes2.dex */
class WhereCollector<T> {
    private final AbstractDao<T, ?> dao;
    private final String tablePrefix;
    private final List<WhereCondition> whereConditions;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    WhereCollector(org.greenrobot.greendao.AbstractDao<T, ?> r2, java.lang.String r3) {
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
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.whereConditions = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.WhereCollector.<init>(org.greenrobot.greendao.AbstractDao, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void add(org.greenrobot.greendao.query.WhereCondition r4, org.greenrobot.greendao.query.WhereCondition... r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.checkCondition(r4)
            java.util.List<org.greenrobot.greendao.query.WhereCondition> r0 = r3.whereConditions
            r0.add(r4)
            int r4 = r5.length
            r0 = 0
        Lf:
            if (r0 >= r4) goto L1e
            r1 = r5[r0]
            r3.checkCondition(r1)
            java.util.List<org.greenrobot.greendao.query.WhereCondition> r2 = r3.whereConditions
            r2.add(r1)
            int r0 = r0 + 1
            goto Lf
        L1e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.WhereCollector.add(org.greenrobot.greendao.query.WhereCondition, org.greenrobot.greendao.query.WhereCondition[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    org.greenrobot.greendao.query.WhereCondition combineWhereConditions(java.lang.String r4, org.greenrobot.greendao.query.WhereCondition r5, org.greenrobot.greendao.query.WhereCondition r6, org.greenrobot.greendao.query.WhereCondition... r7) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "("
            r0.<init>(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r3.addCondition(r0, r1, r5)
            r0.append(r4)
            r3.addCondition(r0, r1, r6)
            int r5 = r7.length
            r6 = 0
        L1c:
            if (r6 >= r5) goto L29
            r2 = r7[r6]
            r0.append(r4)
            r3.addCondition(r0, r1, r2)
            int r6 = r6 + 1
            goto L1c
        L29:
            r4 = 41
            r0.append(r4)
            org.greenrobot.greendao.query.WhereCondition$StringCondition r4 = new org.greenrobot.greendao.query.WhereCondition$StringCondition
            java.lang.String r5 = r0.toString()
            java.lang.Object[] r6 = r1.toArray()
            r4.<init>(r5, r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.WhereCollector.combineWhereConditions(java.lang.String, org.greenrobot.greendao.query.WhereCondition, org.greenrobot.greendao.query.WhereCondition, org.greenrobot.greendao.query.WhereCondition[]):org.greenrobot.greendao.query.WhereCondition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void addCondition(java.lang.StringBuilder r2, java.util.List<java.lang.Object> r3, org.greenrobot.greendao.query.WhereCondition r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.checkCondition(r4)
            java.lang.String r0 = r1.tablePrefix
            r4.appendTo(r2, r0)
            r4.appendValuesTo(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.WhereCollector.addCondition(java.lang.StringBuilder, java.util.List, org.greenrobot.greendao.query.WhereCondition):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void checkCondition(org.greenrobot.greendao.query.WhereCondition r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2 instanceof org.greenrobot.greendao.query.WhereCondition.PropertyCondition
            if (r0 == 0) goto L10
            org.greenrobot.greendao.query.WhereCondition$PropertyCondition r2 = (org.greenrobot.greendao.query.WhereCondition.PropertyCondition) r2
            org.greenrobot.greendao.Property r2 = r2.property
            r1.checkProperty(r2)
        L10:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.WhereCollector.checkCondition(org.greenrobot.greendao.query.WhereCondition):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void checkProperty(org.greenrobot.greendao.Property r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.AbstractDao<T, ?> r0 = r4.dao
            if (r0 == 0) goto L3c
            org.greenrobot.greendao.Property[] r0 = r0.getProperties()
            int r1 = r0.length
            r2 = 0
        Lf:
            if (r2 >= r1) goto L19
            r3 = r0[r2]
            if (r5 != r3) goto L16
            goto L3c
        L16:
            int r2 = r2 + 1
            goto Lf
        L19:
            org.greenrobot.greendao.DaoException r0 = new org.greenrobot.greendao.DaoException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Property '"
            r1.<init>(r2)
            java.lang.String r5 = r5.name
            java.lang.StringBuilder r5 = r1.append(r5)
            java.lang.String r1 = "' is not part of "
            java.lang.StringBuilder r5 = r5.append(r1)
            org.greenrobot.greendao.AbstractDao<T, ?> r1 = r4.dao
            java.lang.StringBuilder r5 = r5.append(r1)
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            throw r0
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.WhereCollector.checkProperty(org.greenrobot.greendao.Property):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void appendWhereClause(java.lang.StringBuilder r3, java.lang.String r4, java.util.List<java.lang.Object> r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<org.greenrobot.greendao.query.WhereCondition> r0 = r2.whereConditions
            java.util.ListIterator r0 = r0.listIterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L29
            boolean r1 = r0.hasPrevious()
            if (r1 == 0) goto L1c
            java.lang.String r1 = " AND "
            r3.append(r1)
        L1c:
            java.lang.Object r1 = r0.next()
            org.greenrobot.greendao.query.WhereCondition r1 = (org.greenrobot.greendao.query.WhereCondition) r1
            r1.appendTo(r3, r4)
            r1.appendValuesTo(r5)
            goto Lb
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.WhereCollector.appendWhereClause(java.lang.StringBuilder, java.lang.String, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean isEmpty() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<org.greenrobot.greendao.query.WhereCondition> r0 = r1.whereConditions
            boolean r0 = r0.isEmpty()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.WhereCollector.isEmpty():boolean");
    }
}
