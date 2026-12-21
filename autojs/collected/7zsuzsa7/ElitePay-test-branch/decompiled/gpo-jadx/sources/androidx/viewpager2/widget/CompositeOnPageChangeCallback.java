package androidx.viewpager2.widget;

import androidx.viewpager2.widget.ViewPager2;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class CompositeOnPageChangeCallback extends ViewPager2.OnPageChangeCallback {
    private final List<ViewPager2.OnPageChangeCallback> mCallbacks;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    CompositeOnPageChangeCallback(int r2) {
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
            r0.<init>(r2)
            r1.mCallbacks = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.CompositeOnPageChangeCallback.<init>(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void addOnPageChangeCallback(androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback> r0 = r1.mCallbacks
            r0.add(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.CompositeOnPageChangeCallback.addOnPageChangeCallback(androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void removeOnPageChangeCallback(androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback> r0 = r1.mCallbacks
            r0.remove(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.CompositeOnPageChangeCallback.removeOnPageChangeCallback(androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageScrolled(int r3, float r4, int r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback> r0 = r2.mCallbacks     // Catch: java.util.ConcurrentModificationException -> L1b
            java.util.Iterator r0 = r0.iterator()     // Catch: java.util.ConcurrentModificationException -> L1b
        Lb:
            boolean r1 = r0.hasNext()     // Catch: java.util.ConcurrentModificationException -> L1b
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r0.next()     // Catch: java.util.ConcurrentModificationException -> L1b
            androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback r1 = (androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback) r1     // Catch: java.util.ConcurrentModificationException -> L1b
            r1.onPageScrolled(r3, r4, r5)     // Catch: java.util.ConcurrentModificationException -> L1b
            goto Lb
        L1b:
            r3 = move-exception
            r2.throwCallbackListModifiedWhileInUse(r3)
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.CompositeOnPageChangeCallback.onPageScrolled(int, float, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback> r0 = r2.mCallbacks     // Catch: java.util.ConcurrentModificationException -> L1b
            java.util.Iterator r0 = r0.iterator()     // Catch: java.util.ConcurrentModificationException -> L1b
        Lb:
            boolean r1 = r0.hasNext()     // Catch: java.util.ConcurrentModificationException -> L1b
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r0.next()     // Catch: java.util.ConcurrentModificationException -> L1b
            androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback r1 = (androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback) r1     // Catch: java.util.ConcurrentModificationException -> L1b
            r1.onPageSelected(r3)     // Catch: java.util.ConcurrentModificationException -> L1b
            goto Lb
        L1b:
            r3 = move-exception
            r2.throwCallbackListModifiedWhileInUse(r3)
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.CompositeOnPageChangeCallback.onPageSelected(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageScrollStateChanged(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback> r0 = r2.mCallbacks     // Catch: java.util.ConcurrentModificationException -> L1b
            java.util.Iterator r0 = r0.iterator()     // Catch: java.util.ConcurrentModificationException -> L1b
        Lb:
            boolean r1 = r0.hasNext()     // Catch: java.util.ConcurrentModificationException -> L1b
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r0.next()     // Catch: java.util.ConcurrentModificationException -> L1b
            androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback r1 = (androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback) r1     // Catch: java.util.ConcurrentModificationException -> L1b
            r1.onPageScrollStateChanged(r3)     // Catch: java.util.ConcurrentModificationException -> L1b
            goto Lb
        L1b:
            r3 = move-exception
            r2.throwCallbackListModifiedWhileInUse(r3)
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.CompositeOnPageChangeCallback.onPageScrollStateChanged(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void throwCallbackListModifiedWhileInUse(java.util.ConcurrentModificationException r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Adding and removing callbacks during dispatch to callbacks is not supported"
            r0.<init>(r1, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.CompositeOnPageChangeCallback.throwCallbackListModifiedWhileInUse(java.util.ConcurrentModificationException):void");
    }
}
