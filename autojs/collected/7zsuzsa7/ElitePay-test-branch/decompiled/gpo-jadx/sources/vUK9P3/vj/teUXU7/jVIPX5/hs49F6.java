package vUK9P3.vj.teUXU7.jVIPX5;

import org.greenrobot.greendao.AbstractDaoSession;
import org.greenrobot.greendao.internal.DaoConfig;

/* JADX INFO: loaded from: classes2.dex */
public class hs49F6 extends AbstractDaoSession {
    private final wAisk6 kitaBeanDao;
    private final DaoConfig kitaBeanDaoConfig;
    private final la5PU0 loginPhoneNumDao;
    private final DaoConfig loginPhoneNumDaoConfig;
    private final juYpz1 promotionBeanDao;
    private final DaoConfig promotionBeanDaoConfig;
    private final wX8wq8 searchHistoryDao;
    private final DaoConfig searchHistoryDaoConfig;
    private final h8CzS0 userBbDao;
    private final DaoConfig userBbDaoConfig;
    private final e3KYO3 userDBDao;
    private final DaoConfig userDBDaoConfig;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public hs49F6(org.greenrobot.greendao.database.Database r6, org.greenrobot.greendao.identityscope.IdentityScopeType r7, java.util.Map<java.lang.Class<? extends org.greenrobot.greendao.AbstractDao<?, ?>>, org.greenrobot.greendao.internal.DaoConfig> r8) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5.<init>(r6)
            java.lang.Class<vUK9P3.vj.teUXU7.jVIPX5.wAisk6> r6 = vUK9P3.vj.teUXU7.jVIPX5.wAisk6.class
            java.lang.Object r6 = r8.get(r6)
            org.greenrobot.greendao.internal.DaoConfig r6 = (org.greenrobot.greendao.internal.DaoConfig) r6
            org.greenrobot.greendao.internal.DaoConfig r6 = r6.m1698clone()
            r5.kitaBeanDaoConfig = r6
            r6.initIdentityScope(r7)
            java.lang.Class<vUK9P3.vj.teUXU7.jVIPX5.la5PU0> r0 = vUK9P3.vj.teUXU7.jVIPX5.la5PU0.class
            java.lang.Object r0 = r8.get(r0)
            org.greenrobot.greendao.internal.DaoConfig r0 = (org.greenrobot.greendao.internal.DaoConfig) r0
            org.greenrobot.greendao.internal.DaoConfig r0 = r0.m1698clone()
            r5.loginPhoneNumDaoConfig = r0
            r0.initIdentityScope(r7)
            java.lang.Class<vUK9P3.vj.teUXU7.jVIPX5.juYpz1> r1 = vUK9P3.vj.teUXU7.jVIPX5.juYpz1.class
            java.lang.Object r1 = r8.get(r1)
            org.greenrobot.greendao.internal.DaoConfig r1 = (org.greenrobot.greendao.internal.DaoConfig) r1
            org.greenrobot.greendao.internal.DaoConfig r1 = r1.m1698clone()
            r5.promotionBeanDaoConfig = r1
            r1.initIdentityScope(r7)
            java.lang.Class<vUK9P3.vj.teUXU7.jVIPX5.wX8wq8> r2 = vUK9P3.vj.teUXU7.jVIPX5.wX8wq8.class
            java.lang.Object r2 = r8.get(r2)
            org.greenrobot.greendao.internal.DaoConfig r2 = (org.greenrobot.greendao.internal.DaoConfig) r2
            org.greenrobot.greendao.internal.DaoConfig r2 = r2.m1698clone()
            r5.searchHistoryDaoConfig = r2
            r2.initIdentityScope(r7)
            java.lang.Class<vUK9P3.vj.teUXU7.jVIPX5.h8CzS0> r3 = vUK9P3.vj.teUXU7.jVIPX5.h8CzS0.class
            java.lang.Object r3 = r8.get(r3)
            org.greenrobot.greendao.internal.DaoConfig r3 = (org.greenrobot.greendao.internal.DaoConfig) r3
            org.greenrobot.greendao.internal.DaoConfig r3 = r3.m1698clone()
            r5.userBbDaoConfig = r3
            r3.initIdentityScope(r7)
            java.lang.Class<vUK9P3.vj.teUXU7.jVIPX5.e3KYO3> r4 = vUK9P3.vj.teUXU7.jVIPX5.e3KYO3.class
            java.lang.Object r8 = r8.get(r4)
            org.greenrobot.greendao.internal.DaoConfig r8 = (org.greenrobot.greendao.internal.DaoConfig) r8
            org.greenrobot.greendao.internal.DaoConfig r8 = r8.m1698clone()
            r5.userDBDaoConfig = r8
            r8.initIdentityScope(r7)
            vUK9P3.vj.teUXU7.jVIPX5.wAisk6 r7 = new vUK9P3.vj.teUXU7.jVIPX5.wAisk6
            r7.<init>(r6, r5)
            r5.kitaBeanDao = r7
            vUK9P3.vj.teUXU7.jVIPX5.la5PU0 r6 = new vUK9P3.vj.teUXU7.jVIPX5.la5PU0
            r6.<init>(r0, r5)
            r5.loginPhoneNumDao = r6
            vUK9P3.vj.teUXU7.jVIPX5.juYpz1 r0 = new vUK9P3.vj.teUXU7.jVIPX5.juYpz1
            r0.<init>(r1, r5)
            r5.promotionBeanDao = r0
            vUK9P3.vj.teUXU7.jVIPX5.wX8wq8 r1 = new vUK9P3.vj.teUXU7.jVIPX5.wX8wq8
            r1.<init>(r2, r5)
            r5.searchHistoryDao = r1
            vUK9P3.vj.teUXU7.jVIPX5.h8CzS0 r2 = new vUK9P3.vj.teUXU7.jVIPX5.h8CzS0
            r2.<init>(r3, r5)
            r5.userBbDao = r2
            vUK9P3.vj.teUXU7.jVIPX5.e3KYO3 r3 = new vUK9P3.vj.teUXU7.jVIPX5.e3KYO3
            r3.<init>(r8, r5)
            r5.userDBDao = r3
            java.lang.Class<vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.gmQFE6> r8 = vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.gmQFE6.class
            r5.registerDao(r8, r7)
            java.lang.Class<vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.jIvgB1> r7 = vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.jIvgB1.class
            r5.registerDao(r7, r6)
            java.lang.Class<vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.qMooL9> r6 = vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.qMooL9.class
            r5.registerDao(r6, r0)
            java.lang.Class<vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.rLxhx7> r6 = vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.rLxhx7.class
            r5.registerDao(r6, r1)
            java.lang.Class<vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.tIQ3p8> r6 = vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.tIQ3p8.class
            r5.registerDao(r6, r2)
            java.lang.Class<vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.oPZww9> r6 = vUK9P3.vj.teUXU7.jVIPX5.uGmoy8.oPZww9.class
            r5.registerDao(r6, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.jVIPX5.hs49F6.<init>(org.greenrobot.greendao.database.Database, org.greenrobot.greendao.identityscope.IdentityScopeType, java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void clear() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.internal.DaoConfig r0 = r1.kitaBeanDaoConfig
            r0.clearIdentityScope()
            org.greenrobot.greendao.internal.DaoConfig r0 = r1.loginPhoneNumDaoConfig
            r0.clearIdentityScope()
            org.greenrobot.greendao.internal.DaoConfig r0 = r1.promotionBeanDaoConfig
            r0.clearIdentityScope()
            org.greenrobot.greendao.internal.DaoConfig r0 = r1.searchHistoryDaoConfig
            r0.clearIdentityScope()
            org.greenrobot.greendao.internal.DaoConfig r0 = r1.userBbDaoConfig
            r0.clearIdentityScope()
            org.greenrobot.greendao.internal.DaoConfig r0 = r1.userDBDaoConfig
            r0.clearIdentityScope()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.jVIPX5.hs49F6.clear():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.vj.teUXU7.jVIPX5.wAisk6 getKitaBeanDao() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.jVIPX5.wAisk6 r0 = r1.kitaBeanDao
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.jVIPX5.hs49F6.getKitaBeanDao():vUK9P3.vj.teUXU7.jVIPX5.wAisk6");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.vj.teUXU7.jVIPX5.la5PU0 getLoginPhoneNumDao() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.jVIPX5.la5PU0 r0 = r1.loginPhoneNumDao
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.jVIPX5.hs49F6.getLoginPhoneNumDao():vUK9P3.vj.teUXU7.jVIPX5.la5PU0");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.vj.teUXU7.jVIPX5.juYpz1 getPromotionBeanDao() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.jVIPX5.juYpz1 r0 = r1.promotionBeanDao
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.jVIPX5.hs49F6.getPromotionBeanDao():vUK9P3.vj.teUXU7.jVIPX5.juYpz1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.vj.teUXU7.jVIPX5.wX8wq8 getSearchHistoryDao() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.jVIPX5.wX8wq8 r0 = r1.searchHistoryDao
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.jVIPX5.hs49F6.getSearchHistoryDao():vUK9P3.vj.teUXU7.jVIPX5.wX8wq8");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.vj.teUXU7.jVIPX5.h8CzS0 getUserBbDao() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.jVIPX5.h8CzS0 r0 = r1.userBbDao
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.jVIPX5.hs49F6.getUserBbDao():vUK9P3.vj.teUXU7.jVIPX5.h8CzS0");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.vj.teUXU7.jVIPX5.e3KYO3 getUserDBDao() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.jVIPX5.e3KYO3 r0 = r1.userDBDao
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.jVIPX5.hs49F6.getUserDBDao():vUK9P3.vj.teUXU7.jVIPX5.e3KYO3");
    }
}
