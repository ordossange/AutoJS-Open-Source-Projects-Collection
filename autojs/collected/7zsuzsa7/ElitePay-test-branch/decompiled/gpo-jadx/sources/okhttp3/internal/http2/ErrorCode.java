package okhttp3.internal.http2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class ErrorCode {
    private static final /* synthetic */ ErrorCode[] $VALUES;
    public static final ErrorCode CANCEL;
    public static final ErrorCode FLOW_CONTROL_ERROR;
    public static final ErrorCode INTERNAL_ERROR;
    public static final ErrorCode NO_ERROR;
    public static final ErrorCode PROTOCOL_ERROR;
    public static final ErrorCode REFUSED_STREAM;
    public final int httpCode;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static okhttp3.internal.http2.ErrorCode valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<okhttp3.internal.http2.ErrorCode> r0 = okhttp3.internal.http2.ErrorCode.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            okhttp3.internal.http2.ErrorCode r1 = (okhttp3.internal.http2.ErrorCode) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.ErrorCode.valueOf(java.lang.String):okhttp3.internal.http2.ErrorCode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static okhttp3.internal.http2.ErrorCode[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.http2.ErrorCode[] r0 = okhttp3.internal.http2.ErrorCode.$VALUES
            java.lang.Object r0 = r0.clone()
            okhttp3.internal.http2.ErrorCode[] r0 = (okhttp3.internal.http2.ErrorCode[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.ErrorCode.values():okhttp3.internal.http2.ErrorCode[]");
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
            okhttp3.internal.http2.ErrorCode r0 = new okhttp3.internal.http2.ErrorCode
            java.lang.String r1 = "NO_ERROR"
            r2 = 0
            r0.<init>(r1, r2, r2)
            okhttp3.internal.http2.ErrorCode.NO_ERROR = r0
            okhttp3.internal.http2.ErrorCode r1 = new okhttp3.internal.http2.ErrorCode
            java.lang.String r2 = "PROTOCOL_ERROR"
            r3 = 1
            r1.<init>(r2, r3, r3)
            okhttp3.internal.http2.ErrorCode.PROTOCOL_ERROR = r1
            okhttp3.internal.http2.ErrorCode r2 = new okhttp3.internal.http2.ErrorCode
            java.lang.String r3 = "INTERNAL_ERROR"
            r4 = 2
            r2.<init>(r3, r4, r4)
            okhttp3.internal.http2.ErrorCode.INTERNAL_ERROR = r2
            okhttp3.internal.http2.ErrorCode r3 = new okhttp3.internal.http2.ErrorCode
            java.lang.String r4 = "FLOW_CONTROL_ERROR"
            r5 = 3
            r3.<init>(r4, r5, r5)
            okhttp3.internal.http2.ErrorCode.FLOW_CONTROL_ERROR = r3
            okhttp3.internal.http2.ErrorCode r4 = new okhttp3.internal.http2.ErrorCode
            r5 = 4
            r6 = 7
            java.lang.String r7 = "REFUSED_STREAM"
            r4.<init>(r7, r5, r6)
            okhttp3.internal.http2.ErrorCode.REFUSED_STREAM = r4
            okhttp3.internal.http2.ErrorCode r5 = new okhttp3.internal.http2.ErrorCode
            r6 = 5
            r7 = 8
            java.lang.String r8 = "CANCEL"
            r5.<init>(r8, r6, r7)
            okhttp3.internal.http2.ErrorCode.CANCEL = r5
            okhttp3.internal.http2.ErrorCode[] r0 = new okhttp3.internal.http2.ErrorCode[]{r0, r1, r2, r3, r4, r5}
            okhttp3.internal.http2.ErrorCode.$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.ErrorCode.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private ErrorCode(java.lang.String r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            r1.httpCode = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.ErrorCode.<init>(java.lang.String, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static okhttp3.internal.http2.ErrorCode fromHttp2(int r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.internal.http2.ErrorCode[] r0 = values()
            int r1 = r0.length
            r2 = 0
        Lb:
            if (r2 >= r1) goto L17
            r3 = r0[r2]
            int r4 = r3.httpCode
            if (r4 != r5) goto L14
            return r3
        L14:
            int r2 = r2 + 1
            goto Lb
        L17:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.ErrorCode.fromHttp2(int):okhttp3.internal.http2.ErrorCode");
    }
}
