package org.greenrobot.eventbus.android;

/* JADX INFO: loaded from: classes2.dex */
public class AndroidComponentsImpl extends AndroidComponents {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AndroidComponentsImpl() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.eventbus.android.AndroidLogger r0 = new org.greenrobot.eventbus.android.AndroidLogger
            java.lang.String r1 = "EventBus"
            r0.<init>(r1)
            org.greenrobot.eventbus.android.DefaultAndroidMainThreadSupport r1 = new org.greenrobot.eventbus.android.DefaultAndroidMainThreadSupport
            r1.<init>()
            r2.<init>(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.android.AndroidComponentsImpl.<init>():void");
    }
}
