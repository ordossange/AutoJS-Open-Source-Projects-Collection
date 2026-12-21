package vUK9P3.rjO3K1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class hkbHZ8 {
    public static final hkbHZ8 ALLOWED_EAN_EXTENSIONS;
    public static final hkbHZ8 ALLOWED_LENGTHS;
    public static final hkbHZ8 ASSUME_CODE_39_CHECK_DIGIT;
    public static final hkbHZ8 ASSUME_GS1;
    public static final hkbHZ8 CHARACTER_SET;
    private static final /* synthetic */ hkbHZ8[] ENUM$VALUES;
    public static final hkbHZ8 NEED_RESULT_POINT_CALLBACK;
    public static final hkbHZ8 OTHER;
    public static final hkbHZ8 POSSIBLE_FORMATS;
    public static final hkbHZ8 PURE_BARCODE;
    public static final hkbHZ8 RETURN_CODABAR_START_END;
    public static final hkbHZ8 TRY_HARDER;
    private final Class<?> valueType;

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
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.hkbHZ8 r0 = new vUK9P3.rjO3K1.hkbHZ8
            r1 = 0
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            java.lang.String r3 = "nBi"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r0.<init>(r3, r1, r2)
            vUK9P3.rjO3K1.hkbHZ8.OTHER = r0
            vUK9P3.rjO3K1.hkbHZ8 r1 = new vUK9P3.rjO3K1.hkbHZ8
            r2 = 1
            java.lang.Class<java.lang.Void> r3 = java.lang.Void.class
            java.lang.String r4 = "nBC"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            r1.<init>(r4, r2, r3)
            vUK9P3.rjO3K1.hkbHZ8.PURE_BARCODE = r1
            vUK9P3.rjO3K1.hkbHZ8 r2 = new vUK9P3.rjO3K1.hkbHZ8
            r3 = 2
            java.lang.Class<java.util.List> r4 = java.util.List.class
            java.lang.String r5 = "nB3"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r2.<init>(r5, r3, r4)
            vUK9P3.rjO3K1.hkbHZ8.POSSIBLE_FORMATS = r2
            vUK9P3.rjO3K1.hkbHZ8 r3 = new vUK9P3.rjO3K1.hkbHZ8
            r4 = 3
            java.lang.Class<java.lang.Void> r5 = java.lang.Void.class
            java.lang.String r6 = "nBQ"
            java.lang.String r6 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r6)
            r3.<init>(r6, r4, r5)
            vUK9P3.rjO3K1.hkbHZ8.TRY_HARDER = r3
            vUK9P3.rjO3K1.hkbHZ8 r4 = new vUK9P3.rjO3K1.hkbHZ8
            r5 = 4
            java.lang.Class<java.lang.String> r6 = java.lang.String.class
            java.lang.String r7 = "nBF"
            java.lang.String r7 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r7)
            r4.<init>(r7, r5, r6)
            vUK9P3.rjO3K1.hkbHZ8.CHARACTER_SET = r4
            vUK9P3.rjO3K1.hkbHZ8 r5 = new vUK9P3.rjO3K1.hkbHZ8
            java.lang.String r6 = "nBP"
            java.lang.String r6 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r6)
            r7 = 5
            java.lang.Class<int[]> r8 = int[].class
            r5.<init>(r6, r7, r8)
            vUK9P3.rjO3K1.hkbHZ8.ALLOWED_LENGTHS = r5
            vUK9P3.rjO3K1.hkbHZ8 r6 = new vUK9P3.rjO3K1.hkbHZ8
            r7 = 6
            java.lang.Class<java.lang.Void> r9 = java.lang.Void.class
            java.lang.String r10 = "nBB"
            java.lang.String r10 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r10)
            r6.<init>(r10, r7, r9)
            vUK9P3.rjO3K1.hkbHZ8.ASSUME_CODE_39_CHECK_DIGIT = r6
            vUK9P3.rjO3K1.hkbHZ8 r7 = new vUK9P3.rjO3K1.hkbHZ8
            r9 = 7
            java.lang.Class<java.lang.Void> r10 = java.lang.Void.class
            java.lang.String r11 = "nBj"
            java.lang.String r11 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r11)
            r7.<init>(r11, r9, r10)
            vUK9P3.rjO3K1.hkbHZ8.ASSUME_GS1 = r7
            vUK9P3.rjO3K1.hkbHZ8 r9 = new vUK9P3.rjO3K1.hkbHZ8
            r10 = 8
            java.lang.Class<java.lang.Void> r11 = java.lang.Void.class
            java.lang.String r12 = "nBb"
            java.lang.String r12 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r12)
            r9.<init>(r12, r10, r11)
            vUK9P3.rjO3K1.hkbHZ8.RETURN_CODABAR_START_END = r9
            vUK9P3.rjO3K1.hkbHZ8 r10 = new vUK9P3.rjO3K1.hkbHZ8
            r11 = 9
            java.lang.Class<vUK9P3.rjO3K1.oEnWf2> r12 = vUK9P3.rjO3K1.oEnWf2.class
            java.lang.String r13 = "nBN"
            java.lang.String r13 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r13)
            r10.<init>(r13, r11, r12)
            vUK9P3.rjO3K1.hkbHZ8.NEED_RESULT_POINT_CALLBACK = r10
            vUK9P3.rjO3K1.hkbHZ8 r11 = new vUK9P3.rjO3K1.hkbHZ8
            java.lang.String r12 = "nBns"
            java.lang.String r12 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r12)
            r13 = 10
            r11.<init>(r12, r13, r8)
            vUK9P3.rjO3K1.hkbHZ8.ALLOWED_EAN_EXTENSIONS = r11
            r8 = r9
            r9 = r10
            r10 = r11
            vUK9P3.rjO3K1.hkbHZ8[] r0 = new vUK9P3.rjO3K1.hkbHZ8[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10}
            vUK9P3.rjO3K1.hkbHZ8.ENUM$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.hkbHZ8.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private hkbHZ8(java.lang.String r2, int r3, java.lang.Class r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            r1.valueType = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.hkbHZ8.<init>(java.lang.String, int, java.lang.Class):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.rjO3K1.hkbHZ8 valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<vUK9P3.rjO3K1.hkbHZ8> r0 = vUK9P3.rjO3K1.hkbHZ8.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            vUK9P3.rjO3K1.hkbHZ8 r1 = (vUK9P3.rjO3K1.hkbHZ8) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.hkbHZ8.valueOf(java.lang.String):vUK9P3.rjO3K1.hkbHZ8");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.rjO3K1.hkbHZ8[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.rjO3K1.hkbHZ8[] r0 = vUK9P3.rjO3K1.hkbHZ8.ENUM$VALUES
            int r1 = r0.length
            vUK9P3.rjO3K1.hkbHZ8[] r2 = new vUK9P3.rjO3K1.hkbHZ8[r1]
            r3 = 0
            java.lang.System.arraycopy(r0, r3, r2, r3, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.hkbHZ8.values():vUK9P3.rjO3K1.hkbHZ8[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.Class<?> getValueType() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<?> r0 = r1.valueType
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rjO3K1.hkbHZ8.getValueType():java.lang.Class");
    }
}
