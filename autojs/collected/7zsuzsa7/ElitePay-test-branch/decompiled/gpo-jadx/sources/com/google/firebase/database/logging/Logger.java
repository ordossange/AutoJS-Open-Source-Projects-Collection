package com.google.firebase.database.logging;

/* JADX INFO: loaded from: classes.dex */
public interface Logger {
    Level getLogLevel();

    void onLogMessage(Level level, String str, String str2, long j);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Level {
        private static final /* synthetic */ Level[] $VALUES;
        public static final Level DEBUG;
        public static final Level ERROR;
        public static final Level INFO;
        public static final Level NONE;
        public static final Level WARN;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Level(java.lang.String r2, int r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.logging.Logger.Level.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.firebase.database.logging.Logger.Level valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<com.google.firebase.database.logging.Logger$Level> r0 = com.google.firebase.database.logging.Logger.Level.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.firebase.database.logging.Logger$Level r1 = (com.google.firebase.database.logging.Logger.Level) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.logging.Logger.Level.valueOf(java.lang.String):com.google.firebase.database.logging.Logger$Level");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.firebase.database.logging.Logger.Level[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.logging.Logger$Level[] r0 = com.google.firebase.database.logging.Logger.Level.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.firebase.database.logging.Logger$Level[] r0 = (com.google.firebase.database.logging.Logger.Level[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.logging.Logger.Level.values():com.google.firebase.database.logging.Logger$Level[]");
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
                com.google.firebase.database.logging.Logger$Level r0 = new com.google.firebase.database.logging.Logger$Level
                java.lang.String r1 = "DEBUG"
                r2 = 0
                r0.<init>(r1, r2)
                com.google.firebase.database.logging.Logger.Level.DEBUG = r0
                com.google.firebase.database.logging.Logger$Level r1 = new com.google.firebase.database.logging.Logger$Level
                java.lang.String r2 = "INFO"
                r3 = 1
                r1.<init>(r2, r3)
                com.google.firebase.database.logging.Logger.Level.INFO = r1
                com.google.firebase.database.logging.Logger$Level r2 = new com.google.firebase.database.logging.Logger$Level
                java.lang.String r3 = "WARN"
                r4 = 2
                r2.<init>(r3, r4)
                com.google.firebase.database.logging.Logger.Level.WARN = r2
                com.google.firebase.database.logging.Logger$Level r3 = new com.google.firebase.database.logging.Logger$Level
                java.lang.String r4 = "ERROR"
                r5 = 3
                r3.<init>(r4, r5)
                com.google.firebase.database.logging.Logger.Level.ERROR = r3
                com.google.firebase.database.logging.Logger$Level r4 = new com.google.firebase.database.logging.Logger$Level
                java.lang.String r5 = "NONE"
                r6 = 4
                r4.<init>(r5, r6)
                com.google.firebase.database.logging.Logger.Level.NONE = r4
                com.google.firebase.database.logging.Logger$Level[] r0 = new com.google.firebase.database.logging.Logger.Level[]{r0, r1, r2, r3, r4}
                com.google.firebase.database.logging.Logger.Level.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.logging.Logger.Level.<clinit>():void");
        }
    }
}
