package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class MapTypeAdapterFactory implements TypeAdapterFactory {
    final boolean complexMapKeySerialization;
    private final ConstructorConstructor constructorConstructor;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public MapTypeAdapterFactory(com.google.gson.internal.ConstructorConstructor r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.constructorConstructor = r2
            r1.complexMapKeySerialization = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.MapTypeAdapterFactory.<init>(com.google.gson.internal.ConstructorConstructor, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.gson.TypeAdapterFactory
    public <T> com.google.gson.TypeAdapter<T> create(com.google.gson.Gson r12, com.google.gson.reflect.TypeToken<T> r13) {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.reflect.Type r0 = r13.getType()
            java.lang.Class r1 = r13.getRawType()
            java.lang.Class<java.util.Map> r2 = java.util.Map.class
            boolean r1 = r2.isAssignableFrom(r1)
            if (r1 != 0) goto L17
            r12 = 0
            return r12
        L17:
            java.lang.Class r1 = com.google.gson.internal.C$Gson$Types.getRawType(r0)
            java.lang.reflect.Type[] r0 = com.google.gson.internal.C$Gson$Types.getMapKeyAndValueTypes(r0, r1)
            r1 = 0
            r2 = r0[r1]
            com.google.gson.TypeAdapter r7 = r11.getKeyAdapter(r12, r2)
            r2 = 1
            r3 = r0[r2]
            com.google.gson.reflect.TypeToken r3 = com.google.gson.reflect.TypeToken.get(r3)
            com.google.gson.TypeAdapter r9 = r12.getAdapter(r3)
            com.google.gson.internal.ConstructorConstructor r3 = r11.constructorConstructor
            com.google.gson.internal.ObjectConstructor r10 = r3.get(r13)
            com.google.gson.internal.bind.MapTypeAdapterFactory$Adapter r13 = new com.google.gson.internal.bind.MapTypeAdapterFactory$Adapter
            r6 = r0[r1]
            r8 = r0[r2]
            r3 = r13
            r4 = r11
            r5 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.MapTypeAdapterFactory.create(com.google.gson.Gson, com.google.gson.reflect.TypeToken):com.google.gson.TypeAdapter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.gson.TypeAdapter<?> getKeyAdapter(com.google.gson.Gson r2, java.lang.reflect.Type r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class r0 = java.lang.Boolean.TYPE
            if (r3 == r0) goto L17
            java.lang.Class<java.lang.Boolean> r0 = java.lang.Boolean.class
            if (r3 != r0) goto Le
            goto L17
        Le:
            com.google.gson.reflect.TypeToken r3 = com.google.gson.reflect.TypeToken.get(r3)
            com.google.gson.TypeAdapter r2 = r2.getAdapter(r3)
            goto L19
        L17:
            com.google.gson.TypeAdapter<java.lang.Boolean> r2 = com.google.gson.internal.bind.TypeAdapters.BOOLEAN_AS_STRING
        L19:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.MapTypeAdapterFactory.getKeyAdapter(com.google.gson.Gson, java.lang.reflect.Type):com.google.gson.TypeAdapter");
    }

    private final class Adapter<K, V> extends TypeAdapter<Map<K, V>> {
        private final ObjectConstructor<? extends Map<K, V>> constructor;
        private final TypeAdapter<K> keyTypeAdapter;
        final /* synthetic */ MapTypeAdapterFactory this$0;
        private final TypeAdapter<V> valueTypeAdapter;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.gson.TypeAdapter
        public /* bridge */ /* synthetic */ java.lang.Object read(com.google.gson.stream.JsonReader r2) throws java.io.IOException {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Map r2 = r1.read(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.MapTypeAdapterFactory.Adapter.read(com.google.gson.stream.JsonReader):java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.gson.TypeAdapter
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r2, java.lang.Object r3) throws java.io.IOException {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Map r3 = (java.util.Map) r3
                r1.write(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.MapTypeAdapterFactory.Adapter.write(com.google.gson.stream.JsonWriter, java.lang.Object):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Adapter(com.google.gson.internal.bind.MapTypeAdapterFactory r2, com.google.gson.Gson r3, java.lang.reflect.Type r4, com.google.gson.TypeAdapter<K> r5, java.lang.reflect.Type r6, com.google.gson.TypeAdapter<V> r7, com.google.gson.internal.ObjectConstructor<? extends java.util.Map<K, V>> r8) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.<init>()
                com.google.gson.internal.bind.TypeAdapterRuntimeTypeWrapper r2 = new com.google.gson.internal.bind.TypeAdapterRuntimeTypeWrapper
                r2.<init>(r3, r5, r4)
                r1.keyTypeAdapter = r2
                com.google.gson.internal.bind.TypeAdapterRuntimeTypeWrapper r2 = new com.google.gson.internal.bind.TypeAdapterRuntimeTypeWrapper
                r2.<init>(r3, r7, r6)
                r1.valueTypeAdapter = r2
                r1.constructor = r8
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.MapTypeAdapterFactory.Adapter.<init>(com.google.gson.internal.bind.MapTypeAdapterFactory, com.google.gson.Gson, java.lang.reflect.Type, com.google.gson.TypeAdapter, java.lang.reflect.Type, com.google.gson.TypeAdapter, com.google.gson.internal.ObjectConstructor):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.gson.TypeAdapter
        public java.util.Map<K, V> read(com.google.gson.stream.JsonReader r5) throws java.io.IOException {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.gson.stream.JsonToken r0 = r5.peek()
                com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.NULL
                if (r0 != r1) goto L12
                r5.nextNull()
                r5 = 0
                return r5
            L12:
                com.google.gson.internal.ObjectConstructor<? extends java.util.Map<K, V>> r1 = r4.constructor
                java.lang.Object r1 = r1.construct()
                java.util.Map r1 = (java.util.Map) r1
                com.google.gson.stream.JsonToken r2 = com.google.gson.stream.JsonToken.BEGIN_ARRAY
                java.lang.String r3 = "duplicate key: "
                if (r0 != r2) goto L59
                r5.beginArray()
            L23:
                boolean r0 = r5.hasNext()
                if (r0 == 0) goto L55
                r5.beginArray()
                com.google.gson.TypeAdapter<K> r0 = r4.keyTypeAdapter
                java.lang.Object r0 = r0.read(r5)
                com.google.gson.TypeAdapter<V> r2 = r4.valueTypeAdapter
                java.lang.Object r2 = r2.read(r5)
                java.lang.Object r2 = r1.put(r0, r2)
                if (r2 != 0) goto L42
                r5.endArray()
                goto L23
            L42:
                com.google.gson.JsonSyntaxException r5 = new com.google.gson.JsonSyntaxException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>(r3)
                java.lang.StringBuilder r0 = r1.append(r0)
                java.lang.String r0 = r0.toString()
                r5.<init>(r0)
                throw r5
            L55:
                r5.endArray()
                goto L90
            L59:
                r5.beginObject()
            L5c:
                boolean r0 = r5.hasNext()
                if (r0 == 0) goto L8d
                com.google.gson.internal.JsonReaderInternalAccess r0 = com.google.gson.internal.JsonReaderInternalAccess.INSTANCE
                r0.promoteNameToValue(r5)
                com.google.gson.TypeAdapter<K> r0 = r4.keyTypeAdapter
                java.lang.Object r0 = r0.read(r5)
                com.google.gson.TypeAdapter<V> r2 = r4.valueTypeAdapter
                java.lang.Object r2 = r2.read(r5)
                java.lang.Object r2 = r1.put(r0, r2)
                if (r2 != 0) goto L7a
                goto L5c
            L7a:
                com.google.gson.JsonSyntaxException r5 = new com.google.gson.JsonSyntaxException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>(r3)
                java.lang.StringBuilder r0 = r1.append(r0)
                java.lang.String r0 = r0.toString()
                r5.<init>(r0)
                throw r5
            L8d:
                r5.endObject()
            L90:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.MapTypeAdapterFactory.Adapter.read(com.google.gson.stream.JsonReader):java.util.Map");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void write(com.google.gson.stream.JsonWriter r8, java.util.Map<K, V> r9) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 223
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.MapTypeAdapterFactory.Adapter.write(com.google.gson.stream.JsonWriter, java.util.Map):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private java.lang.String keyToString(com.google.gson.JsonElement r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r2.isJsonPrimitive()
                if (r0 == 0) goto L3e
                com.google.gson.JsonPrimitive r2 = r2.getAsJsonPrimitive()
                boolean r0 = r2.isNumber()
                if (r0 == 0) goto L1e
                java.lang.Number r2 = r2.getAsNumber()
                java.lang.String r2 = java.lang.String.valueOf(r2)
                return r2
            L1e:
                boolean r0 = r2.isBoolean()
                if (r0 == 0) goto L2d
                boolean r2 = r2.getAsBoolean()
                java.lang.String r2 = java.lang.Boolean.toString(r2)
                return r2
            L2d:
                boolean r0 = r2.isString()
                if (r0 == 0) goto L38
                java.lang.String r2 = r2.getAsString()
                return r2
            L38:
                java.lang.AssertionError r2 = new java.lang.AssertionError
                r2.<init>()
                throw r2
            L3e:
                boolean r2 = r2.isJsonNull()
                if (r2 == 0) goto L47
                java.lang.String r2 = "null"
                return r2
            L47:
                java.lang.AssertionError r2 = new java.lang.AssertionError
                r2.<init>()
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.MapTypeAdapterFactory.Adapter.keyToString(com.google.gson.JsonElement):java.lang.String");
        }
    }
}
