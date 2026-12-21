package vUK9P3.x7n5I1.bWqvP0.xeE7L2.aWidq4;

import com.google.gson.TypeAdapter;
import okhttp3.ResponseBody;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes2.dex */
final class oDx1U7<T> implements Converter<ResponseBody, Object> {
    private final TypeAdapter<T> adapter;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    oDx1U7(com.google.gson.TypeAdapter<T> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.adapter = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.aWidq4.oDx1U7.<init>(com.google.gson.TypeAdapter):void");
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
    public /* bridge */ /* synthetic */ java.lang.Object convert(okhttp3.ResponseBody r2) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.ResponseBody r2 = (okhttp3.ResponseBody) r2
            java.lang.Object r2 = r1.convert2(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.aWidq4.oDx1U7.convert(java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: convert, reason: avoid collision after fix types in other method */
    public java.lang.Object convert2(okhttp3.ResponseBody r4) throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.gson.TypeAdapter<T> r0 = r3.adapter     // Catch: java.lang.Throwable -> L3d
            java.io.Reader r1 = r4.charStream()     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r0 = r0.fromJson(r1)     // Catch: java.lang.Throwable -> L3d
            vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.iQXGi0 r0 = (vUK9P3.x7n5I1.bWqvP0.xeE7L2.qHTYW2.iQXGi0) r0     // Catch: java.lang.Throwable -> L3d
            int r1 = r0.getStatus()     // Catch: java.lang.Throwable -> L3d
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 != r2) goto L2f
            java.lang.Object r1 = r0.getData()     // Catch: java.lang.Throwable -> L3d
            if (r1 == 0) goto L27
            java.lang.Object r0 = r0.getData()     // Catch: java.lang.Throwable -> L3d
            r4.close()
            return r0
        L27:
            java.lang.String r0 = r0.getCode()     // Catch: java.lang.Throwable -> L3d
            r4.close()
            return r0
        L2f:
            vUK9P3.x7n5I1.bWqvP0.xeE7L2.nUVKb9.sorno4 r1 = new vUK9P3.x7n5I1.bWqvP0.xeE7L2.nUVKb9.sorno4     // Catch: java.lang.Throwable -> L3d
            java.lang.String r2 = r0.getCode()     // Catch: java.lang.Throwable -> L3d
            java.lang.String r0 = r0.getMsg()     // Catch: java.lang.Throwable -> L3d
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> L3d
            throw r1     // Catch: java.lang.Throwable -> L3d
        L3d:
            r0 = move-exception
            r4.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.xeE7L2.aWidq4.oDx1U7.convert2(okhttp3.ResponseBody):java.lang.Object");
    }
}
