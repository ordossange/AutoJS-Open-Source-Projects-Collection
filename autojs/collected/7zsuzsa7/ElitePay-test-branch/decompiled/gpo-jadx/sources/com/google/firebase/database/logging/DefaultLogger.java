package com.google.firebase.database.logging;

import com.google.firebase.database.logging.Logger;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class DefaultLogger implements Logger {
    private final Set<String> enabledComponents;
    private final Logger.Level minLevel;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public DefaultLogger(com.google.firebase.database.logging.Logger.Level r2, java.util.List<java.lang.String> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            if (r3 == 0) goto L12
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>(r3)
            r1.enabledComponents = r0
            goto L15
        L12:
            r3 = 0
            r1.enabledComponents = r3
        L15:
            r1.minLevel = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.logging.DefaultLogger.<init>(com.google.firebase.database.logging.Logger$Level, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.logging.Logger
    public com.google.firebase.database.logging.Logger.Level getLogLevel() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.logging.Logger$Level r0 = r1.minLevel
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.logging.DefaultLogger.getLogLevel():com.google.firebase.database.logging.Logger$Level");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.logging.Logger
    public void onLogMessage(com.google.firebase.database.logging.Logger.Level r2, java.lang.String r3, java.lang.String r4, long r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.shouldLog(r2, r3)
            if (r0 == 0) goto L3a
            java.lang.String r4 = r1.buildLogMessage(r2, r3, r4, r5)
            int[] r5 = com.google.firebase.database.logging.DefaultLogger.AnonymousClass1.$SwitchMap$com$google$firebase$database$logging$Logger$Level
            int r2 = r2.ordinal()
            r2 = r5[r2]
            r5 = 1
            if (r2 == r5) goto L37
            r5 = 2
            if (r2 == r5) goto L33
            r5 = 3
            if (r2 == r5) goto L2f
            r5 = 4
            if (r2 != r5) goto L27
            r1.debug(r3, r4)
            goto L3a
        L27:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r3 = "Should not reach here!"
            r2.<init>(r3)
            throw r2
        L2f:
            r1.info(r3, r4)
            goto L3a
        L33:
            r1.warn(r3, r4)
            goto L3a
        L37:
            r1.error(r3, r4)
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.logging.DefaultLogger.onLogMessage(com.google.firebase.database.logging.Logger$Level, java.lang.String, java.lang.String, long):void");
    }

    /* JADX INFO: renamed from: com.google.firebase.database.logging.DefaultLogger$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$firebase$database$logging$Logger$Level;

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
                com.google.firebase.database.logging.Logger$Level[] r0 = com.google.firebase.database.logging.Logger.Level.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.google.firebase.database.logging.DefaultLogger.AnonymousClass1.$SwitchMap$com$google$firebase$database$logging$Logger$Level = r0
                com.google.firebase.database.logging.Logger$Level r1 = com.google.firebase.database.logging.Logger.Level.ERROR     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = com.google.firebase.database.logging.DefaultLogger.AnonymousClass1.$SwitchMap$com$google$firebase$database$logging$Logger$Level     // Catch: java.lang.NoSuchFieldError -> L22
                com.google.firebase.database.logging.Logger$Level r1 = com.google.firebase.database.logging.Logger.Level.WARN     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                int[] r0 = com.google.firebase.database.logging.DefaultLogger.AnonymousClass1.$SwitchMap$com$google$firebase$database$logging$Logger$Level     // Catch: java.lang.NoSuchFieldError -> L2d
                com.google.firebase.database.logging.Logger$Level r1 = com.google.firebase.database.logging.Logger.Level.INFO     // Catch: java.lang.NoSuchFieldError -> L2d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2d
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2d
            L2d:
                int[] r0 = com.google.firebase.database.logging.DefaultLogger.AnonymousClass1.$SwitchMap$com$google$firebase$database$logging$Logger$Level     // Catch: java.lang.NoSuchFieldError -> L38
                com.google.firebase.database.logging.Logger$Level r1 = com.google.firebase.database.logging.Logger.Level.DEBUG     // Catch: java.lang.NoSuchFieldError -> L38
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L38
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L38
            L38:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.logging.DefaultLogger.AnonymousClass1.<clinit>():void");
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
    protected java.lang.String buildLogMessage(com.google.firebase.database.logging.Logger.Level r2, java.lang.String r3, java.lang.String r4, long r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Date r0 = new java.util.Date
            r0.<init>(r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r0.toString()
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r6 = " ["
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r2 = r5.append(r2)
            java.lang.String r5 = "] "
            java.lang.StringBuilder r2 = r2.append(r5)
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = ": "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r2 = r2.toString()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.logging.DefaultLogger.buildLogMessage(com.google.firebase.database.logging.Logger$Level, java.lang.String, java.lang.String, long):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void error(java.lang.String r2, java.lang.String r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.PrintStream r2 = java.lang.System.err
            r2.println(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.logging.DefaultLogger.error(java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void warn(java.lang.String r2, java.lang.String r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.PrintStream r2 = java.lang.System.out
            r2.println(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.logging.DefaultLogger.warn(java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void info(java.lang.String r2, java.lang.String r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.PrintStream r2 = java.lang.System.out
            r2.println(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.logging.DefaultLogger.info(java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void debug(java.lang.String r2, java.lang.String r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.PrintStream r2 = java.lang.System.out
            r2.println(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.logging.DefaultLogger.debug(java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected boolean shouldLog(com.google.firebase.database.logging.Logger.Level r3, java.lang.String r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.ordinal()
            com.google.firebase.database.logging.Logger$Level r1 = r2.minLevel
            int r1 = r1.ordinal()
            if (r0 < r1) goto L2b
            java.util.Set<java.lang.String> r0 = r2.enabledComponents
            if (r0 == 0) goto L29
            int r3 = r3.ordinal()
            com.google.firebase.database.logging.Logger$Level r0 = com.google.firebase.database.logging.Logger.Level.DEBUG
            int r0 = r0.ordinal()
            if (r3 > r0) goto L29
            java.util.Set<java.lang.String> r3 = r2.enabledComponents
            boolean r3 = r3.contains(r4)
            if (r3 == 0) goto L2b
        L29:
            r3 = 1
            goto L2c
        L2b:
            r3 = 0
        L2c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.logging.DefaultLogger.shouldLog(com.google.firebase.database.logging.Logger$Level, java.lang.String):boolean");
    }
}
