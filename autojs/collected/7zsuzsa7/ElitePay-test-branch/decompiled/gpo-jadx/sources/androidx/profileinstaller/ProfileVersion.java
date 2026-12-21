package androidx.profileinstaller;

/* JADX INFO: loaded from: classes.dex */
public class ProfileVersion {
    public static final int MAX_SUPPORTED_SDK = 34;
    static final byte[] METADATA_V001_N;
    static final byte[] METADATA_V002;
    public static final int MIN_SUPPORTED_SDK = 24;
    static final byte[] V001_N;
    static final byte[] V005_O;
    static final byte[] V009_O_MR1;
    static final byte[] V010_P;
    static final byte[] V015_S;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private ProfileVersion() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.ProfileVersion.<init>():void");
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
            r0 = 4
            byte[] r1 = new byte[r0]
            r1 = {x0038: FILL_ARRAY_DATA , data: [48, 49, 53, 0} // fill-array
            androidx.profileinstaller.ProfileVersion.V015_S = r1
            byte[] r1 = new byte[r0]
            r1 = {x003e: FILL_ARRAY_DATA , data: [48, 49, 48, 0} // fill-array
            androidx.profileinstaller.ProfileVersion.V010_P = r1
            byte[] r1 = new byte[r0]
            r1 = {x0044: FILL_ARRAY_DATA , data: [48, 48, 57, 0} // fill-array
            androidx.profileinstaller.ProfileVersion.V009_O_MR1 = r1
            byte[] r1 = new byte[r0]
            r1 = {x004a: FILL_ARRAY_DATA , data: [48, 48, 53, 0} // fill-array
            androidx.profileinstaller.ProfileVersion.V005_O = r1
            byte[] r1 = new byte[r0]
            r1 = {x0050: FILL_ARRAY_DATA , data: [48, 48, 49, 0} // fill-array
            androidx.profileinstaller.ProfileVersion.V001_N = r1
            byte[] r1 = new byte[r0]
            r1 = {x0056: FILL_ARRAY_DATA , data: [48, 48, 49, 0} // fill-array
            androidx.profileinstaller.ProfileVersion.METADATA_V001_N = r1
            byte[] r0 = new byte[r0]
            r0 = {x005c: FILL_ARRAY_DATA , data: [48, 48, 50, 0} // fill-array
            androidx.profileinstaller.ProfileVersion.METADATA_V002 = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.ProfileVersion.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.lang.String dexKeySeparator(byte[] r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            byte[] r0 = androidx.profileinstaller.ProfileVersion.V001_N
            boolean r0 = java.util.Arrays.equals(r2, r0)
            java.lang.String r1 = ":"
            if (r0 == 0) goto L10
            return r1
        L10:
            byte[] r0 = androidx.profileinstaller.ProfileVersion.V005_O
            boolean r2 = java.util.Arrays.equals(r2, r0)
            if (r2 == 0) goto L19
            return r1
        L19:
            java.lang.String r2 = "!"
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.ProfileVersion.dexKeySeparator(byte[]):java.lang.String");
    }
}
