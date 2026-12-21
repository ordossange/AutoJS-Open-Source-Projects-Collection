package androidx.versionedparcelable;

import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
class VersionedParcelStream extends VersionedParcel {
    private static final int TYPE_BOOLEAN = 5;
    private static final int TYPE_BOOLEAN_ARRAY = 6;
    private static final int TYPE_DOUBLE = 7;
    private static final int TYPE_DOUBLE_ARRAY = 8;
    private static final int TYPE_FLOAT = 13;
    private static final int TYPE_FLOAT_ARRAY = 14;
    private static final int TYPE_INT = 9;
    private static final int TYPE_INT_ARRAY = 10;
    private static final int TYPE_LONG = 11;
    private static final int TYPE_LONG_ARRAY = 12;
    private static final int TYPE_NULL = 0;
    private static final int TYPE_STRING = 3;
    private static final int TYPE_STRING_ARRAY = 4;
    private static final int TYPE_SUB_BUNDLE = 1;
    private static final int TYPE_SUB_PERSISTABLE_BUNDLE = 2;
    private static final Charset UTF_16;
    int mCount;
    private DataInputStream mCurrentInput;
    private DataOutputStream mCurrentOutput;
    private FieldBuffer mFieldBuffer;
    private int mFieldId;
    int mFieldSize;
    private boolean mIgnoreParcelables;
    private final DataInputStream mMasterInput;
    private final DataOutputStream mMasterOutput;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean isStream() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.isStream():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    protected java.lang.CharSequence readCharSequence() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.readCharSequence():java.lang.CharSequence");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public <T extends android.os.Parcelable> T readParcelable() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.readParcelable():android.os.Parcelable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public android.os.IBinder readStrongBinder() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.readStrongBinder():android.os.IBinder");
    }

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
            java.lang.String r0 = "UTF-16"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            androidx.versionedparcelable.VersionedParcelStream.UTF_16 = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public VersionedParcelStream(java.io.InputStream r7, java.io.OutputStream r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.collection.ArrayMap r3 = new androidx.collection.ArrayMap
            r3.<init>()
            androidx.collection.ArrayMap r4 = new androidx.collection.ArrayMap
            r4.<init>()
            androidx.collection.ArrayMap r5 = new androidx.collection.ArrayMap
            r5.<init>()
            r0 = r6
            r1 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.<init>(java.io.InputStream, java.io.OutputStream):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private VersionedParcelStream(java.io.InputStream r2, java.io.OutputStream r3, androidx.collection.ArrayMap<java.lang.String, java.lang.reflect.Method> r4, androidx.collection.ArrayMap<java.lang.String, java.lang.reflect.Method> r5, androidx.collection.ArrayMap<java.lang.String, java.lang.Class> r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r4, r5, r6)
            r4 = 0
            r1.mCount = r4
            r4 = -1
            r1.mFieldId = r4
            r1.mFieldSize = r4
            r4 = 0
            if (r2 == 0) goto L1e
            java.io.DataInputStream r5 = new java.io.DataInputStream
            androidx.versionedparcelable.VersionedParcelStream$1 r6 = new androidx.versionedparcelable.VersionedParcelStream$1
            r6.<init>(r1, r2)
            r5.<init>(r6)
            goto L1f
        L1e:
            r5 = r4
        L1f:
            r1.mMasterInput = r5
            if (r3 == 0) goto L28
            java.io.DataOutputStream r4 = new java.io.DataOutputStream
            r4.<init>(r3)
        L28:
            r1.mMasterOutput = r4
            r1.mCurrentInput = r5
            r1.mCurrentOutput = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.<init>(java.io.InputStream, java.io.OutputStream, androidx.collection.ArrayMap, androidx.collection.ArrayMap, androidx.collection.ArrayMap):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public void setSerializationFlags(boolean r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto La
            r1.mIgnoreParcelables = r3
            return
        La:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r3 = "Serialization of this object is not allowed"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.setSerializationFlags(boolean, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public void closeField() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.versionedparcelable.VersionedParcelStream$FieldBuffer r0 = r2.mFieldBuffer
            if (r0 == 0) goto L21
            java.io.ByteArrayOutputStream r0 = r0.mOutput     // Catch: java.io.IOException -> L1a
            int r0 = r0.size()     // Catch: java.io.IOException -> L1a
            if (r0 == 0) goto L16
            androidx.versionedparcelable.VersionedParcelStream$FieldBuffer r0 = r2.mFieldBuffer     // Catch: java.io.IOException -> L1a
            r0.flushField()     // Catch: java.io.IOException -> L1a
        L16:
            r0 = 0
            r2.mFieldBuffer = r0
            goto L21
        L1a:
            r0 = move-exception
            androidx.versionedparcelable.VersionedParcel$ParcelException r1 = new androidx.versionedparcelable.VersionedParcel$ParcelException
            r1.<init>(r0)
            throw r1
        L21:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.closeField():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    protected androidx.versionedparcelable.VersionedParcel createSubParcel() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.versionedparcelable.VersionedParcelStream r6 = new androidx.versionedparcelable.VersionedParcelStream
            java.io.DataInputStream r1 = r7.mCurrentInput
            java.io.DataOutputStream r2 = r7.mCurrentOutput
            androidx.collection.ArrayMap<java.lang.String, java.lang.reflect.Method> r3 = r7.mReadCache
            androidx.collection.ArrayMap<java.lang.String, java.lang.reflect.Method> r4 = r7.mWriteCache
            androidx.collection.ArrayMap<java.lang.String, java.lang.Class> r5 = r7.mParcelizerCache
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.createSubParcel():androidx.versionedparcelable.VersionedParcel");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean readField(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r1 = r4.mFieldId     // Catch: java.io.IOException -> L48
            if (r1 != r5) goto Lc
            r5 = 1
            return r5
        Lc:
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: java.io.IOException -> L48
            java.lang.String r2 = java.lang.String.valueOf(r5)     // Catch: java.io.IOException -> L48
            int r1 = r1.compareTo(r2)     // Catch: java.io.IOException -> L48
            if (r1 <= 0) goto L1b
            return r0
        L1b:
            int r1 = r4.mCount     // Catch: java.io.IOException -> L48
            int r2 = r4.mFieldSize     // Catch: java.io.IOException -> L48
            if (r1 >= r2) goto L28
            java.io.DataInputStream r3 = r4.mMasterInput     // Catch: java.io.IOException -> L48
            int r2 = r2 - r1
            long r1 = (long) r2     // Catch: java.io.IOException -> L48
            r3.skip(r1)     // Catch: java.io.IOException -> L48
        L28:
            r1 = -1
            r4.mFieldSize = r1     // Catch: java.io.IOException -> L48
            java.io.DataInputStream r1 = r4.mMasterInput     // Catch: java.io.IOException -> L48
            int r1 = r1.readInt()     // Catch: java.io.IOException -> L48
            r4.mCount = r0     // Catch: java.io.IOException -> L48
            r2 = 65535(0xffff, float:9.1834E-41)
            r3 = r1 & r2
            if (r3 != r2) goto L40
            java.io.DataInputStream r3 = r4.mMasterInput     // Catch: java.io.IOException -> L48
            int r3 = r3.readInt()     // Catch: java.io.IOException -> L48
        L40:
            int r1 = r1 >> 16
            r1 = r1 & r2
            r4.mFieldId = r1     // Catch: java.io.IOException -> L48
            r4.mFieldSize = r3     // Catch: java.io.IOException -> L48
            goto L5
        L48:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.readField(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public void setOutputField(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.closeField()
            androidx.versionedparcelable.VersionedParcelStream$FieldBuffer r0 = new androidx.versionedparcelable.VersionedParcelStream$FieldBuffer
            java.io.DataOutputStream r1 = r2.mMasterOutput
            r0.<init>(r3, r1)
            r2.mFieldBuffer = r0
            java.io.DataOutputStream r3 = r0.mDataStream
            r2.mCurrentOutput = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.setOutputField(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeByteArray(byte[] r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L13
            java.io.DataOutputStream r0 = r2.mCurrentOutput     // Catch: java.io.IOException -> L1a
            int r1 = r3.length     // Catch: java.io.IOException -> L1a
            r0.writeInt(r1)     // Catch: java.io.IOException -> L1a
            java.io.DataOutputStream r0 = r2.mCurrentOutput     // Catch: java.io.IOException -> L1a
            r0.write(r3)     // Catch: java.io.IOException -> L1a
            goto L19
        L13:
            java.io.DataOutputStream r3 = r2.mCurrentOutput     // Catch: java.io.IOException -> L1a
            r0 = -1
            r3.writeInt(r0)     // Catch: java.io.IOException -> L1a
        L19:
            return
        L1a:
            r3 = move-exception
            androidx.versionedparcelable.VersionedParcel$ParcelException r0 = new androidx.versionedparcelable.VersionedParcel$ParcelException
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.writeByteArray(byte[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeByteArray(byte[] r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L12
            java.io.DataOutputStream r0 = r1.mCurrentOutput     // Catch: java.io.IOException -> L19
            r0.writeInt(r4)     // Catch: java.io.IOException -> L19
            java.io.DataOutputStream r0 = r1.mCurrentOutput     // Catch: java.io.IOException -> L19
            r0.write(r2, r3, r4)     // Catch: java.io.IOException -> L19
            goto L18
        L12:
            java.io.DataOutputStream r2 = r1.mCurrentOutput     // Catch: java.io.IOException -> L19
            r3 = -1
            r2.writeInt(r3)     // Catch: java.io.IOException -> L19
        L18:
            return
        L19:
            r2 = move-exception
            androidx.versionedparcelable.VersionedParcel$ParcelException r3 = new androidx.versionedparcelable.VersionedParcel$ParcelException
            r3.<init>(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.writeByteArray(byte[], int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    protected void writeCharSequence(java.lang.CharSequence r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r2 = r1.mIgnoreParcelables
            if (r2 == 0) goto La
            return
        La:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r0 = "CharSequence cannot be written to an OutputStream"
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.writeCharSequence(java.lang.CharSequence):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeInt(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.DataOutputStream r0 = r1.mCurrentOutput     // Catch: java.io.IOException -> Lb
            r0.writeInt(r2)     // Catch: java.io.IOException -> Lb
            return
        Lb:
            r2 = move-exception
            androidx.versionedparcelable.VersionedParcel$ParcelException r0 = new androidx.versionedparcelable.VersionedParcel$ParcelException
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.writeInt(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeLong(long r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.DataOutputStream r0 = r1.mCurrentOutput     // Catch: java.io.IOException -> Lb
            r0.writeLong(r2)     // Catch: java.io.IOException -> Lb
            return
        Lb:
            r2 = move-exception
            androidx.versionedparcelable.VersionedParcel$ParcelException r3 = new androidx.versionedparcelable.VersionedParcel$ParcelException
            r3.<init>(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.writeLong(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeFloat(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.DataOutputStream r0 = r1.mCurrentOutput     // Catch: java.io.IOException -> Lb
            r0.writeFloat(r2)     // Catch: java.io.IOException -> Lb
            return
        Lb:
            r2 = move-exception
            androidx.versionedparcelable.VersionedParcel$ParcelException r0 = new androidx.versionedparcelable.VersionedParcel$ParcelException
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.writeFloat(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeDouble(double r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.DataOutputStream r0 = r1.mCurrentOutput     // Catch: java.io.IOException -> Lb
            r0.writeDouble(r2)     // Catch: java.io.IOException -> Lb
            return
        Lb:
            r2 = move-exception
            androidx.versionedparcelable.VersionedParcel$ParcelException r3 = new androidx.versionedparcelable.VersionedParcel$ParcelException
            r3.<init>(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.writeDouble(double):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeString(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto L19
            java.nio.charset.Charset r0 = androidx.versionedparcelable.VersionedParcelStream.UTF_16     // Catch: java.io.IOException -> L20
            byte[] r3 = r3.getBytes(r0)     // Catch: java.io.IOException -> L20
            java.io.DataOutputStream r0 = r2.mCurrentOutput     // Catch: java.io.IOException -> L20
            int r1 = r3.length     // Catch: java.io.IOException -> L20
            r0.writeInt(r1)     // Catch: java.io.IOException -> L20
            java.io.DataOutputStream r0 = r2.mCurrentOutput     // Catch: java.io.IOException -> L20
            r0.write(r3)     // Catch: java.io.IOException -> L20
            goto L1f
        L19:
            java.io.DataOutputStream r3 = r2.mCurrentOutput     // Catch: java.io.IOException -> L20
            r0 = -1
            r3.writeInt(r0)     // Catch: java.io.IOException -> L20
        L1f:
            return
        L20:
            r3 = move-exception
            androidx.versionedparcelable.VersionedParcel$ParcelException r0 = new androidx.versionedparcelable.VersionedParcel$ParcelException
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.writeString(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeBoolean(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.DataOutputStream r0 = r1.mCurrentOutput     // Catch: java.io.IOException -> Lb
            r0.writeBoolean(r2)     // Catch: java.io.IOException -> Lb
            return
        Lb:
            r2 = move-exception
            androidx.versionedparcelable.VersionedParcel$ParcelException r0 = new androidx.versionedparcelable.VersionedParcel$ParcelException
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.writeBoolean(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeStrongBinder(android.os.IBinder r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r2 = r1.mIgnoreParcelables
            if (r2 == 0) goto La
            return
        La:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r0 = "Binders cannot be written to an OutputStream"
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.writeStrongBinder(android.os.IBinder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeParcelable(android.os.Parcelable r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r2 = r1.mIgnoreParcelables
            if (r2 == 0) goto La
            return
        La:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r0 = "Parcelables cannot be written to an OutputStream"
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.writeParcelable(android.os.Parcelable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeStrongInterface(android.os.IInterface r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r2 = r1.mIgnoreParcelables
            if (r2 == 0) goto La
            return
        La:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r0 = "Binders cannot be written to an OutputStream"
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.writeStrongInterface(android.os.IInterface):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public int readInt() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.DataInputStream r0 = r2.mCurrentInput     // Catch: java.io.IOException -> Lc
            int r0 = r0.readInt()     // Catch: java.io.IOException -> Lc
            return r0
        Lc:
            r0 = move-exception
            androidx.versionedparcelable.VersionedParcel$ParcelException r1 = new androidx.versionedparcelable.VersionedParcel$ParcelException
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.readInt():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public long readLong() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.DataInputStream r0 = r2.mCurrentInput     // Catch: java.io.IOException -> Lc
            long r0 = r0.readLong()     // Catch: java.io.IOException -> Lc
            return r0
        Lc:
            r0 = move-exception
            androidx.versionedparcelable.VersionedParcel$ParcelException r1 = new androidx.versionedparcelable.VersionedParcel$ParcelException
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.readLong():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public float readFloat() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.DataInputStream r0 = r2.mCurrentInput     // Catch: java.io.IOException -> Lc
            float r0 = r0.readFloat()     // Catch: java.io.IOException -> Lc
            return r0
        Lc:
            r0 = move-exception
            androidx.versionedparcelable.VersionedParcel$ParcelException r1 = new androidx.versionedparcelable.VersionedParcel$ParcelException
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.readFloat():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public double readDouble() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.DataInputStream r0 = r2.mCurrentInput     // Catch: java.io.IOException -> Lc
            double r0 = r0.readDouble()     // Catch: java.io.IOException -> Lc
            return r0
        Lc:
            r0 = move-exception
            androidx.versionedparcelable.VersionedParcel$ParcelException r1 = new androidx.versionedparcelable.VersionedParcel$ParcelException
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.readDouble():double");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public java.lang.String readString() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.DataInputStream r0 = r3.mCurrentInput     // Catch: java.io.IOException -> L1e
            int r0 = r0.readInt()     // Catch: java.io.IOException -> L1e
            if (r0 <= 0) goto L1c
            byte[] r0 = new byte[r0]     // Catch: java.io.IOException -> L1e
            java.io.DataInputStream r1 = r3.mCurrentInput     // Catch: java.io.IOException -> L1e
            r1.readFully(r0)     // Catch: java.io.IOException -> L1e
            java.lang.String r1 = new java.lang.String     // Catch: java.io.IOException -> L1e
            java.nio.charset.Charset r2 = androidx.versionedparcelable.VersionedParcelStream.UTF_16     // Catch: java.io.IOException -> L1e
            r1.<init>(r0, r2)     // Catch: java.io.IOException -> L1e
            return r1
        L1c:
            r0 = 0
            return r0
        L1e:
            r0 = move-exception
            androidx.versionedparcelable.VersionedParcel$ParcelException r1 = new androidx.versionedparcelable.VersionedParcel$ParcelException
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.readString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public byte[] readByteArray() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.DataInputStream r0 = r2.mCurrentInput     // Catch: java.io.IOException -> L17
            int r0 = r0.readInt()     // Catch: java.io.IOException -> L17
            if (r0 <= 0) goto L15
            byte[] r0 = new byte[r0]     // Catch: java.io.IOException -> L17
            java.io.DataInputStream r1 = r2.mCurrentInput     // Catch: java.io.IOException -> L17
            r1.readFully(r0)     // Catch: java.io.IOException -> L17
            return r0
        L15:
            r0 = 0
            return r0
        L17:
            r0 = move-exception
            androidx.versionedparcelable.VersionedParcel$ParcelException r1 = new androidx.versionedparcelable.VersionedParcel$ParcelException
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.readByteArray():byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean readBoolean() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.DataInputStream r0 = r2.mCurrentInput     // Catch: java.io.IOException -> Lc
            boolean r0 = r0.readBoolean()     // Catch: java.io.IOException -> Lc
            return r0
        Lc:
            r0 = move-exception
            androidx.versionedparcelable.VersionedParcel$ParcelException r1 = new androidx.versionedparcelable.VersionedParcel$ParcelException
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.readBoolean():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeBundle(android.os.Bundle r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 == 0) goto L2f
            java.util.Set r0 = r4.keySet()     // Catch: java.io.IOException -> L36
            java.io.DataOutputStream r1 = r3.mCurrentOutput     // Catch: java.io.IOException -> L36
            int r2 = r0.size()     // Catch: java.io.IOException -> L36
            r1.writeInt(r2)     // Catch: java.io.IOException -> L36
            java.util.Iterator r0 = r0.iterator()     // Catch: java.io.IOException -> L36
        L18:
            boolean r1 = r0.hasNext()     // Catch: java.io.IOException -> L36
            if (r1 == 0) goto L35
            java.lang.Object r1 = r0.next()     // Catch: java.io.IOException -> L36
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.io.IOException -> L36
            r3.writeString(r1)     // Catch: java.io.IOException -> L36
            java.lang.Object r1 = r4.get(r1)     // Catch: java.io.IOException -> L36
            r3.writeObject(r1)     // Catch: java.io.IOException -> L36
            goto L18
        L2f:
            java.io.DataOutputStream r4 = r3.mCurrentOutput     // Catch: java.io.IOException -> L36
            r0 = -1
            r4.writeInt(r0)     // Catch: java.io.IOException -> L36
        L35:
            return
        L36:
            r4 = move-exception
            androidx.versionedparcelable.VersionedParcel$ParcelException r0 = new androidx.versionedparcelable.VersionedParcel$ParcelException
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.writeBundle(android.os.Bundle):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.versionedparcelable.VersionedParcel
    public android.os.Bundle readBundle() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.readInt()
            if (r0 >= 0) goto Ld
            r0 = 0
            return r0
        Ld:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            r2 = 0
        L13:
            if (r2 >= r0) goto L23
            java.lang.String r3 = r5.readString()
            int r4 = r5.readInt()
            r5.readObject(r4, r3, r1)
            int r2 = r2 + 1
            goto L13
        L23:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.readBundle():android.os.Bundle");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void writeObject(java.lang.Object r4) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.writeObject(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void readObject(int r3, java.lang.String r4, android.os.Bundle r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            switch(r3) {
                case 0: goto L94;
                case 1: goto L8c;
                case 2: goto L84;
                case 3: goto L7c;
                case 4: goto L6f;
                case 5: goto L67;
                case 6: goto L5f;
                case 7: goto L57;
                case 8: goto L4f;
                case 9: goto L47;
                case 10: goto L3f;
                case 11: goto L37;
                case 12: goto L2f;
                case 13: goto L26;
                case 14: goto L1d;
                default: goto L8;
            }
        L8:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Unknown type "
            r5.<init>(r0)
            java.lang.StringBuilder r3 = r5.append(r3)
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        L1d:
            float[] r3 = r2.readFloatArray()
            r5.putFloatArray(r4, r3)
            goto L98
        L26:
            float r3 = r2.readFloat()
            r5.putFloat(r4, r3)
            goto L98
        L2f:
            long[] r3 = r2.readLongArray()
            r5.putLongArray(r4, r3)
            goto L98
        L37:
            long r0 = r2.readLong()
            r5.putLong(r4, r0)
            goto L98
        L3f:
            int[] r3 = r2.readIntArray()
            r5.putIntArray(r4, r3)
            goto L98
        L47:
            int r3 = r2.readInt()
            r5.putInt(r4, r3)
            goto L98
        L4f:
            double[] r3 = r2.readDoubleArray()
            r5.putDoubleArray(r4, r3)
            goto L98
        L57:
            double r0 = r2.readDouble()
            r5.putDouble(r4, r0)
            goto L98
        L5f:
            boolean[] r3 = r2.readBooleanArray()
            r5.putBooleanArray(r4, r3)
            goto L98
        L67:
            boolean r3 = r2.readBoolean()
            r5.putBoolean(r4, r3)
            goto L98
        L6f:
            r3 = 0
            java.lang.String[] r3 = new java.lang.String[r3]
            java.lang.Object[] r3 = r2.readArray(r3)
            java.lang.String[] r3 = (java.lang.String[]) r3
            r5.putStringArray(r4, r3)
            goto L98
        L7c:
            java.lang.String r3 = r2.readString()
            r5.putString(r4, r3)
            goto L98
        L84:
            android.os.Bundle r3 = r2.readBundle()
            r5.putBundle(r4, r3)
            goto L98
        L8c:
            android.os.Bundle r3 = r2.readBundle()
            r5.putBundle(r4, r3)
            goto L98
        L94:
            r3 = 0
            r5.putParcelable(r4, r3)
        L98:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.readObject(int, java.lang.String, android.os.Bundle):void");
    }

    private static class FieldBuffer {
        final DataOutputStream mDataStream;
        private final int mFieldId;
        final ByteArrayOutputStream mOutput;
        private final DataOutputStream mTarget;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        FieldBuffer(int r3, java.io.DataOutputStream r4) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.<init>()
                java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
                r0.<init>()
                r2.mOutput = r0
                java.io.DataOutputStream r1 = new java.io.DataOutputStream
                r1.<init>(r0)
                r2.mDataStream = r1
                r2.mFieldId = r3
                r2.mTarget = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.FieldBuffer.<init>(int, java.io.DataOutputStream):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void flushField() throws java.io.IOException {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.io.DataOutputStream r0 = r4.mDataStream
                r0.flush()
                java.io.ByteArrayOutputStream r0 = r4.mOutput
                int r0 = r0.size()
                int r1 = r4.mFieldId
                int r1 = r1 << 16
                r2 = 65535(0xffff, float:9.1834E-41)
                if (r0 < r2) goto L1b
                r3 = r2
                goto L1c
            L1b:
                r3 = r0
            L1c:
                r1 = r1 | r3
                java.io.DataOutputStream r3 = r4.mTarget
                r3.writeInt(r1)
                if (r0 < r2) goto L29
                java.io.DataOutputStream r1 = r4.mTarget
                r1.writeInt(r0)
            L29:
                java.io.ByteArrayOutputStream r0 = r4.mOutput
                java.io.DataOutputStream r1 = r4.mTarget
                r0.writeTo(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.FieldBuffer.flushField():void");
        }
    }
}
