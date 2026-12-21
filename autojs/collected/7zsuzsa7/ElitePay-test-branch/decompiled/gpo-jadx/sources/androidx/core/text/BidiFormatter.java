package androidx.core.text;

/* JADX INFO: loaded from: classes.dex */
public final class BidiFormatter {
    private static final int DEFAULT_FLAGS = 2;
    static final BidiFormatter DEFAULT_LTR_INSTANCE;
    static final BidiFormatter DEFAULT_RTL_INSTANCE;
    static final TextDirectionHeuristicCompat DEFAULT_TEXT_DIRECTION_HEURISTIC;
    private static final int DIR_LTR = -1;
    private static final int DIR_RTL = 1;
    private static final int DIR_UNKNOWN = 0;
    private static final String EMPTY_STRING = "";
    private static final int FLAG_STEREO_RESET = 2;
    private static final char LRE = 8234;
    private static final char LRM = 8206;
    private static final String LRM_STRING;
    private static final char PDF = 8236;
    private static final char RLE = 8235;
    private static final char RLM = 8207;
    private static final String RLM_STRING;
    private final TextDirectionHeuristicCompat mDefaultTextDirectionHeuristicCompat;
    private final int mFlags;
    private final boolean mIsRtlContext;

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
            androidx.core.text.TextDirectionHeuristicCompat r0 = androidx.core.text.TextDirectionHeuristicsCompat.FIRSTSTRONG_LTR
            androidx.core.text.BidiFormatter.DEFAULT_TEXT_DIRECTION_HEURISTIC = r0
            r1 = 8206(0x200e, float:1.1499E-41)
            java.lang.String r1 = java.lang.Character.toString(r1)
            androidx.core.text.BidiFormatter.LRM_STRING = r1
            r1 = 8207(0x200f, float:1.15E-41)
            java.lang.String r1 = java.lang.Character.toString(r1)
            androidx.core.text.BidiFormatter.RLM_STRING = r1
            androidx.core.text.BidiFormatter r1 = new androidx.core.text.BidiFormatter
            r2 = 0
            r3 = 2
            r1.<init>(r2, r3, r0)
            androidx.core.text.BidiFormatter.DEFAULT_LTR_INSTANCE = r1
            androidx.core.text.BidiFormatter r1 = new androidx.core.text.BidiFormatter
            r2 = 1
            r1.<init>(r2, r3, r0)
            androidx.core.text.BidiFormatter.DEFAULT_RTL_INSTANCE = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.<clinit>():void");
    }

    public static final class Builder {
        private int mFlags;
        private boolean mIsRtlContext;
        private TextDirectionHeuristicCompat mTextDirectionHeuristicCompat;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Builder() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                java.util.Locale r0 = java.util.Locale.getDefault()
                boolean r0 = androidx.core.text.BidiFormatter.isRtlLocale(r0)
                r1.initialize(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.Builder.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Builder(boolean r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.initialize(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.Builder.<init>(boolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Builder(java.util.Locale r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                boolean r2 = androidx.core.text.BidiFormatter.isRtlLocale(r2)
                r1.initialize(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.Builder.<init>(java.util.Locale):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void initialize(boolean r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.mIsRtlContext = r2
                androidx.core.text.TextDirectionHeuristicCompat r2 = androidx.core.text.BidiFormatter.DEFAULT_TEXT_DIRECTION_HEURISTIC
                r1.mTextDirectionHeuristicCompat = r2
                r2 = 2
                r1.mFlags = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.Builder.initialize(boolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.core.text.BidiFormatter.Builder stereoReset(boolean r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r2 == 0) goto Le
                int r2 = r1.mFlags
                r2 = r2 | 2
                r1.mFlags = r2
                goto L14
            Le:
                int r2 = r1.mFlags
                r2 = r2 & (-3)
                r1.mFlags = r2
            L14:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.Builder.stereoReset(boolean):androidx.core.text.BidiFormatter$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.core.text.BidiFormatter.Builder setTextDirectionHeuristic(androidx.core.text.TextDirectionHeuristicCompat r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.mTextDirectionHeuristicCompat = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.Builder.setTextDirectionHeuristic(androidx.core.text.TextDirectionHeuristicCompat):androidx.core.text.BidiFormatter$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static androidx.core.text.BidiFormatter getDefaultInstanceFromContext(boolean r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r1 == 0) goto La
                androidx.core.text.BidiFormatter r1 = androidx.core.text.BidiFormatter.DEFAULT_RTL_INSTANCE
                goto Lc
            La:
                androidx.core.text.BidiFormatter r1 = androidx.core.text.BidiFormatter.DEFAULT_LTR_INSTANCE
            Lc:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.Builder.getDefaultInstanceFromContext(boolean):androidx.core.text.BidiFormatter");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.core.text.BidiFormatter build() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r4.mFlags
                r1 = 2
                if (r0 != r1) goto L17
                androidx.core.text.TextDirectionHeuristicCompat r0 = r4.mTextDirectionHeuristicCompat
                androidx.core.text.TextDirectionHeuristicCompat r1 = androidx.core.text.BidiFormatter.DEFAULT_TEXT_DIRECTION_HEURISTIC
                if (r0 != r1) goto L17
                boolean r0 = r4.mIsRtlContext
                androidx.core.text.BidiFormatter r0 = getDefaultInstanceFromContext(r0)
                return r0
            L17:
                androidx.core.text.BidiFormatter r0 = new androidx.core.text.BidiFormatter
                boolean r1 = r4.mIsRtlContext
                int r2 = r4.mFlags
                androidx.core.text.TextDirectionHeuristicCompat r3 = r4.mTextDirectionHeuristicCompat
                r0.<init>(r1, r2, r3)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.Builder.build():androidx.core.text.BidiFormatter");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.core.text.BidiFormatter getInstance() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.text.BidiFormatter$Builder r0 = new androidx.core.text.BidiFormatter$Builder
            r0.<init>()
            androidx.core.text.BidiFormatter r0 = r0.build()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.getInstance():androidx.core.text.BidiFormatter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.core.text.BidiFormatter getInstance(boolean r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.text.BidiFormatter$Builder r0 = new androidx.core.text.BidiFormatter$Builder
            r0.<init>(r1)
            androidx.core.text.BidiFormatter r1 = r0.build()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.getInstance(boolean):androidx.core.text.BidiFormatter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.core.text.BidiFormatter getInstance(java.util.Locale r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.text.BidiFormatter$Builder r0 = new androidx.core.text.BidiFormatter$Builder
            r0.<init>(r1)
            androidx.core.text.BidiFormatter r1 = r0.build()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.getInstance(java.util.Locale):androidx.core.text.BidiFormatter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    BidiFormatter(boolean r2, int r3, androidx.core.text.TextDirectionHeuristicCompat r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.mIsRtlContext = r2
            r1.mFlags = r3
            r1.mDefaultTextDirectionHeuristicCompat = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.<init>(boolean, int, androidx.core.text.TextDirectionHeuristicCompat):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isRtlContext() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mIsRtlContext
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.isRtlContext():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean getStereoReset() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mFlags
            r0 = r0 & 2
            if (r0 == 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.getStereoReset():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.String markAfter(java.lang.CharSequence r3, androidx.core.text.TextDirectionHeuristicCompat r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r1 = r3.length()
            boolean r4 = r4.isRtl(r3, r0, r1)
            boolean r0 = r2.mIsRtlContext
            if (r0 != 0) goto L1e
            if (r4 != 0) goto L1b
            int r0 = getExitDir(r3)
            r1 = 1
            if (r0 != r1) goto L1e
        L1b:
            java.lang.String r3 = androidx.core.text.BidiFormatter.LRM_STRING
            return r3
        L1e:
            boolean r0 = r2.mIsRtlContext
            if (r0 == 0) goto L2e
            if (r4 == 0) goto L2b
            int r3 = getExitDir(r3)
            r4 = -1
            if (r3 != r4) goto L2e
        L2b:
            java.lang.String r3 = androidx.core.text.BidiFormatter.RLM_STRING
            return r3
        L2e:
            java.lang.String r3 = ""
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.markAfter(java.lang.CharSequence, androidx.core.text.TextDirectionHeuristicCompat):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.String markBefore(java.lang.CharSequence r3, androidx.core.text.TextDirectionHeuristicCompat r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r1 = r3.length()
            boolean r4 = r4.isRtl(r3, r0, r1)
            boolean r0 = r2.mIsRtlContext
            if (r0 != 0) goto L1e
            if (r4 != 0) goto L1b
            int r0 = getEntryDir(r3)
            r1 = 1
            if (r0 != r1) goto L1e
        L1b:
            java.lang.String r3 = androidx.core.text.BidiFormatter.LRM_STRING
            return r3
        L1e:
            boolean r0 = r2.mIsRtlContext
            if (r0 == 0) goto L2e
            if (r4 == 0) goto L2b
            int r3 = getEntryDir(r3)
            r4 = -1
            if (r3 != r4) goto L2e
        L2b:
            java.lang.String r3 = androidx.core.text.BidiFormatter.RLM_STRING
            return r3
        L2e:
            java.lang.String r3 = ""
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.markBefore(java.lang.CharSequence, androidx.core.text.TextDirectionHeuristicCompat):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isRtl(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r2 = r1.isRtl(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.isRtl(java.lang.String):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isRtl(java.lang.CharSequence r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.text.TextDirectionHeuristicCompat r0 = r3.mDefaultTextDirectionHeuristicCompat
            r1 = 0
            int r2 = r4.length()
            boolean r4 = r0.isRtl(r4, r1, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.isRtl(java.lang.CharSequence):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String unicodeWrap(java.lang.String r2, androidx.core.text.TextDirectionHeuristicCompat r3, boolean r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto L9
            r2 = 0
            return r2
        L9:
            java.lang.CharSequence r2 = r1.unicodeWrap(r2, r3, r4)
            java.lang.String r2 = r2.toString()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.unicodeWrap(java.lang.String, androidx.core.text.TextDirectionHeuristicCompat, boolean):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.CharSequence unicodeWrap(java.lang.CharSequence r3, androidx.core.text.TextDirectionHeuristicCompat r4, boolean r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 != 0) goto L9
            r3 = 0
            return r3
        L9:
            r0 = 0
            int r1 = r3.length()
            boolean r4 = r4.isRtl(r3, r0, r1)
            android.text.SpannableStringBuilder r0 = new android.text.SpannableStringBuilder
            r0.<init>()
            boolean r1 = r2.getStereoReset()
            if (r1 == 0) goto L2d
            if (r5 == 0) goto L2d
            if (r4 == 0) goto L24
            androidx.core.text.TextDirectionHeuristicCompat r1 = androidx.core.text.TextDirectionHeuristicsCompat.RTL
            goto L26
        L24:
            androidx.core.text.TextDirectionHeuristicCompat r1 = androidx.core.text.TextDirectionHeuristicsCompat.LTR
        L26:
            java.lang.String r1 = r2.markBefore(r3, r1)
            r0.append(r1)
        L2d:
            boolean r1 = r2.mIsRtlContext
            if (r4 == r1) goto L44
            if (r4 == 0) goto L36
            r1 = 8235(0x202b, float:1.154E-41)
            goto L38
        L36:
            r1 = 8234(0x202a, float:1.1538E-41)
        L38:
            r0.append(r1)
            r0.append(r3)
            r1 = 8236(0x202c, float:1.1541E-41)
            r0.append(r1)
            goto L47
        L44:
            r0.append(r3)
        L47:
            if (r5 == 0) goto L57
            if (r4 == 0) goto L4e
            androidx.core.text.TextDirectionHeuristicCompat r4 = androidx.core.text.TextDirectionHeuristicsCompat.RTL
            goto L50
        L4e:
            androidx.core.text.TextDirectionHeuristicCompat r4 = androidx.core.text.TextDirectionHeuristicsCompat.LTR
        L50:
            java.lang.String r3 = r2.markAfter(r3, r4)
            r0.append(r3)
        L57:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.unicodeWrap(java.lang.CharSequence, androidx.core.text.TextDirectionHeuristicCompat, boolean):java.lang.CharSequence");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String unicodeWrap(java.lang.String r2, androidx.core.text.TextDirectionHeuristicCompat r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            java.lang.String r2 = r1.unicodeWrap(r2, r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.unicodeWrap(java.lang.String, androidx.core.text.TextDirectionHeuristicCompat):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.CharSequence unicodeWrap(java.lang.CharSequence r2, androidx.core.text.TextDirectionHeuristicCompat r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            java.lang.CharSequence r2 = r1.unicodeWrap(r2, r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.unicodeWrap(java.lang.CharSequence, androidx.core.text.TextDirectionHeuristicCompat):java.lang.CharSequence");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String unicodeWrap(java.lang.String r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.text.TextDirectionHeuristicCompat r0 = r1.mDefaultTextDirectionHeuristicCompat
            java.lang.String r2 = r1.unicodeWrap(r2, r0, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.unicodeWrap(java.lang.String, boolean):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.CharSequence unicodeWrap(java.lang.CharSequence r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.text.TextDirectionHeuristicCompat r0 = r1.mDefaultTextDirectionHeuristicCompat
            java.lang.CharSequence r2 = r1.unicodeWrap(r2, r0, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.unicodeWrap(java.lang.CharSequence, boolean):java.lang.CharSequence");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String unicodeWrap(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.text.TextDirectionHeuristicCompat r0 = r2.mDefaultTextDirectionHeuristicCompat
            r1 = 1
            java.lang.String r3 = r2.unicodeWrap(r3, r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.unicodeWrap(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.CharSequence unicodeWrap(java.lang.CharSequence r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.text.TextDirectionHeuristicCompat r0 = r2.mDefaultTextDirectionHeuristicCompat
            r1 = 1
            java.lang.CharSequence r3 = r2.unicodeWrap(r3, r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.unicodeWrap(java.lang.CharSequence):java.lang.CharSequence");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean isRtlLocale(java.util.Locale r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = androidx.core.text.TextUtilsCompat.getLayoutDirectionFromLocale(r1)
            r0 = 1
            if (r1 != r0) goto Ld
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.isRtlLocale(java.util.Locale):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int getExitDir(java.lang.CharSequence r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.text.BidiFormatter$DirectionalityEstimator r0 = new androidx.core.text.BidiFormatter$DirectionalityEstimator
            r1 = 0
            r0.<init>(r2, r1)
            int r2 = r0.getExitDir()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.getExitDir(java.lang.CharSequence):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int getEntryDir(java.lang.CharSequence r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.text.BidiFormatter$DirectionalityEstimator r0 = new androidx.core.text.BidiFormatter$DirectionalityEstimator
            r1 = 0
            r0.<init>(r2, r1)
            int r2 = r0.getEntryDir()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.getEntryDir(java.lang.CharSequence):int");
    }

    private static class DirectionalityEstimator {
        private static final byte[] DIR_TYPE_CACHE;
        private static final int DIR_TYPE_CACHE_SIZE = 1792;
        private int charIndex;
        private final boolean isHtml;
        private char lastChar;
        private final int length;
        private final CharSequence text;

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
                r0 = 1792(0x700, float:2.511E-42)
                byte[] r1 = new byte[r0]
                androidx.core.text.BidiFormatter.DirectionalityEstimator.DIR_TYPE_CACHE = r1
                r1 = 0
            Lc:
                if (r1 >= r0) goto L19
                byte[] r2 = androidx.core.text.BidiFormatter.DirectionalityEstimator.DIR_TYPE_CACHE
                byte r3 = java.lang.Character.getDirectionality(r1)
                r2[r1] = r3
                int r1 = r1 + 1
                goto Lc
            L19:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.DirectionalityEstimator.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        DirectionalityEstimator(java.lang.CharSequence r2, boolean r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.text = r2
                r1.isHtml = r3
                int r2 = r2.length()
                r1.length = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.DirectionalityEstimator.<init>(java.lang.CharSequence, boolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        int getEntryDir() {
            /*
                r8 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r8.charIndex = r0
                r1 = r0
                r2 = r1
                r3 = r2
            Lb:
                int r4 = r8.charIndex
                int r5 = r8.length
                r6 = -1
                r7 = 1
                if (r4 >= r5) goto L3c
                if (r1 != 0) goto L3c
                byte r4 = r8.dirTypeForward()
                if (r4 == 0) goto L37
                if (r4 == r7) goto L34
                r5 = 2
                if (r4 == r5) goto L34
                r5 = 9
                if (r4 == r5) goto Lb
                switch(r4) {
                    case 14: goto L30;
                    case 15: goto L30;
                    case 16: goto L2c;
                    case 17: goto L2c;
                    case 18: goto L28;
                    default: goto L27;
                }
            L27:
                goto L3a
            L28:
                int r3 = r3 + (-1)
                r2 = r0
                goto Lb
            L2c:
                int r3 = r3 + 1
                r2 = r7
                goto Lb
            L30:
                int r3 = r3 + 1
                r2 = r6
                goto Lb
            L34:
                if (r3 != 0) goto L3a
                return r7
            L37:
                if (r3 != 0) goto L3a
                return r6
            L3a:
                r1 = r3
                goto Lb
            L3c:
                if (r1 != 0) goto L3f
                return r0
            L3f:
                if (r2 == 0) goto L42
                return r2
            L42:
                int r2 = r8.charIndex
                if (r2 <= 0) goto L5a
                byte r2 = r8.dirTypeBackward()
                switch(r2) {
                    case 14: goto L54;
                    case 15: goto L54;
                    case 16: goto L51;
                    case 17: goto L51;
                    case 18: goto L4e;
                    default: goto L4d;
                }
            L4d:
                goto L42
            L4e:
                int r3 = r3 + 1
                goto L42
            L51:
                if (r1 != r3) goto L57
                return r7
            L54:
                if (r1 != r3) goto L57
                return r6
            L57:
                int r3 = r3 + (-1)
                goto L42
            L5a:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.DirectionalityEstimator.getEntryDir():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        int getExitDir() {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r7.length
                r7.charIndex = r0
                r0 = 0
                r1 = r0
            Lb:
                r2 = r1
            Lc:
                int r3 = r7.charIndex
                if (r3 <= 0) goto L3f
                byte r3 = r7.dirTypeBackward()
                r4 = -1
                if (r3 == 0) goto L39
                r5 = 1
                if (r3 == r5) goto L33
                r6 = 2
                if (r3 == r6) goto L33
                r6 = 9
                if (r3 == r6) goto Lc
                switch(r3) {
                    case 14: goto L2d;
                    case 15: goto L2d;
                    case 16: goto L2a;
                    case 17: goto L2a;
                    case 18: goto L27;
                    default: goto L24;
                }
            L24:
                if (r2 != 0) goto Lc
                goto L3e
            L27:
                int r1 = r1 + 1
                goto Lc
            L2a:
                if (r2 != r1) goto L30
                return r5
            L2d:
                if (r2 != r1) goto L30
                return r4
            L30:
                int r1 = r1 + (-1)
                goto Lc
            L33:
                if (r1 != 0) goto L36
                return r5
            L36:
                if (r2 != 0) goto Lc
                goto L3e
            L39:
                if (r1 != 0) goto L3c
                return r4
            L3c:
                if (r2 != 0) goto Lc
            L3e:
                goto Lb
            L3f:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.DirectionalityEstimator.getExitDir():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static byte getCachedDirectionality(char r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1792(0x700, float:2.511E-42)
                if (r1 >= r0) goto Le
                byte[] r0 = androidx.core.text.BidiFormatter.DirectionalityEstimator.DIR_TYPE_CACHE
                r1 = r0[r1]
                goto L12
            Le:
                byte r1 = java.lang.Character.getDirectionality(r1)
            L12:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.DirectionalityEstimator.getCachedDirectionality(char):byte");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        byte dirTypeForward() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.CharSequence r0 = r3.text
                int r1 = r3.charIndex
                char r0 = r0.charAt(r1)
                r3.lastChar = r0
                boolean r0 = java.lang.Character.isHighSurrogate(r0)
                if (r0 == 0) goto L2b
                java.lang.CharSequence r0 = r3.text
                int r1 = r3.charIndex
                int r0 = java.lang.Character.codePointAt(r0, r1)
                int r1 = r3.charIndex
                int r2 = java.lang.Character.charCount(r0)
                int r1 = r1 + r2
                r3.charIndex = r1
                byte r0 = java.lang.Character.getDirectionality(r0)
                return r0
            L2b:
                int r0 = r3.charIndex
                int r0 = r0 + 1
                r3.charIndex = r0
                char r0 = r3.lastChar
                byte r0 = getCachedDirectionality(r0)
                boolean r1 = r3.isHtml
                if (r1 == 0) goto L4e
                char r1 = r3.lastChar
                r2 = 60
                if (r1 != r2) goto L46
                byte r0 = r3.skipTagForward()
                goto L4e
            L46:
                r2 = 38
                if (r1 != r2) goto L4e
                byte r0 = r3.skipEntityForward()
            L4e:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.DirectionalityEstimator.dirTypeForward():byte");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        byte dirTypeBackward() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.CharSequence r0 = r3.text
                int r1 = r3.charIndex
                int r1 = r1 + (-1)
                char r0 = r0.charAt(r1)
                r3.lastChar = r0
                boolean r0 = java.lang.Character.isLowSurrogate(r0)
                if (r0 == 0) goto L2d
                java.lang.CharSequence r0 = r3.text
                int r1 = r3.charIndex
                int r0 = java.lang.Character.codePointBefore(r0, r1)
                int r1 = r3.charIndex
                int r2 = java.lang.Character.charCount(r0)
                int r1 = r1 - r2
                r3.charIndex = r1
                byte r0 = java.lang.Character.getDirectionality(r0)
                return r0
            L2d:
                int r0 = r3.charIndex
                int r0 = r0 + (-1)
                r3.charIndex = r0
                char r0 = r3.lastChar
                byte r0 = getCachedDirectionality(r0)
                boolean r1 = r3.isHtml
                if (r1 == 0) goto L50
                char r1 = r3.lastChar
                r2 = 62
                if (r1 != r2) goto L48
                byte r0 = r3.skipTagBackward()
                goto L50
            L48:
                r2 = 59
                if (r1 != r2) goto L50
                byte r0 = r3.skipEntityBackward()
            L50:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.DirectionalityEstimator.dirTypeBackward():byte");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private byte skipTagForward() {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r5.charIndex
            L7:
                int r1 = r5.charIndex
                int r2 = r5.length
                if (r1 >= r2) goto L3d
                java.lang.CharSequence r2 = r5.text
                int r3 = r1 + 1
                r5.charIndex = r3
                char r1 = r2.charAt(r1)
                r5.lastChar = r1
                r2 = 62
                if (r1 != r2) goto L20
                r0 = 12
                return r0
            L20:
                r2 = 34
                if (r1 == r2) goto L28
                r2 = 39
                if (r1 != r2) goto L7
            L28:
                int r2 = r5.charIndex
                int r3 = r5.length
                if (r2 >= r3) goto L7
                java.lang.CharSequence r3 = r5.text
                int r4 = r2 + 1
                r5.charIndex = r4
                char r2 = r3.charAt(r2)
                r5.lastChar = r2
                if (r2 == r1) goto L7
                goto L28
            L3d:
                r5.charIndex = r0
                r0 = 60
                r5.lastChar = r0
                r0 = 13
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.DirectionalityEstimator.skipTagForward():byte");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private byte skipTagBackward() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r4.charIndex
            L7:
                int r1 = r4.charIndex
                r2 = 62
                if (r1 <= 0) goto L3e
                java.lang.CharSequence r3 = r4.text
                int r1 = r1 + (-1)
                r4.charIndex = r1
                char r1 = r3.charAt(r1)
                r4.lastChar = r1
                r3 = 60
                if (r1 != r3) goto L20
                r0 = 12
                return r0
            L20:
                if (r1 != r2) goto L23
                goto L3e
            L23:
                r2 = 34
                if (r1 == r2) goto L2b
                r2 = 39
                if (r1 != r2) goto L7
            L2b:
                int r2 = r4.charIndex
                if (r2 <= 0) goto L7
                java.lang.CharSequence r3 = r4.text
                int r2 = r2 + (-1)
                r4.charIndex = r2
                char r2 = r3.charAt(r2)
                r4.lastChar = r2
                if (r2 == r1) goto L7
                goto L2b
            L3e:
                r4.charIndex = r0
                r4.lastChar = r2
                r0 = 13
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.DirectionalityEstimator.skipTagBackward():byte");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private byte skipEntityForward() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r3.charIndex
                int r1 = r3.length
                if (r0 >= r1) goto L1c
                java.lang.CharSequence r1 = r3.text
                int r2 = r0 + 1
                r3.charIndex = r2
                char r0 = r1.charAt(r0)
                r3.lastChar = r0
                r1 = 59
                if (r0 == r1) goto L1c
                goto L5
            L1c:
                r0 = 12
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.DirectionalityEstimator.skipEntityForward():byte");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private byte skipEntityBackward() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r4.charIndex
            L7:
                int r1 = r4.charIndex
                r2 = 59
                if (r1 <= 0) goto L22
                java.lang.CharSequence r3 = r4.text
                int r1 = r1 + (-1)
                r4.charIndex = r1
                char r1 = r3.charAt(r1)
                r4.lastChar = r1
                r3 = 38
                if (r1 != r3) goto L20
                r0 = 12
                return r0
            L20:
                if (r1 != r2) goto L7
            L22:
                r4.charIndex = r0
                r4.lastChar = r2
                r0 = 13
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.BidiFormatter.DirectionalityEstimator.skipEntityBackward():byte");
        }
    }
}
