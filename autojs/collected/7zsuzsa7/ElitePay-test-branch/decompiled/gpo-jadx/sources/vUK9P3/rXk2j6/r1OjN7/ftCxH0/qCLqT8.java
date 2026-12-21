package vUK9P3.rXk2j6.r1OjN7.ftCxH0;

import vUK9P3.rXk2j6.r1OjN7.scmFl8;

/* JADX INFO: compiled from: OppoNotchScreen.java */
/* JADX INFO: loaded from: classes2.dex */
public class qCLqT8 implements scmFl8 {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.rXk2j6.r1OjN7.scmFl8
    @java.lang.Deprecated
    public void setDisplayInNotch(android.app.Activity r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rXk2j6.r1OjN7.ftCxH0.qCLqT8.setDisplayInNotch(android.app.Activity):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public qCLqT8() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rXk2j6.r1OjN7.ftCxH0.qCLqT8.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String cv8z30() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "android.os.SystemProperties"
            java.lang.Class r0 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r0)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r1 = "get"
            r2 = 1
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L2a
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            r4 = 0
            r2[r4] = r3     // Catch: java.lang.Throwable -> L2a
            java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.getMethod(r0, r1, r2)     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r0 = r0.newInstance()     // Catch: java.lang.Throwable -> L2a
            java.lang.String r2 = "ro.oppo.screen.heteromorphism"
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r0 = r1.invoke(r0, r2)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L2a
            goto L30
        L2a:
            java.lang.String r0 = "Dnu7"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
        L30:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rXk2j6.r1OjN7.ftCxH0.qCLqT8.cv8z30():java.lang.String");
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
    public boolean hasNotch(android.app.Activity r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.pm.PackageManager r2 = r2.getPackageManager()     // Catch: java.lang.Throwable -> L10
            java.lang.String r0 = "com.oppo.feature.screen.heteromorphism"
            boolean r2 = r2.hasSystemFeature(r0)     // Catch: java.lang.Throwable -> L10
            goto L11
        L10:
            r2 = 0
        L11:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rXk2j6.r1OjN7.ftCxH0.qCLqT8.hasNotch(android.app.Activity):boolean");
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
    public void getNotchRect(android.app.Activity r6, vUK9P3.rXk2j6.r1OjN7.scmFl8.vzJrc4 r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Dnu8"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = cv8z30()     // Catch: java.lang.Throwable -> L92
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L92
            if (r2 != 0) goto L96
            java.lang.String r2 = ":"
            java.lang.String[] r1 = r1.split(r2)     // Catch: java.lang.Throwable -> L92
            r2 = 0
            r3 = r1[r2]     // Catch: java.lang.Throwable -> L92
            java.lang.String[] r3 = r3.split(r0)     // Catch: java.lang.Throwable -> L92
            r4 = 1
            r1 = r1[r4]     // Catch: java.lang.Throwable -> L92
            java.lang.String[] r0 = r1.split(r0)     // Catch: java.lang.Throwable -> L92
            boolean r6 = vUK9P3.rXk2j6.r1OjN7.zQOAa7.yHOBe0.isPortrait(r6)     // Catch: java.lang.Throwable -> L92
            if (r6 == 0) goto L58
            r6 = r3[r2]     // Catch: java.lang.Throwable -> L92
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L92
            int r6 = r6.intValue()     // Catch: java.lang.Throwable -> L92
            r1 = r3[r4]     // Catch: java.lang.Throwable -> L92
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L92
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> L92
            r2 = r0[r2]     // Catch: java.lang.Throwable -> L92
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L92
            int r2 = r2.intValue()     // Catch: java.lang.Throwable -> L92
            r0 = r0[r4]     // Catch: java.lang.Throwable -> L92
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L92
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L92
            goto L81
        L58:
            r6 = r3[r4]     // Catch: java.lang.Throwable -> L92
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L92
            int r6 = r6.intValue()     // Catch: java.lang.Throwable -> L92
            r1 = r3[r2]     // Catch: java.lang.Throwable -> L92
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L92
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> L92
            r3 = r0[r4]     // Catch: java.lang.Throwable -> L92
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L92
            int r3 = r3.intValue()     // Catch: java.lang.Throwable -> L92
            r0 = r0[r2]     // Catch: java.lang.Throwable -> L92
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L92
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L92
            r2 = r3
        L81:
            android.graphics.Rect r3 = new android.graphics.Rect     // Catch: java.lang.Throwable -> L92
            r3.<init>(r6, r1, r2, r0)     // Catch: java.lang.Throwable -> L92
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L92
            r6.<init>()     // Catch: java.lang.Throwable -> L92
            r6.add(r3)     // Catch: java.lang.Throwable -> L92
            r7.onResult(r6)     // Catch: java.lang.Throwable -> L92
            goto L96
        L92:
            r6 = 0
            r7.onResult(r6)
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.rXk2j6.r1OjN7.ftCxH0.qCLqT8.getNotchRect(android.app.Activity, vUK9P3.rXk2j6.r1OjN7.scmFl8$vzJrc4):void");
    }
}
