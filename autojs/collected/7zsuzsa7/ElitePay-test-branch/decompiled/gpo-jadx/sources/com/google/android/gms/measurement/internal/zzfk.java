package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfk {
    final /* synthetic */ zzfp zza;
    private final String zzb;
    private final Bundle zzc;
    private Bundle zzd;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zzfk(com.google.android.gms.measurement.internal.zzfp r2, java.lang.String r3, android.os.Bundle r4) {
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
            java.lang.String r2 = "default_event_parameters"
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r2)
            r1.zzb = r2
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            r1.zzc = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfk.<init>(com.google.android.gms.measurement.internal.zzfp, java.lang.String, android.os.Bundle):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final android.os.Bundle zza() {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfk.zza():android.os.Bundle");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zzb(android.os.Bundle r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r9 != 0) goto Lc
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
        Lc:
            com.google.android.gms.measurement.internal.zzfp r0 = r8.zza
            android.content.SharedPreferences r0 = r0.zza()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            int r1 = r9.size()
            if (r1 != 0) goto L23
            java.lang.String r1 = r8.zzb
            r0.remove(r1)
            goto Laa
        L23:
            java.lang.String r1 = r8.zzb
            org.json.JSONArray r2 = new org.json.JSONArray
            r2.<init>()
            java.util.Set r3 = r9.keySet()
            java.util.Iterator r3 = r3.iterator()
        L32:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto La3
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r9.get(r4)
            if (r5 == 0) goto L32
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: org.json.JSONException -> L90
            r6.<init>()     // Catch: org.json.JSONException -> L90
            java.lang.String r7 = "n"
            r6.put(r7, r4)     // Catch: org.json.JSONException -> L90
            java.lang.String r4 = "v"
            java.lang.String r7 = r5.toString()     // Catch: org.json.JSONException -> L90
            r6.put(r4, r7)     // Catch: org.json.JSONException -> L90
            boolean r4 = r5 instanceof java.lang.String     // Catch: org.json.JSONException -> L90
            java.lang.String r7 = "t"
            if (r4 == 0) goto L63
            java.lang.String r4 = "s"
            r6.put(r7, r4)     // Catch: org.json.JSONException -> L90
            goto L76
        L63:
            boolean r4 = r5 instanceof java.lang.Long     // Catch: org.json.JSONException -> L90
            if (r4 == 0) goto L6d
            java.lang.String r4 = "l"
            r6.put(r7, r4)     // Catch: org.json.JSONException -> L90
            goto L76
        L6d:
            boolean r4 = r5 instanceof java.lang.Double     // Catch: org.json.JSONException -> L90
            if (r4 == 0) goto L7a
            java.lang.String r4 = "d"
            r6.put(r7, r4)     // Catch: org.json.JSONException -> L90
        L76:
            r2.put(r6)     // Catch: org.json.JSONException -> L90
            goto L32
        L7a:
            com.google.android.gms.measurement.internal.zzfp r4 = r8.zza     // Catch: org.json.JSONException -> L90
            com.google.android.gms.measurement.internal.zzgk r4 = r4.zzs     // Catch: org.json.JSONException -> L90
            com.google.android.gms.measurement.internal.zzfa r4 = r4.zzay()     // Catch: org.json.JSONException -> L90
            com.google.android.gms.measurement.internal.zzey r4 = r4.zzd()     // Catch: org.json.JSONException -> L90
            java.lang.String r6 = "Cannot serialize bundle value to SharedPreferences. Type"
            java.lang.Class r5 = r5.getClass()     // Catch: org.json.JSONException -> L90
            r4.zzb(r6, r5)     // Catch: org.json.JSONException -> L90
            goto L32
        L90:
            r4 = move-exception
            com.google.android.gms.measurement.internal.zzfp r5 = r8.zza
            com.google.android.gms.measurement.internal.zzgk r5 = r5.zzs
            com.google.android.gms.measurement.internal.zzfa r5 = r5.zzay()
            com.google.android.gms.measurement.internal.zzey r5 = r5.zzd()
            java.lang.String r6 = "Cannot serialize bundle value to SharedPreferences"
            r5.zzb(r6, r4)
            goto L32
        La3:
            java.lang.String r2 = r2.toString()
            r0.putString(r1, r2)
        Laa:
            r0.apply()
            r8.zzd = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfk.zzb(android.os.Bundle):void");
    }
}
