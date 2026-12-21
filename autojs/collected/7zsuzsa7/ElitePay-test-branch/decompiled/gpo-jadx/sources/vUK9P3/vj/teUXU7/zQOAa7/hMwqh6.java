package vUK9P3.vj.teUXU7.zQOAa7;

import java.security.KeyStore;
import ucu082.tv5zP4.jH2Jx5;

/* JADX INFO: loaded from: classes2.dex */
public class hMwqh6 {
    private static final String BLOCK_MODE = jH2Jx5.s7Rg00("DD088");
    private static final String ENCRYPTION_PADDING = jH2Jx5.s7Rg00("DD08e");
    private static final String KEYSTORE_NAME = jH2Jx5.s7Rg00("DD08m");
    private static final String KEY_ALGORITHM = jH2Jx5.s7Rg00("DD08I");
    private static final String KEY_NAME = jH2Jx5.s7Rg00("DD080");
    private static final String TRANSFORMATION = jH2Jx5.s7Rg00("DD08L");
    private final KeyStore _keystore;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public hMwqh6() throws java.lang.Exception {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            java.lang.String r0 = "DD08t"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.security.KeyStore r0 = java.security.KeyStore.getInstance(r0)
            r2._keystore = r0
            r1 = 0
            r0.load(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.zQOAa7.hMwqh6.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void ebe9N6() throws java.lang.Exception {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DD08x"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = "DD082"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            javax.crypto.KeyGenerator r0 = javax.crypto.KeyGenerator.getInstance(r0, r1)
            android.security.keystore.KeyGenParameterSpec$Builder r1 = new android.security.keystore.KeyGenParameterSpec$Builder
            java.lang.String r2 = "DD08T"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r3 = 3
            r1.<init>(r2, r3)
            r2 = 1
            java.lang.String[] r3 = new java.lang.String[r2]
            java.lang.String r4 = "DD08Y"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            r5 = 0
            r3[r5] = r4
            android.security.keystore.KeyGenParameterSpec$Builder r1 = r1.setBlockModes(r3)
            java.lang.String[] r3 = new java.lang.String[r2]
            java.lang.String r4 = "DD08E"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            r3[r5] = r4
            android.security.keystore.KeyGenParameterSpec$Builder r1 = r1.setEncryptionPaddings(r3)
            android.security.keystore.KeyGenParameterSpec$Builder r1 = r1.setUserAuthenticationRequired(r2)
            android.security.keystore.KeyGenParameterSpec r1 = r1.build()
            r0.init(r1)
            r0.generateKey()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.zQOAa7.hMwqh6.ebe9N6():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.security.Key fiHiQ3() throws java.lang.Exception {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.security.KeyStore r0 = r3._keystore
            java.lang.String r1 = "DD08A"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r0 = r0.isKeyEntry(r1)
            if (r0 != 0) goto L16
            r3.ebe9N6()
        L16:
            java.security.KeyStore r0 = r3._keystore
            r2 = 0
            java.security.Key r0 = r0.getKey(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.zQOAa7.hMwqh6.fiHiQ3():java.security.Key");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private javax.crypto.Cipher urcHV5(boolean r4) throws java.lang.Exception {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.security.Key r0 = r3.fiHiQ3()
            java.lang.String r1 = "DD086"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            javax.crypto.Cipher r1 = javax.crypto.Cipher.getInstance(r1)
            r2 = 3
            r1.init(r2, r0)     // Catch: android.security.keystore.KeyPermanentlyInvalidatedException -> L18
            return r1
        L18:
            r0 = move-exception
            java.security.KeyStore r1 = r3._keystore
            java.lang.String r2 = "DD085"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.deleteEntry(r2)
            if (r4 == 0) goto L2a
            r4 = 0
            r3.urcHV5(r4)
        L2a:
            java.lang.Exception r4 = new java.lang.Exception
            java.lang.String r1 = "DD089"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r4.<init>(r1, r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.zQOAa7.hMwqh6.urcHV5(boolean):javax.crypto.Cipher");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public javax.crypto.Cipher urcHV5() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            javax.crypto.Cipher r0 = r1.urcHV5(r0)     // Catch: java.lang.Exception -> Lb
            goto L10
        Lb:
            r0 = move-exception
            r0.printStackTrace()
            r0 = 0
        L10:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.zQOAa7.hMwqh6.urcHV5():javax.crypto.Cipher");
    }
}
