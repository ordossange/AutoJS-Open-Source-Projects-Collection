package androidx.profileinstaller;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
final class FileSectionType {
    private static final /* synthetic */ FileSectionType[] $VALUES;
    public static final FileSectionType AGGREGATION_COUNT;
    public static final FileSectionType CLASSES;
    public static final FileSectionType DEX_FILES;
    public static final FileSectionType EXTRA_DESCRIPTORS;
    public static final FileSectionType METHODS;
    private final long mValue;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static /* synthetic */ androidx.profileinstaller.FileSectionType[] $values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.profileinstaller.FileSectionType r0 = androidx.profileinstaller.FileSectionType.DEX_FILES
            androidx.profileinstaller.FileSectionType r1 = androidx.profileinstaller.FileSectionType.EXTRA_DESCRIPTORS
            androidx.profileinstaller.FileSectionType r2 = androidx.profileinstaller.FileSectionType.CLASSES
            androidx.profileinstaller.FileSectionType r3 = androidx.profileinstaller.FileSectionType.METHODS
            androidx.profileinstaller.FileSectionType r4 = androidx.profileinstaller.FileSectionType.AGGREGATION_COUNT
            androidx.profileinstaller.FileSectionType[] r0 = new androidx.profileinstaller.FileSectionType[]{r0, r1, r2, r3, r4}
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.FileSectionType.$values():androidx.profileinstaller.FileSectionType[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.profileinstaller.FileSectionType valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<androidx.profileinstaller.FileSectionType> r0 = androidx.profileinstaller.FileSectionType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.profileinstaller.FileSectionType r1 = (androidx.profileinstaller.FileSectionType) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.FileSectionType.valueOf(java.lang.String):androidx.profileinstaller.FileSectionType");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.profileinstaller.FileSectionType[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.profileinstaller.FileSectionType[] r0 = androidx.profileinstaller.FileSectionType.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.profileinstaller.FileSectionType[] r0 = (androidx.profileinstaller.FileSectionType[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.FileSectionType.values():androidx.profileinstaller.FileSectionType[]");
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
            androidx.profileinstaller.FileSectionType r0 = new androidx.profileinstaller.FileSectionType
            r1 = 0
            r2 = 0
            java.lang.String r4 = "DEX_FILES"
            r0.<init>(r4, r1, r2)
            androidx.profileinstaller.FileSectionType.DEX_FILES = r0
            androidx.profileinstaller.FileSectionType r0 = new androidx.profileinstaller.FileSectionType
            r1 = 1
            r2 = 1
            java.lang.String r4 = "EXTRA_DESCRIPTORS"
            r0.<init>(r4, r1, r2)
            androidx.profileinstaller.FileSectionType.EXTRA_DESCRIPTORS = r0
            androidx.profileinstaller.FileSectionType r0 = new androidx.profileinstaller.FileSectionType
            r1 = 2
            r2 = 2
            java.lang.String r4 = "CLASSES"
            r0.<init>(r4, r1, r2)
            androidx.profileinstaller.FileSectionType.CLASSES = r0
            androidx.profileinstaller.FileSectionType r0 = new androidx.profileinstaller.FileSectionType
            r1 = 3
            r2 = 3
            java.lang.String r4 = "METHODS"
            r0.<init>(r4, r1, r2)
            androidx.profileinstaller.FileSectionType.METHODS = r0
            androidx.profileinstaller.FileSectionType r0 = new androidx.profileinstaller.FileSectionType
            r1 = 4
            r2 = 4
            java.lang.String r4 = "AGGREGATION_COUNT"
            r0.<init>(r4, r1, r2)
            androidx.profileinstaller.FileSectionType.AGGREGATION_COUNT = r0
            androidx.profileinstaller.FileSectionType[] r0 = $values()
            androidx.profileinstaller.FileSectionType.$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.FileSectionType.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private FileSectionType(java.lang.String r2, int r3, long r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            r1.mValue = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.FileSectionType.<init>(java.lang.String, int, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public long getValue() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r2.mValue
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.FileSectionType.getValue():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static androidx.profileinstaller.FileSectionType fromValue(long r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.profileinstaller.FileSectionType[] r0 = values()
            r1 = 0
        La:
            int r2 = r0.length
            if (r1 >= r2) goto L1d
            r2 = r0[r1]
            long r2 = r2.getValue()
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L1a
            r4 = r0[r1]
            return r4
        L1a:
            int r1 = r1 + 1
            goto La
        L1d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unsupported FileSection Type "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.FileSectionType.fromValue(long):androidx.profileinstaller.FileSectionType");
    }
}
