package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    private static final String ANDROID_INSTALLER = "android-installer";
    private static final String ANDROID_PLATFORM = "android-platform";
    private static final String DEVICE_BRAND = "device-brand";
    private static final String DEVICE_MODEL = "device-model";
    private static final String DEVICE_NAME = "device-name";
    private static final String FIREBASE_ANDROID = "fire-android";
    private static final String FIREBASE_COMMON = "fire-core";
    private static final String KOTLIN = "kotlin";
    private static final String MIN_SDK = "android-min-sdk";
    private static final String TARGET_SDK = "android-target-sdk";

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public FirebaseCommonRegistrar() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.FirebaseCommonRegistrar.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.components.ComponentRegistrar
    public java.util.List<com.google.firebase.components.Component<?>> getComponents() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.google.firebase.components.Component r1 = com.google.firebase.platforminfo.DefaultUserAgentPublisher.component()
            r0.add(r1)
            com.google.firebase.components.Component r1 = com.google.firebase.heartbeatinfo.DefaultHeartBeatController.component()
            r0.add(r1)
            int r1 = android.os.Build.VERSION.SDK_INT
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = "fire-android"
            com.google.firebase.components.Component r1 = com.google.firebase.platforminfo.LibraryVersionComponent.create(r2, r1)
            r0.add(r1)
            java.lang.String r1 = "fire-core"
            java.lang.String r2 = "20.2.0"
            com.google.firebase.components.Component r1 = com.google.firebase.platforminfo.LibraryVersionComponent.create(r1, r2)
            r0.add(r1)
            java.lang.String r1 = android.os.Build.PRODUCT
            java.lang.String r1 = safeValue(r1)
            java.lang.String r2 = "device-name"
            com.google.firebase.components.Component r1 = com.google.firebase.platforminfo.LibraryVersionComponent.create(r2, r1)
            r0.add(r1)
            java.lang.String r1 = android.os.Build.DEVICE
            java.lang.String r1 = safeValue(r1)
            java.lang.String r2 = "device-model"
            com.google.firebase.components.Component r1 = com.google.firebase.platforminfo.LibraryVersionComponent.create(r2, r1)
            r0.add(r1)
            java.lang.String r1 = android.os.Build.BRAND
            java.lang.String r1 = safeValue(r1)
            java.lang.String r2 = "device-brand"
            com.google.firebase.components.Component r1 = com.google.firebase.platforminfo.LibraryVersionComponent.create(r2, r1)
            r0.add(r1)
            com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0 r1 = new com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0
            r1.<init>()
            java.lang.String r2 = "android-target-sdk"
            com.google.firebase.components.Component r1 = com.google.firebase.platforminfo.LibraryVersionComponent.fromContext(r2, r1)
            r0.add(r1)
            com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda1 r1 = new com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda1
            r1.<init>()
            java.lang.String r2 = "android-min-sdk"
            com.google.firebase.components.Component r1 = com.google.firebase.platforminfo.LibraryVersionComponent.fromContext(r2, r1)
            r0.add(r1)
            com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda2 r1 = new com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda2
            r1.<init>()
            java.lang.String r2 = "android-platform"
            com.google.firebase.components.Component r1 = com.google.firebase.platforminfo.LibraryVersionComponent.fromContext(r2, r1)
            r0.add(r1)
            com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda3 r1 = new com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda3
            r1.<init>()
            java.lang.String r2 = "android-installer"
            com.google.firebase.components.Component r1 = com.google.firebase.platforminfo.LibraryVersionComponent.fromContext(r2, r1)
            r0.add(r1)
            java.lang.String r1 = com.google.firebase.platforminfo.KotlinDetector.detectVersion()
            if (r1 == 0) goto La6
            java.lang.String r2 = "kotlin"
            com.google.firebase.components.Component r1 = com.google.firebase.platforminfo.LibraryVersionComponent.create(r2, r1)
            r0.add(r1)
        La6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.FirebaseCommonRegistrar.getComponents():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.String lambda$getComponents$0(android.content.Context r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.pm.ApplicationInfo r1 = r1.getApplicationInfo()
            if (r1 == 0) goto L12
            int r1 = r1.targetSdkVersion
            java.lang.String r1 = java.lang.String.valueOf(r1)
            return r1
        L12:
            java.lang.String r1 = ""
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.FirebaseCommonRegistrar.lambda$getComponents$0(android.content.Context):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.String lambda$getComponents$1(android.content.Context r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.pm.ApplicationInfo r1 = r1.getApplicationInfo()
            if (r1 == 0) goto L12
            int r1 = r1.minSdkVersion
            java.lang.String r1 = java.lang.String.valueOf(r1)
            return r1
        L12:
            java.lang.String r1 = ""
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.FirebaseCommonRegistrar.lambda$getComponents$1(android.content.Context):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.String lambda$getComponents$2(android.content.Context r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.pm.PackageManager r0 = r2.getPackageManager()
            java.lang.String r1 = "android.hardware.type.television"
            boolean r0 = r0.hasSystemFeature(r1)
            if (r0 == 0) goto L14
            java.lang.String r2 = "tv"
            return r2
        L14:
            android.content.pm.PackageManager r0 = r2.getPackageManager()
            java.lang.String r1 = "android.hardware.type.watch"
            boolean r0 = r0.hasSystemFeature(r1)
            if (r0 == 0) goto L23
            java.lang.String r2 = "watch"
            return r2
        L23:
            android.content.pm.PackageManager r0 = r2.getPackageManager()
            java.lang.String r1 = "android.hardware.type.automotive"
            boolean r0 = r0.hasSystemFeature(r1)
            if (r0 == 0) goto L32
            java.lang.String r2 = "auto"
            return r2
        L32:
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            java.lang.String r0 = "android.hardware.type.embedded"
            boolean r2 = r2.hasSystemFeature(r0)
            if (r2 == 0) goto L41
            java.lang.String r2 = "embedded"
            return r2
        L41:
            java.lang.String r2 = ""
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.FirebaseCommonRegistrar.lambda$getComponents$2(android.content.Context):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.String lambda$getComponents$3(android.content.Context r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.pm.PackageManager r0 = r1.getPackageManager()
            java.lang.String r1 = r1.getPackageName()
            java.lang.String r1 = r0.getInstallerPackageName(r1)
            if (r1 == 0) goto L18
            java.lang.String r1 = safeValue(r1)
            goto L1a
        L18:
            java.lang.String r1 = ""
        L1a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.FirebaseCommonRegistrar.lambda$getComponents$3(android.content.Context):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String safeValue(java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 32
            r1 = 95
            java.lang.String r2 = r2.replace(r0, r1)
            r0 = 47
            java.lang.String r2 = r2.replace(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.FirebaseCommonRegistrar.safeValue(java.lang.String):java.lang.String");
    }
}
