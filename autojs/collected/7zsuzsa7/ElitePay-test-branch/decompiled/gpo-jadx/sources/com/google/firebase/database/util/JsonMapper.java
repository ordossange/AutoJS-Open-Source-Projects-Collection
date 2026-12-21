package com.google.firebase.database.util;

/* JADX INFO: loaded from: classes.dex */
public class JsonMapper {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public JsonMapper() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.util.JsonMapper.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String serializeJson(java.util.Map<java.lang.String, java.lang.Object> r1) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = serializeJsonValue(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.util.JsonMapper.serializeJson(java.util.Map):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String serializeJsonValue(java.lang.Object r2) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto La
            java.lang.String r2 = "null"
            return r2
        La:
            boolean r0 = r2 instanceof java.lang.String
            if (r0 == 0) goto L15
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = org.json.JSONObject.quote(r2)
            return r2
        L15:
            boolean r0 = r2 instanceof java.lang.Number
            if (r0 == 0) goto L29
            java.lang.Number r2 = (java.lang.Number) r2     // Catch: org.json.JSONException -> L20
            java.lang.String r2 = org.json.JSONObject.numberToString(r2)     // Catch: org.json.JSONException -> L20
            return r2
        L20:
            r2 = move-exception
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "Could not serialize number"
            r0.<init>(r1, r2)
            throw r0
        L29:
            boolean r0 = r2 instanceof java.lang.Boolean
            if (r0 == 0) goto L3b
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L38
            java.lang.String r2 = "true"
            goto L3a
        L38:
            java.lang.String r2 = "false"
        L3a:
            return r2
        L3b:
            org.json.JSONStringer r0 = new org.json.JSONStringer     // Catch: org.json.JSONException -> L48
            r0.<init>()     // Catch: org.json.JSONException -> L48
            serializeJsonValue(r2, r0)     // Catch: org.json.JSONException -> L48
            java.lang.String r2 = r0.toString()     // Catch: org.json.JSONException -> L48
            return r2
        L48:
            r2 = move-exception
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "Failed to serialize JSON"
            r0.<init>(r1, r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.util.JsonMapper.serializeJsonValue(java.lang.Object):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void serializeJsonValue(java.lang.Object r2, org.json.JSONStringer r3) throws java.io.IOException, org.json.JSONException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2 instanceof java.util.Map
            if (r0 == 0) goto L37
            r3.object()
            java.util.Map r2 = (java.util.Map) r2
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L16:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L33
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            r3.key(r1)
            java.lang.Object r0 = r0.getValue()
            serializeJsonValue(r0, r3)
            goto L16
        L33:
            r3.endObject()
            goto L59
        L37:
            boolean r0 = r2 instanceof java.util.Collection
            if (r0 == 0) goto L56
            java.util.Collection r2 = (java.util.Collection) r2
            r3.array()
            java.util.Iterator r2 = r2.iterator()
        L44:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L52
            java.lang.Object r0 = r2.next()
            serializeJsonValue(r0, r3)
            goto L44
        L52:
            r3.endArray()
            goto L59
        L56:
            r3.value(r2)
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.util.JsonMapper.serializeJsonValue(java.lang.Object, org.json.JSONStringer):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.util.Map<java.lang.String, java.lang.Object> parseJson(java.lang.String r1) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> Lf
            r0.<init>(r1)     // Catch: org.json.JSONException -> Lf
            java.util.Map r1 = unwrapJsonObject(r0)     // Catch: org.json.JSONException -> Lf
            return r1
        Lf:
            r1 = move-exception
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.util.JsonMapper.parseJson(java.lang.String):java.util.Map");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.Object parseJsonValue(java.lang.String r1) throws java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.json.JSONTokener r0 = new org.json.JSONTokener     // Catch: org.json.JSONException -> L13
            r0.<init>(r1)     // Catch: org.json.JSONException -> L13
            java.lang.Object r1 = r0.nextValue()     // Catch: org.json.JSONException -> L13
            java.lang.Object r1 = unwrapJson(r1)     // Catch: org.json.JSONException -> L13
            return r1
        L13:
            r1 = move-exception
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.util.JsonMapper.parseJsonValue(java.lang.String):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.Map<java.lang.String, java.lang.Object> unwrapJsonObject(org.json.JSONObject r4) throws org.json.JSONException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap r0 = new java.util.HashMap
            int r1 = r4.length()
            r0.<init>(r1)
            java.util.Iterator r1 = r4.keys()
        L12:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2a
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r4.get(r2)
            java.lang.Object r3 = unwrapJson(r3)
            r0.put(r2, r3)
            goto L12
        L2a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.util.JsonMapper.unwrapJsonObject(org.json.JSONObject):java.util.Map");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.List<java.lang.Object> unwrapJsonArray(org.json.JSONArray r3) throws org.json.JSONException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r3.length()
            r0.<init>(r1)
            r1 = 0
        Lf:
            int r2 = r3.length()
            if (r1 >= r2) goto L23
            java.lang.Object r2 = r3.get(r1)
            java.lang.Object r2 = unwrapJson(r2)
            r0.add(r2)
            int r1 = r1 + 1
            goto Lf
        L23:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.util.JsonMapper.unwrapJsonArray(org.json.JSONArray):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.Object unwrapJson(java.lang.Object r1) throws org.json.JSONException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1 instanceof org.json.JSONObject
            if (r0 == 0) goto L10
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            java.util.Map r1 = unwrapJsonObject(r1)
            return r1
        L10:
            boolean r0 = r1 instanceof org.json.JSONArray
            if (r0 == 0) goto L1b
            org.json.JSONArray r1 = (org.json.JSONArray) r1
            java.util.List r1 = unwrapJsonArray(r1)
            return r1
        L1b:
            java.lang.Object r0 = org.json.JSONObject.NULL
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L24
            r1 = 0
        L24:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.util.JsonMapper.unwrapJson(java.lang.Object):java.lang.Object");
    }
}
