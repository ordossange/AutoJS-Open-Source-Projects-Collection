package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.HelperReference;

/* JADX INFO: loaded from: classes.dex */
public class AlignVerticallyReference extends HelperReference {
    private float mBias;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AlignVerticallyReference(androidx.constraintlayout.core.state.State r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.state.State$Helper r0 = androidx.constraintlayout.core.state.State.Helper.ALIGN_VERTICALLY
            r1.<init>(r2, r0)
            r2 = 1056964608(0x3f000000, float:0.5)
            r1.mBias = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.state.helpers.AlignVerticallyReference.<init>(androidx.constraintlayout.core.state.State):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.state.HelperReference, androidx.constraintlayout.core.state.ConstraintReference, androidx.constraintlayout.core.state.Reference
    public void apply() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<java.lang.Object> r0 = r4.mReferences
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L5c
            java.lang.Object r1 = r0.next()
            androidx.constraintlayout.core.state.State r2 = r4.mState
            androidx.constraintlayout.core.state.ConstraintReference r1 = r2.constraints(r1)
            r1.clearVertical()
            java.lang.Object r2 = r4.mTopToTop
            if (r2 == 0) goto L28
            java.lang.Object r2 = r4.mTopToTop
            r1.topToTop(r2)
            goto L37
        L28:
            java.lang.Object r2 = r4.mTopToBottom
            if (r2 == 0) goto L32
            java.lang.Object r2 = r4.mTopToBottom
            r1.topToBottom(r2)
            goto L37
        L32:
            java.lang.Integer r2 = androidx.constraintlayout.core.state.State.PARENT
            r1.topToTop(r2)
        L37:
            java.lang.Object r2 = r4.mBottomToTop
            if (r2 == 0) goto L41
            java.lang.Object r2 = r4.mBottomToTop
            r1.bottomToTop(r2)
            goto L50
        L41:
            java.lang.Object r2 = r4.mBottomToBottom
            if (r2 == 0) goto L4b
            java.lang.Object r2 = r4.mBottomToBottom
            r1.bottomToBottom(r2)
            goto L50
        L4b:
            java.lang.Integer r2 = androidx.constraintlayout.core.state.State.PARENT
            r1.bottomToBottom(r2)
        L50:
            float r2 = r4.mBias
            r3 = 1056964608(0x3f000000, float:0.5)
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 == 0) goto Lb
            r1.verticalBias(r2)
            goto Lb
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.state.helpers.AlignVerticallyReference.apply():void");
    }
}
