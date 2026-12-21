package com.google.android.gms.common.util;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceProperties {
    private static Boolean zza;
    private static Boolean zzb;
    private static Boolean zzc;
    private static Boolean zzd;
    private static Boolean zze;
    private static Boolean zzf;
    private static Boolean zzg;
    private static Boolean zzh;
    private static Boolean zzi;
    private static Boolean zzj;
    private static Boolean zzk;
    private static Boolean zzl;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private DeviceProperties() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.DeviceProperties.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean isAuto(android.content.Context r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            java.lang.Boolean r0 = com.google.android.gms.common.util.DeviceProperties.zzi
            if (r0 != 0) goto L23
            boolean r0 = com.google.android.gms.common.util.PlatformVersion.isAtLeastO()
            r1 = 0
            if (r0 == 0) goto L1d
            java.lang.String r0 = "android.hardware.type.automotive"
            boolean r2 = r2.hasSystemFeature(r0)
            if (r2 == 0) goto L1d
            r1 = 1
        L1d:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            com.google.android.gms.common.util.DeviceProperties.zzi = r2
        L23:
            java.lang.Boolean r2 = com.google.android.gms.common.util.DeviceProperties.zzi
            boolean r2 = r2.booleanValue()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.DeviceProperties.isAuto(android.content.Context):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean isBstar(android.content.Context r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Boolean r0 = com.google.android.gms.common.util.DeviceProperties.zzl
            if (r0 != 0) goto L23
            boolean r0 = com.google.android.gms.common.util.PlatformVersion.isAtLeastR()
            r1 = 0
            if (r0 == 0) goto L1d
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            java.lang.String r0 = "com.google.android.play.feature.HPE_EXPERIENCE"
            boolean r2 = r2.hasSystemFeature(r0)
            if (r2 == 0) goto L1d
            r1 = 1
        L1d:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            com.google.android.gms.common.util.DeviceProperties.zzl = r2
        L23:
            java.lang.Boolean r2 = com.google.android.gms.common.util.DeviceProperties.zzl
            boolean r2 = r2.booleanValue()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.DeviceProperties.isBstar(android.content.Context):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean isLatchsky(android.content.Context r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Boolean r0 = com.google.android.gms.common.util.DeviceProperties.zzf
            if (r0 != 0) goto L25
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            java.lang.String r0 = "com.google.android.feature.services_updater"
            boolean r0 = r2.hasSystemFeature(r0)
            r1 = 0
            if (r0 == 0) goto L1f
            java.lang.String r0 = "cn.google.services"
            boolean r2 = r2.hasSystemFeature(r0)
            if (r2 == 0) goto L1f
            r1 = 1
        L1f:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            com.google.android.gms.common.util.DeviceProperties.zzf = r2
        L25:
            java.lang.Boolean r2 = com.google.android.gms.common.util.DeviceProperties.zzf
            boolean r2 = r2.booleanValue()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.DeviceProperties.isLatchsky(android.content.Context):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean isPhone(android.content.Context r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Boolean r0 = com.google.android.gms.common.util.DeviceProperties.zza
            if (r0 != 0) goto L6d
            boolean r0 = isTablet(r3)
            r1 = 0
            if (r0 != 0) goto L67
            boolean r0 = isWearable(r3)
            if (r0 != 0) goto L67
            boolean r0 = zzb(r3)
            if (r0 != 0) goto L67
            java.lang.Boolean r0 = com.google.android.gms.common.util.DeviceProperties.zzh
            if (r0 != 0) goto L30
            android.content.pm.PackageManager r0 = r3.getPackageManager()
            java.lang.String r2 = "org.chromium.arc"
            boolean r0 = r0.hasSystemFeature(r2)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            com.google.android.gms.common.util.DeviceProperties.zzh = r0
        L30:
            java.lang.Boolean r0 = com.google.android.gms.common.util.DeviceProperties.zzh
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L67
            boolean r0 = isAuto(r3)
            if (r0 != 0) goto L67
            boolean r0 = isTv(r3)
            if (r0 != 0) goto L67
            java.lang.Boolean r0 = com.google.android.gms.common.util.DeviceProperties.zzk
            if (r0 != 0) goto L58
            android.content.pm.PackageManager r0 = r3.getPackageManager()
            java.lang.String r2 = "com.google.android.feature.AMATI_EXPERIENCE"
            boolean r0 = r0.hasSystemFeature(r2)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            com.google.android.gms.common.util.DeviceProperties.zzk = r0
        L58:
            java.lang.Boolean r0 = com.google.android.gms.common.util.DeviceProperties.zzk
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L67
            boolean r3 = isBstar(r3)
            if (r3 != 0) goto L67
            r1 = 1
        L67:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r1)
            com.google.android.gms.common.util.DeviceProperties.zza = r3
        L6d:
            java.lang.Boolean r3 = com.google.android.gms.common.util.DeviceProperties.zza
            boolean r3 = r3.booleanValue()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.DeviceProperties.isPhone(android.content.Context):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean isSevenInchTablet(android.content.Context r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.res.Resources r1 = r1.getResources()
            boolean r1 = zzc(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.DeviceProperties.isSevenInchTablet(android.content.Context):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean isSidewinder(android.content.Context r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = zza(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.DeviceProperties.isSidewinder(android.content.Context):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean isTablet(android.content.Context r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.res.Resources r1 = r1.getResources()
            boolean r1 = isTablet(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.DeviceProperties.isTablet(android.content.Context):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean isTv(android.content.Context r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            java.lang.Boolean r0 = com.google.android.gms.common.util.DeviceProperties.zzj
            if (r0 != 0) goto L2e
            java.lang.String r0 = "com.google.android.tv"
            boolean r0 = r2.hasSystemFeature(r0)
            r1 = 1
            if (r0 != 0) goto L28
            java.lang.String r0 = "android.hardware.type.television"
            boolean r0 = r2.hasSystemFeature(r0)
            if (r0 != 0) goto L28
            java.lang.String r0 = "android.software.leanback"
            boolean r2 = r2.hasSystemFeature(r0)
            if (r2 == 0) goto L27
            goto L28
        L27:
            r1 = 0
        L28:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            com.google.android.gms.common.util.DeviceProperties.zzj = r2
        L2e:
            java.lang.Boolean r2 = com.google.android.gms.common.util.DeviceProperties.zzj
            boolean r2 = r2.booleanValue()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.DeviceProperties.isTv(android.content.Context):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean isUserBuild() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = com.google.android.gms.common.GooglePlayServicesUtilLight.GOOGLE_PLAY_SERVICES_VERSION_CODE
            java.lang.String r0 = "user"
            java.lang.String r1 = android.os.Build.TYPE
            boolean r0 = r0.equals(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.DeviceProperties.isUserBuild():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean isWearable(android.content.Context r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            java.lang.Boolean r0 = com.google.android.gms.common.util.DeviceProperties.zzd
            if (r0 != 0) goto L23
            boolean r0 = com.google.android.gms.common.util.PlatformVersion.isAtLeastKitKatWatch()
            r1 = 0
            if (r0 == 0) goto L1d
            java.lang.String r0 = "android.hardware.type.watch"
            boolean r2 = r2.hasSystemFeature(r0)
            if (r2 == 0) goto L1d
            r1 = 1
        L1d:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            com.google.android.gms.common.util.DeviceProperties.zzd = r2
        L23:
            java.lang.Boolean r2 = com.google.android.gms.common.util.DeviceProperties.zzd
            boolean r2 = r2.booleanValue()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.DeviceProperties.isWearable(android.content.Context):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean isWearableWithoutPlayStore(android.content.Context r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = isWearable(r1)
            if (r0 == 0) goto L11
            boolean r0 = com.google.android.gms.common.util.PlatformVersion.isAtLeastN()
            if (r0 == 0) goto L23
        L11:
            boolean r1 = zza(r1)
            if (r1 == 0) goto L25
            boolean r1 = com.google.android.gms.common.util.PlatformVersion.isAtLeastO()
            if (r1 == 0) goto L23
            boolean r1 = com.google.android.gms.common.util.PlatformVersion.isAtLeastR()
            if (r1 == 0) goto L25
        L23:
            r1 = 1
            return r1
        L25:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.DeviceProperties.isWearableWithoutPlayStore(android.content.Context):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean zza(android.content.Context r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Boolean r0 = com.google.android.gms.common.util.DeviceProperties.zze
            if (r0 != 0) goto L23
            boolean r0 = com.google.android.gms.common.util.PlatformVersion.isAtLeastLollipop()
            r1 = 0
            if (r0 == 0) goto L1d
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            java.lang.String r0 = "cn.google"
            boolean r2 = r2.hasSystemFeature(r0)
            if (r2 == 0) goto L1d
            r1 = 1
        L1d:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            com.google.android.gms.common.util.DeviceProperties.zze = r2
        L23:
            java.lang.Boolean r2 = com.google.android.gms.common.util.DeviceProperties.zze
            boolean r2 = r2.booleanValue()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.DeviceProperties.zza(android.content.Context):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean zzb(android.content.Context r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Boolean r0 = com.google.android.gms.common.util.DeviceProperties.zzg
            if (r0 != 0) goto L2a
            android.content.pm.PackageManager r0 = r2.getPackageManager()
            java.lang.String r1 = "android.hardware.type.iot"
            boolean r0 = r0.hasSystemFeature(r1)
            r1 = 1
            if (r0 != 0) goto L24
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            java.lang.String r0 = "android.hardware.type.embedded"
            boolean r2 = r2.hasSystemFeature(r0)
            if (r2 == 0) goto L23
            goto L24
        L23:
            r1 = 0
        L24:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            com.google.android.gms.common.util.DeviceProperties.zzg = r2
        L2a:
            java.lang.Boolean r2 = com.google.android.gms.common.util.DeviceProperties.zzg
            boolean r2 = r2.booleanValue()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.DeviceProperties.zzb(android.content.Context):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean zzc(android.content.res.Resources r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r3 != 0) goto L9
            return r0
        L9:
            java.lang.Boolean r1 = com.google.android.gms.common.util.DeviceProperties.zzc
            if (r1 != 0) goto L25
            android.content.res.Configuration r3 = r3.getConfiguration()
            int r1 = r3.screenLayout
            r1 = r1 & 15
            r2 = 3
            if (r1 > r2) goto L1f
            int r3 = r3.smallestScreenWidthDp
            r1 = 600(0x258, float:8.41E-43)
            if (r3 < r1) goto L1f
            r0 = 1
        L1f:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
            com.google.android.gms.common.util.DeviceProperties.zzc = r3
        L25:
            java.lang.Boolean r3 = com.google.android.gms.common.util.DeviceProperties.zzc
            boolean r3 = r3.booleanValue()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.DeviceProperties.zzc(android.content.res.Resources):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean isTablet(android.content.res.Resources r4) {
        /*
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
            java.lang.Boolean r1 = com.google.android.gms.common.util.DeviceProperties.zzb
            if (r1 != 0) goto L28
            android.content.res.Configuration r1 = r4.getConfiguration()
            int r1 = r1.screenLayout
            r1 = r1 & 15
            r2 = 3
            r3 = 1
            if (r1 <= r2) goto L1b
        L19:
            r0 = r3
            goto L22
        L1b:
            boolean r4 = zzc(r4)
            if (r4 == 0) goto L22
            goto L19
        L22:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
            com.google.android.gms.common.util.DeviceProperties.zzb = r4
        L28:
            java.lang.Boolean r4 = com.google.android.gms.common.util.DeviceProperties.zzb
            boolean r4 = r4.booleanValue()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.DeviceProperties.isTablet(android.content.res.Resources):boolean");
    }
}
