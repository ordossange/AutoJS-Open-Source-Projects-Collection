package ucu082.gofkg3.zQOAa7.e9jHJ2;

/* JADX INFO: loaded from: classes3.dex */
public class eJeED2 extends yfcSx1 {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public eJeED2() {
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
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gofkg3.zQOAa7.e9jHJ2.eJeED2.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isOctalDigit(char r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 48
            if (r2 < r0) goto Lf
            r0 = 55
            if (r2 > r0) goto Lf
            r2 = 1
            goto L10
        Lf:
            r2 = 0
        L10:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gofkg3.zQOAa7.e9jHJ2.eJeED2.isOctalDigit(char):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isZeroToThree(char r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 48
            if (r2 < r0) goto Lf
            r0 = 51
            if (r2 > r0) goto Lf
            r2 = 1
            goto L10
        Lf:
            r2 = 0
        L10:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gofkg3.zQOAa7.e9jHJ2.eJeED2.isZeroToThree(char):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // ucu082.gofkg3.zQOAa7.e9jHJ2.yfcSx1
    public int translate(java.lang.CharSequence r7, int r8, java.io.Writer r9) throws java.io.IOException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r7.length()
            int r0 = r0 - r8
            r1 = 1
            int r0 = r0 - r1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            char r3 = r7.charAt(r8)
            r4 = 92
            if (r3 != r4) goto L77
            if (r0 <= 0) goto L77
            int r3 = r8 + 1
            char r4 = r7.charAt(r3)
            boolean r4 = r6.isOctalDigit(r4)
            if (r4 == 0) goto L77
        L28:
            int r4 = r8 + 2
            int r8 = r8 + 3
            char r5 = r7.charAt(r3)
            r2.append(r5)
            if (r0 <= r1) goto L64
            char r5 = r7.charAt(r4)
            boolean r5 = r6.isOctalDigit(r5)
            if (r5 == 0) goto L64
            char r4 = r7.charAt(r4)
            r2.append(r4)
            r4 = 2
            if (r0 <= r4) goto L64
            char r0 = r7.charAt(r3)
            boolean r0 = r6.isZeroToThree(r0)
            if (r0 == 0) goto L64
            char r0 = r7.charAt(r8)
            boolean r0 = r6.isOctalDigit(r0)
            if (r0 == 0) goto L64
            char r7 = r7.charAt(r8)
            r2.append(r7)
        L64:
            java.lang.String r7 = r2.toString()
            r8 = 8
            int r7 = java.lang.Integer.parseInt(r7, r8)
            r9.write(r7)
            int r7 = r2.length()
            int r7 = r7 + r1
            return r7
        L77:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gofkg3.zQOAa7.e9jHJ2.eJeED2.translate(java.lang.CharSequence, int, java.io.Writer):int");
    }
}
