package org.greenrobot.greendao.query;

/* JADX INFO: loaded from: classes2.dex */
public class DeleteQuery<T> extends AbstractQuery<T> {
    private final QueryData<T> queryData;

    private static final class QueryData<T2> extends AbstractQueryData<T2, DeleteQuery<T2>> {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ QueryData(org.greenrobot.greendao.AbstractDao r2, java.lang.String r3, java.lang.String[] r4, org.greenrobot.greendao.query.DeleteQuery.AnonymousClass1 r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.DeleteQuery.QueryData.<init>(org.greenrobot.greendao.AbstractDao, java.lang.String, java.lang.String[], org.greenrobot.greendao.query.DeleteQuery$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.greenrobot.greendao.query.AbstractQueryData
        protected /* bridge */ /* synthetic */ org.greenrobot.greendao.query.AbstractQuery createQuery() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.greenrobot.greendao.query.DeleteQuery r0 = r1.createQuery()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.DeleteQuery.QueryData.createQuery():org.greenrobot.greendao.query.AbstractQuery");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private QueryData(org.greenrobot.greendao.AbstractDao<T2, ?> r2, java.lang.String r3, java.lang.String[] r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.DeleteQuery.QueryData.<init>(org.greenrobot.greendao.AbstractDao, java.lang.String, java.lang.String[]):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.greenrobot.greendao.query.AbstractQueryData
        protected org.greenrobot.greendao.query.DeleteQuery<T2> createQuery() {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.greenrobot.greendao.query.DeleteQuery r6 = new org.greenrobot.greendao.query.DeleteQuery
                org.greenrobot.greendao.AbstractDao<T, ?> r2 = r7.dao
                java.lang.String r3 = r7.sql
                java.lang.String[] r0 = r7.initialValues
                java.lang.Object r0 = r0.clone()
                r4 = r0
                java.lang.String[] r4 = (java.lang.String[]) r4
                r5 = 0
                r0 = r6
                r1 = r7
                r0.<init>(r1, r2, r3, r4, r5)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.DeleteQuery.QueryData.createQuery():org.greenrobot.greendao.query.DeleteQuery");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* synthetic */ DeleteQuery(org.greenrobot.greendao.query.DeleteQuery.QueryData r2, org.greenrobot.greendao.AbstractDao r3, java.lang.String r4, java.lang.String[] r5, org.greenrobot.greendao.query.DeleteQuery.AnonymousClass1 r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.DeleteQuery.<init>(org.greenrobot.greendao.query.DeleteQuery$QueryData, org.greenrobot.greendao.AbstractDao, java.lang.String, java.lang.String[], org.greenrobot.greendao.query.DeleteQuery$1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.greenrobot.greendao.query.AbstractQuery
    public /* bridge */ /* synthetic */ org.greenrobot.greendao.query.AbstractQuery setParameter(int r2, java.lang.Boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.query.DeleteQuery r2 = r1.setParameter(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.DeleteQuery.setParameter(int, java.lang.Boolean):org.greenrobot.greendao.query.AbstractQuery");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.greenrobot.greendao.query.AbstractQuery
    public /* bridge */ /* synthetic */ org.greenrobot.greendao.query.AbstractQuery setParameter(int r2, java.lang.Object r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.query.DeleteQuery r2 = r1.setParameter(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.DeleteQuery.setParameter(int, java.lang.Object):org.greenrobot.greendao.query.AbstractQuery");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.greenrobot.greendao.query.AbstractQuery
    public /* bridge */ /* synthetic */ org.greenrobot.greendao.query.AbstractQuery setParameter(int r2, java.util.Date r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.query.DeleteQuery r2 = r1.setParameter(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.DeleteQuery.setParameter(int, java.util.Date):org.greenrobot.greendao.query.AbstractQuery");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static <T2> org.greenrobot.greendao.query.DeleteQuery<T2> create(org.greenrobot.greendao.AbstractDao<T2, ?> r2, java.lang.String r3, java.lang.Object[] r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.query.DeleteQuery$QueryData r0 = new org.greenrobot.greendao.query.DeleteQuery$QueryData
            java.lang.String[] r4 = toStringArray(r4)
            r1 = 0
            r0.<init>(r2, r3, r4, r1)
            org.greenrobot.greendao.query.AbstractQuery r2 = r0.forCurrentThread()
            org.greenrobot.greendao.query.DeleteQuery r2 = (org.greenrobot.greendao.query.DeleteQuery) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.DeleteQuery.create(org.greenrobot.greendao.AbstractDao, java.lang.String, java.lang.Object[]):org.greenrobot.greendao.query.DeleteQuery");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private DeleteQuery(org.greenrobot.greendao.query.DeleteQuery.QueryData<T> r2, org.greenrobot.greendao.AbstractDao<T, ?> r3, java.lang.String r4, java.lang.String[] r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r3, r4, r5)
            r1.queryData = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.DeleteQuery.<init>(org.greenrobot.greendao.query.DeleteQuery$QueryData, org.greenrobot.greendao.AbstractDao, java.lang.String, java.lang.String[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.query.DeleteQuery<T> forCurrentThread() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.query.DeleteQuery$QueryData<T> r0 = r1.queryData
            org.greenrobot.greendao.query.AbstractQuery r0 = r0.forCurrentThread(r1)
            org.greenrobot.greendao.query.DeleteQuery r0 = (org.greenrobot.greendao.query.DeleteQuery) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.DeleteQuery.forCurrentThread():org.greenrobot.greendao.query.DeleteQuery");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void executeDeleteWithoutDetachingEntities() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.checkThread()
            org.greenrobot.greendao.AbstractDao<T, ?> r0 = r4.dao
            org.greenrobot.greendao.database.Database r0 = r0.getDatabase()
            boolean r1 = r0.isDbLockedByCurrentThread()
            if (r1 == 0) goto L22
            org.greenrobot.greendao.AbstractDao<T, ?> r0 = r4.dao
            org.greenrobot.greendao.database.Database r0 = r0.getDatabase()
            java.lang.String r1 = r4.sql
            java.lang.String[] r2 = r4.parameters
            r0.execSQL(r1, r2)
            goto L38
        L22:
            r0.beginTransaction()
            org.greenrobot.greendao.AbstractDao<T, ?> r1 = r4.dao     // Catch: java.lang.Throwable -> L39
            org.greenrobot.greendao.database.Database r1 = r1.getDatabase()     // Catch: java.lang.Throwable -> L39
            java.lang.String r2 = r4.sql     // Catch: java.lang.Throwable -> L39
            java.lang.String[] r3 = r4.parameters     // Catch: java.lang.Throwable -> L39
            r1.execSQL(r2, r3)     // Catch: java.lang.Throwable -> L39
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L39
            r0.endTransaction()
        L38:
            return
        L39:
            r1 = move-exception
            r0.endTransaction()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.DeleteQuery.executeDeleteWithoutDetachingEntities():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.greenrobot.greendao.query.AbstractQuery
    public org.greenrobot.greendao.query.DeleteQuery<T> setParameter(int r2, java.lang.Object r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.query.AbstractQuery r2 = super.setParameter(r2, r3)
            org.greenrobot.greendao.query.DeleteQuery r2 = (org.greenrobot.greendao.query.DeleteQuery) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.DeleteQuery.setParameter(int, java.lang.Object):org.greenrobot.greendao.query.DeleteQuery");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.greenrobot.greendao.query.AbstractQuery
    public org.greenrobot.greendao.query.DeleteQuery<T> setParameter(int r2, java.util.Date r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.query.AbstractQuery r2 = super.setParameter(r2, r3)
            org.greenrobot.greendao.query.DeleteQuery r2 = (org.greenrobot.greendao.query.DeleteQuery) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.DeleteQuery.setParameter(int, java.util.Date):org.greenrobot.greendao.query.DeleteQuery");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.greenrobot.greendao.query.AbstractQuery
    public org.greenrobot.greendao.query.DeleteQuery<T> setParameter(int r2, java.lang.Boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.query.AbstractQuery r2 = super.setParameter(r2, r3)
            org.greenrobot.greendao.query.DeleteQuery r2 = (org.greenrobot.greendao.query.DeleteQuery) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.query.DeleteQuery.setParameter(int, java.lang.Boolean):org.greenrobot.greendao.query.DeleteQuery");
    }
}
