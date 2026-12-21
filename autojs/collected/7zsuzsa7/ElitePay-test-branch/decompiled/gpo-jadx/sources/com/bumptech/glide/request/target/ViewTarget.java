package com.bumptech.glide.request.target;

import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ViewTarget<T extends View, Z> extends BaseTarget<Z> {
    private static final String TAG = "ViewTarget";
    private static boolean isTagUsedAtLeastOnce;
    private static Integer tagId;
    private View.OnAttachStateChangeListener attachStateListener;
    private boolean isAttachStateListenerAdded;
    private boolean isClearedByUs;
    private final SizeDeterminer sizeDeterminer;
    protected final T view;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ViewTarget(T r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.lang.Object r0 = com.bumptech.glide.util.Preconditions.checkNotNull(r2)
            android.view.View r0 = (android.view.View) r0
            r1.view = r0
            com.bumptech.glide.request.target.ViewTarget$SizeDeterminer r0 = new com.bumptech.glide.request.target.ViewTarget$SizeDeterminer
            r0.<init>(r2)
            r1.sizeDeterminer = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.<init>(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @java.lang.Deprecated
    public ViewTarget(T r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            if (r3 == 0) goto Ld
            r1.waitForLayout()
        Ld:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.<init>(android.view.View, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final com.bumptech.glide.request.target.ViewTarget<T, Z> clearOnDetach() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View$OnAttachStateChangeListener r0 = r1.attachStateListener
            if (r0 == 0) goto La
            return r1
        La:
            com.bumptech.glide.request.target.ViewTarget$1 r0 = new com.bumptech.glide.request.target.ViewTarget$1
            r0.<init>(r1)
            r1.attachStateListener = r0
            r1.maybeAddAttachStateListener()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.clearOnDetach():com.bumptech.glide.request.target.ViewTarget");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void resumeMyRequest() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.request.Request r0 = r2.getRequest()
            if (r0 == 0) goto L14
            boolean r1 = r0.isCleared()
            if (r1 == 0) goto L14
            r0.begin()
        L14:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.resumeMyRequest():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void pauseMyRequest() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.request.Request r0 = r2.getRequest()
            if (r0 == 0) goto L14
            r1 = 1
            r2.isClearedByUs = r1
            r0.clear()
            r0 = 0
            r2.isClearedByUs = r0
        L14:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.pauseMyRequest():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final com.bumptech.glide.request.target.ViewTarget<T, Z> waitForLayout() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.request.target.ViewTarget$SizeDeterminer r0 = r2.sizeDeterminer
            r1 = 1
            r0.waitForLayout = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.waitForLayout():com.bumptech.glide.request.target.ViewTarget");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    public void onLoadStarted(android.graphics.drawable.Drawable r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onLoadStarted(r2)
            r1.maybeAddAttachStateListener()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.onLoadStarted(android.graphics.drawable.Drawable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void maybeAddAttachStateListener() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View$OnAttachStateChangeListener r0 = r2.attachStateListener
            if (r0 == 0) goto L16
            boolean r1 = r2.isAttachStateListenerAdded
            if (r1 == 0) goto Le
            goto L16
        Le:
            T extends android.view.View r1 = r2.view
            r1.addOnAttachStateChangeListener(r0)
            r0 = 1
            r2.isAttachStateListenerAdded = r0
        L16:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.maybeAddAttachStateListener():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void maybeRemoveAttachStateListener() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View$OnAttachStateChangeListener r0 = r2.attachStateListener
            if (r0 == 0) goto L16
            boolean r1 = r2.isAttachStateListenerAdded
            if (r1 != 0) goto Le
            goto L16
        Le:
            T extends android.view.View r1 = r2.view
            r1.removeOnAttachStateChangeListener(r0)
            r0 = 0
            r2.isAttachStateListenerAdded = r0
        L16:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.maybeRemoveAttachStateListener():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public T getView() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends android.view.View r0 = r1.view
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.getView():android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.request.target.Target
    public void getSize(com.bumptech.glide.request.target.SizeReadyCallback r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.request.target.ViewTarget$SizeDeterminer r0 = r1.sizeDeterminer
            r0.getSize(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.getSize(com.bumptech.glide.request.target.SizeReadyCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.request.target.Target
    public void removeCallback(com.bumptech.glide.request.target.SizeReadyCallback r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.request.target.ViewTarget$SizeDeterminer r0 = r1.sizeDeterminer
            r0.removeCallback(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.removeCallback(com.bumptech.glide.request.target.SizeReadyCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    public void onLoadCleared(android.graphics.drawable.Drawable r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onLoadCleared(r2)
            com.bumptech.glide.request.target.ViewTarget$SizeDeterminer r2 = r1.sizeDeterminer
            r2.clearCallbacksAndListener()
            boolean r2 = r1.isClearedByUs
            if (r2 != 0) goto L14
            r1.maybeRemoveAttachStateListener()
        L14:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.onLoadCleared(android.graphics.drawable.Drawable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    public void setRequest(com.bumptech.glide.request.Request r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.setTag(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.setRequest(com.bumptech.glide.request.Request):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    public com.bumptech.glide.request.Request getRequest() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r2.getTag()
            if (r0 == 0) goto L1a
            boolean r1 = r0 instanceof com.bumptech.glide.request.Request
            if (r1 == 0) goto L12
            com.bumptech.glide.request.Request r0 = (com.bumptech.glide.request.Request) r0
            goto L1b
        L12:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "You must not call setTag() on a view Glide is targeting"
            r0.<init>(r1)
            throw r0
        L1a:
            r0 = 0
        L1b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.getRequest():com.bumptech.glide.request.Request");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String toString() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Target for: "
            r0.<init>(r1)
            T extends android.view.View r1 = r2.view
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setTag(java.lang.Object r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Integer r0 = com.bumptech.glide.request.target.ViewTarget.tagId
            if (r0 != 0) goto L12
            r0 = 1
            com.bumptech.glide.request.target.ViewTarget.isTagUsedAtLeastOnce = r0
            T extends android.view.View r0 = r2.view
            r0.setTag(r3)
            goto L1b
        L12:
            T extends android.view.View r1 = r2.view
            int r0 = r0.intValue()
            r1.setTag(r0, r3)
        L1b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.setTag(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.Object getTag() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Integer r0 = com.bumptech.glide.request.target.ViewTarget.tagId
            if (r0 != 0) goto L10
            T extends android.view.View r0 = r2.view
            java.lang.Object r0 = r0.getTag()
            return r0
        L10:
            T extends android.view.View r1 = r2.view
            int r0 = r0.intValue()
            java.lang.Object r0 = r1.getTag(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.getTag():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setTagId(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Integer r0 = com.bumptech.glide.request.target.ViewTarget.tagId
            if (r0 != 0) goto L14
            boolean r0 = com.bumptech.glide.request.target.ViewTarget.isTagUsedAtLeastOnce
            if (r0 != 0) goto L14
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.bumptech.glide.request.target.ViewTarget.tagId = r1
            return
        L14:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "You cannot set the tag id more than once or change the tag id after the first request has been made"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.setTagId(int):void");
    }

    static final class SizeDeterminer {
        private static final int PENDING_SIZE = 0;
        static Integer maxDisplayLength;
        private final List<SizeReadyCallback> cbs;
        private SizeDeterminerLayoutListener layoutListener;
        private final View view;
        boolean waitForLayout;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private boolean isDimensionValid(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r2 > 0) goto Le
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r2 != r0) goto Lc
                goto Le
            Lc:
                r2 = 0
                goto Lf
            Le:
                r2 = 1
            Lf:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.SizeDeterminer.isDimensionValid(int):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        SizeDeterminer(android.view.View r2) {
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
                r1.cbs = r0
                r1.view = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.SizeDeterminer.<init>(android.view.View):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static int getMaxDisplayLength(android.content.Context r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Integer r0 = com.bumptech.glide.request.target.ViewTarget.SizeDeterminer.maxDisplayLength
                if (r0 != 0) goto L31
                java.lang.String r0 = "window"
                java.lang.Object r1 = r1.getSystemService(r0)
                android.view.WindowManager r1 = (android.view.WindowManager) r1
                java.lang.Object r1 = com.bumptech.glide.util.Preconditions.checkNotNull(r1)
                android.view.WindowManager r1 = (android.view.WindowManager) r1
                android.view.Display r1 = r1.getDefaultDisplay()
                android.graphics.Point r0 = new android.graphics.Point
                r0.<init>()
                r1.getSize(r0)
                int r1 = r0.x
                int r0 = r0.y
                int r1 = java.lang.Math.max(r1, r0)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.bumptech.glide.request.target.ViewTarget.SizeDeterminer.maxDisplayLength = r1
            L31:
                java.lang.Integer r1 = com.bumptech.glide.request.target.ViewTarget.SizeDeterminer.maxDisplayLength
                int r1 = r1.intValue()
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.SizeDeterminer.getMaxDisplayLength(android.content.Context):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void notifyCbs(int r3, int r4) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<com.bumptech.glide.request.target.SizeReadyCallback> r1 = r2.cbs
                r0.<init>(r1)
                java.util.Iterator r0 = r0.iterator()
            L10:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L20
                java.lang.Object r1 = r0.next()
                com.bumptech.glide.request.target.SizeReadyCallback r1 = (com.bumptech.glide.request.target.SizeReadyCallback) r1
                r1.onSizeReady(r3, r4)
                goto L10
            L20:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.SizeDeterminer.notifyCbs(int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void checkCurrentDimens() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<com.bumptech.glide.request.target.SizeReadyCallback> r0 = r3.cbs
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto Le
                return
            Le:
                int r0 = r3.getTargetWidth()
                int r1 = r3.getTargetHeight()
                boolean r2 = r3.isViewStateAndSizeValid(r0, r1)
                if (r2 != 0) goto L1d
                return
            L1d:
                r3.notifyCbs(r0, r1)
                r3.clearCallbacksAndListener()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.SizeDeterminer.checkCurrentDimens():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void getSize(com.bumptech.glide.request.target.SizeReadyCallback r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r3.getTargetWidth()
                int r1 = r3.getTargetHeight()
                boolean r2 = r3.isViewStateAndSizeValid(r0, r1)
                if (r2 == 0) goto L17
                r4.onSizeReady(r0, r1)
                return
            L17:
                java.util.List<com.bumptech.glide.request.target.SizeReadyCallback> r0 = r3.cbs
                boolean r0 = r0.contains(r4)
                if (r0 != 0) goto L24
                java.util.List<com.bumptech.glide.request.target.SizeReadyCallback> r0 = r3.cbs
                r0.add(r4)
            L24:
                com.bumptech.glide.request.target.ViewTarget$SizeDeterminer$SizeDeterminerLayoutListener r4 = r3.layoutListener
                if (r4 != 0) goto L38
                android.view.View r4 = r3.view
                android.view.ViewTreeObserver r4 = r4.getViewTreeObserver()
                com.bumptech.glide.request.target.ViewTarget$SizeDeterminer$SizeDeterminerLayoutListener r0 = new com.bumptech.glide.request.target.ViewTarget$SizeDeterminer$SizeDeterminerLayoutListener
                r0.<init>(r3)
                r3.layoutListener = r0
                r4.addOnPreDrawListener(r0)
            L38:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.SizeDeterminer.getSize(com.bumptech.glide.request.target.SizeReadyCallback):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void removeCallback(com.bumptech.glide.request.target.SizeReadyCallback r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<com.bumptech.glide.request.target.SizeReadyCallback> r0 = r1.cbs
                r0.remove(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.SizeDeterminer.removeCallback(com.bumptech.glide.request.target.SizeReadyCallback):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void clearCallbacksAndListener() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.view.View r0 = r2.view
                android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
                boolean r1 = r0.isAlive()
                if (r1 == 0) goto L16
                com.bumptech.glide.request.target.ViewTarget$SizeDeterminer$SizeDeterminerLayoutListener r1 = r2.layoutListener
                r0.removeOnPreDrawListener(r1)
            L16:
                r0 = 0
                r2.layoutListener = r0
                java.util.List<com.bumptech.glide.request.target.SizeReadyCallback> r0 = r2.cbs
                r0.clear()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.SizeDeterminer.clearCallbacksAndListener():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private boolean isViewStateAndSizeValid(int r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r2 = r1.isDimensionValid(r2)
                if (r2 == 0) goto L13
                boolean r2 = r1.isDimensionValid(r3)
                if (r2 == 0) goto L13
                r2 = 1
                goto L14
            L13:
                r2 = 0
            L14:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.SizeDeterminer.isViewStateAndSizeValid(int, int):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private int getTargetHeight() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.view.View r0 = r3.view
                int r0 = r0.getPaddingTop()
                android.view.View r1 = r3.view
                int r1 = r1.getPaddingBottom()
                int r0 = r0 + r1
                android.view.View r1 = r3.view
                android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
                if (r1 == 0) goto L1d
                int r1 = r1.height
                goto L1e
            L1d:
                r1 = 0
            L1e:
                android.view.View r2 = r3.view
                int r2 = r2.getHeight()
                int r0 = r3.getTargetDimen(r2, r1, r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.SizeDeterminer.getTargetHeight():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private int getTargetWidth() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.view.View r0 = r3.view
                int r0 = r0.getPaddingLeft()
                android.view.View r1 = r3.view
                int r1 = r1.getPaddingRight()
                int r0 = r0 + r1
                android.view.View r1 = r3.view
                android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
                if (r1 == 0) goto L1d
                int r1 = r1.width
                goto L1e
            L1d:
                r1 = 0
            L1e:
                android.view.View r2 = r3.view
                int r2 = r2.getWidth()
                int r0 = r3.getTargetDimen(r2, r1, r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.SizeDeterminer.getTargetWidth():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private int getTargetDimen(int r3, int r4, int r5) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r4 - r5
                if (r0 <= 0) goto La
                return r0
            La:
                boolean r0 = r2.waitForLayout
                r1 = 0
                if (r0 == 0) goto L18
                android.view.View r0 = r2.view
                boolean r0 = r0.isLayoutRequested()
                if (r0 == 0) goto L18
                return r1
            L18:
                int r3 = r3 - r5
                if (r3 <= 0) goto L1c
                return r3
            L1c:
                android.view.View r3 = r2.view
                boolean r3 = r3.isLayoutRequested()
                if (r3 != 0) goto L40
                r3 = -2
                if (r4 != r3) goto L40
                r3 = 4
                java.lang.String r4 = "ViewTarget"
                boolean r3 = android.util.Log.isLoggable(r4, r3)
                if (r3 == 0) goto L35
                java.lang.String r3 = "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions."
                android.util.Log.i(r4, r3)
            L35:
                android.view.View r3 = r2.view
                android.content.Context r3 = r3.getContext()
                int r3 = getMaxDisplayLength(r3)
                return r3
            L40:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.SizeDeterminer.getTargetDimen(int, int, int):int");
        }

        private static final class SizeDeterminerLayoutListener implements ViewTreeObserver.OnPreDrawListener {
            private final WeakReference<SizeDeterminer> sizeDeterminerRef;

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            SizeDeterminerLayoutListener(com.bumptech.glide.request.target.ViewTarget.SizeDeterminer r2) {
                /*
                    r1 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    r1.<init>()
                    java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                    r0.<init>(r2)
                    r1.sizeDeterminerRef = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.SizeDeterminer.SizeDeterminerLayoutListener.<init>(com.bumptech.glide.request.target.ViewTarget$SizeDeterminer):void");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                /*
                    r3 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    r0 = 2
                    java.lang.String r1 = "ViewTarget"
                    boolean r0 = android.util.Log.isLoggable(r1, r0)
                    if (r0 == 0) goto L20
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r2 = "OnGlobalLayoutListener called attachStateListener="
                    r0.<init>(r2)
                    java.lang.StringBuilder r0 = r0.append(r3)
                    java.lang.String r0 = r0.toString()
                    android.util.Log.v(r1, r0)
                L20:
                    java.lang.ref.WeakReference<com.bumptech.glide.request.target.ViewTarget$SizeDeterminer> r0 = r3.sizeDeterminerRef
                    java.lang.Object r0 = r0.get()
                    com.bumptech.glide.request.target.ViewTarget$SizeDeterminer r0 = (com.bumptech.glide.request.target.ViewTarget.SizeDeterminer) r0
                    if (r0 == 0) goto L2d
                    r0.checkCurrentDimens()
                L2d:
                    r0 = 1
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.ViewTarget.SizeDeterminer.SizeDeterminerLayoutListener.onPreDraw():boolean");
            }
        }
    }
}
