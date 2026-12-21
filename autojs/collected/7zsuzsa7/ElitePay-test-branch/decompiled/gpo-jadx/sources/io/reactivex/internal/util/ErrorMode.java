package io.reactivex.internal.util;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class ErrorMode {
    private static final /* synthetic */ ErrorMode[] $VALUES;
    public static final ErrorMode BOUNDARY;
    public static final ErrorMode END;
    public static final ErrorMode IMMEDIATE;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private ErrorMode(java.lang.String r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.ErrorMode.<init>(java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static io.reactivex.internal.util.ErrorMode valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<io.reactivex.internal.util.ErrorMode> r0 = io.reactivex.internal.util.ErrorMode.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            io.reactivex.internal.util.ErrorMode r1 = (io.reactivex.internal.util.ErrorMode) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.ErrorMode.valueOf(java.lang.String):io.reactivex.internal.util.ErrorMode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static io.reactivex.internal.util.ErrorMode[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.internal.util.ErrorMode[] r0 = io.reactivex.internal.util.ErrorMode.$VALUES
            java.lang.Object r0 = r0.clone()
            io.reactivex.internal.util.ErrorMode[] r0 = (io.reactivex.internal.util.ErrorMode[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.ErrorMode.values():io.reactivex.internal.util.ErrorMode[]");
    }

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
            io.reactivex.internal.util.ErrorMode r0 = new io.reactivex.internal.util.ErrorMode
            java.lang.String r1 = "IMMEDIATE"
            r2 = 0
            r0.<init>(r1, r2)
            io.reactivex.internal.util.ErrorMode.IMMEDIATE = r0
            io.reactivex.internal.util.ErrorMode r1 = new io.reactivex.internal.util.ErrorMode
            java.lang.String r2 = "BOUNDARY"
            r3 = 1
            r1.<init>(r2, r3)
            io.reactivex.internal.util.ErrorMode.BOUNDARY = r1
            io.reactivex.internal.util.ErrorMode r2 = new io.reactivex.internal.util.ErrorMode
            java.lang.String r3 = "END"
            r4 = 2
            r2.<init>(r3, r4)
            io.reactivex.internal.util.ErrorMode.END = r2
            io.reactivex.internal.util.ErrorMode[] r0 = new io.reactivex.internal.util.ErrorMode[]{r0, r1, r2}
            io.reactivex.internal.util.ErrorMode.$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.ErrorMode.<clinit>():void");
    }
}
