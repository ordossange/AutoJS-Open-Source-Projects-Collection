package androidx.transition;

import android.view.View;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
class GhostViewPlatform implements GhostView {
    private static final String TAG = "GhostViewApi21";
    private static Method sAddGhostMethod;
    private static boolean sAddGhostMethodFetched;
    private static Class<?> sGhostViewClass;
    private static boolean sGhostViewClassFetched;
    private static Method sRemoveGhostMethod;
    private static boolean sRemoveGhostMethodFetched;
    private final View mGhostView;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.GhostView
    public void reserveEndViewTransition(android.view.ViewGroup r2, android.view.View r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewPlatform.reserveEndViewTransition(android.view.ViewGroup, android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static androidx.transition.GhostView addGhost(android.view.View r3, android.view.ViewGroup r4, android.graphics.Matrix r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            fetchAddGhostMethod()
            java.lang.reflect.Method r0 = androidx.transition.GhostViewPlatform.sAddGhostMethod
            r1 = 0
            if (r0 == 0) goto L28
            androidx.transition.GhostViewPlatform r2 = new androidx.transition.GhostViewPlatform     // Catch: java.lang.reflect.InvocationTargetException -> L1d java.lang.IllegalAccessException -> L28
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4, r5}     // Catch: java.lang.reflect.InvocationTargetException -> L1d java.lang.IllegalAccessException -> L28
            java.lang.Object r3 = r0.invoke(r1, r3)     // Catch: java.lang.reflect.InvocationTargetException -> L1d java.lang.IllegalAccessException -> L28
            android.view.View r3 = (android.view.View) r3     // Catch: java.lang.reflect.InvocationTargetException -> L1d java.lang.IllegalAccessException -> L28
            r2.<init>(r3)     // Catch: java.lang.reflect.InvocationTargetException -> L1d java.lang.IllegalAccessException -> L28
            return r2
        L1d:
            r3 = move-exception
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.Throwable r3 = r3.getCause()
            r4.<init>(r3)
            throw r4
        L28:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewPlatform.addGhost(android.view.View, android.view.ViewGroup, android.graphics.Matrix):androidx.transition.GhostView");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void removeGhost(android.view.View r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            fetchRemoveGhostMethod()
            java.lang.reflect.Method r0 = androidx.transition.GhostViewPlatform.sRemoveGhostMethod
            if (r0 == 0) goto L20
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.reflect.InvocationTargetException -> L15 java.lang.IllegalAccessException -> L20
            r1 = 0
            r0.invoke(r1, r2)     // Catch: java.lang.reflect.InvocationTargetException -> L15 java.lang.IllegalAccessException -> L20
            goto L20
        L15:
            r2 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.Throwable r2 = r2.getCause()
            r0.<init>(r2)
            throw r0
        L20:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewPlatform.removeGhost(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private GhostViewPlatform(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.mGhostView = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewPlatform.<init>(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.transition.GhostView
    public void setVisibility(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r1.mGhostView
            r0.setVisibility(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewPlatform.setVisibility(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void fetchGhostViewClass() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = androidx.transition.GhostViewPlatform.sGhostViewClassFetched
            if (r0 != 0) goto L1d
            java.lang.String r0 = "android.view.GhostView"
            java.lang.Class r0 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r0)     // Catch: java.lang.ClassNotFoundException -> L12
            androidx.transition.GhostViewPlatform.sGhostViewClass = r0     // Catch: java.lang.ClassNotFoundException -> L12
            goto L1a
        L12:
            r0 = move-exception
            java.lang.String r1 = "GhostViewApi21"
            java.lang.String r2 = "Failed to retrieve GhostView class"
            android.util.Log.i(r1, r2, r0)
        L1a:
            r0 = 1
            androidx.transition.GhostViewPlatform.sGhostViewClassFetched = r0
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewPlatform.fetchGhostViewClass():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void fetchAddGhostMethod() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = androidx.transition.GhostViewPlatform.sAddGhostMethodFetched
            if (r0 != 0) goto L36
            r0 = 1
            fetchGhostViewClass()     // Catch: java.lang.NoSuchMethodException -> L2c
            java.lang.Class<?> r1 = androidx.transition.GhostViewPlatform.sGhostViewClass     // Catch: java.lang.NoSuchMethodException -> L2c
            java.lang.String r2 = "addGhost"
            r3 = 3
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch: java.lang.NoSuchMethodException -> L2c
            java.lang.Class<android.view.View> r4 = android.view.View.class
            r5 = 0
            r3[r5] = r4     // Catch: java.lang.NoSuchMethodException -> L2c
            java.lang.Class<android.view.ViewGroup> r4 = android.view.ViewGroup.class
            r3[r0] = r4     // Catch: java.lang.NoSuchMethodException -> L2c
            java.lang.Class<android.graphics.Matrix> r4 = android.graphics.Matrix.class
            r5 = 2
            r3[r5] = r4     // Catch: java.lang.NoSuchMethodException -> L2c
            java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.f6ISi2(r1, r2, r3)     // Catch: java.lang.NoSuchMethodException -> L2c
            androidx.transition.GhostViewPlatform.sAddGhostMethod = r1     // Catch: java.lang.NoSuchMethodException -> L2c
            r1.setAccessible(r0)     // Catch: java.lang.NoSuchMethodException -> L2c
            goto L34
        L2c:
            r1 = move-exception
            java.lang.String r2 = "GhostViewApi21"
            java.lang.String r3 = "Failed to retrieve addGhost method"
            android.util.Log.i(r2, r3, r1)
        L34:
            androidx.transition.GhostViewPlatform.sAddGhostMethodFetched = r0
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewPlatform.fetchAddGhostMethod():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void fetchRemoveGhostMethod() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = androidx.transition.GhostViewPlatform.sRemoveGhostMethodFetched
            if (r0 != 0) goto L2c
            r0 = 1
            fetchGhostViewClass()     // Catch: java.lang.NoSuchMethodException -> L22
            java.lang.Class<?> r1 = androidx.transition.GhostViewPlatform.sGhostViewClass     // Catch: java.lang.NoSuchMethodException -> L22
            java.lang.String r2 = "removeGhost"
            java.lang.Class[] r3 = new java.lang.Class[r0]     // Catch: java.lang.NoSuchMethodException -> L22
            java.lang.Class<android.view.View> r4 = android.view.View.class
            r5 = 0
            r3[r5] = r4     // Catch: java.lang.NoSuchMethodException -> L22
            java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.f6ISi2(r1, r2, r3)     // Catch: java.lang.NoSuchMethodException -> L22
            androidx.transition.GhostViewPlatform.sRemoveGhostMethod = r1     // Catch: java.lang.NoSuchMethodException -> L22
            r1.setAccessible(r0)     // Catch: java.lang.NoSuchMethodException -> L22
            goto L2a
        L22:
            r1 = move-exception
            java.lang.String r2 = "GhostViewApi21"
            java.lang.String r3 = "Failed to retrieve removeGhost method"
            android.util.Log.i(r2, r3, r1)
        L2a:
            androidx.transition.GhostViewPlatform.sRemoveGhostMethodFetched = r0
        L2c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewPlatform.fetchRemoveGhostMethod():void");
    }
}
