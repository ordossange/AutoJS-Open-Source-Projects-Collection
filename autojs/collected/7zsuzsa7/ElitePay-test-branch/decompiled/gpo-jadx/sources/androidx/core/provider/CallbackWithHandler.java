package androidx.core.provider;

import android.os.Handler;
import androidx.core.provider.FontsContractCompat;

/* JADX INFO: loaded from: classes.dex */
class CallbackWithHandler {
    private final FontsContractCompat.FontRequestCallback mCallback;
    private final Handler mCallbackHandler;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    CallbackWithHandler(androidx.core.provider.FontsContractCompat.FontRequestCallback r2, android.os.Handler r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.mCallback = r2
            r1.mCallbackHandler = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.provider.CallbackWithHandler.<init>(androidx.core.provider.FontsContractCompat$FontRequestCallback, android.os.Handler):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    CallbackWithHandler(androidx.core.provider.FontsContractCompat.FontRequestCallback r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.mCallback = r2
            android.os.Handler r2 = androidx.core.provider.CalleeHandler.create()
            r1.mCallbackHandler = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.provider.CallbackWithHandler.<init>(androidx.core.provider.FontsContractCompat$FontRequestCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void onTypefaceRetrieved(android.graphics.Typeface r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.provider.FontsContractCompat$FontRequestCallback r0 = r3.mCallback
            android.os.Handler r1 = r3.mCallbackHandler
            androidx.core.provider.CallbackWithHandler$1 r2 = new androidx.core.provider.CallbackWithHandler$1
            r2.<init>(r3, r0, r4)
            r1.post(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.provider.CallbackWithHandler.onTypefaceRetrieved(android.graphics.Typeface):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void onTypefaceRequestFailed(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.provider.FontsContractCompat$FontRequestCallback r0 = r3.mCallback
            android.os.Handler r1 = r3.mCallbackHandler
            androidx.core.provider.CallbackWithHandler$2 r2 = new androidx.core.provider.CallbackWithHandler$2
            r2.<init>(r3, r0, r4)
            r1.post(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.provider.CallbackWithHandler.onTypefaceRequestFailed(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void onTypefaceResult(androidx.core.provider.FontRequestWorker.TypefaceResult r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isSuccess()
            if (r0 == 0) goto L11
            android.graphics.Typeface r2 = r2.mTypeface
            r1.onTypefaceRetrieved(r2)
            goto L16
        L11:
            int r2 = r2.mResult
            r1.onTypefaceRequestFailed(r2)
        L16:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.provider.CallbackWithHandler.onTypefaceResult(androidx.core.provider.FontRequestWorker$TypefaceResult):void");
    }
}
