package com.google.android.gms.common;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzy {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int zza(int r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 6
            int[] r1 = new int[r0]
            r1 = {x001e: FILL_ARRAY_DATA , data: [1, 2, 3, 4, 5, 6} // fill-array
            r2 = 0
        Lc:
            if (r2 >= r0) goto L1c
            r3 = r1[r2]
            int r4 = r3 + (-1)
            if (r3 == 0) goto L1a
            if (r4 != r5) goto L17
            return r3
        L17:
            int r2 = r2 + 1
            goto Lc
        L1a:
            r5 = 0
            throw r5
        L1c:
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.zzy.zza(int):int");
    }
}
