package com.google.android.gms.measurement.internal;

import java.net.URL;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzis implements Runnable {
    final /* synthetic */ zzit zza;
    private final URL zzb;
    private final String zzc;
    private final zzgi zzd;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zzis(com.google.android.gms.measurement.internal.zzit r2, java.lang.String r3, java.net.URL r4, byte[] r5, java.util.Map r6, com.google.android.gms.measurement.internal.zzgi r7, byte[] r8) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zza = r2
            r1.<init>()
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r3)
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r4)
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r7)
            r1.zzb = r4
            r1.zzd = r7
            r1.zzc = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzis.<init>(com.google.android.gms.measurement.internal.zzit, java.lang.String, java.net.URL, byte[], java.util.Map, com.google.android.gms.measurement.internal.zzgi, byte[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void zzb(int r9, java.lang.Exception r10, byte[] r11, java.util.Map r12) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzit r0 = r8.zza
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
            com.google.android.gms.measurement.internal.zzgh r0 = r0.zzaz()
            com.google.android.gms.measurement.internal.zzir r7 = new com.google.android.gms.measurement.internal.zzir
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            r0.zzp(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzis.zzb(int, java.lang.Exception, byte[], java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.lang.Runnable
    public final void run() {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzit r0 = r10.zza
            r0.zzax()
            r0 = 0
            r1 = 0
            com.google.android.gms.measurement.internal.zzit r2 = r10.zza     // Catch: java.lang.Throwable -> L8d java.io.IOException -> L9c
            java.net.URL r3 = r10.zzb     // Catch: java.lang.Throwable -> L8d java.io.IOException -> L9c
            java.net.URLConnection r3 = r3.openConnection()     // Catch: java.lang.Throwable -> L8d java.io.IOException -> L9c
            boolean r4 = r3 instanceof java.net.HttpURLConnection     // Catch: java.lang.Throwable -> L8d java.io.IOException -> L9c
            if (r4 == 0) goto L85
            java.net.HttpURLConnection r3 = (java.net.HttpURLConnection) r3     // Catch: java.lang.Throwable -> L8d java.io.IOException -> L9c
            r3.setDefaultUseCaches(r0)     // Catch: java.lang.Throwable -> L8d java.io.IOException -> L9c
            com.google.android.gms.measurement.internal.zzgk r4 = r2.zzs     // Catch: java.lang.Throwable -> L8d java.io.IOException -> L9c
            r4.zzf()     // Catch: java.lang.Throwable -> L8d java.io.IOException -> L9c
            r4 = 60000(0xea60, float:8.4078E-41)
            r3.setConnectTimeout(r4)     // Catch: java.lang.Throwable -> L8d java.io.IOException -> L9c
            com.google.android.gms.measurement.internal.zzgk r2 = r2.zzs     // Catch: java.lang.Throwable -> L8d java.io.IOException -> L9c
            r2.zzf()     // Catch: java.lang.Throwable -> L8d java.io.IOException -> L9c
            r2 = 61000(0xee48, float:8.5479E-41)
            r3.setReadTimeout(r2)     // Catch: java.lang.Throwable -> L8d java.io.IOException -> L9c
            r3.setInstanceFollowRedirects(r0)     // Catch: java.lang.Throwable -> L8d java.io.IOException -> L9c
            r2 = 1
            r3.setDoInput(r2)     // Catch: java.lang.Throwable -> L8d java.io.IOException -> L9c
            int r2 = r3.getResponseCode()     // Catch: java.lang.Throwable -> L7f java.io.IOException -> L82
            java.util.Map r4 = r3.getHeaderFields()     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7c
            java.io.ByteArrayOutputStream r5 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L6d
            r5.<init>()     // Catch: java.lang.Throwable -> L6d
            java.io.InputStream r6 = r3.getInputStream()     // Catch: java.lang.Throwable -> L6d
            r7 = 1024(0x400, float:1.435E-42)
            byte[] r7 = new byte[r7]     // Catch: java.lang.Throwable -> L6b
        L4f:
            int r8 = r6.read(r7)     // Catch: java.lang.Throwable -> L6b
            if (r8 <= 0) goto L59
            r5.write(r7, r0, r8)     // Catch: java.lang.Throwable -> L6b
            goto L4f
        L59:
            byte[] r0 = r5.toByteArray()     // Catch: java.lang.Throwable -> L6b
            if (r6 == 0) goto L62
            r6.close()     // Catch: java.lang.Throwable -> L75 java.io.IOException -> L77
        L62:
            if (r3 == 0) goto L67
            r3.disconnect()
        L67:
            r10.zzb(r2, r1, r0, r4)
            return
        L6b:
            r0 = move-exception
            goto L6f
        L6d:
            r0 = move-exception
            r6 = r1
        L6f:
            if (r6 == 0) goto L74
            r6.close()     // Catch: java.lang.Throwable -> L75 java.io.IOException -> L77
        L74:
            throw r0     // Catch: java.lang.Throwable -> L75 java.io.IOException -> L77
        L75:
            r0 = move-exception
            goto L93
        L77:
            r0 = move-exception
            goto La2
        L79:
            r0 = move-exception
            r4 = r1
            goto L93
        L7c:
            r0 = move-exception
            r4 = r1
            goto La2
        L7f:
            r2 = move-exception
            r4 = r1
            goto L90
        L82:
            r2 = move-exception
            r4 = r1
            goto L9f
        L85:
            java.io.IOException r2 = new java.io.IOException     // Catch: java.lang.Throwable -> L8d java.io.IOException -> L9c
            java.lang.String r3 = "Failed to obtain HTTP connection"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L8d java.io.IOException -> L9c
            throw r2     // Catch: java.lang.Throwable -> L8d java.io.IOException -> L9c
        L8d:
            r2 = move-exception
            r3 = r1
            r4 = r3
        L90:
            r9 = r2
            r2 = r0
            r0 = r9
        L93:
            if (r3 == 0) goto L98
            r3.disconnect()
        L98:
            r10.zzb(r2, r1, r1, r4)
            throw r0
        L9c:
            r2 = move-exception
            r3 = r1
            r4 = r3
        L9f:
            r9 = r2
            r2 = r0
            r0 = r9
        La2:
            if (r3 == 0) goto La7
            r3.disconnect()
        La7:
            r10.zzb(r2, r0, r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzis.run():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final /* synthetic */ void zza(int r8, java.lang.Exception r9, byte[] r10, java.util.Map r11) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.measurement.internal.zzgi r0 = r7.zzd
            java.lang.String r2 = r7.zzc
            com.google.android.gms.measurement.internal.zzgk r1 = r0.zza
            r3 = r8
            r4 = r9
            r5 = r10
            r6 = r11
            r1.zzC(r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzis.zza(int, java.lang.Exception, byte[], java.util.Map):void");
    }
}
