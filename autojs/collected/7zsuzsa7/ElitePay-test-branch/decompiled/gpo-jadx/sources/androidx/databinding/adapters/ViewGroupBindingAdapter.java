package androidx.databinding.adapters;

import android.view.View;
import android.view.animation.Animation;

/* JADX INFO: loaded from: classes.dex */
public class ViewGroupBindingAdapter {

    public interface OnAnimationEnd {
        void onAnimationEnd(Animation animation);
    }

    public interface OnAnimationRepeat {
        void onAnimationRepeat(Animation animation);
    }

    public interface OnAnimationStart {
        void onAnimationStart(Animation animation);
    }

    public interface OnChildViewAdded {
        void onChildViewAdded(View view, View view2);
    }

    public interface OnChildViewRemoved {
        void onChildViewRemoved(View view, View view2);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ViewGroupBindingAdapter() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.ViewGroupBindingAdapter.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setAnimateLayoutChanges(android.view.ViewGroup r1, boolean r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L10
            android.animation.LayoutTransition r2 = new android.animation.LayoutTransition
            r2.<init>()
            r1.setLayoutTransition(r2)
            goto L14
        L10:
            r2 = 0
            r1.setLayoutTransition(r2)
        L14:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.ViewGroupBindingAdapter.setAnimateLayoutChanges(android.view.ViewGroup, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setListener(android.view.ViewGroup r1, androidx.databinding.adapters.ViewGroupBindingAdapter.OnChildViewAdded r2, androidx.databinding.adapters.ViewGroupBindingAdapter.OnChildViewRemoved r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto Le
            if (r3 != 0) goto Le
            r2 = 0
            r1.setOnHierarchyChangeListener(r2)
            goto L16
        Le:
            androidx.databinding.adapters.ViewGroupBindingAdapter$1 r0 = new androidx.databinding.adapters.ViewGroupBindingAdapter$1
            r0.<init>(r2, r3)
            r1.setOnHierarchyChangeListener(r0)
        L16:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.ViewGroupBindingAdapter.setListener(android.view.ViewGroup, androidx.databinding.adapters.ViewGroupBindingAdapter$OnChildViewAdded, androidx.databinding.adapters.ViewGroupBindingAdapter$OnChildViewRemoved):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setListener(android.view.ViewGroup r1, androidx.databinding.adapters.ViewGroupBindingAdapter.OnAnimationStart r2, androidx.databinding.adapters.ViewGroupBindingAdapter.OnAnimationEnd r3, androidx.databinding.adapters.ViewGroupBindingAdapter.OnAnimationRepeat r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto L10
            if (r3 != 0) goto L10
            if (r4 != 0) goto L10
            r2 = 0
            r1.setLayoutAnimationListener(r2)
            goto L18
        L10:
            androidx.databinding.adapters.ViewGroupBindingAdapter$2 r0 = new androidx.databinding.adapters.ViewGroupBindingAdapter$2
            r0.<init>(r2, r3, r4)
            r1.setLayoutAnimationListener(r0)
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.adapters.ViewGroupBindingAdapter.setListener(android.view.ViewGroup, androidx.databinding.adapters.ViewGroupBindingAdapter$OnAnimationStart, androidx.databinding.adapters.ViewGroupBindingAdapter$OnAnimationEnd, androidx.databinding.adapters.ViewGroupBindingAdapter$OnAnimationRepeat):void");
    }
}
