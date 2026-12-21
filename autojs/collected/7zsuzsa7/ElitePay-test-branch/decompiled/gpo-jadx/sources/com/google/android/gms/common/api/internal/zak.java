package com.google.android.gms.common.api.internal;

import android.util.SparseArray;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zak extends zap {
    private final SparseArray<zaj> zad;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private zak(com.google.android.gms.common.api.internal.LifecycleFragment r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.GoogleApiAvailability r0 = com.google.android.gms.common.GoogleApiAvailability.getInstance()
            r1.<init>(r2, r0)
            android.util.SparseArray r2 = new android.util.SparseArray
            r2.<init>()
            r1.zad = r2
            com.google.android.gms.common.api.internal.LifecycleFragment r2 = r1.mLifecycleFragment
            java.lang.String r0 = "AutoManageHelper"
            r2.addCallback(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zak.<init>(com.google.android.gms.common.api.internal.LifecycleFragment):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.android.gms.common.api.internal.zak zaa(com.google.android.gms.common.api.internal.LifecycleActivity r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.api.internal.LifecycleFragment r2 = getFragment(r2)
            java.lang.String r0 = "AutoManageHelper"
            java.lang.Class<com.google.android.gms.common.api.internal.zak> r1 = com.google.android.gms.common.api.internal.zak.class
            com.google.android.gms.common.api.internal.LifecycleCallback r0 = r2.getCallbackOrNull(r0, r1)
            com.google.android.gms.common.api.internal.zak r0 = (com.google.android.gms.common.api.internal.zak) r0
            if (r0 == 0) goto L16
            return r0
        L16:
            com.google.android.gms.common.api.internal.zak r0 = new com.google.android.gms.common.api.internal.zak
            r0.<init>(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zak.zaa(com.google.android.gms.common.api.internal.LifecycleActivity):com.google.android.gms.common.api.internal.zak");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final com.google.android.gms.common.api.internal.zaj zai(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.util.SparseArray<com.google.android.gms.common.api.internal.zaj> r0 = r1.zad
            int r0 = r0.size()
            if (r0 > r2) goto Lf
            r2 = 0
            return r2
        Lf:
            android.util.SparseArray<com.google.android.gms.common.api.internal.zaj> r0 = r1.zad
            int r2 = r0.keyAt(r2)
            java.lang.Object r2 = r0.get(r2)
            com.google.android.gms.common.api.internal.zaj r2 = (com.google.android.gms.common.api.internal.zaj) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zak.zai(int):com.google.android.gms.common.api.internal.zaj");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void dump(java.lang.String r5, java.io.FileDescriptor r6, java.io.PrintWriter r7, java.lang.String[] r8) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            android.util.SparseArray<com.google.android.gms.common.api.internal.zaj> r1 = r4.zad
            int r1 = r1.size()
            if (r0 >= r1) goto L3a
            com.google.android.gms.common.api.internal.zaj r1 = r4.zai(r0)
            if (r1 == 0) goto L37
            java.io.PrintWriter r2 = r7.append(r5)
            java.lang.String r3 = "GoogleApiClient #"
            java.io.PrintWriter r2 = r2.append(r3)
            int r3 = r1.zaa
            r2.print(r3)
            java.lang.String r2 = ":"
            r7.println(r2)
            com.google.android.gms.common.api.GoogleApiClient r1 = r1.zab
            java.lang.String r2 = java.lang.String.valueOf(r5)
            java.lang.String r3 = "  "
            java.lang.String r2 = r2.concat(r3)
            r1.dump(r2, r6, r7, r8)
        L37:
            int r0 = r0 + 1
            goto L6
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zak.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.internal.zap, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onStart() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onStart()
            boolean r0 = r4.zaa
            android.util.SparseArray<com.google.android.gms.common.api.internal.zaj> r1 = r4.zad
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = java.lang.String.valueOf(r1)
            int r2 = r2.length()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r2 = r2 + 14
            r3.<init>(r2)
            java.lang.String r2 = "onStart "
            r3.append(r2)
            r3.append(r0)
            java.lang.String r0 = " "
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = "AutoManageHelper"
            java.lang.String r1 = r3.toString()
            android.util.Log.d(r0, r1)
            java.util.concurrent.atomic.AtomicReference<com.google.android.gms.common.api.internal.zam> r0 = r4.zab
            java.lang.Object r0 = r0.get()
            if (r0 != 0) goto L57
            r0 = 0
        L41:
            android.util.SparseArray<com.google.android.gms.common.api.internal.zaj> r1 = r4.zad
            int r1 = r1.size()
            if (r0 >= r1) goto L57
            com.google.android.gms.common.api.internal.zaj r1 = r4.zai(r0)
            if (r1 == 0) goto L54
            com.google.android.gms.common.api.GoogleApiClient r1 = r1.zab
            r1.connect()
        L54:
            int r0 = r0 + 1
            goto L41
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zak.onStart():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.internal.zap, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onStop() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onStop()
            r0 = 0
        L9:
            android.util.SparseArray<com.google.android.gms.common.api.internal.zaj> r1 = r2.zad
            int r1 = r1.size()
            if (r0 >= r1) goto L1f
            com.google.android.gms.common.api.internal.zaj r1 = r2.zai(r0)
            if (r1 == 0) goto L1c
            com.google.android.gms.common.api.GoogleApiClient r1 = r1.zab
            r1.disconnect()
        L1c:
            int r0 = r0 + 1
            goto L9
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zak.onStop():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.internal.zap
    protected final void zab(com.google.android.gms.common.ConnectionResult r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Unresolved error while connecting client. Stopping auto-manage."
            java.lang.String r1 = "AutoManageHelper"
            android.util.Log.w(r1, r0)
            if (r4 >= 0) goto L19
            java.lang.Exception r3 = new java.lang.Exception
            r3.<init>()
            java.lang.String r4 = "AutoManageLifecycleHelper received onErrorResolutionFailed callback but no failing client ID is set"
            android.util.Log.wtf(r1, r4, r3)
            return
        L19:
            android.util.SparseArray<com.google.android.gms.common.api.internal.zaj> r0 = r2.zad
            java.lang.Object r0 = r0.get(r4)
            com.google.android.gms.common.api.internal.zaj r0 = (com.google.android.gms.common.api.internal.zaj) r0
            if (r0 == 0) goto L2d
            r2.zae(r4)
            com.google.android.gms.common.api.GoogleApiClient$OnConnectionFailedListener r4 = r0.zac
            if (r4 == 0) goto L2d
            r4.onConnectionFailed(r3)
        L2d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zak.zab(com.google.android.gms.common.ConnectionResult, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.internal.zap
    protected final void zac() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            android.util.SparseArray<com.google.android.gms.common.api.internal.zaj> r1 = r2.zad
            int r1 = r1.size()
            if (r0 >= r1) goto L1c
            com.google.android.gms.common.api.internal.zaj r1 = r2.zai(r0)
            if (r1 == 0) goto L19
            com.google.android.gms.common.api.GoogleApiClient r1 = r1.zab
            r1.connect()
        L19:
            int r0 = r0 + 1
            goto L6
        L1c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zak.zac():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zad(int r6, com.google.android.gms.common.api.GoogleApiClient r7, com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener r8) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "GoogleApiClient instance cannot be null"
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r7, r0)
            android.util.SparseArray<com.google.android.gms.common.api.internal.zaj> r0 = r5.zad
            int r0 = r0.indexOfKey(r6)
            if (r0 >= 0) goto L14
            r0 = 1
            goto L15
        L14:
            r0 = 0
        L15:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r2 = 54
            r1.<init>(r2)
            java.lang.String r2 = "Already managing a GoogleApiClient with id "
            r1.append(r2)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            com.google.android.gms.common.internal.Preconditions.checkState(r0, r1)
            java.util.concurrent.atomic.AtomicReference<com.google.android.gms.common.api.internal.zam> r0 = r5.zab
            java.lang.Object r0 = r0.get()
            com.google.android.gms.common.api.internal.zam r0 = (com.google.android.gms.common.api.internal.zam) r0
            boolean r1 = r5.zaa
            java.lang.String r2 = java.lang.String.valueOf(r0)
            java.lang.String r3 = java.lang.String.valueOf(r2)
            int r3 = r3.length()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            int r3 = r3 + 49
            r4.<init>(r3)
            java.lang.String r3 = "starting AutoManage for client "
            r4.append(r3)
            r4.append(r6)
            java.lang.String r3 = " "
            r4.append(r3)
            r4.append(r1)
            r4.append(r3)
            r4.append(r2)
            java.lang.String r1 = r4.toString()
            java.lang.String r2 = "AutoManageHelper"
            android.util.Log.d(r2, r1)
            com.google.android.gms.common.api.internal.zaj r1 = new com.google.android.gms.common.api.internal.zaj
            r1.<init>(r5, r6, r7, r8)
            r7.registerConnectionFailedListener(r1)
            android.util.SparseArray<com.google.android.gms.common.api.internal.zaj> r8 = r5.zad
            r8.put(r6, r1)
            boolean r6 = r5.zaa
            if (r6 == 0) goto L8a
            if (r0 != 0) goto L8a
            java.lang.String r6 = "connecting "
            java.lang.String r8 = r7.toString()
            java.lang.String r6 = r6.concat(r8)
            android.util.Log.d(r2, r6)
            r7.connect()
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zak.zad(int, com.google.android.gms.common.api.GoogleApiClient, com.google.android.gms.common.api.GoogleApiClient$OnConnectionFailedListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zae(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.util.SparseArray<com.google.android.gms.common.api.internal.zaj> r0 = r2.zad
            java.lang.Object r0 = r0.get(r3)
            com.google.android.gms.common.api.internal.zaj r0 = (com.google.android.gms.common.api.internal.zaj) r0
            android.util.SparseArray<com.google.android.gms.common.api.internal.zaj> r1 = r2.zad
            r1.remove(r3)
            if (r0 == 0) goto L1e
            com.google.android.gms.common.api.GoogleApiClient r3 = r0.zab
            r3.unregisterConnectionFailedListener(r0)
            com.google.android.gms.common.api.GoogleApiClient r3 = r0.zab
            r3.disconnect()
        L1e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zak.zae(int):void");
    }
}
