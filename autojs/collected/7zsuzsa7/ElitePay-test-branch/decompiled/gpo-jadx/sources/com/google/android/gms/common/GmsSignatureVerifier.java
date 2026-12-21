package com.google.android.gms.common;

import com.google.errorprone.annotations.RestrictedInheritance;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
@RestrictedInheritance(allowedOnPath = ".*javatests/com/google/android/gmscore/integ/client/common/robolectric/.*", explanation = "Sub classing of GMS Core's APIs are restricted to testing fakes.", link = "go/gmscore-restrictedinheritance")
public class GmsSignatureVerifier {
    private static final zzab zza;
    private static final zzab zzb;
    private static final HashMap zzc;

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
            com.google.android.gms.common.zzz r0 = new com.google.android.gms.common.zzz
            r0.<init>()
            java.lang.String r1 = "com.google.android.gms"
            r0.zzd(r1)
            r1 = 204200000(0xc2bd840, double:1.00888205E-315)
            r0.zza(r1)
            com.google.android.gms.common.zzl r1 = com.google.android.gms.common.zzn.zzd
            byte[] r1 = r1.zzf()
            com.google.android.gms.common.zzl r2 = com.google.android.gms.common.zzn.zzb
            byte[] r2 = r2.zzf()
            com.google.android.gms.internal.common.zzag r1 = com.google.android.gms.internal.common.zzag.zzn(r1, r2)
            r0.zzc(r1)
            com.google.android.gms.common.zzl r1 = com.google.android.gms.common.zzn.zzc
            byte[] r1 = r1.zzf()
            com.google.android.gms.common.zzl r2 = com.google.android.gms.common.zzn.zza
            byte[] r2 = r2.zzf()
            com.google.android.gms.internal.common.zzag r1 = com.google.android.gms.internal.common.zzag.zzn(r1, r2)
            r0.zzb(r1)
            com.google.android.gms.common.zzab r0 = r0.zze()
            com.google.android.gms.common.GmsSignatureVerifier.zza = r0
            com.google.android.gms.common.zzz r0 = new com.google.android.gms.common.zzz
            r0.<init>()
            java.lang.String r1 = "com.android.vending"
            r0.zzd(r1)
            r1 = 82240000(0x4e6e200, double:4.06319587E-316)
            r0.zza(r1)
            com.google.android.gms.common.zzl r1 = com.google.android.gms.common.zzn.zzd
            byte[] r1 = r1.zzf()
            com.google.android.gms.internal.common.zzag r1 = com.google.android.gms.internal.common.zzag.zzm(r1)
            r0.zzc(r1)
            com.google.android.gms.common.zzl r1 = com.google.android.gms.common.zzn.zzc
            byte[] r1 = r1.zzf()
            com.google.android.gms.internal.common.zzag r1 = com.google.android.gms.internal.common.zzag.zzm(r1)
            r0.zzb(r1)
            com.google.android.gms.common.zzab r0 = r0.zze()
            com.google.android.gms.common.GmsSignatureVerifier.zzb = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.google.android.gms.common.GmsSignatureVerifier.zzc = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.GmsSignatureVerifier.<clinit>():void");
    }
}
