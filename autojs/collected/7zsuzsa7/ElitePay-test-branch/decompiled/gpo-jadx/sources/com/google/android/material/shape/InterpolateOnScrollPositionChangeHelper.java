package com.google.android.material.shape;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ScrollView;

/* JADX INFO: loaded from: classes.dex */
public class InterpolateOnScrollPositionChangeHelper {
    private final int[] containerLocation;
    private ScrollView containingScrollView;
    private MaterialShapeDrawable materialShapeDrawable;
    private final ViewTreeObserver.OnScrollChangedListener scrollChangedListener;
    private final int[] scrollLocation;
    private View shapedView;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public InterpolateOnScrollPositionChangeHelper(android.view.View r3, com.google.android.material.shape.MaterialShapeDrawable r4, android.widget.ScrollView r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            r0 = 2
            int[] r1 = new int[r0]
            r2.scrollLocation = r1
            int[] r0 = new int[r0]
            r2.containerLocation = r0
            com.google.android.material.shape.InterpolateOnScrollPositionChangeHelper$1 r0 = new com.google.android.material.shape.InterpolateOnScrollPositionChangeHelper$1
            r0.<init>(r2)
            r2.scrollChangedListener = r0
            r2.shapedView = r3
            r2.materialShapeDrawable = r4
            r2.containingScrollView = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.InterpolateOnScrollPositionChangeHelper.<init>(android.view.View, com.google.android.material.shape.MaterialShapeDrawable, android.widget.ScrollView):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setMaterialShapeDrawable(com.google.android.material.shape.MaterialShapeDrawable r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.materialShapeDrawable = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.InterpolateOnScrollPositionChangeHelper.setMaterialShapeDrawable(com.google.android.material.shape.MaterialShapeDrawable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setContainingScrollView(android.widget.ScrollView r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.containingScrollView = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.InterpolateOnScrollPositionChangeHelper.setContainingScrollView(android.widget.ScrollView):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void startListeningForScrollChanges(android.view.ViewTreeObserver r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.ViewTreeObserver$OnScrollChangedListener r0 = r1.scrollChangedListener
            r2.addOnScrollChangedListener(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.InterpolateOnScrollPositionChangeHelper.startListeningForScrollChanges(android.view.ViewTreeObserver):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void stopListeningForScrollChanges(android.view.ViewTreeObserver r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.ViewTreeObserver$OnScrollChangedListener r0 = r1.scrollChangedListener
            r2.removeOnScrollChangedListener(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.InterpolateOnScrollPositionChangeHelper.stopListeningForScrollChanges(android.view.ViewTreeObserver):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void updateInterpolationForScreenPosition() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.ScrollView r0 = r5.containingScrollView
            if (r0 != 0) goto La
            return
        La:
            int r0 = r0.getChildCount()
            if (r0 == 0) goto L8d
            android.widget.ScrollView r0 = r5.containingScrollView
            int[] r1 = r5.scrollLocation
            r0.getLocationInWindow(r1)
            android.widget.ScrollView r0 = r5.containingScrollView
            r1 = 0
            android.view.View r0 = r0.getChildAt(r1)
            int[] r1 = r5.containerLocation
            r0.getLocationInWindow(r1)
            android.view.View r0 = r5.shapedView
            int r0 = r0.getTop()
            int[] r1 = r5.scrollLocation
            r2 = 1
            r1 = r1[r2]
            int r0 = r0 - r1
            int[] r1 = r5.containerLocation
            r1 = r1[r2]
            int r0 = r0 + r1
            android.view.View r1 = r5.shapedView
            int r1 = r1.getHeight()
            android.widget.ScrollView r2 = r5.containingScrollView
            int r2 = r2.getHeight()
            r3 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            if (r0 >= 0) goto L5c
            com.google.android.material.shape.MaterialShapeDrawable r2 = r5.materialShapeDrawable
            float r0 = (float) r0
            float r1 = (float) r1
            float r0 = r0 / r1
            float r0 = r0 + r4
            float r0 = java.lang.Math.min(r4, r0)
            float r0 = java.lang.Math.max(r3, r0)
            r2.setInterpolation(r0)
            android.view.View r0 = r5.shapedView
            r0.invalidate()
            goto L8c
        L5c:
            int r0 = r0 + r1
            if (r0 <= r2) goto L78
            int r0 = r0 - r2
            com.google.android.material.shape.MaterialShapeDrawable r2 = r5.materialShapeDrawable
            float r0 = (float) r0
            float r1 = (float) r1
            float r0 = r0 / r1
            float r0 = r4 - r0
            float r0 = java.lang.Math.min(r4, r0)
            float r0 = java.lang.Math.max(r3, r0)
            r2.setInterpolation(r0)
            android.view.View r0 = r5.shapedView
            r0.invalidate()
            goto L8c
        L78:
            com.google.android.material.shape.MaterialShapeDrawable r0 = r5.materialShapeDrawable
            float r0 = r0.getInterpolation()
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 == 0) goto L8c
            com.google.android.material.shape.MaterialShapeDrawable r0 = r5.materialShapeDrawable
            r0.setInterpolation(r4)
            android.view.View r0 = r5.shapedView
            r0.invalidate()
        L8c:
            return
        L8d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Scroll bar must contain a child to calculate interpolation."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.shape.InterpolateOnScrollPositionChangeHelper.updateInterpolationForScreenPosition():void");
    }
}
