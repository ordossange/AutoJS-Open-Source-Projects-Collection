package androidx.core.view.contentcapture;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class ContentCaptureSessionCompat {
    private static final String KEY_VIEW_TREE_APPEARED = "TREAT_AS_VIEW_TREE_APPEARED";
    private static final String KEY_VIEW_TREE_APPEARING = "TREAT_AS_VIEW_TREE_APPEARING";
    private final View mView;
    private final Object mWrappedObj;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.core.view.contentcapture.ContentCaptureSessionCompat toContentCaptureSessionCompat(android.view.contentcapture.ContentCaptureSession r1, android.view.View r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.view.contentcapture.ContentCaptureSessionCompat r0 = new androidx.core.view.contentcapture.ContentCaptureSessionCompat
            r0.<init>(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.contentcapture.ContentCaptureSessionCompat.toContentCaptureSessionCompat(android.view.contentcapture.ContentCaptureSession, android.view.View):androidx.core.view.contentcapture.ContentCaptureSessionCompat");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.view.contentcapture.ContentCaptureSession toContentCaptureSession() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r1.mWrappedObj
            android.view.contentcapture.ContentCaptureSession r0 = (android.view.contentcapture.ContentCaptureSession) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.contentcapture.ContentCaptureSessionCompat.toContentCaptureSession():android.view.contentcapture.ContentCaptureSession");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private ContentCaptureSessionCompat(android.view.contentcapture.ContentCaptureSession r2, android.view.View r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.mWrappedObj = r2
            r1.mView = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.contentcapture.ContentCaptureSessionCompat.<init>(android.view.contentcapture.ContentCaptureSession, android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.view.autofill.AutofillId newAutofillId(long r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto L24
            java.lang.Object r0 = r2.mWrappedObj
            android.view.contentcapture.ContentCaptureSession r0 = (android.view.contentcapture.ContentCaptureSession) r0
            android.view.View r1 = r2.mView
            androidx.core.view.autofill.AutofillIdCompat r1 = androidx.core.view.ViewCompat.getAutofillId(r1)
            java.lang.Object r1 = java.util.Objects.requireNonNull(r1)
            androidx.core.view.autofill.AutofillIdCompat r1 = (androidx.core.view.autofill.AutofillIdCompat) r1
            android.view.autofill.AutofillId r1 = r1.toAutofillId()
            android.view.autofill.AutofillId r3 = androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api29Impl.newAutofillId(r0, r1, r3)
            return r3
        L24:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.contentcapture.ContentCaptureSessionCompat.newAutofillId(long):android.view.autofill.AutofillId");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.core.view.ViewStructureCompat newVirtualViewStructure(android.view.autofill.AutofillId r3, long r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto L18
            java.lang.Object r0 = r2.mWrappedObj
            android.view.contentcapture.ContentCaptureSession r0 = (android.view.contentcapture.ContentCaptureSession) r0
            android.view.ViewStructure r3 = androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api29Impl.newVirtualViewStructure(r0, r3, r4)
            androidx.core.view.ViewStructureCompat r3 = androidx.core.view.ViewStructureCompat.toViewStructureCompat(r3)
            return r3
        L18:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.contentcapture.ContentCaptureSessionCompat.newVirtualViewStructure(android.view.autofill.AutofillId, long):androidx.core.view.ViewStructureCompat");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void notifyViewsAppeared(java.util.List<android.view.ViewStructure> r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L13
            java.lang.Object r0 = r4.mWrappedObj
            android.view.contentcapture.ContentCaptureSession r0 = (android.view.contentcapture.ContentCaptureSession) r0
            androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api34Impl.notifyViewsAppeared(r0, r5)
            goto L65
        L13:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto L65
            java.lang.Object r0 = r4.mWrappedObj
            android.view.contentcapture.ContentCaptureSession r0 = (android.view.contentcapture.ContentCaptureSession) r0
            android.view.View r1 = r4.mView
            android.view.ViewStructure r0 = androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api29Impl.newViewStructure(r0, r1)
            android.os.Bundle r1 = androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api23Impl.getExtras(r0)
            java.lang.String r2 = "TREAT_AS_VIEW_TREE_APPEARING"
            r3 = 1
            r1.putBoolean(r2, r3)
            java.lang.Object r1 = r4.mWrappedObj
            android.view.contentcapture.ContentCaptureSession r1 = (android.view.contentcapture.ContentCaptureSession) r1
            androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api29Impl.notifyViewAppeared(r1, r0)
            r0 = 0
        L35:
            int r1 = r5.size()
            if (r0 >= r1) goto L4b
            java.lang.Object r1 = r4.mWrappedObj
            android.view.contentcapture.ContentCaptureSession r1 = (android.view.contentcapture.ContentCaptureSession) r1
            java.lang.Object r2 = r5.get(r0)
            android.view.ViewStructure r2 = (android.view.ViewStructure) r2
            androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api29Impl.notifyViewAppeared(r1, r2)
            int r0 = r0 + 1
            goto L35
        L4b:
            java.lang.Object r5 = r4.mWrappedObj
            android.view.contentcapture.ContentCaptureSession r5 = (android.view.contentcapture.ContentCaptureSession) r5
            android.view.View r0 = r4.mView
            android.view.ViewStructure r5 = androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api29Impl.newViewStructure(r5, r0)
            android.os.Bundle r0 = androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api23Impl.getExtras(r5)
            java.lang.String r1 = "TREAT_AS_VIEW_TREE_APPEARED"
            r0.putBoolean(r1, r3)
            java.lang.Object r0 = r4.mWrappedObj
            android.view.contentcapture.ContentCaptureSession r0 = (android.view.contentcapture.ContentCaptureSession) r0
            androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api29Impl.notifyViewAppeared(r0, r5)
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.contentcapture.ContentCaptureSessionCompat.notifyViewsAppeared(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void notifyViewsDisappeared(long[] r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L23
            java.lang.Object r0 = r4.mWrappedObj
            android.view.contentcapture.ContentCaptureSession r0 = (android.view.contentcapture.ContentCaptureSession) r0
            android.view.View r1 = r4.mView
            androidx.core.view.autofill.AutofillIdCompat r1 = androidx.core.view.ViewCompat.getAutofillId(r1)
            java.lang.Object r1 = java.util.Objects.requireNonNull(r1)
            androidx.core.view.autofill.AutofillIdCompat r1 = (androidx.core.view.autofill.AutofillIdCompat) r1
            android.view.autofill.AutofillId r1 = r1.toAutofillId()
            androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api29Impl.notifyViewsDisappeared(r0, r1, r5)
            goto L75
        L23:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto L75
            java.lang.Object r0 = r4.mWrappedObj
            android.view.contentcapture.ContentCaptureSession r0 = (android.view.contentcapture.ContentCaptureSession) r0
            android.view.View r1 = r4.mView
            android.view.ViewStructure r0 = androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api29Impl.newViewStructure(r0, r1)
            android.os.Bundle r1 = androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api23Impl.getExtras(r0)
            java.lang.String r2 = "TREAT_AS_VIEW_TREE_APPEARING"
            r3 = 1
            r1.putBoolean(r2, r3)
            java.lang.Object r1 = r4.mWrappedObj
            android.view.contentcapture.ContentCaptureSession r1 = (android.view.contentcapture.ContentCaptureSession) r1
            androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api29Impl.notifyViewAppeared(r1, r0)
            java.lang.Object r0 = r4.mWrappedObj
            android.view.contentcapture.ContentCaptureSession r0 = (android.view.contentcapture.ContentCaptureSession) r0
            android.view.View r1 = r4.mView
            androidx.core.view.autofill.AutofillIdCompat r1 = androidx.core.view.ViewCompat.getAutofillId(r1)
            java.lang.Object r1 = java.util.Objects.requireNonNull(r1)
            androidx.core.view.autofill.AutofillIdCompat r1 = (androidx.core.view.autofill.AutofillIdCompat) r1
            android.view.autofill.AutofillId r1 = r1.toAutofillId()
            androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api29Impl.notifyViewsDisappeared(r0, r1, r5)
            java.lang.Object r5 = r4.mWrappedObj
            android.view.contentcapture.ContentCaptureSession r5 = (android.view.contentcapture.ContentCaptureSession) r5
            android.view.View r0 = r4.mView
            android.view.ViewStructure r5 = androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api29Impl.newViewStructure(r5, r0)
            android.os.Bundle r0 = androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api23Impl.getExtras(r5)
            java.lang.String r1 = "TREAT_AS_VIEW_TREE_APPEARED"
            r0.putBoolean(r1, r3)
            java.lang.Object r0 = r4.mWrappedObj
            android.view.contentcapture.ContentCaptureSession r0 = (android.view.contentcapture.ContentCaptureSession) r0
            androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api29Impl.notifyViewAppeared(r0, r5)
        L75:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.contentcapture.ContentCaptureSessionCompat.notifyViewsDisappeared(long[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void notifyViewTextChanged(android.view.autofill.AutofillId r3, java.lang.CharSequence r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto L12
            java.lang.Object r0 = r2.mWrappedObj
            android.view.contentcapture.ContentCaptureSession r0 = (android.view.contentcapture.ContentCaptureSession) r0
            androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api29Impl.notifyViewTextChanged(r0, r3, r4)
        L12:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.contentcapture.ContentCaptureSessionCompat.notifyViewTextChanged(android.view.autofill.AutofillId, java.lang.CharSequence):void");
    }

    private static class Api34Impl {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Api34Impl() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api34Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void notifyViewsAppeared(android.view.contentcapture.ContentCaptureSession r1, java.util.List<android.view.ViewStructure> r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.notifyViewsAppeared(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api34Impl.notifyViewsAppeared(android.view.contentcapture.ContentCaptureSession, java.util.List):void");
        }
    }

    private static class Api29Impl {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Api29Impl() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api29Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void notifyViewsDisappeared(android.view.contentcapture.ContentCaptureSession r1, android.view.autofill.AutofillId r2, long[] r3) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.notifyViewsDisappeared(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api29Impl.notifyViewsDisappeared(android.view.contentcapture.ContentCaptureSession, android.view.autofill.AutofillId, long[]):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static void notifyViewAppeared(android.view.contentcapture.ContentCaptureSession r1, android.view.ViewStructure r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.notifyViewAppeared(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api29Impl.notifyViewAppeared(android.view.contentcapture.ContentCaptureSession, android.view.ViewStructure):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static android.view.ViewStructure newViewStructure(android.view.contentcapture.ContentCaptureSession r1, android.view.View r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.view.ViewStructure r1 = r1.newViewStructure(r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api29Impl.newViewStructure(android.view.contentcapture.ContentCaptureSession, android.view.View):android.view.ViewStructure");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static android.view.ViewStructure newVirtualViewStructure(android.view.contentcapture.ContentCaptureSession r1, android.view.autofill.AutofillId r2, long r3) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.view.ViewStructure r1 = r1.newVirtualViewStructure(r2, r3)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api29Impl.newVirtualViewStructure(android.view.contentcapture.ContentCaptureSession, android.view.autofill.AutofillId, long):android.view.ViewStructure");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static android.view.autofill.AutofillId newAutofillId(android.view.contentcapture.ContentCaptureSession r1, android.view.autofill.AutofillId r2, long r3) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.view.autofill.AutofillId r1 = r1.newAutofillId(r2, r3)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api29Impl.newAutofillId(android.view.contentcapture.ContentCaptureSession, android.view.autofill.AutofillId, long):android.view.autofill.AutofillId");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static void notifyViewTextChanged(android.view.contentcapture.ContentCaptureSession r1, android.view.autofill.AutofillId r2, java.lang.CharSequence r3) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.notifyViewTextChanged(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api29Impl.notifyViewTextChanged(android.view.contentcapture.ContentCaptureSession, android.view.autofill.AutofillId, java.lang.CharSequence):void");
        }
    }

    private static class Api23Impl {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Api23Impl() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api23Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static android.os.Bundle getExtras(android.view.ViewStructure r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.os.Bundle r1 = r1.getExtras()
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.contentcapture.ContentCaptureSessionCompat.Api23Impl.getExtras(android.view.ViewStructure):android.os.Bundle");
        }
    }
}
