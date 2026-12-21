package com.google.android.gms.common.util;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
public final class ArrayUtils {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private ArrayUtils() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.ArrayUtils.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T> T[] concat(T[]... r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.length
            r1 = 0
            if (r0 == 0) goto L2d
            r0 = r1
            r2 = r0
        Lb:
            int r3 = r6.length
            if (r0 >= r3) goto L15
            r3 = r6[r0]
            int r3 = r3.length
            int r2 = r2 + r3
            int r0 = r0 + 1
            goto Lb
        L15:
            r0 = r6[r1]
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r2)
            r2 = r6[r1]
            int r2 = r2.length
            r3 = 1
        L1f:
            int r4 = r6.length
            if (r3 >= r4) goto L2c
            r4 = r6[r3]
            int r5 = r4.length
            java.lang.System.arraycopy(r4, r1, r0, r2, r5)
            int r2 = r2 + r5
            int r3 = r3 + 1
            goto L1f
        L2c:
            return r0
        L2d:
            java.lang.Class r6 = r6.getClass()
            java.lang.Object r6 = java.lang.reflect.Array.newInstance(r6, r1)
            java.lang.Object[] r6 = (java.lang.Object[]) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.ArrayUtils.concat(java.lang.Object[][]):java.lang.Object[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static byte[] concatByteArrays(byte[]... r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.length
            r1 = 0
            if (r0 == 0) goto L2d
            r0 = r1
            r2 = r0
        Lb:
            int r3 = r6.length
            if (r0 >= r3) goto L15
            r3 = r6[r0]
            int r3 = r3.length
            int r2 = r2 + r3
            int r0 = r0 + 1
            goto Lb
        L15:
            r0 = r6[r1]
            byte[] r0 = java.util.Arrays.copyOf(r0, r2)
            r2 = r6[r1]
            int r2 = r2.length
            r3 = 1
        L1f:
            int r4 = r6.length
            if (r3 >= r4) goto L2c
            r4 = r6[r3]
            int r5 = r4.length
            java.lang.System.arraycopy(r4, r1, r0, r2, r5)
            int r2 = r2 + r5
            int r3 = r3 + 1
            goto L1f
        L2c:
            return r0
        L2d:
            byte[] r6 = new byte[r1]
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.ArrayUtils.concatByteArrays(byte[][]):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean contains(int[] r4, int r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r4 != 0) goto L9
            return r0
        L9:
            int r1 = r4.length
            r2 = r0
        Lb:
            if (r2 >= r1) goto L16
            r3 = r4[r2]
            if (r3 != r5) goto L13
            r4 = 1
            return r4
        L13:
            int r2 = r2 + 1
            goto Lb
        L16:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.ArrayUtils.contains(int[], int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T> java.util.ArrayList<T> newArrayList() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.ArrayUtils.newArrayList():java.util.ArrayList");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T> T[] removeAll(T[] r8, T... r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r8 != 0) goto L9
            return r0
        L9:
            if (r9 == 0) goto L59
            int r1 = r9.length
            if (r1 != 0) goto Lf
            goto L59
        Lf:
            java.lang.Class r2 = r9.getClass()
            java.lang.Class r2 = r2.getComponentType()
            int r3 = r8.length
            java.lang.Object r2 = java.lang.reflect.Array.newInstance(r2, r3)
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r4 = 0
            r5 = 1
            if (r1 != r5) goto L38
            r1 = r4
            r5 = r1
        L24:
            if (r1 >= r3) goto L4c
            r6 = r8[r1]
            r7 = r9[r4]
            boolean r7 = com.google.android.gms.common.internal.Objects.equal(r7, r6)
            if (r7 != 0) goto L35
            int r7 = r5 + 1
            r2[r5] = r6
            r5 = r7
        L35:
            int r1 = r1 + 1
            goto L24
        L38:
            r1 = r4
        L39:
            if (r4 >= r3) goto L4b
            r5 = r8[r4]
            boolean r6 = contains(r9, r5)
            if (r6 != 0) goto L48
            int r6 = r1 + 1
            r2[r1] = r5
            r1 = r6
        L48:
            int r4 = r4 + 1
            goto L39
        L4b:
            r5 = r1
        L4c:
            if (r2 != 0) goto L4f
            goto L53
        L4f:
            int r8 = r2.length
            if (r5 != r8) goto L54
            r0 = r2
        L53:
            return r0
        L54:
            java.lang.Object[] r8 = java.util.Arrays.copyOf(r2, r5)
            return r8
        L59:
            int r9 = r8.length
            java.lang.Object[] r8 = java.util.Arrays.copyOf(r8, r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.ArrayUtils.removeAll(java.lang.Object[], java.lang.Object[]):java.lang.Object[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T> java.util.ArrayList<T> toArrayList(T[] r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r2 = 0
        Lc:
            if (r2 >= r0) goto L16
            r3 = r4[r2]
            r1.add(r3)
            int r2 = r2 + 1
            goto Lc
        L16:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.ArrayUtils.toArrayList(java.lang.Object[]):java.util.ArrayList");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int[] toPrimitiveArray(java.util.Collection<java.lang.Integer> r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r4 == 0) goto L30
            boolean r1 = r4.isEmpty()
            if (r1 == 0) goto Lf
            goto L30
        Lf:
            int r1 = r4.size()
            int[] r1 = new int[r1]
            java.util.Iterator r4 = r4.iterator()
        L19:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L2f
            int r2 = r0 + 1
            java.lang.Object r3 = r4.next()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r1[r0] = r3
            r0 = r2
            goto L19
        L2f:
            return r1
        L30:
            int[] r4 = new int[r0]
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.ArrayUtils.toPrimitiveArray(java.util.Collection):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.Integer[] toWrapperArray(int[] r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto L9
            r4 = 0
            return r4
        L9:
            int r0 = r4.length
            java.lang.Integer[] r1 = new java.lang.Integer[r0]
            r2 = 0
        Ld:
            if (r2 >= r0) goto L1a
            r3 = r4[r2]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1[r2] = r3
            int r2 = r2 + 1
            goto Ld
        L1a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.ArrayUtils.toWrapperArray(int[]):java.lang.Integer[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void writeArray(java.lang.StringBuilder r4, double[] r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.length
            r1 = 0
        L7:
            if (r1 >= r0) goto L1c
            if (r1 == 0) goto L10
            java.lang.String r2 = ","
            r4.append(r2)
        L10:
            r2 = r5[r1]
            java.lang.String r2 = java.lang.Double.toString(r2)
            r4.append(r2)
            int r1 = r1 + 1
            goto L7
        L1c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.ArrayUtils.writeArray(java.lang.StringBuilder, double[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void writeStringArray(java.lang.StringBuilder r4, java.lang.String[] r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.length
            r1 = 0
        L7:
            if (r1 >= r0) goto L20
            if (r1 == 0) goto L10
            java.lang.String r2 = ","
            r4.append(r2)
        L10:
            java.lang.String r2 = "\""
            r4.append(r2)
            r3 = r5[r1]
            r4.append(r3)
            r4.append(r2)
            int r1 = r1 + 1
            goto L7
        L20:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.ArrayUtils.writeStringArray(java.lang.StringBuilder, java.lang.String[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T> boolean contains(T[] r4, T r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r4 == 0) goto La
            int r1 = r4.length
            goto Lb
        La:
            r1 = r0
        Lb:
            r2 = r0
        Lc:
            if (r2 >= r1) goto L1d
            r3 = r4[r2]
            boolean r3 = com.google.android.gms.common.internal.Objects.equal(r3, r5)
            if (r3 == 0) goto L1a
            if (r2 < 0) goto L1d
            r4 = 1
            return r4
        L1a:
            int r2 = r2 + 1
            goto Lc
        L1d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.ArrayUtils.contains(java.lang.Object[], java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void writeArray(java.lang.StringBuilder r3, float[] r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length
            r1 = 0
        L7:
            if (r1 >= r0) goto L1c
            if (r1 == 0) goto L10
            java.lang.String r2 = ","
            r3.append(r2)
        L10:
            r2 = r4[r1]
            java.lang.String r2 = java.lang.Float.toString(r2)
            r3.append(r2)
            int r1 = r1 + 1
            goto L7
        L1c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.ArrayUtils.writeArray(java.lang.StringBuilder, float[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void writeArray(java.lang.StringBuilder r3, int[] r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length
            r1 = 0
        L7:
            if (r1 >= r0) goto L1c
            if (r1 == 0) goto L10
            java.lang.String r2 = ","
            r3.append(r2)
        L10:
            r2 = r4[r1]
            java.lang.String r2 = java.lang.Integer.toString(r2)
            r3.append(r2)
            int r1 = r1 + 1
            goto L7
        L1c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.ArrayUtils.writeArray(java.lang.StringBuilder, int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void writeArray(java.lang.StringBuilder r4, long[] r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.length
            r1 = 0
        L7:
            if (r1 >= r0) goto L1c
            if (r1 == 0) goto L10
            java.lang.String r2 = ","
            r4.append(r2)
        L10:
            r2 = r5[r1]
            java.lang.String r2 = java.lang.Long.toString(r2)
            r4.append(r2)
            int r1 = r1 + 1
            goto L7
        L1c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.ArrayUtils.writeArray(java.lang.StringBuilder, long[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T> void writeArray(java.lang.StringBuilder r3, T[] r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length
            r1 = 0
        L7:
            if (r1 >= r0) goto L18
            if (r1 == 0) goto L10
            java.lang.String r2 = ","
            r3.append(r2)
        L10:
            r2 = r4[r1]
            r3.append(r2)
            int r1 = r1 + 1
            goto L7
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.ArrayUtils.writeArray(java.lang.StringBuilder, java.lang.Object[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void writeArray(java.lang.StringBuilder r3, boolean[] r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length
            r1 = 0
        L7:
            if (r1 >= r0) goto L1c
            if (r1 == 0) goto L10
            java.lang.String r2 = ","
            r3.append(r2)
        L10:
            boolean r2 = r4[r1]
            java.lang.String r2 = java.lang.Boolean.toString(r2)
            r3.append(r2)
            int r1 = r1 + 1
            goto L7
        L1c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.ArrayUtils.writeArray(java.lang.StringBuilder, boolean[]):void");
    }
}
