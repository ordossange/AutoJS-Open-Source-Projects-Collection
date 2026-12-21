package androidx.core.util;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class AtomicFile {
    private static final String LOG_TAG = "AtomicFile";
    private final File mBaseName;
    private final File mLegacyBackupName;
    private final File mNewName;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AtomicFile(java.io.File r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            r3.mBaseName = r4
            java.io.File r0 = new java.io.File
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r4.getPath()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ".new"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            r3.mNewName = r0
            java.io.File r0 = new java.io.File
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = r4.getPath()
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = ".bak"
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            r3.mLegacyBackupName = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.util.AtomicFile.<init>(java.io.File):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.io.File getBaseFile() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.File r0 = r1.mBaseName
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.util.AtomicFile.getBaseFile():java.io.File");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void delete() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.File r0 = r1.mBaseName
            r0.delete()
            java.io.File r0 = r1.mNewName
            r0.delete()
            java.io.File r0 = r1.mLegacyBackupName
            r0.delete()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.util.AtomicFile.delete():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.io.FileOutputStream startWrite() throws java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.File r0 = r4.mLegacyBackupName
            boolean r0 = r0.exists()
            if (r0 == 0) goto L14
            java.io.File r0 = r4.mLegacyBackupName
            java.io.File r1 = r4.mBaseName
            rename(r0, r1)
        L14:
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.io.FileNotFoundException -> L1c
            java.io.File r1 = r4.mNewName     // Catch: java.io.FileNotFoundException -> L1c
            r0.<init>(r1)     // Catch: java.io.FileNotFoundException -> L1c
            return r0
        L1c:
            java.io.File r0 = r4.mNewName
            java.io.File r0 = r0.getParentFile()
            boolean r0 = r0.mkdirs()
            if (r0 == 0) goto L48
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.io.FileNotFoundException -> L30
            java.io.File r1 = r4.mNewName     // Catch: java.io.FileNotFoundException -> L30
            r0.<init>(r1)     // Catch: java.io.FileNotFoundException -> L30
            return r0
        L30:
            r0 = move-exception
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to create new file "
            r2.<init>(r3)
            java.io.File r3 = r4.mNewName
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2, r0)
            throw r1
        L48:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to create directory for "
            r1.<init>(r2)
            java.io.File r2 = r4.mNewName
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.util.AtomicFile.startWrite():java.io.FileOutputStream");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void finishWrite(java.io.FileOutputStream r3) {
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
            boolean r0 = sync(r3)
            java.lang.String r1 = "AtomicFile"
            if (r0 != 0) goto L15
            java.lang.String r0 = "Failed to sync file output stream"
            android.util.Log.e(r1, r0)
        L15:
            r3.close()     // Catch: java.io.IOException -> L19
            goto L1f
        L19:
            r3 = move-exception
            java.lang.String r0 = "Failed to close file output stream"
            android.util.Log.e(r1, r0, r3)
        L1f:
            java.io.File r3 = r2.mNewName
            java.io.File r0 = r2.mBaseName
            rename(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.util.AtomicFile.finishWrite(java.io.FileOutputStream):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void failWrite(java.io.FileOutputStream r3) {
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
            boolean r0 = sync(r3)
            java.lang.String r1 = "AtomicFile"
            if (r0 != 0) goto L15
            java.lang.String r0 = "Failed to sync file output stream"
            android.util.Log.e(r1, r0)
        L15:
            r3.close()     // Catch: java.io.IOException -> L19
            goto L1f
        L19:
            r3 = move-exception
            java.lang.String r0 = "Failed to close file output stream"
            android.util.Log.e(r1, r0, r3)
        L1f:
            java.io.File r3 = r2.mNewName
            boolean r3 = r3.delete()
            if (r3 != 0) goto L3b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "Failed to delete new file "
            r3.<init>(r0)
            java.io.File r0 = r2.mNewName
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            android.util.Log.e(r1, r3)
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.util.AtomicFile.failWrite(java.io.FileOutputStream):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.io.FileInputStream openRead() throws java.io.FileNotFoundException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.File r0 = r2.mLegacyBackupName
            boolean r0 = r0.exists()
            if (r0 == 0) goto L14
            java.io.File r0 = r2.mLegacyBackupName
            java.io.File r1 = r2.mBaseName
            rename(r0, r1)
        L14:
            java.io.File r0 = r2.mNewName
            boolean r0 = r0.exists()
            if (r0 == 0) goto L42
            java.io.File r0 = r2.mBaseName
            boolean r0 = r0.exists()
            if (r0 == 0) goto L42
            java.io.File r0 = r2.mNewName
            boolean r0 = r0.delete()
            if (r0 != 0) goto L42
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Failed to delete outdated new file "
            r0.<init>(r1)
            java.io.File r1 = r2.mNewName
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "AtomicFile"
            android.util.Log.e(r1, r0)
        L42:
            java.io.FileInputStream r0 = new java.io.FileInputStream
            java.io.File r1 = r2.mBaseName
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.util.AtomicFile.openRead():java.io.FileInputStream");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public byte[] readFully() throws java.io.IOException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.FileInputStream r0 = r6.openRead()
            int r1 = r0.available()     // Catch: java.lang.Throwable -> L2e
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L2e
            r2 = 0
            r3 = r2
        L11:
            int r4 = r1.length     // Catch: java.lang.Throwable -> L2e
            int r4 = r4 - r3
            int r4 = r0.read(r1, r3, r4)     // Catch: java.lang.Throwable -> L2e
            if (r4 > 0) goto L1d
            r0.close()
            return r1
        L1d:
            int r3 = r3 + r4
            int r4 = r0.available()     // Catch: java.lang.Throwable -> L2e
            int r5 = r1.length     // Catch: java.lang.Throwable -> L2e
            int r5 = r5 - r3
            if (r4 <= r5) goto L11
            int r4 = r4 + r3
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L2e
            java.lang.System.arraycopy(r1, r2, r4, r2, r3)     // Catch: java.lang.Throwable -> L2e
            r1 = r4
            goto L11
        L2e:
            r1 = move-exception
            r0.close()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.util.AtomicFile.readFully():byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean sync(java.io.FileOutputStream r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.FileDescriptor r1 = r1.getFD()     // Catch: java.io.IOException -> Le
            r1.sync()     // Catch: java.io.IOException -> Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.util.AtomicFile.sync(java.io.FileOutputStream):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void rename(java.io.File r3, java.io.File r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.isDirectory()
            java.lang.String r1 = "AtomicFile"
            if (r0 == 0) goto L25
            boolean r0 = r4.delete()
            if (r0 != 0) goto L25
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to delete file which is a directory "
            r0.<init>(r2)
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.String r0 = r0.toString()
            android.util.Log.e(r1, r0)
        L25:
            boolean r0 = r3.renameTo(r4)
            if (r0 != 0) goto L47
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to rename "
            r0.<init>(r2)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r0 = " to "
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            android.util.Log.e(r1, r3)
        L47:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.util.AtomicFile.rename(java.io.File, java.io.File):void");
    }
}
