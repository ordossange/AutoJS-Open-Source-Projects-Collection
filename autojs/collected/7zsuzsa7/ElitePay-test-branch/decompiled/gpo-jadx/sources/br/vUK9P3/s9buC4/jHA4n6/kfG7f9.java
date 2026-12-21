package br.vUK9P3.s9buC4.jHA4n6;

/* JADX INFO: compiled from: RawText.java */
/* JADX INFO: loaded from: classes.dex */
public class kfG7f9 {
    private String text;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public kfG7f9() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.lang.String r0 = "nne"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r1.text = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.kfG7f9.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void subtractFromString(br.vUK9P3.s9buC4.jHA4n6.qVuTc6 r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.getStart()
            java.lang.String r1 = "nnL"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            if (r0 <= 0) goto L29
            int r0 = r5.getStart()
            java.lang.String r2 = r4.text
            int r2 = r2.length()
            if (r0 > r2) goto L29
            java.lang.String r0 = r4.text
            r2 = 0
            int r3 = r5.getStart()
            java.lang.String r0 = r0.substring(r2, r3)
            goto L2a
        L29:
            r0 = r1
        L2a:
            int r2 = r5.getEnd()
            if (r2 < 0) goto L4c
            int r2 = r5.getEnd()
            java.lang.String r3 = r4.text
            int r3 = r3.length()
            if (r2 >= r3) goto L4c
            java.lang.String r1 = r4.text
            int r5 = r5.getEnd()
            java.lang.String r2 = r4.text
            int r2 = r2.length()
            java.lang.String r1 = r1.substring(r5, r2)
        L4c:
            java.lang.String r5 = r0.concat(r1)
            r4.text = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.kfG7f9.subtractFromString(br.vUK9P3.s9buC4.jHA4n6.qVuTc6):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int addToString(java.lang.String r6, int r7, int r8) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r6 == 0) goto L7d
            java.lang.String r1 = "nnm"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r2 = r6.equals(r1)
            if (r2 == 0) goto L15
            goto L7d
        L15:
            if (r7 < 0) goto L71
            java.lang.String r2 = r5.text
            int r2 = r2.length()
            if (r7 > r2) goto L65
            int r2 = r6.length()
            if (r7 <= 0) goto L2c
            java.lang.String r3 = r5.text
            java.lang.String r3 = r3.substring(r0, r7)
            goto L2d
        L2c:
            r3 = r1
        L2d:
            if (r7 < 0) goto L41
            java.lang.String r4 = r5.text
            int r4 = r4.length()
            if (r7 >= r4) goto L41
            java.lang.String r1 = r5.text
            int r4 = r1.length()
            java.lang.String r1 = r1.substring(r7, r4)
        L41:
            java.lang.String r7 = r5.text
            int r7 = r7.length()
            int r4 = r6.length()
            int r7 = r7 + r4
            if (r7 <= r8) goto L5a
            java.lang.String r7 = r5.text
            int r7 = r7.length()
            int r2 = r8 - r7
            java.lang.String r6 = r6.substring(r0, r2)
        L5a:
            java.lang.String r6 = r3.concat(r6)
            java.lang.String r6 = r6.concat(r1)
            r5.text = r6
            return r2
        L65:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "nnI"
            java.lang.String r7 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r7)
            r6.<init>(r7)
            throw r6
        L71:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "nn0"
            java.lang.String r7 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r7)
            r6.<init>(r7)
            throw r6
        L7d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.kfG7f9.addToString(java.lang.String, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String getText() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.text
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.kfG7f9.getText():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int length() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.text
            int r0 = r0.length()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.kfG7f9.length():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public char charAt(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.text
            char r2 = r0.charAt(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.vUK9P3.s9buC4.jHA4n6.kfG7f9.charAt(int):char");
    }
}
