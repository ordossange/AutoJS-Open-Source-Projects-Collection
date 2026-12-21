package vUK9P3.x7n5I1.bWqvP0.zQOAa7;

import ucu082.tv5zP4.jH2Jx5;

/* JADX INFO: loaded from: classes2.dex */
public class yV6E91 {
    private static final String HMAC_SHA1_ALGORITHM = jH2Jx5.s7Rg00("nPJ");
    private static final String TAG = jH2Jx5.s7Rg00("nP4");

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public yV6E91() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.zQOAa7.yV6E91.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String hFZUE1(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "MD5"
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)     // Catch: java.security.NoSuchAlgorithmException -> L1b
            byte[] r1 = r1.getBytes()     // Catch: java.security.NoSuchAlgorithmException -> L1b
            r0.update(r1)     // Catch: java.security.NoSuchAlgorithmException -> L1b
            byte[] r1 = r0.digest()     // Catch: java.security.NoSuchAlgorithmException -> L1b
            java.lang.String r1 = vUK9P3.x7n5I1.bWqvP0.zQOAa7.zeyQU8.fvwXl2(r1)     // Catch: java.security.NoSuchAlgorithmException -> L1b
            return r1
        L1b:
            java.lang.String r1 = "nPR"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.zQOAa7.yV6E91.hFZUE1(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String nQi3Z9(java.lang.String r2, java.lang.String r3) throws java.security.SignatureException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nPw"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            javax.crypto.spec.SecretKeySpec r1 = new javax.crypto.spec.SecretKeySpec     // Catch: java.lang.Exception -> L28
            byte[] r3 = r3.getBytes()     // Catch: java.lang.Exception -> L28
            r1.<init>(r3, r0)     // Catch: java.lang.Exception -> L28
            javax.crypto.Mac r3 = javax.crypto.Mac.getInstance(r0)     // Catch: java.lang.Exception -> L28
            r3.init(r1)     // Catch: java.lang.Exception -> L28
            byte[] r2 = r2.getBytes()     // Catch: java.lang.Exception -> L28
            byte[] r2 = r3.doFinal(r2)     // Catch: java.lang.Exception -> L28
            java.lang.String r2 = vUK9P3.x7n5I1.bWqvP0.zQOAa7.zeyQU8.fvwXl2(r2)     // Catch: java.lang.Exception -> L28
            return r2
        L28:
            r2 = move-exception
            java.security.SignatureException r3 = new java.security.SignatureException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "nP1"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.<init>(r1)
            java.lang.String r2 = r2.getMessage()
            java.lang.StringBuilder r2 = r0.append(r2)
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.zQOAa7.yV6E91.nQi3Z9(java.lang.String, java.lang.String):java.lang.String");
    }
}
