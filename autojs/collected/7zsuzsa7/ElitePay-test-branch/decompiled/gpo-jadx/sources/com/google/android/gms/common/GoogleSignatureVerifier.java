package com.google.android.gms.common;

import android.content.Context;
import com.google.errorprone.annotations.CheckReturnValue;
import com.google.errorprone.annotations.RestrictedInheritance;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
@RestrictedInheritance(allowedOnPath = ".*java.*/com/google/android/gms/common/testing/.*", explanation = "Sub classing of GMS Core's APIs are restricted to testing fakes.", link = "go/gmscore-restrictedinheritance")
public class GoogleSignatureVerifier {

    @Nullable
    private static GoogleSignatureVerifier zza;

    @Nullable
    private static volatile Set zzb;
    private final Context zzc;
    private volatile String zzd;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public GoogleSignatureVerifier(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            android.content.Context r2 = r2.getApplicationContext()
            r1.zzc = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.GoogleSignatureVerifier.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.android.gms.common.GoogleSignatureVerifier getInstance(android.content.Context r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r2)
            java.lang.Class<com.google.android.gms.common.GoogleSignatureVerifier> r0 = com.google.android.gms.common.GoogleSignatureVerifier.class
            monitor-enter(r0)
            com.google.android.gms.common.GoogleSignatureVerifier r1 = com.google.android.gms.common.GoogleSignatureVerifier.zza     // Catch: java.lang.Throwable -> L1d
            if (r1 != 0) goto L19
            com.google.android.gms.common.zzn.zze(r2)     // Catch: java.lang.Throwable -> L1d
            com.google.android.gms.common.GoogleSignatureVerifier r1 = new com.google.android.gms.common.GoogleSignatureVerifier     // Catch: java.lang.Throwable -> L1d
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L1d
            com.google.android.gms.common.GoogleSignatureVerifier.zza = r1     // Catch: java.lang.Throwable -> L1d
        L19:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            com.google.android.gms.common.GoogleSignatureVerifier r2 = com.google.android.gms.common.GoogleSignatureVerifier.zza
            return r2
        L1d:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.GoogleSignatureVerifier.getInstance(android.content.Context):com.google.android.gms.common.GoogleSignatureVerifier");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @javax.annotation.Nullable
    static final com.google.android.gms.common.zzj zza(android.content.pm.PackageInfo r3, com.google.android.gms.common.zzj... r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.pm.Signature[] r0 = r3.signatures
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            android.content.pm.Signature[] r0 = r3.signatures
            int r0 = r0.length
            r2 = 1
            if (r0 == r2) goto L19
            java.lang.String r3 = "GoogleSignatureVerifier"
            java.lang.String r4 = "Package has more than one signature."
            android.util.Log.w(r3, r4)
            return r1
        L19:
            com.google.android.gms.common.zzk r0 = new com.google.android.gms.common.zzk
            android.content.pm.Signature[] r3 = r3.signatures
            r2 = 0
            r3 = r3[r2]
            byte[] r3 = r3.toByteArray()
            r0.<init>(r3)
        L27:
            int r3 = r4.length
            if (r2 >= r3) goto L38
            r3 = r4[r2]
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L35
            r3 = r4[r2]
            return r3
        L35:
            int r2 = r2 + 1
            goto L27
        L38:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.GoogleSignatureVerifier.zza(android.content.pm.PackageInfo, com.google.android.gms.common.zzj[]):com.google.android.gms.common.zzj");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final boolean zzb(android.content.pm.PackageInfo r4, boolean r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1 = 0
            if (r5 == 0) goto L2c
            if (r4 == 0) goto L2c
            java.lang.String r2 = "com.android.vending"
            java.lang.String r3 = r4.packageName
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L1f
            java.lang.String r2 = "com.google.android.gms"
            java.lang.String r3 = r4.packageName
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L2c
        L1f:
            android.content.pm.ApplicationInfo r5 = r4.applicationInfo
            if (r5 != 0) goto L25
        L23:
            r5 = r1
            goto L2c
        L25:
            int r5 = r5.flags
            r5 = r5 & 129(0x81, float:1.81E-43)
            if (r5 == 0) goto L23
            r5 = r0
        L2c:
            if (r4 == 0) goto L4a
            android.content.pm.Signature[] r2 = r4.signatures
            if (r2 == 0) goto L4a
            if (r5 == 0) goto L3b
            com.google.android.gms.common.zzj[] r5 = com.google.android.gms.common.zzm.zza
            com.google.android.gms.common.zzj r4 = zza(r4, r5)
            goto L47
        L3b:
            com.google.android.gms.common.zzj[] r5 = new com.google.android.gms.common.zzj[r0]
            com.google.android.gms.common.zzj[] r2 = com.google.android.gms.common.zzm.zza
            r2 = r2[r1]
            r5[r1] = r2
            com.google.android.gms.common.zzj r4 = zza(r4, r5)
        L47:
            if (r4 == 0) goto L4a
            return r0
        L4a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.GoogleSignatureVerifier.zzb(android.content.pm.PackageInfo, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final com.google.android.gms.common.zzx zzc(java.lang.String r6, boolean r7, boolean r8) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r7 = "null pkg"
            if (r6 != 0) goto Le
            com.google.android.gms.common.zzx r6 = com.google.android.gms.common.zzx.zzc(r7)
            return r6
        Le:
            java.lang.String r8 = r5.zzd
            boolean r8 = r6.equals(r8)
            if (r8 != 0) goto L99
            boolean r8 = com.google.android.gms.common.zzn.zzg()
            r0 = 0
            if (r8 == 0) goto L28
            android.content.Context r7 = r5.zzc
            boolean r7 = com.google.android.gms.common.GooglePlayServicesUtilLight.honorsDebugCertificates(r7)
            com.google.android.gms.common.zzx r7 = com.google.android.gms.common.zzn.zzb(r6, r7, r0, r0)
            goto L86
        L28:
            android.content.Context r8 = r5.zzc     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L8d
            android.content.pm.PackageManager r8 = r8.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L8d
            r1 = 64
            android.content.pm.PackageInfo r8 = r8.getPackageInfo(r6, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L8d
            android.content.Context r1 = r5.zzc
            boolean r1 = com.google.android.gms.common.GooglePlayServicesUtilLight.honorsDebugCertificates(r1)
            if (r8 != 0) goto L41
            com.google.android.gms.common.zzx r7 = com.google.android.gms.common.zzx.zzc(r7)
            goto L86
        L41:
            android.content.pm.Signature[] r7 = r8.signatures
            if (r7 == 0) goto L80
            android.content.pm.Signature[] r7 = r8.signatures
            int r7 = r7.length
            r2 = 1
            if (r7 == r2) goto L4c
            goto L80
        L4c:
            com.google.android.gms.common.zzk r7 = new com.google.android.gms.common.zzk
            android.content.pm.Signature[] r3 = r8.signatures
            r3 = r3[r0]
            byte[] r3 = r3.toByteArray()
            r7.<init>(r3)
            java.lang.String r3 = r8.packageName
            com.google.android.gms.common.zzx r1 = com.google.android.gms.common.zzn.zza(r3, r7, r1, r0)
            boolean r4 = r1.zza
            if (r4 == 0) goto L7e
            android.content.pm.ApplicationInfo r4 = r8.applicationInfo
            if (r4 == 0) goto L7e
            android.content.pm.ApplicationInfo r8 = r8.applicationInfo
            int r8 = r8.flags
            r8 = r8 & 2
            if (r8 == 0) goto L7e
            com.google.android.gms.common.zzx r7 = com.google.android.gms.common.zzn.zza(r3, r7, r0, r2)
            boolean r7 = r7.zza
            if (r7 == 0) goto L7e
            java.lang.String r7 = "debuggable release cert app rejected"
            com.google.android.gms.common.zzx r7 = com.google.android.gms.common.zzx.zzc(r7)
            goto L86
        L7e:
            r7 = r1
            goto L86
        L80:
            java.lang.String r7 = "single cert required"
            com.google.android.gms.common.zzx r7 = com.google.android.gms.common.zzx.zzc(r7)
        L86:
            boolean r8 = r7.zza
            if (r8 == 0) goto L8c
            r5.zzd = r6
        L8c:
            return r7
        L8d:
            r7 = move-exception
            java.lang.String r8 = "no pkg "
            java.lang.String r6 = r8.concat(r6)
            com.google.android.gms.common.zzx r6 = com.google.android.gms.common.zzx.zzd(r6, r7)
            return r6
        L99:
            com.google.android.gms.common.zzx r6 = com.google.android.gms.common.zzx.zzb()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.GoogleSignatureVerifier.zzc(java.lang.String, boolean, boolean):com.google.android.gms.common.zzx");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isGooglePublicSignedPackage(android.content.pm.PackageInfo r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r4 != 0) goto L9
            return r0
        L9:
            boolean r1 = zzb(r4, r0)
            r2 = 1
            if (r1 == 0) goto L11
            return r2
        L11:
            boolean r4 = zzb(r4, r2)
            if (r4 == 0) goto L27
            android.content.Context r4 = r3.zzc
            boolean r4 = com.google.android.gms.common.GooglePlayServicesUtilLight.honorsDebugCertificates(r4)
            if (r4 == 0) goto L20
            return r2
        L20:
            java.lang.String r4 = "GoogleSignatureVerifier"
            java.lang.String r1 = "Test-keys aren't accepted on this build."
            android.util.Log.w(r4, r1)
        L27:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.GoogleSignatureVerifier.isGooglePublicSignedPackage(android.content.pm.PackageInfo):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isPackageGoogleSigned(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            com.google.android.gms.common.zzx r2 = r1.zzc(r2, r0, r0)
            r2.zze()
            boolean r2 = r2.zza
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.GoogleSignatureVerifier.isPackageGoogleSigned(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isUidGoogleSigned(int r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r5.zzc
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            java.lang.String[] r6 = r0.getPackagesForUid(r6)
            if (r6 == 0) goto L2c
            int r0 = r6.length
            if (r0 != 0) goto L15
            goto L2c
        L15:
            r1 = 0
            r2 = 0
            r3 = r1
        L18:
            if (r3 >= r0) goto L28
            r2 = r6[r3]
            com.google.android.gms.common.zzx r2 = r5.zzc(r2, r1, r1)
            boolean r4 = r2.zza
            if (r4 == 0) goto L25
            goto L32
        L25:
            int r3 = r3 + 1
            goto L18
        L28:
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r2)
            goto L32
        L2c:
            java.lang.String r6 = "no pkgs"
            com.google.android.gms.common.zzx r2 = com.google.android.gms.common.zzx.zzc(r6)
        L32:
            r2.zze()
            boolean r6 = r2.zza
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.GoogleSignatureVerifier.isUidGoogleSigned(int):boolean");
    }
}
