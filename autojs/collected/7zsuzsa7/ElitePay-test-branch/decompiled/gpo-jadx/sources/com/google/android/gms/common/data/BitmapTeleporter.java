package com.google.android.gms.common.data;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.io.File;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class BitmapTeleporter extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<BitmapTeleporter> CREATOR;
    final int zaa;
    ParcelFileDescriptor zab;
    final int zac;
    private Bitmap zad;
    private boolean zae;
    private File zaf;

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
            com.google.android.gms.common.data.zaa r0 = new com.google.android.gms.common.data.zaa
            r0.<init>()
            com.google.android.gms.common.data.BitmapTeleporter.CREATOR = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.data.BitmapTeleporter.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    BitmapTeleporter(int r2, android.os.ParcelFileDescriptor r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.zaa = r2
            r1.zab = r3
            r1.zac = r4
            r2 = 0
            r1.zad = r2
            r2 = 0
            r1.zae = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.data.BitmapTeleporter.<init>(int, android.os.ParcelFileDescriptor, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final void zaa(java.io.Closeable r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.close()     // Catch: java.io.IOException -> L9
            return
        L9:
            r2 = move-exception
            java.lang.String r0 = "BitmapTeleporter"
            java.lang.String r1 = "Could not close stream"
            android.util.Log.w(r0, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.data.BitmapTeleporter.zaa(java.io.Closeable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.graphics.Bitmap get() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5.zae
            if (r0 != 0) goto L57
            java.io.DataInputStream r0 = new java.io.DataInputStream
            android.os.ParcelFileDescriptor$AutoCloseInputStream r1 = new android.os.ParcelFileDescriptor$AutoCloseInputStream
            android.os.ParcelFileDescriptor r2 = r5.zab
            java.lang.Object r2 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r2)
            android.os.ParcelFileDescriptor r2 = (android.os.ParcelFileDescriptor) r2
            r1.<init>(r2)
            r0.<init>(r1)
            int r1 = r0.readInt()     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a
            int r2 = r0.readInt()     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a
            int r3 = r0.readInt()     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a
            java.lang.String r4 = r0.readUTF()     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.valueOf(r4)     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a
            r0.read(r1)     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a
            zaa(r0)
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r1)
            android.graphics.Bitmap r1 = android.graphics.Bitmap.createBitmap(r2, r3, r4)
            r1.copyPixelsFromBuffer(r0)
            r5.zad = r1
            r0 = 1
            r5.zae = r0
            goto L57
        L48:
            r1 = move-exception
            goto L53
        L4a:
            r1 = move-exception
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L48
            java.lang.String r3 = "Could not read from parcel file descriptor"
            r2.<init>(r3, r1)     // Catch: java.lang.Throwable -> L48
            throw r2     // Catch: java.lang.Throwable -> L48
        L53:
            zaa(r0)
            throw r1
        L57:
            android.graphics.Bitmap r0 = r5.zad
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.data.BitmapTeleporter.get():android.graphics.Bitmap");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void release() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.zae
            if (r0 != 0) goto L1d
            android.os.ParcelFileDescriptor r0 = r3.zab     // Catch: java.io.IOException -> L15
            java.lang.Object r0 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r0)     // Catch: java.io.IOException -> L15
            android.os.ParcelFileDescriptor r0 = (android.os.ParcelFileDescriptor) r0     // Catch: java.io.IOException -> L15
            r0.close()     // Catch: java.io.IOException -> L15
            return
        L15:
            r0 = move-exception
            java.lang.String r1 = "BitmapTeleporter"
            java.lang.String r2 = "Could not close PFD"
            android.util.Log.w(r1, r2, r0)
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.data.BitmapTeleporter.release():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTempDir(java.io.File r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto La
            r1.zaf = r2
            return
        La:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r0 = "Cannot set null temp directory"
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.data.BitmapTeleporter.setTempDir(java.io.File):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r7, int r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.ParcelFileDescriptor r0 = r6.zab
            if (r0 != 0) goto L97
            android.graphics.Bitmap r0 = r6.zad
            java.lang.Object r0 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r0)
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            int r1 = r0.getRowBytes()
            int r2 = r0.getHeight()
            int r1 = r1 * r2
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r1)
            r0.copyPixelsToBuffer(r1)
            byte[] r1 = r1.array()
            java.io.BufferedOutputStream r2 = new java.io.BufferedOutputStream
            java.io.File r3 = r6.zaf
            if (r3 == 0) goto L8f
            java.lang.String r4 = "teleporter"
            java.lang.String r5 = ".tmp"
            java.io.File r3 = java.io.File.createTempFile(r4, r5, r3)     // Catch: java.io.IOException -> L86
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.io.FileNotFoundException -> L7e
            r4.<init>(r3)     // Catch: java.io.FileNotFoundException -> L7e
            r5 = 268435456(0x10000000, float:2.524355E-29)
            android.os.ParcelFileDescriptor r5 = android.os.ParcelFileDescriptor.open(r3, r5)     // Catch: java.io.FileNotFoundException -> L7e
            r6.zab = r5     // Catch: java.io.FileNotFoundException -> L7e
            r3.delete()
            r2.<init>(r4)
            java.io.DataOutputStream r3 = new java.io.DataOutputStream
            r3.<init>(r2)
            int r2 = r1.length     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            r3.writeInt(r2)     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            int r2 = r0.getWidth()     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            r3.writeInt(r2)     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            int r2 = r0.getHeight()     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            r3.writeInt(r2)     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            android.graphics.Bitmap$Config r0 = r0.getConfig()     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            r3.writeUTF(r0)     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            r3.write(r1)     // Catch: java.lang.Throwable -> L6f java.io.IOException -> L71
            zaa(r3)
            goto L97
        L6f:
            r7 = move-exception
            goto L7a
        L71:
            r7 = move-exception
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = "Could not write into unlinked file"
            r8.<init>(r0, r7)     // Catch: java.lang.Throwable -> L6f
            throw r8     // Catch: java.lang.Throwable -> L6f
        L7a:
            zaa(r3)
            throw r7
        L7e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Temporary file is somehow already deleted"
            r7.<init>(r8)
            throw r7
        L86:
            r7 = move-exception
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "Could not create temporary file"
            r8.<init>(r0, r7)
            throw r8
        L8f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "setTempDir() must be called before writing this object to a parcel"
            r7.<init>(r8)
            throw r7
        L97:
            int r0 = com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.beginObjectHeader(r7)
            int r1 = r6.zaa
            r2 = 1
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeInt(r7, r2, r1)
            android.os.ParcelFileDescriptor r1 = r6.zab
            r8 = r8 | r2
            r2 = 0
            r3 = 2
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeParcelable(r7, r3, r1, r8, r2)
            r8 = 3
            int r1 = r6.zac
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.writeInt(r7, r8, r1)
            com.google.android.gms.common.internal.safeparcel.SafeParcelWriter.finishObjectHeader(r7, r0)
            r7 = 0
            r6.zab = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.data.BitmapTeleporter.writeToParcel(android.os.Parcel, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public BitmapTeleporter(android.graphics.Bitmap r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            r0 = 1
            r2.zaa = r0
            r1 = 0
            r2.zab = r1
            r1 = 0
            r2.zac = r1
            r2.zad = r3
            r2.zae = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.data.BitmapTeleporter.<init>(android.graphics.Bitmap):void");
    }
}
