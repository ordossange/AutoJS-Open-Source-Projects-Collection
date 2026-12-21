package org.greenrobot.greendao.internal;

import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.identityscope.IdentityScope;

/* JADX INFO: loaded from: classes2.dex */
public final class DaoConfig implements Cloneable {
    public final String[] allColumns;
    public final Database db;
    private IdentityScope<?, ?> identityScope;
    public final boolean keyIsNumeric;
    public final String[] nonPkColumns;
    public final String[] pkColumns;
    public final Property pkProperty;
    public final Property[] properties;
    public final TableStatements statements;
    public final String tablename;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public /* bridge */ /* synthetic */ java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.internal.DaoConfig r0 = r1.m1698clone()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.DaoConfig.clone():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public DaoConfig(org.greenrobot.greendao.database.Database r10, java.lang.Class<? extends org.greenrobot.greendao.AbstractDao<?, ?>> r11) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.DaoConfig.<init>(org.greenrobot.greendao.database.Database, java.lang.Class):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static org.greenrobot.greendao.Property[] reflectProperties(java.lang.Class<? extends org.greenrobot.greendao.AbstractDao<?, ?>> r6) throws java.lang.ClassNotFoundException, java.lang.IllegalArgumentException, java.lang.IllegalAccessException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r6 = r6.getName()
            java.lang.StringBuilder r6 = r0.append(r6)
            java.lang.String r0 = "$Properties"
            java.lang.StringBuilder r6 = r6.append(r0)
            java.lang.String r6 = r6.toString()
            java.lang.Class r6 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r6)
            java.lang.reflect.Field[] r6 = r6.getDeclaredFields()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = r6.length
            r2 = 0
        L2b:
            if (r2 >= r1) goto L49
            r3 = r6[r2]
            int r4 = r3.getModifiers()
            r5 = 9
            r4 = r4 & r5
            if (r4 != r5) goto L46
            r4 = 0
            java.lang.Object r3 = r3.get(r4)
            boolean r4 = r3 instanceof org.greenrobot.greendao.Property
            if (r4 == 0) goto L46
            org.greenrobot.greendao.Property r3 = (org.greenrobot.greendao.Property) r3
            r0.add(r3)
        L46:
            int r2 = r2 + 1
            goto L2b
        L49:
            int r6 = r0.size()
            org.greenrobot.greendao.Property[] r6 = new org.greenrobot.greendao.Property[r6]
            java.util.Iterator r0 = r0.iterator()
        L53:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L72
            java.lang.Object r1 = r0.next()
            org.greenrobot.greendao.Property r1 = (org.greenrobot.greendao.Property) r1
            int r2 = r1.ordinal
            r2 = r6[r2]
            if (r2 != 0) goto L6a
            int r2 = r1.ordinal
            r6[r2] = r1
            goto L53
        L6a:
            org.greenrobot.greendao.DaoException r6 = new org.greenrobot.greendao.DaoException
            java.lang.String r0 = "Duplicate property ordinals"
            r6.<init>(r0)
            throw r6
        L72:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.DaoConfig.reflectProperties(java.lang.Class):org.greenrobot.greendao.Property[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public DaoConfig(org.greenrobot.greendao.internal.DaoConfig r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            org.greenrobot.greendao.database.Database r0 = r2.db
            r1.db = r0
            java.lang.String r0 = r2.tablename
            r1.tablename = r0
            org.greenrobot.greendao.Property[] r0 = r2.properties
            r1.properties = r0
            java.lang.String[] r0 = r2.allColumns
            r1.allColumns = r0
            java.lang.String[] r0 = r2.pkColumns
            r1.pkColumns = r0
            java.lang.String[] r0 = r2.nonPkColumns
            r1.nonPkColumns = r0
            org.greenrobot.greendao.Property r0 = r2.pkProperty
            r1.pkProperty = r0
            org.greenrobot.greendao.internal.TableStatements r0 = r2.statements
            r1.statements = r0
            boolean r2 = r2.keyIsNumeric
            r1.keyIsNumeric = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.DaoConfig.<init>(org.greenrobot.greendao.internal.DaoConfig):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public org.greenrobot.greendao.internal.DaoConfig m1698clone() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.internal.DaoConfig r0 = new org.greenrobot.greendao.internal.DaoConfig
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.DaoConfig.m1698clone():org.greenrobot.greendao.internal.DaoConfig");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.greendao.identityscope.IdentityScope<?, ?> getIdentityScope() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.identityscope.IdentityScope<?, ?> r0 = r1.identityScope
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.DaoConfig.getIdentityScope():org.greenrobot.greendao.identityscope.IdentityScope");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void clearIdentityScope() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.identityscope.IdentityScope<?, ?> r0 = r1.identityScope
            if (r0 == 0) goto Lc
            r0.clear()
        Lc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.DaoConfig.clearIdentityScope():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setIdentityScope(org.greenrobot.greendao.identityscope.IdentityScope<?, ?> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.identityScope = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.DaoConfig.setIdentityScope(org.greenrobot.greendao.identityscope.IdentityScope):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void initIdentityScope(org.greenrobot.greendao.identityscope.IdentityScopeType r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.identityscope.IdentityScopeType r0 = org.greenrobot.greendao.identityscope.IdentityScopeType.None
            if (r4 != r0) goto Ld
            r4 = 0
            r3.identityScope = r4
            goto L24
        Ld:
            org.greenrobot.greendao.identityscope.IdentityScopeType r0 = org.greenrobot.greendao.identityscope.IdentityScopeType.Session
            if (r4 != r0) goto L25
            boolean r4 = r3.keyIsNumeric
            if (r4 == 0) goto L1d
            org.greenrobot.greendao.identityscope.IdentityScopeLong r4 = new org.greenrobot.greendao.identityscope.IdentityScopeLong
            r4.<init>()
            r3.identityScope = r4
            goto L24
        L1d:
            org.greenrobot.greendao.identityscope.IdentityScopeObject r4 = new org.greenrobot.greendao.identityscope.IdentityScopeObject
            r4.<init>()
            r3.identityScope = r4
        L24:
            return
        L25:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unsupported type: "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.DaoConfig.initIdentityScope(org.greenrobot.greendao.identityscope.IdentityScopeType):void");
    }
}
