package androidx.constraintlayout.core;

import androidx.constraintlayout.core.Pools;

/* JADX INFO: loaded from: classes.dex */
public class Cache {
    Pools.Pool<ArrayRow> arrayRowPool;
    SolverVariable[] mIndexedVariables;
    Pools.Pool<ArrayRow> optimizedArrayRowPool;
    Pools.Pool<SolverVariable> solverVariablePool;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Cache() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            androidx.constraintlayout.core.Pools$SimplePool r0 = new androidx.constraintlayout.core.Pools$SimplePool
            r1 = 256(0x100, float:3.59E-43)
            r0.<init>(r1)
            r2.optimizedArrayRowPool = r0
            androidx.constraintlayout.core.Pools$SimplePool r0 = new androidx.constraintlayout.core.Pools$SimplePool
            r0.<init>(r1)
            r2.arrayRowPool = r0
            androidx.constraintlayout.core.Pools$SimplePool r0 = new androidx.constraintlayout.core.Pools$SimplePool
            r0.<init>(r1)
            r2.solverVariablePool = r0
            r0 = 32
            androidx.constraintlayout.core.SolverVariable[] r0 = new androidx.constraintlayout.core.SolverVariable[r0]
            r2.mIndexedVariables = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.Cache.<init>():void");
    }
}
