package ucu082.gofkg3.zQOAa7.e9jHJ2;

import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public class s2iuP4 extends yfcSx1 {
    private final int longest;
    private final HashMap<String, String> lookupMap;
    private final HashSet<Character> prefixSet;
    private final int shortest;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public s2iuP4(java.lang.CharSequence[]... r10) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r9.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r9.lookupMap = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r9.prefixSet = r0
            r0 = 2147483647(0x7fffffff, float:NaN)
            r1 = 0
            if (r10 == 0) goto L56
            int r2 = r10.length
            r3 = r1
            r4 = r3
        L21:
            if (r3 >= r2) goto L55
            r5 = r10[r3]
            java.util.HashMap<java.lang.String, java.lang.String> r6 = r9.lookupMap
            r7 = r5[r1]
            java.lang.String r7 = r7.toString()
            r8 = 1
            r8 = r5[r8]
            java.lang.String r8 = r8.toString()
            r6.put(r7, r8)
            java.util.HashSet<java.lang.Character> r6 = r9.prefixSet
            r7 = r5[r1]
            char r7 = r7.charAt(r1)
            java.lang.Character r7 = java.lang.Character.valueOf(r7)
            r6.add(r7)
            r5 = r5[r1]
            int r5 = r5.length()
            if (r5 >= r0) goto L4f
            r0 = r5
        L4f:
            if (r5 <= r4) goto L52
            r4 = r5
        L52:
            int r3 = r3 + 1
            goto L21
        L55:
            r1 = r4
        L56:
            r9.shortest = r0
            r9.longest = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gofkg3.zQOAa7.e9jHJ2.s2iuP4.<init>(java.lang.CharSequence[][]):void");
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
    public int translate(java.lang.CharSequence r4, int r5, java.io.Writer r6) throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashSet<java.lang.Character> r0 = r3.prefixSet
            char r1 = r4.charAt(r5)
            java.lang.Character r1 = java.lang.Character.valueOf(r1)
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L45
            int r0 = r3.longest
            int r1 = r3.longest
            int r1 = r1 + r5
            int r2 = r4.length()
            if (r1 <= r2) goto L25
            int r0 = r4.length()
            int r0 = r0 - r5
        L25:
        L26:
            int r1 = r3.shortest
            if (r0 < r1) goto L45
            int r1 = r5 + r0
            java.lang.CharSequence r1 = r4.subSequence(r5, r1)
            java.util.HashMap<java.lang.String, java.lang.String> r2 = r3.lookupMap
            java.lang.String r1 = r1.toString()
            java.lang.Object r1 = r2.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L42
            r6.write(r1)
            return r0
        L42:
            int r0 = r0 + (-1)
            goto L26
        L45:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gofkg3.zQOAa7.e9jHJ2.s2iuP4.translate(java.lang.CharSequence, int, java.io.Writer):int");
    }
}
