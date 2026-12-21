package androidx.fragment.app;

import androidx.core.os.CancellationSignal;

/* JADX INFO: loaded from: classes.dex */
class FragmentTransition {
    private static final int[] INVERSE_OPS;
    static final FragmentTransitionImpl PLATFORM_IMPL;
    static final FragmentTransitionImpl SUPPORT_IMPL;

    interface Callback {
        void onComplete(Fragment fragment, CancellationSignal cancellationSignal);

        void onStart(Fragment fragment, CancellationSignal cancellationSignal);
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
            r0 = 11
            int[] r0 = new int[r0]
            r0 = {x001c: FILL_ARRAY_DATA , data: [0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10} // fill-array
            androidx.fragment.app.FragmentTransition.INVERSE_OPS = r0
            androidx.fragment.app.FragmentTransitionCompat21 r0 = new androidx.fragment.app.FragmentTransitionCompat21
            r0.<init>()
            androidx.fragment.app.FragmentTransition.PLATFORM_IMPL = r0
            androidx.fragment.app.FragmentTransitionImpl r0 = resolveSupportImpl()
            androidx.fragment.app.FragmentTransition.SUPPORT_IMPL = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static androidx.fragment.app.FragmentTransitionImpl resolveSupportImpl() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "androidx.transition.FragmentTransitionSupport"
            java.lang.Class r0 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r0)     // Catch: java.lang.Exception -> L1b
            r1 = 0
            java.lang.Class[] r2 = new java.lang.Class[r1]     // Catch: java.lang.Exception -> L1b
            java.lang.reflect.Constructor r0 = r0.getDeclaredConstructor(r2)     // Catch: java.lang.Exception -> L1b
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> L1b
            java.lang.Object r0 = r0.newInstance(r1)     // Catch: java.lang.Exception -> L1b
            androidx.fragment.app.FragmentTransitionImpl r0 = (androidx.fragment.app.FragmentTransitionImpl) r0     // Catch: java.lang.Exception -> L1b
            return r0
        L1b:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.resolveSupportImpl():androidx.fragment.app.FragmentTransitionImpl");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void startTransitions(android.content.Context r7, androidx.fragment.app.FragmentContainer r8, java.util.ArrayList<androidx.fragment.app.BackStackRecord> r9, java.util.ArrayList<java.lang.Boolean> r10, int r11, int r12, boolean r13, androidx.fragment.app.FragmentTransition.Callback r14) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            r1 = r11
        Lb:
            if (r1 >= r12) goto L29
            java.lang.Object r2 = r9.get(r1)
            androidx.fragment.app.BackStackRecord r2 = (androidx.fragment.app.BackStackRecord) r2
            java.lang.Object r3 = r10.get(r1)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L23
            calculatePopFragments(r2, r0, r13)
            goto L26
        L23:
            calculateFragments(r2, r0, r13)
        L26:
            int r1 = r1 + 1
            goto Lb
        L29:
            int r1 = r0.size()
            if (r1 == 0) goto L64
            android.view.View r1 = new android.view.View
            r1.<init>(r7)
            int r7 = r0.size()
            r2 = 0
        L39:
            if (r2 >= r7) goto L64
            int r3 = r0.keyAt(r2)
            androidx.collection.ArrayMap r4 = calculateNameOverrides(r3, r9, r10, r11, r12)
            java.lang.Object r5 = r0.valueAt(r2)
            androidx.fragment.app.FragmentTransition$FragmentContainerTransition r5 = (androidx.fragment.app.FragmentTransition.FragmentContainerTransition) r5
            boolean r6 = r8.onHasView()
            if (r6 == 0) goto L61
            android.view.View r3 = r8.onFindViewById(r3)
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            if (r3 != 0) goto L58
            goto L61
        L58:
            if (r13 == 0) goto L5e
            configureTransitionsReordered(r3, r5, r1, r4, r14)
            goto L61
        L5e:
            configureTransitionsOrdered(r3, r5, r1, r4, r14)
        L61:
            int r2 = r2 + 1
            goto L39
        L64:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.startTransitions(android.content.Context, androidx.fragment.app.FragmentContainer, java.util.ArrayList, java.util.ArrayList, int, int, boolean, androidx.fragment.app.FragmentTransition$Callback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static androidx.collection.ArrayMap<java.lang.String, java.lang.String> calculateNameOverrides(int r9, java.util.ArrayList<androidx.fragment.app.BackStackRecord> r10, java.util.ArrayList<java.lang.Boolean> r11, int r12, int r13) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.collection.ArrayMap r0 = new androidx.collection.ArrayMap
            r0.<init>()
            int r13 = r13 + (-1)
        Lc:
            if (r13 < r12) goto L61
            java.lang.Object r1 = r10.get(r13)
            androidx.fragment.app.BackStackRecord r1 = (androidx.fragment.app.BackStackRecord) r1
            boolean r2 = r1.interactsWith(r9)
            if (r2 != 0) goto L1b
            goto L5e
        L1b:
            java.lang.Object r2 = r11.get(r13)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            java.util.ArrayList<java.lang.String> r3 = r1.mSharedElementSourceNames
            if (r3 == 0) goto L5e
            java.util.ArrayList<java.lang.String> r3 = r1.mSharedElementSourceNames
            int r3 = r3.size()
            if (r2 == 0) goto L36
            java.util.ArrayList<java.lang.String> r2 = r1.mSharedElementSourceNames
            java.util.ArrayList<java.lang.String> r1 = r1.mSharedElementTargetNames
            goto L3d
        L36:
            java.util.ArrayList<java.lang.String> r2 = r1.mSharedElementSourceNames
            java.util.ArrayList<java.lang.String> r1 = r1.mSharedElementTargetNames
            r8 = r2
            r2 = r1
            r1 = r8
        L3d:
            r4 = 0
        L3e:
            if (r4 >= r3) goto L5e
            java.lang.Object r5 = r1.get(r4)
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r2.get(r4)
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r0.remove(r6)
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto L58
            r0.put(r5, r7)
            goto L5b
        L58:
            r0.put(r5, r6)
        L5b:
            int r4 = r4 + 1
            goto L3e
        L5e:
            int r13 = r13 + (-1)
            goto Lc
        L61:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.calculateNameOverrides(int, java.util.ArrayList, java.util.ArrayList, int, int):androidx.collection.ArrayMap");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void configureTransitionsReordered(android.view.ViewGroup r17, androidx.fragment.app.FragmentTransition.FragmentContainerTransition r18, android.view.View r19, androidx.collection.ArrayMap<java.lang.String, java.lang.String> r20, androidx.fragment.app.FragmentTransition.Callback r21) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4 = r18
            r9 = r19
            r10 = r21
            androidx.fragment.app.Fragment r11 = r4.lastIn
            androidx.fragment.app.Fragment r12 = r4.firstOut
            androidx.fragment.app.FragmentTransitionImpl r13 = chooseImpl(r12, r11)
            if (r13 != 0) goto L16
            return
        L16:
            boolean r14 = r4.lastInIsPop
            boolean r0 = r4.firstOutIsPop
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.lang.Object r7 = getEnterTransition(r13, r11, r14)
            java.lang.Object r6 = getExitTransition(r13, r12, r0)
            r0 = r13
            r1 = r17
            r2 = r19
            r3 = r20
            r4 = r18
            r5 = r8
            r18 = r6
            r6 = r15
            r16 = r7
            r10 = r8
            r8 = r18
            java.lang.Object r8 = configureSharedElementsReordered(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            r6 = r16
            if (r6 != 0) goto L4d
            if (r8 != 0) goto L4d
            r7 = r18
            if (r7 != 0) goto L4f
            return
        L4d:
            r7 = r18
        L4f:
            java.util.ArrayList r5 = configureEnteringExitingViews(r13, r7, r12, r10, r9)
            java.util.ArrayList r9 = configureEnteringExitingViews(r13, r6, r11, r15, r9)
            r0 = 4
            setViewVisibility(r9, r0)
            r0 = r13
            r1 = r6
            r2 = r7
            r3 = r8
            r4 = r11
            r11 = r5
            r5 = r14
            java.lang.Object r14 = mergeTransitions(r0, r1, r2, r3, r4, r5)
            if (r12 == 0) goto L88
            if (r11 == 0) goto L88
            int r0 = r11.size()
            if (r0 > 0) goto L76
            int r0 = r10.size()
            if (r0 <= 0) goto L88
        L76:
            androidx.core.os.CancellationSignal r0 = new androidx.core.os.CancellationSignal
            r0.<init>()
            r1 = r21
            r1.onStart(r12, r0)
            androidx.fragment.app.FragmentTransition$1 r2 = new androidx.fragment.app.FragmentTransition$1
            r2.<init>(r1, r12, r0)
            r13.setListenerForTransitionEnd(r12, r14, r0, r2)
        L88:
            if (r14 == 0) goto Lb0
            replaceHide(r13, r7, r12, r11)
            java.util.ArrayList r12 = r13.prepareSetNameOverridesReordered(r15)
            r0 = r13
            r1 = r14
            r2 = r6
            r3 = r9
            r4 = r7
            r5 = r11
            r6 = r8
            r7 = r15
            r0.scheduleRemoveTargets(r1, r2, r3, r4, r5, r6, r7)
            r1 = r17
            r13.beginDelayedTransition(r1, r14)
            r2 = r10
            r3 = r15
            r4 = r12
            r5 = r20
            r0.setNameOverridesReordered(r1, r2, r3, r4, r5)
            r0 = 0
            setViewVisibility(r9, r0)
            r13.swapSharedElementTargets(r8, r10, r15)
        Lb0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.configureTransitionsReordered(android.view.ViewGroup, androidx.fragment.app.FragmentTransition$FragmentContainerTransition, android.view.View, androidx.collection.ArrayMap, androidx.fragment.app.FragmentTransition$Callback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void replaceHide(androidx.fragment.app.FragmentTransitionImpl r1, java.lang.Object r2, androidx.fragment.app.Fragment r3, java.util.ArrayList<android.view.View> r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L2a
            if (r2 == 0) goto L2a
            boolean r0 = r3.mAdded
            if (r0 == 0) goto L2a
            boolean r0 = r3.mHidden
            if (r0 == 0) goto L2a
            boolean r0 = r3.mHiddenChanged
            if (r0 == 0) goto L2a
            r0 = 1
            r3.setHideReplaced(r0)
            android.view.View r0 = r3.getView()
            r1.scheduleHideFragmentView(r2, r0, r4)
            android.view.ViewGroup r1 = r3.mContainer
            androidx.fragment.app.FragmentTransition$2 r2 = new androidx.fragment.app.FragmentTransition$2
            r2.<init>(r4)
            androidx.core.view.OneShotPreDrawListener.add(r1, r2)
        L2a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.replaceHide(androidx.fragment.app.FragmentTransitionImpl, java.lang.Object, androidx.fragment.app.Fragment, java.util.ArrayList):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void configureTransitionsOrdered(android.view.ViewGroup r20, androidx.fragment.app.FragmentTransition.FragmentContainerTransition r21, android.view.View r22, androidx.collection.ArrayMap<java.lang.String, java.lang.String> r23, androidx.fragment.app.FragmentTransition.Callback r24) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.configureTransitionsOrdered(android.view.ViewGroup, androidx.fragment.app.FragmentTransition$FragmentContainerTransition, android.view.View, androidx.collection.ArrayMap, androidx.fragment.app.FragmentTransition$Callback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void scheduleTargetChange(androidx.fragment.app.FragmentTransitionImpl r10, android.view.ViewGroup r11, androidx.fragment.app.Fragment r12, android.view.View r13, java.util.ArrayList<android.view.View> r14, java.lang.Object r15, java.util.ArrayList<android.view.View> r16, java.lang.Object r17, java.util.ArrayList<android.view.View> r18) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.fragment.app.FragmentTransition$4 r9 = new androidx.fragment.app.FragmentTransition$4
            r0 = r9
            r1 = r15
            r2 = r10
            r3 = r13
            r4 = r12
            r5 = r14
            r6 = r16
            r7 = r18
            r8 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r0 = r11
            androidx.core.view.OneShotPreDrawListener.add(r11, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.scheduleTargetChange(androidx.fragment.app.FragmentTransitionImpl, android.view.ViewGroup, androidx.fragment.app.Fragment, android.view.View, java.util.ArrayList, java.lang.Object, java.util.ArrayList, java.lang.Object, java.util.ArrayList):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static androidx.fragment.app.FragmentTransitionImpl chooseImpl(androidx.fragment.app.Fragment r2, androidx.fragment.app.Fragment r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r2 == 0) goto L27
            java.lang.Object r1 = r2.getExitTransition()
            if (r1 == 0) goto L15
            r0.add(r1)
        L15:
            java.lang.Object r1 = r2.getReturnTransition()
            if (r1 == 0) goto L1e
            r0.add(r1)
        L1e:
            java.lang.Object r2 = r2.getSharedElementReturnTransition()
            if (r2 == 0) goto L27
            r0.add(r2)
        L27:
            if (r3 == 0) goto L44
            java.lang.Object r2 = r3.getEnterTransition()
            if (r2 == 0) goto L32
            r0.add(r2)
        L32:
            java.lang.Object r2 = r3.getReenterTransition()
            if (r2 == 0) goto L3b
            r0.add(r2)
        L3b:
            java.lang.Object r2 = r3.getSharedElementEnterTransition()
            if (r2 == 0) goto L44
            r0.add(r2)
        L44:
            boolean r2 = r0.isEmpty()
            r3 = 0
            if (r2 == 0) goto L4c
            return r3
        L4c:
            androidx.fragment.app.FragmentTransitionImpl r2 = androidx.fragment.app.FragmentTransition.PLATFORM_IMPL
            if (r2 == 0) goto L57
            boolean r1 = canHandleAll(r2, r0)
            if (r1 == 0) goto L57
            return r2
        L57:
            androidx.fragment.app.FragmentTransitionImpl r1 = androidx.fragment.app.FragmentTransition.SUPPORT_IMPL
            if (r1 == 0) goto L62
            boolean r0 = canHandleAll(r1, r0)
            if (r0 == 0) goto L62
            return r1
        L62:
            if (r2 != 0) goto L67
            if (r1 != 0) goto L67
            return r3
        L67:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Invalid Transition types"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.chooseImpl(androidx.fragment.app.Fragment, androidx.fragment.app.Fragment):androidx.fragment.app.FragmentTransitionImpl");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean canHandleAll(androidx.fragment.app.FragmentTransitionImpl r4, java.util.List<java.lang.Object> r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.size()
            r1 = 0
            r2 = r1
        Lb:
            if (r2 >= r0) goto L1b
            java.lang.Object r3 = r5.get(r2)
            boolean r3 = r4.canHandle(r3)
            if (r3 != 0) goto L18
            return r1
        L18:
            int r2 = r2 + 1
            goto Lb
        L1b:
            r4 = 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.canHandleAll(androidx.fragment.app.FragmentTransitionImpl, java.util.List):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.Object getSharedElementTransition(androidx.fragment.app.FragmentTransitionImpl r1, androidx.fragment.app.Fragment r2, androidx.fragment.app.Fragment r3, boolean r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L1e
            if (r3 != 0) goto La
            goto L1e
        La:
            if (r4 == 0) goto L11
            java.lang.Object r2 = r3.getSharedElementReturnTransition()
            goto L15
        L11:
            java.lang.Object r2 = r2.getSharedElementEnterTransition()
        L15:
            java.lang.Object r2 = r1.cloneTransition(r2)
            java.lang.Object r1 = r1.wrapTransitionInSet(r2)
            return r1
        L1e:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.getSharedElementTransition(androidx.fragment.app.FragmentTransitionImpl, androidx.fragment.app.Fragment, androidx.fragment.app.Fragment, boolean):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.Object getEnterTransition(androidx.fragment.app.FragmentTransitionImpl r1, androidx.fragment.app.Fragment r2, boolean r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto L9
            r1 = 0
            return r1
        L9:
            if (r3 == 0) goto L10
            java.lang.Object r2 = r2.getReenterTransition()
            goto L14
        L10:
            java.lang.Object r2 = r2.getEnterTransition()
        L14:
            java.lang.Object r1 = r1.cloneTransition(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.getEnterTransition(androidx.fragment.app.FragmentTransitionImpl, androidx.fragment.app.Fragment, boolean):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.Object getExitTransition(androidx.fragment.app.FragmentTransitionImpl r1, androidx.fragment.app.Fragment r2, boolean r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto L9
            r1 = 0
            return r1
        L9:
            if (r3 == 0) goto L10
            java.lang.Object r2 = r2.getReturnTransition()
            goto L14
        L10:
            java.lang.Object r2 = r2.getExitTransition()
        L14:
            java.lang.Object r1 = r1.cloneTransition(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.getExitTransition(androidx.fragment.app.FragmentTransitionImpl, androidx.fragment.app.Fragment, boolean):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.Object configureSharedElementsReordered(androidx.fragment.app.FragmentTransitionImpl r15, android.view.ViewGroup r16, android.view.View r17, androidx.collection.ArrayMap<java.lang.String, java.lang.String> r18, androidx.fragment.app.FragmentTransition.FragmentContainerTransition r19, java.util.ArrayList<android.view.View> r20, java.util.ArrayList<android.view.View> r21, java.lang.Object r22, java.lang.Object r23) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r6 = r15
            r0 = r17
            r1 = r18
            r7 = r19
            r2 = r20
            r3 = r21
            r8 = r22
            androidx.fragment.app.Fragment r9 = r7.lastIn
            androidx.fragment.app.Fragment r10 = r7.firstOut
            if (r9 == 0) goto L20
            android.view.View r4 = r9.requireView()
            r5 = 0
            r4.setVisibility(r5)
        L20:
            r4 = 0
            if (r9 == 0) goto La1
            if (r10 != 0) goto L27
            goto La1
        L27:
            boolean r11 = r7.lastInIsPop
            boolean r5 = r18.isEmpty()
            if (r5 == 0) goto L31
            r5 = r4
            goto L35
        L31:
            java.lang.Object r5 = getSharedElementTransition(r15, r9, r10, r11)
        L35:
            androidx.collection.ArrayMap r12 = captureOutSharedElements(r15, r1, r5, r7)
            androidx.collection.ArrayMap r13 = captureInSharedElements(r15, r1, r5, r7)
            boolean r14 = r18.isEmpty()
            if (r14 == 0) goto L4f
            if (r12 == 0) goto L48
            r12.clear()
        L48:
            if (r13 == 0) goto L4d
            r13.clear()
        L4d:
            r14 = r4
            goto L5e
        L4f:
            java.util.Set r14 = r18.keySet()
            addSharedElementsWithMatchingNames(r2, r12, r14)
            java.util.Collection r1 = r18.values()
            addSharedElementsWithMatchingNames(r3, r13, r1)
            r14 = r5
        L5e:
            if (r8 != 0) goto L65
            if (r23 != 0) goto L65
            if (r14 != 0) goto L65
            return r4
        L65:
            r1 = 1
            callSharedElementStartEnd(r9, r10, r11, r12, r1)
            if (r14 == 0) goto L8e
            r3.add(r0)
            r15.setSharedElementTargets(r14, r0, r2)
            boolean r4 = r7.firstOutIsPop
            androidx.fragment.app.BackStackRecord r5 = r7.firstOutTransaction
            r0 = r15
            r1 = r14
            r2 = r23
            r3 = r12
            setOutEpicenter(r0, r1, r2, r3, r4, r5)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            android.view.View r1 = getInEpicenterView(r13, r7, r8, r11)
            if (r1 == 0) goto L8b
            r15.setEpicenter(r8, r0)
        L8b:
            r7 = r0
            r5 = r1
            goto L90
        L8e:
            r5 = r4
            r7 = r5
        L90:
            androidx.fragment.app.FragmentTransition$5 r8 = new androidx.fragment.app.FragmentTransition$5
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r13
            r6 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r0 = r16
            androidx.core.view.OneShotPreDrawListener.add(r0, r8)
            return r14
        La1:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.configureSharedElementsReordered(androidx.fragment.app.FragmentTransitionImpl, android.view.ViewGroup, android.view.View, androidx.collection.ArrayMap, androidx.fragment.app.FragmentTransition$FragmentContainerTransition, java.util.ArrayList, java.util.ArrayList, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void addSharedElementsWithMatchingNames(java.util.ArrayList<android.view.View> r3, androidx.collection.ArrayMap<java.lang.String, android.view.View> r4, java.util.Collection<java.lang.String> r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.size()
            int r0 = r0 + (-1)
        Lb:
            if (r0 < 0) goto L23
            java.lang.Object r1 = r4.valueAt(r0)
            android.view.View r1 = (android.view.View) r1
            java.lang.String r2 = androidx.core.view.ViewCompat.getTransitionName(r1)
            boolean r2 = r5.contains(r2)
            if (r2 == 0) goto L20
            r3.add(r1)
        L20:
            int r0 = r0 + (-1)
            goto Lb
        L23:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.addSharedElementsWithMatchingNames(java.util.ArrayList, androidx.collection.ArrayMap, java.util.Collection):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.Object configureSharedElementsOrdered(androidx.fragment.app.FragmentTransitionImpl r17, android.view.ViewGroup r18, android.view.View r19, androidx.collection.ArrayMap<java.lang.String, java.lang.String> r20, androidx.fragment.app.FragmentTransition.FragmentContainerTransition r21, java.util.ArrayList<android.view.View> r22, java.util.ArrayList<android.view.View> r23, java.lang.Object r24, java.lang.Object r25) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r6 = r17
            r7 = r21
            r10 = r22
            r11 = r24
            androidx.fragment.app.Fragment r8 = r7.lastIn
            androidx.fragment.app.Fragment r9 = r7.firstOut
            r0 = 0
            if (r8 == 0) goto L8c
            if (r9 != 0) goto L18
            goto L8c
        L18:
            boolean r12 = r7.lastInIsPop
            boolean r1 = r20.isEmpty()
            if (r1 == 0) goto L24
            r13 = r20
            r1 = r0
            goto L2a
        L24:
            java.lang.Object r1 = getSharedElementTransition(r6, r8, r9, r12)
            r13 = r20
        L2a:
            androidx.collection.ArrayMap r3 = captureOutSharedElements(r6, r13, r1, r7)
            boolean r2 = r20.isEmpty()
            if (r2 == 0) goto L36
            r14 = r0
            goto L3e
        L36:
            java.util.Collection r2 = r3.values()
            r10.addAll(r2)
            r14 = r1
        L3e:
            if (r11 != 0) goto L45
            if (r25 != 0) goto L45
            if (r14 != 0) goto L45
            return r0
        L45:
            r1 = 1
            callSharedElementStartEnd(r8, r9, r12, r3, r1)
            if (r14 == 0) goto L6b
            android.graphics.Rect r15 = new android.graphics.Rect
            r15.<init>()
            r5 = r19
            r6.setSharedElementTargets(r14, r5, r10)
            boolean r4 = r7.firstOutIsPop
            androidx.fragment.app.BackStackRecord r2 = r7.firstOutTransaction
            r0 = r17
            r1 = r14
            r16 = r2
            r2 = r25
            r5 = r16
            setOutEpicenter(r0, r1, r2, r3, r4, r5)
            if (r11 == 0) goto L6c
            r6.setEpicenter(r11, r15)
            goto L6c
        L6b:
            r15 = r0
        L6c:
            androidx.fragment.app.FragmentTransition$6 r5 = new androidx.fragment.app.FragmentTransition$6
            r0 = r5
            r1 = r17
            r2 = r20
            r3 = r14
            r4 = r21
            r13 = r5
            r5 = r23
            r6 = r19
            r7 = r8
            r8 = r9
            r9 = r12
            r10 = r22
            r11 = r24
            r12 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r0 = r18
            androidx.core.view.OneShotPreDrawListener.add(r0, r13)
            return r14
        L8c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.configureSharedElementsOrdered(androidx.fragment.app.FragmentTransitionImpl, android.view.ViewGroup, android.view.View, androidx.collection.ArrayMap, androidx.fragment.app.FragmentTransition$FragmentContainerTransition, java.util.ArrayList, java.util.ArrayList, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static androidx.collection.ArrayMap<java.lang.String, android.view.View> captureOutSharedElements(androidx.fragment.app.FragmentTransitionImpl r3, androidx.collection.ArrayMap<java.lang.String, java.lang.String> r4, java.lang.Object r5, androidx.fragment.app.FragmentTransition.FragmentContainerTransition r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L75
            if (r5 != 0) goto Le
            goto L75
        Le:
            androidx.fragment.app.Fragment r5 = r6.firstOut
            androidx.collection.ArrayMap r0 = new androidx.collection.ArrayMap
            r0.<init>()
            android.view.View r1 = r5.requireView()
            r3.findNamedViews(r0, r1)
            androidx.fragment.app.BackStackRecord r3 = r6.firstOutTransaction
            boolean r6 = r6.firstOutIsPop
            if (r6 == 0) goto L29
            androidx.core.app.SharedElementCallback r5 = r5.getEnterTransitionCallback()
            java.util.ArrayList<java.lang.String> r3 = r3.mSharedElementTargetNames
            goto L2f
        L29:
            androidx.core.app.SharedElementCallback r5 = r5.getExitTransitionCallback()
            java.util.ArrayList<java.lang.String> r3 = r3.mSharedElementSourceNames
        L2f:
            if (r3 == 0) goto L34
            r0.retainAll(r3)
        L34:
            if (r5 == 0) goto L6d
            r5.onMapSharedElements(r3, r0)
            int r5 = r3.size()
            int r5 = r5 + (-1)
        L3f:
            if (r5 < 0) goto L74
            java.lang.Object r6 = r3.get(r5)
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r1 = r0.get(r6)
            android.view.View r1 = (android.view.View) r1
            if (r1 != 0) goto L53
            r4.remove(r6)
            goto L6a
        L53:
            java.lang.String r2 = androidx.core.view.ViewCompat.getTransitionName(r1)
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L6a
            java.lang.Object r6 = r4.remove(r6)
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r1 = androidx.core.view.ViewCompat.getTransitionName(r1)
            r4.put(r1, r6)
        L6a:
            int r5 = r5 + (-1)
            goto L3f
        L6d:
            java.util.Set r3 = r0.keySet()
            r4.retainAll(r3)
        L74:
            return r0
        L75:
            r4.clear()
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.captureOutSharedElements(androidx.fragment.app.FragmentTransitionImpl, androidx.collection.ArrayMap, java.lang.Object, androidx.fragment.app.FragmentTransition$FragmentContainerTransition):androidx.collection.ArrayMap");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static androidx.collection.ArrayMap<java.lang.String, android.view.View> captureInSharedElements(androidx.fragment.app.FragmentTransitionImpl r3, androidx.collection.ArrayMap<java.lang.String, java.lang.String> r4, java.lang.Object r5, androidx.fragment.app.FragmentTransition.FragmentContainerTransition r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.fragment.app.Fragment r0 = r6.lastIn
            android.view.View r1 = r0.getView()
            boolean r2 = r4.isEmpty()
            if (r2 != 0) goto L80
            if (r5 == 0) goto L80
            if (r1 != 0) goto L16
            goto L80
        L16:
            androidx.collection.ArrayMap r5 = new androidx.collection.ArrayMap
            r5.<init>()
            r3.findNamedViews(r5, r1)
            androidx.fragment.app.BackStackRecord r3 = r6.lastInTransaction
            boolean r6 = r6.lastInIsPop
            if (r6 == 0) goto L2b
            androidx.core.app.SharedElementCallback r6 = r0.getExitTransitionCallback()
            java.util.ArrayList<java.lang.String> r3 = r3.mSharedElementSourceNames
            goto L31
        L2b:
            androidx.core.app.SharedElementCallback r6 = r0.getEnterTransitionCallback()
            java.util.ArrayList<java.lang.String> r3 = r3.mSharedElementTargetNames
        L31:
            if (r3 == 0) goto L3d
            r5.retainAll(r3)
            java.util.Collection r0 = r4.values()
            r5.retainAll(r0)
        L3d:
            if (r6 == 0) goto L7c
            r6.onMapSharedElements(r3, r5)
            int r6 = r3.size()
            int r6 = r6 + (-1)
        L48:
            if (r6 < 0) goto L7f
            java.lang.Object r0 = r3.get(r6)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r5.get(r0)
            android.view.View r1 = (android.view.View) r1
            if (r1 != 0) goto L62
            java.lang.String r0 = findKeyForValue(r4, r0)
            if (r0 == 0) goto L79
            r4.remove(r0)
            goto L79
        L62:
            java.lang.String r2 = androidx.core.view.ViewCompat.getTransitionName(r1)
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L79
            java.lang.String r0 = findKeyForValue(r4, r0)
            if (r0 == 0) goto L79
            java.lang.String r1 = androidx.core.view.ViewCompat.getTransitionName(r1)
            r4.put(r0, r1)
        L79:
            int r6 = r6 + (-1)
            goto L48
        L7c:
            retainValues(r4, r5)
        L7f:
            return r5
        L80:
            r4.clear()
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.captureInSharedElements(androidx.fragment.app.FragmentTransitionImpl, androidx.collection.ArrayMap, java.lang.Object, androidx.fragment.app.FragmentTransition$FragmentContainerTransition):androidx.collection.ArrayMap");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.lang.String findKeyForValue(androidx.collection.ArrayMap<java.lang.String, java.lang.String> r3, java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.size()
            r1 = 0
        La:
            if (r1 >= r0) goto L20
            java.lang.Object r2 = r3.valueAt(r1)
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L1d
            java.lang.Object r3 = r3.keyAt(r1)
            java.lang.String r3 = (java.lang.String) r3
            return r3
        L1d:
            int r1 = r1 + 1
            goto La
        L20:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.findKeyForValue(androidx.collection.ArrayMap, java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static android.view.View getInEpicenterView(androidx.collection.ArrayMap<java.lang.String, android.view.View> r1, androidx.fragment.app.FragmentTransition.FragmentContainerTransition r2, java.lang.Object r3, boolean r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.fragment.app.BackStackRecord r2 = r2.lastInTransaction
            if (r3 == 0) goto L32
            if (r1 == 0) goto L32
            java.util.ArrayList<java.lang.String> r3 = r2.mSharedElementSourceNames
            if (r3 == 0) goto L32
            java.util.ArrayList<java.lang.String> r3 = r2.mSharedElementSourceNames
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L32
            r3 = 0
            if (r4 == 0) goto L23
            java.util.ArrayList<java.lang.String> r2 = r2.mSharedElementSourceNames
            java.lang.Object r2 = r2.get(r3)
            java.lang.String r2 = (java.lang.String) r2
            goto L2b
        L23:
            java.util.ArrayList<java.lang.String> r2 = r2.mSharedElementTargetNames
            java.lang.Object r2 = r2.get(r3)
            java.lang.String r2 = (java.lang.String) r2
        L2b:
            java.lang.Object r1 = r1.get(r2)
            android.view.View r1 = (android.view.View) r1
            return r1
        L32:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.getInEpicenterView(androidx.collection.ArrayMap, androidx.fragment.app.FragmentTransition$FragmentContainerTransition, java.lang.Object, boolean):android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void setOutEpicenter(androidx.fragment.app.FragmentTransitionImpl r1, java.lang.Object r2, java.lang.Object r3, androidx.collection.ArrayMap<java.lang.String, android.view.View> r4, boolean r5, androidx.fragment.app.BackStackRecord r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<java.lang.String> r0 = r6.mSharedElementSourceNames
            if (r0 == 0) goto L33
            java.util.ArrayList<java.lang.String> r0 = r6.mSharedElementSourceNames
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L33
            r0 = 0
            if (r5 == 0) goto L1d
            java.util.ArrayList<java.lang.String> r5 = r6.mSharedElementTargetNames
            java.lang.Object r5 = r5.get(r0)
            java.lang.String r5 = (java.lang.String) r5
            goto L25
        L1d:
            java.util.ArrayList<java.lang.String> r5 = r6.mSharedElementSourceNames
            java.lang.Object r5 = r5.get(r0)
            java.lang.String r5 = (java.lang.String) r5
        L25:
            java.lang.Object r4 = r4.get(r5)
            android.view.View r4 = (android.view.View) r4
            r1.setEpicenter(r2, r4)
            if (r3 == 0) goto L33
            r1.setEpicenter(r3, r4)
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.setOutEpicenter(androidx.fragment.app.FragmentTransitionImpl, java.lang.Object, java.lang.Object, androidx.collection.ArrayMap, boolean, androidx.fragment.app.BackStackRecord):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void retainValues(androidx.collection.ArrayMap<java.lang.String, java.lang.String> r2, androidx.collection.ArrayMap<java.lang.String, android.view.View> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.size()
            int r0 = r0 + (-1)
        Lb:
            if (r0 < 0) goto L1f
            java.lang.Object r1 = r2.valueAt(r0)
            java.lang.String r1 = (java.lang.String) r1
            boolean r1 = r3.containsKey(r1)
            if (r1 != 0) goto L1c
            r2.removeAt(r0)
        L1c:
            int r0 = r0 + (-1)
            goto Lb
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.retainValues(androidx.collection.ArrayMap, androidx.collection.ArrayMap):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void callSharedElementStartEnd(androidx.fragment.app.Fragment r3, androidx.fragment.app.Fragment r4, boolean r5, androidx.collection.ArrayMap<java.lang.String, android.view.View> r6, boolean r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 == 0) goto Lc
            androidx.core.app.SharedElementCallback r3 = r4.getEnterTransitionCallback()
            goto L10
        Lc:
            androidx.core.app.SharedElementCallback r3 = r3.getEnterTransitionCallback()
        L10:
            if (r3 == 0) goto L42
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r0 = 0
            if (r6 != 0) goto L21
            r1 = r0
            goto L25
        L21:
            int r1 = r6.size()
        L25:
            if (r0 >= r1) goto L38
            java.lang.Object r2 = r6.keyAt(r0)
            r5.add(r2)
            java.lang.Object r2 = r6.valueAt(r0)
            r4.add(r2)
            int r0 = r0 + 1
            goto L25
        L38:
            r6 = 0
            if (r7 == 0) goto L3f
            r3.onSharedElementStart(r5, r4, r6)
            goto L42
        L3f:
            r3.onSharedElementEnd(r5, r4, r6)
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.callSharedElementStartEnd(androidx.fragment.app.Fragment, androidx.fragment.app.Fragment, boolean, androidx.collection.ArrayMap, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.util.ArrayList<android.view.View> configureEnteringExitingViews(androidx.fragment.app.FragmentTransitionImpl r1, java.lang.Object r2, androidx.fragment.app.Fragment r3, java.util.ArrayList<android.view.View> r4, android.view.View r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L27
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            android.view.View r3 = r3.getView()
            if (r3 == 0) goto L15
            r1.captureTransitioningViews(r0, r3)
        L15:
            if (r4 == 0) goto L1a
            r0.removeAll(r4)
        L1a:
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L28
            r0.add(r5)
            r1.addTargets(r2, r0)
            goto L28
        L27:
            r0 = 0
        L28:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.configureEnteringExitingViews(androidx.fragment.app.FragmentTransitionImpl, java.lang.Object, androidx.fragment.app.Fragment, java.util.ArrayList, android.view.View):java.util.ArrayList");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void setViewVisibility(java.util.ArrayList<android.view.View> r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto L8
            return
        L8:
            int r0 = r2.size()
            int r0 = r0 + (-1)
        Le:
            if (r0 < 0) goto L1c
            java.lang.Object r1 = r2.get(r0)
            android.view.View r1 = (android.view.View) r1
            r1.setVisibility(r3)
            int r0 = r0 + (-1)
            goto Le
        L1c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.setViewVisibility(java.util.ArrayList, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.Object mergeTransitions(androidx.fragment.app.FragmentTransitionImpl r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4, androidx.fragment.app.Fragment r5, boolean r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L17
            if (r3 == 0) goto L17
            if (r5 == 0) goto L17
            if (r6 == 0) goto L12
            boolean r5 = r5.getAllowReturnTransitionOverlap()
            goto L18
        L12:
            boolean r5 = r5.getAllowEnterTransitionOverlap()
            goto L18
        L17:
            r5 = 1
        L18:
            if (r5 == 0) goto L1f
            java.lang.Object r1 = r1.mergeTransitionsTogether(r3, r2, r4)
            goto L23
        L1f:
            java.lang.Object r1 = r1.mergeTransitionsInSequence(r3, r2, r4)
        L23:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.mergeTransitions(androidx.fragment.app.FragmentTransitionImpl, java.lang.Object, java.lang.Object, java.lang.Object, androidx.fragment.app.Fragment, boolean):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void calculateFragments(androidx.fragment.app.BackStackRecord r4, android.util.SparseArray<androidx.fragment.app.FragmentTransition.FragmentContainerTransition> r5, boolean r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.fragment.app.FragmentTransaction$Op> r0 = r4.mOps
            int r0 = r0.size()
            r1 = 0
            r2 = r1
        Ld:
            if (r2 >= r0) goto L1d
            java.util.ArrayList<androidx.fragment.app.FragmentTransaction$Op> r3 = r4.mOps
            java.lang.Object r3 = r3.get(r2)
            androidx.fragment.app.FragmentTransaction$Op r3 = (androidx.fragment.app.FragmentTransaction.Op) r3
            addToFirstInLastOut(r4, r3, r5, r1, r6)
            int r2 = r2 + 1
            goto Ld
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.calculateFragments(androidx.fragment.app.BackStackRecord, android.util.SparseArray, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void calculatePopFragments(androidx.fragment.app.BackStackRecord r3, android.util.SparseArray<androidx.fragment.app.FragmentTransition.FragmentContainerTransition> r4, boolean r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.fragment.app.FragmentManager r0 = r3.mManager
            androidx.fragment.app.FragmentContainer r0 = r0.getContainer()
            boolean r0 = r0.onHasView()
            if (r0 != 0) goto L12
            return
        L12:
            java.util.ArrayList<androidx.fragment.app.FragmentTransaction$Op> r0 = r3.mOps
            int r0 = r0.size()
            r1 = 1
            int r0 = r0 - r1
        L1a:
            if (r0 < 0) goto L2a
            java.util.ArrayList<androidx.fragment.app.FragmentTransaction$Op> r2 = r3.mOps
            java.lang.Object r2 = r2.get(r0)
            androidx.fragment.app.FragmentTransaction$Op r2 = (androidx.fragment.app.FragmentTransaction.Op) r2
            addToFirstInLastOut(r3, r2, r4, r1, r5)
            int r0 = r0 + (-1)
            goto L1a
        L2a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.calculatePopFragments(androidx.fragment.app.BackStackRecord, android.util.SparseArray, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean supportsTransition() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.fragment.app.FragmentTransitionImpl r0 = androidx.fragment.app.FragmentTransition.PLATFORM_IMPL
            if (r0 != 0) goto L10
            androidx.fragment.app.FragmentTransitionImpl r0 = androidx.fragment.app.FragmentTransition.SUPPORT_IMPL
            if (r0 == 0) goto Le
            goto L10
        Le:
            r0 = 0
            goto L11
        L10:
            r0 = 1
        L11:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.supportsTransition():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void addToFirstInLastOut(androidx.fragment.app.BackStackRecord r8, androidx.fragment.app.FragmentTransaction.Op r9, android.util.SparseArray<androidx.fragment.app.FragmentTransition.FragmentContainerTransition> r10, boolean r11, boolean r12) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.addToFirstInLastOut(androidx.fragment.app.BackStackRecord, androidx.fragment.app.FragmentTransaction$Op, android.util.SparseArray, boolean, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static androidx.fragment.app.FragmentTransition.FragmentContainerTransition ensureContainer(androidx.fragment.app.FragmentTransition.FragmentContainerTransition r1, android.util.SparseArray<androidx.fragment.app.FragmentTransition.FragmentContainerTransition> r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 != 0) goto Lf
            androidx.fragment.app.FragmentTransition$FragmentContainerTransition r1 = new androidx.fragment.app.FragmentTransition$FragmentContainerTransition
            r1.<init>()
            r2.put(r3, r1)
        Lf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.ensureContainer(androidx.fragment.app.FragmentTransition$FragmentContainerTransition, android.util.SparseArray, int):androidx.fragment.app.FragmentTransition$FragmentContainerTransition");
    }

    static class FragmentContainerTransition {
        public Fragment firstOut;
        public boolean firstOutIsPop;
        public BackStackRecord firstOutTransaction;
        public Fragment lastIn;
        public boolean lastInIsPop;
        public BackStackRecord lastInTransaction;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        FragmentContainerTransition() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.FragmentContainerTransition.<init>():void");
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
    private FragmentTransition() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentTransition.<init>():void");
    }
}
