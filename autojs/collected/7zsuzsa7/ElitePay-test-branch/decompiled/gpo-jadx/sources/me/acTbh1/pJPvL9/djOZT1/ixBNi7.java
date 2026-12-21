package me.acTbh1.pJPvL9.djOZT1;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ixBNi7 {
    private boolean isRun;
    private List<String> mCancelAdaptList;
    private Map<String, t8D9i8> mExternalAdaptInfos;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ixBNi7() {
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
        throw new UnsupportedOperationException("Method not decompiled: me.acTbh1.pJPvL9.djOZT1.ixBNi7.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized me.acTbh1.pJPvL9.djOZT1.ixBNi7 addCancelAdaptOfActivity(java.lang.Class<?> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            java.lang.String r0 = "targetClass == null"
            me.acTbh1.pJPvL9.zQOAa7.psV6o8.checkNotNull(r2, r0)     // Catch: java.lang.Throwable -> L28
            boolean r0 = r1.isRun     // Catch: java.lang.Throwable -> L28
            if (r0 != 0) goto L12
            r0 = 1
            r1.isRun = r0     // Catch: java.lang.Throwable -> L28
        L12:
            java.util.List<java.lang.String> r0 = r1.mCancelAdaptList     // Catch: java.lang.Throwable -> L28
            if (r0 != 0) goto L1d
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L28
            r0.<init>()     // Catch: java.lang.Throwable -> L28
            r1.mCancelAdaptList = r0     // Catch: java.lang.Throwable -> L28
        L1d:
            java.util.List<java.lang.String> r0 = r1.mCancelAdaptList     // Catch: java.lang.Throwable -> L28
            java.lang.String r2 = r2.getCanonicalName()     // Catch: java.lang.Throwable -> L28
            r0.add(r2)     // Catch: java.lang.Throwable -> L28
            monitor-exit(r1)
            return r1
        L28:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L28
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: me.acTbh1.pJPvL9.djOZT1.ixBNi7.addCancelAdaptOfActivity(java.lang.Class):me.acTbh1.pJPvL9.djOZT1.ixBNi7");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized me.acTbh1.pJPvL9.djOZT1.ixBNi7 addExternalAdaptInfoOfActivity(java.lang.Class<?> r3, me.acTbh1.pJPvL9.djOZT1.t8D9i8 r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            java.lang.String r0 = "targetClass == null"
            me.acTbh1.pJPvL9.zQOAa7.psV6o8.checkNotNull(r3, r0)     // Catch: java.lang.Throwable -> L2a
            boolean r0 = r2.isRun     // Catch: java.lang.Throwable -> L2a
            if (r0 != 0) goto L12
            r0 = 1
            r2.isRun = r0     // Catch: java.lang.Throwable -> L2a
        L12:
            java.util.Map<java.lang.String, me.acTbh1.pJPvL9.djOZT1.t8D9i8> r0 = r2.mExternalAdaptInfos     // Catch: java.lang.Throwable -> L2a
            if (r0 != 0) goto L1f
            java.util.HashMap r0 = new java.util.HashMap     // Catch: java.lang.Throwable -> L2a
            r1 = 16
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L2a
            r2.mExternalAdaptInfos = r0     // Catch: java.lang.Throwable -> L2a
        L1f:
            java.util.Map<java.lang.String, me.acTbh1.pJPvL9.djOZT1.t8D9i8> r0 = r2.mExternalAdaptInfos     // Catch: java.lang.Throwable -> L2a
            java.lang.String r3 = r3.getCanonicalName()     // Catch: java.lang.Throwable -> L2a
            r0.put(r3, r4)     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r2)
            return r2
        L2a:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2a
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: me.acTbh1.pJPvL9.djOZT1.ixBNi7.addExternalAdaptInfoOfActivity(java.lang.Class, me.acTbh1.pJPvL9.djOZT1.t8D9i8):me.acTbh1.pJPvL9.djOZT1.ixBNi7");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized me.acTbh1.pJPvL9.djOZT1.t8D9i8 getExternalAdaptInfoOfActivity(java.lang.Class<?> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            java.lang.String r0 = "targetClass == null"
            me.acTbh1.pJPvL9.zQOAa7.psV6o8.checkNotNull(r2, r0)     // Catch: java.lang.Throwable -> L1e
            java.util.Map<java.lang.String, me.acTbh1.pJPvL9.djOZT1.t8D9i8> r0 = r1.mExternalAdaptInfos     // Catch: java.lang.Throwable -> L1e
            if (r0 != 0) goto L12
            monitor-exit(r1)
            r2 = 0
            return r2
        L12:
            java.lang.String r2 = r2.getCanonicalName()     // Catch: java.lang.Throwable -> L1e
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Throwable -> L1e
            me.acTbh1.pJPvL9.djOZT1.t8D9i8 r2 = (me.acTbh1.pJPvL9.djOZT1.t8D9i8) r2     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r1)
            return r2
        L1e:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1e
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: me.acTbh1.pJPvL9.djOZT1.ixBNi7.getExternalAdaptInfoOfActivity(java.lang.Class):me.acTbh1.pJPvL9.djOZT1.t8D9i8");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized boolean isCancelAdapt(java.lang.Class<?> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            java.lang.String r0 = "targetClass == null"
            me.acTbh1.pJPvL9.zQOAa7.psV6o8.checkNotNull(r2, r0)     // Catch: java.lang.Throwable -> L1c
            java.util.List<java.lang.String> r0 = r1.mCancelAdaptList     // Catch: java.lang.Throwable -> L1c
            if (r0 != 0) goto L12
            monitor-exit(r1)
            r2 = 0
            return r2
        L12:
            java.lang.String r2 = r2.getCanonicalName()     // Catch: java.lang.Throwable -> L1c
            boolean r2 = r0.contains(r2)     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r1)
            return r2
        L1c:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1c
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: me.acTbh1.pJPvL9.djOZT1.ixBNi7.isCancelAdapt(java.lang.Class):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isRun() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isRun
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: me.acTbh1.pJPvL9.djOZT1.ixBNi7.isRun():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public me.acTbh1.pJPvL9.djOZT1.ixBNi7 setRun(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.isRun = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: me.acTbh1.pJPvL9.djOZT1.ixBNi7.setRun(boolean):me.acTbh1.pJPvL9.djOZT1.ixBNi7");
    }
}
