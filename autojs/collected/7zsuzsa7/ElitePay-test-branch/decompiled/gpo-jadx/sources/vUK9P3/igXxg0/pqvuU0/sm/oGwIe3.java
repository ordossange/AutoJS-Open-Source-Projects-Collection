package vUK9P3.igXxg0.pqvuU0.sm;

/* JADX INFO: loaded from: classes2.dex */
public class oGwIe3 {
    private boolean hexString;
    private String iv;
    private String secretKey;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public oGwIe3() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.lang.String r0 = "DnaS"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r1.secretKey = r0
            r1.iv = r0
            r0 = 0
            r1.hexString = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.oGwIe3.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String decryptData_CBC(java.lang.String r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.igXxg0.pqvuU0.sm.saDho4 r0 = new vUK9P3.igXxg0.pqvuU0.sm.saDho4     // Catch: java.lang.Exception -> L45
            r0.<init>()     // Catch: java.lang.Exception -> L45
            r1 = 1
            r0.isPadding = r1     // Catch: java.lang.Exception -> L45
            r1 = 0
            r0.mode = r1     // Catch: java.lang.Exception -> L45
            boolean r1 = r4.hexString     // Catch: java.lang.Exception -> L45
            if (r1 == 0) goto L21
            java.lang.String r1 = r4.secretKey     // Catch: java.lang.Exception -> L45
            byte[] r1 = vUK9P3.igXxg0.pqvuU0.sm.c20ZT1.kDMWh5(r1)     // Catch: java.lang.Exception -> L45
            java.lang.String r2 = r4.iv     // Catch: java.lang.Exception -> L45
            byte[] r2 = vUK9P3.igXxg0.pqvuU0.sm.c20ZT1.kDMWh5(r2)     // Catch: java.lang.Exception -> L45
            goto L2d
        L21:
            java.lang.String r1 = r4.secretKey     // Catch: java.lang.Exception -> L45
            byte[] r1 = r1.getBytes()     // Catch: java.lang.Exception -> L45
            java.lang.String r2 = r4.iv     // Catch: java.lang.Exception -> L45
            byte[] r2 = r2.getBytes()     // Catch: java.lang.Exception -> L45
        L2d:
            vUK9P3.igXxg0.pqvuU0.sm.nZ1J30 r3 = new vUK9P3.igXxg0.pqvuU0.sm.nZ1J30     // Catch: java.lang.Exception -> L45
            r3.<init>()     // Catch: java.lang.Exception -> L45
            r3.sm4_setkey_dec(r0, r1)     // Catch: java.lang.Exception -> L45
            byte[] r5 = vUK9P3.wkSqP9.q1Dr30.szzMu1.decode(r5)     // Catch: java.lang.Exception -> L45
            byte[] r5 = r3.sm4_crypt_cbc(r0, r2, r5)     // Catch: java.lang.Exception -> L45
            java.lang.String r0 = new java.lang.String     // Catch: java.lang.Exception -> L45
            java.lang.String r1 = "GBK"
            r0.<init>(r5, r1)     // Catch: java.lang.Exception -> L45
            return r0
        L45:
            r5 = move-exception
            r5.printStackTrace()
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.oGwIe3.decryptData_CBC(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String decryptData_ECB(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.igXxg0.pqvuU0.sm.saDho4 r0 = new vUK9P3.igXxg0.pqvuU0.sm.saDho4     // Catch: java.lang.Exception -> L39
            r0.<init>()     // Catch: java.lang.Exception -> L39
            r1 = 1
            r0.isPadding = r1     // Catch: java.lang.Exception -> L39
            r1 = 0
            r0.mode = r1     // Catch: java.lang.Exception -> L39
            boolean r1 = r3.hexString     // Catch: java.lang.Exception -> L39
            if (r1 == 0) goto L1b
            java.lang.String r1 = r3.secretKey     // Catch: java.lang.Exception -> L39
            byte[] r1 = vUK9P3.igXxg0.pqvuU0.sm.c20ZT1.kDMWh5(r1)     // Catch: java.lang.Exception -> L39
            goto L21
        L1b:
            java.lang.String r1 = r3.secretKey     // Catch: java.lang.Exception -> L39
            byte[] r1 = r1.getBytes()     // Catch: java.lang.Exception -> L39
        L21:
            vUK9P3.igXxg0.pqvuU0.sm.nZ1J30 r2 = new vUK9P3.igXxg0.pqvuU0.sm.nZ1J30     // Catch: java.lang.Exception -> L39
            r2.<init>()     // Catch: java.lang.Exception -> L39
            r2.sm4_setkey_dec(r0, r1)     // Catch: java.lang.Exception -> L39
            byte[] r4 = vUK9P3.wkSqP9.q1Dr30.szzMu1.decode(r4)     // Catch: java.lang.Exception -> L39
            byte[] r4 = r2.sm4_crypt_ecb(r0, r4)     // Catch: java.lang.Exception -> L39
            java.lang.String r0 = new java.lang.String     // Catch: java.lang.Exception -> L39
            java.lang.String r1 = "GBK"
            r0.<init>(r4, r1)     // Catch: java.lang.Exception -> L39
            return r0
        L39:
            r4 = move-exception
            r4.printStackTrace()
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.oGwIe3.decryptData_ECB(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String encryptData_CBC(java.lang.String r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.igXxg0.pqvuU0.sm.saDho4 r0 = new vUK9P3.igXxg0.pqvuU0.sm.saDho4     // Catch: java.lang.Exception -> L5f
            r0.<init>()     // Catch: java.lang.Exception -> L5f
            r1 = 1
            r0.isPadding = r1     // Catch: java.lang.Exception -> L5f
            r0.mode = r1     // Catch: java.lang.Exception -> L5f
            boolean r1 = r4.hexString     // Catch: java.lang.Exception -> L5f
            if (r1 == 0) goto L20
            java.lang.String r1 = r4.secretKey     // Catch: java.lang.Exception -> L5f
            byte[] r1 = vUK9P3.igXxg0.pqvuU0.sm.c20ZT1.kDMWh5(r1)     // Catch: java.lang.Exception -> L5f
            java.lang.String r2 = r4.iv     // Catch: java.lang.Exception -> L5f
            byte[] r2 = vUK9P3.igXxg0.pqvuU0.sm.c20ZT1.kDMWh5(r2)     // Catch: java.lang.Exception -> L5f
            goto L2c
        L20:
            java.lang.String r1 = r4.secretKey     // Catch: java.lang.Exception -> L5f
            byte[] r1 = r1.getBytes()     // Catch: java.lang.Exception -> L5f
            java.lang.String r2 = r4.iv     // Catch: java.lang.Exception -> L5f
            byte[] r2 = r2.getBytes()     // Catch: java.lang.Exception -> L5f
        L2c:
            vUK9P3.igXxg0.pqvuU0.sm.nZ1J30 r3 = new vUK9P3.igXxg0.pqvuU0.sm.nZ1J30     // Catch: java.lang.Exception -> L5f
            r3.<init>()     // Catch: java.lang.Exception -> L5f
            r3.sm4_setkey_enc(r0, r1)     // Catch: java.lang.Exception -> L5f
            java.lang.String r1 = "GBK"
            byte[] r5 = r5.getBytes(r1)     // Catch: java.lang.Exception -> L5f
            byte[] r5 = r3.sm4_crypt_cbc(r0, r2, r5)     // Catch: java.lang.Exception -> L5f
            java.lang.String r5 = vUK9P3.wkSqP9.q1Dr30.qUW755.encode(r5)     // Catch: java.lang.Exception -> L5f
            if (r5 == 0) goto L5e
            java.lang.String r0 = r5.trim()     // Catch: java.lang.Exception -> L5f
            int r0 = r0.length()     // Catch: java.lang.Exception -> L5f
            if (r0 <= 0) goto L5e
            java.lang.String r0 = "\\s*|\t|\r|\n"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)     // Catch: java.lang.Exception -> L5f
            java.util.regex.Matcher r5 = r0.matcher(r5)     // Catch: java.lang.Exception -> L5f
            java.lang.String r0 = ""
            java.lang.String r5 = r5.replaceAll(r0)     // Catch: java.lang.Exception -> L5f
        L5e:
            return r5
        L5f:
            r5 = move-exception
            r5.printStackTrace()
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.oGwIe3.encryptData_CBC(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String encryptData_ECB(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.igXxg0.pqvuU0.sm.saDho4 r0 = new vUK9P3.igXxg0.pqvuU0.sm.saDho4     // Catch: java.lang.Exception -> L53
            r0.<init>()     // Catch: java.lang.Exception -> L53
            r1 = 1
            r0.isPadding = r1     // Catch: java.lang.Exception -> L53
            r0.mode = r1     // Catch: java.lang.Exception -> L53
            boolean r1 = r3.hexString     // Catch: java.lang.Exception -> L53
            if (r1 == 0) goto L1a
            java.lang.String r1 = r3.secretKey     // Catch: java.lang.Exception -> L53
            byte[] r1 = vUK9P3.igXxg0.pqvuU0.sm.c20ZT1.kDMWh5(r1)     // Catch: java.lang.Exception -> L53
            goto L20
        L1a:
            java.lang.String r1 = r3.secretKey     // Catch: java.lang.Exception -> L53
            byte[] r1 = r1.getBytes()     // Catch: java.lang.Exception -> L53
        L20:
            vUK9P3.igXxg0.pqvuU0.sm.nZ1J30 r2 = new vUK9P3.igXxg0.pqvuU0.sm.nZ1J30     // Catch: java.lang.Exception -> L53
            r2.<init>()     // Catch: java.lang.Exception -> L53
            r2.sm4_setkey_enc(r0, r1)     // Catch: java.lang.Exception -> L53
            java.lang.String r1 = "GBK"
            byte[] r4 = r4.getBytes(r1)     // Catch: java.lang.Exception -> L53
            byte[] r4 = r2.sm4_crypt_ecb(r0, r4)     // Catch: java.lang.Exception -> L53
            java.lang.String r4 = vUK9P3.wkSqP9.q1Dr30.qUW755.encode(r4)     // Catch: java.lang.Exception -> L53
            if (r4 == 0) goto L52
            java.lang.String r0 = r4.trim()     // Catch: java.lang.Exception -> L53
            int r0 = r0.length()     // Catch: java.lang.Exception -> L53
            if (r0 <= 0) goto L52
            java.lang.String r0 = "\\s*|\t|\r|\n"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)     // Catch: java.lang.Exception -> L53
            java.util.regex.Matcher r4 = r0.matcher(r4)     // Catch: java.lang.Exception -> L53
            java.lang.String r0 = ""
            java.lang.String r4 = r4.replaceAll(r0)     // Catch: java.lang.Exception -> L53
        L52:
            return r4
        L53:
            r4 = move-exception
            r4.printStackTrace()
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.igXxg0.pqvuU0.sm.oGwIe3.encryptData_ECB(java.lang.String):java.lang.String");
    }
}
