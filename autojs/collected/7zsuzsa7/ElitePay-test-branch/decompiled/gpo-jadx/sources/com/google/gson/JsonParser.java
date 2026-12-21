package com.google.gson;

/* JADX INFO: loaded from: classes.dex */
public final class JsonParser {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public JsonParser() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.JsonParser.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.gson.JsonElement parse(java.lang.String r2) throws com.google.gson.JsonSyntaxException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.StringReader r0 = new java.io.StringReader
            r0.<init>(r2)
            com.google.gson.JsonElement r2 = r1.parse(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.JsonParser.parse(java.lang.String):com.google.gson.JsonElement");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.gson.JsonElement parse(java.io.Reader r3) throws com.google.gson.JsonIOException, com.google.gson.JsonSyntaxException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.gson.stream.JsonReader r0 = new com.google.gson.stream.JsonReader     // Catch: java.lang.NumberFormatException -> L26 java.io.IOException -> L2d com.google.gson.stream.MalformedJsonException -> L34
            r0.<init>(r3)     // Catch: java.lang.NumberFormatException -> L26 java.io.IOException -> L2d com.google.gson.stream.MalformedJsonException -> L34
            com.google.gson.JsonElement r3 = r2.parse(r0)     // Catch: java.lang.NumberFormatException -> L26 java.io.IOException -> L2d com.google.gson.stream.MalformedJsonException -> L34
            boolean r1 = r3.isJsonNull()     // Catch: java.lang.NumberFormatException -> L26 java.io.IOException -> L2d com.google.gson.stream.MalformedJsonException -> L34
            if (r1 != 0) goto L25
            com.google.gson.stream.JsonToken r0 = r0.peek()     // Catch: java.lang.NumberFormatException -> L26 java.io.IOException -> L2d com.google.gson.stream.MalformedJsonException -> L34
            com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.END_DOCUMENT     // Catch: java.lang.NumberFormatException -> L26 java.io.IOException -> L2d com.google.gson.stream.MalformedJsonException -> L34
            if (r0 != r1) goto L1d
            goto L25
        L1d:
            com.google.gson.JsonSyntaxException r3 = new com.google.gson.JsonSyntaxException     // Catch: java.lang.NumberFormatException -> L26 java.io.IOException -> L2d com.google.gson.stream.MalformedJsonException -> L34
            java.lang.String r0 = "Did not consume the entire document."
            r3.<init>(r0)     // Catch: java.lang.NumberFormatException -> L26 java.io.IOException -> L2d com.google.gson.stream.MalformedJsonException -> L34
            throw r3     // Catch: java.lang.NumberFormatException -> L26 java.io.IOException -> L2d com.google.gson.stream.MalformedJsonException -> L34
        L25:
            return r3
        L26:
            r3 = move-exception
            com.google.gson.JsonSyntaxException r0 = new com.google.gson.JsonSyntaxException
            r0.<init>(r3)
            throw r0
        L2d:
            r3 = move-exception
            com.google.gson.JsonIOException r0 = new com.google.gson.JsonIOException
            r0.<init>(r3)
            throw r0
        L34:
            r3 = move-exception
            com.google.gson.JsonSyntaxException r0 = new com.google.gson.JsonSyntaxException
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.JsonParser.parse(java.io.Reader):com.google.gson.JsonElement");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.gson.JsonElement parse(com.google.gson.stream.JsonReader r7) throws com.google.gson.JsonIOException, com.google.gson.JsonSyntaxException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = " to Json"
            java.lang.String r1 = "Failed parsing JSON source: "
            boolean r2 = r7.isLenient()
            r3 = 1
            r7.setLenient(r3)
            com.google.gson.JsonElement r0 = com.google.gson.internal.Streams.parse(r7)     // Catch: java.lang.Throwable -> L19 java.lang.OutOfMemoryError -> L1b java.lang.StackOverflowError -> L33
            r7.setLenient(r2)
            return r0
        L19:
            r0 = move-exception
            goto L4b
        L1b:
            r3 = move-exception
            com.google.gson.JsonParseException r4 = new com.google.gson.JsonParseException     // Catch: java.lang.Throwable -> L19
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L19
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L19
            java.lang.StringBuilder r1 = r5.append(r7)     // Catch: java.lang.Throwable -> L19
            java.lang.StringBuilder r0 = r1.append(r0)     // Catch: java.lang.Throwable -> L19
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L19
            r4.<init>(r0, r3)     // Catch: java.lang.Throwable -> L19
            throw r4     // Catch: java.lang.Throwable -> L19
        L33:
            r3 = move-exception
            com.google.gson.JsonParseException r4 = new com.google.gson.JsonParseException     // Catch: java.lang.Throwable -> L19
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L19
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L19
            java.lang.StringBuilder r1 = r5.append(r7)     // Catch: java.lang.Throwable -> L19
            java.lang.StringBuilder r0 = r1.append(r0)     // Catch: java.lang.Throwable -> L19
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L19
            r4.<init>(r0, r3)     // Catch: java.lang.Throwable -> L19
            throw r4     // Catch: java.lang.Throwable -> L19
        L4b:
            r7.setLenient(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.JsonParser.parse(com.google.gson.stream.JsonReader):com.google.gson.JsonElement");
    }
}
