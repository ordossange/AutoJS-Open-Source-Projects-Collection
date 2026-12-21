package es.voghdev.pdfviewpager.library.asset;

import android.content.Context;
import android.os.Handler;
import es.voghdev.pdfviewpager.library.asset.CopyAsset;

/* JADX INFO: loaded from: classes2.dex */
public class CopyAssetThreadImpl implements CopyAsset {
    Context context;
    CopyAsset.Listener listener;
    Handler uiThread;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$000(es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl r1, java.lang.String r2, java.lang.String r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.notifySuccess(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl.access$000(es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl, java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$100(es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl r1, java.io.IOException r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.notifyError(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl.access$100(es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl, java.io.IOException):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public CopyAssetThreadImpl(android.content.Context r2, android.os.Handler r3, es.voghdev.pdfviewpager.library.asset.CopyAsset.Listener r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl$NullListener r0 = new es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl$NullListener
            r0.<init>(r1)
            r1.listener = r0
            r1.context = r2
            r1.uiThread = r3
            if (r4 == 0) goto L17
            r1.listener = r4
        L17:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl.<init>(android.content.Context, android.os.Handler, es.voghdev.pdfviewpager.library.asset.CopyAsset$Listener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public CopyAssetThreadImpl(android.content.Context r2, android.os.Handler r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl$NullListener r0 = new es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl$NullListener
            r0.<init>(r1)
            r1.listener = r0
            r1.context = r2
            r1.uiThread = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl.<init>(android.content.Context, android.os.Handler):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // es.voghdev.pdfviewpager.library.asset.CopyAsset
    public void copy(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Thread r0 = new java.lang.Thread
            es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl$1 r1 = new es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl$1
            r1.<init>(r2, r3, r4)
            r0.<init>(r1)
            r0.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl.copy(java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void notifySuccess(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Handler r0 = r2.uiThread
            if (r0 != 0) goto La
            return
        La:
            es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl$2 r1 = new es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl$2
            r1.<init>(r2, r3, r4)
            r0.post(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl.notifySuccess(java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void notifyError(java.io.IOException r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Handler r0 = r2.uiThread
            if (r0 != 0) goto La
            return
        La:
            es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl$3 r1 = new es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl$3
            r1.<init>(r2, r3)
            r0.post(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl.notifyError(java.io.IOException):void");
    }

    protected class NullListener implements CopyAsset.Listener {
        final /* synthetic */ CopyAssetThreadImpl this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // es.voghdev.pdfviewpager.library.asset.CopyAsset.Listener
        public void failure(java.lang.Exception r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl.NullListener.failure(java.lang.Exception):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // es.voghdev.pdfviewpager.library.asset.CopyAsset.Listener
        public void success(java.lang.String r2, java.lang.String r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl.NullListener.success(java.lang.String, java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        protected NullListener(es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.<init>()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl.NullListener.<init>(es.voghdev.pdfviewpager.library.asset.CopyAssetThreadImpl):void");
        }
    }
}
