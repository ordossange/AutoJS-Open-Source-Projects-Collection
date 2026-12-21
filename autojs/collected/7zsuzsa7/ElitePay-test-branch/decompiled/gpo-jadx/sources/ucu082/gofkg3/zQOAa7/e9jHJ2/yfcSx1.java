package ucu082.gofkg3.zQOAa7.e9jHJ2;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes3.dex */
public abstract class yfcSx1 {
    static final char[] HEX_DIGITS;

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
            r0 = 16
            char[] r0 = new char[r0]
            r0 = {x0010: FILL_ARRAY_DATA , data: [48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70} // fill-array
            ucu082.gofkg3.zQOAa7.e9jHJ2.yfcSx1.HEX_DIGITS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gofkg3.zQOAa7.e9jHJ2.yfcSx1.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public yfcSx1() {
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
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gofkg3.zQOAa7.e9jHJ2.yfcSx1.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String hex(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            java.util.Locale r0 = java.util.Locale.ENGLISH
            java.lang.String r1 = r1.toUpperCase(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gofkg3.zQOAa7.e9jHJ2.yfcSx1.hex(int):java.lang.String");
    }

    public abstract int translate(CharSequence charSequence, int i, Writer writer) throws IOException;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final java.lang.String translate(java.lang.CharSequence r8) {
        /*
            r7 = this;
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
            java.io.StringWriter r0 = new java.io.StringWriter     // Catch: java.io.IOException -> L59
            int r1 = r8.length()     // Catch: java.io.IOException -> L59
            int r1 = r1 * 2
            r0.<init>(r1)     // Catch: java.io.IOException -> L59
            int r1 = r8.length()     // Catch: java.io.IOException -> L59
            r2 = 0
            r3 = r2
        L1b:
            if (r3 >= r1) goto L54
            int r4 = r7.translate(r8, r3, r0)     // Catch: java.io.IOException -> L59
            if (r4 != 0) goto L44
            char r4 = r8.charAt(r3)     // Catch: java.io.IOException -> L59
            r0.write(r4)     // Catch: java.io.IOException -> L59
            int r3 = r3 + 1
            boolean r4 = java.lang.Character.isHighSurrogate(r4)     // Catch: java.io.IOException -> L59
            if (r4 == 0) goto L1b
            if (r3 >= r1) goto L1b
            char r4 = r8.charAt(r3)     // Catch: java.io.IOException -> L59
            boolean r5 = java.lang.Character.isLowSurrogate(r4)     // Catch: java.io.IOException -> L59
            if (r5 == 0) goto L43
            r0.write(r4)     // Catch: java.io.IOException -> L59
            int r3 = r3 + 1
        L43:
            goto L1b
        L44:
            r5 = r2
        L45:
            if (r5 >= r4) goto L53
            int r6 = java.lang.Character.codePointAt(r8, r3)     // Catch: java.io.IOException -> L59
            int r6 = java.lang.Character.charCount(r6)     // Catch: java.io.IOException -> L59
            int r3 = r3 + r6
            int r5 = r5 + 1
            goto L45
        L53:
            goto L1b
        L54:
            java.lang.String r8 = r0.toString()     // Catch: java.io.IOException -> L59
            return r8
        L59:
            r8 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gofkg3.zQOAa7.e9jHJ2.yfcSx1.translate(java.lang.CharSequence):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final ucu082.gofkg3.zQOAa7.e9jHJ2.yfcSx1 with(ucu082.gofkg3.zQOAa7.e9jHJ2.yfcSx1... r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.length
            r1 = 1
            int r0 = r0 + r1
            ucu082.gofkg3.zQOAa7.e9jHJ2.yfcSx1[] r0 = new ucu082.gofkg3.zQOAa7.e9jHJ2.yfcSx1[r0]
            r2 = 0
            r0[r2] = r4
            int r3 = r5.length
            java.lang.System.arraycopy(r5, r2, r0, r1, r3)
            ucu082.gofkg3.zQOAa7.e9jHJ2.qyQOo8 r5 = new ucu082.gofkg3.zQOAa7.e9jHJ2.qyQOo8
            r5.<init>(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gofkg3.zQOAa7.e9jHJ2.yfcSx1.with(ucu082.gofkg3.zQOAa7.e9jHJ2.yfcSx1[]):ucu082.gofkg3.zQOAa7.e9jHJ2.yfcSx1");
    }
}
