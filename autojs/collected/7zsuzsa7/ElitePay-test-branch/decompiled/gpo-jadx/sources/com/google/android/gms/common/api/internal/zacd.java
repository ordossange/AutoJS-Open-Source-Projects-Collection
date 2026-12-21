package com.google.android.gms.common.api.internal;

import com.google.android.gms.tasks.OnCompleteListener;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class zacd<T> implements OnCompleteListener<T> {
    private final GoogleApiManager zaa;
    private final int zab;
    private final ApiKey<?> zac;
    private final long zad;
    private final long zae;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zacd(com.google.android.gms.common.api.internal.GoogleApiManager r2, int r3, com.google.android.gms.common.api.internal.ApiKey<?> r4, long r5, long r7, java.lang.String r9, java.lang.String r10) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.zaa = r2
            r1.zab = r3
            r1.zac = r4
            r1.zad = r5
            r1.zae = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zacd.<init>(com.google.android.gms.common.api.internal.GoogleApiManager, int, com.google.android.gms.common.api.internal.ApiKey, long, long, java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static <T> com.google.android.gms.common.api.internal.zacd<T> zaa(com.google.android.gms.common.api.internal.GoogleApiManager r12, int r13, com.google.android.gms.common.api.internal.ApiKey<?> r14) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r12.zaF()
            r1 = 0
            if (r0 != 0) goto Ld
            return r1
        Ld:
            com.google.android.gms.common.internal.RootTelemetryConfigManager r0 = com.google.android.gms.common.internal.RootTelemetryConfigManager.getInstance()
            com.google.android.gms.common.internal.RootTelemetryConfiguration r0 = r0.getConfig()
            if (r0 == 0) goto L52
            boolean r2 = r0.getMethodInvocationTelemetryEnabled()
            if (r2 != 0) goto L1e
            return r1
        L1e:
            boolean r0 = r0.getMethodTimingTelemetryEnabled()
            com.google.android.gms.common.api.internal.zabq r2 = r12.zak(r14)
            if (r2 == 0) goto L53
            com.google.android.gms.common.api.Api$Client r3 = r2.zaf()
            boolean r3 = r3 instanceof com.google.android.gms.common.internal.BaseGmsClient
            if (r3 != 0) goto L31
            return r1
        L31:
            com.google.android.gms.common.api.Api$Client r3 = r2.zaf()
            com.google.android.gms.common.internal.BaseGmsClient r3 = (com.google.android.gms.common.internal.BaseGmsClient) r3
            boolean r4 = r3.hasConnectionInfo()
            if (r4 == 0) goto L53
            boolean r4 = r3.isConnecting()
            if (r4 != 0) goto L53
            com.google.android.gms.common.internal.ConnectionTelemetryConfiguration r0 = zab(r2, r3, r13)
            if (r0 != 0) goto L4a
            return r1
        L4a:
            r2.zaq()
            boolean r0 = r0.getMethodTimingTelemetryEnabled()
            goto L53
        L52:
            r0 = 1
        L53:
            com.google.android.gms.common.api.internal.zacd r11 = new com.google.android.gms.common.api.internal.zacd
            r1 = 0
            if (r0 == 0) goto L5f
            long r3 = java.lang.System.currentTimeMillis()
            r5 = r3
            goto L60
        L5f:
            r5 = r1
        L60:
            if (r0 == 0) goto L68
            long r0 = android.os.SystemClock.elapsedRealtime()
            r7 = r0
            goto L69
        L68:
            r7 = r1
        L69:
            r9 = 0
            r10 = 0
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r1.<init>(r2, r3, r4, r5, r7, r9, r10)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zacd.zaa(com.google.android.gms.common.api.internal.GoogleApiManager, int, com.google.android.gms.common.api.internal.ApiKey):com.google.android.gms.common.api.internal.zacd");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.android.gms.common.internal.ConnectionTelemetryConfiguration zab(com.google.android.gms.common.api.internal.zabq<?> r2, com.google.android.gms.common.internal.BaseGmsClient<?> r3, int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.ConnectionTelemetryConfiguration r3 = r3.getTelemetryConfiguration()
            r0 = 0
            if (r3 == 0) goto L38
            boolean r1 = r3.getMethodInvocationTelemetryEnabled()
            if (r1 == 0) goto L38
            int[] r1 = r3.getMethodInvocationMethodKeyAllowlist()
            if (r1 != 0) goto L26
            int[] r1 = r3.getMethodInvocationMethodKeyDisallowlist()
            if (r1 != 0) goto L1f
            goto L2d
        L1f:
            boolean r4 = com.google.android.gms.common.util.ArrayUtils.contains(r1, r4)
            if (r4 == 0) goto L2d
            goto L38
        L26:
            boolean r4 = com.google.android.gms.common.util.ArrayUtils.contains(r1, r4)
            if (r4 != 0) goto L2d
            goto L38
        L2d:
            int r2 = r2.zac()
            int r4 = r3.getMaxMethodInvocationsLogged()
            if (r2 >= r4) goto L38
            return r3
        L38:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zacd.zab(com.google.android.gms.common.api.internal.zabq, com.google.android.gms.common.internal.BaseGmsClient, int):com.google.android.gms.common.internal.ConnectionTelemetryConfiguration");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(com.google.android.gms.tasks.Task<T> r22) {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zacd.onComplete(com.google.android.gms.tasks.Task):void");
    }
}
