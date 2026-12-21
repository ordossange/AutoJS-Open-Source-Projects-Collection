package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.collection.ArrayMap;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class TransitionManager {
    private static final String LOG_TAG = "TransitionManager";
    private static Transition sDefaultTransition;
    static ArrayList<ViewGroup> sPendingTransitions;
    private static ThreadLocal<WeakReference<ArrayMap<ViewGroup, ArrayList<Transition>>>> sRunningTransitions;
    private ArrayMap<Scene, ArrayMap<Scene, Transition>> mScenePairTransitions;
    private ArrayMap<Scene, Transition> mSceneTransitions;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public TransitionManager() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            androidx.collection.ArrayMap r0 = new androidx.collection.ArrayMap
            r0.<init>()
            r1.mSceneTransitions = r0
            androidx.collection.ArrayMap r0 = new androidx.collection.ArrayMap
            r0.<init>()
            r1.mScenePairTransitions = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionManager.<init>():void");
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
            androidx.transition.AutoTransition r0 = new androidx.transition.AutoTransition
            r0.<init>()
            androidx.transition.TransitionManager.sDefaultTransition = r0
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            androidx.transition.TransitionManager.sRunningTransitions = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            androidx.transition.TransitionManager.sPendingTransitions = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionManager.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTransition(androidx.transition.Scene r2, androidx.transition.Transition r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.collection.ArrayMap<androidx.transition.Scene, androidx.transition.Transition> r0 = r1.mSceneTransitions
            r0.put(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionManager.setTransition(androidx.transition.Scene, androidx.transition.Transition):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTransition(androidx.transition.Scene r3, androidx.transition.Scene r4, androidx.transition.Transition r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.collection.ArrayMap<androidx.transition.Scene, androidx.collection.ArrayMap<androidx.transition.Scene, androidx.transition.Transition>> r0 = r2.mScenePairTransitions
            java.lang.Object r0 = r0.get(r4)
            androidx.collection.ArrayMap r0 = (androidx.collection.ArrayMap) r0
            if (r0 != 0) goto L19
            androidx.collection.ArrayMap r0 = new androidx.collection.ArrayMap
            r0.<init>()
            androidx.collection.ArrayMap<androidx.transition.Scene, androidx.collection.ArrayMap<androidx.transition.Scene, androidx.transition.Transition>> r1 = r2.mScenePairTransitions
            r1.put(r4, r0)
        L19:
            r0.put(r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionManager.setTransition(androidx.transition.Scene, androidx.transition.Scene, androidx.transition.Transition):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private androidx.transition.Transition getTransition(androidx.transition.Scene r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.ViewGroup r0 = r3.getSceneRoot()
            if (r0 == 0) goto L24
            androidx.transition.Scene r0 = androidx.transition.Scene.getCurrentScene(r0)
            if (r0 == 0) goto L24
            androidx.collection.ArrayMap<androidx.transition.Scene, androidx.collection.ArrayMap<androidx.transition.Scene, androidx.transition.Transition>> r1 = r2.mScenePairTransitions
            java.lang.Object r1 = r1.get(r3)
            androidx.collection.ArrayMap r1 = (androidx.collection.ArrayMap) r1
            if (r1 == 0) goto L24
            java.lang.Object r0 = r1.get(r0)
            androidx.transition.Transition r0 = (androidx.transition.Transition) r0
            if (r0 == 0) goto L24
            return r0
        L24:
            androidx.collection.ArrayMap<androidx.transition.Scene, androidx.transition.Transition> r0 = r2.mSceneTransitions
            java.lang.Object r3 = r0.get(r3)
            androidx.transition.Transition r3 = (androidx.transition.Transition) r3
            if (r3 == 0) goto L2f
            goto L31
        L2f:
            androidx.transition.Transition r3 = androidx.transition.TransitionManager.sDefaultTransition
        L31:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionManager.getTransition(androidx.transition.Scene):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void changeScene(androidx.transition.Scene r3, androidx.transition.Transition r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.ViewGroup r0 = r3.getSceneRoot()
            java.util.ArrayList<android.view.ViewGroup> r1 = androidx.transition.TransitionManager.sPendingTransitions
            boolean r1 = r1.contains(r0)
            if (r1 != 0) goto L41
            androidx.transition.Scene r1 = androidx.transition.Scene.getCurrentScene(r0)
            if (r4 != 0) goto L20
            if (r1 == 0) goto L1c
            r1.exit()
        L1c:
            r3.enter()
            goto L41
        L20:
            java.util.ArrayList<android.view.ViewGroup> r2 = androidx.transition.TransitionManager.sPendingTransitions
            r2.add(r0)
            androidx.transition.Transition r4 = r4.clone()
            r4.setSceneRoot(r0)
            if (r1 == 0) goto L38
            boolean r1 = r1.isCreatedFromLayoutResource()
            if (r1 == 0) goto L38
            r1 = 1
            r4.setCanRemoveViews(r1)
        L38:
            sceneChangeSetup(r0, r4)
            r3.enter()
            sceneChangeRunTransition(r0, r4)
        L41:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionManager.changeScene(androidx.transition.Scene, androidx.transition.Transition):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static androidx.collection.ArrayMap<android.view.ViewGroup, java.util.ArrayList<androidx.transition.Transition>> getRunningTransitions() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.ThreadLocal<java.lang.ref.WeakReference<androidx.collection.ArrayMap<android.view.ViewGroup, java.util.ArrayList<androidx.transition.Transition>>>> r0 = androidx.transition.TransitionManager.sRunningTransitions
            java.lang.Object r0 = r0.get()
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
            if (r0 == 0) goto L18
            java.lang.Object r0 = r0.get()
            androidx.collection.ArrayMap r0 = (androidx.collection.ArrayMap) r0
            if (r0 == 0) goto L18
            return r0
        L18:
            androidx.collection.ArrayMap r0 = new androidx.collection.ArrayMap
            r0.<init>()
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            r1.<init>(r0)
            java.lang.ThreadLocal<java.lang.ref.WeakReference<androidx.collection.ArrayMap<android.view.ViewGroup, java.util.ArrayList<androidx.transition.Transition>>>> r2 = androidx.transition.TransitionManager.sRunningTransitions
            r2.set(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionManager.getRunningTransitions():androidx.collection.ArrayMap");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void sceneChangeRunTransition(android.view.ViewGroup r1, androidx.transition.Transition r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L18
            if (r1 == 0) goto L18
            androidx.transition.TransitionManager$MultiListener r0 = new androidx.transition.TransitionManager$MultiListener
            r0.<init>(r2, r1)
            r1.addOnAttachStateChangeListener(r0)
            android.view.ViewTreeObserver r1 = r1.getViewTreeObserver()
            r1.addOnPreDrawListener(r0)
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionManager.sceneChangeRunTransition(android.view.ViewGroup, androidx.transition.Transition):void");
    }

    private static class MultiListener implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
        ViewGroup mSceneRoot;
        Transition mTransition;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(android.view.View r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionManager.MultiListener.onViewAttachedToWindow(android.view.View):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        MultiListener(androidx.transition.Transition r2, android.view.ViewGroup r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mTransition = r2
                r1.mSceneRoot = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionManager.MultiListener.<init>(androidx.transition.Transition, android.view.ViewGroup):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void removeListeners() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.view.ViewGroup r0 = r1.mSceneRoot
                android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
                r0.removeOnPreDrawListener(r1)
                android.view.ViewGroup r0 = r1.mSceneRoot
                r0.removeOnAttachStateChangeListener(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionManager.MultiListener.removeListeners():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(android.view.View r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.removeListeners()
                java.util.ArrayList<android.view.ViewGroup> r3 = androidx.transition.TransitionManager.sPendingTransitions
                android.view.ViewGroup r0 = r2.mSceneRoot
                r3.remove(r0)
                androidx.collection.ArrayMap r3 = androidx.transition.TransitionManager.getRunningTransitions()
                android.view.ViewGroup r0 = r2.mSceneRoot
                java.lang.Object r3 = r3.get(r0)
                java.util.ArrayList r3 = (java.util.ArrayList) r3
                if (r3 == 0) goto L39
                int r0 = r3.size()
                if (r0 <= 0) goto L39
                java.util.Iterator r3 = r3.iterator()
            L27:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L39
                java.lang.Object r0 = r3.next()
                androidx.transition.Transition r0 = (androidx.transition.Transition) r0
                android.view.ViewGroup r1 = r2.mSceneRoot
                r0.resume(r1)
                goto L27
            L39:
                androidx.transition.Transition r3 = r2.mTransition
                r0 = 1
                r3.clearValues(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionManager.MultiListener.onViewDetachedFromWindow(android.view.View):void");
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
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r5.removeListeners()
                java.util.ArrayList<android.view.ViewGroup> r0 = androidx.transition.TransitionManager.sPendingTransitions
                android.view.ViewGroup r1 = r5.mSceneRoot
                boolean r0 = r0.remove(r1)
                r1 = 1
                if (r0 != 0) goto L14
                return r1
            L14:
                androidx.collection.ArrayMap r0 = androidx.transition.TransitionManager.getRunningTransitions()
                android.view.ViewGroup r2 = r5.mSceneRoot
                java.lang.Object r2 = r0.get(r2)
                java.util.ArrayList r2 = (java.util.ArrayList) r2
                r3 = 0
                if (r2 != 0) goto L2e
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                android.view.ViewGroup r4 = r5.mSceneRoot
                r0.put(r4, r2)
                goto L39
            L2e:
                int r4 = r2.size()
                if (r4 <= 0) goto L39
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>(r2)
            L39:
                androidx.transition.Transition r4 = r5.mTransition
                r2.add(r4)
                androidx.transition.Transition r2 = r5.mTransition
                androidx.transition.TransitionManager$MultiListener$1 r4 = new androidx.transition.TransitionManager$MultiListener$1
                r4.<init>(r5, r0)
                r2.addListener(r4)
                androidx.transition.Transition r0 = r5.mTransition
                android.view.ViewGroup r2 = r5.mSceneRoot
                r4 = 0
                r0.captureValues(r2, r4)
                if (r3 == 0) goto L68
                java.util.Iterator r0 = r3.iterator()
            L56:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L68
                java.lang.Object r2 = r0.next()
                androidx.transition.Transition r2 = (androidx.transition.Transition) r2
                android.view.ViewGroup r3 = r5.mSceneRoot
                r2.resume(r3)
                goto L56
            L68:
                androidx.transition.Transition r0 = r5.mTransition
                android.view.ViewGroup r2 = r5.mSceneRoot
                r0.playTransition(r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionManager.MultiListener.onPreDraw():boolean");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void sceneChangeSetup(android.view.ViewGroup r2, androidx.transition.Transition r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.collection.ArrayMap r0 = getRunningTransitions()
            java.lang.Object r0 = r0.get(r2)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L2b
            int r1 = r0.size()
            if (r1 <= 0) goto L2b
            java.util.Iterator r0 = r0.iterator()
        L1b:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2b
            java.lang.Object r1 = r0.next()
            androidx.transition.Transition r1 = (androidx.transition.Transition) r1
            r1.pause(r2)
            goto L1b
        L2b:
            if (r3 == 0) goto L31
            r0 = 1
            r3.captureValues(r2, r0)
        L31:
            androidx.transition.Scene r2 = androidx.transition.Scene.getCurrentScene(r2)
            if (r2 == 0) goto L3a
            r2.exit()
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionManager.sceneChangeSetup(android.view.ViewGroup, androidx.transition.Transition):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void transitionTo(androidx.transition.Scene r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.Transition r0 = r1.getTransition(r2)
            changeScene(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionManager.transitionTo(androidx.transition.Scene):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void go(androidx.transition.Scene r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.Transition r0 = androidx.transition.TransitionManager.sDefaultTransition
            changeScene(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionManager.go(androidx.transition.Scene):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void go(androidx.transition.Scene r1, androidx.transition.Transition r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            changeScene(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionManager.go(androidx.transition.Scene, androidx.transition.Transition):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void beginDelayedTransition(android.view.ViewGroup r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            beginDelayedTransition(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionManager.beginDelayedTransition(android.view.ViewGroup):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void beginDelayedTransition(android.view.ViewGroup r1, androidx.transition.Transition r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<android.view.ViewGroup> r0 = androidx.transition.TransitionManager.sPendingTransitions
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L2a
            boolean r0 = androidx.core.view.ViewCompat.isLaidOut(r1)
            if (r0 == 0) goto L2a
            java.util.ArrayList<android.view.ViewGroup> r0 = androidx.transition.TransitionManager.sPendingTransitions
            r0.add(r1)
            if (r2 != 0) goto L1c
            androidx.transition.Transition r2 = androidx.transition.TransitionManager.sDefaultTransition
        L1c:
            androidx.transition.Transition r2 = r2.clone()
            sceneChangeSetup(r1, r2)
            r0 = 0
            androidx.transition.Scene.setCurrentScene(r1, r0)
            sceneChangeRunTransition(r1, r2)
        L2a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionManager.beginDelayedTransition(android.view.ViewGroup, androidx.transition.Transition):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void endTransitions(android.view.ViewGroup r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<android.view.ViewGroup> r0 = androidx.transition.TransitionManager.sPendingTransitions
            r0.remove(r3)
            androidx.collection.ArrayMap r0 = getRunningTransitions()
            java.lang.Object r0 = r0.get(r3)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L35
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L35
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            int r0 = r1.size()
            int r0 = r0 + (-1)
        L27:
            if (r0 < 0) goto L35
            java.lang.Object r2 = r1.get(r0)
            androidx.transition.Transition r2 = (androidx.transition.Transition) r2
            r2.forceToEnd(r3)
            int r0 = r0 + (-1)
            goto L27
        L35:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionManager.endTransitions(android.view.ViewGroup):void");
    }
}
