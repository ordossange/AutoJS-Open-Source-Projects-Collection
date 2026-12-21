package androidx.transition;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
class CanvasUtils {
    private static Method sInorderBarrierMethod;
    private static boolean sOrderMethodsFetched;
    private static Method sReorderBarrierMethod;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void enableZ(android.graphics.Canvas r5, boolean r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto L15
            if (r6 == 0) goto L11
            r5.enableZ()
            goto L65
        L11:
            r5.disableZ()
            goto L65
        L15:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 == r1) goto L66
            boolean r0 = androidx.transition.CanvasUtils.sOrderMethodsFetched
            r1 = 0
            if (r0 != 0) goto L41
            r0 = 1
            java.lang.Class<android.graphics.Canvas> r2 = android.graphics.Canvas.class
            java.lang.String r3 = "insertReorderBarrier"
            java.lang.Class[] r4 = new java.lang.Class[r1]     // Catch: java.lang.NoSuchMethodException -> L3f
            java.lang.reflect.Method r2 = ucu082.y1W6L6.hAAsG3.f6ISi2(r2, r3, r4)     // Catch: java.lang.NoSuchMethodException -> L3f
            androidx.transition.CanvasUtils.sReorderBarrierMethod = r2     // Catch: java.lang.NoSuchMethodException -> L3f
            r2.setAccessible(r0)     // Catch: java.lang.NoSuchMethodException -> L3f
            java.lang.Class<android.graphics.Canvas> r2 = android.graphics.Canvas.class
            java.lang.String r3 = "insertInorderBarrier"
            java.lang.Class[] r4 = new java.lang.Class[r1]     // Catch: java.lang.NoSuchMethodException -> L3f
            java.lang.reflect.Method r2 = ucu082.y1W6L6.hAAsG3.f6ISi2(r2, r3, r4)     // Catch: java.lang.NoSuchMethodException -> L3f
            androidx.transition.CanvasUtils.sInorderBarrierMethod = r2     // Catch: java.lang.NoSuchMethodException -> L3f
            r2.setAccessible(r0)     // Catch: java.lang.NoSuchMethodException -> L3f
        L3f:
            androidx.transition.CanvasUtils.sOrderMethodsFetched = r0
        L41:
            if (r6 == 0) goto L4f
            java.lang.reflect.Method r0 = androidx.transition.CanvasUtils.sReorderBarrierMethod     // Catch: java.lang.reflect.InvocationTargetException -> L4d java.lang.IllegalAccessException -> L65
            if (r0 == 0) goto L4f
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch: java.lang.reflect.InvocationTargetException -> L4d java.lang.IllegalAccessException -> L65
            r0.invoke(r5, r2)     // Catch: java.lang.reflect.InvocationTargetException -> L4d java.lang.IllegalAccessException -> L65
            goto L4f
        L4d:
            r5 = move-exception
            goto L5b
        L4f:
            if (r6 != 0) goto L65
            java.lang.reflect.Method r6 = androidx.transition.CanvasUtils.sInorderBarrierMethod     // Catch: java.lang.reflect.InvocationTargetException -> L4d java.lang.IllegalAccessException -> L65
            if (r6 == 0) goto L65
            java.lang.Object[] r0 = new java.lang.Object[r1]     // Catch: java.lang.reflect.InvocationTargetException -> L4d java.lang.IllegalAccessException -> L65
            r6.invoke(r5, r0)     // Catch: java.lang.reflect.InvocationTargetException -> L4d java.lang.IllegalAccessException -> L65
            goto L65
        L5b:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            java.lang.Throwable r5 = r5.getCause()
            r6.<init>(r5)
            throw r6
        L65:
            return
        L66:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "This method doesn't work on Pie!"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.CanvasUtils.enableZ(android.graphics.Canvas, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private CanvasUtils() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.CanvasUtils.<init>():void");
    }
}
