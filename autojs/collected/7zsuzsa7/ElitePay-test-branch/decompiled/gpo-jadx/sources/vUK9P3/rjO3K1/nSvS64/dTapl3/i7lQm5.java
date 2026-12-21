package vUK9P3.rjO3K1.nSvS64.dTapl3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class i7lQm5 {
    public static final i7lQm5 ALPHANUMERIC;
    public static final i7lQm5 BYTE;
    public static final i7lQm5 ECI;
    private static final /* synthetic */ i7lQm5[] ENUM$VALUES;
    public static final i7lQm5 FNC1_FIRST_POSITION;
    public static final i7lQm5 FNC1_SECOND_POSITION;
    public static final i7lQm5 HANZI;
    public static final i7lQm5 KANJI;
    public static final i7lQm5 NUMERIC;
    public static final i7lQm5 STRUCTURED_APPEND;
    public static final i7lQm5 TERMINATOR;
    private final int bits;
    private final int[] characterCountBitsForVersions;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private i7lQm5(java.lang.String r2, int r3, int[] r4, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            r1.characterCountBitsForVersions = r4
            r1.bits = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.<init>(java.lang.String, int, int[], int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 forBits(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 == 0) goto L46
            r0 = 1
            if (r1 == r0) goto L43
            r0 = 2
            if (r1 == r0) goto L40
            r0 = 3
            if (r1 == r0) goto L3d
            r0 = 4
            if (r1 == r0) goto L3a
            r0 = 5
            if (r1 == r0) goto L37
            r0 = 7
            if (r1 == r0) goto L34
            r0 = 8
            if (r1 == r0) goto L31
            r0 = 9
            if (r1 == r0) goto L2e
            r0 = 13
            if (r1 != r0) goto L28
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r1 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.HANZI
            return r1
        L28:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>()
            throw r1
        L2e:
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r1 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.FNC1_SECOND_POSITION
            return r1
        L31:
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r1 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.KANJI
            return r1
        L34:
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r1 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.ECI
            return r1
        L37:
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r1 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.FNC1_FIRST_POSITION
            return r1
        L3a:
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r1 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.BYTE
            return r1
        L3d:
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r1 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.STRUCTURED_APPEND
            return r1
        L40:
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r1 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.ALPHANUMERIC
            return r1
        L43:
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r1 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.NUMERIC
            return r1
        L46:
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r1 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.TERMINATOR
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.forBits(int):vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5> r0 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5 r1 = (vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.valueOf(java.lang.String):vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5[] r0 = vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.ENUM$VALUES
            int r1 = r0.length
            vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5[] r2 = new vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5[r1]
            r3 = 0
            java.lang.System.arraycopy(r0, r3, r2, r3, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.values():vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getBits() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.bits
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.getBits():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getCharacterCountBits(vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2.getVersionNumber()
            r0 = 9
            if (r2 > r0) goto Lf
            r2 = 0
            goto L16
        Lf:
            r0 = 26
            if (r2 > r0) goto L15
            r2 = 1
            goto L16
        L15:
            r2 = 2
        L16:
            int[] r0 = r1.characterCountBitsForVersions
            r2 = r0[r2]
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.nSvS64.dTapl3.i7lQm5.getCharacterCountBits(vUK9P3.rjO3K1.nSvS64.dTapl3.tfUlL7):int");
    }
}
