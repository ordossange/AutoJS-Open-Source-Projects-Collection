package com.journeyapps.barcodescanner;

import android.os.Handler;

/* JADX INFO: loaded from: classes2.dex */
public class BarcodeView extends CameraPreview {
    private BarcodeCallback callback;
    private DecodeMode decodeMode;
    private DecoderFactory decoderFactory;
    private DecoderThread decoderThread;
    private final Handler.Callback resultCallback;
    private Handler resultHandler;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.journeyapps.barcodescanner.BarcodeCallback access$000(com.journeyapps.barcodescanner.BarcodeView r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.BarcodeCallback r1 = r1.callback
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeView.access$000(com.journeyapps.barcodescanner.BarcodeView):com.journeyapps.barcodescanner.BarcodeCallback");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.journeyapps.barcodescanner.BarcodeView.DecodeMode access$100(com.journeyapps.barcodescanner.BarcodeView r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.BarcodeView$DecodeMode r1 = r1.decodeMode
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeView.access$100(com.journeyapps.barcodescanner.BarcodeView):com.journeyapps.barcodescanner.BarcodeView$DecodeMode");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    private static final class DecodeMode {
        private static final /* synthetic */ DecodeMode[] $VALUES;
        public static final DecodeMode CONTINUOUS;
        public static final DecodeMode NONE;
        public static final DecodeMode SINGLE;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static /* synthetic */ com.journeyapps.barcodescanner.BarcodeView.DecodeMode[] $values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.journeyapps.barcodescanner.BarcodeView$DecodeMode r0 = com.journeyapps.barcodescanner.BarcodeView.DecodeMode.NONE
                com.journeyapps.barcodescanner.BarcodeView$DecodeMode r1 = com.journeyapps.barcodescanner.BarcodeView.DecodeMode.SINGLE
                com.journeyapps.barcodescanner.BarcodeView$DecodeMode r2 = com.journeyapps.barcodescanner.BarcodeView.DecodeMode.CONTINUOUS
                com.journeyapps.barcodescanner.BarcodeView$DecodeMode[] r0 = new com.journeyapps.barcodescanner.BarcodeView.DecodeMode[]{r0, r1, r2}
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeView.DecodeMode.$values():com.journeyapps.barcodescanner.BarcodeView$DecodeMode[]");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private DecodeMode(java.lang.String r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeView.DecodeMode.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.journeyapps.barcodescanner.BarcodeView.DecodeMode valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<com.journeyapps.barcodescanner.BarcodeView$DecodeMode> r0 = com.journeyapps.barcodescanner.BarcodeView.DecodeMode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.journeyapps.barcodescanner.BarcodeView$DecodeMode r1 = (com.journeyapps.barcodescanner.BarcodeView.DecodeMode) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeView.DecodeMode.valueOf(java.lang.String):com.journeyapps.barcodescanner.BarcodeView$DecodeMode");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.journeyapps.barcodescanner.BarcodeView.DecodeMode[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.journeyapps.barcodescanner.BarcodeView$DecodeMode[] r0 = com.journeyapps.barcodescanner.BarcodeView.DecodeMode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.journeyapps.barcodescanner.BarcodeView$DecodeMode[] r0 = (com.journeyapps.barcodescanner.BarcodeView.DecodeMode[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeView.DecodeMode.values():com.journeyapps.barcodescanner.BarcodeView$DecodeMode[]");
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
                com.journeyapps.barcodescanner.BarcodeView$DecodeMode r0 = new com.journeyapps.barcodescanner.BarcodeView$DecodeMode
                java.lang.String r1 = "NONE"
                r2 = 0
                r0.<init>(r1, r2)
                com.journeyapps.barcodescanner.BarcodeView.DecodeMode.NONE = r0
                com.journeyapps.barcodescanner.BarcodeView$DecodeMode r0 = new com.journeyapps.barcodescanner.BarcodeView$DecodeMode
                java.lang.String r1 = "SINGLE"
                r2 = 1
                r0.<init>(r1, r2)
                com.journeyapps.barcodescanner.BarcodeView.DecodeMode.SINGLE = r0
                com.journeyapps.barcodescanner.BarcodeView$DecodeMode r0 = new com.journeyapps.barcodescanner.BarcodeView$DecodeMode
                java.lang.String r1 = "CONTINUOUS"
                r2 = 2
                r0.<init>(r1, r2)
                com.journeyapps.barcodescanner.BarcodeView.DecodeMode.CONTINUOUS = r0
                com.journeyapps.barcodescanner.BarcodeView$DecodeMode[] r0 = $values()
                com.journeyapps.barcodescanner.BarcodeView.DecodeMode.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeView.DecodeMode.<clinit>():void");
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
    public BarcodeView(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            com.journeyapps.barcodescanner.BarcodeView$DecodeMode r2 = com.journeyapps.barcodescanner.BarcodeView.DecodeMode.NONE
            r1.decodeMode = r2
            r2 = 0
            r1.callback = r2
            com.journeyapps.barcodescanner.BarcodeView$1 r2 = new com.journeyapps.barcodescanner.BarcodeView$1
            r2.<init>(r1)
            r1.resultCallback = r2
            r1.initialize()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeView.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public BarcodeView(android.content.Context r2, android.util.AttributeSet r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            com.journeyapps.barcodescanner.BarcodeView$DecodeMode r2 = com.journeyapps.barcodescanner.BarcodeView.DecodeMode.NONE
            r1.decodeMode = r2
            r2 = 0
            r1.callback = r2
            com.journeyapps.barcodescanner.BarcodeView$1 r2 = new com.journeyapps.barcodescanner.BarcodeView$1
            r2.<init>(r1)
            r1.resultCallback = r2
            r1.initialize()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public BarcodeView(android.content.Context r2, android.util.AttributeSet r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3, r4)
            com.journeyapps.barcodescanner.BarcodeView$DecodeMode r2 = com.journeyapps.barcodescanner.BarcodeView.DecodeMode.NONE
            r1.decodeMode = r2
            r2 = 0
            r1.callback = r2
            com.journeyapps.barcodescanner.BarcodeView$1 r2 = new com.journeyapps.barcodescanner.BarcodeView$1
            r2.<init>(r1)
            r1.resultCallback = r2
            r1.initialize()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void initialize() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.DefaultDecoderFactory r0 = new com.journeyapps.barcodescanner.DefaultDecoderFactory
            r0.<init>()
            r2.decoderFactory = r0
            android.os.Handler r0 = new android.os.Handler
            android.os.Handler$Callback r1 = r2.resultCallback
            r0.<init>(r1)
            r2.resultHandler = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeView.initialize():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setDecoderFactory(com.journeyapps.barcodescanner.DecoderFactory r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.Util.validateMainThread()
            r1.decoderFactory = r2
            com.journeyapps.barcodescanner.DecoderThread r2 = r1.decoderThread
            if (r2 == 0) goto L15
            com.journeyapps.barcodescanner.Decoder r0 = r1.createDecoder()
            r2.setDecoder(r0)
        L15:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeView.setDecoderFactory(com.journeyapps.barcodescanner.DecoderFactory):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.journeyapps.barcodescanner.Decoder createDecoder() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.DecoderFactory r0 = r3.decoderFactory
            if (r0 != 0) goto Lf
            com.journeyapps.barcodescanner.DecoderFactory r0 = r3.createDefaultDecoderFactory()
            r3.decoderFactory = r0
        Lf:
            com.journeyapps.barcodescanner.DecoderResultPointCallback r0 = new com.journeyapps.barcodescanner.DecoderResultPointCallback
            r0.<init>()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            com.google.zxing.DecodeHintType r2 = com.google.zxing.DecodeHintType.NEED_RESULT_POINT_CALLBACK
            r1.put(r2, r0)
            com.journeyapps.barcodescanner.DecoderFactory r2 = r3.decoderFactory
            com.journeyapps.barcodescanner.Decoder r1 = r2.createDecoder(r1)
            r0.setDecoder(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeView.createDecoder():com.journeyapps.barcodescanner.Decoder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.journeyapps.barcodescanner.DecoderFactory getDecoderFactory() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.DecoderFactory r0 = r1.decoderFactory
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeView.getDecoderFactory():com.journeyapps.barcodescanner.DecoderFactory");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void decodeSingle(com.journeyapps.barcodescanner.BarcodeCallback r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.BarcodeView$DecodeMode r0 = com.journeyapps.barcodescanner.BarcodeView.DecodeMode.SINGLE
            r1.decodeMode = r0
            r1.callback = r2
            r1.startDecoderThread()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeView.decodeSingle(com.journeyapps.barcodescanner.BarcodeCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void decodeContinuous(com.journeyapps.barcodescanner.BarcodeCallback r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.BarcodeView$DecodeMode r0 = com.journeyapps.barcodescanner.BarcodeView.DecodeMode.CONTINUOUS
            r1.decodeMode = r0
            r1.callback = r2
            r1.startDecoderThread()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeView.decodeContinuous(com.journeyapps.barcodescanner.BarcodeCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void stopDecoding() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.BarcodeView$DecodeMode r0 = com.journeyapps.barcodescanner.BarcodeView.DecodeMode.NONE
            r1.decodeMode = r0
            r0 = 0
            r1.callback = r0
            r1.stopDecoderThread()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeView.stopDecoding():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected com.journeyapps.barcodescanner.DecoderFactory createDefaultDecoderFactory() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.DefaultDecoderFactory r0 = new com.journeyapps.barcodescanner.DefaultDecoderFactory
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeView.createDefaultDecoderFactory():com.journeyapps.barcodescanner.DecoderFactory");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void startDecoderThread() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.stopDecoderThread()
            com.journeyapps.barcodescanner.BarcodeView$DecodeMode r0 = r4.decodeMode
            com.journeyapps.barcodescanner.BarcodeView$DecodeMode r1 = com.journeyapps.barcodescanner.BarcodeView.DecodeMode.NONE
            if (r0 == r1) goto L31
            boolean r0 = r4.isPreviewActive()
            if (r0 == 0) goto L31
            com.journeyapps.barcodescanner.DecoderThread r0 = new com.journeyapps.barcodescanner.DecoderThread
            com.journeyapps.barcodescanner.camera.CameraInstance r1 = r4.getCameraInstance()
            com.journeyapps.barcodescanner.Decoder r2 = r4.createDecoder()
            android.os.Handler r3 = r4.resultHandler
            r0.<init>(r1, r2, r3)
            r4.decoderThread = r0
            android.graphics.Rect r1 = r4.getPreviewFramingRect()
            r0.setCropRect(r1)
            com.journeyapps.barcodescanner.DecoderThread r0 = r4.decoderThread
            r0.start()
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeView.startDecoderThread():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.journeyapps.barcodescanner.CameraPreview
    protected void previewStarted() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.previewStarted()
            r1.startDecoderThread()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeView.previewStarted():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void stopDecoderThread() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.journeyapps.barcodescanner.DecoderThread r0 = r1.decoderThread
            if (r0 == 0) goto Lf
            r0.stop()
            r0 = 0
            r1.decoderThread = r0
        Lf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeView.stopDecoderThread():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.journeyapps.barcodescanner.CameraPreview
    public void pause() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.stopDecoderThread()
            super.pause()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.BarcodeView.pause():void");
    }
}
