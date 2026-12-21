package androidx.core.graphics.drawable;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public IconCompatParcelizer() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.drawable.IconCompatParcelizer.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.core.graphics.drawable.IconCompat read(androidx.versionedparcelable.VersionedParcel r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.graphics.drawable.IconCompat r0 = new androidx.core.graphics.drawable.IconCompat
            r0.<init>()
            int r1 = r0.mType
            r2 = 1
            int r1 = r3.readInt(r1, r2)
            r0.mType = r1
            byte[] r1 = r0.mData
            r2 = 2
            byte[] r1 = r3.readByteArray(r1, r2)
            r0.mData = r1
            android.os.Parcelable r1 = r0.mParcelable
            r2 = 3
            android.os.Parcelable r1 = r3.readParcelable(r1, r2)
            r0.mParcelable = r1
            int r1 = r0.mInt1
            r2 = 4
            int r1 = r3.readInt(r1, r2)
            r0.mInt1 = r1
            int r1 = r0.mInt2
            r2 = 5
            int r1 = r3.readInt(r1, r2)
            r0.mInt2 = r1
            android.content.res.ColorStateList r1 = r0.mTintList
            r2 = 6
            android.os.Parcelable r1 = r3.readParcelable(r1, r2)
            android.content.res.ColorStateList r1 = (android.content.res.ColorStateList) r1
            r0.mTintList = r1
            java.lang.String r1 = r0.mTintModeStr
            r2 = 7
            java.lang.String r1 = r3.readString(r1, r2)
            r0.mTintModeStr = r1
            java.lang.String r1 = r0.mString1
            r2 = 8
            java.lang.String r3 = r3.readString(r1, r2)
            r0.mString1 = r3
            r0.onPostParceling()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.drawable.IconCompatParcelizer.read(androidx.versionedparcelable.VersionedParcel):androidx.core.graphics.drawable.IconCompat");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void write(androidx.core.graphics.drawable.IconCompat r3, androidx.versionedparcelable.VersionedParcel r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r4.setSerializationFlags(r0, r0)
            boolean r1 = r4.isStream()
            r3.onPreParceling(r1)
            r1 = -1
            int r2 = r3.mType
            if (r1 == r2) goto L1a
            int r1 = r3.mType
            r4.writeInt(r1, r0)
        L1a:
            byte[] r0 = r3.mData
            if (r0 == 0) goto L24
            byte[] r0 = r3.mData
            r1 = 2
            r4.writeByteArray(r0, r1)
        L24:
            android.os.Parcelable r0 = r3.mParcelable
            if (r0 == 0) goto L2e
            android.os.Parcelable r0 = r3.mParcelable
            r1 = 3
            r4.writeParcelable(r0, r1)
        L2e:
            int r0 = r3.mInt1
            if (r0 == 0) goto L38
            int r0 = r3.mInt1
            r1 = 4
            r4.writeInt(r0, r1)
        L38:
            int r0 = r3.mInt2
            if (r0 == 0) goto L42
            int r0 = r3.mInt2
            r1 = 5
            r4.writeInt(r0, r1)
        L42:
            android.content.res.ColorStateList r0 = r3.mTintList
            if (r0 == 0) goto L4c
            android.content.res.ColorStateList r0 = r3.mTintList
            r1 = 6
            r4.writeParcelable(r0, r1)
        L4c:
            java.lang.String r0 = r3.mTintModeStr
            if (r0 == 0) goto L56
            java.lang.String r0 = r3.mTintModeStr
            r1 = 7
            r4.writeString(r0, r1)
        L56:
            java.lang.String r0 = r3.mString1
            if (r0 == 0) goto L61
            java.lang.String r3 = r3.mString1
            r0 = 8
            r4.writeString(r3, r0)
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.drawable.IconCompatParcelizer.write(androidx.core.graphics.drawable.IconCompat, androidx.versionedparcelable.VersionedParcel):void");
    }
}
