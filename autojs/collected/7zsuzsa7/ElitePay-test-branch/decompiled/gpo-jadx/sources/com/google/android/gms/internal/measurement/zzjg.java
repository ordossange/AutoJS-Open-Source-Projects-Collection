package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzjg extends zzjj {
    private final byte[] zzb;
    private final int zzc;
    private int zzd;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzjg(byte[] r3, int r4, int r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4 = 0
            r2.<init>(r4)
            if (r3 == 0) goto L35
            int r4 = r3.length
            int r0 = r4 - r5
            r0 = r0 | r5
            r1 = 0
            if (r0 < 0) goto L19
            r2.zzb = r3
            r2.zzd = r1
            r2.zzc = r5
            return
        L19:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r0, r5}
            java.lang.String r5 = "Array range is invalid. Buffer.length=%d, offset=%d, length=%d"
            java.lang.String r4 = java.lang.String.format(r5, r4)
            r3.<init>(r4)
            throw r3
        L35:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "buffer"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjg.<init>(byte[], int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.measurement.zzjj
    public final int zza() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.zzc
            int r1 = r2.zzd
            int r0 = r0 - r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjg.zza():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.measurement.zzjj
    public final void zzd(int r2, boolean r3) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2 << 3
            r1.zzq(r2)
            r1.zzb(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjg.zzd(int, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.measurement.zzjj
    public final void zze(int r2, com.google.android.gms.internal.measurement.zzjb r3) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2 << 3
            r2 = r2 | 2
            r1.zzq(r2)
            int r2 = r3.zzd()
            r1.zzq(r2)
            r3.zzh(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjg.zze(int, com.google.android.gms.internal.measurement.zzjb):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.measurement.zzjj
    public final void zzf(int r2, int r3) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2 << 3
            r2 = r2 | 5
            r1.zzq(r2)
            r1.zzg(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjg.zzf(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.measurement.zzjj
    public final void zzg(int r6) throws java.io.IOException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = r5.zzb     // Catch: java.lang.IndexOutOfBoundsException -> L34
            int r1 = r5.zzd     // Catch: java.lang.IndexOutOfBoundsException -> L34
            int r2 = r1 + 1
            r5.zzd = r2     // Catch: java.lang.IndexOutOfBoundsException -> L34
            r3 = r6 & 255(0xff, float:3.57E-43)
            byte r3 = (byte) r3     // Catch: java.lang.IndexOutOfBoundsException -> L34
            r0[r1] = r3     // Catch: java.lang.IndexOutOfBoundsException -> L34
            int r3 = r1 + 2
            r5.zzd = r3     // Catch: java.lang.IndexOutOfBoundsException -> L34
            int r4 = r6 >> 8
            r4 = r4 & 255(0xff, float:3.57E-43)
            byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L34
            r0[r2] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L34
            int r2 = r1 + 3
            r5.zzd = r2     // Catch: java.lang.IndexOutOfBoundsException -> L34
            int r4 = r6 >> 16
            r4 = r4 & 255(0xff, float:3.57E-43)
            byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L34
            r0[r3] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L34
            int r1 = r1 + 4
            r5.zzd = r1     // Catch: java.lang.IndexOutOfBoundsException -> L34
            int r6 = r6 >> 24
            r6 = r6 & 255(0xff, float:3.57E-43)
            byte r6 = (byte) r6     // Catch: java.lang.IndexOutOfBoundsException -> L34
            r0[r2] = r6     // Catch: java.lang.IndexOutOfBoundsException -> L34
            return
        L34:
            r6 = move-exception
            com.google.android.gms.internal.measurement.zzjh r0 = new com.google.android.gms.internal.measurement.zzjh
            int r1 = r5.zzd
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r2 = r5.zzc
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r3}
            java.lang.String r2 = "Pos: %d, limit: %d, len: %d"
            java.lang.String r1 = java.lang.String.format(r2, r1)
            r0.<init>(r1, r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjg.zzg(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.measurement.zzjj
    public final void zzh(int r2, long r3) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2 << 3
            r2 = r2 | 1
            r1.zzq(r2)
            r1.zzi(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjg.zzh(int, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.measurement.zzjj
    public final void zzi(long r8) throws java.io.IOException {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = r7.zzb     // Catch: java.lang.IndexOutOfBoundsException -> L74
            int r1 = r7.zzd     // Catch: java.lang.IndexOutOfBoundsException -> L74
            int r2 = r1 + 1
            r7.zzd = r2     // Catch: java.lang.IndexOutOfBoundsException -> L74
            int r3 = (int) r8     // Catch: java.lang.IndexOutOfBoundsException -> L74
            r3 = r3 & 255(0xff, float:3.57E-43)
            byte r3 = (byte) r3     // Catch: java.lang.IndexOutOfBoundsException -> L74
            r0[r1] = r3     // Catch: java.lang.IndexOutOfBoundsException -> L74
            int r3 = r1 + 2
            r7.zzd = r3     // Catch: java.lang.IndexOutOfBoundsException -> L74
            r4 = 8
            long r5 = r8 >> r4
            int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L74
            r5 = r5 & 255(0xff, float:3.57E-43)
            byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L74
            r0[r2] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L74
            int r2 = r1 + 3
            r7.zzd = r2     // Catch: java.lang.IndexOutOfBoundsException -> L74
            r5 = 16
            long r5 = r8 >> r5
            int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L74
            r5 = r5 & 255(0xff, float:3.57E-43)
            byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L74
            r0[r3] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L74
            int r3 = r1 + 4
            r7.zzd = r3     // Catch: java.lang.IndexOutOfBoundsException -> L74
            r5 = 24
            long r5 = r8 >> r5
            int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L74
            r5 = r5 & 255(0xff, float:3.57E-43)
            byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L74
            r0[r2] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L74
            int r2 = r1 + 5
            r7.zzd = r2     // Catch: java.lang.IndexOutOfBoundsException -> L74
            r5 = 32
            long r5 = r8 >> r5
            int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L74
            r5 = r5 & 255(0xff, float:3.57E-43)
            byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L74
            r0[r3] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L74
            int r3 = r1 + 6
            r7.zzd = r3     // Catch: java.lang.IndexOutOfBoundsException -> L74
            r5 = 40
            long r5 = r8 >> r5
            int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L74
            r5 = r5 & 255(0xff, float:3.57E-43)
            byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L74
            r0[r2] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L74
            int r2 = r1 + 7
            r7.zzd = r2     // Catch: java.lang.IndexOutOfBoundsException -> L74
            r5 = 48
            long r5 = r8 >> r5
            int r5 = (int) r5     // Catch: java.lang.IndexOutOfBoundsException -> L74
            r5 = r5 & 255(0xff, float:3.57E-43)
            byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L74
            r0[r3] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L74
            int r1 = r1 + r4
            r7.zzd = r1     // Catch: java.lang.IndexOutOfBoundsException -> L74
            r1 = 56
            long r8 = r8 >> r1
            int r8 = (int) r8     // Catch: java.lang.IndexOutOfBoundsException -> L74
            r8 = r8 & 255(0xff, float:3.57E-43)
            byte r8 = (byte) r8     // Catch: java.lang.IndexOutOfBoundsException -> L74
            r0[r2] = r8     // Catch: java.lang.IndexOutOfBoundsException -> L74
            return
        L74:
            r8 = move-exception
            com.google.android.gms.internal.measurement.zzjh r9 = new com.google.android.gms.internal.measurement.zzjh
            int r0 = r7.zzd
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r7.zzc
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1, r2}
            java.lang.String r1 = "Pos: %d, limit: %d, len: %d"
            java.lang.String r0 = java.lang.String.format(r1, r0)
            r9.<init>(r0, r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjg.zzi(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.measurement.zzjj
    public final void zzj(int r2, int r3) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2 << 3
            r1.zzq(r2)
            r1.zzk(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjg.zzj(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.measurement.zzjj
    public final void zzk(int r3) throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 < 0) goto Lb
            r2.zzq(r3)
            return
        Lb:
            long r0 = (long) r3
            r2.zzs(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjg.zzk(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.measurement.zzjj
    public final void zzl(byte[] r2, int r3, int r4) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3 = 0
            r1.zzc(r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjg.zzl(byte[], int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.measurement.zzjj
    public final void zzm(int r2, java.lang.String r3) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2 << 3
            r2 = r2 | 2
            r1.zzq(r2)
            r1.zzn(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjg.zzm(int, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zzn(java.lang.String r6) throws java.io.IOException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.zzd
            int r1 = r6.length()     // Catch: java.lang.IndexOutOfBoundsException -> L48 com.google.android.gms.internal.measurement.zzmz -> L4f
            int r1 = r1 * 3
            int r1 = zzA(r1)     // Catch: java.lang.IndexOutOfBoundsException -> L48 com.google.android.gms.internal.measurement.zzmz -> L4f
            int r2 = r6.length()     // Catch: java.lang.IndexOutOfBoundsException -> L48 com.google.android.gms.internal.measurement.zzmz -> L4f
            int r2 = zzA(r2)     // Catch: java.lang.IndexOutOfBoundsException -> L48 com.google.android.gms.internal.measurement.zzmz -> L4f
            if (r2 != r1) goto L33
            int r1 = r0 + r2
            r5.zzd = r1     // Catch: java.lang.IndexOutOfBoundsException -> L48 com.google.android.gms.internal.measurement.zzmz -> L4f
            byte[] r3 = r5.zzb     // Catch: java.lang.IndexOutOfBoundsException -> L48 com.google.android.gms.internal.measurement.zzmz -> L4f
            int r4 = r5.zzc     // Catch: java.lang.IndexOutOfBoundsException -> L48 com.google.android.gms.internal.measurement.zzmz -> L4f
            int r4 = r4 - r1
            int r1 = com.google.android.gms.internal.measurement.zzna.zzb(r6, r3, r1, r4)     // Catch: java.lang.IndexOutOfBoundsException -> L48 com.google.android.gms.internal.measurement.zzmz -> L4f
            r5.zzd = r0     // Catch: java.lang.IndexOutOfBoundsException -> L48 com.google.android.gms.internal.measurement.zzmz -> L4f
            int r3 = r1 - r0
            int r3 = r3 - r2
            r5.zzq(r3)     // Catch: java.lang.IndexOutOfBoundsException -> L48 com.google.android.gms.internal.measurement.zzmz -> L4f
            r5.zzd = r1     // Catch: java.lang.IndexOutOfBoundsException -> L48 com.google.android.gms.internal.measurement.zzmz -> L4f
            return
        L33:
            int r1 = com.google.android.gms.internal.measurement.zzna.zzc(r6)     // Catch: java.lang.IndexOutOfBoundsException -> L48 com.google.android.gms.internal.measurement.zzmz -> L4f
            r5.zzq(r1)     // Catch: java.lang.IndexOutOfBoundsException -> L48 com.google.android.gms.internal.measurement.zzmz -> L4f
            byte[] r1 = r5.zzb     // Catch: java.lang.IndexOutOfBoundsException -> L48 com.google.android.gms.internal.measurement.zzmz -> L4f
            int r2 = r5.zzd     // Catch: java.lang.IndexOutOfBoundsException -> L48 com.google.android.gms.internal.measurement.zzmz -> L4f
            int r3 = r5.zzc     // Catch: java.lang.IndexOutOfBoundsException -> L48 com.google.android.gms.internal.measurement.zzmz -> L4f
            int r3 = r3 - r2
            int r1 = com.google.android.gms.internal.measurement.zzna.zzb(r6, r1, r2, r3)     // Catch: java.lang.IndexOutOfBoundsException -> L48 com.google.android.gms.internal.measurement.zzmz -> L4f
            r5.zzd = r1     // Catch: java.lang.IndexOutOfBoundsException -> L48 com.google.android.gms.internal.measurement.zzmz -> L4f
            return
        L48:
            r6 = move-exception
            com.google.android.gms.internal.measurement.zzjh r0 = new com.google.android.gms.internal.measurement.zzjh
            r0.<init>(r6)
            throw r0
        L4f:
            r1 = move-exception
            r5.zzd = r0
            r5.zzE(r6, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjg.zzn(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.measurement.zzjj
    public final void zzo(int r2, int r3) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2 << 3
            r2 = r2 | r3
            r1.zzq(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjg.zzo(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.measurement.zzjj
    public final void zzp(int r2, int r3) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2 << 3
            r1.zzq(r2)
            r1.zzq(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjg.zzp(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.measurement.zzjj
    public final void zzr(int r2, long r3) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2 << 3
            r1.zzq(r2)
            r1.zzs(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjg.zzr(int, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.measurement.zzjj
    public final void zzb(byte r5) throws java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = r4.zzb     // Catch: java.lang.IndexOutOfBoundsException -> L10
            int r1 = r4.zzd     // Catch: java.lang.IndexOutOfBoundsException -> L10
            int r2 = r1 + 1
            r4.zzd = r2     // Catch: java.lang.IndexOutOfBoundsException -> L10
            r0[r1] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L10
            return
        L10:
            r5 = move-exception
            com.google.android.gms.internal.measurement.zzjh r0 = new com.google.android.gms.internal.measurement.zzjh
            int r1 = r4.zzd
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r2 = r4.zzc
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r3}
            java.lang.String r2 = "Pos: %d, limit: %d, len: %d"
            java.lang.String r1 = java.lang.String.format(r2, r1)
            r0.<init>(r1, r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjg.zzb(byte):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zzc(byte[] r3, int r4, int r5) throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r4 = r2.zzb     // Catch: java.lang.IndexOutOfBoundsException -> L13
            int r0 = r2.zzd     // Catch: java.lang.IndexOutOfBoundsException -> L13
            r1 = 0
            java.lang.System.arraycopy(r3, r1, r4, r0, r5)     // Catch: java.lang.IndexOutOfBoundsException -> L13
            int r3 = r2.zzd     // Catch: java.lang.IndexOutOfBoundsException -> L13
            int r3 = r3 + r5
            r2.zzd = r3     // Catch: java.lang.IndexOutOfBoundsException -> L13
            return
        L13:
            r3 = move-exception
            com.google.android.gms.internal.measurement.zzjh r4 = new com.google.android.gms.internal.measurement.zzjh
            int r0 = r2.zzd
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r2.zzc
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r0, r1, r5}
            java.lang.String r0 = "Pos: %d, limit: %d, len: %d"
            java.lang.String r5 = java.lang.String.format(r0, r5)
            r4.<init>(r5, r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjg.zzc(byte[], int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.measurement.zzjj
    public final void zzq(int r5) throws java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r5 & (-128(0xffffffffffffff80, float:NaN))
            if (r0 != 0) goto L15
            byte[] r0 = r4.zzb     // Catch: java.lang.IndexOutOfBoundsException -> L27
            int r1 = r4.zzd     // Catch: java.lang.IndexOutOfBoundsException -> L27
            int r2 = r1 + 1
            r4.zzd = r2     // Catch: java.lang.IndexOutOfBoundsException -> L27
            byte r5 = (byte) r5     // Catch: java.lang.IndexOutOfBoundsException -> L27
            r0[r1] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L27
            return
        L15:
            byte[] r0 = r4.zzb     // Catch: java.lang.IndexOutOfBoundsException -> L27
            int r1 = r4.zzd     // Catch: java.lang.IndexOutOfBoundsException -> L27
            int r2 = r1 + 1
            r4.zzd = r2     // Catch: java.lang.IndexOutOfBoundsException -> L27
            r2 = r5 & 127(0x7f, float:1.78E-43)
            r2 = r2 | 128(0x80, float:1.8E-43)
            byte r2 = (byte) r2     // Catch: java.lang.IndexOutOfBoundsException -> L27
            r0[r1] = r2     // Catch: java.lang.IndexOutOfBoundsException -> L27
            int r5 = r5 >>> 7
            goto L5
        L27:
            r5 = move-exception
            com.google.android.gms.internal.measurement.zzjh r0 = new com.google.android.gms.internal.measurement.zzjh
            int r1 = r4.zzd
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r2 = r4.zzc
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r3}
            java.lang.String r2 = "Pos: %d, limit: %d, len: %d"
            java.lang.String r1 = java.lang.String.format(r2, r1)
            r0.<init>(r1, r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjg.zzq(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.measurement.zzjj
    public final void zzs(long r10) throws java.io.IOException {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = com.google.android.gms.internal.measurement.zzjj.zzF()
            r1 = 7
            r2 = 0
            r4 = -128(0xffffffffffffff80, double:NaN)
            if (r0 == 0) goto L42
            int r0 = r9.zzc
            int r6 = r9.zzd
            int r0 = r0 - r6
            r6 = 10
            if (r0 < r6) goto L42
        L19:
            long r6 = r10 & r4
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 != 0) goto L2e
            byte[] r0 = r9.zzb
            int r1 = r9.zzd
            int r2 = r1 + 1
            r9.zzd = r2
            long r1 = (long) r1
            int r10 = (int) r10
            byte r10 = (byte) r10
            com.google.android.gms.internal.measurement.zzmv.zzn(r0, r1, r10)
            return
        L2e:
            byte[] r0 = r9.zzb
            int r6 = r9.zzd
            int r7 = r6 + 1
            r9.zzd = r7
            long r6 = (long) r6
            int r8 = (int) r10
            r8 = r8 & 127(0x7f, float:1.78E-43)
            r8 = r8 | 128(0x80, float:1.8E-43)
            byte r8 = (byte) r8
            com.google.android.gms.internal.measurement.zzmv.zzn(r0, r6, r8)
            long r10 = r10 >>> r1
            goto L19
        L42:
            long r6 = r10 & r4
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 != 0) goto L55
            byte[] r0 = r9.zzb     // Catch: java.lang.IndexOutOfBoundsException -> L67
            int r1 = r9.zzd     // Catch: java.lang.IndexOutOfBoundsException -> L67
            int r2 = r1 + 1
            r9.zzd = r2     // Catch: java.lang.IndexOutOfBoundsException -> L67
            int r10 = (int) r10     // Catch: java.lang.IndexOutOfBoundsException -> L67
            byte r10 = (byte) r10     // Catch: java.lang.IndexOutOfBoundsException -> L67
            r0[r1] = r10     // Catch: java.lang.IndexOutOfBoundsException -> L67
            return
        L55:
            byte[] r0 = r9.zzb     // Catch: java.lang.IndexOutOfBoundsException -> L67
            int r6 = r9.zzd     // Catch: java.lang.IndexOutOfBoundsException -> L67
            int r7 = r6 + 1
            r9.zzd = r7     // Catch: java.lang.IndexOutOfBoundsException -> L67
            int r7 = (int) r10     // Catch: java.lang.IndexOutOfBoundsException -> L67
            r7 = r7 & 127(0x7f, float:1.78E-43)
            r7 = r7 | 128(0x80, float:1.8E-43)
            byte r7 = (byte) r7     // Catch: java.lang.IndexOutOfBoundsException -> L67
            r0[r6] = r7     // Catch: java.lang.IndexOutOfBoundsException -> L67
            long r10 = r10 >>> r1
            goto L42
        L67:
            r10 = move-exception
            com.google.android.gms.internal.measurement.zzjh r11 = new com.google.android.gms.internal.measurement.zzjh
            int r0 = r9.zzd
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r9.zzc
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1, r2}
            java.lang.String r1 = "Pos: %d, limit: %d, len: %d"
            java.lang.String r0 = java.lang.String.format(r1, r0)
            r11.<init>(r0, r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjg.zzs(long):void");
    }
}
