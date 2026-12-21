package com.google.android.material.transition.platform;

/* JADX INFO: loaded from: classes.dex */
class FadeModeEvaluators {
    private static final FadeModeEvaluator CROSS;
    private static final FadeModeEvaluator IN;
    private static final FadeModeEvaluator OUT;
    private static final FadeModeEvaluator THROUGH;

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
            com.google.android.material.transition.platform.FadeModeEvaluators$1 r0 = new com.google.android.material.transition.platform.FadeModeEvaluators$1
            r0.<init>()
            com.google.android.material.transition.platform.FadeModeEvaluators.IN = r0
            com.google.android.material.transition.platform.FadeModeEvaluators$2 r0 = new com.google.android.material.transition.platform.FadeModeEvaluators$2
            r0.<init>()
            com.google.android.material.transition.platform.FadeModeEvaluators.OUT = r0
            com.google.android.material.transition.platform.FadeModeEvaluators$3 r0 = new com.google.android.material.transition.platform.FadeModeEvaluators$3
            r0.<init>()
            com.google.android.material.transition.platform.FadeModeEvaluators.CROSS = r0
            com.google.android.material.transition.platform.FadeModeEvaluators$4 r0 = new com.google.android.material.transition.platform.FadeModeEvaluators$4
            r0.<init>()
            com.google.android.material.transition.platform.FadeModeEvaluators.THROUGH = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.transition.platform.FadeModeEvaluators.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.google.android.material.transition.platform.FadeModeEvaluator get(int r2, boolean r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L33
            r0 = 1
            if (r2 == r0) goto L2b
            r3 = 2
            if (r2 == r3) goto L28
            r3 = 3
            if (r2 != r3) goto L13
            com.google.android.material.transition.platform.FadeModeEvaluator r2 = com.google.android.material.transition.platform.FadeModeEvaluators.THROUGH
            return r2
        L13:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid fade mode: "
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        L28:
            com.google.android.material.transition.platform.FadeModeEvaluator r2 = com.google.android.material.transition.platform.FadeModeEvaluators.CROSS
            return r2
        L2b:
            if (r3 == 0) goto L30
            com.google.android.material.transition.platform.FadeModeEvaluator r2 = com.google.android.material.transition.platform.FadeModeEvaluators.OUT
            goto L32
        L30:
            com.google.android.material.transition.platform.FadeModeEvaluator r2 = com.google.android.material.transition.platform.FadeModeEvaluators.IN
        L32:
            return r2
        L33:
            if (r3 == 0) goto L38
            com.google.android.material.transition.platform.FadeModeEvaluator r2 = com.google.android.material.transition.platform.FadeModeEvaluators.IN
            goto L3a
        L38:
            com.google.android.material.transition.platform.FadeModeEvaluator r2 = com.google.android.material.transition.platform.FadeModeEvaluators.OUT
        L3a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.transition.platform.FadeModeEvaluators.get(int, boolean):com.google.android.material.transition.platform.FadeModeEvaluator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private FadeModeEvaluators() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.transition.platform.FadeModeEvaluators.<init>():void");
    }
}
