package androidx.profileinstaller;

import android.content.res.AssetManager;
import androidx.profileinstaller.ProfileInstaller;
import java.io.File;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class DeviceProfileWriter {
    private final String mApkName;
    private final AssetManager mAssetManager;
    private final File mCurProfile;
    private final byte[] mDesiredVersion;
    private boolean mDeviceSupportsAotProfile;
    private final ProfileInstaller.DiagnosticsCallback mDiagnostics;
    private final Executor mExecutor;
    private DexProfileData[] mProfile;
    private final String mProfileMetaSourceLocation;
    private final String mProfileSourceLocation;
    private byte[] mTranscodedProfile;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void result(int r3, java.lang.Object r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.Executor r0 = r2.mExecutor
            androidx.profileinstaller.DeviceProfileWriter$$ExternalSyntheticLambda0 r1 = new androidx.profileinstaller.DeviceProfileWriter$$ExternalSyntheticLambda0
            r1.<init>(r2, r3, r4)
            r0.execute(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.DeviceProfileWriter.result(int, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$result$0$androidx-profileinstaller-DeviceProfileWriter, reason: not valid java name */
    /* synthetic */ void m51lambda$result$0$androidxprofileinstallerDeviceProfileWriter(int r2, java.lang.Object r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback r0 = r1.mDiagnostics
            r0.onResultReceived(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.DeviceProfileWriter.m51lambda$result$0$androidxprofileinstallerDeviceProfileWriter(int, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public DeviceProfileWriter(android.content.res.AssetManager r2, java.util.concurrent.Executor r3, androidx.profileinstaller.ProfileInstaller.DiagnosticsCallback r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.io.File r8) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 0
            r1.mDeviceSupportsAotProfile = r0
            r1.mAssetManager = r2
            r1.mExecutor = r3
            r1.mDiagnostics = r4
            r1.mApkName = r5
            r1.mProfileSourceLocation = r6
            r1.mProfileMetaSourceLocation = r7
            r1.mCurProfile = r8
            byte[] r2 = desiredVersion()
            r1.mDesiredVersion = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.DeviceProfileWriter.<init>(android.content.res.AssetManager, java.util.concurrent.Executor, androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback, java.lang.String, java.lang.String, java.lang.String, java.io.File):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean deviceAllowsProfileInstallerAotWrites() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = r4.mDesiredVersion
            r1 = 0
            if (r0 != 0) goto L15
            int r0 = android.os.Build.VERSION.SDK_INT
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2 = 3
            r4.result(r2, r0)
            return r1
        L15:
            java.io.File r0 = r4.mCurProfile
            boolean r0 = r0.exists()
            r2 = 0
            r3 = 4
            if (r0 == 0) goto L2b
            java.io.File r0 = r4.mCurProfile
            boolean r0 = r0.canWrite()
            if (r0 != 0) goto L30
            r4.result(r3, r2)
            return r1
        L2b:
            java.io.File r0 = r4.mCurProfile     // Catch: java.io.IOException -> L34
            r0.createNewFile()     // Catch: java.io.IOException -> L34
        L30:
            r0 = 1
            r4.mDeviceSupportsAotProfile = r0
            return r0
        L34:
            r4.result(r3, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.DeviceProfileWriter.deviceAllowsProfileInstallerAotWrites():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void assertDeviceAllowsProfileInstallerAotWritesCalled() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.mDeviceSupportsAotProfile
            if (r0 == 0) goto La
            return
        La:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "This device doesn't support aot. Did you call deviceSupportsAotProfile()?"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.DeviceProfileWriter.assertDeviceAllowsProfileInstallerAotWritesCalled():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.profileinstaller.DeviceProfileWriter read() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.assertDeviceAllowsProfileInstallerAotWritesCalled()
            byte[] r0 = r2.mDesiredVersion
            if (r0 != 0) goto Ld
            return r2
        Ld:
            android.content.res.AssetManager r0 = r2.mAssetManager
            java.io.InputStream r0 = r2.getProfileInputStream(r0)
            if (r0 == 0) goto L1b
            androidx.profileinstaller.DexProfileData[] r0 = r2.readProfileInternal(r0)
            r2.mProfile = r0
        L1b:
            androidx.profileinstaller.DexProfileData[] r0 = r2.mProfile
            if (r0 == 0) goto L2e
            boolean r1 = requiresMetadata()
            if (r1 == 0) goto L2e
            byte[] r1 = r2.mDesiredVersion
            androidx.profileinstaller.DeviceProfileWriter r0 = r2.addMetadata(r0, r1)
            if (r0 == 0) goto L2e
            return r0
        L2e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.DeviceProfileWriter.read():androidx.profileinstaller.DeviceProfileWriter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.io.InputStream openStreamFromAssets(android.content.res.AssetManager r2, java.lang.String r3) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.res.AssetFileDescriptor r2 = r2.openFd(r3)     // Catch: java.io.FileNotFoundException -> Le
            java.io.FileInputStream r2 = r2.createInputStream()     // Catch: java.io.FileNotFoundException -> Le
            goto L25
        Le:
            r2 = move-exception
            java.lang.String r2 = r2.getMessage()
            r3 = 0
            if (r2 == 0) goto L24
            java.lang.String r0 = "compressed"
            boolean r2 = r2.contains(r0)
            if (r2 == 0) goto L24
            androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback r2 = r1.mDiagnostics
            r0 = 5
            r2.onDiagnosticReceived(r0, r3)
        L24:
            r2 = r3
        L25:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.DeviceProfileWriter.openStreamFromAssets(android.content.res.AssetManager, java.lang.String):java.io.InputStream");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.io.InputStream getProfileInputStream(android.content.res.AssetManager r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r2.mProfileSourceLocation     // Catch: java.io.IOException -> Lc java.io.FileNotFoundException -> L14
            java.io.InputStream r3 = r2.openStreamFromAssets(r3, r0)     // Catch: java.io.IOException -> Lc java.io.FileNotFoundException -> L14
            goto L1c
        Lc:
            r3 = move-exception
            androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback r0 = r2.mDiagnostics
            r1 = 7
            r0.onResultReceived(r1, r3)
            goto L1b
        L14:
            r3 = move-exception
            androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback r0 = r2.mDiagnostics
            r1 = 6
            r0.onResultReceived(r1, r3)
        L1b:
            r3 = 0
        L1c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.DeviceProfileWriter.getProfileInputStream(android.content.res.AssetManager):java.io.InputStream");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private androidx.profileinstaller.DexProfileData[] readProfileInternal(java.io.InputStream r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 7
            byte[] r1 = androidx.profileinstaller.ProfileTranscoder.MAGIC_PROF     // Catch: java.lang.Throwable -> L1d java.lang.IllegalStateException -> L1f java.io.IOException -> L2b
            byte[] r1 = androidx.profileinstaller.ProfileTranscoder.readHeader(r5, r1)     // Catch: java.lang.Throwable -> L1d java.lang.IllegalStateException -> L1f java.io.IOException -> L2b
            java.lang.String r2 = r4.mApkName     // Catch: java.lang.Throwable -> L1d java.lang.IllegalStateException -> L1f java.io.IOException -> L2b
            androidx.profileinstaller.DexProfileData[] r1 = androidx.profileinstaller.ProfileTranscoder.readProfile(r5, r1, r2)     // Catch: java.lang.Throwable -> L1d java.lang.IllegalStateException -> L1f java.io.IOException -> L2b
            r5.close()     // Catch: java.io.IOException -> L16
            goto L3c
        L16:
            r5 = move-exception
            androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback r2 = r4.mDiagnostics
            r2.onResultReceived(r0, r5)
            goto L3c
        L1d:
            r1 = move-exception
            goto L3d
        L1f:
            r1 = move-exception
            androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback r2 = r4.mDiagnostics     // Catch: java.lang.Throwable -> L1d
            r3 = 8
            r2.onResultReceived(r3, r1)     // Catch: java.lang.Throwable -> L1d
            r5.close()     // Catch: java.io.IOException -> L35
            goto L3b
        L2b:
            r1 = move-exception
            androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback r2 = r4.mDiagnostics     // Catch: java.lang.Throwable -> L1d
            r2.onResultReceived(r0, r1)     // Catch: java.lang.Throwable -> L1d
            r5.close()     // Catch: java.io.IOException -> L35
            goto L3b
        L35:
            r5 = move-exception
            androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback r1 = r4.mDiagnostics
            r1.onResultReceived(r0, r5)
        L3b:
            r1 = 0
        L3c:
            return r1
        L3d:
            r5.close()     // Catch: java.io.IOException -> L41
            goto L47
        L41:
            r5 = move-exception
            androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback r2 = r4.mDiagnostics
            r2.onResultReceived(r0, r5)
        L47:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.DeviceProfileWriter.readProfileInternal(java.io.InputStream):androidx.profileinstaller.DexProfileData[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private androidx.profileinstaller.DeviceProfileWriter addMetadata(androidx.profileinstaller.DexProfileData[] r4, byte[] r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            android.content.res.AssetManager r1 = r3.mAssetManager     // Catch: java.lang.IllegalStateException -> L34 java.io.IOException -> L3f java.io.FileNotFoundException -> L47
            java.lang.String r2 = r3.mProfileMetaSourceLocation     // Catch: java.lang.IllegalStateException -> L34 java.io.IOException -> L3f java.io.FileNotFoundException -> L47
            java.io.InputStream r1 = r3.openStreamFromAssets(r1, r2)     // Catch: java.lang.IllegalStateException -> L34 java.io.IOException -> L3f java.io.FileNotFoundException -> L47
            if (r1 == 0) goto L2e
            byte[] r2 = androidx.profileinstaller.ProfileTranscoder.MAGIC_PROFM     // Catch: java.lang.Throwable -> L22
            byte[] r2 = androidx.profileinstaller.ProfileTranscoder.readHeader(r1, r2)     // Catch: java.lang.Throwable -> L22
            androidx.profileinstaller.DexProfileData[] r4 = androidx.profileinstaller.ProfileTranscoder.readMeta(r1, r2, r5, r4)     // Catch: java.lang.Throwable -> L22
            r3.mProfile = r4     // Catch: java.lang.Throwable -> L22
            if (r1 == 0) goto L21
            r1.close()     // Catch: java.lang.IllegalStateException -> L34 java.io.IOException -> L3f java.io.FileNotFoundException -> L47
        L21:
            return r3
        L22:
            r4 = move-exception
            if (r1 == 0) goto L2d
            r1.close()     // Catch: java.lang.Throwable -> L29
            goto L2d
        L29:
            r5 = move-exception
            r4.addSuppressed(r5)     // Catch: java.lang.IllegalStateException -> L34 java.io.IOException -> L3f java.io.FileNotFoundException -> L47
        L2d:
            throw r4     // Catch: java.lang.IllegalStateException -> L34 java.io.IOException -> L3f java.io.FileNotFoundException -> L47
        L2e:
            if (r1 == 0) goto L4f
            r1.close()     // Catch: java.lang.IllegalStateException -> L34 java.io.IOException -> L3f java.io.FileNotFoundException -> L47
            goto L4f
        L34:
            r4 = move-exception
            r3.mProfile = r0
            androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback r5 = r3.mDiagnostics
            r1 = 8
            r5.onResultReceived(r1, r4)
            goto L4f
        L3f:
            r4 = move-exception
            androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback r5 = r3.mDiagnostics
            r1 = 7
            r5.onResultReceived(r1, r4)
            goto L4f
        L47:
            r4 = move-exception
            androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback r5 = r3.mDiagnostics
            r1 = 9
            r5.onResultReceived(r1, r4)
        L4f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.DeviceProfileWriter.addMetadata(androidx.profileinstaller.DexProfileData[], byte[]):androidx.profileinstaller.DeviceProfileWriter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.profileinstaller.DeviceProfileWriter transcodeIfNeeded() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.profileinstaller.DexProfileData[] r0 = r4.mProfile
            byte[] r1 = r4.mDesiredVersion
            if (r0 == 0) goto L52
            if (r1 != 0) goto Le
            goto L52
        Le:
            r4.assertDeviceAllowsProfileInstallerAotWritesCalled()
            r2 = 0
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream     // Catch: java.lang.IllegalStateException -> L40 java.io.IOException -> L49
            r3.<init>()     // Catch: java.lang.IllegalStateException -> L40 java.io.IOException -> L49
            androidx.profileinstaller.ProfileTranscoder.writeHeader(r3, r1)     // Catch: java.lang.Throwable -> L36
            boolean r0 = androidx.profileinstaller.ProfileTranscoder.transcodeAndWriteBody(r3, r1, r0)     // Catch: java.lang.Throwable -> L36
            if (r0 != 0) goto L2c
            androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback r0 = r4.mDiagnostics     // Catch: java.lang.Throwable -> L36
            r1 = 5
            r0.onResultReceived(r1, r2)     // Catch: java.lang.Throwable -> L36
            r4.mProfile = r2     // Catch: java.lang.Throwable -> L36
            r3.close()     // Catch: java.lang.IllegalStateException -> L40 java.io.IOException -> L49
            return r4
        L2c:
            byte[] r0 = r3.toByteArray()     // Catch: java.lang.Throwable -> L36
            r4.mTranscodedProfile = r0     // Catch: java.lang.Throwable -> L36
            r3.close()     // Catch: java.lang.IllegalStateException -> L40 java.io.IOException -> L49
            goto L50
        L36:
            r0 = move-exception
            r3.close()     // Catch: java.lang.Throwable -> L3b
            goto L3f
        L3b:
            r1 = move-exception
            r0.addSuppressed(r1)     // Catch: java.lang.IllegalStateException -> L40 java.io.IOException -> L49
        L3f:
            throw r0     // Catch: java.lang.IllegalStateException -> L40 java.io.IOException -> L49
        L40:
            r0 = move-exception
            androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback r1 = r4.mDiagnostics
            r3 = 8
            r1.onResultReceived(r3, r0)
            goto L50
        L49:
            r0 = move-exception
            androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback r1 = r4.mDiagnostics
            r3 = 7
            r1.onResultReceived(r3, r0)
        L50:
            r4.mProfile = r2
        L52:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.DeviceProfileWriter.transcodeIfNeeded():androidx.profileinstaller.DeviceProfileWriter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean write() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = r5.mTranscodedProfile
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            r5.assertDeviceAllowsProfileInstallerAotWritesCalled()
            r2 = 0
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43 java.io.FileNotFoundException -> L49
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43 java.io.FileNotFoundException -> L49
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L37
            java.io.File r4 = r5.mCurProfile     // Catch: java.lang.Throwable -> L37
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L37
            androidx.profileinstaller.Encoding.writeAll(r3, r0)     // Catch: java.lang.Throwable -> L2d
            r4 = 1
            r5.result(r4, r2)     // Catch: java.lang.Throwable -> L2d
            r0.close()     // Catch: java.lang.Throwable -> L37
            r3.close()     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43 java.io.FileNotFoundException -> L49
            r5.mTranscodedProfile = r2
            r5.mProfile = r2
            return r4
        L2d:
            r4 = move-exception
            r0.close()     // Catch: java.lang.Throwable -> L32
            goto L36
        L32:
            r0 = move-exception
            r4.addSuppressed(r0)     // Catch: java.lang.Throwable -> L37
        L36:
            throw r4     // Catch: java.lang.Throwable -> L37
        L37:
            r0 = move-exception
            r3.close()     // Catch: java.lang.Throwable -> L3c
            goto L40
        L3c:
            r3 = move-exception
            r0.addSuppressed(r3)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43 java.io.FileNotFoundException -> L49
        L40:
            throw r0     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43 java.io.FileNotFoundException -> L49
        L41:
            r0 = move-exception
            goto L53
        L43:
            r0 = move-exception
            r3 = 7
            r5.result(r3, r0)     // Catch: java.lang.Throwable -> L41
            goto L4e
        L49:
            r0 = move-exception
            r3 = 6
            r5.result(r3, r0)     // Catch: java.lang.Throwable -> L41
        L4e:
            r5.mTranscodedProfile = r2
            r5.mProfile = r2
            return r1
        L53:
            r5.mTranscodedProfile = r2
            r5.mProfile = r2
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.DeviceProfileWriter.write():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static byte[] desiredVersion() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            r2 = 0
            if (r0 <= r1) goto Ld
            return r2
        Ld:
            int r0 = android.os.Build.VERSION.SDK_INT
            switch(r0) {
                case 26: goto L1c;
                case 27: goto L19;
                case 28: goto L16;
                case 29: goto L16;
                case 30: goto L16;
                case 31: goto L13;
                case 32: goto L13;
                case 33: goto L13;
                case 34: goto L13;
                default: goto L12;
            }
        L12:
            return r2
        L13:
            byte[] r0 = androidx.profileinstaller.ProfileVersion.V015_S
            return r0
        L16:
            byte[] r0 = androidx.profileinstaller.ProfileVersion.V010_P
            return r0
        L19:
            byte[] r0 = androidx.profileinstaller.ProfileVersion.V009_O_MR1
            return r0
        L1c:
            byte[] r0 = androidx.profileinstaller.ProfileVersion.V005_O
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.DeviceProfileWriter.desiredVersion():byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean requiresMetadata() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            r2 = 0
            if (r0 <= r1) goto Ld
            return r2
        Ld:
            int r0 = android.os.Build.VERSION.SDK_INT
            switch(r0) {
                case 31: goto L13;
                case 32: goto L13;
                case 33: goto L13;
                case 34: goto L13;
                default: goto L12;
            }
        L12:
            return r2
        L13:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.DeviceProfileWriter.requiresMetadata():boolean");
    }
}
