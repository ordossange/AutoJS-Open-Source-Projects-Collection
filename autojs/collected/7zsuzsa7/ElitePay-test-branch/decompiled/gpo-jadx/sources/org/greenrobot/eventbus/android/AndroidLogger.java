package org.greenrobot.eventbus.android;

import org.greenrobot.eventbus.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class AndroidLogger implements Logger {
    private final String tag;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AndroidLogger(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.tag = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.android.AndroidLogger.<init>(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.greenrobot.eventbus.Logger
    public void log(java.util.logging.Level r2, java.lang.String r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.logging.Level r0 = java.util.logging.Level.OFF
            if (r2 == r0) goto L12
            int r2 = r1.mapLevel(r2)
            java.lang.String r0 = r1.tag
            android.util.Log.println(r2, r0, r3)
        L12:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.android.AndroidLogger.log(java.util.logging.Level, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // org.greenrobot.eventbus.Logger
    public void log(java.util.logging.Level r3, java.lang.String r4, java.lang.Throwable r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.logging.Level r0 = java.util.logging.Level.OFF
            if (r3 == r0) goto L2d
            int r3 = r2.mapLevel(r3)
            java.lang.String r0 = r2.tag
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = "\n"
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r5 = android.util.Log.getStackTraceString(r5)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            android.util.Log.println(r3, r0, r4)
        L2d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.android.AndroidLogger.log(java.util.logging.Level, java.lang.String, java.lang.Throwable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private int mapLevel(java.util.logging.Level r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2.intValue()
            r0 = 800(0x320, float:1.121E-42)
            if (r2 >= r0) goto L15
            r0 = 500(0x1f4, float:7.0E-43)
            if (r2 >= r0) goto L13
            r2 = 2
            return r2
        L13:
            r2 = 3
            return r2
        L15:
            r0 = 900(0x384, float:1.261E-42)
            if (r2 >= r0) goto L1b
            r2 = 4
            return r2
        L1b:
            r0 = 1000(0x3e8, float:1.401E-42)
            if (r2 >= r0) goto L21
            r2 = 5
            return r2
        L21:
            r2 = 6
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.android.AndroidLogger.mapLevel(java.util.logging.Level):int");
    }
}
