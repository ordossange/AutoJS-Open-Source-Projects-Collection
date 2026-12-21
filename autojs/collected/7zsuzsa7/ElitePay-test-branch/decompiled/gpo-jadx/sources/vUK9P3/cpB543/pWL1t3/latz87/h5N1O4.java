package vUK9P3.cpB543.pWL1t3.latz87;

import androidx.core.app.ActivityCompat;

/* JADX INFO: loaded from: classes.dex */
public class h5N1O4 {
    public static final int SETTINGS_REQ_CODE = 16061;
    private int mNegativeButtonText;
    private String[] mPermissions;
    private int mPositiveButtonText;
    private String mRationale;
    private int mRequestCode;
    private Object object;

    public interface cwnSl9 extends ActivityCompat.OnRequestPermissionsResultCallback {
        void onEasyPermissionDenied(int i, String... strArr);

        void onEasyPermissionGranted(int i, String... strArr);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private h5N1O4(java.lang.Object r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 17039370(0x104000a, float:2.42446E-38)
            r1.mPositiveButtonText = r0
            r0 = 17039360(0x1040000, float:2.424457E-38)
            r1.mNegativeButtonText = r0
            r1.object = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.<init>(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void fjNXp5(java.lang.Object r1, java.lang.String[] r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            jsMMo4(r1)
            boolean r0 = r1 instanceof android.app.Activity
            if (r0 == 0) goto L12
            android.app.Activity r1 = (android.app.Activity) r1
            androidx.core.app.ActivityCompat.requestPermissions(r1, r2, r3)
            goto L25
        L12:
            boolean r0 = r1 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L1c
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
            r1.requestPermissions(r2, r3)
            goto L25
        L1c:
            boolean r0 = r1 instanceof android.app.Fragment
            if (r0 == 0) goto L25
            android.app.Fragment r1 = (android.app.Fragment) r1
            r1.requestPermissions(r2, r3)
        L25:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.fjNXp5(java.lang.Object, java.lang.String[], int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean gBtci2(java.lang.Object r4, java.lang.String r5, java.lang.String... r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.length
            r1 = 0
            r2 = r1
        L8:
            if (r2 >= r0) goto L29
            r3 = r6[r2]
            boolean r3 = vUK9P3.cpB543.pWL1t3.latz87.hdXYX5.shouldShowRequestPermissionRationale(r4, r3)
            if (r3 != 0) goto L26
            android.app.Activity r4 = vUK9P3.cpB543.pWL1t3.latz87.hdXYX5.getActivity(r4)
            r6 = 1
            if (r4 != 0) goto L1a
            return r6
        L1a:
            vUK9P3.cpB543.pWL1t3.ieuHR3.zMkD31 r0 = new vUK9P3.cpB543.pWL1t3.ieuHR3.zMkD31
            r0.<init>(r4)
            r0.setSettingContent(r5)
            r0.show()
            return r6
        L26:
            int r2 = r2 + 1
            goto L8
        L29:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.gBtci2(java.lang.Object, java.lang.String, java.lang.String[]):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void jsMMo4(java.lang.Object r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1 instanceof androidx.fragment.app.Fragment
            if (r0 != 0) goto L1e
            boolean r0 = r1 instanceof android.app.Activity
            if (r0 != 0) goto L1e
            boolean r0 = r1 instanceof android.app.Fragment
            if (r0 == 0) goto L12
            goto L1e
        L12:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "nhn"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r1.<init>(r0)
            throw r1
        L1e:
            boolean r1 = r1 instanceof vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.cwnSl9
            if (r1 == 0) goto L23
            return
        L23:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "nhD"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.jsMMo4(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean mLDGr0(android.content.Context r5, java.lang.String... r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = vUK9P3.cpB543.pWL1t3.latz87.hdXYX5.drcAt4()
            r1 = 1
            if (r0 != 0) goto Ld
            return r1
        Ld:
            if (r6 == 0) goto L24
            int r0 = r6.length
            if (r0 != 0) goto L13
            goto L24
        L13:
            int r0 = r6.length
            r2 = 0
            r3 = r2
        L16:
            if (r3 >= r0) goto L24
            r4 = r6[r3]
            int r4 = androidx.core.content.ContextCompat.checkSelfPermission(r5, r4)
            if (r4 != 0) goto L23
            int r3 = r3 + 1
            goto L16
        L23:
            return r2
        L24:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.mLDGr0(android.content.Context, java.lang.String[]):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean nflYK2(android.content.Context r7, java.lang.String... r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = vUK9P3.cpB543.pWL1t3.latz87.hdXYX5.drcAt4()
            r1 = 1
            if (r0 != 0) goto Ld
            return r1
        Ld:
            if (r8 == 0) goto L3b
            int r0 = r8.length
            if (r0 != 0) goto L13
            goto L3b
        L13:
            int r0 = r8.length
            r2 = 0
            r3 = r2
        L16:
            if (r3 >= r0) goto L3b
            r4 = r8[r3]
            int r5 = androidx.core.content.ContextCompat.checkSelfPermission(r7, r4)
            r6 = -1
            if (r5 != r6) goto L22
            return r2
        L22:
            java.lang.String r4 = androidx.core.app.AppOpsManagerCompat.permissionToOp(r4)
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 == 0) goto L2d
            goto L38
        L2d:
            java.lang.String r5 = r7.getPackageName()
            int r4 = androidx.core.app.AppOpsManagerCompat.noteProxyOp(r7, r4, r5)
            if (r4 == 0) goto L38
            return r2
        L38:
            int r3 = r3 + 1
            goto L16
        L3b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.nflYK2(android.content.Context, java.lang.String[]):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void nhC099(java.lang.Object r2, android.content.Intent r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2 instanceof android.app.Activity
            r1 = 16061(0x3ebd, float:2.2506E-41)
            if (r0 == 0) goto L11
            android.app.Activity r2 = (android.app.Activity) r2
            r2.startActivityForResult(r3, r1)
            goto L24
        L11:
            boolean r0 = r2 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L1b
            androidx.fragment.app.Fragment r2 = (androidx.fragment.app.Fragment) r2
            r2.startActivityForResult(r3, r1)
            goto L24
        L1b:
            boolean r0 = r2 instanceof android.app.Fragment
            if (r0 == 0) goto L24
            android.app.Fragment r2 = (android.app.Fragment) r2
            r2.startActivityForResult(r3, r1)
        L24:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.nhC099(java.lang.Object, android.content.Intent):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void onRequestPermissionsResult(java.lang.Object r3, int r4, java.lang.String[] r5, int[] r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            jsMMo4(r3)
            vUK9P3.cpB543.pWL1t3.latz87.h5N1O4$cwnSl9 r3 = (vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.cwnSl9) r3
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
        L10:
            int r2 = r6.length
            if (r1 >= r2) goto L1f
            r2 = r6[r1]
            if (r2 == 0) goto L1c
            r2 = r5[r1]
            r0.add(r2)
        L1c:
            int r1 = r1 + 1
            goto L10
        L1f:
            boolean r6 = vUK9P3.cpB543.pWL1t3.latz87.hdXYX5.isEmpty(r0)
            if (r6 == 0) goto L29
            r3.onEasyPermissionGranted(r4, r5)
            goto L38
        L29:
            int r5 = r0.size()
            java.lang.String[] r5 = new java.lang.String[r5]
            java.lang.Object[] r5 = r0.toArray(r5)
            java.lang.String[] r5 = (java.lang.String[]) r5
            r3.onEasyPermissionDenied(r4, r5)
        L38:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.onRequestPermissionsResult(java.lang.Object, int, java.lang.String[], int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void requestPermissions(java.lang.Object r3, java.lang.String r4, int r5, int r6, int r7, java.lang.String... r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            jsMMo4(r3)
            r4 = r3
            vUK9P3.cpB543.pWL1t3.latz87.h5N1O4$cwnSl9 r4 = (vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.cwnSl9) r4
            boolean r5 = vUK9P3.cpB543.pWL1t3.latz87.hdXYX5.drcAt4()
            if (r5 != 0) goto L15
            r4.onEasyPermissionGranted(r7, r8)
            return
        L15:
            android.app.Activity r5 = vUK9P3.cpB543.pWL1t3.latz87.hdXYX5.getActivity(r3)
            java.util.List r5 = vUK9P3.cpB543.pWL1t3.latz87.hdXYX5.jDRK50(r5, r8)
            if (r5 != 0) goto L20
            return
        L20:
            java.util.Iterator r6 = r5.iterator()
            r0 = 0
        L25:
            r1 = r0
        L26:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L3c
            java.lang.Object r2 = r6.next()
            java.lang.String r2 = (java.lang.String) r2
            if (r1 != 0) goto L3a
            boolean r1 = vUK9P3.cpB543.pWL1t3.latz87.hdXYX5.shouldShowRequestPermissionRationale(r3, r2)
            if (r1 == 0) goto L25
        L3a:
            r1 = 1
            goto L26
        L3c:
            boolean r6 = vUK9P3.cpB543.pWL1t3.latz87.hdXYX5.isEmpty(r5)
            if (r6 == 0) goto L46
            r4.onEasyPermissionGranted(r7, r8)
            goto L62
        L46:
            int r4 = r5.size()
            java.lang.String[] r4 = new java.lang.String[r4]
            java.lang.Object[] r4 = r5.toArray(r4)
            java.lang.String[] r4 = (java.lang.String[]) r4
            if (r1 == 0) goto L5f
            android.app.Activity r5 = vUK9P3.cpB543.pWL1t3.latz87.hdXYX5.getActivity(r3)
            if (r5 != 0) goto L5b
            return
        L5b:
            fjNXp5(r3, r4, r7)
            goto L62
        L5f:
            fjNXp5(r3, r4, r7)
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.requestPermissions(java.lang.Object, java.lang.String, int, int, int, java.lang.String[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void requestPermissions(java.lang.Object r6, java.lang.String r7, int r8, java.lang.String... r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 17039370(0x104000a, float:2.42446E-38)
            r3 = 17039360(0x1040000, float:2.424457E-38)
            r0 = r6
            r1 = r7
            r4 = r8
            r5 = r9
            requestPermissions(r0, r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.requestPermissions(java.lang.Object, java.lang.String, int, java.lang.String[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.cpB543.pWL1t3.latz87.h5N1O4 with(android.app.Activity r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.latz87.h5N1O4 r0 = new vUK9P3.cpB543.pWL1t3.latz87.h5N1O4
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.with(android.app.Activity):vUK9P3.cpB543.pWL1t3.latz87.h5N1O4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.cpB543.pWL1t3.latz87.h5N1O4 with(androidx.fragment.app.Fragment r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.latz87.h5N1O4 r0 = new vUK9P3.cpB543.pWL1t3.latz87.h5N1O4
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.with(androidx.fragment.app.Fragment):vUK9P3.cpB543.pWL1t3.latz87.h5N1O4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.cpB543.pWL1t3.latz87.h5N1O4 addRequestCode(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mRequestCode = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.addRequestCode(int):vUK9P3.cpB543.pWL1t3.latz87.h5N1O4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.cpB543.pWL1t3.latz87.h5N1O4 nagativeButtonText(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mNegativeButtonText = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.nagativeButtonText(int):vUK9P3.cpB543.pWL1t3.latz87.h5N1O4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.cpB543.pWL1t3.latz87.h5N1O4 permissions(java.lang.String... r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mPermissions = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.permissions(java.lang.String[]):vUK9P3.cpB543.pWL1t3.latz87.h5N1O4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.cpB543.pWL1t3.latz87.h5N1O4 positveButtonText(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mPositiveButtonText = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.positveButtonText(int):vUK9P3.cpB543.pWL1t3.latz87.h5N1O4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.cpB543.pWL1t3.latz87.h5N1O4 rationale(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mRationale = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.rationale(java.lang.String):vUK9P3.cpB543.pWL1t3.latz87.h5N1O4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void request() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r6.object
            java.lang.String r1 = r6.mRationale
            int r2 = r6.mPositiveButtonText
            int r3 = r6.mNegativeButtonText
            int r4 = r6.mRequestCode
            java.lang.String[] r5 = r6.mPermissions
            requestPermissions(r0, r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.request():void");
    }
}
