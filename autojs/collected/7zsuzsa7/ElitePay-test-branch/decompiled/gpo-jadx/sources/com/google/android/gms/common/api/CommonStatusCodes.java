package com.google.android.gms.common.api;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
public class CommonStatusCodes {
    public static final int API_NOT_CONNECTED = 17;
    public static final int CANCELED = 16;
    public static final int CONNECTION_SUSPENDED_DURING_CALL = 20;
    public static final int DEVELOPER_ERROR = 10;
    public static final int ERROR = 13;
    public static final int INTERNAL_ERROR = 8;
    public static final int INTERRUPTED = 14;
    public static final int INVALID_ACCOUNT = 5;
    public static final int NETWORK_ERROR = 7;
    public static final int RECONNECTION_TIMED_OUT = 22;
    public static final int RECONNECTION_TIMED_OUT_DURING_UPDATE = 21;
    public static final int REMOTE_EXCEPTION = 19;
    public static final int RESOLUTION_REQUIRED = 6;

    @Deprecated
    public static final int SERVICE_DISABLED = 3;

    @Deprecated
    public static final int SERVICE_VERSION_UPDATE_REQUIRED = 2;
    public static final int SIGN_IN_REQUIRED = 4;
    public static final int SUCCESS = 0;
    public static final int SUCCESS_CACHE = -1;
    public static final int TIMEOUT = 15;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected CommonStatusCodes() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.CommonStatusCodes.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String getStatusCodeString(int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            switch(r2) {
                case -1: goto L50;
                case 0: goto L4d;
                case 1: goto L8;
                case 2: goto L4a;
                case 3: goto L47;
                case 4: goto L44;
                case 5: goto L41;
                case 6: goto L3e;
                case 7: goto L3b;
                case 8: goto L38;
                case 9: goto L8;
                case 10: goto L35;
                case 11: goto L8;
                case 12: goto L8;
                case 13: goto L32;
                case 14: goto L2f;
                case 15: goto L2c;
                case 16: goto L29;
                case 17: goto L26;
                case 18: goto L23;
                case 19: goto L20;
                case 20: goto L1d;
                case 21: goto L1a;
                case 22: goto L17;
                default: goto L8;
            }
        L8:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "unknown status code: "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
        L17:
            java.lang.String r2 = "RECONNECTION_TIMED_OUT"
            return r2
        L1a:
            java.lang.String r2 = "RECONNECTION_TIMED_OUT_DURING_UPDATE"
            return r2
        L1d:
            java.lang.String r2 = "CONNECTION_SUSPENDED_DURING_CALL"
            return r2
        L20:
            java.lang.String r2 = "REMOTE_EXCEPTION"
            return r2
        L23:
            java.lang.String r2 = "DEAD_CLIENT"
            return r2
        L26:
            java.lang.String r2 = "API_NOT_CONNECTED"
            return r2
        L29:
            java.lang.String r2 = "CANCELED"
            return r2
        L2c:
            java.lang.String r2 = "TIMEOUT"
            return r2
        L2f:
            java.lang.String r2 = "INTERRUPTED"
            return r2
        L32:
            java.lang.String r2 = "ERROR"
            return r2
        L35:
            java.lang.String r2 = "DEVELOPER_ERROR"
            return r2
        L38:
            java.lang.String r2 = "INTERNAL_ERROR"
            return r2
        L3b:
            java.lang.String r2 = "NETWORK_ERROR"
            return r2
        L3e:
            java.lang.String r2 = "RESOLUTION_REQUIRED"
            return r2
        L41:
            java.lang.String r2 = "INVALID_ACCOUNT"
            return r2
        L44:
            java.lang.String r2 = "SIGN_IN_REQUIRED"
            return r2
        L47:
            java.lang.String r2 = "SERVICE_DISABLED"
            return r2
        L4a:
            java.lang.String r2 = "SERVICE_VERSION_UPDATE_REQUIRED"
            return r2
        L4d:
            java.lang.String r2 = "SUCCESS"
            return r2
        L50:
            java.lang.String r2 = "SUCCESS_CACHE"
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.CommonStatusCodes.getStatusCodeString(int):java.lang.String");
    }
}
