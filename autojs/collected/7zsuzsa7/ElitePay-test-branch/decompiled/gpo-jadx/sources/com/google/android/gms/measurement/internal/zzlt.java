package com.google.android.gms.measurement.internal;

import java.security.SecureRandom;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzlt extends zzhe {
    private static final String[] zza;
    private static final String[] zzb;
    private SecureRandom zzc;
    private final AtomicLong zzd;
    private int zze;
    private Integer zzf;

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
            r0 = 3
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.String r1 = "firebase_"
            r2 = 0
            r0[r2] = r1
            java.lang.String r1 = "google_"
            r3 = 1
            r0[r3] = r1
            r1 = 2
            java.lang.String r4 = "ga_"
            r0[r1] = r4
            com.google.android.gms.measurement.internal.zzlt.zza = r0
            java.lang.String[] r0 = new java.lang.String[r3]
            java.lang.String r1 = "_err"
            r0[r2] = r1
            com.google.android.gms.measurement.internal.zzlt.zzb = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    zzlt(com.google.android.gms.measurement.internal.zzgk r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>(r3)
            r3 = 0
            r2.zzf = r3
            java.util.concurrent.atomic.AtomicLong r3 = new java.util.concurrent.atomic.AtomicLong
            r0 = 0
            r3.<init>(r0)
            r2.zzd = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.<init>(com.google.android.gms.measurement.internal.zzgk):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.security.MessageDigest zzF() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            r1 = 2
            if (r0 >= r1) goto L16
            java.lang.String r1 = "MD5"
            java.security.MessageDigest r1 = java.security.MessageDigest.getInstance(r1)     // Catch: java.security.NoSuchAlgorithmException -> L13
            if (r1 != 0) goto L12
            goto L13
        L12:
            return r1
        L13:
            int r0 = r0 + 1
            goto L6
        L16:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzF():java.security.MessageDigest");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.util.ArrayList zzH(java.util.List r6) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzH(java.util.List):java.util.ArrayList");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void zzK(com.google.android.gms.measurement.internal.zziw r4, android.os.Bundle r5, boolean r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "_si"
            java.lang.String r1 = "_sn"
            java.lang.String r2 = "_sc"
            if (r5 == 0) goto L36
            if (r4 == 0) goto L36
            boolean r3 = r5.containsKey(r2)
            if (r3 == 0) goto L1a
            if (r6 == 0) goto L18
            goto L1a
        L18:
            r6 = 0
            goto L36
        L1a:
            java.lang.String r6 = r4.zza
            if (r6 == 0) goto L22
            r5.putString(r1, r6)
            goto L25
        L22:
            r5.remove(r1)
        L25:
            java.lang.String r6 = r4.zzb
            if (r6 == 0) goto L2d
            r5.putString(r2, r6)
            goto L30
        L2d:
            r5.remove(r2)
        L30:
            long r1 = r4.zzc
            r5.putLong(r0, r1)
            return
        L36:
            if (r5 == 0) goto L45
            if (r4 != 0) goto L45
            if (r6 == 0) goto L45
            r5.remove(r1)
            r5.remove(r2)
            r5.remove(r0)
        L45:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzK(com.google.android.gms.measurement.internal.zziw, android.os.Bundle, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean zzah(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L15
            java.lang.String r0 = "_"
            boolean r1 = r1.startsWith(r0)
            if (r1 == 0) goto L15
            r1 = 1
            return r1
        L15:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzah(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean zzai(java.lang.String r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r3)
            r0 = 0
            char r1 = r3.charAt(r0)
            r2 = 95
            if (r1 != r2) goto L1b
            java.lang.String r1 = "_ep"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L1a
            goto L1b
        L1a:
            return r0
        L1b:
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzai(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean zzaj(android.content.Context r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r4)
            r0 = 0
            android.content.pm.PackageManager r1 = r4.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L23
            if (r1 != 0) goto L10
            return r0
        L10:
            android.content.ComponentName r2 = new android.content.ComponentName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L23
            java.lang.String r3 = "com.google.android.gms.measurement.AppMeasurementReceiver"
            r2.<init>(r4, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L23
            android.content.pm.ActivityInfo r4 = r1.getReceiverInfo(r2, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L23
            if (r4 == 0) goto L23
            boolean r4 = r4.enabled     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L23
            if (r4 == 0) goto L23
            r4 = 1
            return r4
        L23:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzaj(android.content.Context):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean zzak(android.content.Context r1, boolean r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r1)
            java.lang.String r2 = "com.google.android.gms.measurement.AppMeasurementJobService"
            boolean r1 = zzat(r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzak(android.content.Context, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean zzal(java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String[] r0 = com.google.android.gms.measurement.internal.zzlt.zzb
            r1 = 0
            r0 = r0[r1]
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L11
            return r1
        L11:
            r2 = 1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzal(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static final boolean zzao(android.os.Bundle r5, int r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "_err"
            long r1 = r5.getLong(r0)
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L17
            long r1 = (long) r6
            r5.putLong(r0, r1)
            r5 = 1
            return r5
        L17:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzao(android.os.Bundle, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static final boolean zzap(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r1)
            java.lang.String r0 = "^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$"
            boolean r1 = r1.matches(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzap(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final int zzaq(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "_ldl"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L15
            com.google.android.gms.measurement.internal.zzgk r2 = r1.zzs
            r2.zzf()
            r2 = 2048(0x800, float:2.87E-42)
            return r2
        L15:
            java.lang.String r0 = "_id"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L25
            com.google.android.gms.measurement.internal.zzgk r2 = r1.zzs
            r2.zzf()
            r2 = 256(0x100, float:3.59E-43)
            return r2
        L25:
            java.lang.String r0 = "_lgclid"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L35
            com.google.android.gms.measurement.internal.zzgk r2 = r1.zzs
            r2.zzf()
            r2 = 100
            return r2
        L35:
            com.google.android.gms.measurement.internal.zzgk r2 = r1.zzs
            r2.zzf()
            r2 = 36
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzaq(java.lang.String):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final java.lang.Object zzar(int r3, java.lang.Object r4, boolean r5, boolean r6) {
        /*
            r2 = this;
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
            boolean r1 = r4 instanceof java.lang.Long
            if (r1 != 0) goto Lb8
            boolean r1 = r4 instanceof java.lang.Double
            if (r1 == 0) goto L13
            goto Lb8
        L13:
            boolean r1 = r4 instanceof java.lang.Integer
            if (r1 == 0) goto L23
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            long r3 = (long) r3
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            return r3
        L23:
            boolean r1 = r4 instanceof java.lang.Byte
            if (r1 == 0) goto L33
            java.lang.Byte r4 = (java.lang.Byte) r4
            byte r3 = r4.byteValue()
            long r3 = (long) r3
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            return r3
        L33:
            boolean r1 = r4 instanceof java.lang.Short
            if (r1 == 0) goto L43
            java.lang.Short r4 = (java.lang.Short) r4
            short r3 = r4.shortValue()
            long r3 = (long) r3
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            return r3
        L43:
            boolean r1 = r4 instanceof java.lang.Boolean
            if (r1 == 0) goto L5a
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r4 = 1
            if (r4 == r3) goto L53
            r3 = 0
            goto L55
        L53:
            r3 = 1
        L55:
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            return r3
        L5a:
            boolean r1 = r4 instanceof java.lang.Float
            if (r1 == 0) goto L69
            java.lang.Float r4 = (java.lang.Float) r4
            double r3 = r4.doubleValue()
            java.lang.Double r3 = java.lang.Double.valueOf(r3)
            return r3
        L69:
            boolean r1 = r4 instanceof java.lang.String
            if (r1 != 0) goto Laf
            boolean r1 = r4 instanceof java.lang.Character
            if (r1 != 0) goto Laf
            boolean r1 = r4 instanceof java.lang.CharSequence
            if (r1 == 0) goto L76
            goto Laf
        L76:
            if (r6 == 0) goto Lae
            boolean r3 = r4 instanceof android.os.Bundle[]
            if (r3 != 0) goto L80
            boolean r3 = r4 instanceof android.os.Parcelable[]
            if (r3 == 0) goto Lae
        L80:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            android.os.Parcelable[] r4 = (android.os.Parcelable[]) r4
            int r5 = r4.length
            r6 = 0
        L89:
            if (r6 >= r5) goto La3
            r0 = r4[r6]
            boolean r1 = r0 instanceof android.os.Bundle
            if (r1 == 0) goto La0
            android.os.Bundle r0 = (android.os.Bundle) r0
            android.os.Bundle r0 = r2.zzt(r0)
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto La0
            r3.add(r0)
        La0:
            int r6 = r6 + 1
            goto L89
        La3:
            int r4 = r3.size()
            android.os.Bundle[] r4 = new android.os.Bundle[r4]
            java.lang.Object[] r3 = r3.toArray(r4)
            return r3
        Lae:
            return r0
        Laf:
            java.lang.String r4 = r4.toString()
            java.lang.String r3 = r2.zzD(r4, r3, r5)
            return r3
        Lb8:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzar(int, java.lang.Object, boolean, boolean):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean zzas(java.lang.String r4, java.lang.String[] r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r5)
            int r0 = r5.length
            r1 = 0
            r2 = r1
        Lb:
            if (r2 >= r0) goto L1a
            r3 = r5[r2]
            boolean r3 = com.google.android.gms.measurement.internal.zzlr.zza(r4, r3)
            if (r3 == 0) goto L17
            r4 = 1
            return r4
        L17:
            int r2 = r2 + 1
            goto Lb
        L1a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzas(java.lang.String, java.lang.String[]):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean zzat(android.content.Context r3, java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            android.content.pm.PackageManager r1 = r3.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1e
            if (r1 != 0) goto Ld
            return r0
        Ld:
            android.content.ComponentName r2 = new android.content.ComponentName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1e
            r2.<init>(r3, r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1e
            android.content.pm.ServiceInfo r3 = r1.getServiceInfo(r2, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1e
            if (r3 == 0) goto L1e
            boolean r3 = r3.enabled     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1e
            if (r3 == 0) goto L1e
            r3 = 1
            return r3
        L1e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzat(android.content.Context, java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static long zzp(byte[] r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r8)
            int r0 = r8.length
            r1 = 0
            if (r0 <= 0) goto Le
            r2 = 1
            goto Lf
        Le:
            r2 = r1
        Lf:
            com.google.android.gms.common.internal.Preconditions.checkState(r2)
            int r0 = r0 + (-1)
            r2 = 0
        L16:
            if (r0 < 0) goto L2a
            int r4 = r8.length
            int r4 = r4 + (-8)
            if (r0 < r4) goto L2a
            r4 = r8[r0]
            long r4 = (long) r4
            r6 = 255(0xff, double:1.26E-321)
            long r4 = r4 & r6
            long r4 = r4 << r1
            long r2 = r2 + r4
            int r1 = r1 + 8
            int r0 = r0 + (-1)
            goto L16
        L2a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzp(byte[]):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final java.lang.Object zzA(java.lang.String r4, java.lang.Object r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "_ev"
            boolean r0 = r0.equals(r4)
            r1 = 256(0x100, float:3.59E-43)
            r2 = 1
            if (r0 == 0) goto L1a
            com.google.android.gms.measurement.internal.zzgk r4 = r3.zzs
            r4.zzf()
            java.lang.Object r4 = r3.zzar(r1, r5, r2, r2)
            return r4
        L1a:
            boolean r4 = zzah(r4)
            if (r4 == 0) goto L26
            com.google.android.gms.measurement.internal.zzgk r4 = r3.zzs
            r4.zzf()
            goto L2d
        L26:
            com.google.android.gms.measurement.internal.zzgk r4 = r3.zzs
            r4.zzf()
            r1 = 100
        L2d:
            r4 = 0
            java.lang.Object r4 = r3.zzar(r1, r5, r4, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzA(java.lang.String, java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final java.lang.Object zzB(java.lang.String r3, java.lang.Object r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "_ldl"
            boolean r0 = r0.equals(r3)
            r1 = 0
            if (r0 == 0) goto L18
            int r3 = r2.zzaq(r3)
            r0 = 1
            java.lang.Object r3 = r2.zzar(r3, r4, r0, r1)
            return r3
        L18:
            int r3 = r2.zzaq(r3)
            java.lang.Object r3 = r2.zzar(r3, r4, r1, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzB(java.lang.String, java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final java.lang.String zzC() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 16
            byte[] r0 = new byte[r0]
            java.security.SecureRandom r1 = r4.zzG()
            r1.nextBytes(r0)
            java.util.Locale r1 = java.util.Locale.US
            java.math.BigInteger r2 = new java.math.BigInteger
            r3 = 1
            r2.<init>(r3, r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r2}
            java.lang.String r2 = "%032x"
            java.lang.String r0 = java.lang.String.format(r1, r2, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzC():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final java.lang.String zzD(java.lang.String r4, int r5, boolean r6) {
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
            int r1 = r4.length()
            r2 = 0
            int r1 = r4.codePointCount(r2, r1)
            if (r1 <= r5) goto L2a
            if (r6 == 0) goto L29
            int r5 = r4.offsetByCodePoints(r2, r5)
            java.lang.String r4 = r4.substring(r2, r5)
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r5 = "..."
            java.lang.String r4 = r4.concat(r5)
            return r4
        L29:
            return r0
        L2a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzD(java.lang.String, int, boolean):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final java.net.URL zzE(long r2, java.lang.String r4, java.lang.String r5, long r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r5)     // Catch: java.lang.IllegalArgumentException -> L4e java.net.MalformedURLException -> L50
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r4)     // Catch: java.lang.IllegalArgumentException -> L4e java.net.MalformedURLException -> L50
            r2 = 64000(0xfa00, double:3.162E-319)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.IllegalArgumentException -> L4e java.net.MalformedURLException -> L50
            int r3 = r1.zzm()     // Catch: java.lang.IllegalArgumentException -> L4e java.net.MalformedURLException -> L50
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.IllegalArgumentException -> L4e java.net.MalformedURLException -> L50
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}     // Catch: java.lang.IllegalArgumentException -> L4e java.net.MalformedURLException -> L50
            java.lang.String r3 = "v%s.%s"
            java.lang.String r2 = java.lang.String.format(r3, r2)     // Catch: java.lang.IllegalArgumentException -> L4e java.net.MalformedURLException -> L50
            java.lang.Long r3 = java.lang.Long.valueOf(r6)     // Catch: java.lang.IllegalArgumentException -> L4e java.net.MalformedURLException -> L50
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r5, r4, r3}     // Catch: java.lang.IllegalArgumentException -> L4e java.net.MalformedURLException -> L50
            java.lang.String r3 = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s"
            java.lang.String r2 = java.lang.String.format(r3, r2)     // Catch: java.lang.IllegalArgumentException -> L4e java.net.MalformedURLException -> L50
            com.google.android.gms.measurement.internal.zzgk r3 = r1.zzs     // Catch: java.lang.IllegalArgumentException -> L4e java.net.MalformedURLException -> L50
            com.google.android.gms.measurement.internal.zzag r3 = r3.zzf()     // Catch: java.lang.IllegalArgumentException -> L4e java.net.MalformedURLException -> L50
            java.lang.String r3 = r3.zzm()     // Catch: java.lang.IllegalArgumentException -> L4e java.net.MalformedURLException -> L50
            boolean r3 = r4.equals(r3)     // Catch: java.lang.IllegalArgumentException -> L4e java.net.MalformedURLException -> L50
            if (r3 == 0) goto L48
            java.lang.String r3 = "&ddl_test=1"
            java.lang.String r2 = r2.concat(r3)     // Catch: java.lang.IllegalArgumentException -> L4e java.net.MalformedURLException -> L50
        L48:
            java.net.URL r3 = new java.net.URL     // Catch: java.lang.IllegalArgumentException -> L4e java.net.MalformedURLException -> L50
            r3.<init>(r2)     // Catch: java.lang.IllegalArgumentException -> L4e java.net.MalformedURLException -> L50
            return r3
        L4e:
            r2 = move-exception
            goto L51
        L50:
            r2 = move-exception
        L51:
            com.google.android.gms.measurement.internal.zzgk r3 = r1.zzs
            com.google.android.gms.measurement.internal.zzfa r3 = r3.zzay()
            com.google.android.gms.measurement.internal.zzey r3 = r3.zzd()
            java.lang.String r4 = "Failed to create BOW URL for Deferred Deep Link. exception"
            java.lang.String r2 = r2.getMessage()
            r3.zzb(r4, r2)
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzE(long, java.lang.String, java.lang.String, long):java.net.URL");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @org.checkerframework.checker.nullness.qual.EnsuresNonNull({"this.secureRandom"})
    final java.security.SecureRandom zzG() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zzg()
            java.security.SecureRandom r0 = r1.zzc
            if (r0 != 0) goto L13
            java.security.SecureRandom r0 = new java.security.SecureRandom
            r0.<init>()
            r1.zzc = r0
        L13:
            java.security.SecureRandom r0 = r1.zzc
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzG():java.security.SecureRandom");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final void zzI(android.os.Bundle r7, long r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "_et"
            long r1 = r7.getLong(r0)
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L25
            com.google.android.gms.measurement.internal.zzgk r3 = r6.zzs
            com.google.android.gms.measurement.internal.zzfa r3 = r3.zzay()
            com.google.android.gms.measurement.internal.zzey r3 = r3.zzk()
            java.lang.String r4 = "Params already contained engagement"
            java.lang.Long r5 = java.lang.Long.valueOf(r1)
            r3.zzb(r4, r5)
            goto L26
        L25:
            r1 = r3
        L26:
            long r8 = r8 + r1
            r7.putLong(r0, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzI(android.os.Bundle, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final void zzJ(android.os.Bundle r2, int r3, java.lang.String r4, java.lang.String r5, java.lang.Object r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r3 = zzao(r2, r3)
            if (r3 == 0) goto L37
            com.google.android.gms.measurement.internal.zzgk r3 = r1.zzs
            r3.zzf()
            r3 = 40
            r5 = 1
            java.lang.String r3 = r1.zzD(r4, r3, r5)
            java.lang.String r4 = "_ev"
            r2.putString(r4, r3)
            if (r6 == 0) goto L37
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r2)
            boolean r3 = r6 instanceof java.lang.String
            if (r3 != 0) goto L29
            boolean r3 = r6 instanceof java.lang.CharSequence
            if (r3 == 0) goto L37
        L29:
            java.lang.String r3 = r6.toString()
            int r3 = r3.length()
            long r3 = (long) r3
            java.lang.String r5 = "_el"
            r2.putLong(r5, r3)
        L37:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzJ(android.os.Bundle, int, java.lang.String, java.lang.String, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final void zzL(android.os.Bundle r5, android.os.Bundle r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r6 != 0) goto L8
            return
        L8:
            java.util.Set r0 = r6.keySet()
            java.util.Iterator r0 = r0.iterator()
        L10:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L30
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r2 = r5.containsKey(r1)
            if (r2 != 0) goto L10
            com.google.android.gms.measurement.internal.zzgk r2 = r4.zzs
            com.google.android.gms.measurement.internal.zzlt r2 = r2.zzv()
            java.lang.Object r3 = r6.get(r1)
            r2.zzO(r5, r1, r3)
            goto L10
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzL(android.os.Bundle, android.os.Bundle):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final void zzM(com.google.android.gms.measurement.internal.zzfb r9, int r10) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.TreeSet r0 = new java.util.TreeSet
            android.os.Bundle r1 = r9.zzd
            java.util.Set r1 = r1.keySet()
            r0.<init>(r1)
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L15:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L6f
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            boolean r3 = zzai(r2)
            if (r3 == 0) goto L15
            int r1 = r1 + 1
            if (r1 <= r10) goto L15
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Event can't contain more than "
            r3.<init>(r4)
            r3.append(r10)
            java.lang.String r4 = " params"
            r3.append(r4)
            com.google.android.gms.measurement.internal.zzgk r4 = r8.zzs
            com.google.android.gms.measurement.internal.zzfa r4 = r4.zzay()
            com.google.android.gms.measurement.internal.zzey r4 = r4.zze()
            java.lang.String r3 = r3.toString()
            com.google.android.gms.measurement.internal.zzgk r5 = r8.zzs
            com.google.android.gms.measurement.internal.zzev r5 = r5.zzj()
            java.lang.String r6 = r9.zza
            java.lang.String r5 = r5.zzd(r6)
            com.google.android.gms.measurement.internal.zzgk r6 = r8.zzs
            com.google.android.gms.measurement.internal.zzev r6 = r6.zzj()
            android.os.Bundle r7 = r9.zzd
            java.lang.String r6 = r6.zzb(r7)
            r4.zzc(r3, r5, r6)
            android.os.Bundle r3 = r9.zzd
            r4 = 5
            zzao(r3, r4)
            android.os.Bundle r3 = r9.zzd
            r3.remove(r2)
            goto L15
        L6f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzM(com.google.android.gms.measurement.internal.zzfb, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final void zzN(com.google.android.gms.measurement.internal.zzls r3, java.lang.String r4, int r5, java.lang.String r6, java.lang.String r7, int r8) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            zzao(r0, r5)
            boolean r1 = android.text.TextUtils.isEmpty(r6)
            if (r1 != 0) goto L1c
            boolean r1 = android.text.TextUtils.isEmpty(r7)
            if (r1 != 0) goto L1c
            r0.putString(r6, r7)
        L1c:
            r6 = 6
            if (r5 == r6) goto L25
            r6 = 7
            if (r5 == r6) goto L25
            r6 = 2
            if (r5 != r6) goto L2b
        L25:
            java.lang.String r5 = "_el"
            long r6 = (long) r8
            r0.putLong(r5, r6)
        L2b:
            java.lang.String r5 = "_err"
            r3.zza(r4, r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzN(com.google.android.gms.measurement.internal.zzls, java.lang.String, int, java.lang.String, java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final void zzO(android.os.Bundle r3, java.lang.String r4, java.lang.Object r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 != 0) goto L8
            return
        L8:
            boolean r0 = r5 instanceof java.lang.Long
            if (r0 == 0) goto L16
            java.lang.Long r5 = (java.lang.Long) r5
            long r0 = r5.longValue()
            r3.putLong(r4, r0)
            return
        L16:
            boolean r0 = r5 instanceof java.lang.String
            if (r0 == 0) goto L22
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r3.putString(r4, r5)
            return
        L22:
            boolean r0 = r5 instanceof java.lang.Double
            if (r0 == 0) goto L30
            java.lang.Double r5 = (java.lang.Double) r5
            double r0 = r5.doubleValue()
            r3.putDouble(r4, r0)
            return
        L30:
            boolean r0 = r5 instanceof android.os.Bundle[]
            if (r0 == 0) goto L3a
            android.os.Bundle[] r5 = (android.os.Bundle[]) r5
            r3.putParcelableArray(r4, r5)
            return
        L3a:
            if (r4 == 0) goto L61
            if (r5 == 0) goto L47
            java.lang.Class r3 = r5.getClass()
            java.lang.String r3 = r3.getSimpleName()
            goto L48
        L47:
            r3 = 0
        L48:
            com.google.android.gms.measurement.internal.zzgk r5 = r2.zzs
            com.google.android.gms.measurement.internal.zzfa r5 = r5.zzay()
            com.google.android.gms.measurement.internal.zzey r5 = r5.zzl()
            com.google.android.gms.measurement.internal.zzgk r0 = r2.zzs
            com.google.android.gms.measurement.internal.zzev r0 = r0.zzj()
            java.lang.String r4 = r0.zze(r4)
            java.lang.String r0 = "Not putting event parameter. Invalid value type. name, type"
            r5.zzc(r0, r4, r3)
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzO(android.os.Bundle, java.lang.String, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zzP(com.google.android.gms.internal.measurement.zzcf r3, boolean r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "r"
            r0.putBoolean(r1, r4)
            r3.zzd(r0)     // Catch: android.os.RemoteException -> L13
            return
        L13:
            r3 = move-exception
            com.google.android.gms.measurement.internal.zzgk r4 = r2.zzs
            com.google.android.gms.measurement.internal.zzfa r4 = r4.zzay()
            com.google.android.gms.measurement.internal.zzey r4 = r4.zzk()
            java.lang.String r0 = "Error returning boolean value to wrapper"
            r4.zzb(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzP(com.google.android.gms.internal.measurement.zzcf, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zzQ(com.google.android.gms.internal.measurement.zzcf r3, java.util.ArrayList r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "r"
            r0.putParcelableArrayList(r1, r4)
            r3.zzd(r0)     // Catch: android.os.RemoteException -> L13
            return
        L13:
            r3 = move-exception
            com.google.android.gms.measurement.internal.zzgk r4 = r2.zzs
            com.google.android.gms.measurement.internal.zzfa r4 = r4.zzay()
            com.google.android.gms.measurement.internal.zzey r4 = r4.zzk()
            java.lang.String r0 = "Error returning bundle list to wrapper"
            r4.zzb(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzQ(com.google.android.gms.internal.measurement.zzcf, java.util.ArrayList):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zzR(com.google.android.gms.internal.measurement.zzcf r2, android.os.Bundle r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.zzd(r3)     // Catch: android.os.RemoteException -> L9
            return
        L9:
            r2 = move-exception
            com.google.android.gms.measurement.internal.zzgk r3 = r1.zzs
            com.google.android.gms.measurement.internal.zzfa r3 = r3.zzay()
            com.google.android.gms.measurement.internal.zzey r3 = r3.zzk()
            java.lang.String r0 = "Error returning bundle value to wrapper"
            r3.zzb(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzR(com.google.android.gms.internal.measurement.zzcf, android.os.Bundle):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zzS(com.google.android.gms.internal.measurement.zzcf r3, byte[] r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "r"
            r0.putByteArray(r1, r4)
            r3.zzd(r0)     // Catch: android.os.RemoteException -> L13
            return
        L13:
            r3 = move-exception
            com.google.android.gms.measurement.internal.zzgk r4 = r2.zzs
            com.google.android.gms.measurement.internal.zzfa r4 = r4.zzay()
            com.google.android.gms.measurement.internal.zzey r4 = r4.zzk()
            java.lang.String r0 = "Error returning byte array to wrapper"
            r4.zzb(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzS(com.google.android.gms.internal.measurement.zzcf, byte[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zzT(com.google.android.gms.internal.measurement.zzcf r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "r"
            r0.putInt(r1, r4)
            r3.zzd(r0)     // Catch: android.os.RemoteException -> L13
            return
        L13:
            r3 = move-exception
            com.google.android.gms.measurement.internal.zzgk r4 = r2.zzs
            com.google.android.gms.measurement.internal.zzfa r4 = r4.zzay()
            com.google.android.gms.measurement.internal.zzey r4 = r4.zzk()
            java.lang.String r0 = "Error returning int value to wrapper"
            r4.zzb(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzT(com.google.android.gms.internal.measurement.zzcf, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zzU(com.google.android.gms.internal.measurement.zzcf r3, long r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "r"
            r0.putLong(r1, r4)
            r3.zzd(r0)     // Catch: android.os.RemoteException -> L13
            return
        L13:
            r3 = move-exception
            com.google.android.gms.measurement.internal.zzgk r4 = r2.zzs
            com.google.android.gms.measurement.internal.zzfa r4 = r4.zzay()
            com.google.android.gms.measurement.internal.zzey r4 = r4.zzk()
            java.lang.String r5 = "Error returning long value to wrapper"
            r4.zzb(r5, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzU(com.google.android.gms.internal.measurement.zzcf, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zzV(com.google.android.gms.internal.measurement.zzcf r3, java.lang.String r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "r"
            r0.putString(r1, r4)
            r3.zzd(r0)     // Catch: android.os.RemoteException -> L13
            return
        L13:
            r3 = move-exception
            com.google.android.gms.measurement.internal.zzgk r4 = r2.zzs
            com.google.android.gms.measurement.internal.zzfa r4 = r4.zzay()
            com.google.android.gms.measurement.internal.zzey r4 = r4.zzk()
            java.lang.String r0 = "Error returning string value to wrapper"
            r4.zzb(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzV(com.google.android.gms.internal.measurement.zzcf, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final void zzW(java.lang.String r18, java.lang.String r19, java.lang.String r20, android.os.Bundle r21, java.util.List r22, boolean r23) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzW(java.lang.String, java.lang.String, java.lang.String, android.os.Bundle, java.util.List, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final boolean zzX(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            r1 = 0
            if (r0 != 0) goto L2e
            boolean r4 = zzap(r3)
            if (r4 != 0) goto L4e
            com.google.android.gms.measurement.internal.zzgk r4 = r2.zzs
            boolean r4 = r4.zzL()
            if (r4 == 0) goto L2d
            com.google.android.gms.measurement.internal.zzgk r4 = r2.zzs
            com.google.android.gms.measurement.internal.zzfa r4 = r4.zzay()
            com.google.android.gms.measurement.internal.zzey r4 = r4.zze()
            java.lang.String r0 = "Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id"
            java.lang.Object r3 = com.google.android.gms.measurement.internal.zzfa.zzn(r3)
            r4.zzb(r0, r3)
        L2d:
            return r1
        L2e:
            boolean r3 = android.text.TextUtils.isEmpty(r4)
            if (r3 != 0) goto L50
            boolean r3 = zzap(r4)
            if (r3 != 0) goto L4e
            com.google.android.gms.measurement.internal.zzgk r3 = r2.zzs
            com.google.android.gms.measurement.internal.zzfa r3 = r3.zzay()
            com.google.android.gms.measurement.internal.zzey r3 = r3.zze()
            java.lang.String r0 = "Invalid admob_app_id. Analytics disabled."
            java.lang.Object r4 = com.google.android.gms.measurement.internal.zzfa.zzn(r4)
            r3.zzb(r0, r4)
            return r1
        L4e:
            r3 = 1
            return r3
        L50:
            com.google.android.gms.measurement.internal.zzgk r3 = r2.zzs
            boolean r3 = r3.zzL()
            if (r3 == 0) goto L67
            com.google.android.gms.measurement.internal.zzgk r3 = r2.zzs
            com.google.android.gms.measurement.internal.zzfa r3 = r3.zzay()
            com.google.android.gms.measurement.internal.zzey r3 = r3.zze()
            java.lang.String r4 = "Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI"
            r3.zza(r4)
        L67:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzX(java.lang.String, java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final boolean zzY(java.lang.String r4, int r5, java.lang.String r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r6 != 0) goto L18
            com.google.android.gms.measurement.internal.zzgk r5 = r3.zzs
            com.google.android.gms.measurement.internal.zzfa r5 = r5.zzay()
            com.google.android.gms.measurement.internal.zzey r5 = r5.zze()
            java.lang.String r6 = "Name is required and can't be null. Type"
            r5.zzb(r6, r4)
            return r0
        L18:
            int r1 = r6.length()
            int r1 = r6.codePointCount(r0, r1)
            if (r1 <= r5) goto L36
            com.google.android.gms.measurement.internal.zzgk r1 = r3.zzs
            com.google.android.gms.measurement.internal.zzfa r1 = r1.zzay()
            com.google.android.gms.measurement.internal.zzey r1 = r1.zze()
            java.lang.String r2 = "Name is too long. Type, maximum supported length, name"
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r1.zzd(r2, r4, r5, r6)
            return r0
        L36:
            r4 = 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzY(java.lang.String, int, java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final boolean zzZ(java.lang.String r5, java.lang.String[] r6, java.lang.String[] r7, java.lang.String r8) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r8 != 0) goto L18
            com.google.android.gms.measurement.internal.zzgk r6 = r4.zzs
            com.google.android.gms.measurement.internal.zzfa r6 = r6.zzay()
            com.google.android.gms.measurement.internal.zzey r6 = r6.zze()
            java.lang.String r7 = "Name is required and can't be null. Type"
            r6.zzb(r7, r5)
            return r0
        L18:
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r8)
            java.lang.String[] r1 = com.google.android.gms.measurement.internal.zzlt.zza
            r2 = r0
        L1e:
            r3 = 3
            if (r2 >= r3) goto L3c
            r3 = r1[r2]
            boolean r3 = r8.startsWith(r3)
            if (r3 == 0) goto L39
            com.google.android.gms.measurement.internal.zzgk r6 = r4.zzs
            com.google.android.gms.measurement.internal.zzfa r6 = r6.zzay()
            com.google.android.gms.measurement.internal.zzey r6 = r6.zze()
            java.lang.String r7 = "Name starts with reserved prefix. Type, name"
            r6.zzc(r7, r5, r8)
            return r0
        L39:
            int r2 = r2 + 1
            goto L1e
        L3c:
            if (r6 == 0) goto L5c
            boolean r6 = zzas(r8, r6)
            if (r6 == 0) goto L5c
            if (r7 == 0) goto L4c
            boolean r6 = zzas(r8, r7)
            if (r6 != 0) goto L5c
        L4c:
            com.google.android.gms.measurement.internal.zzgk r6 = r4.zzs
            com.google.android.gms.measurement.internal.zzfa r6 = r6.zzay()
            com.google.android.gms.measurement.internal.zzey r6 = r6.zze()
            java.lang.String r7 = "Name is reserved. Type, name"
            r6.zzc(r7, r5, r8)
            return r0
        L5c:
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzZ(java.lang.String, java.lang.String[], java.lang.String[], java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final int zza(java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.Object r18, android.os.Bundle r19, java.util.List r20, boolean r21, boolean r22) {
        /*
            Method dump skipped, instruction units count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zza(java.lang.String, java.lang.String, java.lang.String, java.lang.Object, android.os.Bundle, java.util.List, boolean, boolean):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.measurement.internal.zzhe
    protected final void zzaA() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r6.zzg()
            java.security.SecureRandom r0 = new java.security.SecureRandom
            r0.<init>()
            long r1 = r0.nextLong()
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 != 0) goto L2e
            long r1 = r0.nextLong()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L2e
            com.google.android.gms.measurement.internal.zzgk r0 = r6.zzs
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()
            com.google.android.gms.measurement.internal.zzey r0 = r0.zzk()
            java.lang.String r3 = "Utils falling back to Random for random id"
            r0.zza(r3)
        L2e:
            java.util.concurrent.atomic.AtomicLong r0 = r6.zzd
            r0.set(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzaA():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final boolean zzaa(java.lang.String r4, java.lang.String r5, int r6, java.lang.Object r7) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r7 != 0) goto L9
            return r0
        L9:
            boolean r1 = r7 instanceof java.lang.Long
            if (r1 != 0) goto L5b
            boolean r1 = r7 instanceof java.lang.Float
            if (r1 != 0) goto L5b
            boolean r1 = r7 instanceof java.lang.Integer
            if (r1 != 0) goto L5b
            boolean r1 = r7 instanceof java.lang.Byte
            if (r1 != 0) goto L5b
            boolean r1 = r7 instanceof java.lang.Short
            if (r1 != 0) goto L5b
            boolean r1 = r7 instanceof java.lang.Boolean
            if (r1 != 0) goto L5b
            boolean r1 = r7 instanceof java.lang.Double
            if (r1 == 0) goto L26
            goto L5b
        L26:
            boolean r1 = r7 instanceof java.lang.String
            r2 = 0
            if (r1 != 0) goto L35
            boolean r1 = r7 instanceof java.lang.Character
            if (r1 != 0) goto L35
            boolean r1 = r7 instanceof java.lang.CharSequence
            if (r1 == 0) goto L34
            goto L35
        L34:
            return r2
        L35:
            java.lang.String r7 = r7.toString()
            int r1 = r7.length()
            int r1 = r7.codePointCount(r2, r1)
            if (r1 <= r6) goto L5b
            com.google.android.gms.measurement.internal.zzgk r6 = r3.zzs
            com.google.android.gms.measurement.internal.zzfa r6 = r6.zzay()
            com.google.android.gms.measurement.internal.zzey r6 = r6.zzl()
            int r7 = r7.length()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.String r0 = "Value is too long; discarded. Value kind, name, value length"
            r6.zzd(r0, r4, r5, r7)
            return r2
        L5b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzaa(java.lang.String, java.lang.String, int, java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final boolean zzab(java.lang.String r7, java.lang.String r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r8 != 0) goto L18
            com.google.android.gms.measurement.internal.zzgk r8 = r6.zzs
            com.google.android.gms.measurement.internal.zzfa r8 = r8.zzay()
            com.google.android.gms.measurement.internal.zzey r8 = r8.zze()
            java.lang.String r1 = "Name is required and can't be null. Type"
            r8.zzb(r1, r7)
            return r0
        L18:
            int r1 = r8.length()
            if (r1 != 0) goto L2e
            com.google.android.gms.measurement.internal.zzgk r8 = r6.zzs
            com.google.android.gms.measurement.internal.zzfa r8 = r8.zzay()
            com.google.android.gms.measurement.internal.zzey r8 = r8.zze()
            java.lang.String r1 = "Name is required and can't be empty. Type"
            r8.zzb(r1, r7)
            return r0
        L2e:
            int r1 = r8.codePointAt(r0)
            boolean r2 = java.lang.Character.isLetter(r1)
            r3 = 95
            if (r2 != 0) goto L4e
            if (r1 != r3) goto L3e
            r1 = r3
            goto L4e
        L3e:
            com.google.android.gms.measurement.internal.zzgk r1 = r6.zzs
            com.google.android.gms.measurement.internal.zzfa r1 = r1.zzay()
            com.google.android.gms.measurement.internal.zzey r1 = r1.zze()
            java.lang.String r2 = "Name must start with a letter or _ (underscore). Type, name"
            r1.zzc(r2, r7, r8)
            return r0
        L4e:
            int r2 = r8.length()
            int r1 = java.lang.Character.charCount(r1)
        L56:
            if (r1 >= r2) goto L7b
            int r4 = r8.codePointAt(r1)
            if (r4 == r3) goto L75
            boolean r5 = java.lang.Character.isLetterOrDigit(r4)
            if (r5 == 0) goto L65
            goto L75
        L65:
            com.google.android.gms.measurement.internal.zzgk r1 = r6.zzs
            com.google.android.gms.measurement.internal.zzfa r1 = r1.zzay()
            com.google.android.gms.measurement.internal.zzey r1 = r1.zze()
            java.lang.String r2 = "Name must consist of letters, digits or _ (underscores). Type, name"
            r1.zzc(r2, r7, r8)
            return r0
        L75:
            int r4 = java.lang.Character.charCount(r4)
            int r1 = r1 + r4
            goto L56
        L7b:
            r7 = 1
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzab(java.lang.String, java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final boolean zzac(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r7 != 0) goto L18
            com.google.android.gms.measurement.internal.zzgk r7 = r5.zzs
            com.google.android.gms.measurement.internal.zzfa r7 = r7.zzay()
            com.google.android.gms.measurement.internal.zzey r7 = r7.zze()
            java.lang.String r1 = "Name is required and can't be null. Type"
            r7.zzb(r1, r6)
            return r0
        L18:
            int r1 = r7.length()
            if (r1 != 0) goto L2e
            com.google.android.gms.measurement.internal.zzgk r7 = r5.zzs
            com.google.android.gms.measurement.internal.zzfa r7 = r7.zzay()
            com.google.android.gms.measurement.internal.zzey r7 = r7.zze()
            java.lang.String r1 = "Name is required and can't be empty. Type"
            r7.zzb(r1, r6)
            return r0
        L2e:
            int r1 = r7.codePointAt(r0)
            boolean r2 = java.lang.Character.isLetter(r1)
            if (r2 != 0) goto L48
            com.google.android.gms.measurement.internal.zzgk r1 = r5.zzs
            com.google.android.gms.measurement.internal.zzfa r1 = r1.zzay()
            com.google.android.gms.measurement.internal.zzey r1 = r1.zze()
            java.lang.String r2 = "Name must start with a letter. Type, name"
            r1.zzc(r2, r6, r7)
            return r0
        L48:
            int r2 = r7.length()
            int r1 = java.lang.Character.charCount(r1)
        L50:
            if (r1 >= r2) goto L77
            int r3 = r7.codePointAt(r1)
            r4 = 95
            if (r3 == r4) goto L71
            boolean r4 = java.lang.Character.isLetterOrDigit(r3)
            if (r4 == 0) goto L61
            goto L71
        L61:
            com.google.android.gms.measurement.internal.zzgk r1 = r5.zzs
            com.google.android.gms.measurement.internal.zzfa r1 = r1.zzay()
            com.google.android.gms.measurement.internal.zzey r1 = r1.zze()
            java.lang.String r2 = "Name must consist of letters, digits or _ (underscores). Type, name"
            r1.zzc(r2, r6, r7)
            return r0
        L71:
            int r3 = java.lang.Character.charCount(r3)
            int r1 = r1 + r3
            goto L50
        L77:
            r6 = 1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzac(java.lang.String, java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final boolean zzad(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.zzg()
            com.google.android.gms.measurement.internal.zzgk r0 = r2.zzs
            android.content.Context r0 = r0.zzau()
            com.google.android.gms.common.wrappers.PackageManagerWrapper r0 = com.google.android.gms.common.wrappers.Wrappers.packageManager(r0)
            int r0 = r0.checkCallingOrSelfPermission(r3)
            if (r0 != 0) goto L1a
            r3 = 1
            return r3
        L1a:
            com.google.android.gms.measurement.internal.zzgk r0 = r2.zzs
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()
            com.google.android.gms.measurement.internal.zzey r0 = r0.zzc()
            java.lang.String r1 = "Permission not granted"
            r0.zzb(r1, r3)
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzad(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final boolean zzae(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto Ld
            r3 = 0
            return r3
        Ld:
            com.google.android.gms.measurement.internal.zzgk r0 = r2.zzs
            com.google.android.gms.measurement.internal.zzag r0 = r0.zzf()
            java.lang.String r0 = r0.zzl()
            com.google.android.gms.measurement.internal.zzgk r1 = r2.zzs
            r1.zzaw()
            boolean r3 = r0.equals(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzae(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final boolean zzaf(java.lang.Object r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2 instanceof android.os.Parcelable[]
            if (r0 != 0) goto L14
            boolean r0 = r2 instanceof java.util.ArrayList
            if (r0 != 0) goto L14
            boolean r2 = r2 instanceof android.os.Bundle
            if (r2 == 0) goto L12
            goto L14
        L12:
            r2 = 0
            return r2
        L14:
            r2 = 1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzaf(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final boolean zzag(android.content.Context r3, java.lang.String r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            javax.security.auth.x500.X500Principal r0 = new javax.security.auth.x500.X500Principal
            java.lang.String r1 = "CN=Android Debug,O=Android,C=US"
            r0.<init>(r1)
            com.google.android.gms.common.wrappers.PackageManagerWrapper r3 = com.google.android.gms.common.wrappers.Wrappers.packageManager(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L44 java.security.cert.CertificateException -> L55
            r1 = 64
            android.content.pm.PackageInfo r3 = r3.getPackageInfo(r4, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L44 java.security.cert.CertificateException -> L55
            if (r3 == 0) goto L65
            android.content.pm.Signature[] r4 = r3.signatures     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L44 java.security.cert.CertificateException -> L55
            if (r4 == 0) goto L65
            android.content.pm.Signature[] r4 = r3.signatures     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L44 java.security.cert.CertificateException -> L55
            int r4 = r4.length     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L44 java.security.cert.CertificateException -> L55
            if (r4 <= 0) goto L65
            android.content.pm.Signature[] r3 = r3.signatures     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L44 java.security.cert.CertificateException -> L55
            r4 = 0
            r3 = r3[r4]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L44 java.security.cert.CertificateException -> L55
            java.lang.String r4 = "X.509"
            java.security.cert.CertificateFactory r4 = java.security.cert.CertificateFactory.getInstance(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L44 java.security.cert.CertificateException -> L55
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L44 java.security.cert.CertificateException -> L55
            byte[] r3 = r3.toByteArray()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L44 java.security.cert.CertificateException -> L55
            r1.<init>(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L44 java.security.cert.CertificateException -> L55
            java.security.cert.Certificate r3 = r4.generateCertificate(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L44 java.security.cert.CertificateException -> L55
            java.security.cert.X509Certificate r3 = (java.security.cert.X509Certificate) r3     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L44 java.security.cert.CertificateException -> L55
            javax.security.auth.x500.X500Principal r3 = r3.getSubjectX500Principal()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L44 java.security.cert.CertificateException -> L55
            boolean r3 = r3.equals(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L44 java.security.cert.CertificateException -> L55
            return r3
        L44:
            r3 = move-exception
            com.google.android.gms.measurement.internal.zzgk r4 = r2.zzs
            com.google.android.gms.measurement.internal.zzfa r4 = r4.zzay()
            com.google.android.gms.measurement.internal.zzey r4 = r4.zzd()
            java.lang.String r0 = "Package name not found"
            r4.zzb(r0, r3)
            goto L65
        L55:
            r3 = move-exception
            com.google.android.gms.measurement.internal.zzgk r4 = r2.zzs
            com.google.android.gms.measurement.internal.zzfa r4 = r4.zzay()
            com.google.android.gms.measurement.internal.zzey r4 = r4.zzd()
            java.lang.String r0 = "Error obtaining certificate"
            r4.zzb(r0, r3)
        L65:
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzag(android.content.Context, java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final boolean zzam(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            boolean r1 = android.text.TextUtils.isEmpty(r6)
            r2 = 1
            r3 = 0
            if (r0 != 0) goto L1e
            if (r1 != 0) goto L1e
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r5)
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L1d
            return r2
        L1d:
            return r3
        L1e:
            if (r0 == 0) goto L3e
            if (r1 == 0) goto L3e
            boolean r5 = android.text.TextUtils.isEmpty(r7)
            if (r5 != 0) goto L36
            boolean r5 = android.text.TextUtils.isEmpty(r8)
            if (r5 != 0) goto L36
            boolean r5 = r7.equals(r8)
            if (r5 != 0) goto L35
            return r2
        L35:
            return r3
        L36:
            boolean r5 = android.text.TextUtils.isEmpty(r8)
            if (r5 != 0) goto L3d
            return r2
        L3d:
            return r3
        L3e:
            if (r0 != 0) goto L56
            boolean r5 = android.text.TextUtils.isEmpty(r8)
            if (r5 == 0) goto L47
            return r3
        L47:
            boolean r5 = android.text.TextUtils.isEmpty(r7)
            if (r5 != 0) goto L55
            boolean r5 = r7.equals(r8)
            if (r5 != 0) goto L54
            goto L55
        L54:
            return r3
        L55:
            return r2
        L56:
            boolean r5 = android.text.TextUtils.isEmpty(r7)
            if (r5 != 0) goto L64
            boolean r5 = r7.equals(r8)
            if (r5 != 0) goto L63
            goto L64
        L63:
            return r3
        L64:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzam(java.lang.String, java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final byte[] zzan(android.os.Parcelable r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 != 0) goto L9
            r3 = 0
            return r3
        L9:
            android.os.Parcel r0 = android.os.Parcel.obtain()
            r1 = 0
            r3.writeToParcel(r0, r1)     // Catch: java.lang.Throwable -> L19
            byte[] r3 = r0.marshall()     // Catch: java.lang.Throwable -> L19
            r0.recycle()
            return r3
        L19:
            r3 = move-exception
            r0.recycle()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzan(android.os.Parcelable):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final int zzd(java.lang.String r3, java.lang.Object r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "_ldl"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L18
            java.lang.String r0 = "user property referrer"
            int r1 = r2.zzaq(r3)
            boolean r3 = r2.zzaa(r0, r3, r1, r4)
            goto L22
        L18:
            java.lang.String r0 = "user property"
            int r1 = r2.zzaq(r3)
            boolean r3 = r2.zzaa(r0, r3, r1, r4)
        L22:
            if (r3 == 0) goto L26
            r3 = 0
            return r3
        L26:
            r3 = 7
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzd(java.lang.String, java.lang.Object):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.measurement.internal.zzhe
    protected final boolean zzf() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzf():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final int zzh(java.lang.String r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "event"
            boolean r1 = r4.zzab(r0, r5)
            r2 = 2
            if (r1 != 0) goto Lf
            return r2
        Lf:
            java.lang.String[] r1 = com.google.android.gms.measurement.internal.zzhh.zza
            java.lang.String[] r3 = com.google.android.gms.measurement.internal.zzhh.zzb
            boolean r1 = r4.zzZ(r0, r1, r3, r5)
            if (r1 != 0) goto L1c
            r5 = 13
            return r5
        L1c:
            com.google.android.gms.measurement.internal.zzgk r1 = r4.zzs
            r1.zzf()
            r1 = 40
            boolean r5 = r4.zzY(r0, r1, r5)
            if (r5 != 0) goto L2a
            return r2
        L2a:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzh(java.lang.String):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final int zzi(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "event param"
            boolean r1 = r3.zzab(r0, r4)
            r2 = 3
            if (r1 != 0) goto Lf
            return r2
        Lf:
            r1 = 0
            boolean r1 = r3.zzZ(r0, r1, r1, r4)
            if (r1 != 0) goto L19
            r4 = 14
            return r4
        L19:
            com.google.android.gms.measurement.internal.zzgk r1 = r3.zzs
            r1.zzf()
            r1 = 40
            boolean r4 = r3.zzY(r0, r1, r4)
            if (r4 != 0) goto L27
            return r2
        L27:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzi(java.lang.String):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final int zzj(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "event param"
            boolean r1 = r3.zzac(r0, r4)
            r2 = 3
            if (r1 != 0) goto Lf
            return r2
        Lf:
            r1 = 0
            boolean r1 = r3.zzZ(r0, r1, r1, r4)
            if (r1 != 0) goto L19
            r4 = 14
            return r4
        L19:
            com.google.android.gms.measurement.internal.zzgk r1 = r3.zzs
            r1.zzf()
            r1 = 40
            boolean r4 = r3.zzY(r0, r1, r4)
            if (r4 != 0) goto L27
            return r2
        L27:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzj(java.lang.String):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final int zzl(java.lang.String r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "user property"
            boolean r1 = r4.zzab(r0, r5)
            r2 = 6
            if (r1 != 0) goto Lf
            return r2
        Lf:
            java.lang.String[] r1 = com.google.android.gms.measurement.internal.zzhj.zza
            r3 = 0
            boolean r1 = r4.zzZ(r0, r1, r3, r5)
            if (r1 != 0) goto L1b
            r5 = 15
            return r5
        L1b:
            com.google.android.gms.measurement.internal.zzgk r1 = r4.zzs
            r1.zzf()
            r1 = 24
            boolean r5 = r4.zzY(r0, r1, r5)
            if (r5 != 0) goto L29
            return r2
        L29:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzl(java.lang.String):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @org.checkerframework.checker.nullness.qual.EnsuresNonNull({"this.apkVersion"})
    public final int zzm() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Integer r0 = r2.zzf
            if (r0 != 0) goto L1f
            com.google.android.gms.common.GoogleApiAvailabilityLight r0 = com.google.android.gms.common.GoogleApiAvailabilityLight.getInstance()
            com.google.android.gms.measurement.internal.zzgk r1 = r2.zzs
            android.content.Context r1 = r1.zzau()
            int r0 = r0.getApkVersion(r1)
            int r0 = r0 / 1000
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.zzf = r0
        L1f:
            java.lang.Integer r0 = r2.zzf
            int r0 = r0.intValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzm():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final int zzo(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.GoogleApiAvailabilityLight r3 = com.google.android.gms.common.GoogleApiAvailabilityLight.getInstance()
            com.google.android.gms.measurement.internal.zzgk r0 = r2.zzs
            android.content.Context r0 = r0.zzau()
            r1 = 12451000(0xbdfcb8, float:1.7447567E-38)
            int r3 = r3.isGooglePlayServicesAvailable(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzo(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final long zzq() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicLong r0 = r6.zzd
            long r0 = r0.get()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L39
            java.util.concurrent.atomic.AtomicLong r0 = r6.zzd
            monitor-enter(r0)
            java.util.Random r1 = new java.util.Random     // Catch: java.lang.Throwable -> L36
            long r2 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L36
            com.google.android.gms.measurement.internal.zzgk r4 = r6.zzs     // Catch: java.lang.Throwable -> L36
            com.google.android.gms.common.util.Clock r4 = r4.zzav()     // Catch: java.lang.Throwable -> L36
            long r4 = r4.currentTimeMillis()     // Catch: java.lang.Throwable -> L36
            long r2 = r2 ^ r4
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L36
            long r1 = r1.nextLong()     // Catch: java.lang.Throwable -> L36
            int r3 = r6.zze     // Catch: java.lang.Throwable -> L36
            int r3 = r3 + 1
            r6.zze = r3     // Catch: java.lang.Throwable -> L36
            long r3 = (long) r3     // Catch: java.lang.Throwable -> L36
            long r1 = r1 + r3
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L36
            return r1
        L36:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L36
            throw r1
        L39:
            java.util.concurrent.atomic.AtomicLong r0 = r6.zzd
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicLong r1 = r6.zzd     // Catch: java.lang.Throwable -> L4d
            r2 = -1
            r4 = 1
            r1.compareAndSet(r2, r4)     // Catch: java.lang.Throwable -> L4d
            java.util.concurrent.atomic.AtomicLong r1 = r6.zzd     // Catch: java.lang.Throwable -> L4d
            long r1 = r1.getAndIncrement()     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4d
            return r1
        L4d:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4d
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzq():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final long zzr(long r3, long r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 60000(0xea60, double:2.9644E-319)
            long r5 = r5 * r0
            long r3 = r3 + r5
            r5 = 86400000(0x5265c00, double:4.2687272E-316)
            long r3 = r3 / r5
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzr(long, long):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final android.os.Bundle zzs(android.net.Uri r13, boolean r14, boolean r15) {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzs(android.net.Uri, boolean, boolean):android.os.Bundle");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final android.os.Bundle zzt(android.os.Bundle r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            if (r6 == 0) goto L48
            java.util.Set r1 = r6.keySet()
            java.util.Iterator r1 = r1.iterator()
        L14:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L48
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r6.get(r2)
            java.lang.Object r3 = r5.zzA(r2, r3)
            if (r3 != 0) goto L44
            com.google.android.gms.measurement.internal.zzgk r3 = r5.zzs
            com.google.android.gms.measurement.internal.zzfa r3 = r3.zzay()
            com.google.android.gms.measurement.internal.zzey r3 = r3.zzl()
            com.google.android.gms.measurement.internal.zzgk r4 = r5.zzs
            com.google.android.gms.measurement.internal.zzev r4 = r4.zzj()
            java.lang.String r2 = r4.zze(r2)
            java.lang.String r4 = "Param value can't be null"
            r3.zzb(r4, r2)
            goto L14
        L44:
            r5.zzO(r0, r2, r3)
            goto L14
        L48:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzt(android.os.Bundle):android.os.Bundle");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final android.os.Bundle zzy(java.lang.String r21, java.lang.String r22, android.os.Bundle r23, java.util.List r24, boolean r25) {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzy(java.lang.String, java.lang.String, android.os.Bundle, java.util.List, boolean):android.os.Bundle");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final com.google.android.gms.measurement.internal.zzaw zzz(java.lang.String r7, java.lang.String r8, android.os.Bundle r9, java.lang.String r10, long r11, boolean r13, boolean r14) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r14 = android.text.TextUtils.isEmpty(r8)
            if (r14 == 0) goto Ld
            r7 = 0
            return r7
        Ld:
            int r14 = r6.zzh(r8)
            if (r14 != 0) goto L4a
            if (r9 == 0) goto L1b
            android.os.Bundle r14 = new android.os.Bundle
            r14.<init>(r9)
            goto L20
        L1b:
            android.os.Bundle r14 = new android.os.Bundle
            r14.<init>()
        L20:
            r3 = r14
            java.lang.String r9 = "_o"
            r3.putString(r9, r10)
            java.util.List r4 = com.google.android.gms.common.util.CollectionUtils.listOf(r9)
            r5 = 1
            r0 = r6
            r1 = r7
            r2 = r8
            android.os.Bundle r7 = r0.zzy(r1, r2, r3, r4, r5)
            if (r13 == 0) goto L38
            android.os.Bundle r7 = r6.zzt(r7)
        L38:
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r7)
            com.google.android.gms.measurement.internal.zzaw r9 = new com.google.android.gms.measurement.internal.zzaw
            com.google.android.gms.measurement.internal.zzau r2 = new com.google.android.gms.measurement.internal.zzau
            r2.<init>(r7)
            r0 = r9
            r1 = r8
            r3 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4)
            return r9
        L4a:
            com.google.android.gms.measurement.internal.zzgk r7 = r6.zzs
            com.google.android.gms.measurement.internal.zzfa r7 = r7.zzay()
            com.google.android.gms.measurement.internal.zzey r7 = r7.zzd()
            com.google.android.gms.measurement.internal.zzgk r9 = r6.zzs
            com.google.android.gms.measurement.internal.zzev r9 = r9.zzj()
            java.lang.String r8 = r9.zzf(r8)
            java.lang.String r9 = "Invalid conditional property event name"
            r7.zzb(r9, r8)
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlt.zzz(java.lang.String, java.lang.String, android.os.Bundle, java.lang.String, long, boolean, boolean):com.google.android.gms.measurement.internal.zzaw");
    }
}
