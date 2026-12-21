package retrofit2.converter.gson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes2.dex */
final class GsonRequestBodyConverter<T> implements Converter<T, RequestBody> {
    private static final MediaType MEDIA_TYPE;
    private static final Charset UTF_8;
    private final TypeAdapter<T> adapter;
    private final Gson gson;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // retrofit2.Converter
    public /* bridge */ /* synthetic */ okhttp3.RequestBody convert(java.lang.Object r2) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.RequestBody r2 = r1.convert2(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.converter.gson.GsonRequestBodyConverter.convert(java.lang.Object):java.lang.Object");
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
            java.lang.String r0 = "application/json; charset=UTF-8"
            okhttp3.MediaType r0 = okhttp3.MediaType.parse(r0)
            retrofit2.converter.gson.GsonRequestBodyConverter.MEDIA_TYPE = r0
            java.lang.String r0 = "UTF-8"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            retrofit2.converter.gson.GsonRequestBodyConverter.UTF_8 = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.converter.gson.GsonRequestBodyConverter.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    GsonRequestBodyConverter(com.google.gson.Gson r2, com.google.gson.TypeAdapter<T> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.gson = r2
            r1.adapter = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.converter.gson.GsonRequestBodyConverter.<init>(com.google.gson.Gson, com.google.gson.TypeAdapter):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // retrofit2.Converter
    /* JADX INFO: renamed from: convert, reason: avoid collision after fix types in other method */
    public okhttp3.RequestBody convert2(T r5) throws java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okio.Buffer r0 = new okio.Buffer
            r0.<init>()
            java.io.OutputStreamWriter r1 = new java.io.OutputStreamWriter
            java.io.OutputStream r2 = r0.outputStream()
            java.nio.charset.Charset r3 = retrofit2.converter.gson.GsonRequestBodyConverter.UTF_8
            r1.<init>(r2, r3)
            com.google.gson.Gson r2 = r4.gson
            com.google.gson.stream.JsonWriter r1 = r2.newJsonWriter(r1)
            com.google.gson.TypeAdapter<T> r2 = r4.adapter
            r2.write(r1, r5)
            r1.close()
            okhttp3.MediaType r5 = retrofit2.converter.gson.GsonRequestBodyConverter.MEDIA_TYPE
            okio.ByteString r0 = r0.readByteString()
            okhttp3.RequestBody r5 = okhttp3.RequestBody.create(r5, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.converter.gson.GsonRequestBodyConverter.convert2(java.lang.Object):okhttp3.RequestBody");
    }
}
