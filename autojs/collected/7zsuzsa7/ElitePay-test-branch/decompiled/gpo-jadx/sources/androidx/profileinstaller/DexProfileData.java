package androidx.profileinstaller;

import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
class DexProfileData {
    final String apkName;
    int classSetSize;
    int[] classes;
    final long dexChecksum;
    final String dexName;
    final int hotMethodRegionSize;
    long mTypeIdCount;
    final TreeMap<Integer, Integer> methods;
    final int numMethodIds;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    DexProfileData(java.lang.String r2, java.lang.String r3, long r4, long r6, int r8, int r9, int r10, int[] r11, java.util.TreeMap<java.lang.Integer, java.lang.Integer> r12) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.apkName = r2
            r1.dexName = r3
            r1.dexChecksum = r4
            r1.mTypeIdCount = r6
            r1.classSetSize = r8
            r1.hotMethodRegionSize = r9
            r1.numMethodIds = r10
            r1.classes = r11
            r1.methods = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.DexProfileData.<init>(java.lang.String, java.lang.String, long, long, int, int, int, int[], java.util.TreeMap):void");
    }
}
