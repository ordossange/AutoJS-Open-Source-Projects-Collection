package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.emoji2.text.flatbuffer.MetadataList;

/* JADX INFO: loaded from: classes.dex */
public final class MetadataRepo {
    private static final int DEFAULT_ROOT_SIZE = 1024;
    private static final String S_TRACE_CREATE_REPO = "EmojiCompat.MetadataRepo.create";
    private final char[] mEmojiCharArray;
    private final MetadataList mMetadataList;
    private final Node mRootNode;
    private final Typeface mTypeface;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private MetadataRepo(android.graphics.Typeface r2, androidx.emoji2.text.flatbuffer.MetadataList r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.mTypeface = r2
            r1.mMetadataList = r3
            androidx.emoji2.text.MetadataRepo$Node r2 = new androidx.emoji2.text.MetadataRepo$Node
            r0 = 1024(0x400, float:1.435E-42)
            r2.<init>(r0)
            r1.mRootNode = r2
            int r2 = r3.listLength()
            int r2 = r2 * 2
            char[] r2 = new char[r2]
            r1.mEmojiCharArray = r2
            r1.constructIndex(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataRepo.<init>(android.graphics.Typeface, androidx.emoji2.text.flatbuffer.MetadataList):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.emoji2.text.MetadataRepo create(android.graphics.Typeface r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "EmojiCompat.MetadataRepo.create"
            androidx.core.os.TraceCompat.beginSection(r0)     // Catch: java.lang.Throwable -> L18
            androidx.emoji2.text.MetadataRepo r0 = new androidx.emoji2.text.MetadataRepo     // Catch: java.lang.Throwable -> L18
            androidx.emoji2.text.flatbuffer.MetadataList r1 = new androidx.emoji2.text.flatbuffer.MetadataList     // Catch: java.lang.Throwable -> L18
            r1.<init>()     // Catch: java.lang.Throwable -> L18
            r0.<init>(r2, r1)     // Catch: java.lang.Throwable -> L18
            androidx.core.os.TraceCompat.endSection()
            return r0
        L18:
            r2 = move-exception
            androidx.core.os.TraceCompat.endSection()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataRepo.create(android.graphics.Typeface):androidx.emoji2.text.MetadataRepo");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.emoji2.text.MetadataRepo create(android.graphics.Typeface r1, java.io.InputStream r2) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "EmojiCompat.MetadataRepo.create"
            androidx.core.os.TraceCompat.beginSection(r0)     // Catch: java.lang.Throwable -> L17
            androidx.emoji2.text.MetadataRepo r0 = new androidx.emoji2.text.MetadataRepo     // Catch: java.lang.Throwable -> L17
            androidx.emoji2.text.flatbuffer.MetadataList r2 = androidx.emoji2.text.MetadataListReader.read(r2)     // Catch: java.lang.Throwable -> L17
            r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> L17
            androidx.core.os.TraceCompat.endSection()
            return r0
        L17:
            r1 = move-exception
            androidx.core.os.TraceCompat.endSection()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataRepo.create(android.graphics.Typeface, java.io.InputStream):androidx.emoji2.text.MetadataRepo");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.emoji2.text.MetadataRepo create(android.graphics.Typeface r1, java.nio.ByteBuffer r2) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "EmojiCompat.MetadataRepo.create"
            androidx.core.os.TraceCompat.beginSection(r0)     // Catch: java.lang.Throwable -> L17
            androidx.emoji2.text.MetadataRepo r0 = new androidx.emoji2.text.MetadataRepo     // Catch: java.lang.Throwable -> L17
            androidx.emoji2.text.flatbuffer.MetadataList r2 = androidx.emoji2.text.MetadataListReader.read(r2)     // Catch: java.lang.Throwable -> L17
            r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> L17
            androidx.core.os.TraceCompat.endSection()
            return r0
        L17:
            r1 = move-exception
            androidx.core.os.TraceCompat.endSection()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataRepo.create(android.graphics.Typeface, java.nio.ByteBuffer):androidx.emoji2.text.MetadataRepo");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.emoji2.text.MetadataRepo create(android.content.res.AssetManager r2, java.lang.String r3) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "EmojiCompat.MetadataRepo.create"
            androidx.core.os.TraceCompat.beginSection(r0)     // Catch: java.lang.Throwable -> L1b
            android.graphics.Typeface r0 = android.graphics.Typeface.createFromAsset(r2, r3)     // Catch: java.lang.Throwable -> L1b
            androidx.emoji2.text.MetadataRepo r1 = new androidx.emoji2.text.MetadataRepo     // Catch: java.lang.Throwable -> L1b
            androidx.emoji2.text.flatbuffer.MetadataList r2 = androidx.emoji2.text.MetadataListReader.read(r2, r3)     // Catch: java.lang.Throwable -> L1b
            r1.<init>(r0, r2)     // Catch: java.lang.Throwable -> L1b
            androidx.core.os.TraceCompat.endSection()
            return r1
        L1b:
            r2 = move-exception
            androidx.core.os.TraceCompat.endSection()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataRepo.create(android.content.res.AssetManager, java.lang.String):androidx.emoji2.text.MetadataRepo");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void constructIndex(androidx.emoji2.text.flatbuffer.MetadataList r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r6 = r6.listLength()
            r0 = 0
        La:
            if (r0 >= r6) goto L22
            androidx.emoji2.text.EmojiMetadata r1 = new androidx.emoji2.text.EmojiMetadata
            r1.<init>(r5, r0)
            int r2 = r1.getId()
            char[] r3 = r5.mEmojiCharArray
            int r4 = r0 * 2
            java.lang.Character.toChars(r2, r3, r4)
            r5.put(r1)
            int r0 = r0 + 1
            goto La
        L22:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataRepo.constructIndex(androidx.emoji2.text.flatbuffer.MetadataList):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    android.graphics.Typeface getTypeface() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Typeface r0 = r1.mTypeface
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataRepo.getTypeface():android.graphics.Typeface");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int getMetadataVersion() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.emoji2.text.flatbuffer.MetadataList r0 = r1.mMetadataList
            int r0 = r0.version()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataRepo.getMetadataVersion():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    androidx.emoji2.text.MetadataRepo.Node getRootNode() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.emoji2.text.MetadataRepo$Node r0 = r1.mRootNode
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataRepo.getRootNode():androidx.emoji2.text.MetadataRepo$Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public char[] getEmojiCharArray() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            char[] r0 = r1.mEmojiCharArray
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataRepo.getEmojiCharArray():char[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.emoji2.text.flatbuffer.MetadataList getMetadataList() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.emoji2.text.flatbuffer.MetadataList r0 = r1.mMetadataList
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataRepo.getMetadataList():androidx.emoji2.text.flatbuffer.MetadataList");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void put(androidx.emoji2.text.EmojiMetadata r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "emoji metadata cannot be null"
            androidx.core.util.Preconditions.checkNotNull(r5, r0)
            int r0 = r5.getCodepointsLength()
            r1 = 1
            r2 = 0
            if (r0 <= 0) goto L14
            r0 = r1
            goto L15
        L14:
            r0 = r2
        L15:
            java.lang.String r3 = "invalid metadata codepoint length"
            androidx.core.util.Preconditions.checkArgument(r0, r3)
            androidx.emoji2.text.MetadataRepo$Node r0 = r4.mRootNode
            int r3 = r5.getCodepointsLength()
            int r3 = r3 - r1
            r0.put(r5, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataRepo.put(androidx.emoji2.text.EmojiMetadata):void");
    }

    static class Node {
        private final SparseArray<Node> mChildren;
        private EmojiMetadata mData;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Node() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                r1.<init>(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataRepo.Node.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Node(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                android.util.SparseArray r0 = new android.util.SparseArray
                r0.<init>(r2)
                r1.mChildren = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataRepo.Node.<init>(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        androidx.emoji2.text.MetadataRepo.Node get(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.util.SparseArray<androidx.emoji2.text.MetadataRepo$Node> r0 = r1.mChildren
                if (r0 != 0) goto Lb
                r2 = 0
                goto L11
            Lb:
                java.lang.Object r2 = r0.get(r2)
                androidx.emoji2.text.MetadataRepo$Node r2 = (androidx.emoji2.text.MetadataRepo.Node) r2
            L11:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataRepo.Node.get(int):androidx.emoji2.text.MetadataRepo$Node");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        final androidx.emoji2.text.EmojiMetadata getData() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.emoji2.text.EmojiMetadata r0 = r1.mData
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataRepo.Node.getData():androidx.emoji2.text.EmojiMetadata");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void put(androidx.emoji2.text.EmojiMetadata r4, int r5, int r6) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r4.getCodepointAt(r5)
                androidx.emoji2.text.MetadataRepo$Node r0 = r3.get(r0)
                if (r0 != 0) goto L1d
                androidx.emoji2.text.MetadataRepo$Node r0 = new androidx.emoji2.text.MetadataRepo$Node
                r0.<init>()
                android.util.SparseArray<androidx.emoji2.text.MetadataRepo$Node> r1 = r3.mChildren
                int r2 = r4.getCodepointAt(r5)
                r1.put(r2, r0)
            L1d:
                if (r6 <= r5) goto L25
                int r5 = r5 + 1
                r0.put(r4, r5, r6)
                goto L27
            L25:
                r0.mData = r4
            L27:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.MetadataRepo.Node.put(androidx.emoji2.text.EmojiMetadata, int, int):void");
        }
    }
}
