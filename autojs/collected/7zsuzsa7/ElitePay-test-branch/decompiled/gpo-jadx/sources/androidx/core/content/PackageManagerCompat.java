package androidx.core.content;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class PackageManagerCompat {
    public static final String ACTION_PERMISSION_REVOCATION_SETTINGS = "android.intent.action.AUTO_REVOKE_PERMISSIONS";
    public static final String LOG_TAG = "PackageManagerCompat";

    @Retention(RetentionPolicy.SOURCE)
    public @interface UnusedAppRestrictionsStatus {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private PackageManagerCompat() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.PackageManagerCompat.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.common.util.concurrent.ListenableFuture<java.lang.Integer> getUnusedAppRestrictionsStatus(android.content.Context r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.concurrent.futures.ResolvableFuture r0 = androidx.concurrent.futures.ResolvableFuture.create()
            boolean r1 = androidx.core.os.UserManagerCompat.isUserUnlocked(r7)
            java.lang.String r2 = "PackageManagerCompat"
            r3 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            if (r1 != 0) goto L1f
            r0.set(r3)
            java.lang.String r7 = "User is in locked direct boot mode"
            android.util.Log.e(r2, r7)
            return r0
        L1f:
            android.content.pm.PackageManager r1 = r7.getPackageManager()
            boolean r1 = areUnusedAppRestrictionsAvailable(r1)
            if (r1 != 0) goto L32
            r7 = 1
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r0.set(r7)
            return r0
        L32:
            android.content.pm.ApplicationInfo r1 = r7.getApplicationInfo()
            int r1 = r1.targetSdkVersion
            r4 = 30
            if (r1 >= r4) goto L45
            r0.set(r3)
            java.lang.String r7 = "Target SDK version below API 30"
            android.util.Log.e(r2, r7)
            return r0
        L45:
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 4
            r5 = 2
            r6 = 31
            if (r2 < r6) goto L66
            boolean r7 = androidx.core.content.PackageManagerCompat.Api30Impl.areUnusedAppRestrictionsEnabled(r7)
            if (r7 == 0) goto L5e
            if (r1 < r6) goto L56
            r3 = 5
        L56:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            r0.set(r7)
            goto L65
        L5e:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
            r0.set(r7)
        L65:
            return r0
        L66:
            int r1 = android.os.Build.VERSION.SDK_INT
            if (r1 != r4) goto L7a
            boolean r7 = androidx.core.content.PackageManagerCompat.Api30Impl.areUnusedAppRestrictionsEnabled(r7)
            if (r7 == 0) goto L71
            goto L72
        L71:
            r3 = r5
        L72:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            r0.set(r7)
            return r0
        L7a:
            androidx.core.content.UnusedAppRestrictionsBackportServiceConnection r1 = new androidx.core.content.UnusedAppRestrictionsBackportServiceConnection
            r1.<init>(r7)
            java.util.Objects.requireNonNull(r1)
            androidx.core.content.PackageManagerCompat$$ExternalSyntheticLambda0 r7 = new androidx.core.content.PackageManagerCompat$$ExternalSyntheticLambda0
            r7.<init>(r1)
            java.util.concurrent.ExecutorService r2 = java.util.concurrent.Executors.newSingleThreadExecutor()
            r0.addListener(r7, r2)
            r1.connectAndFetchResult(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.PackageManagerCompat.getUnusedAppRestrictionsStatus(android.content.Context):com.google.common.util.concurrent.ListenableFuture");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean areUnusedAppRestrictionsAvailable(android.content.pm.PackageManager r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 1
            r2 = 0
            r3 = 30
            if (r0 < r3) goto Lf
            r0 = r1
            goto L10
        Lf:
            r0 = r2
        L10:
            int r4 = android.os.Build.VERSION.SDK_INT
            if (r4 >= r3) goto L16
            r3 = r1
            goto L17
        L16:
            r3 = r2
        L17:
            java.lang.String r5 = getPermissionRevocationVerifierApp(r5)
            if (r5 == 0) goto L1f
            r5 = r1
            goto L20
        L1f:
            r5 = r2
        L20:
            if (r0 != 0) goto L28
            if (r3 == 0) goto L27
            if (r5 == 0) goto L27
            goto L28
        L27:
            r1 = r2
        L28:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.PackageManagerCompat.areUnusedAppRestrictionsAvailable(android.content.pm.PackageManager):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String getPermissionRevocationVerifierApp(android.content.pm.PackageManager r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.intent.action.AUTO_REVOKE_PERMISSIONS"
            r0.<init>(r1)
            java.lang.String r1 = "package"
            java.lang.String r2 = "com.example"
            r3 = 0
            android.net.Uri r1 = android.net.Uri.fromParts(r1, r2, r3)
            android.content.Intent r0 = r0.setData(r1)
            r1 = 0
            java.util.List r0 = r4.queryIntentActivities(r0, r1)
            java.util.Iterator r0 = r0.iterator()
        L22:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L40
            java.lang.Object r1 = r0.next()
            android.content.pm.ResolveInfo r1 = (android.content.pm.ResolveInfo) r1
            android.content.pm.ActivityInfo r1 = r1.activityInfo
            java.lang.String r1 = r1.packageName
            java.lang.String r2 = "android.permission.PACKAGE_VERIFICATION_AGENT"
            int r2 = r4.checkPermission(r2, r1)
            if (r2 == 0) goto L3b
            goto L22
        L3b:
            if (r3 == 0) goto L3e
            return r3
        L3e:
            r3 = r1
            goto L22
        L40:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.PackageManagerCompat.getPermissionRevocationVerifierApp(android.content.pm.PackageManager):java.lang.String");
    }

    private static class Api30Impl {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Api30Impl() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.PackageManagerCompat.Api30Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static boolean areUnusedAppRestrictionsEnabled(android.content.Context r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.content.pm.PackageManager r1 = r1.getPackageManager()
                boolean r1 = r1.isAutoRevokeWhitelisted()
                r1 = r1 ^ 1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.PackageManagerCompat.Api30Impl.areUnusedAppRestrictionsEnabled(android.content.Context):boolean");
        }
    }
}
