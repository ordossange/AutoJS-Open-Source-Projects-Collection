package com.google.firebase.database.util;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class GAuthToken {
    private static final String AUTH_KEY = "auth";
    private static final String TOKEN_KEY = "token";
    private static final String TOKEN_PREFIX = "gauth|";
    private final Map<String, Object> auth;
    private final String token;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public GAuthToken(java.lang.String r2, java.util.Map<java.lang.String, java.lang.Object> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.token = r2
            r1.auth = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.util.GAuthToken.<init>(java.lang.String, java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.database.util.GAuthToken tryParseFromString(java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "gauth|"
            boolean r1 = r2.startsWith(r0)
            if (r1 != 0) goto Lf
            r2 = 0
            return r2
        Lf:
            int r0 = r0.length()
            java.lang.String r2 = r2.substring(r0)
            java.util.Map r2 = com.google.firebase.database.util.JsonMapper.parseJson(r2)     // Catch: java.io.IOException -> L31
            java.lang.String r0 = "token"
            java.lang.Object r0 = r2.get(r0)     // Catch: java.io.IOException -> L31
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.io.IOException -> L31
            java.lang.String r1 = "auth"
            java.lang.Object r2 = r2.get(r1)     // Catch: java.io.IOException -> L31
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.io.IOException -> L31
            com.google.firebase.database.util.GAuthToken r1 = new com.google.firebase.database.util.GAuthToken     // Catch: java.io.IOException -> L31
            r1.<init>(r0, r2)     // Catch: java.io.IOException -> L31
            return r1
        L31:
            r2 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Failed to parse gauth token"
            r0.<init>(r1, r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.util.GAuthToken.tryParseFromString(java.lang.String):com.google.firebase.database.util.GAuthToken");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String serializeToString() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "gauth|"
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.String r2 = "token"
            java.lang.String r3 = r4.token
            r1.put(r2, r3)
            java.lang.String r2 = "auth"
            java.util.Map<java.lang.String, java.lang.Object> r3 = r4.auth
            r1.put(r2, r3)
            java.lang.String r1 = com.google.firebase.database.util.JsonMapper.serializeJson(r1)     // Catch: java.io.IOException -> L2c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L2c
            r2.<init>(r0)     // Catch: java.io.IOException -> L2c
            java.lang.StringBuilder r0 = r2.append(r1)     // Catch: java.io.IOException -> L2c
            java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> L2c
            return r0
        L2c:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Failed to serialize gauth token"
            r1.<init>(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.util.GAuthToken.serializeToString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String getToken() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.token
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.util.GAuthToken.getToken():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.Map<java.lang.String, java.lang.Object> getAuth() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.String, java.lang.Object> r0 = r1.auth
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.util.GAuthToken.getAuth():java.util.Map");
    }
}
