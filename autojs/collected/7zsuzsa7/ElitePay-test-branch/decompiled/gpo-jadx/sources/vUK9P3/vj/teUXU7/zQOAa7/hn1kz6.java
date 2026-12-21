package vUK9P3.vj.teUXU7.zQOAa7;

import android.text.InputFilter;
import java.util.regex.Pattern;
import ucu082.tv5zP4.jH2Jx5;

/* JADX INFO: loaded from: classes2.dex */
public class hn1kz6 implements InputFilter {
    private static final String POINTER = jH2Jx5.s7Rg00("DD0DU");
    public static final int POINTER_LENGTH = 2;
    public float MAX_VALUE;
    Pattern p;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public hn1kz6() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 1167867904(0x459c4000, float:5000.0)
            r1.MAX_VALUE = r0
            java.lang.String r0 = "DD0Df"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            r1.p = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.zQOAa7.hn1kz6.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.text.InputFilter
    public java.lang.CharSequence filter(java.lang.CharSequence r6, int r7, int r8, android.text.Spanned r9, int r10, int r11) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r7 = r6.toString()
            java.lang.String r8 = r9.toString()
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            java.lang.String r1 = "DD0DG"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = "DD0DZ"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            java.lang.String r3 = "DD0Dz"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            if (r0 == 0) goto L30
            if (r10 != 0) goto L2f
            int r6 = r8.indexOf(r2)
            r7 = 1
            if (r6 != r7) goto L2f
            return r1
        L2f:
            return r3
        L30:
            java.util.regex.Pattern r0 = r5.p
            java.util.regex.Matcher r0 = r0.matcher(r6)
            boolean r4 = r8.contains(r2)
            if (r4 == 0) goto L5d
            boolean r0 = r0.matches()
            if (r0 != 0) goto L43
            return r3
        L43:
            boolean r6 = r2.equals(r6)
            if (r6 == 0) goto L4a
            return r3
        L4a:
            int r6 = r8.indexOf(r2)
            java.lang.String r0 = r8.trim()
            int r0 = r0.length()
            int r0 = r0 - r6
            r1 = 2
            if (r0 <= r1) goto L7c
            if (r10 <= r6) goto L7c
            return r3
        L5d:
            boolean r0 = r0.matches()
            if (r0 != 0) goto L64
            return r3
        L64:
            boolean r0 = r2.equals(r6)
            if (r0 == 0) goto L73
            if (r10 != 0) goto L73
            java.lang.String r6 = "DD0Dh"
            java.lang.String r6 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r6)
            return r6
        L73:
            boolean r6 = r1.equals(r6)
            if (r6 == 0) goto L7c
            if (r10 != 0) goto L7c
            return r3
        L7c:
            r6 = 0
            java.lang.String r6 = r8.substring(r6, r10)
            int r0 = r8.length()
            java.lang.String r8 = r8.substring(r10, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r6 = r0.append(r6)
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r8)
            java.lang.String r6 = r6.toString()
            float r6 = java.lang.Float.parseFloat(r6)
            float r8 = r5.MAX_VALUE
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto Lad
            java.lang.CharSequence r6 = r9.subSequence(r10, r11)
            return r6
        Lad:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.CharSequence r8 = r9.subSequence(r10, r11)
            java.lang.StringBuilder r6 = r6.append(r8)
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.zQOAa7.hn1kz6.filter(java.lang.CharSequence, int, int, android.text.Spanned, int, int):java.lang.CharSequence");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getMAX_VALUE() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.MAX_VALUE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.zQOAa7.hn1kz6.getMAX_VALUE():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.vj.teUXU7.zQOAa7.hn1kz6 setMAX_VALUE(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.MAX_VALUE = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.zQOAa7.hn1kz6.setMAX_VALUE(float):vUK9P3.vj.teUXU7.zQOAa7.hn1kz6");
    }
}
