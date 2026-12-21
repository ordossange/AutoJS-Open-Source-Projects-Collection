package com.google.firebase.database.core.persistence;

import com.google.firebase.database.core.view.QuerySpec;

/* JADX INFO: loaded from: classes.dex */
public final class TrackedQuery {
    public final boolean active;
    public final boolean complete;
    public final long id;
    public final long lastUse;
    public final QuerySpec querySpec;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public TrackedQuery(long r2, com.google.firebase.database.core.view.QuerySpec r4, long r5, boolean r7, boolean r8) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.id = r2
            boolean r2 = r4.loadsAllData()
            if (r2 == 0) goto L1f
            boolean r2 = r4.isDefault()
            if (r2 == 0) goto L17
            goto L1f
        L17:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Can't create TrackedQuery for a non-default query that loads all data"
            r2.<init>(r3)
            throw r2
        L1f:
            r1.querySpec = r4
            r1.lastUse = r5
            r1.complete = r7
            r1.active = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQuery.<init>(long, com.google.firebase.database.core.view.QuerySpec, long, boolean, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.persistence.TrackedQuery updateLastUse(long r10) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.TrackedQuery r8 = new com.google.firebase.database.core.persistence.TrackedQuery
            long r1 = r9.id
            com.google.firebase.database.core.view.QuerySpec r3 = r9.querySpec
            boolean r6 = r9.complete
            boolean r7 = r9.active
            r0 = r8
            r4 = r10
            r0.<init>(r1, r3, r4, r6, r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQuery.updateLastUse(long):com.google.firebase.database.core.persistence.TrackedQuery");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.persistence.TrackedQuery setComplete() {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.TrackedQuery r8 = new com.google.firebase.database.core.persistence.TrackedQuery
            long r1 = r9.id
            com.google.firebase.database.core.view.QuerySpec r3 = r9.querySpec
            long r4 = r9.lastUse
            r6 = 1
            boolean r7 = r9.active
            r0 = r8
            r0.<init>(r1, r3, r4, r6, r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQuery.setComplete():com.google.firebase.database.core.persistence.TrackedQuery");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.persistence.TrackedQuery setActiveState(boolean r10) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.persistence.TrackedQuery r8 = new com.google.firebase.database.core.persistence.TrackedQuery
            long r1 = r9.id
            com.google.firebase.database.core.view.QuerySpec r3 = r9.querySpec
            long r4 = r9.lastUse
            boolean r6 = r9.complete
            r0 = r8
            r7 = r10
            r0.<init>(r1, r3, r4, r6, r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQuery.setActiveState(boolean):com.google.firebase.database.core.persistence.TrackedQuery");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r7 != r6) goto L9
            return r0
        L9:
            r1 = 0
            if (r7 == 0) goto L42
            java.lang.Class r2 = r7.getClass()
            java.lang.Class r3 = r6.getClass()
            if (r2 == r3) goto L17
            goto L42
        L17:
            com.google.firebase.database.core.persistence.TrackedQuery r7 = (com.google.firebase.database.core.persistence.TrackedQuery) r7
            long r2 = r6.id
            long r4 = r7.id
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L40
            com.google.firebase.database.core.view.QuerySpec r2 = r6.querySpec
            com.google.firebase.database.core.view.QuerySpec r3 = r7.querySpec
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L40
            long r2 = r6.lastUse
            long r4 = r7.lastUse
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L40
            boolean r2 = r6.complete
            boolean r3 = r7.complete
            if (r2 != r3) goto L40
            boolean r2 = r6.active
            boolean r7 = r7.active
            if (r2 != r7) goto L40
            goto L41
        L40:
            r0 = r1
        L41:
            return r0
        L42:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQuery.equals(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int hashCode() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r3.id
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            com.google.firebase.database.core.view.QuerySpec r1 = r3.querySpec
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.lastUse
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r3.complete
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r3.active
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQuery.hashCode():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String toString() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TrackedQuery{id="
            r0.<init>(r1)
            long r1 = r3.id
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", querySpec="
            java.lang.StringBuilder r0 = r0.append(r1)
            com.google.firebase.database.core.view.QuerySpec r1 = r3.querySpec
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", lastUse="
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.lastUse
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", complete="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r3.complete
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", active="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r3.active
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "}"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.persistence.TrackedQuery.toString():java.lang.String");
    }
}
