package es.voghdev.pdfviewpager.library.service;

import android.app.IntentService;

/* JADX INFO: loaded from: classes2.dex */
public class CopyAssetService extends IntentService {
    private static final String ACTION_COPY_ASSET = "es.voghdev.pdfviewpager.library.copy_asset";
    private static final String EXTRA_ASSET = "es.voghdev.pdfviewpager.library.asset";
    private static final String EXTRA_DESTINATION = "es.voghdev.pdfviewpager.library.destination_path";

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public CopyAssetService() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "CopyAssetService"
            r1.<init>(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.service.CopyAssetService.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void startCopyAction(android.content.Context r2, java.lang.String r3, java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<es.voghdev.pdfviewpager.library.service.CopyAssetService> r1 = es.voghdev.pdfviewpager.library.service.CopyAssetService.class
            r0.<init>(r2, r1)
            java.lang.String r1 = "es.voghdev.pdfviewpager.library.copy_asset"
            r0.setAction(r1)
            java.lang.String r1 = "es.voghdev.pdfviewpager.library.asset"
            r0.putExtra(r1, r3)
            java.lang.String r3 = "es.voghdev.pdfviewpager.library.destination_path"
            r0.putExtra(r3, r4)
            r2.startService(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.service.CopyAssetService.startCopyAction(android.content.Context, java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.app.IntentService
    protected void onHandleIntent(android.content.Intent r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L22
            java.lang.String r0 = r3.getAction()
            java.lang.String r1 = "es.voghdev.pdfviewpager.library.copy_asset"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L22
            java.lang.String r0 = "es.voghdev.pdfviewpager.library.asset"
            java.lang.String r0 = r3.getStringExtra(r0)
            java.lang.String r1 = "es.voghdev.pdfviewpager.library.destination_path"
            java.lang.String r3 = r3.getStringExtra(r1)
            r2.handleActionCopyAsset(r0, r3)
        L22:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.service.CopyAssetService.onHandleIntent(android.content.Intent):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void handleActionCopyAsset(java.lang.String r2, java.lang.String r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            es.voghdev.pdfviewpager.library.util.FileUtil.copyAsset(r1, r2, r3)     // Catch: java.io.IOException -> L9
            goto Ld
        L9:
            r2 = move-exception
            r2.printStackTrace()
        Ld:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: es.voghdev.pdfviewpager.library.service.CopyAssetService.handleActionCopyAsset(java.lang.String, java.lang.String):void");
    }
}
