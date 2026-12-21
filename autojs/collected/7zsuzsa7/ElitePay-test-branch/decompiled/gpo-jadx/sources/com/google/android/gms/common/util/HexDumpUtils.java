package com.google.android.gms.common.util;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
public final class HexDumpUtils {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public HexDumpUtils() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.HexDumpUtils.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String dump(byte[] r10, int r11, int r12, boolean r13) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r10 == 0) goto Lc4
            int r0 = r10.length
            if (r0 == 0) goto Lc4
            if (r11 < 0) goto Lc4
            if (r12 <= 0) goto Lc4
            int r1 = r11 + r12
            if (r1 <= r0) goto L14
            goto Lc4
        L14:
            if (r13 == 0) goto L19
            r0 = 75
            goto L1b
        L19:
            r0 = 57
        L1b:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r2 = r12 + 15
            r3 = 16
            int r2 = r2 / r3
            int r0 = r0 * r2
            r1.<init>(r0)
            r0 = 0
            r2 = r12
            r4 = r0
            r5 = r4
        L2a:
            if (r2 <= 0) goto Lbf
            r6 = 8
            if (r4 != 0) goto L59
            r5 = 65536(0x10000, float:9.1835E-41)
            if (r12 >= r5) goto L46
            java.lang.Integer r5 = java.lang.Integer.valueOf(r11)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r7 = "%04X:"
            java.lang.String r5 = java.lang.String.format(r7, r5)
            r1.append(r5)
            goto L57
        L46:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r11)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r7 = "%08X:"
            java.lang.String r5 = java.lang.String.format(r7, r5)
            r1.append(r5)
        L57:
            r5 = r11
            goto L60
        L59:
            if (r4 != r6) goto L60
            java.lang.String r7 = " -"
            r1.append(r7)
        L60:
            r7 = r10[r11]
            r7 = r7 & 255(0xff, float:3.57E-43)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r8 = " %02X"
            java.lang.String r7 = java.lang.String.format(r8, r7)
            r1.append(r7)
            int r2 = r2 + (-1)
            int r4 = r4 + 1
            if (r13 == 0) goto Lb1
            if (r4 == r3) goto L7f
            if (r2 != 0) goto Lb1
        L7f:
            int r7 = 16 - r4
            if (r7 <= 0) goto L8e
            r8 = r0
        L84:
            if (r8 >= r7) goto L8e
            java.lang.String r9 = "   "
            r1.append(r9)
            int r8 = r8 + 1
            goto L84
        L8e:
            java.lang.String r8 = "  "
            if (r7 < r6) goto L95
            r1.append(r8)
        L95:
            r1.append(r8)
            r6 = r0
        L99:
            if (r6 >= r4) goto Lb1
            int r7 = r5 + r6
            r7 = r10[r7]
            char r7 = (char) r7
            r8 = 32
            r9 = 46
            if (r7 < r8) goto Laa
            r8 = 126(0x7e, float:1.77E-43)
            if (r7 <= r8) goto Lab
        Laa:
            r7 = r9
        Lab:
            r1.append(r7)
            int r6 = r6 + 1
            goto L99
        Lb1:
            if (r4 == r3) goto Lb5
            if (r2 != 0) goto Lbb
        Lb5:
            r4 = 10
            r1.append(r4)
            r4 = r0
        Lbb:
            int r11 = r11 + 1
            goto L2a
        Lbf:
            java.lang.String r10 = r1.toString()
            return r10
        Lc4:
            r10 = 0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.HexDumpUtils.dump(byte[], int, int, boolean):java.lang.String");
    }
}
