package androidx.core.content;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class PermissionChecker {
    public static final int PERMISSION_DENIED = -1;
    public static final int PERMISSION_DENIED_APP_OP = -2;
    public static final int PERMISSION_GRANTED = 0;

    @Retention(RetentionPolicy.SOURCE)
    public @interface PermissionResult {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private PermissionChecker() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.PermissionChecker.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int checkPermission(android.content.Context r2, java.lang.String r3, int r4, int r5, java.lang.String r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r4 = r2.checkPermission(r3, r4, r5)
            r0 = -1
            if (r4 != r0) goto Ld
            return r0
        Ld:
            java.lang.String r3 = androidx.core.app.AppOpsManagerCompat.permissionToOp(r3)
            r4 = 0
            if (r3 != 0) goto L15
            return r4
        L15:
            if (r6 != 0) goto L29
            android.content.pm.PackageManager r6 = r2.getPackageManager()
            java.lang.String[] r6 = r6.getPackagesForUid(r5)
            if (r6 == 0) goto L28
            int r1 = r6.length
            if (r1 > 0) goto L25
            goto L28
        L25:
            r6 = r6[r4]
            goto L29
        L28:
            return r0
        L29:
            int r0 = android.os.Process.myUid()
            java.lang.String r1 = r2.getPackageName()
            if (r0 != r5) goto L3e
            boolean r0 = androidx.core.util.ObjectsCompat.equals(r1, r6)
            if (r0 == 0) goto L3e
            int r2 = androidx.core.app.AppOpsManagerCompat.checkOrNoteProxyOp(r2, r5, r3, r6)
            goto L42
        L3e:
            int r2 = androidx.core.app.AppOpsManagerCompat.noteProxyOpNoThrow(r2, r3, r6)
        L42:
            if (r2 != 0) goto L45
            goto L46
        L45:
            r4 = -2
        L46:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.PermissionChecker.checkPermission(android.content.Context, java.lang.String, int, int, java.lang.String):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int checkSelfPermission(android.content.Context r3, java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Process.myPid()
            int r1 = android.os.Process.myUid()
            java.lang.String r2 = r3.getPackageName()
            int r3 = checkPermission(r3, r4, r0, r1, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.PermissionChecker.checkSelfPermission(android.content.Context, java.lang.String):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int checkCallingPermission(android.content.Context r2, java.lang.String r3, java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Binder.getCallingPid()
            int r1 = android.os.Process.myPid()
            if (r0 != r1) goto L11
            r2 = -1
            return r2
        L11:
            int r0 = android.os.Binder.getCallingPid()
            int r1 = android.os.Binder.getCallingUid()
            int r2 = checkPermission(r2, r3, r0, r1, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.PermissionChecker.checkCallingPermission(android.content.Context, java.lang.String, java.lang.String):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int checkCallingOrSelfPermission(android.content.Context r3, java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Binder.getCallingPid()
            int r1 = android.os.Process.myPid()
            if (r0 != r1) goto L14
            java.lang.String r0 = r3.getPackageName()
            goto L15
        L14:
            r0 = 0
        L15:
            int r1 = android.os.Binder.getCallingPid()
            int r2 = android.os.Binder.getCallingUid()
            int r3 = checkPermission(r3, r4, r1, r2, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.PermissionChecker.checkCallingOrSelfPermission(android.content.Context, java.lang.String):int");
    }
}
