package vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1;
import vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9;

/* JADX INFO: loaded from: classes2.dex */
public class bWj1G9 extends chPID1 implements tBaOJ1, InvocationHandler {
    private tbT9E9 mRefreshKernel;
    private Method mRequestDrawBackgroundForHeaderMethod;
    private Method mRequestNeedTouchEventWhenRefreshingMethod;
    private Method mRequestRemeasureHeightForHeaderMethod;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public bWj1G9(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.bWj1G9.<init>(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.lang.reflect.InvocationHandler
    public java.lang.Object invoke(java.lang.Object r3, java.lang.reflect.Method r4, java.lang.Object[] r5) throws java.lang.Throwable {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r0 = r2.mRefreshKernel
            if (r0 == 0) goto L4b
            java.lang.reflect.Method r0 = r2.mRequestDrawBackgroundForHeaderMethod
            boolean r0 = r4.equals(r0)
            r1 = 0
            if (r0 == 0) goto L20
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r0 = r2.mRefreshKernel
            r5 = r5[r1]
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r0.requestDrawBackgroundForFooter(r5)
            goto L4b
        L20:
            java.lang.reflect.Method r0 = r2.mRequestRemeasureHeightForHeaderMethod
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L2e
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r5 = r2.mRefreshKernel
            r5.requestRemeasureHeightForFooter()
            goto L4b
        L2e:
            java.lang.reflect.Method r0 = r2.mRequestNeedTouchEventWhenRefreshingMethod
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L44
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r0 = r2.mRefreshKernel
            r5 = r5[r1]
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r0.requestNeedTouchEventWhenLoading(r5)
            goto L4b
        L44:
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r0 = r2.mRefreshKernel
            java.lang.Object r5 = r4.invoke(r0, r5)
            goto L4c
        L4b:
            r5 = 0
        L4c:
            java.lang.Class r0 = r4.getReturnType()
            java.lang.Class<vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9> r1 = vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9.class
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L7d
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r5 = r2.mRefreshKernel
            if (r5 != 0) goto L7c
            java.lang.Class<vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9> r5 = vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9.class
            java.lang.Class r0 = r4.getDeclaringClass()
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L7c
            java.lang.reflect.Method r5 = r2.mRequestDrawBackgroundForHeaderMethod
            if (r5 != 0) goto L6f
            r2.mRequestDrawBackgroundForHeaderMethod = r4
            goto L7c
        L6f:
            java.lang.reflect.Method r5 = r2.mRequestRemeasureHeightForHeaderMethod
            if (r5 != 0) goto L76
            r2.mRequestRemeasureHeightForHeaderMethod = r4
            goto L7c
        L76:
            java.lang.reflect.Method r5 = r2.mRequestNeedTouchEventWhenRefreshingMethod
            if (r5 != 0) goto L7c
            r2.mRequestNeedTouchEventWhenRefreshingMethod = r4
        L7c:
            return r3
        L7d:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.bWj1G9.invoke(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.chPID1, vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.ocusI5
    public void onInitialized(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r5, int r6, int r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r4.mWrapperView
            boolean r0 = r0 instanceof vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.ocusI5
            if (r0 == 0) goto L32
            java.lang.Class<vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9> r0 = vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            r1 = 1
            java.lang.Class[] r1 = new java.lang.Class[r1]
            java.lang.Class<vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9> r2 = vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9.class
            r3 = 0
            r1[r3] = r2
            java.lang.Object r0 = java.lang.reflect.Proxy.newProxyInstance(r0, r1, r4)
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9 r0 = (vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9) r0
            r0.requestDrawBackgroundForHeader(r3)
            r0.requestRemeasureHeightForHeader()
            r0.requestNeedTouchEventWhenRefreshing(r3)
            r4.mRefreshKernel = r5
            android.view.View r5 = r4.mWrapperView
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.ocusI5 r5 = (vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.ocusI5) r5
            r5.onInitialized(r0, r6, r7)
            goto L43
        L32:
            android.view.View r6 = r4.mWrapperView
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            boolean r7 = r6 instanceof vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.cQUAx8
            if (r7 == 0) goto L43
            vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3$cQUAx8 r6 = (vUK9P3.kbFx02.y6gpA7.qCR497.kccVi3.cQUAx8) r6
            int r6 = r6.backgroundColor
            r5.requestDrawBackgroundForFooter(r6)
        L43:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.bWj1G9.onInitialized(vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tbT9E9, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1
    public boolean setNoMoreData(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r1.mWrapperView
            boolean r0 = r0 instanceof vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1
            if (r0 == 0) goto L12
            android.view.View r0 = r1.mWrapperView
            vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1 r0 = (vUK9P3.kbFx02.y6gpA7.qCR497.w8di73.tBaOJ1) r0
            r0.setNoMoreData(r2)
        L12:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.kbFx02.y6gpA7.qCR497.ftCxH0.bWj1G9.setNoMoreData(boolean):boolean");
    }
}
