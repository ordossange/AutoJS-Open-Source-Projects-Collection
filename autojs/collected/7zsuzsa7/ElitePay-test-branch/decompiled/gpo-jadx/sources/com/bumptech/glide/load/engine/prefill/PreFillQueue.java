package com.bumptech.glide.load.engine.prefill;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class PreFillQueue {
    private final Map<PreFillType, Integer> bitmapsPerType;
    private int bitmapsRemaining;
    private int keyIndex;
    private final List<PreFillType> keyList;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public PreFillQueue(java.util.Map<com.bumptech.glide.load.engine.prefill.PreFillType, java.lang.Integer> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            r2.bitmapsPerType = r3
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.Set r1 = r3.keySet()
            r0.<init>(r1)
            r2.keyList = r0
            java.util.Collection r3 = r3.values()
            java.util.Iterator r3 = r3.iterator()
        L1d:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L33
            java.lang.Object r0 = r3.next()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r1 = r2.bitmapsRemaining
            int r0 = r0.intValue()
            int r1 = r1 + r0
            r2.bitmapsRemaining = r1
            goto L1d
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.prefill.PreFillQueue.<init>(java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.bumptech.glide.load.engine.prefill.PreFillType remove() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.bumptech.glide.load.engine.prefill.PreFillType> r0 = r4.keyList
            int r1 = r4.keyIndex
            java.lang.Object r0 = r0.get(r1)
            com.bumptech.glide.load.engine.prefill.PreFillType r0 = (com.bumptech.glide.load.engine.prefill.PreFillType) r0
            java.util.Map<com.bumptech.glide.load.engine.prefill.PreFillType, java.lang.Integer> r1 = r4.bitmapsPerType
            java.lang.Object r1 = r1.get(r0)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r2 = r1.intValue()
            r3 = 1
            if (r2 != r3) goto L2b
            java.util.Map<com.bumptech.glide.load.engine.prefill.PreFillType, java.lang.Integer> r1 = r4.bitmapsPerType
            r1.remove(r0)
            java.util.List<com.bumptech.glide.load.engine.prefill.PreFillType> r1 = r4.keyList
            int r2 = r4.keyIndex
            r1.remove(r2)
            goto L39
        L2b:
            java.util.Map<com.bumptech.glide.load.engine.prefill.PreFillType, java.lang.Integer> r2 = r4.bitmapsPerType
            int r1 = r1.intValue()
            int r1 = r1 - r3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2.put(r0, r1)
        L39:
            int r1 = r4.bitmapsRemaining
            int r1 = r1 - r3
            r4.bitmapsRemaining = r1
            java.util.List<com.bumptech.glide.load.engine.prefill.PreFillType> r1 = r4.keyList
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L48
            r1 = 0
            goto L52
        L48:
            int r1 = r4.keyIndex
            int r1 = r1 + r3
            java.util.List<com.bumptech.glide.load.engine.prefill.PreFillType> r2 = r4.keyList
            int r2 = r2.size()
            int r1 = r1 % r2
        L52:
            r4.keyIndex = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.prefill.PreFillQueue.remove():com.bumptech.glide.load.engine.prefill.PreFillType");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getSize() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.bitmapsRemaining
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.prefill.PreFillQueue.getSize():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isEmpty() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.bitmapsRemaining
            if (r0 != 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.prefill.PreFillQueue.isEmpty():boolean");
    }
}
