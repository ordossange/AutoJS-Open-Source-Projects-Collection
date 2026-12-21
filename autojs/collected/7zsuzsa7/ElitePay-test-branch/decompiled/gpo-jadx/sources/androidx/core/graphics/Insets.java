package androidx.core.graphics;

/* JADX INFO: loaded from: classes.dex */
public final class Insets {
    public static final Insets NONE;
    public final int bottom;
    public final int left;
    public final int right;
    public final int top;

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
            androidx.core.graphics.Insets r0 = new androidx.core.graphics.Insets
            r1 = 0
            r0.<init>(r1, r1, r1, r1)
            androidx.core.graphics.Insets.NONE = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.Insets.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private Insets(int r2, int r3, int r4, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.left = r2
            r1.top = r3
            r1.right = r4
            r1.bottom = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.Insets.<init>(int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.core.graphics.Insets of(int r1, int r2, int r3, int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 != 0) goto L10
            if (r2 != 0) goto L10
            if (r3 != 0) goto L10
            if (r4 != 0) goto L10
            androidx.core.graphics.Insets r1 = androidx.core.graphics.Insets.NONE
            return r1
        L10:
            androidx.core.graphics.Insets r0 = new androidx.core.graphics.Insets
            r0.<init>(r1, r2, r3, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.Insets.of(int, int, int, int):androidx.core.graphics.Insets");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.core.graphics.Insets of(android.graphics.Rect r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.left
            int r1 = r3.top
            int r2 = r3.right
            int r3 = r3.bottom
            androidx.core.graphics.Insets r3 = of(r0, r1, r2, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.Insets.of(android.graphics.Rect):androidx.core.graphics.Insets");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.core.graphics.Insets add(androidx.core.graphics.Insets r4, androidx.core.graphics.Insets r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.left
            int r1 = r5.left
            int r0 = r0 + r1
            int r1 = r4.top
            int r2 = r5.top
            int r1 = r1 + r2
            int r2 = r4.right
            int r3 = r5.right
            int r2 = r2 + r3
            int r4 = r4.bottom
            int r5 = r5.bottom
            int r4 = r4 + r5
            androidx.core.graphics.Insets r4 = of(r0, r1, r2, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.Insets.add(androidx.core.graphics.Insets, androidx.core.graphics.Insets):androidx.core.graphics.Insets");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.core.graphics.Insets subtract(androidx.core.graphics.Insets r4, androidx.core.graphics.Insets r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.left
            int r1 = r5.left
            int r0 = r0 - r1
            int r1 = r4.top
            int r2 = r5.top
            int r1 = r1 - r2
            int r2 = r4.right
            int r3 = r5.right
            int r2 = r2 - r3
            int r4 = r4.bottom
            int r5 = r5.bottom
            int r4 = r4 - r5
            androidx.core.graphics.Insets r4 = of(r0, r1, r2, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.Insets.subtract(androidx.core.graphics.Insets, androidx.core.graphics.Insets):androidx.core.graphics.Insets");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.core.graphics.Insets max(androidx.core.graphics.Insets r4, androidx.core.graphics.Insets r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.left
            int r1 = r5.left
            int r0 = java.lang.Math.max(r0, r1)
            int r1 = r4.top
            int r2 = r5.top
            int r1 = java.lang.Math.max(r1, r2)
            int r2 = r4.right
            int r3 = r5.right
            int r2 = java.lang.Math.max(r2, r3)
            int r4 = r4.bottom
            int r5 = r5.bottom
            int r4 = java.lang.Math.max(r4, r5)
            androidx.core.graphics.Insets r4 = of(r0, r1, r2, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.Insets.max(androidx.core.graphics.Insets, androidx.core.graphics.Insets):androidx.core.graphics.Insets");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.core.graphics.Insets min(androidx.core.graphics.Insets r4, androidx.core.graphics.Insets r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.left
            int r1 = r5.left
            int r0 = java.lang.Math.min(r0, r1)
            int r1 = r4.top
            int r2 = r5.top
            int r1 = java.lang.Math.min(r1, r2)
            int r2 = r4.right
            int r3 = r5.right
            int r2 = java.lang.Math.min(r2, r3)
            int r4 = r4.bottom
            int r5 = r5.bottom
            int r4 = java.lang.Math.min(r4, r5)
            androidx.core.graphics.Insets r4 = of(r0, r1, r2, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.Insets.min(androidx.core.graphics.Insets, androidx.core.graphics.Insets):androidx.core.graphics.Insets");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r4 != r5) goto L9
            return r0
        L9:
            r1 = 0
            if (r5 == 0) goto L36
            java.lang.Class r2 = r4.getClass()
            java.lang.Class r3 = r5.getClass()
            if (r2 == r3) goto L17
            goto L36
        L17:
            androidx.core.graphics.Insets r5 = (androidx.core.graphics.Insets) r5
            int r2 = r4.bottom
            int r3 = r5.bottom
            if (r2 == r3) goto L20
            return r1
        L20:
            int r2 = r4.left
            int r3 = r5.left
            if (r2 == r3) goto L27
            return r1
        L27:
            int r2 = r4.right
            int r3 = r5.right
            if (r2 == r3) goto L2e
            return r1
        L2e:
            int r2 = r4.top
            int r5 = r5.top
            if (r2 == r5) goto L35
            return r1
        L35:
            return r0
        L36:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.Insets.equals(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int hashCode() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.left
            int r0 = r0 * 31
            int r1 = r2.top
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.right
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.bottom
            int r0 = r0 + r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.Insets.hashCode():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String toString() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Insets{left="
            r0.<init>(r1)
            int r1 = r2.left
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", top="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.top
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", right="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.right
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", bottom="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.bottom
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 125(0x7d, float:1.75E-43)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.Insets.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @java.lang.Deprecated
    public static androidx.core.graphics.Insets wrap(android.graphics.Insets r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.graphics.Insets r1 = toCompatInsets(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.Insets.wrap(android.graphics.Insets):androidx.core.graphics.Insets");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.core.graphics.Insets toCompatInsets(android.graphics.Insets r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.left
            int r1 = r3.top
            int r2 = r3.right
            int r3 = r3.bottom
            androidx.core.graphics.Insets r3 = of(r0, r1, r2, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.Insets.toCompatInsets(android.graphics.Insets):androidx.core.graphics.Insets");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.graphics.Insets toPlatformInsets() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.left
            int r1 = r4.top
            int r2 = r4.right
            int r3 = r4.bottom
            android.graphics.Insets r0 = androidx.core.graphics.Insets.Api29Impl.of(r0, r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.Insets.toPlatformInsets():android.graphics.Insets");
    }

    static class Api29Impl {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Api29Impl() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.Insets.Api29Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static android.graphics.Insets of(int r1, int r2, int r3, int r4) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.graphics.Insets r1 = android.graphics.Insets.of(r1, r2, r3, r4)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.Insets.Api29Impl.of(int, int, int, int):android.graphics.Insets");
        }
    }
}
