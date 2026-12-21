package com.google.android.gms.common;

import com.google.errorprone.annotations.CheckReturnValue;
import com.google.errorprone.annotations.RestrictedInheritance;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
@RestrictedInheritance(allowedOnPath = ".*javatests.*/com/google/android/gms/common/.*", explanation = "Sub classing of GMS Core's APIs are restricted to testing fakes.", link = "go/gmscore-restrictedinheritance")
public class PackageSignatureVerifier {
    private static zzad zza;
    private volatile zzac zzb;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public PackageSignatureVerifier() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.PackageSignatureVerifier.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.android.gms.common.zzad zza() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.google.android.gms.common.zzad> r0 = com.google.android.gms.common.zzad.class
            monitor-enter(r0)
            com.google.android.gms.common.zzad r1 = com.google.android.gms.common.PackageSignatureVerifier.zza     // Catch: java.lang.Throwable -> L17
            if (r1 != 0) goto L13
            com.google.android.gms.common.zzad r1 = new com.google.android.gms.common.zzad     // Catch: java.lang.Throwable -> L17
            r1.<init>()     // Catch: java.lang.Throwable -> L17
            com.google.android.gms.common.PackageSignatureVerifier.zza = r1     // Catch: java.lang.Throwable -> L17
        L13:
            com.google.android.gms.common.zzad r1 = com.google.android.gms.common.PackageSignatureVerifier.zza     // Catch: java.lang.Throwable -> L17
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            return r1
        L17:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.PackageSignatureVerifier.zza():com.google.android.gms.common.zzad");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.android.gms.common.PackageVerificationResult queryPackageSignatureVerified(android.content.Context r3, java.lang.String r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r3 = com.google.android.gms.common.GooglePlayServicesUtilLight.honorsDebugCertificates(r3)
            zza()
            boolean r0 = com.google.android.gms.common.zzn.zzf()
            if (r0 == 0) goto L67
            r0 = 1
            if (r0 == r3) goto L18
            java.lang.String r0 = "-0"
            goto L1a
        L18:
            java.lang.String r0 = "-1"
        L1a:
            java.lang.String r1 = java.lang.String.valueOf(r4)
            java.lang.String r0 = r1.concat(r0)
            com.google.android.gms.common.zzac r1 = r2.zzb
            if (r1 == 0) goto L39
            com.google.android.gms.common.zzac r1 = r2.zzb
            java.lang.String r1 = com.google.android.gms.common.zzac.zzb(r1)
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L39
            com.google.android.gms.common.zzac r3 = r2.zzb
            com.google.android.gms.common.PackageVerificationResult r3 = com.google.android.gms.common.zzac.zza(r3)
            goto L66
        L39:
            zza()
            r1 = 0
            com.google.android.gms.common.zzx r3 = com.google.android.gms.common.zzn.zzc(r4, r3, r1, r1)
            boolean r1 = r3.zza
            if (r1 == 0) goto L59
            com.google.android.gms.common.zzac r1 = new com.google.android.gms.common.zzac
            int r3 = r3.zzd
            com.google.android.gms.common.PackageVerificationResult r3 = com.google.android.gms.common.PackageVerificationResult.zzd(r4, r3)
            r1.<init>(r0, r3)
            r2.zzb = r1
            com.google.android.gms.common.zzac r3 = r2.zzb
            com.google.android.gms.common.PackageVerificationResult r3 = com.google.android.gms.common.zzac.zza(r3)
            goto L66
        L59:
            java.lang.String r0 = r3.zzb
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r0)
            java.lang.String r0 = r3.zzb
            java.lang.Throwable r3 = r3.zzc
            com.google.android.gms.common.PackageVerificationResult r3 = com.google.android.gms.common.PackageVerificationResult.zza(r4, r0, r3)
        L66:
            return r3
        L67:
            com.google.android.gms.common.zzae r3 = new com.google.android.gms.common.zzae
            r3.<init>()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.PackageSignatureVerifier.queryPackageSignatureVerified(android.content.Context, java.lang.String):com.google.android.gms.common.PackageVerificationResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.android.gms.common.PackageVerificationResult queryPackageSignatureVerifiedWithRetry(android.content.Context r3, java.lang.String r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.PackageVerificationResult r0 = r2.queryPackageSignatureVerified(r3, r4)     // Catch: java.lang.SecurityException -> Ld
            r0.zzb()     // Catch: java.lang.SecurityException -> Ld
            goto L21
        Ld:
            r0 = move-exception
            com.google.android.gms.common.PackageVerificationResult r3 = r2.queryPackageSignatureVerified(r3, r4)
            boolean r4 = r3.zzc()
            if (r4 == 0) goto L20
            java.lang.String r4 = "PkgSignatureVerifier"
            java.lang.String r1 = "Got flaky result during package signature verification"
            android.util.Log.e(r4, r1, r0)
            return r3
        L20:
            r0 = r3
        L21:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.PackageSignatureVerifier.queryPackageSignatureVerifiedWithRetry(android.content.Context, java.lang.String):com.google.android.gms.common.PackageVerificationResult");
    }
}
