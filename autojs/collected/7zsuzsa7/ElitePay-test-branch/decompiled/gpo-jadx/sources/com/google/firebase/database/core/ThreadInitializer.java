package com.google.firebase.database.core;

import java.lang.Thread;

/* JADX INFO: loaded from: classes.dex */
public interface ThreadInitializer {
    public static final ThreadInitializer defaultInstance;

    void setDaemon(Thread thread, boolean z);

    void setName(Thread thread, String str);

    void setUncaughtExceptionHandler(Thread thread, Thread.UncaughtExceptionHandler uncaughtExceptionHandler);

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
            com.google.firebase.database.core.ThreadInitializer$1 r0 = new com.google.firebase.database.core.ThreadInitializer$1
            r0.<init>()
            com.google.firebase.database.core.ThreadInitializer.defaultInstance = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ThreadInitializer.<clinit>():void");
    }
}
