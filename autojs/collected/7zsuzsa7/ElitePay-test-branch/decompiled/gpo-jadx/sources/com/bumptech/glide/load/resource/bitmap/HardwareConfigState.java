package com.bumptech.glide.load.resource.bitmap;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
final class HardwareConfigState {
    private static final File FD_SIZE_LIST;
    private static final int MAXIMUM_FDS_FOR_HARDWARE_CONFIGS = 700;
    private static final int MINIMUM_DECODES_BETWEEN_FD_CHECKS = 50;
    private static final int MIN_HARDWARE_DIMENSION = 128;
    private static volatile HardwareConfigState instance;
    private volatile int decodesSinceLastFdCheck;
    private volatile boolean isHardwareConfigAllowed;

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
            java.io.File r0 = new java.io.File
            java.lang.String r1 = "/proc/self/fd"
            r0.<init>(r1)
            com.bumptech.glide.load.resource.bitmap.HardwareConfigState.FD_SIZE_LIST = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.HardwareConfigState.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static com.bumptech.glide.load.resource.bitmap.HardwareConfigState getInstance() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.resource.bitmap.HardwareConfigState r0 = com.bumptech.glide.load.resource.bitmap.HardwareConfigState.instance
            if (r0 != 0) goto L1c
            java.lang.Class<com.bumptech.glide.load.resource.bitmap.HardwareConfigState> r0 = com.bumptech.glide.load.resource.bitmap.HardwareConfigState.class
            monitor-enter(r0)
            com.bumptech.glide.load.resource.bitmap.HardwareConfigState r1 = com.bumptech.glide.load.resource.bitmap.HardwareConfigState.instance     // Catch: java.lang.Throwable -> L19
            if (r1 != 0) goto L17
            com.bumptech.glide.load.resource.bitmap.HardwareConfigState r1 = new com.bumptech.glide.load.resource.bitmap.HardwareConfigState     // Catch: java.lang.Throwable -> L19
            r1.<init>()     // Catch: java.lang.Throwable -> L19
            com.bumptech.glide.load.resource.bitmap.HardwareConfigState.instance = r1     // Catch: java.lang.Throwable -> L19
        L17:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            goto L1c
        L19:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            throw r1
        L1c:
            com.bumptech.glide.load.resource.bitmap.HardwareConfigState r0 = com.bumptech.glide.load.resource.bitmap.HardwareConfigState.instance
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.HardwareConfigState.getInstance():com.bumptech.glide.load.resource.bitmap.HardwareConfigState");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private HardwareConfigState() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 1
            r1.isHardwareConfigAllowed = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.HardwareConfigState.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean setHardwareConfigIfAllowed(int r2, int r3, android.graphics.BitmapFactory.Options r4, com.bumptech.glide.load.DecodeFormat r5, boolean r6, boolean r7) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5 = 0
            if (r6 == 0) goto L23
            if (r7 == 0) goto Lb
            goto L23
        Lb:
            r6 = 128(0x80, float:1.8E-43)
            if (r2 < r6) goto L19
            if (r3 < r6) goto L19
            boolean r2 = r1.isFdSizeBelowHardwareLimit()
            if (r2 == 0) goto L19
            r2 = 1
            goto L1a
        L19:
            r2 = r5
        L1a:
            if (r2 == 0) goto L22
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.HARDWARE
            r4.inPreferredConfig = r3
            r4.inMutable = r5
        L22:
            return r2
        L23:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.HardwareConfigState.setHardwareConfigIfAllowed(int, int, android.graphics.BitmapFactory$Options, com.bumptech.glide.load.DecodeFormat, boolean, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private synchronized boolean isFdSizeBelowHardwareLimit() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = ", limit 700"
            java.lang.String r1 = "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors "
            monitor-enter(r6)
            int r2 = r6.decodesSinceLastFdCheck     // Catch: java.lang.Throwable -> L4d
            r3 = 1
            int r2 = r2 + r3
            r6.decodesSinceLastFdCheck = r2     // Catch: java.lang.Throwable -> L4d
            r4 = 50
            if (r2 < r4) goto L49
            r2 = 0
            r6.decodesSinceLastFdCheck = r2     // Catch: java.lang.Throwable -> L4d
            java.io.File r4 = com.bumptech.glide.load.resource.bitmap.HardwareConfigState.FD_SIZE_LIST     // Catch: java.lang.Throwable -> L4d
            java.lang.String[] r4 = r4.list()     // Catch: java.lang.Throwable -> L4d
            int r4 = r4.length     // Catch: java.lang.Throwable -> L4d
            r5 = 700(0x2bc, float:9.81E-43)
            if (r4 >= r5) goto L23
            goto L24
        L23:
            r3 = r2
        L24:
            r6.isHardwareConfigAllowed = r3     // Catch: java.lang.Throwable -> L4d
            boolean r2 = r6.isHardwareConfigAllowed     // Catch: java.lang.Throwable -> L4d
            if (r2 != 0) goto L49
            java.lang.String r2 = "Downsampler"
            r3 = 5
            boolean r2 = android.util.Log.isLoggable(r2, r3)     // Catch: java.lang.Throwable -> L4d
            if (r2 == 0) goto L49
            java.lang.String r2 = "Downsampler"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4d
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L4d
            java.lang.StringBuilder r1 = r3.append(r4)     // Catch: java.lang.Throwable -> L4d
            java.lang.StringBuilder r0 = r1.append(r0)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L4d
            android.util.Log.w(r2, r0)     // Catch: java.lang.Throwable -> L4d
        L49:
            boolean r0 = r6.isHardwareConfigAllowed     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r6)
            return r0
        L4d:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L4d
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.HardwareConfigState.isFdSizeBelowHardwareLimit():boolean");
    }
}
