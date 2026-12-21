package com.google.zxing.integration.android;

import android.app.Activity;
import android.app.Fragment;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class IntentIntegrator {
    public static final Collection<String> ALL_CODE_TYPES;
    public static final String CODE_128 = "CODE_128";
    public static final String CODE_39 = "CODE_39";
    public static final String CODE_93 = "CODE_93";
    public static final String DATA_MATRIX = "DATA_MATRIX";
    public static final String EAN_13 = "EAN_13";
    public static final String EAN_8 = "EAN_8";
    public static final String ITF = "ITF";
    public static final Collection<String> ONE_D_CODE_TYPES;
    public static final String PDF_417 = "PDF_417";
    public static final Collection<String> PRODUCT_CODE_TYPES;
    public static final String QR_CODE = "QR_CODE";
    public static final int REQUEST_CODE = 49374;
    public static final String RSS_14 = "RSS_14";
    public static final String RSS_EXPANDED = "RSS_EXPANDED";
    private static final String TAG = "IntentIntegrator";
    public static final String UPC_A = "UPC_A";
    public static final String UPC_E = "UPC_E";
    private final Activity activity;
    private Class<?> captureActivity;
    private Collection<String> desiredBarcodeFormats;
    private Fragment fragment;
    private final Map<String, Object> moreExtras;
    private int requestCode;
    private androidx.fragment.app.Fragment supportFragment;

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
            r0 = 5
            java.lang.String[] r1 = new java.lang.String[r0]
            r2 = 0
            java.lang.String r3 = "UPC_A"
            r1[r2] = r3
            r4 = 1
            java.lang.String r5 = "UPC_E"
            r1[r4] = r5
            r6 = 2
            java.lang.String r7 = "EAN_8"
            r1[r6] = r7
            r8 = 3
            java.lang.String r9 = "EAN_13"
            r1[r8] = r9
            r10 = 4
            java.lang.String r11 = "RSS_14"
            r1[r10] = r11
            java.util.List r1 = list(r1)
            com.google.zxing.integration.android.IntentIntegrator.PRODUCT_CODE_TYPES = r1
            r1 = 11
            java.lang.String[] r1 = new java.lang.String[r1]
            r1[r2] = r3
            r1[r4] = r5
            r1[r6] = r7
            r1[r8] = r9
            r1[r10] = r11
            java.lang.String r2 = "CODE_39"
            r1[r0] = r2
            r0 = 6
            java.lang.String r2 = "CODE_93"
            r1[r0] = r2
            r0 = 7
            java.lang.String r2 = "CODE_128"
            r1[r0] = r2
            r0 = 8
            java.lang.String r2 = "ITF"
            r1[r0] = r2
            r0 = 9
            r1[r0] = r11
            r0 = 10
            java.lang.String r2 = "RSS_EXPANDED"
            r1[r0] = r2
            java.util.List r0 = list(r1)
            com.google.zxing.integration.android.IntentIntegrator.ONE_D_CODE_TYPES = r0
            r0 = 0
            com.google.zxing.integration.android.IntentIntegrator.ALL_CODE_TYPES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected java.lang.Class<?> getDefaultCaptureActivity() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.journeyapps.barcodescanner.CaptureActivity> r0 = com.journeyapps.barcodescanner.CaptureActivity.class
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.getDefaultCaptureActivity():java.lang.Class");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public IntentIntegrator(android.app.Activity r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r1 = 3
            r0.<init>(r1)
            r2.moreExtras = r0
            r0 = 49374(0xc0de, float:6.9188E-41)
            r2.requestCode = r0
            r2.activity = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.<init>(android.app.Activity):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.Class<?> getCaptureActivity() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<?> r0 = r1.captureActivity
            if (r0 != 0) goto Lf
            java.lang.Class r0 = r1.getDefaultCaptureActivity()
            r1.captureActivity = r0
        Lf:
            java.lang.Class<?> r0 = r1.captureActivity
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.getCaptureActivity():java.lang.Class");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.integration.android.IntentIntegrator setCaptureActivity(java.lang.Class<?> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.captureActivity = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.setCaptureActivity(java.lang.Class):com.google.zxing.integration.android.IntentIntegrator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.integration.android.IntentIntegrator setRequestCode(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 <= 0) goto Lf
            r0 = 65535(0xffff, float:9.1834E-41)
            if (r2 > r0) goto Lf
            r1.requestCode = r2
            return r1
        Lf:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "requestCode out of range"
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.setRequestCode(int):com.google.zxing.integration.android.IntentIntegrator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.integration.android.IntentIntegrator forSupportFragment(androidx.fragment.app.Fragment r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.integration.android.IntentIntegrator r0 = new com.google.zxing.integration.android.IntentIntegrator
            androidx.fragment.app.FragmentActivity r1 = r2.getActivity()
            r0.<init>(r1)
            r0.supportFragment = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.forSupportFragment(androidx.fragment.app.Fragment):com.google.zxing.integration.android.IntentIntegrator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.integration.android.IntentIntegrator forFragment(android.app.Fragment r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.zxing.integration.android.IntentIntegrator r0 = new com.google.zxing.integration.android.IntentIntegrator
            android.app.Activity r1 = r2.getActivity()
            r0.<init>(r1)
            r0.fragment = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.forFragment(android.app.Fragment):com.google.zxing.integration.android.IntentIntegrator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.Map<java.lang.String, ?> getMoreExtras() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.String, java.lang.Object> r0 = r1.moreExtras
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.getMoreExtras():java.util.Map");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final com.google.zxing.integration.android.IntentIntegrator addExtra(java.lang.String r2, java.lang.Object r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.String, java.lang.Object> r0 = r1.moreExtras
            r0.put(r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.addExtra(java.lang.String, java.lang.Object):com.google.zxing.integration.android.IntentIntegrator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final com.google.zxing.integration.android.IntentIntegrator setPrompt(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto Lc
            java.lang.String r0 = "PROMPT_MESSAGE"
            r1.addExtra(r0, r2)
        Lc:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.setPrompt(java.lang.String):com.google.zxing.integration.android.IntentIntegrator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.integration.android.IntentIntegrator setOrientationLocked(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "SCAN_ORIENTATION_LOCKED"
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.addExtra(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.setOrientationLocked(boolean):com.google.zxing.integration.android.IntentIntegrator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.integration.android.IntentIntegrator setCameraId(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 < 0) goto L10
            java.lang.String r0 = "SCAN_CAMERA_ID"
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.addExtra(r0, r2)
        L10:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.setCameraId(int):com.google.zxing.integration.android.IntentIntegrator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.integration.android.IntentIntegrator setTorchEnabled(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "TORCH_ENABLED"
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.addExtra(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.setTorchEnabled(boolean):com.google.zxing.integration.android.IntentIntegrator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.integration.android.IntentIntegrator setBeepEnabled(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "BEEP_ENABLED"
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.addExtra(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.setBeepEnabled(boolean):com.google.zxing.integration.android.IntentIntegrator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.integration.android.IntentIntegrator setBarcodeImageEnabled(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "BARCODE_IMAGE_ENABLED"
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.addExtra(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.setBarcodeImageEnabled(boolean):com.google.zxing.integration.android.IntentIntegrator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.integration.android.IntentIntegrator setDesiredBarcodeFormats(java.util.Collection<java.lang.String> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.desiredBarcodeFormats = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.setDesiredBarcodeFormats(java.util.Collection):com.google.zxing.integration.android.IntentIntegrator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.integration.android.IntentIntegrator setDesiredBarcodeFormats(java.lang.String... r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r2 = java.util.Arrays.asList(r2)
            r1.desiredBarcodeFormats = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.setDesiredBarcodeFormats(java.lang.String[]):com.google.zxing.integration.android.IntentIntegrator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void initiateScan() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Intent r0 = r2.createScanIntent()
            int r1 = r2.requestCode
            r2.startActivityForResult(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.initiateScan():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.zxing.integration.android.IntentIntegrator setTimeout(long r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "TIMEOUT"
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r1.addExtra(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.setTimeout(long):com.google.zxing.integration.android.IntentIntegrator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.content.Intent createScanIntent() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Intent r0 = new android.content.Intent
            android.app.Activity r1 = r5.activity
            java.lang.Class r2 = r5.getCaptureActivity()
            r0.<init>(r1, r2)
            java.lang.String r1 = "com.google.zxing.client.android.SCAN"
            r0.setAction(r1)
            java.util.Collection<java.lang.String> r1 = r5.desiredBarcodeFormats
            if (r1 == 0) goto L48
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.util.Collection<java.lang.String> r2 = r5.desiredBarcodeFormats
            java.util.Iterator r2 = r2.iterator()
        L24:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L3f
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            int r4 = r1.length()
            if (r4 <= 0) goto L3b
            r4 = 44
            r1.append(r4)
        L3b:
            r1.append(r3)
            goto L24
        L3f:
            java.lang.String r2 = "SCAN_FORMATS"
            java.lang.String r1 = r1.toString()
            r0.putExtra(r2, r1)
        L48:
            r1 = 67108864(0x4000000, float:1.5046328E-36)
            r0.addFlags(r1)
            r1 = 524288(0x80000, float:7.34684E-40)
            r0.addFlags(r1)
            r5.attachMoreExtras(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.createScanIntent():android.content.Intent");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void initiateScan(java.util.Collection<java.lang.String> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.setDesiredBarcodeFormats(r2)
            r1.initiateScan()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.initiateScan(java.util.Collection):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void startActivityForResult(android.content.Intent r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.app.Fragment r0 = r1.fragment
            if (r0 == 0) goto Ld
            r0.startActivityForResult(r2, r3)
            goto L1a
        Ld:
            androidx.fragment.app.Fragment r0 = r1.supportFragment
            if (r0 == 0) goto L15
            r0.startActivityForResult(r2, r3)
            goto L1a
        L15:
            android.app.Activity r0 = r1.activity
            r0.startActivityForResult(r2, r3)
        L1a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.startActivityForResult(android.content.Intent, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void startActivity(android.content.Intent r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.app.Fragment r0 = r1.fragment
            if (r0 == 0) goto Ld
            r0.startActivity(r2)
            goto L1a
        Ld:
            androidx.fragment.app.Fragment r0 = r1.supportFragment
            if (r0 == 0) goto L15
            r0.startActivity(r2)
            goto L1a
        L15:
            android.app.Activity r0 = r1.activity
            r0.startActivity(r2)
        L1a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.startActivity(android.content.Intent):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.integration.android.IntentResult parseActivityResult(int r1, int r2, android.content.Intent r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 49374(0xc0de, float:6.9188E-41)
            if (r1 != r0) goto Lf
            com.google.zxing.integration.android.IntentResult r1 = parseActivityResult(r2, r3)
            return r1
        Lf:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.parseActivityResult(int, int, android.content.Intent):com.google.zxing.integration.android.IntentResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.zxing.integration.android.IntentResult parseActivityResult(int r8, android.content.Intent r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -1
            if (r8 != r0) goto L3f
            java.lang.String r8 = "SCAN_RESULT"
            java.lang.String r1 = r9.getStringExtra(r8)
            java.lang.String r8 = "SCAN_RESULT_FORMAT"
            java.lang.String r2 = r9.getStringExtra(r8)
            java.lang.String r8 = "SCAN_RESULT_BYTES"
            byte[] r3 = r9.getByteArrayExtra(r8)
            java.lang.String r8 = "SCAN_RESULT_ORIENTATION"
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            int r8 = r9.getIntExtra(r8, r0)
            if (r8 != r0) goto L26
            r8 = 0
            goto L2a
        L26:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
        L2a:
            r4 = r8
            java.lang.String r8 = "SCAN_RESULT_ERROR_CORRECTION_LEVEL"
            java.lang.String r5 = r9.getStringExtra(r8)
            java.lang.String r8 = "SCAN_RESULT_IMAGE_PATH"
            java.lang.String r6 = r9.getStringExtra(r8)
            com.google.zxing.integration.android.IntentResult r8 = new com.google.zxing.integration.android.IntentResult
            r0 = r8
            r7 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r8
        L3f:
            com.google.zxing.integration.android.IntentResult r8 = new com.google.zxing.integration.android.IntentResult
            r8.<init>(r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.parseActivityResult(int, android.content.Intent):com.google.zxing.integration.android.IntentResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.List<java.lang.String> list(java.lang.String... r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r1 = java.util.Arrays.asList(r1)
            java.util.List r1 = java.util.Collections.unmodifiableList(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.list(java.lang.String[]):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void attachMoreExtras(android.content.Intent r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.String, java.lang.Object> r0 = r4.moreExtras
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto La8
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            boolean r3 = r1 instanceof java.lang.Integer
            if (r3 == 0) goto L2f
            java.lang.Integer r1 = (java.lang.Integer) r1
            r5.putExtra(r2, r1)
            goto Lf
        L2f:
            boolean r3 = r1 instanceof java.lang.Long
            if (r3 == 0) goto L39
            java.lang.Long r1 = (java.lang.Long) r1
            r5.putExtra(r2, r1)
            goto Lf
        L39:
            boolean r3 = r1 instanceof java.lang.Boolean
            if (r3 == 0) goto L43
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r5.putExtra(r2, r1)
            goto Lf
        L43:
            boolean r3 = r1 instanceof java.lang.Double
            if (r3 == 0) goto L4d
            java.lang.Double r1 = (java.lang.Double) r1
            r5.putExtra(r2, r1)
            goto Lf
        L4d:
            boolean r3 = r1 instanceof java.lang.Float
            if (r3 == 0) goto L57
            java.lang.Float r1 = (java.lang.Float) r1
            r5.putExtra(r2, r1)
            goto Lf
        L57:
            boolean r3 = r1 instanceof android.os.Bundle
            if (r3 == 0) goto L61
            android.os.Bundle r1 = (android.os.Bundle) r1
            r5.putExtra(r2, r1)
            goto Lf
        L61:
            boolean r3 = r1 instanceof int[]
            if (r3 == 0) goto L6b
            int[] r1 = (int[]) r1
            r5.putExtra(r2, r1)
            goto Lf
        L6b:
            boolean r3 = r1 instanceof long[]
            if (r3 == 0) goto L75
            long[] r1 = (long[]) r1
            r5.putExtra(r2, r1)
            goto Lf
        L75:
            boolean r3 = r1 instanceof boolean[]
            if (r3 == 0) goto L7f
            boolean[] r1 = (boolean[]) r1
            r5.putExtra(r2, r1)
            goto Lf
        L7f:
            boolean r3 = r1 instanceof double[]
            if (r3 == 0) goto L89
            double[] r1 = (double[]) r1
            r5.putExtra(r2, r1)
            goto Lf
        L89:
            boolean r3 = r1 instanceof float[]
            if (r3 == 0) goto L94
            float[] r1 = (float[]) r1
            r5.putExtra(r2, r1)
            goto Lf
        L94:
            boolean r3 = r1 instanceof java.lang.String[]
            if (r3 == 0) goto L9f
            java.lang.String[] r1 = (java.lang.String[]) r1
            r5.putExtra(r2, r1)
            goto Lf
        L9f:
            java.lang.String r1 = r1.toString()
            r5.putExtra(r2, r1)
            goto Lf
        La8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.integration.android.IntentIntegrator.attachMoreExtras(android.content.Intent):void");
    }
}
