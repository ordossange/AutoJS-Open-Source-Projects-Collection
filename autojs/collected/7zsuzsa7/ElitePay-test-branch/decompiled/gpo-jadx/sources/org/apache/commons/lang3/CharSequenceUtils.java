package org.apache.commons.lang3;

/* JADX INFO: loaded from: classes2.dex */
public class CharSequenceUtils {
    private static final int NOT_FOUND = -1;
    static final int TO_STRING_LIMIT = 16;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public CharSequenceUtils() {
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
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSequenceUtils.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.CharSequence subSequence(java.lang.CharSequence r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 != 0) goto L9
            r1 = 0
            goto L11
        L9:
            int r0 = r1.length()
            java.lang.CharSequence r1 = r1.subSequence(r2, r0)
        L11:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSequenceUtils.subSequence(java.lang.CharSequence, int):java.lang.CharSequence");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int indexOf(java.lang.CharSequence r7, int r8, int r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r7 instanceof java.lang.String
            if (r0 == 0) goto L10
            java.lang.String r7 = (java.lang.String) r7
            int r7 = r7.indexOf(r8, r9)
            return r7
        L10:
            int r0 = r7.length()
            r1 = 0
            if (r9 >= 0) goto L18
            r9 = r1
        L18:
            r2 = 65536(0x10000, float:9.1835E-41)
            if (r8 >= r2) goto L29
            r2 = r9
        L1d:
            if (r2 >= r0) goto L29
            char r3 = r7.charAt(r2)
            if (r3 != r8) goto L26
            return r2
        L26:
            int r2 = r2 + 1
            goto L1d
        L29:
            r2 = 1114111(0x10ffff, float:1.561202E-39)
            if (r8 > r2) goto L4c
            char[] r8 = java.lang.Character.toChars(r8)
        L32:
            r2 = 1
            int r3 = r0 + (-1)
            if (r9 >= r3) goto L4c
            char r3 = r7.charAt(r9)
            int r4 = r9 + 1
            char r5 = r7.charAt(r4)
            char r6 = r8[r1]
            if (r3 != r6) goto L4a
            char r2 = r8[r2]
            if (r5 != r2) goto L4a
            return r9
        L4a:
            r9 = r4
            goto L32
        L4c:
            r7 = -1
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSequenceUtils.indexOf(java.lang.CharSequence, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int indexOf(java.lang.CharSequence r1, java.lang.CharSequence r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L14
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = r2.toString()
            int r1 = r1.indexOf(r2, r3)
            return r1
        L14:
            boolean r0 = r1 instanceof java.lang.StringBuilder
            if (r0 == 0) goto L23
            java.lang.StringBuilder r1 = (java.lang.StringBuilder) r1
            java.lang.String r2 = r2.toString()
            int r1 = r1.indexOf(r2, r3)
            return r1
        L23:
            boolean r0 = r1 instanceof java.lang.StringBuffer
            if (r0 == 0) goto L32
            java.lang.StringBuffer r1 = (java.lang.StringBuffer) r1
            java.lang.String r2 = r2.toString()
            int r1 = r1.indexOf(r2, r3)
            return r1
        L32:
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = r2.toString()
            int r1 = r1.indexOf(r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSequenceUtils.indexOf(java.lang.CharSequence, java.lang.CharSequence, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int lastIndexOf(java.lang.CharSequence r5, int r6, int r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5 instanceof java.lang.String
            if (r0 == 0) goto L10
            java.lang.String r5 = (java.lang.String) r5
            int r5 = r5.lastIndexOf(r6, r7)
            return r5
        L10:
            int r0 = r5.length()
            r1 = -1
            if (r7 >= 0) goto L18
            return r1
        L18:
            if (r7 < r0) goto L1c
            int r7 = r0 + (-1)
        L1c:
            r2 = 65536(0x10000, float:9.1835E-41)
            if (r6 >= r2) goto L2d
            r2 = r7
        L21:
            if (r2 < 0) goto L2d
            char r3 = r5.charAt(r2)
            if (r3 != r6) goto L2a
            return r2
        L2a:
            int r2 = r2 + (-1)
            goto L21
        L2d:
            r2 = 1114111(0x10ffff, float:1.561202E-39)
            if (r6 > r2) goto L54
            char[] r6 = java.lang.Character.toChars(r6)
            r2 = 1
            int r0 = r0 - r2
            if (r7 != r0) goto L3b
            return r1
        L3b:
            if (r7 < 0) goto L54
            char r0 = r5.charAt(r7)
            int r3 = r7 + 1
            char r3 = r5.charAt(r3)
            r4 = 0
            char r4 = r6[r4]
            if (r4 != r0) goto L51
            char r0 = r6[r2]
            if (r0 != r3) goto L51
            return r7
        L51:
            int r7 = r7 + (-1)
            goto L3b
        L54:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(java.lang.CharSequence, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int lastIndexOf(java.lang.CharSequence r4, java.lang.CharSequence r5, int r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5 instanceof java.lang.String
            if (r0 == 0) goto L30
            boolean r0 = r4 instanceof java.lang.String
            if (r0 == 0) goto L16
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r5 = (java.lang.String) r5
            int r4 = r4.lastIndexOf(r5, r6)
            return r4
        L16:
            boolean r0 = r4 instanceof java.lang.StringBuilder
            if (r0 == 0) goto L23
            java.lang.StringBuilder r4 = (java.lang.StringBuilder) r4
            java.lang.String r5 = (java.lang.String) r5
            int r4 = r4.lastIndexOf(r5, r6)
            return r4
        L23:
            boolean r0 = r4 instanceof java.lang.StringBuffer
            if (r0 == 0) goto L30
            java.lang.StringBuffer r4 = (java.lang.StringBuffer) r4
            java.lang.String r5 = (java.lang.String) r5
            int r4 = r4.lastIndexOf(r5, r6)
            return r4
        L30:
            int r0 = r4.length()
            int r1 = r5.length()
            if (r6 <= r0) goto L3b
            r6 = r0
        L3b:
            r2 = -1
            if (r6 < 0) goto L98
            if (r1 < 0) goto L98
            if (r1 <= r0) goto L43
            goto L98
        L43:
            if (r1 != 0) goto L46
            return r6
        L46:
            r3 = 16
            if (r1 > r3) goto L77
            boolean r3 = r4 instanceof java.lang.String
            if (r3 == 0) goto L59
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r5 = r5.toString()
            int r4 = r4.lastIndexOf(r5, r6)
            return r4
        L59:
            boolean r3 = r4 instanceof java.lang.StringBuilder
            if (r3 == 0) goto L68
            java.lang.StringBuilder r4 = (java.lang.StringBuilder) r4
            java.lang.String r5 = r5.toString()
            int r4 = r4.lastIndexOf(r5, r6)
            return r4
        L68:
            boolean r3 = r4 instanceof java.lang.StringBuffer
            if (r3 == 0) goto L77
            java.lang.StringBuffer r4 = (java.lang.StringBuffer) r4
            java.lang.String r5 = r5.toString()
            int r4 = r4.lastIndexOf(r5, r6)
            return r4
        L77:
            int r3 = r6 + r1
            if (r3 <= r0) goto L7d
            int r6 = r0 - r1
        L7d:
            r0 = 0
            char r0 = r5.charAt(r0)
        L82:
            char r3 = r4.charAt(r6)
            if (r3 == r0) goto L8d
            int r6 = r6 + (-1)
            if (r6 >= 0) goto L82
            return r2
        L8d:
            boolean r3 = checkLaterThan1(r4, r5, r1, r6)
            if (r3 == 0) goto L94
            return r6
        L94:
            int r6 = r6 + (-1)
            if (r6 >= 0) goto L82
        L98:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(java.lang.CharSequence, java.lang.CharSequence, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean checkLaterThan1(java.lang.CharSequence r4, java.lang.CharSequence r5, int r6, int r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            int r6 = r6 - r0
            r1 = r0
        L8:
            if (r1 > r6) goto L2a
            int r2 = r7 + r1
            char r2 = r4.charAt(r2)
            char r3 = r5.charAt(r1)
            if (r2 != r3) goto L28
            int r2 = r7 + r6
            char r2 = r4.charAt(r2)
            char r3 = r5.charAt(r6)
            if (r2 == r3) goto L23
            goto L28
        L23:
            int r1 = r1 + 1
            int r6 = r6 + (-1)
            goto L8
        L28:
            r4 = 0
            return r4
        L2a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSequenceUtils.checkLaterThan1(java.lang.CharSequence, java.lang.CharSequence, int, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static char[] toCharArray(java.lang.CharSequence r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = org.apache.commons.lang3.StringUtils.length(r4)
            if (r0 != 0) goto Le
            char[] r4 = org.apache.commons.lang3.ArrayUtils.EMPTY_CHAR_ARRAY
            return r4
        Le:
            boolean r1 = r4 instanceof java.lang.String
            if (r1 == 0) goto L19
            java.lang.String r4 = (java.lang.String) r4
            char[] r4 = r4.toCharArray()
            return r4
        L19:
            char[] r1 = new char[r0]
            r2 = 0
        L1c:
            if (r2 >= r0) goto L27
            char r3 = r4.charAt(r2)
            r1[r2] = r3
            int r2 = r2 + 1
            goto L1c
        L27:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSequenceUtils.toCharArray(java.lang.CharSequence):char[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean regionMatches(java.lang.CharSequence r7, boolean r8, int r9, java.lang.CharSequence r10, int r11, int r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r7 instanceof java.lang.String
            if (r0 == 0) goto L1c
            boolean r0 = r10 instanceof java.lang.String
            if (r0 == 0) goto L1c
            r1 = r7
            java.lang.String r1 = (java.lang.String) r1
            r4 = r10
            java.lang.String r4 = (java.lang.String) r4
            r2 = r8
            r3 = r9
            r5 = r11
            r6 = r12
            boolean r7 = r1.regionMatches(r2, r3, r4, r5, r6)
            return r7
        L1c:
            int r0 = r7.length()
            int r0 = r0 - r9
            int r1 = r10.length()
            int r1 = r1 - r11
            r2 = 0
            if (r9 < 0) goto L64
            if (r11 < 0) goto L64
            if (r12 >= 0) goto L2e
            goto L64
        L2e:
            if (r0 < r12) goto L64
            if (r1 >= r12) goto L33
            goto L64
        L33:
            int r0 = r12 + (-1)
            if (r12 <= 0) goto L62
            int r12 = r9 + 1
            char r9 = r7.charAt(r9)
            int r1 = r11 + 1
            char r11 = r10.charAt(r11)
            if (r9 != r11) goto L46
            goto L5e
        L46:
            if (r8 != 0) goto L49
            return r2
        L49:
            char r9 = java.lang.Character.toUpperCase(r9)
            char r11 = java.lang.Character.toUpperCase(r11)
            if (r9 == r11) goto L5e
            char r9 = java.lang.Character.toLowerCase(r9)
            char r11 = java.lang.Character.toLowerCase(r11)
            if (r9 == r11) goto L5e
            return r2
        L5e:
            r9 = r12
            r12 = r0
            r11 = r1
            goto L33
        L62:
            r7 = 1
            return r7
        L64:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSequenceUtils.regionMatches(java.lang.CharSequence, boolean, int, java.lang.CharSequence, int, int):boolean");
    }
}
