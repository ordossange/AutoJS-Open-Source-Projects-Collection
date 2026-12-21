package vUK9P3.x7n5I1.bWqvP0.nUVKb9;

/* JADX INFO: loaded from: classes2.dex */
public class zrTvG1 {
    private static final int BAD_GATEWAY = 502;
    private static final int FORBIDDEN = 403;
    private static final int GATEWAY_TIMEOUT = 504;
    private static final int INTERNAL_SERVER_ERROR = 500;
    private static final int NOT_FOUND = 404;
    private static final int REQUEST_TIMEOUT = 408;
    private static final int SERVICE_UNAVAILABLE = 503;
    private static final int UNAUTHORIZED = 401;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zrTvG1() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.nUVKb9.zrTvG1.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.x7n5I1.bWqvP0.nUVKb9.bv8iA8 handleException(java.lang.Throwable r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3 instanceof retrofit2.HttpException
            if (r0 == 0) goto L20
            r0 = r3
            retrofit2.HttpException r0 = (retrofit2.HttpException) r0
            vUK9P3.x7n5I1.bWqvP0.nUVKb9.bv8iA8 r1 = new vUK9P3.x7n5I1.bWqvP0.nUVKb9.bv8iA8
            r2 = 1003(0x3eb, float:1.406E-42)
            r1.<init>(r3, r2)
            r0.code()
            java.lang.String r3 = "DDrn"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r1.setDisplayMessage(r3)
            return r1
        L20:
            boolean r0 = r3 instanceof vUK9P3.x7n5I1.bWqvP0.nUVKb9.pz3ZI7
            if (r0 == 0) goto L37
            vUK9P3.x7n5I1.bWqvP0.nUVKb9.pz3ZI7 r3 = (vUK9P3.x7n5I1.bWqvP0.nUVKb9.pz3ZI7) r3
            vUK9P3.x7n5I1.bWqvP0.nUVKb9.bv8iA8 r0 = new vUK9P3.x7n5I1.bWqvP0.nUVKb9.bv8iA8
            int r1 = r3.getCode()
            r0.<init>(r3, r1)
            java.lang.String r3 = r3.getMsg()
            r0.setDisplayMessage(r3)
            return r0
        L37:
            boolean r0 = r3 instanceof com.google.gson.JsonParseException
            if (r0 != 0) goto L6a
            boolean r0 = r3 instanceof org.json.JSONException
            if (r0 != 0) goto L6a
            boolean r0 = r3 instanceof java.text.ParseException
            if (r0 == 0) goto L44
            goto L6a
        L44:
            boolean r0 = r3 instanceof java.net.ConnectException
            if (r0 == 0) goto L59
            vUK9P3.x7n5I1.bWqvP0.nUVKb9.bv8iA8 r0 = new vUK9P3.x7n5I1.bWqvP0.nUVKb9.bv8iA8
            r1 = 1002(0x3ea, float:1.404E-42)
            r0.<init>(r3, r1)
            java.lang.String r3 = "DDrD"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r0.setDisplayMessage(r3)
            return r0
        L59:
            vUK9P3.x7n5I1.bWqvP0.nUVKb9.bv8iA8 r0 = new vUK9P3.x7n5I1.bWqvP0.nUVKb9.bv8iA8
            r1 = 1000(0x3e8, float:1.401E-42)
            r0.<init>(r3, r1)
            java.lang.String r3 = "DDr7"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r0.setDisplayMessage(r3)
            return r0
        L6a:
            vUK9P3.x7n5I1.bWqvP0.nUVKb9.bv8iA8 r0 = new vUK9P3.x7n5I1.bWqvP0.nUVKb9.bv8iA8
            r1 = 1001(0x3e9, float:1.403E-42)
            r0.<init>(r3, r1)
            java.lang.String r3 = "DDr8"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r0.setDisplayMessage(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.nUVKb9.zrTvG1.handleException(java.lang.Throwable):vUK9P3.x7n5I1.bWqvP0.nUVKb9.bv8iA8");
    }
}
