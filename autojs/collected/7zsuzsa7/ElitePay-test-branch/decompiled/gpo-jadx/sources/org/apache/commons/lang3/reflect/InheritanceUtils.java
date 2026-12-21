package org.apache.commons.lang3.reflect;

/* JADX INFO: loaded from: classes2.dex */
public class InheritanceUtils {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public InheritanceUtils() {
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
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.reflect.InheritanceUtils.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int distance(java.lang.Class<?> r3, java.lang.Class<?> r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -1
            if (r3 == 0) goto L2c
            if (r4 != 0) goto Lb
            goto L2c
        Lb:
            boolean r1 = r3.equals(r4)
            if (r1 == 0) goto L13
            r3 = 0
            return r3
        L13:
            java.lang.Class r3 = r3.getSuperclass()
            boolean r1 = r4.equals(r3)
            int r1 = org.apache.commons.lang3.BooleanUtils.toInteger(r1)
            r2 = 1
            if (r1 != r2) goto L23
            return r1
        L23:
            int r3 = distance(r3, r4)
            int r1 = r1 + r3
            if (r1 <= 0) goto L2c
            int r0 = r1 + 1
        L2c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.reflect.InheritanceUtils.distance(java.lang.Class, java.lang.Class):int");
    }
}
