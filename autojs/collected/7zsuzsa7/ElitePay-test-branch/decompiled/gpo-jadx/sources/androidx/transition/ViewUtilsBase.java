package androidx.transition;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
class ViewUtilsBase {
    private static final String TAG = "ViewUtilsBase";
    private static final int VISIBILITY_MASK = 12;
    private static boolean sSetFrameFetched;
    private static Method sSetFrameMethod;
    private static Field sViewFlagsField;
    private static boolean sViewFlagsFieldFetched;
    private float[] mMatrixValues;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    ViewUtilsBase() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewUtilsBase.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTransitionAlpha(android.view.View r2, float r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = androidx.transition.R.id.save_non_transition_alpha
            java.lang.Object r0 = r2.getTag(r0)
            java.lang.Float r0 = (java.lang.Float) r0
            if (r0 == 0) goto L18
            float r0 = r0.floatValue()
            float r0 = r0 * r3
            r2.setAlpha(r0)
            goto L1b
        L18:
            r2.setAlpha(r3)
        L1b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewUtilsBase.setTransitionAlpha(android.view.View, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getTransitionAlpha(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = androidx.transition.R.id.save_non_transition_alpha
            java.lang.Object r0 = r2.getTag(r0)
            java.lang.Float r0 = (java.lang.Float) r0
            if (r0 == 0) goto L19
            float r2 = r2.getAlpha()
            float r0 = r0.floatValue()
            float r2 = r2 / r0
            return r2
        L19:
            float r2 = r2.getAlpha()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewUtilsBase.getTransitionAlpha(android.view.View):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void saveNonTransitionAlpha(android.view.View r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = androidx.transition.R.id.save_non_transition_alpha
            java.lang.Object r0 = r3.getTag(r0)
            if (r0 != 0) goto L1a
            int r0 = androidx.transition.R.id.save_non_transition_alpha
            float r1 = r3.getAlpha()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r3.setTag(r0, r1)
        L1a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewUtilsBase.saveNonTransitionAlpha(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void clearNonTransitionAlpha(android.view.View r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.getVisibility()
            if (r0 != 0) goto L11
            int r0 = androidx.transition.R.id.save_non_transition_alpha
            r1 = 0
            r3.setTag(r0, r1)
        L11:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewUtilsBase.clearNonTransitionAlpha(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void transformMatrixToGlobal(android.view.View r3, android.graphics.Matrix r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.ViewParent r0 = r3.getParent()
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L21
            android.view.View r0 = (android.view.View) r0
            r2.transformMatrixToGlobal(r0, r4)
            int r1 = r0.getScrollX()
            int r1 = -r1
            float r1 = (float) r1
            int r0 = r0.getScrollY()
            int r0 = -r0
            float r0 = (float) r0
            r4.preTranslate(r1, r0)
        L21:
            int r0 = r3.getLeft()
            float r0 = (float) r0
            int r1 = r3.getTop()
            float r1 = (float) r1
            r4.preTranslate(r0, r1)
            android.graphics.Matrix r3 = r3.getMatrix()
            boolean r0 = r3.isIdentity()
            if (r0 != 0) goto L3b
            r4.preConcat(r3)
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewUtilsBase.transformMatrixToGlobal(android.view.View, android.graphics.Matrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void transformMatrixToLocal(android.view.View r3, android.graphics.Matrix r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.ViewParent r0 = r3.getParent()
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L1f
            android.view.View r0 = (android.view.View) r0
            r2.transformMatrixToLocal(r0, r4)
            int r1 = r0.getScrollX()
            float r1 = (float) r1
            int r0 = r0.getScrollY()
            float r0 = (float) r0
            r4.postTranslate(r1, r0)
        L1f:
            int r0 = r3.getLeft()
            int r0 = -r0
            float r0 = (float) r0
            int r1 = r3.getTop()
            int r1 = -r1
            float r1 = (float) r1
            r4.postTranslate(r0, r1)
            android.graphics.Matrix r3 = r3.getMatrix()
            boolean r0 = r3.isIdentity()
            if (r0 != 0) goto L46
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            boolean r3 = r3.invert(r0)
            if (r3 == 0) goto L46
            r4.postConcat(r0)
        L46:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewUtilsBase.transformMatrixToLocal(android.view.View, android.graphics.Matrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setAnimationMatrix(android.view.View r10, android.graphics.Matrix r11) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = 2
            r2 = 0
            if (r11 == 0) goto L64
            boolean r3 = r11.isIdentity()
            if (r3 == 0) goto L12
            goto L64
        L12:
            float[] r3 = r9.mMatrixValues
            if (r3 != 0) goto L1c
            r3 = 9
            float[] r3 = new float[r3]
            r9.mMatrixValues = r3
        L1c:
            r11.getValues(r3)
            r11 = 3
            r11 = r3[r11]
            float r4 = r11 * r11
            float r0 = r0 - r4
            double r4 = (double) r0
            double r4 = java.lang.Math.sqrt(r4)
            float r0 = (float) r4
            r4 = 0
            r5 = r3[r4]
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 >= 0) goto L34
            r5 = -1
            goto L35
        L34:
            r5 = 1
        L35:
            float r5 = (float) r5
            float r0 = r0 * r5
            double r5 = (double) r11
            double r7 = (double) r0
            double r5 = java.lang.Math.atan2(r5, r7)
            double r5 = java.lang.Math.toDegrees(r5)
            float r11 = (float) r5
            r4 = r3[r4]
            float r4 = r4 / r0
            r5 = 4
            r5 = r3[r5]
            float r5 = r5 / r0
            r0 = r3[r1]
            r1 = 5
            r1 = r3[r1]
            r10.setPivotX(r2)
            r10.setPivotY(r2)
            r10.setTranslationX(r0)
            r10.setTranslationY(r1)
            r10.setRotation(r11)
            r10.setScaleX(r4)
            r10.setScaleY(r5)
            goto L85
        L64:
            int r11 = r10.getWidth()
            int r11 = r11 / r1
            float r11 = (float) r11
            r10.setPivotX(r11)
            int r11 = r10.getHeight()
            int r11 = r11 / r1
            float r11 = (float) r11
            r10.setPivotY(r11)
            r10.setTranslationX(r2)
            r10.setTranslationY(r2)
            r10.setScaleX(r0)
            r10.setScaleY(r0)
            r10.setRotation(r2)
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewUtilsBase.setAnimationMatrix(android.view.View, android.graphics.Matrix):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setLeftTopRightBottom(android.view.View r2, int r3, int r4, int r5, int r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.fetchSetFrame()
            java.lang.reflect.Method r0 = androidx.transition.ViewUtilsBase.sSetFrameMethod
            if (r0 == 0) goto L2f
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.reflect.InvocationTargetException -> L24 java.lang.IllegalAccessException -> L2f
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.reflect.InvocationTargetException -> L24 java.lang.IllegalAccessException -> L2f
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.reflect.InvocationTargetException -> L24 java.lang.IllegalAccessException -> L2f
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.reflect.InvocationTargetException -> L24 java.lang.IllegalAccessException -> L2f
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4, r5, r6}     // Catch: java.lang.reflect.InvocationTargetException -> L24 java.lang.IllegalAccessException -> L2f
            r0.invoke(r2, r3)     // Catch: java.lang.reflect.InvocationTargetException -> L24 java.lang.IllegalAccessException -> L2f
            goto L2f
        L24:
            r2 = move-exception
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.Throwable r2 = r2.getCause()
            r3.<init>(r2)
            throw r3
        L2f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewUtilsBase.setLeftTopRightBottom(android.view.View, int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTransitionVisibility(android.view.View r4, int r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = androidx.transition.ViewUtilsBase.sViewFlagsFieldFetched
            if (r0 != 0) goto L21
            r0 = 1
            java.lang.Class<android.view.View> r1 = android.view.View.class
            java.lang.String r2 = "mViewFlags"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r2)     // Catch: java.lang.NoSuchFieldException -> L18
            androidx.transition.ViewUtilsBase.sViewFlagsField = r1     // Catch: java.lang.NoSuchFieldException -> L18
            r1.setAccessible(r0)     // Catch: java.lang.NoSuchFieldException -> L18
            goto L1f
        L18:
            java.lang.String r1 = "ViewUtilsBase"
            java.lang.String r2 = "fetchViewFlagsField: "
            android.util.Log.i(r1, r2)
        L1f:
            androidx.transition.ViewUtilsBase.sViewFlagsFieldFetched = r0
        L21:
            java.lang.reflect.Field r0 = androidx.transition.ViewUtilsBase.sViewFlagsField
            if (r0 == 0) goto L31
            int r0 = r0.getInt(r4)     // Catch: java.lang.IllegalAccessException -> L31
            java.lang.reflect.Field r1 = androidx.transition.ViewUtilsBase.sViewFlagsField     // Catch: java.lang.IllegalAccessException -> L31
            r0 = r0 & (-13)
            r5 = r5 | r0
            r1.setInt(r4, r5)     // Catch: java.lang.IllegalAccessException -> L31
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewUtilsBase.setTransitionVisibility(android.view.View, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void fetchSetFrame() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = androidx.transition.ViewUtilsBase.sSetFrameFetched
            if (r0 != 0) goto L38
            r0 = 1
            java.lang.Class<android.view.View> r1 = android.view.View.class
            java.lang.String r2 = "setFrame"
            r3 = 4
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch: java.lang.NoSuchMethodException -> L2e
            java.lang.Class r4 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> L2e
            r5 = 0
            r3[r5] = r4     // Catch: java.lang.NoSuchMethodException -> L2e
            java.lang.Class r4 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> L2e
            r3[r0] = r4     // Catch: java.lang.NoSuchMethodException -> L2e
            java.lang.Class r4 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> L2e
            r5 = 2
            r3[r5] = r4     // Catch: java.lang.NoSuchMethodException -> L2e
            java.lang.Class r4 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> L2e
            r5 = 3
            r3[r5] = r4     // Catch: java.lang.NoSuchMethodException -> L2e
            java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.f6ISi2(r1, r2, r3)     // Catch: java.lang.NoSuchMethodException -> L2e
            androidx.transition.ViewUtilsBase.sSetFrameMethod = r1     // Catch: java.lang.NoSuchMethodException -> L2e
            r1.setAccessible(r0)     // Catch: java.lang.NoSuchMethodException -> L2e
            goto L36
        L2e:
            r1 = move-exception
            java.lang.String r2 = "ViewUtilsBase"
            java.lang.String r3 = "Failed to retrieve setFrame method"
            android.util.Log.i(r2, r3, r1)
        L36:
            androidx.transition.ViewUtilsBase.sSetFrameFetched = r0
        L38:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewUtilsBase.fetchSetFrame():void");
    }
}
