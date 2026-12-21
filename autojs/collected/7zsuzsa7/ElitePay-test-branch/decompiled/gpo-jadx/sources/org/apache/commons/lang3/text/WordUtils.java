package org.apache.commons.lang3.text;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class WordUtils {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public WordUtils() {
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
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.text.WordUtils.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String wrap(java.lang.String r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = 0
            java.lang.String r2 = wrap(r2, r3, r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.text.WordUtils.wrap(java.lang.String, int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String wrap(java.lang.String r1, int r2, java.lang.String r3, boolean r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = " "
            java.lang.String r1 = wrap(r1, r2, r3, r4, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.text.WordUtils.wrap(java.lang.String, int, java.lang.String, boolean):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String wrap(java.lang.String r8, int r9, java.lang.String r10, boolean r11, java.lang.String r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r8 != 0) goto L9
            r8 = 0
            return r8
        L9:
            if (r10 != 0) goto Lf
            java.lang.String r10 = java.lang.System.lineSeparator()
        Lf:
            r0 = 1
            if (r9 >= r0) goto L13
            r9 = r0
        L13:
            boolean r0 = org.apache.commons.lang3.StringUtils.isBlank(r12)
            if (r0 == 0) goto L1b
            java.lang.String r12 = " "
        L1b:
            java.util.regex.Pattern r12 = java.util.regex.Pattern.compile(r12)
            int r0 = r8.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r2 = r0 + 32
            r1.<init>(r2)
            r2 = 0
        L2b:
            if (r2 >= r0) goto Laf
            int r3 = r2 + r9
            long r4 = (long) r3
            r6 = 1
            long r4 = r4 + r6
            r6 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r4 = java.lang.Math.min(r6, r4)
            int r4 = (int) r4
            int r4 = java.lang.Math.min(r4, r0)
            java.lang.String r4 = r8.substring(r2, r4)
            java.util.regex.Matcher r4 = r12.matcher(r4)
            boolean r5 = r4.find()
            if (r5 == 0) goto L5f
            int r5 = r4.start()
            if (r5 != 0) goto L59
            int r3 = r4.end()
            int r2 = r2 + r3
            goto L2b
        L59:
            int r5 = r4.start()
            int r5 = r5 + r2
            goto L60
        L5f:
            r5 = -1
        L60:
            int r6 = r0 - r2
            if (r6 > r9) goto L65
            goto Laf
        L65:
            boolean r6 = r4.find()
            if (r6 == 0) goto L71
            int r5 = r4.start()
            int r5 = r5 + r2
            goto L65
        L71:
            if (r5 < r2) goto L7d
            r1.append(r8, r2, r5)
            r1.append(r10)
        L79:
            int r5 = r5 + 1
            r2 = r5
            goto L2b
        L7d:
            if (r11 == 0) goto L87
            r1.append(r8, r2, r3)
            r1.append(r10)
            r2 = r3
            goto L2b
        L87:
            java.lang.String r3 = r8.substring(r3)
            java.util.regex.Matcher r3 = r12.matcher(r3)
            boolean r4 = r3.find()
            if (r4 == 0) goto L9c
            int r3 = r3.start()
            int r3 = r3 + r2
            int r5 = r3 + r9
        L9c:
            if (r5 < 0) goto La5
            r1.append(r8, r2, r5)
            r1.append(r10)
            goto L79
        La5:
            int r3 = r8.length()
            r1.append(r8, r2, r3)
            r2 = r0
            goto L2b
        Laf:
            int r9 = r8.length()
            r1.append(r8, r2, r9)
            java.lang.String r8 = r1.toString()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.text.WordUtils.wrap(java.lang.String, int, java.lang.String, boolean, java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String capitalize(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.String r1 = capitalize(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.text.WordUtils.capitalize(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String capitalize(java.lang.String r6, char... r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r7 != 0) goto L9
            r0 = -1
            goto La
        L9:
            int r0 = r7.length
        La:
            boolean r1 = org.apache.commons.lang3.StringUtils.isEmpty(r6)
            if (r1 != 0) goto L3a
            if (r0 != 0) goto L13
            goto L3a
        L13:
            char[] r6 = r6.toCharArray()
            r0 = 0
            r1 = 1
            r2 = r0
            r3 = r1
        L1b:
            int r4 = r6.length
            if (r2 >= r4) goto L34
            char r4 = r6[r2]
            boolean r5 = isDelimiter(r4, r7)
            if (r5 == 0) goto L28
            r3 = r1
            goto L31
        L28:
            if (r3 == 0) goto L31
            char r3 = java.lang.Character.toTitleCase(r4)
            r6[r2] = r3
            r3 = r0
        L31:
            int r2 = r2 + 1
            goto L1b
        L34:
            java.lang.String r7 = new java.lang.String
            r7.<init>(r6)
            return r7
        L3a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.text.WordUtils.capitalize(java.lang.String, char[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String capitalizeFully(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.String r1 = capitalizeFully(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.text.WordUtils.capitalizeFully(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String capitalizeFully(java.lang.String r2, char... r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 != 0) goto L9
            r0 = -1
            goto La
        L9:
            int r0 = r3.length
        La:
            boolean r1 = org.apache.commons.lang3.StringUtils.isEmpty(r2)
            if (r1 != 0) goto L1b
            if (r0 != 0) goto L13
            goto L1b
        L13:
            java.lang.String r2 = r2.toLowerCase()
            java.lang.String r2 = capitalize(r2, r3)
        L1b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.text.WordUtils.capitalizeFully(java.lang.String, char[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String uncapitalize(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.String r1 = uncapitalize(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.text.WordUtils.uncapitalize(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String uncapitalize(java.lang.String r6, char... r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r7 != 0) goto L9
            r0 = -1
            goto La
        L9:
            int r0 = r7.length
        La:
            boolean r1 = org.apache.commons.lang3.StringUtils.isEmpty(r6)
            if (r1 != 0) goto L3a
            if (r0 != 0) goto L13
            goto L3a
        L13:
            char[] r6 = r6.toCharArray()
            r0 = 0
            r1 = 1
            r2 = r0
            r3 = r1
        L1b:
            int r4 = r6.length
            if (r2 >= r4) goto L34
            char r4 = r6[r2]
            boolean r5 = isDelimiter(r4, r7)
            if (r5 == 0) goto L28
            r3 = r1
            goto L31
        L28:
            if (r3 == 0) goto L31
            char r3 = java.lang.Character.toLowerCase(r4)
            r6[r2] = r3
            r3 = r0
        L31:
            int r2 = r2 + 1
            goto L1b
        L34:
            java.lang.String r7 = new java.lang.String
            r7.<init>(r6)
            return r7
        L3a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.text.WordUtils.uncapitalize(java.lang.String, char[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String swapCase(java.lang.String r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = org.apache.commons.lang3.StringUtils.isEmpty(r5)
            if (r0 == 0) goto Lc
            return r5
        Lc:
            char[] r5 = r5.toCharArray()
            r0 = 1
            r1 = 0
            r2 = r1
        L13:
            int r3 = r5.length
            if (r2 >= r3) goto L4a
            char r3 = r5[r2]
            boolean r4 = java.lang.Character.isUpperCase(r3)
            if (r4 != 0) goto L40
            boolean r4 = java.lang.Character.isTitleCase(r3)
            if (r4 == 0) goto L25
            goto L40
        L25:
            boolean r4 = java.lang.Character.isLowerCase(r3)
            if (r4 == 0) goto L3b
            if (r0 == 0) goto L34
            char r0 = java.lang.Character.toTitleCase(r3)
            r5[r2] = r0
            goto L46
        L34:
            char r3 = java.lang.Character.toUpperCase(r3)
            r5[r2] = r3
            goto L47
        L3b:
            boolean r0 = java.lang.Character.isWhitespace(r3)
            goto L47
        L40:
            char r0 = java.lang.Character.toLowerCase(r3)
            r5[r2] = r0
        L46:
            r0 = r1
        L47:
            int r2 = r2 + 1
            goto L13
        L4a:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.text.WordUtils.swapCase(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String initials(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.String r1 = initials(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.text.WordUtils.initials(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String initials(java.lang.String r9, char... r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = org.apache.commons.lang3.StringUtils.isEmpty(r9)
            if (r0 == 0) goto Lc
            return r9
        Lc:
            if (r10 == 0) goto L14
            int r0 = r10.length
            if (r0 != 0) goto L14
            java.lang.String r9 = ""
            return r9
        L14:
            int r0 = r9.length()
            int r1 = r0 / 2
            r2 = 1
            int r1 = r1 + r2
            char[] r1 = new char[r1]
            r3 = 0
            r6 = r2
            r4 = r3
            r5 = r4
        L22:
            if (r4 >= r0) goto L3b
            char r7 = r9.charAt(r4)
            boolean r8 = isDelimiter(r7, r10)
            if (r8 == 0) goto L30
            r6 = r2
            goto L38
        L30:
            if (r6 == 0) goto L38
            int r6 = r5 + 1
            r1[r5] = r7
            r5 = r6
            r6 = r3
        L38:
            int r4 = r4 + 1
            goto L22
        L3b:
            java.lang.String r9 = new java.lang.String
            r9.<init>(r1, r3, r5)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.text.WordUtils.initials(java.lang.String, char[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean containsAllWords(java.lang.CharSequence r6, java.lang.CharSequence... r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = org.apache.commons.lang3.StringUtils.isEmpty(r6)
            r1 = 0
            if (r0 != 0) goto L49
            boolean r0 = org.apache.commons.lang3.ArrayUtils.isEmpty(r7)
            if (r0 == 0) goto L13
            goto L49
        L13:
            int r0 = r7.length
            r2 = r1
        L15:
            if (r2 >= r0) goto L47
            r3 = r7[r2]
            boolean r4 = org.apache.commons.lang3.StringUtils.isBlank(r3)
            if (r4 == 0) goto L20
            return r1
        L20:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = ".*\\b"
            r4.<init>(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r4 = "\\b.*"
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.util.regex.Pattern r3 = java.util.regex.Pattern.compile(r3)
            java.util.regex.Matcher r3 = r3.matcher(r6)
            boolean r3 = r3.matches()
            if (r3 != 0) goto L44
            return r1
        L44:
            int r2 = r2 + 1
            goto L15
        L47:
            r6 = 1
            return r6
        L49:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.text.WordUtils.containsAllWords(java.lang.CharSequence, java.lang.CharSequence[]):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isDelimiter(char r4, char[] r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 != 0) goto Lc
            boolean r4 = java.lang.Character.isWhitespace(r4)
            return r4
        Lc:
            int r0 = r5.length
            r1 = 0
            r2 = r1
        Lf:
            if (r2 >= r0) goto L1a
            char r3 = r5[r2]
            if (r4 != r3) goto L17
            r4 = 1
            return r4
        L17:
            int r2 = r2 + 1
            goto Lf
        L1a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.text.WordUtils.isDelimiter(char, char[]):boolean");
    }
}
