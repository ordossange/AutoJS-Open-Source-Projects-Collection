package androidx.constraintlayout.core.motion.utils;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class KeyCache {
    HashMap<Object, HashMap<String, float[]>> map;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public KeyCache() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.map = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCache.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setFloatValue(java.lang.Object r3, java.lang.String r4, int r5, float r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap<java.lang.Object, java.util.HashMap<java.lang.String, float[]>> r0 = r2.map
            boolean r0 = r0.containsKey(r3)
            if (r0 != 0) goto L21
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            int r1 = r5 + 1
            float[] r1 = new float[r1]
            r1[r5] = r6
            r0.put(r4, r1)
            java.util.HashMap<java.lang.Object, java.util.HashMap<java.lang.String, float[]>> r4 = r2.map
            r4.put(r3, r0)
            goto L5e
        L21:
            java.util.HashMap<java.lang.Object, java.util.HashMap<java.lang.String, float[]>> r0 = r2.map
            java.lang.Object r0 = r0.get(r3)
            java.util.HashMap r0 = (java.util.HashMap) r0
            if (r0 != 0) goto L30
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
        L30:
            boolean r1 = r0.containsKey(r4)
            if (r1 != 0) goto L45
            int r1 = r5 + 1
            float[] r1 = new float[r1]
            r1[r5] = r6
            r0.put(r4, r1)
            java.util.HashMap<java.lang.Object, java.util.HashMap<java.lang.String, float[]>> r4 = r2.map
            r4.put(r3, r0)
            goto L5e
        L45:
            java.lang.Object r3 = r0.get(r4)
            float[] r3 = (float[]) r3
            if (r3 != 0) goto L50
            r3 = 0
            float[] r3 = new float[r3]
        L50:
            int r1 = r3.length
            if (r1 > r5) goto L59
            int r1 = r5 + 1
            float[] r3 = java.util.Arrays.copyOf(r3, r1)
        L59:
            r3[r5] = r6
            r0.put(r4, r3)
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCache.setFloatValue(java.lang.Object, java.lang.String, int, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getFloatValue(java.lang.Object r3, java.lang.String r4, int r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap<java.lang.Object, java.util.HashMap<java.lang.String, float[]>> r0 = r2.map
            boolean r0 = r0.containsKey(r3)
            r1 = 2143289344(0x7fc00000, float:NaN)
            if (r0 != 0) goto L10
            return r1
        L10:
            java.util.HashMap<java.lang.Object, java.util.HashMap<java.lang.String, float[]>> r0 = r2.map
            java.lang.Object r3 = r0.get(r3)
            java.util.HashMap r3 = (java.util.HashMap) r3
            if (r3 == 0) goto L30
            boolean r0 = r3.containsKey(r4)
            if (r0 != 0) goto L21
            goto L30
        L21:
            java.lang.Object r3 = r3.get(r4)
            float[] r3 = (float[]) r3
            if (r3 != 0) goto L2a
            return r1
        L2a:
            int r4 = r3.length
            if (r4 <= r5) goto L30
            r3 = r3[r5]
            return r3
        L30:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCache.getFloatValue(java.lang.Object, java.lang.String, int):float");
    }
}
