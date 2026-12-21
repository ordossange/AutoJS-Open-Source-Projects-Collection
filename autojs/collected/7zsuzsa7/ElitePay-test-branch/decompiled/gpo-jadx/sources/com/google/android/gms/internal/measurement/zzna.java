package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzna {
    private static final zzmx zza;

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
            boolean r0 = com.google.android.gms.internal.measurement.zzmv.zzx()
            if (r0 == 0) goto L13
            boolean r0 = com.google.android.gms.internal.measurement.zzmv.zzy()
            if (r0 == 0) goto L13
            int r0 = com.google.android.gms.internal.measurement.zzin.zza
        L13:
            com.google.android.gms.internal.measurement.zzmy r0 = new com.google.android.gms.internal.measurement.zzmy
            r0.<init>()
            com.google.android.gms.internal.measurement.zzna.zza = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzna.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ int zza(byte[] r6, int r7, int r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r7 + (-1)
            r0 = r6[r0]
            int r8 = r8 - r7
            r1 = -12
            r2 = -1
            if (r8 == 0) goto L3c
            r3 = 1
            r4 = -65
            if (r8 == r3) goto L31
            r5 = 2
            if (r8 != r5) goto L2b
            r8 = r6[r7]
            int r7 = r7 + r3
            r6 = r6[r7]
            if (r0 > r1) goto L3e
            if (r8 > r4) goto L3e
            if (r6 <= r4) goto L23
            goto L3e
        L23:
            int r7 = r8 << 8
            r7 = r7 ^ r0
            int r6 = r6 << 16
            r0 = r7 ^ r6
            goto L3f
        L2b:
            java.lang.AssertionError r6 = new java.lang.AssertionError
            r6.<init>()
            throw r6
        L31:
            r6 = r6[r7]
            if (r0 > r1) goto L3e
            if (r6 <= r4) goto L38
            goto L3e
        L38:
            int r6 = r6 << 8
            r0 = r0 ^ r6
            goto L3f
        L3c:
            if (r0 <= r1) goto L3f
        L3e:
            r0 = r2
        L3f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzna.zza(byte[], int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int zzb(java.lang.CharSequence r7, byte[] r8, int r9, int r10) {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzna.zzb(java.lang.CharSequence, byte[], int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int zzc(java.lang.CharSequence r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r8.length()
            r1 = 0
            r2 = r1
        Lb:
            if (r2 >= r0) goto L18
            char r3 = r8.charAt(r2)
            r4 = 128(0x80, float:1.8E-43)
            if (r3 >= r4) goto L18
            int r2 = r2 + 1
            goto Lb
        L18:
            r3 = r0
        L19:
            if (r2 >= r0) goto L5e
            char r4 = r8.charAt(r2)
            r5 = 2048(0x800, float:2.87E-42)
            if (r4 >= r5) goto L2b
            int r4 = 127 - r4
            int r4 = r4 >>> 31
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L19
        L2b:
            int r4 = r8.length()
        L2f:
            if (r2 >= r4) goto L5d
            char r6 = r8.charAt(r2)
            if (r6 >= r5) goto L3d
            int r6 = 127 - r6
            int r6 = r6 >>> 31
            int r1 = r1 + r6
            goto L5a
        L3d:
            int r1 = r1 + 2
            r7 = 55296(0xd800, float:7.7486E-41)
            if (r6 < r7) goto L5a
            r7 = 57343(0xdfff, float:8.0355E-41)
            if (r6 > r7) goto L5a
            int r6 = java.lang.Character.codePointAt(r8, r2)
            r7 = 65536(0x10000, float:9.1835E-41)
            if (r6 < r7) goto L54
            int r2 = r2 + 1
            goto L5a
        L54:
            com.google.android.gms.internal.measurement.zzmz r8 = new com.google.android.gms.internal.measurement.zzmz
            r8.<init>(r2, r4)
            throw r8
        L5a:
            int r2 = r2 + 1
            goto L2f
        L5d:
            int r3 = r3 + r1
        L5e:
            if (r3 < r0) goto L61
            return r3
        L61:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "UTF-8 length does not fit in int: "
            r0.<init>(r1)
            long r1 = (long) r3
            r3 = 4294967296(0x100000000, double:2.121995791E-314)
            long r1 = r1 + r3
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzna.zzc(java.lang.CharSequence):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.lang.String zzd(byte[] r9, int r10, int r11) throws com.google.android.gms.internal.measurement.zzkm {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r9.length
            r1 = r10 | r11
            int r2 = r0 - r10
            int r2 = r2 - r11
            r1 = r1 | r2
            if (r1 < 0) goto La7
            int r0 = r10 + r11
            char[] r11 = new char[r11]
            r7 = 0
            r1 = r7
        L14:
            if (r10 >= r0) goto L28
            r2 = r9[r10]
            boolean r3 = com.google.android.gms.internal.measurement.zzmw.zzd(r2)
            if (r3 != 0) goto L1f
            goto L28
        L1f:
            int r10 = r10 + 1
            int r3 = r1 + 1
            char r2 = (char) r2
            r11[r1] = r2
            r1 = r3
            goto L14
        L28:
            r8 = r1
        L29:
            if (r10 >= r0) goto La1
            int r1 = r10 + 1
            r2 = r9[r10]
            boolean r3 = com.google.android.gms.internal.measurement.zzmw.zzd(r2)
            if (r3 == 0) goto L50
            int r10 = r8 + 1
            char r2 = (char) r2
            r11[r8] = r2
            r8 = r10
            r10 = r1
        L3c:
            if (r10 >= r0) goto L29
            r1 = r9[r10]
            boolean r2 = com.google.android.gms.internal.measurement.zzmw.zzd(r1)
            if (r2 != 0) goto L47
            goto L29
        L47:
            int r10 = r10 + 1
            int r2 = r8 + 1
            char r1 = (char) r1
            r11[r8] = r1
            r8 = r2
            goto L3c
        L50:
            r3 = -32
            if (r2 >= r3) goto L66
            if (r1 >= r0) goto L61
            int r10 = r10 + 2
            int r3 = r8 + 1
            r1 = r9[r1]
            com.google.android.gms.internal.measurement.zzmw.zzc(r2, r1, r11, r8)
            r8 = r3
            goto L29
        L61:
            com.google.android.gms.internal.measurement.zzkm r9 = com.google.android.gms.internal.measurement.zzkm.zzc()
            throw r9
        L66:
            r3 = -16
            if (r2 >= r3) goto L82
            int r3 = r0 + (-1)
            if (r1 >= r3) goto L7d
            int r3 = r10 + 2
            int r10 = r10 + 3
            int r4 = r8 + 1
            r1 = r9[r1]
            r3 = r9[r3]
            com.google.android.gms.internal.measurement.zzmw.zzb(r2, r1, r3, r11, r8)
            r8 = r4
            goto L29
        L7d:
            com.google.android.gms.internal.measurement.zzkm r9 = com.google.android.gms.internal.measurement.zzkm.zzc()
            throw r9
        L82:
            int r3 = r0 + (-2)
            if (r1 >= r3) goto L9c
            int r3 = r10 + 2
            int r4 = r10 + 3
            int r10 = r10 + 4
            r5 = r9[r1]
            r3 = r9[r3]
            r4 = r9[r4]
            r1 = r2
            r2 = r5
            r5 = r11
            r6 = r8
            com.google.android.gms.internal.measurement.zzmw.zza(r1, r2, r3, r4, r5, r6)
            int r8 = r8 + 2
            goto L29
        L9c:
            com.google.android.gms.internal.measurement.zzkm r9 = com.google.android.gms.internal.measurement.zzkm.zzc()
            throw r9
        La1:
            java.lang.String r9 = new java.lang.String
            r9.<init>(r11, r7, r8)
            return r9
        La7:
            java.lang.ArrayIndexOutOfBoundsException r9 = new java.lang.ArrayIndexOutOfBoundsException
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.Object[] r10 = new java.lang.Object[]{r0, r10, r11}
            java.lang.String r11 = "buffer length=%d, index=%d, size=%d"
            java.lang.String r10 = java.lang.String.format(r11, r10)
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzna.zzd(byte[], int, int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean zze(byte[] r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.internal.measurement.zzmx r0 = com.google.android.gms.internal.measurement.zzna.zza
            r1 = 0
            int r2 = r3.length
            boolean r3 = r0.zzb(r3, r1, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzna.zze(byte[]):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean zzf(byte[] r1, int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.internal.measurement.zzmx r0 = com.google.android.gms.internal.measurement.zzna.zza
            boolean r1 = r0.zzb(r1, r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzna.zzf(byte[], int, int):boolean");
    }
}
