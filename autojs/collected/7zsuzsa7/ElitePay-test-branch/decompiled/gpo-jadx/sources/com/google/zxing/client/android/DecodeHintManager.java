package com.google.zxing.client.android;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class DecodeHintManager {
    private static final Pattern COMMA;
    private static final String TAG = "DecodeHintManager";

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
            java.lang.String r0 = ","
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.zxing.client.android.DecodeHintManager.COMMA = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.android.DecodeHintManager.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private DecodeHintManager() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.android.DecodeHintManager.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.Map<java.lang.String, java.lang.String> splitQuery(java.lang.String r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1 = 0
        Lb:
            int r2 = r7.length()
            if (r1 >= r2) goto La4
            char r2 = r7.charAt(r1)
            r3 = 38
            if (r2 != r3) goto L1c
            int r1 = r1 + 1
            goto Lb
        L1c:
            int r2 = r7.indexOf(r3, r1)
            r3 = 61
            int r3 = r7.indexOf(r3, r1)
            java.lang.String r4 = ""
            r5 = 32
            r6 = 43
            if (r2 >= 0) goto L62
            if (r3 >= 0) goto L3d
            java.lang.String r7 = r7.substring(r1)
            java.lang.String r7 = r7.replace(r6, r5)
            java.lang.String r7 = android.net.Uri.decode(r7)
            goto L58
        L3d:
            java.lang.String r1 = r7.substring(r1, r3)
            java.lang.String r1 = r1.replace(r6, r5)
            java.lang.String r1 = android.net.Uri.decode(r1)
            int r3 = r3 + 1
            java.lang.String r7 = r7.substring(r3)
            java.lang.String r7 = r7.replace(r6, r5)
            java.lang.String r4 = android.net.Uri.decode(r7)
            r7 = r1
        L58:
            boolean r1 = r0.containsKey(r7)
            if (r1 != 0) goto La4
            r0.put(r7, r4)
            goto La4
        L62:
            if (r3 < 0) goto L8b
            if (r3 <= r2) goto L67
            goto L8b
        L67:
            java.lang.String r1 = r7.substring(r1, r3)
            java.lang.String r1 = r1.replace(r6, r5)
            java.lang.String r1 = android.net.Uri.decode(r1)
            int r3 = r3 + 1
            java.lang.String r3 = r7.substring(r3, r2)
            java.lang.String r3 = r3.replace(r6, r5)
            java.lang.String r3 = android.net.Uri.decode(r3)
            boolean r4 = r0.containsKey(r1)
            if (r4 != 0) goto La0
            r0.put(r1, r3)
            goto La0
        L8b:
            java.lang.String r1 = r7.substring(r1, r2)
            java.lang.String r1 = r1.replace(r6, r5)
            java.lang.String r1 = android.net.Uri.decode(r1)
            boolean r3 = r0.containsKey(r1)
            if (r3 != 0) goto La0
            r0.put(r1, r4)
        La0:
            int r1 = r2 + 1
            goto Lb
        La4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.android.DecodeHintManager.splitQuery(java.lang.String):java.util.Map");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.util.Map<com.google.zxing.DecodeHintType, ?> parseDecodeHints(android.net.Uri r12) {
        /*
            Method dump skipped, instruction units count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.android.DecodeHintManager.parseDecodeHints(android.net.Uri):java.util.Map");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.util.Map<com.google.zxing.DecodeHintType, java.lang.Object> parseDecodeHints(android.content.Intent r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Bundle r9 = r9.getExtras()
            if (r9 == 0) goto L95
            boolean r0 = r9.isEmpty()
            if (r0 == 0) goto L13
            goto L95
        L13:
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<com.google.zxing.DecodeHintType> r1 = com.google.zxing.DecodeHintType.class
            r0.<init>(r1)
            com.google.zxing.DecodeHintType[] r1 = com.google.zxing.DecodeHintType.values()
            int r2 = r1.length
            r3 = 0
        L20:
            if (r3 >= r2) goto L80
            r4 = r1[r3]
            com.google.zxing.DecodeHintType r5 = com.google.zxing.DecodeHintType.CHARACTER_SET
            if (r4 == r5) goto L7d
            com.google.zxing.DecodeHintType r5 = com.google.zxing.DecodeHintType.NEED_RESULT_POINT_CALLBACK
            if (r4 == r5) goto L7d
            com.google.zxing.DecodeHintType r5 = com.google.zxing.DecodeHintType.POSSIBLE_FORMATS
            if (r4 != r5) goto L31
            goto L7d
        L31:
            java.lang.String r5 = r4.name()
            boolean r6 = r9.containsKey(r5)
            if (r6 == 0) goto L7d
            java.lang.Class r6 = r4.getValueType()
            java.lang.Class<java.lang.Void> r7 = java.lang.Void.class
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L4d
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            r0.put(r4, r5)
            goto L7d
        L4d:
            java.lang.Object r5 = r9.get(r5)
            java.lang.Class r6 = r4.getValueType()
            boolean r6 = r6.isInstance(r5)
            if (r6 == 0) goto L5f
            r0.put(r4, r5)
            goto L7d
        L5f:
            java.lang.String r6 = com.google.zxing.client.android.DecodeHintManager.TAG
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Ignoring hint "
            r7.<init>(r8)
            java.lang.StringBuilder r4 = r7.append(r4)
            java.lang.String r7 = " because it is not assignable from "
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            android.util.Log.w(r6, r4)
        L7d:
            int r3 = r3 + 1
            goto L20
        L80:
            java.lang.String r9 = com.google.zxing.client.android.DecodeHintManager.TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Hints from the Intent: "
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r0)
            java.lang.String r1 = r1.toString()
            android.util.Log.i(r9, r1)
            return r0
        L95:
            r9 = 0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.android.DecodeHintManager.parseDecodeHints(android.content.Intent):java.util.Map");
    }
}
