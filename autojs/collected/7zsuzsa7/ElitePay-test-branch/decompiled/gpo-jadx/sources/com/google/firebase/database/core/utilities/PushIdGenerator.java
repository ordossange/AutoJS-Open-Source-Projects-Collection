package com.google.firebase.database.core.utilities;

import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class PushIdGenerator {
    private static final int MAX_KEY_LEN = 786;
    private static final char MAX_PUSH_CHAR = 'z';
    private static final char MIN_PUSH_CHAR = '-';
    private static final String PUSH_CHARS = "-0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ_abcdefghijklmnopqrstuvwxyz";
    private static long lastPushTime;
    private static final int[] lastRandChars;
    private static final Random randGen;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public PushIdGenerator() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.PushIdGenerator.<init>():void");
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
            java.util.Random r0 = new java.util.Random
            r0.<init>()
            com.google.firebase.database.core.utilities.PushIdGenerator.randGen = r0
            r0 = 0
            com.google.firebase.database.core.utilities.PushIdGenerator.lastPushTime = r0
            r0 = 12
            int[] r0 = new int[r0]
            com.google.firebase.database.core.utilities.PushIdGenerator.lastRandChars = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.PushIdGenerator.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static synchronized java.lang.String generatePushChildName(long r13) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.google.firebase.database.core.utilities.PushIdGenerator> r0 = com.google.firebase.database.core.utilities.PushIdGenerator.class
            monitor-enter(r0)
            long r1 = com.google.firebase.database.core.utilities.PushIdGenerator.lastPushTime     // Catch: java.lang.Throwable -> L80
            int r1 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L12
            r1 = r2
            goto L13
        L12:
            r1 = r3
        L13:
            com.google.firebase.database.core.utilities.PushIdGenerator.lastPushTime = r13     // Catch: java.lang.Throwable -> L80
            r4 = 8
            char[] r4 = new char[r4]     // Catch: java.lang.Throwable -> L80
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L80
            r6 = 20
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L80
            r7 = 7
        L21:
            if (r7 < 0) goto L34
            java.lang.String r8 = "-0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ_abcdefghijklmnopqrstuvwxyz"
            r9 = 64
            long r11 = r13 % r9
            int r11 = (int) r11     // Catch: java.lang.Throwable -> L80
            char r8 = r8.charAt(r11)     // Catch: java.lang.Throwable -> L80
            r4[r7] = r8     // Catch: java.lang.Throwable -> L80
            long r13 = r13 / r9
            int r7 = r7 + (-1)
            goto L21
        L34:
            r7 = 0
            int r13 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            if (r13 != 0) goto L3c
            r13 = r2
            goto L3d
        L3c:
            r13 = r3
        L3d:
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r13)     // Catch: java.lang.Throwable -> L80
            r5.append(r4)     // Catch: java.lang.Throwable -> L80
            r13 = 12
            if (r1 != 0) goto L59
            r14 = r3
        L48:
            if (r14 >= r13) goto L5c
            int[] r1 = com.google.firebase.database.core.utilities.PushIdGenerator.lastRandChars     // Catch: java.lang.Throwable -> L80
            java.util.Random r4 = com.google.firebase.database.core.utilities.PushIdGenerator.randGen     // Catch: java.lang.Throwable -> L80
            r7 = 64
            int r4 = r4.nextInt(r7)     // Catch: java.lang.Throwable -> L80
            r1[r14] = r4     // Catch: java.lang.Throwable -> L80
            int r14 = r14 + 1
            goto L48
        L59:
            incrementArray()     // Catch: java.lang.Throwable -> L80
        L5c:
            r14 = r3
        L5d:
            if (r14 >= r13) goto L6f
            java.lang.String r1 = "-0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ_abcdefghijklmnopqrstuvwxyz"
            int[] r4 = com.google.firebase.database.core.utilities.PushIdGenerator.lastRandChars     // Catch: java.lang.Throwable -> L80
            r4 = r4[r14]     // Catch: java.lang.Throwable -> L80
            char r1 = r1.charAt(r4)     // Catch: java.lang.Throwable -> L80
            r5.append(r1)     // Catch: java.lang.Throwable -> L80
            int r14 = r14 + 1
            goto L5d
        L6f:
            int r13 = r5.length()     // Catch: java.lang.Throwable -> L80
            if (r13 != r6) goto L76
            goto L77
        L76:
            r2 = r3
        L77:
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r2)     // Catch: java.lang.Throwable -> L80
            java.lang.String r13 = r5.toString()     // Catch: java.lang.Throwable -> L80
            monitor-exit(r0)
            return r13
        L80:
            r13 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L80
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.PushIdGenerator.generatePushChildName(long):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final java.lang.String predecessor(java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.Validation.validateNullableKey(r4)
            java.lang.Integer r0 = com.google.firebase.database.core.utilities.Utilities.tryParseInt(r4)
            r1 = 1
            if (r0 == 0) goto L24
            int r4 = r0.intValue()
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r4 != r2) goto L1a
            java.lang.String r4 = "[MIN_NAME]"
            return r4
        L1a:
            int r4 = r0.intValue()
            int r4 = r4 - r1
            java.lang.String r4 = java.lang.String.valueOf(r4)
            return r4
        L24:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r4)
            int r4 = r0.length()
            int r4 = r4 - r1
            char r4 = r0.charAt(r4)
            r2 = 45
            if (r4 != r2) goto L4f
            int r4 = r0.length()
            if (r4 != r1) goto L44
            r4 = 2147483647(0x7fffffff, float:NaN)
            java.lang.String r4 = java.lang.String.valueOf(r4)
            return r4
        L44:
            int r4 = r0.length()
            int r4 = r4 - r1
            r1 = 0
            java.lang.String r4 = r0.substring(r1, r4)
            return r4
        L4f:
            int r4 = r0.length()
            int r4 = r4 - r1
            int r2 = r0.length()
            int r2 = r2 - r1
            char r2 = r0.charAt(r2)
            java.lang.String r3 = "-0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ_abcdefghijklmnopqrstuvwxyz"
            int r2 = r3.indexOf(r2)
            int r2 = r2 - r1
            char r1 = r3.charAt(r2)
            r0.setCharAt(r4, r1)
            java.lang.String r4 = new java.lang.String
            int r1 = r0.length()
            int r1 = 786 - r1
            char[] r1 = new char[r1]
            r4.<init>(r1)
            java.lang.String r1 = "\u0000"
            java.lang.String r2 = "z"
            java.lang.String r4 = r4.replace(r1, r2)
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r4 = r4.toString()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.PushIdGenerator.predecessor(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final java.lang.String successor(java.lang.String r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.Validation.validateNullableKey(r3)
            java.lang.Integer r0 = com.google.firebase.database.core.utilities.Utilities.tryParseInt(r3)
            r1 = 45
            if (r0 == 0) goto L29
            int r3 = r0.intValue()
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r3 != r2) goto L1e
            java.lang.String r3 = java.lang.String.valueOf(r1)
            return r3
        L1e:
            int r3 = r0.intValue()
            int r3 = r3 + 1
            java.lang.String r3 = java.lang.String.valueOf(r3)
            return r3
        L29:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r3)
            int r3 = r0.length()
            r2 = 786(0x312, float:1.101E-42)
            if (r3 >= r2) goto L3e
            r0.append(r1)
            java.lang.String r3 = r0.toString()
            return r3
        L3e:
            int r3 = r0.length()
            int r3 = r3 + (-1)
        L44:
            if (r3 < 0) goto L51
            char r1 = r0.charAt(r3)
            r2 = 122(0x7a, float:1.71E-43)
            if (r1 != r2) goto L51
            int r3 = r3 + (-1)
            goto L44
        L51:
            r1 = -1
            if (r3 != r1) goto L57
            java.lang.String r3 = "[MAX_KEY]"
            return r3
        L57:
            char r1 = r0.charAt(r3)
            java.lang.String r2 = "-0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ_abcdefghijklmnopqrstuvwxyz"
            int r1 = r2.indexOf(r1)
            int r1 = r1 + 1
            char r1 = r2.charAt(r1)
            int r2 = r3 + 1
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r0.replace(r3, r2, r1)
            r3 = 0
            java.lang.String r3 = r0.substring(r3, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.PushIdGenerator.successor(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void incrementArray() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 11
        L7:
            if (r0 < 0) goto L1c
            int[] r1 = com.google.firebase.database.core.utilities.PushIdGenerator.lastRandChars
            r2 = r1[r0]
            r3 = 63
            if (r2 == r3) goto L16
            int r2 = r2 + 1
            r1[r0] = r2
            return
        L16:
            r2 = 0
            r1[r0] = r2
            int r0 = r0 + (-1)
            goto L7
        L1c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.utilities.PushIdGenerator.incrementArray():void");
    }
}
