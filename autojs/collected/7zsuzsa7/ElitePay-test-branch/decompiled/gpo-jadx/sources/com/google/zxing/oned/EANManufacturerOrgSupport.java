package com.google.zxing.oned;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class EANManufacturerOrgSupport {
    private final List<String> countryIdentifiers;
    private final List<int[]> ranges;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    EANManufacturerOrgSupport() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.ranges = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.countryIdentifiers = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.EANManufacturerOrgSupport.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.lang.String lookupCountryIdentifier(java.lang.String r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r7.initIfNeeded()
            r0 = 3
            r1 = 0
            java.lang.String r8 = r8.substring(r1, r0)
            int r8 = java.lang.Integer.parseInt(r8)
            java.util.List<int[]> r0 = r7.ranges
            int r0 = r0.size()
            r2 = r1
        L19:
            r3 = 0
            if (r2 >= r0) goto L3e
            java.util.List<int[]> r4 = r7.ranges
            java.lang.Object r4 = r4.get(r2)
            int[] r4 = (int[]) r4
            r5 = r4[r1]
            if (r8 >= r5) goto L29
            return r3
        L29:
            int r3 = r4.length
            r6 = 1
            if (r3 != r6) goto L2e
            goto L30
        L2e:
            r5 = r4[r6]
        L30:
            if (r8 > r5) goto L3b
            java.util.List<java.lang.String> r8 = r7.countryIdentifiers
            java.lang.Object r8 = r8.get(r2)
            java.lang.String r8 = (java.lang.String) r8
            return r8
        L3b:
            int r2 = r2 + 1
            goto L19
        L3e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.EANManufacturerOrgSupport.lookupCountryIdentifier(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void add(int[] r2, java.lang.String r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<int[]> r0 = r1.ranges
            r0.add(r2)
            java.util.List<java.lang.String> r2 = r1.countryIdentifiers
            r2.add(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.EANManufacturerOrgSupport.add(int[], java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private synchronized void initIfNeeded() {
        /*
            Method dump skipped, instruction units count: 1238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.EANManufacturerOrgSupport.initIfNeeded():void");
    }
}
