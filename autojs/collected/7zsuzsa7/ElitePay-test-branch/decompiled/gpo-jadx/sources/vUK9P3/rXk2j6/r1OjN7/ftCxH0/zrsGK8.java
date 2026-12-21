package vUK9P3.rXk2j6.r1OjN7.ftCxH0;

import vUK9P3.rXk2j6.r1OjN7.scmFl8;

/* JADX INFO: compiled from: HuaweiNotchScreen.java */
/* JADX INFO: loaded from: classes2.dex */
public class zrsGK8 implements scmFl8 {
    public static final int FLAG_NOTCH_SUPPORT = 65536;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zrsGK8() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rXk2j6.r1OjN7.ftCxH0.zrsGK8.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void apgmP7(android.app.Activity r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.Window r6 = r6.getWindow()     // Catch: java.lang.Throwable -> L53
            android.view.WindowManager$LayoutParams r0 = r6.getAttributes()     // Catch: java.lang.Throwable -> L53
            java.lang.String r1 = "com.huawei.android.view.LayoutParamsEx"
            java.lang.Class r1 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r1)     // Catch: java.lang.Throwable -> L53
            r2 = 1
            java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L53
            java.lang.Class<android.view.WindowManager$LayoutParams> r4 = android.view.WindowManager.LayoutParams.class
            r5 = 0
            r3[r5] = r4     // Catch: java.lang.Throwable -> L53
            java.lang.reflect.Constructor r3 = r1.getConstructor(r3)     // Catch: java.lang.Throwable -> L53
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: java.lang.Throwable -> L53
            java.lang.Object r0 = r3.newInstance(r0)     // Catch: java.lang.Throwable -> L53
            java.lang.String r3 = "clearHwFlags"
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L53
            java.lang.Class r4 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> L53
            r2[r5] = r4     // Catch: java.lang.Throwable -> L53
            java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.getMethod(r1, r3, r2)     // Catch: java.lang.Throwable -> L53
            r2 = 65536(0x10000, float:9.1835E-41)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L53
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Throwable -> L53
            r1.invoke(r0, r2)     // Catch: java.lang.Throwable -> L53
            android.view.WindowManager r0 = r6.getWindowManager()     // Catch: java.lang.Throwable -> L53
            android.view.View r1 = r6.getDecorView()     // Catch: java.lang.Throwable -> L53
            android.view.View r6 = r6.getDecorView()     // Catch: java.lang.Throwable -> L53
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()     // Catch: java.lang.Throwable -> L53
            r0.updateViewLayout(r1, r6)     // Catch: java.lang.Throwable -> L53
        L53:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rXk2j6.r1OjN7.ftCxH0.zrsGK8.apgmP7(android.app.Activity):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.rXk2j6.r1OjN7.scmFl8
    public boolean hasNotch(android.app.Activity r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.ClassLoader r4 = r4.getClassLoader()     // Catch: java.lang.Throwable -> L24
            java.lang.String r1 = "com.huawei.android.util.HwNotchSizeUtil"
            java.lang.Class r4 = ucu082.hLCCf3.fsTFw1.loadClass(r4, r1)     // Catch: java.lang.Throwable -> L24
            java.lang.String r1 = "hasNotchInScreen"
            java.lang.Class[] r2 = new java.lang.Class[r0]     // Catch: java.lang.Throwable -> L24
            java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.getMethod(r4, r1, r2)     // Catch: java.lang.Throwable -> L24
            java.lang.Object[] r2 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L24
            java.lang.Object r4 = r1.invoke(r4, r2)     // Catch: java.lang.Throwable -> L24
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch: java.lang.Throwable -> L24
            boolean r0 = r4.booleanValue()     // Catch: java.lang.Throwable -> L24
        L24:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rXk2j6.r1OjN7.ftCxH0.zrsGK8.hasNotch(android.app.Activity):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.rXk2j6.r1OjN7.scmFl8
    public void setDisplayInNotch(android.app.Activity r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.Window r7 = r7.getWindow()     // Catch: java.lang.Throwable -> L53
            android.view.WindowManager$LayoutParams r0 = r7.getAttributes()     // Catch: java.lang.Throwable -> L53
            java.lang.String r1 = "com.huawei.android.view.LayoutParamsEx"
            java.lang.Class r1 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r1)     // Catch: java.lang.Throwable -> L53
            r2 = 1
            java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L53
            java.lang.Class<android.view.WindowManager$LayoutParams> r4 = android.view.WindowManager.LayoutParams.class
            r5 = 0
            r3[r5] = r4     // Catch: java.lang.Throwable -> L53
            java.lang.reflect.Constructor r3 = r1.getConstructor(r3)     // Catch: java.lang.Throwable -> L53
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: java.lang.Throwable -> L53
            java.lang.Object r0 = r3.newInstance(r0)     // Catch: java.lang.Throwable -> L53
            java.lang.String r3 = "addHwFlags"
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L53
            java.lang.Class r4 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> L53
            r2[r5] = r4     // Catch: java.lang.Throwable -> L53
            java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.getMethod(r1, r3, r2)     // Catch: java.lang.Throwable -> L53
            r2 = 65536(0x10000, float:9.1835E-41)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L53
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Throwable -> L53
            r1.invoke(r0, r2)     // Catch: java.lang.Throwable -> L53
            android.view.WindowManager r0 = r7.getWindowManager()     // Catch: java.lang.Throwable -> L53
            android.view.View r1 = r7.getDecorView()     // Catch: java.lang.Throwable -> L53
            android.view.View r7 = r7.getDecorView()     // Catch: java.lang.Throwable -> L53
            android.view.ViewGroup$LayoutParams r7 = r7.getLayoutParams()     // Catch: java.lang.Throwable -> L53
            r0.updateViewLayout(r1, r7)     // Catch: java.lang.Throwable -> L53
        L53:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rXk2j6.r1OjN7.ftCxH0.zrsGK8.setDisplayInNotch(android.app.Activity):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.rXk2j6.r1OjN7.scmFl8
    public void getNotchRect(android.app.Activity r5, vUK9P3.rXk2j6.r1OjN7.scmFl8.vzJrc4 r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.ClassLoader r0 = r5.getClassLoader()     // Catch: java.lang.Throwable -> L37
            java.lang.String r1 = "com.huawei.android.util.HwNotchSizeUtil"
            java.lang.Class r0 = ucu082.hLCCf3.fsTFw1.loadClass(r0, r1)     // Catch: java.lang.Throwable -> L37
            java.lang.String r1 = "getNotchSize"
            r2 = 0
            java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L37
            java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.getMethod(r0, r1, r3)     // Catch: java.lang.Throwable -> L37
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L37
            java.lang.Object r0 = r1.invoke(r0, r3)     // Catch: java.lang.Throwable -> L37
            int[] r0 = (int[]) r0     // Catch: java.lang.Throwable -> L37
            int[] r0 = (int[]) r0     // Catch: java.lang.Throwable -> L37
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L37
            r1.<init>()     // Catch: java.lang.Throwable -> L37
            r2 = r0[r2]     // Catch: java.lang.Throwable -> L37
            r3 = 1
            r0 = r0[r3]     // Catch: java.lang.Throwable -> L37
            android.graphics.Rect r5 = vUK9P3.rXk2j6.r1OjN7.zQOAa7.yHOBe0.bwxKs9(r5, r2, r0)     // Catch: java.lang.Throwable -> L37
            r1.add(r5)     // Catch: java.lang.Throwable -> L37
            r6.onResult(r1)     // Catch: java.lang.Throwable -> L37
            goto L3b
        L37:
            r5 = 0
            r6.onResult(r5)
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rXk2j6.r1OjN7.ftCxH0.zrsGK8.getNotchRect(android.app.Activity, vUK9P3.rXk2j6.r1OjN7.scmFl8$vzJrc4):void");
    }
}
