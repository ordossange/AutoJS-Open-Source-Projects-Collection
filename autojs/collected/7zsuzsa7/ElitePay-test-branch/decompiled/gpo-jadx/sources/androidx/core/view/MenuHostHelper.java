package androidx.core.view;

import android.view.Lifecycle;
import android.view.LifecycleEventObserver;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class MenuHostHelper {
    private final CopyOnWriteArrayList<MenuProvider> mMenuProviders;
    private final Runnable mOnInvalidateMenuCallback;
    private final Map<MenuProvider, LifecycleContainer> mProviderToLifecycleContainers;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public MenuHostHelper(java.lang.Runnable r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r1.mMenuProviders = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.mProviderToLifecycleContainers = r0
            r1.mOnInvalidateMenuCallback = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.MenuHostHelper.<init>(java.lang.Runnable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onPrepareMenu(android.view.Menu r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.CopyOnWriteArrayList<androidx.core.view.MenuProvider> r0 = r2.mMenuProviders
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1b
            java.lang.Object r1 = r0.next()
            androidx.core.view.MenuProvider r1 = (androidx.core.view.MenuProvider) r1
            r1.onPrepareMenu(r3)
            goto Lb
        L1b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.MenuHostHelper.onPrepareMenu(android.view.Menu):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onCreateMenu(android.view.Menu r3, android.view.MenuInflater r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.CopyOnWriteArrayList<androidx.core.view.MenuProvider> r0 = r2.mMenuProviders
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1b
            java.lang.Object r1 = r0.next()
            androidx.core.view.MenuProvider r1 = (androidx.core.view.MenuProvider) r1
            r1.onCreateMenu(r3, r4)
            goto Lb
        L1b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.MenuHostHelper.onCreateMenu(android.view.Menu, android.view.MenuInflater):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean onMenuItemSelected(android.view.MenuItem r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.CopyOnWriteArrayList<androidx.core.view.MenuProvider> r0 = r2.mMenuProviders
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r0.next()
            androidx.core.view.MenuProvider r1 = (androidx.core.view.MenuProvider) r1
            boolean r1 = r1.onMenuItemSelected(r3)
            if (r1 == 0) goto Lb
            r3 = 1
            return r3
        L1f:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.MenuHostHelper.onMenuItemSelected(android.view.MenuItem):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onMenuClosed(android.view.Menu r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.CopyOnWriteArrayList<androidx.core.view.MenuProvider> r0 = r2.mMenuProviders
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1b
            java.lang.Object r1 = r0.next()
            androidx.core.view.MenuProvider r1 = (androidx.core.view.MenuProvider) r1
            r1.onMenuClosed(r3)
            goto Lb
        L1b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.MenuHostHelper.onMenuClosed(android.view.Menu):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addMenuProvider(androidx.core.view.MenuProvider r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.CopyOnWriteArrayList<androidx.core.view.MenuProvider> r0 = r1.mMenuProviders
            r0.add(r2)
            java.lang.Runnable r2 = r1.mOnInvalidateMenuCallback
            r2.run()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.MenuHostHelper.addMenuProvider(androidx.core.view.MenuProvider):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addMenuProvider(androidx.core.view.MenuProvider r4, android.view.LifecycleOwner r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.addMenuProvider(r4)
            androidx.lifecycle.Lifecycle r5 = r5.getLifecycle()
            java.util.Map<androidx.core.view.MenuProvider, androidx.core.view.MenuHostHelper$LifecycleContainer> r0 = r3.mProviderToLifecycleContainers
            java.lang.Object r0 = r0.remove(r4)
            androidx.core.view.MenuHostHelper$LifecycleContainer r0 = (androidx.core.view.MenuHostHelper.LifecycleContainer) r0
            if (r0 == 0) goto L19
            r0.clearObservers()
        L19:
            androidx.core.view.MenuHostHelper$$ExternalSyntheticLambda1 r0 = new androidx.core.view.MenuHostHelper$$ExternalSyntheticLambda1
            r0.<init>(r3, r4)
            java.util.Map<androidx.core.view.MenuProvider, androidx.core.view.MenuHostHelper$LifecycleContainer> r1 = r3.mProviderToLifecycleContainers
            androidx.core.view.MenuHostHelper$LifecycleContainer r2 = new androidx.core.view.MenuHostHelper$LifecycleContainer
            r2.<init>(r5, r0)
            r1.put(r4, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.MenuHostHelper.addMenuProvider(androidx.core.view.MenuProvider, androidx.lifecycle.LifecycleOwner):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$addMenuProvider$0$androidx-core-view-MenuHostHelper, reason: not valid java name */
    /* synthetic */ void m37lambda$addMenuProvider$0$androidxcoreviewMenuHostHelper(androidx.core.view.MenuProvider r2, android.view.LifecycleOwner r3, androidx.lifecycle.Lifecycle.Event r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.lifecycle.Lifecycle$Event r3 = androidx.lifecycle.Lifecycle.Event.ON_DESTROY
            if (r4 != r3) goto Lc
            r1.removeMenuProvider(r2)
        Lc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.MenuHostHelper.m37lambda$addMenuProvider$0$androidxcoreviewMenuHostHelper(androidx.core.view.MenuProvider, androidx.lifecycle.LifecycleOwner, androidx.lifecycle.Lifecycle$Event):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addMenuProvider(androidx.core.view.MenuProvider r3, android.view.LifecycleOwner r4, androidx.lifecycle.Lifecycle.State r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.lifecycle.Lifecycle r4 = r4.getLifecycle()
            java.util.Map<androidx.core.view.MenuProvider, androidx.core.view.MenuHostHelper$LifecycleContainer> r0 = r2.mProviderToLifecycleContainers
            java.lang.Object r0 = r0.remove(r3)
            androidx.core.view.MenuHostHelper$LifecycleContainer r0 = (androidx.core.view.MenuHostHelper.LifecycleContainer) r0
            if (r0 == 0) goto L16
            r0.clearObservers()
        L16:
            androidx.core.view.MenuHostHelper$$ExternalSyntheticLambda0 r0 = new androidx.core.view.MenuHostHelper$$ExternalSyntheticLambda0
            r0.<init>(r2, r5, r3)
            java.util.Map<androidx.core.view.MenuProvider, androidx.core.view.MenuHostHelper$LifecycleContainer> r5 = r2.mProviderToLifecycleContainers
            androidx.core.view.MenuHostHelper$LifecycleContainer r1 = new androidx.core.view.MenuHostHelper$LifecycleContainer
            r1.<init>(r4, r0)
            r5.put(r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.MenuHostHelper.addMenuProvider(androidx.core.view.MenuProvider, androidx.lifecycle.LifecycleOwner, androidx.lifecycle.Lifecycle$State):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$addMenuProvider$1$androidx-core-view-MenuHostHelper, reason: not valid java name */
    /* synthetic */ void m38lambda$addMenuProvider$1$androidxcoreviewMenuHostHelper(androidx.lifecycle.Lifecycle.State r2, androidx.core.view.MenuProvider r3, android.view.LifecycleOwner r4, androidx.lifecycle.Lifecycle.Event r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.lifecycle.Lifecycle$Event r4 = androidx.lifecycle.Lifecycle.Event.upTo(r2)
            if (r5 != r4) goto Lf
            r1.addMenuProvider(r3)
            goto L27
        Lf:
            androidx.lifecycle.Lifecycle$Event r4 = androidx.lifecycle.Lifecycle.Event.ON_DESTROY
            if (r5 != r4) goto L17
            r1.removeMenuProvider(r3)
            goto L27
        L17:
            androidx.lifecycle.Lifecycle$Event r2 = androidx.lifecycle.Lifecycle.Event.downFrom(r2)
            if (r5 != r2) goto L27
            java.util.concurrent.CopyOnWriteArrayList<androidx.core.view.MenuProvider> r2 = r1.mMenuProviders
            r2.remove(r3)
            java.lang.Runnable r2 = r1.mOnInvalidateMenuCallback
            r2.run()
        L27:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.MenuHostHelper.m38lambda$addMenuProvider$1$androidxcoreviewMenuHostHelper(androidx.lifecycle.Lifecycle$State, androidx.core.view.MenuProvider, androidx.lifecycle.LifecycleOwner, androidx.lifecycle.Lifecycle$Event):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void removeMenuProvider(androidx.core.view.MenuProvider r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.CopyOnWriteArrayList<androidx.core.view.MenuProvider> r0 = r1.mMenuProviders
            r0.remove(r2)
            java.util.Map<androidx.core.view.MenuProvider, androidx.core.view.MenuHostHelper$LifecycleContainer> r0 = r1.mProviderToLifecycleContainers
            java.lang.Object r2 = r0.remove(r2)
            androidx.core.view.MenuHostHelper$LifecycleContainer r2 = (androidx.core.view.MenuHostHelper.LifecycleContainer) r2
            if (r2 == 0) goto L17
            r2.clearObservers()
        L17:
            java.lang.Runnable r2 = r1.mOnInvalidateMenuCallback
            r2.run()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.MenuHostHelper.removeMenuProvider(androidx.core.view.MenuProvider):void");
    }

    private static class LifecycleContainer {
        final Lifecycle mLifecycle;
        private LifecycleEventObserver mObserver;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        LifecycleContainer(android.view.Lifecycle r2, android.view.LifecycleEventObserver r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mLifecycle = r2
                r1.mObserver = r3
                r2.addObserver(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.MenuHostHelper.LifecycleContainer.<init>(androidx.lifecycle.Lifecycle, androidx.lifecycle.LifecycleEventObserver):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void clearObservers() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.lifecycle.Lifecycle r0 = r2.mLifecycle
                androidx.lifecycle.LifecycleEventObserver r1 = r2.mObserver
                r0.removeObserver(r1)
                r0 = 0
                r2.mObserver = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.MenuHostHelper.LifecycleContainer.clearObservers():void");
        }
    }
}
