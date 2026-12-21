package com.google.zxing.oned.rss;

/* JADX INFO: loaded from: classes2.dex */
public final class RSSUtils {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private RSSUtils() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.RSSUtils.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int getRSSvalue(int[] r17, int r18, boolean r19) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r17
            r1 = r18
            int r2 = r0.length
            int r3 = r0.length
            r5 = 0
            r6 = 0
        Ld:
            if (r5 >= r3) goto L15
            r7 = r0[r5]
            int r6 = r6 + r7
            int r5 = r5 + 1
            goto Ld
        L15:
            r3 = 0
            r5 = 0
            r7 = 0
        L18:
            int r8 = r2 + (-1)
            if (r3 >= r8) goto L75
            r9 = 1
            int r10 = r9 << r3
            r7 = r7 | r10
            r11 = r9
        L21:
            r12 = r0[r3]
            if (r11 >= r12) goto L6f
            int r12 = r6 - r11
            int r13 = r12 + (-1)
            int r14 = r2 - r3
            int r15 = r14 + (-2)
            int r13 = combins(r13, r15)
            if (r19 == 0) goto L42
            if (r7 != 0) goto L42
            int r4 = r14 + (-1)
            int r9 = r12 - r4
            if (r9 < r4) goto L42
            int r4 = r12 - r14
            int r4 = combins(r4, r15)
            int r13 = r13 - r4
        L42:
            int r4 = r14 + (-1)
            r9 = 1
            if (r4 <= r9) goto L62
            int r4 = r12 - r15
            r15 = 0
        L4a:
            if (r4 <= r1) goto L5d
            int r16 = r12 - r4
            int r0 = r16 + (-1)
            int r9 = r14 + (-3)
            int r0 = combins(r0, r9)
            int r15 = r15 + r0
            int r4 = r4 + (-1)
            r0 = r17
            r9 = 1
            goto L4a
        L5d:
            int r0 = r8 - r3
            int r15 = r15 * r0
            int r13 = r13 - r15
            goto L66
        L62:
            if (r12 <= r1) goto L66
            int r13 = r13 + (-1)
        L66:
            int r5 = r5 + r13
            int r11 = r11 + 1
            int r0 = ~r10
            r7 = r7 & r0
            r9 = 1
            r0 = r17
            goto L21
        L6f:
            int r6 = r6 - r11
            int r3 = r3 + 1
            r0 = r17
            goto L18
        L75:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.RSSUtils.getRSSvalue(int[], int, boolean):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int combins(int r4, int r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4 - r5
            if (r0 <= r5) goto Lc
            r3 = r0
            r0 = r5
            r5 = r3
        Lc:
            r1 = 1
            r2 = r1
        Le:
            if (r4 <= r5) goto L19
            int r1 = r1 * r4
            if (r2 > r0) goto L16
            int r1 = r1 / r2
            int r2 = r2 + 1
        L16:
            int r4 = r4 + (-1)
            goto Le
        L19:
            if (r2 > r0) goto L1f
            int r1 = r1 / r2
            int r2 = r2 + 1
            goto L19
        L1f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.RSSUtils.combins(int, int):int");
    }
}
