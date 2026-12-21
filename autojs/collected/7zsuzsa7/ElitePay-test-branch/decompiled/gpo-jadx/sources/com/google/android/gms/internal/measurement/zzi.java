package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzi {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.android.gms.internal.measurement.zzap zza(com.google.android.gms.internal.measurement.zzgx r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 != 0) goto La
            com.google.android.gms.internal.measurement.zzap r3 = com.google.android.gms.internal.measurement.zzap.zzf
            return r3
        La:
            int r0 = r3.zzj()
            int r0 = r0 + (-1)
            r1 = 1
            if (r0 == r1) goto L84
            r1 = 2
            r2 = 0
            if (r0 == r1) goto L6a
            r1 = 3
            if (r0 == r1) goto L50
            r1 = 4
            if (r0 != r1) goto L48
            java.util.List r0 = r3.zze()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L2a:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L3e
            java.lang.Object r2 = r0.next()
            com.google.android.gms.internal.measurement.zzgx r2 = (com.google.android.gms.internal.measurement.zzgx) r2
            com.google.android.gms.internal.measurement.zzap r2 = zza(r2)
            r1.add(r2)
            goto L2a
        L3e:
            java.lang.String r3 = r3.zzc()
            com.google.android.gms.internal.measurement.zzaq r0 = new com.google.android.gms.internal.measurement.zzaq
            r0.<init>(r3, r1)
            return r0
        L48:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unknown type found. Cannot convert entity"
            r3.<init>(r0)
            throw r3
        L50:
            boolean r0 = r3.zzg()
            if (r0 == 0) goto L64
            com.google.android.gms.internal.measurement.zzaf r0 = new com.google.android.gms.internal.measurement.zzaf
            boolean r3 = r3.zzf()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r0.<init>(r3)
            return r0
        L64:
            com.google.android.gms.internal.measurement.zzaf r3 = new com.google.android.gms.internal.measurement.zzaf
            r3.<init>(r2)
            return r3
        L6a:
            boolean r0 = r3.zzh()
            if (r0 == 0) goto L7e
            com.google.android.gms.internal.measurement.zzah r0 = new com.google.android.gms.internal.measurement.zzah
            double r1 = r3.zza()
            java.lang.Double r3 = java.lang.Double.valueOf(r1)
            r0.<init>(r3)
            return r0
        L7e:
            com.google.android.gms.internal.measurement.zzah r3 = new com.google.android.gms.internal.measurement.zzah
            r3.<init>(r2)
            return r3
        L84:
            boolean r0 = r3.zzi()
            if (r0 == 0) goto L94
            com.google.android.gms.internal.measurement.zzat r0 = new com.google.android.gms.internal.measurement.zzat
            java.lang.String r3 = r3.zzd()
            r0.<init>(r3)
            return r0
        L94:
            com.google.android.gms.internal.measurement.zzap r3 = com.google.android.gms.internal.measurement.zzap.zzm
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzi.zza(com.google.android.gms.internal.measurement.zzgx):com.google.android.gms.internal.measurement.zzap");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.android.gms.internal.measurement.zzap zzb(java.lang.Object r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 != 0) goto La
            com.google.android.gms.internal.measurement.zzap r5 = com.google.android.gms.internal.measurement.zzap.zzg
            return r5
        La:
            boolean r0 = r5 instanceof java.lang.String
            if (r0 == 0) goto L16
            com.google.android.gms.internal.measurement.zzat r0 = new com.google.android.gms.internal.measurement.zzat
            java.lang.String r5 = (java.lang.String) r5
            r0.<init>(r5)
            return r0
        L16:
            boolean r0 = r5 instanceof java.lang.Double
            if (r0 == 0) goto L22
            com.google.android.gms.internal.measurement.zzah r0 = new com.google.android.gms.internal.measurement.zzah
            java.lang.Double r5 = (java.lang.Double) r5
            r0.<init>(r5)
            return r0
        L22:
            boolean r0 = r5 instanceof java.lang.Long
            if (r0 == 0) goto L36
            com.google.android.gms.internal.measurement.zzah r0 = new com.google.android.gms.internal.measurement.zzah
            java.lang.Long r5 = (java.lang.Long) r5
            double r1 = r5.doubleValue()
            java.lang.Double r5 = java.lang.Double.valueOf(r1)
            r0.<init>(r5)
            return r0
        L36:
            boolean r0 = r5 instanceof java.lang.Integer
            if (r0 == 0) goto L4a
            com.google.android.gms.internal.measurement.zzah r0 = new com.google.android.gms.internal.measurement.zzah
            java.lang.Integer r5 = (java.lang.Integer) r5
            double r1 = r5.doubleValue()
            java.lang.Double r5 = java.lang.Double.valueOf(r1)
            r0.<init>(r5)
            return r0
        L4a:
            boolean r0 = r5 instanceof java.lang.Boolean
            if (r0 == 0) goto L56
            com.google.android.gms.internal.measurement.zzaf r0 = new com.google.android.gms.internal.measurement.zzaf
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            r0.<init>(r5)
            return r0
        L56:
            boolean r0 = r5 instanceof java.util.Map
            if (r0 == 0) goto L8c
            com.google.android.gms.internal.measurement.zzam r0 = new com.google.android.gms.internal.measurement.zzam
            r0.<init>()
            java.util.Map r5 = (java.util.Map) r5
            java.util.Set r1 = r5.keySet()
            java.util.Iterator r1 = r1.iterator()
        L69:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L8b
            java.lang.Object r2 = r1.next()
            java.lang.Object r3 = r5.get(r2)
            com.google.android.gms.internal.measurement.zzap r3 = zzb(r3)
            if (r2 == 0) goto L69
            boolean r4 = r2 instanceof java.lang.String
            if (r4 != 0) goto L85
            java.lang.String r2 = r2.toString()
        L85:
            java.lang.String r2 = (java.lang.String) r2
            r0.zzr(r2, r3)
            goto L69
        L8b:
            return r0
        L8c:
            boolean r0 = r5 instanceof java.util.List
            if (r0 == 0) goto Lb2
            com.google.android.gms.internal.measurement.zzae r0 = new com.google.android.gms.internal.measurement.zzae
            r0.<init>()
            java.util.List r5 = (java.util.List) r5
            java.util.Iterator r5 = r5.iterator()
        L9b:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto Lb1
            java.lang.Object r1 = r5.next()
            com.google.android.gms.internal.measurement.zzap r1 = zzb(r1)
            int r2 = r0.zzc()
            r0.zzq(r2, r1)
            goto L9b
        Lb1:
            return r0
        Lb2:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Invalid value type"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzi.zzb(java.lang.Object):com.google.android.gms.internal.measurement.zzap");
    }
}
