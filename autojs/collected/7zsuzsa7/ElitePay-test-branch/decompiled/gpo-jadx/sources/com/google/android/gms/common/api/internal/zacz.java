package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class zacz extends com.google.android.gms.internal.base.zaq {
    final /* synthetic */ zada zaa;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zacz(com.google.android.gms.common.api.internal.zada r2, android.os.Looper r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zaa = r2
            r1.<init>(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zacz.<init>(com.google.android.gms.common.api.internal.zada, android.os.Looper):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.os.Handler
    public final void handleMessage(android.os.Message r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.what
            if (r0 == 0) goto L4b
            r1 = 1
            if (r0 == r1) goto L27
            int r5 = r5.what
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 70
            r0.<init>(r1)
            java.lang.String r1 = "TransformationResultHandler received unknown message type: "
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = "TransformedResultImpl"
            java.lang.String r0 = r0.toString()
            android.util.Log.e(r5, r0)
            return
        L27:
            java.lang.Object r5 = r5.obj
            java.lang.RuntimeException r5 = (java.lang.RuntimeException) r5
            java.lang.String r0 = r5.getMessage()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r1 = "Runtime exception on the transformation worker thread: "
            int r2 = r0.length()
            if (r2 == 0) goto L40
            java.lang.String r0 = r1.concat(r0)
            goto L45
        L40:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1)
        L45:
            java.lang.String r1 = "TransformedResultImpl"
            android.util.Log.e(r1, r0)
            throw r5
        L4b:
            java.lang.Object r5 = r5.obj
            com.google.android.gms.common.api.PendingResult r5 = (com.google.android.gms.common.api.PendingResult) r5
            com.google.android.gms.common.api.internal.zada r0 = r4.zaa
            java.lang.Object r0 = com.google.android.gms.common.api.internal.zada.zad(r0)
            monitor-enter(r0)
            com.google.android.gms.common.api.internal.zada r1 = r4.zaa     // Catch: java.lang.Throwable -> L84
            com.google.android.gms.common.api.internal.zada r1 = com.google.android.gms.common.api.internal.zada.zac(r1)     // Catch: java.lang.Throwable -> L84
            java.lang.Object r1 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r1)     // Catch: java.lang.Throwable -> L84
            com.google.android.gms.common.api.internal.zada r1 = (com.google.android.gms.common.api.internal.zada) r1     // Catch: java.lang.Throwable -> L84
            if (r5 != 0) goto L71
            com.google.android.gms.common.api.Status r5 = new com.google.android.gms.common.api.Status     // Catch: java.lang.Throwable -> L84
            java.lang.String r2 = "Transform returned null"
            r3 = 13
            r5.<init>(r3, r2)     // Catch: java.lang.Throwable -> L84
            com.google.android.gms.common.api.internal.zada.zag(r1, r5)     // Catch: java.lang.Throwable -> L84
            goto L82
        L71:
            boolean r2 = r5 instanceof com.google.android.gms.common.api.internal.zacp     // Catch: java.lang.Throwable -> L84
            if (r2 == 0) goto L7f
            com.google.android.gms.common.api.internal.zacp r5 = (com.google.android.gms.common.api.internal.zacp) r5     // Catch: java.lang.Throwable -> L84
            com.google.android.gms.common.api.Status r5 = r5.zaa()     // Catch: java.lang.Throwable -> L84
            com.google.android.gms.common.api.internal.zada.zag(r1, r5)     // Catch: java.lang.Throwable -> L84
            goto L82
        L7f:
            r1.zai(r5)     // Catch: java.lang.Throwable -> L84
        L82:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L84
            return
        L84:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L84
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zacz.handleMessage(android.os.Message):void");
    }
}
