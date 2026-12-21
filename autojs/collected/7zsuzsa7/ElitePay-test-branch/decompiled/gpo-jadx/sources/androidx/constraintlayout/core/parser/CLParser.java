package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: classes.dex */
public class CLParser {
    static boolean DEBUG;
    private boolean hasComment;
    private int lineNumber;
    private String mContent;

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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLParser.<clinit>():void");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    static final class TYPE {
        private static final /* synthetic */ TYPE[] $VALUES;
        public static final TYPE ARRAY;
        public static final TYPE KEY;
        public static final TYPE NUMBER;
        public static final TYPE OBJECT;
        public static final TYPE STRING;
        public static final TYPE TOKEN;
        public static final TYPE UNKNOWN;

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
                androidx.constraintlayout.core.parser.CLParser$TYPE r0 = new androidx.constraintlayout.core.parser.CLParser$TYPE
                java.lang.String r1 = "UNKNOWN"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.constraintlayout.core.parser.CLParser.TYPE.UNKNOWN = r0
                androidx.constraintlayout.core.parser.CLParser$TYPE r1 = new androidx.constraintlayout.core.parser.CLParser$TYPE
                java.lang.String r2 = "OBJECT"
                r3 = 1
                r1.<init>(r2, r3)
                androidx.constraintlayout.core.parser.CLParser.TYPE.OBJECT = r1
                androidx.constraintlayout.core.parser.CLParser$TYPE r2 = new androidx.constraintlayout.core.parser.CLParser$TYPE
                java.lang.String r3 = "ARRAY"
                r4 = 2
                r2.<init>(r3, r4)
                androidx.constraintlayout.core.parser.CLParser.TYPE.ARRAY = r2
                androidx.constraintlayout.core.parser.CLParser$TYPE r3 = new androidx.constraintlayout.core.parser.CLParser$TYPE
                java.lang.String r4 = "NUMBER"
                r5 = 3
                r3.<init>(r4, r5)
                androidx.constraintlayout.core.parser.CLParser.TYPE.NUMBER = r3
                androidx.constraintlayout.core.parser.CLParser$TYPE r4 = new androidx.constraintlayout.core.parser.CLParser$TYPE
                java.lang.String r5 = "STRING"
                r6 = 4
                r4.<init>(r5, r6)
                androidx.constraintlayout.core.parser.CLParser.TYPE.STRING = r4
                androidx.constraintlayout.core.parser.CLParser$TYPE r5 = new androidx.constraintlayout.core.parser.CLParser$TYPE
                java.lang.String r6 = "KEY"
                r7 = 5
                r5.<init>(r6, r7)
                androidx.constraintlayout.core.parser.CLParser.TYPE.KEY = r5
                androidx.constraintlayout.core.parser.CLParser$TYPE r6 = new androidx.constraintlayout.core.parser.CLParser$TYPE
                java.lang.String r7 = "TOKEN"
                r8 = 6
                r6.<init>(r7, r8)
                androidx.constraintlayout.core.parser.CLParser.TYPE.TOKEN = r6
                androidx.constraintlayout.core.parser.CLParser$TYPE[] r0 = new androidx.constraintlayout.core.parser.CLParser.TYPE[]{r0, r1, r2, r3, r4, r5, r6}
                androidx.constraintlayout.core.parser.CLParser.TYPE.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLParser.TYPE.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private TYPE(java.lang.String r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLParser.TYPE.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static androidx.constraintlayout.core.parser.CLParser.TYPE valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<androidx.constraintlayout.core.parser.CLParser$TYPE> r0 = androidx.constraintlayout.core.parser.CLParser.TYPE.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.constraintlayout.core.parser.CLParser$TYPE r1 = (androidx.constraintlayout.core.parser.CLParser.TYPE) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLParser.TYPE.valueOf(java.lang.String):androidx.constraintlayout.core.parser.CLParser$TYPE");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static androidx.constraintlayout.core.parser.CLParser.TYPE[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.constraintlayout.core.parser.CLParser$TYPE[] r0 = androidx.constraintlayout.core.parser.CLParser.TYPE.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.constraintlayout.core.parser.CLParser$TYPE[] r0 = (androidx.constraintlayout.core.parser.CLParser.TYPE[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLParser.TYPE.values():androidx.constraintlayout.core.parser.CLParser$TYPE[]");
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
    public static androidx.constraintlayout.core.parser.CLObject parse(java.lang.String r1) throws androidx.constraintlayout.core.parser.CLParsingException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.parser.CLParser r0 = new androidx.constraintlayout.core.parser.CLParser
            r0.<init>(r1)
            androidx.constraintlayout.core.parser.CLObject r1 = r0.parse()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLParser.parse(java.lang.String):androidx.constraintlayout.core.parser.CLObject");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public CLParser(java.lang.String r2) {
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
            r1.hasComment = r0
            r1.mContent = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLParser.<init>(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.constraintlayout.core.parser.CLObject parse() throws androidx.constraintlayout.core.parser.CLParsingException {
        /*
            Method dump skipped, instruction units count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLParser.parse():androidx.constraintlayout.core.parser.CLObject");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private androidx.constraintlayout.core.parser.CLElement getNextJsonElement(int r8, char r9, androidx.constraintlayout.core.parser.CLElement r10, char[] r11) throws androidx.constraintlayout.core.parser.CLParsingException {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLParser.getNextJsonElement(int, char, androidx.constraintlayout.core.parser.CLElement, char[]):androidx.constraintlayout.core.parser.CLElement");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private androidx.constraintlayout.core.parser.CLElement createElement(androidx.constraintlayout.core.parser.CLElement r4, int r5, androidx.constraintlayout.core.parser.CLParser.TYPE r6, boolean r7, char[] r8) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = androidx.constraintlayout.core.parser.CLParser.DEBUG
            if (r0 == 0) goto L29
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "CREATE "
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r6)
            java.lang.String r2 = " at "
            java.lang.StringBuilder r1 = r1.append(r2)
            char r2 = r8[r5]
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.println(r1)
        L29:
            int[] r0 = androidx.constraintlayout.core.parser.CLParser.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE
            int r6 = r6.ordinal()
            r6 = r0[r6]
            r0 = 0
            switch(r6) {
                case 1: goto L50;
                case 2: goto L4b;
                case 3: goto L46;
                case 4: goto L41;
                case 5: goto L3c;
                case 6: goto L37;
                default: goto L35;
            }
        L35:
            r6 = r0
            goto L56
        L37:
            androidx.constraintlayout.core.parser.CLElement r6 = androidx.constraintlayout.core.parser.CLToken.allocate(r8)
            goto L56
        L3c:
            androidx.constraintlayout.core.parser.CLElement r6 = androidx.constraintlayout.core.parser.CLKey.allocate(r8)
            goto L56
        L41:
            androidx.constraintlayout.core.parser.CLElement r6 = androidx.constraintlayout.core.parser.CLNumber.allocate(r8)
            goto L56
        L46:
            androidx.constraintlayout.core.parser.CLElement r6 = androidx.constraintlayout.core.parser.CLString.allocate(r8)
            goto L56
        L4b:
            androidx.constraintlayout.core.parser.CLElement r6 = androidx.constraintlayout.core.parser.CLArray.allocate(r8)
            goto L54
        L50:
            androidx.constraintlayout.core.parser.CLObject r6 = androidx.constraintlayout.core.parser.CLObject.allocate(r8)
        L54:
            int r5 = r5 + 1
        L56:
            if (r6 != 0) goto L59
            return r0
        L59:
            int r8 = r3.lineNumber
            r6.setLine(r8)
            if (r7 == 0) goto L64
            long r7 = (long) r5
            r6.setStart(r7)
        L64:
            boolean r5 = r4 instanceof androidx.constraintlayout.core.parser.CLContainer
            if (r5 == 0) goto L6d
            androidx.constraintlayout.core.parser.CLContainer r4 = (androidx.constraintlayout.core.parser.CLContainer) r4
            r6.setContainer(r4)
        L6d:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLParser.createElement(androidx.constraintlayout.core.parser.CLElement, int, androidx.constraintlayout.core.parser.CLParser$TYPE, boolean, char[]):androidx.constraintlayout.core.parser.CLElement");
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.core.parser.CLParser$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE;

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
                androidx.constraintlayout.core.parser.CLParser$TYPE[] r0 = androidx.constraintlayout.core.parser.CLParser.TYPE.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.constraintlayout.core.parser.CLParser.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE = r0
                androidx.constraintlayout.core.parser.CLParser$TYPE r1 = androidx.constraintlayout.core.parser.CLParser.TYPE.OBJECT     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = androidx.constraintlayout.core.parser.CLParser.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE     // Catch: java.lang.NoSuchFieldError -> L22
                androidx.constraintlayout.core.parser.CLParser$TYPE r1 = androidx.constraintlayout.core.parser.CLParser.TYPE.ARRAY     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                int[] r0 = androidx.constraintlayout.core.parser.CLParser.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE     // Catch: java.lang.NoSuchFieldError -> L2d
                androidx.constraintlayout.core.parser.CLParser$TYPE r1 = androidx.constraintlayout.core.parser.CLParser.TYPE.STRING     // Catch: java.lang.NoSuchFieldError -> L2d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2d
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2d
            L2d:
                int[] r0 = androidx.constraintlayout.core.parser.CLParser.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE     // Catch: java.lang.NoSuchFieldError -> L38
                androidx.constraintlayout.core.parser.CLParser$TYPE r1 = androidx.constraintlayout.core.parser.CLParser.TYPE.NUMBER     // Catch: java.lang.NoSuchFieldError -> L38
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L38
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L38
            L38:
                int[] r0 = androidx.constraintlayout.core.parser.CLParser.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE     // Catch: java.lang.NoSuchFieldError -> L43
                androidx.constraintlayout.core.parser.CLParser$TYPE r1 = androidx.constraintlayout.core.parser.CLParser.TYPE.KEY     // Catch: java.lang.NoSuchFieldError -> L43
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                int[] r0 = androidx.constraintlayout.core.parser.CLParser.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE     // Catch: java.lang.NoSuchFieldError -> L4e
                androidx.constraintlayout.core.parser.CLParser$TYPE r1 = androidx.constraintlayout.core.parser.CLParser.TYPE.TOKEN     // Catch: java.lang.NoSuchFieldError -> L4e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4e
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L4e
            L4e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLParser.AnonymousClass1.<clinit>():void");
        }
    }
}
