package org.apache.commons.lang3;

import java.io.Serializable;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class CharSet implements Serializable {
    public static final CharSet ASCII_ALPHA;
    public static final CharSet ASCII_ALPHA_LOWER;
    public static final CharSet ASCII_ALPHA_UPPER;
    public static final CharSet ASCII_NUMERIC;
    protected static final Map<String, CharSet> COMMON;
    public static final CharSet EMPTY;
    private static final long serialVersionUID = 5947847346149275958L;
    private final Set<CharRange> set;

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
            org.apache.commons.lang3.CharSet r0 = new org.apache.commons.lang3.CharSet
            r1 = 1
            java.lang.String[] r2 = new java.lang.String[r1]
            r3 = 0
            r4 = r3
            java.lang.String r4 = (java.lang.String) r4
            r4 = 0
            r2[r4] = r3
            r0.<init>(r2)
            org.apache.commons.lang3.CharSet.EMPTY = r0
            org.apache.commons.lang3.CharSet r2 = new org.apache.commons.lang3.CharSet
            java.lang.String[] r5 = new java.lang.String[r1]
            java.lang.String r6 = "a-zA-Z"
            r5[r4] = r6
            r2.<init>(r5)
            org.apache.commons.lang3.CharSet.ASCII_ALPHA = r2
            org.apache.commons.lang3.CharSet r5 = new org.apache.commons.lang3.CharSet
            java.lang.String[] r7 = new java.lang.String[r1]
            java.lang.String r8 = "a-z"
            r7[r4] = r8
            r5.<init>(r7)
            org.apache.commons.lang3.CharSet.ASCII_ALPHA_LOWER = r5
            org.apache.commons.lang3.CharSet r7 = new org.apache.commons.lang3.CharSet
            java.lang.String[] r9 = new java.lang.String[r1]
            java.lang.String r10 = "A-Z"
            r9[r4] = r10
            r7.<init>(r9)
            org.apache.commons.lang3.CharSet.ASCII_ALPHA_UPPER = r7
            org.apache.commons.lang3.CharSet r9 = new org.apache.commons.lang3.CharSet
            java.lang.String[] r1 = new java.lang.String[r1]
            java.lang.String r11 = "0-9"
            r1[r4] = r11
            r9.<init>(r1)
            org.apache.commons.lang3.CharSet.ASCII_NUMERIC = r9
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.Map r1 = java.util.Collections.synchronizedMap(r1)
            org.apache.commons.lang3.CharSet.COMMON = r1
            r1.put(r3, r0)
            java.lang.String r3 = ""
            r1.put(r3, r0)
            r1.put(r6, r2)
            java.lang.String r0 = "A-Za-z"
            r1.put(r0, r2)
            r1.put(r8, r5)
            r1.put(r10, r7)
            r1.put(r11, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSet.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.apache.commons.lang3.CharSet getInstance(java.lang.String... r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto L9
            r2 = 0
            return r2
        L9:
            int r0 = r2.length
            r1 = 1
            if (r0 != r1) goto L1b
            java.util.Map<java.lang.String, org.apache.commons.lang3.CharSet> r0 = org.apache.commons.lang3.CharSet.COMMON
            r1 = 0
            r1 = r2[r1]
            java.lang.Object r0 = r0.get(r1)
            org.apache.commons.lang3.CharSet r0 = (org.apache.commons.lang3.CharSet) r0
            if (r0 == 0) goto L1b
            return r0
        L1b:
            org.apache.commons.lang3.CharSet r0 = new org.apache.commons.lang3.CharSet
            r0.<init>(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSet.getInstance(java.lang.String[]):org.apache.commons.lang3.CharSet");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected CharSet(java.lang.String... r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.Set r0 = java.util.Collections.synchronizedSet(r0)
            r3.set = r0
            int r0 = r4.length
            r1 = 0
        L15:
            if (r1 >= r0) goto L1f
            r2 = r4[r1]
            r3.add(r2)
            int r1 = r1 + 1
            goto L15
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSet.<init>(java.lang.String[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void add(java.lang.String r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r7 != 0) goto L8
            return
        L8:
            int r0 = r7.length()
            r1 = 0
        Ld:
            if (r1 >= r0) goto L8a
            int r2 = r0 - r1
            r3 = 45
            r4 = 94
            r5 = 4
            if (r2 < r5) goto L3e
            char r5 = r7.charAt(r1)
            if (r5 != r4) goto L3e
            int r5 = r1 + 2
            char r5 = r7.charAt(r5)
            if (r5 != r3) goto L3e
            java.util.Set<org.apache.commons.lang3.CharRange> r2 = r6.set
            int r3 = r1 + 1
            char r3 = r7.charAt(r3)
            int r4 = r1 + 3
            char r4 = r7.charAt(r4)
            org.apache.commons.lang3.CharRange r3 = org.apache.commons.lang3.CharRange.isNotIn(r3, r4)
            r2.add(r3)
            int r1 = r1 + 4
            goto Ld
        L3e:
            r5 = 3
            if (r2 < r5) goto L5f
            int r5 = r1 + 1
            char r5 = r7.charAt(r5)
            if (r5 != r3) goto L5f
            java.util.Set<org.apache.commons.lang3.CharRange> r2 = r6.set
            char r3 = r7.charAt(r1)
            int r4 = r1 + 2
            char r4 = r7.charAt(r4)
            org.apache.commons.lang3.CharRange r3 = org.apache.commons.lang3.CharRange.isIn(r3, r4)
            r2.add(r3)
            int r1 = r1 + 3
            goto Ld
        L5f:
            r3 = 2
            if (r2 < r3) goto L7a
            char r2 = r7.charAt(r1)
            if (r2 != r4) goto L7a
            java.util.Set<org.apache.commons.lang3.CharRange> r2 = r6.set
            int r3 = r1 + 1
            char r3 = r7.charAt(r3)
            org.apache.commons.lang3.CharRange r3 = org.apache.commons.lang3.CharRange.isNot(r3)
            r2.add(r3)
            int r1 = r1 + 2
            goto Ld
        L7a:
            java.util.Set<org.apache.commons.lang3.CharRange> r2 = r6.set
            char r3 = r7.charAt(r1)
            org.apache.commons.lang3.CharRange r3 = org.apache.commons.lang3.CharRange.is(r3)
            r2.add(r3)
            int r1 = r1 + 1
            goto Ld
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSet.add(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    org.apache.commons.lang3.CharRange[] getCharRanges() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set<org.apache.commons.lang3.CharRange> r0 = r2.set
            r1 = 0
            org.apache.commons.lang3.CharRange[] r1 = new org.apache.commons.lang3.CharRange[r1]
            java.lang.Object[] r0 = r0.toArray(r1)
            org.apache.commons.lang3.CharRange[] r0 = (org.apache.commons.lang3.CharRange[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSet.getCharRanges():org.apache.commons.lang3.CharRange[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean contains(char r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set<org.apache.commons.lang3.CharRange> r0 = r3.set
            monitor-enter(r0)
            java.util.Set<org.apache.commons.lang3.CharRange> r1 = r3.set     // Catch: java.lang.Throwable -> L26
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L26
        Le:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L26
            if (r2 == 0) goto L23
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L26
            org.apache.commons.lang3.CharRange r2 = (org.apache.commons.lang3.CharRange) r2     // Catch: java.lang.Throwable -> L26
            boolean r2 = r2.contains(r4)     // Catch: java.lang.Throwable -> L26
            if (r2 == 0) goto Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L26
            r4 = 1
            return r4
        L23:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L26
            r4 = 0
            return r4
        L26:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L26
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSet.contains(char):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean equals(java.lang.Object r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != r1) goto L9
            r2 = 1
            return r2
        L9:
            boolean r0 = r2 instanceof org.apache.commons.lang3.CharSet
            if (r0 != 0) goto Lf
            r2 = 0
            return r2
        Lf:
            org.apache.commons.lang3.CharSet r2 = (org.apache.commons.lang3.CharSet) r2
            java.util.Set<org.apache.commons.lang3.CharRange> r0 = r1.set
            java.util.Set<org.apache.commons.lang3.CharRange> r2 = r2.set
            boolean r2 = r0.equals(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSet.equals(java.lang.Object):boolean");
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
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set<org.apache.commons.lang3.CharRange> r0 = r1.set
            int r0 = r0.hashCode()
            int r0 = r0 + 89
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSet.hashCode():int");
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
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Set<org.apache.commons.lang3.CharRange> r0 = r1.set
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.CharSet.toString():java.lang.String");
    }
}
