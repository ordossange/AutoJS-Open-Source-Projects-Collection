package com.google.android.gms.common;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzd {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int zza(int r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1 = 2
            r2 = 3
            int[] r1 = new int[]{r0, r1, r2}
            r3 = 0
        Ld:
            if (r3 >= r2) goto L1d
            r4 = r1[r3]
            int r5 = r4 + (-1)
            if (r4 == 0) goto L1b
            if (r5 != r6) goto L18
            return r4
        L18:
            int r3 = r3 + 1
            goto Ld
        L1b:
            r6 = 0
            throw r6
        L1d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.zzd.zza(int):int");
    }
}
