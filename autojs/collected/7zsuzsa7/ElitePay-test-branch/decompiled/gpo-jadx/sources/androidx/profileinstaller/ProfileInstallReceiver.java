package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import androidx.profileinstaller.ProfileInstaller;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    public static final String ACTION_BENCHMARK_OPERATION = "androidx.profileinstaller.action.BENCHMARK_OPERATION";
    public static final String ACTION_INSTALL_PROFILE = "androidx.profileinstaller.action.INSTALL_PROFILE";
    public static final String ACTION_SAVE_PROFILE = "androidx.profileinstaller.action.SAVE_PROFILE";
    public static final String ACTION_SKIP_FILE = "androidx.profileinstaller.action.SKIP_FILE";
    private static final String EXTRA_BENCHMARK_OPERATION = "EXTRA_BENCHMARK_OPERATION";
    private static final String EXTRA_BENCHMARK_OPERATION_DROP_SHADER_CACHE = "DROP_SHADER_CACHE";
    private static final String EXTRA_SKIP_FILE_OPERATION = "EXTRA_SKIP_FILE_OPERATION";
    private static final String EXTRA_SKIP_FILE_OPERATION_DELETE = "DELETE_SKIP_FILE";
    private static final String EXTRA_SKIP_FILE_OPERATION_WRITE = "WRITE_SKIP_FILE";

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ProfileInstallReceiver() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.ProfileInstallReceiver.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.content.BroadcastReceiver
    public void onReceive(android.content.Context r3, android.content.Intent r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto L8
            return
        L8:
            java.lang.String r0 = r4.getAction()
            java.lang.String r1 = "androidx.profileinstaller.action.INSTALL_PROFILE"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L24
            androidx.profileinstaller.ProfileInstallReceiver$$ExternalSyntheticLambda0 r4 = new androidx.profileinstaller.ProfileInstallReceiver$$ExternalSyntheticLambda0
            r4.<init>()
            androidx.profileinstaller.ProfileInstallReceiver$ResultDiagnostics r0 = new androidx.profileinstaller.ProfileInstallReceiver$ResultDiagnostics
            r0.<init>(r2)
            r1 = 1
            androidx.profileinstaller.ProfileInstaller.writeProfile(r3, r4, r0, r1)
            goto La0
        L24:
            java.lang.String r1 = "androidx.profileinstaller.action.SKIP_FILE"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L64
            android.os.Bundle r4 = r4.getExtras()
            if (r4 == 0) goto La0
            java.lang.String r0 = "EXTRA_SKIP_FILE_OPERATION"
            java.lang.String r4 = r4.getString(r0)
            java.lang.String r0 = "WRITE_SKIP_FILE"
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L4e
            androidx.profileinstaller.ProfileInstallReceiver$$ExternalSyntheticLambda0 r4 = new androidx.profileinstaller.ProfileInstallReceiver$$ExternalSyntheticLambda0
            r4.<init>()
            androidx.profileinstaller.ProfileInstallReceiver$ResultDiagnostics r0 = new androidx.profileinstaller.ProfileInstallReceiver$ResultDiagnostics
            r0.<init>(r2)
            androidx.profileinstaller.ProfileInstaller.writeSkipFile(r3, r4, r0)
            goto La0
        L4e:
            java.lang.String r0 = "DELETE_SKIP_FILE"
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto La0
            androidx.profileinstaller.ProfileInstallReceiver$$ExternalSyntheticLambda0 r4 = new androidx.profileinstaller.ProfileInstallReceiver$$ExternalSyntheticLambda0
            r4.<init>()
            androidx.profileinstaller.ProfileInstallReceiver$ResultDiagnostics r0 = new androidx.profileinstaller.ProfileInstallReceiver$ResultDiagnostics
            r0.<init>(r2)
            androidx.profileinstaller.ProfileInstaller.deleteSkipFile(r3, r4, r0)
            goto La0
        L64:
            java.lang.String r1 = "androidx.profileinstaller.action.SAVE_PROFILE"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L75
            androidx.profileinstaller.ProfileInstallReceiver$ResultDiagnostics r3 = new androidx.profileinstaller.ProfileInstallReceiver$ResultDiagnostics
            r3.<init>(r2)
            saveProfile(r3)
            goto La0
        L75:
            java.lang.String r1 = "androidx.profileinstaller.action.BENCHMARK_OPERATION"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto La0
            android.os.Bundle r4 = r4.getExtras()
            if (r4 == 0) goto La0
            java.lang.String r0 = "EXTRA_BENCHMARK_OPERATION"
            java.lang.String r4 = r4.getString(r0)
            androidx.profileinstaller.ProfileInstallReceiver$ResultDiagnostics r0 = new androidx.profileinstaller.ProfileInstallReceiver$ResultDiagnostics
            r0.<init>(r2)
            java.lang.String r1 = "DROP_SHADER_CACHE"
            boolean r4 = r1.equals(r4)
            if (r4 == 0) goto L9a
            androidx.profileinstaller.BenchmarkOperation.dropShaderCache(r3, r0)
            goto La0
        L9a:
            r3 = 16
            r4 = 0
            r0.onResultReceived(r3, r4)
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.ProfileInstallReceiver.onReceive(android.content.Context, android.content.Intent):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void saveProfile(androidx.profileinstaller.ProfileInstaller.DiagnosticsCallback r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Process.myPid()
            r1 = 10
            android.os.Process.sendSignal(r0, r1)
            r0 = 12
            r1 = 0
            r2.onResultReceived(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.ProfileInstallReceiver.saveProfile(androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback):void");
    }

    class ResultDiagnostics implements ProfileInstaller.DiagnosticsCallback {
        final /* synthetic */ ProfileInstallReceiver this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        ResultDiagnostics(androidx.profileinstaller.ProfileInstallReceiver r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.<init>()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.ProfileInstallReceiver.ResultDiagnostics.<init>(androidx.profileinstaller.ProfileInstallReceiver):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.profileinstaller.ProfileInstaller.DiagnosticsCallback
        public void onDiagnosticReceived(int r2, java.lang.Object r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback r0 = androidx.profileinstaller.ProfileInstaller.LOG_DIAGNOSTICS
                r0.onDiagnosticReceived(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.ProfileInstallReceiver.ResultDiagnostics.onDiagnosticReceived(int, java.lang.Object):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.profileinstaller.ProfileInstaller.DiagnosticsCallback
        public void onResultReceived(int r2, java.lang.Object r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback r0 = androidx.profileinstaller.ProfileInstaller.LOG_DIAGNOSTICS
                r0.onResultReceived(r2, r3)
                androidx.profileinstaller.ProfileInstallReceiver r3 = r1.this$0
                r3.setResultCode(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.ProfileInstallReceiver.ResultDiagnostics.onResultReceived(int, java.lang.Object):void");
        }
    }
}
