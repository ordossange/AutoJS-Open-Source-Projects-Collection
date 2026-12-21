package com.google.firebase;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseError {
    public static final int ERROR_ACCOUNT_EXISTS_WITH_DIFFERENT_CREDENTIAL = 17012;
    public static final int ERROR_APP_NOT_AUTHORIZED = 17028;
    public static final int ERROR_CREDENTIAL_ALREADY_IN_USE = 17025;
    public static final int ERROR_CUSTOM_TOKEN_MISMATCH = 17002;
    public static final int ERROR_EMAIL_ALREADY_IN_USE = 17007;
    public static final int ERROR_INTERNAL_ERROR = 17499;
    public static final int ERROR_INVALID_API_KEY = 17023;
    public static final int ERROR_INVALID_CREDENTIAL = 17004;
    public static final int ERROR_INVALID_CUSTOM_TOKEN = 17000;
    public static final int ERROR_INVALID_EMAIL = 17008;
    public static final int ERROR_INVALID_USER_TOKEN = 17017;
    public static final int ERROR_NETWORK_REQUEST_FAILED = 17020;
    public static final int ERROR_NO_SIGNED_IN_USER = 17495;
    public static final int ERROR_NO_SUCH_PROVIDER = 17016;
    public static final int ERROR_OPERATION_NOT_ALLOWED = 17006;
    public static final int ERROR_PROVIDER_ALREADY_LINKED = 17015;
    public static final int ERROR_REQUIRES_RECENT_LOGIN = 17014;
    public static final int ERROR_TOO_MANY_REQUESTS = 17010;
    public static final int ERROR_USER_DISABLED = 17005;
    public static final int ERROR_USER_MISMATCH = 17024;
    public static final int ERROR_USER_NOT_FOUND = 17011;
    public static final int ERROR_USER_TOKEN_EXPIRED = 17021;
    public static final int ERROR_WEAK_PASSWORD = 17026;
    public static final int ERROR_WRONG_PASSWORD = 17009;
    private int errorCode;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public FirebaseError(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.errorCode = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.FirebaseError.<init>(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getErrorCode() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.errorCode
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.FirebaseError.getErrorCode():int");
    }
}
