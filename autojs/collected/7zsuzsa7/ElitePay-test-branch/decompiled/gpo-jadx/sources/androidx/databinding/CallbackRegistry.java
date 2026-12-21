package androidx.databinding;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CallbackRegistry<C, T, A> implements Cloneable {
    private static final String TAG = "CallbackRegistry";
    private List<C> mCallbacks;
    private long mFirst64Removed;
    private int mNotificationLevel;
    private final NotifierCallback<C, T, A> mNotifier;
    private long[] mRemainderRemoved;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ java.lang.Object m45clone() throws java.lang.CloneNotSupportedException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.databinding.CallbackRegistry r0 = r1.clone()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.CallbackRegistry.m45clone():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public CallbackRegistry(androidx.databinding.CallbackRegistry.NotifierCallback<C, T, A> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.mCallbacks = r0
            r0 = 0
            r2.mFirst64Removed = r0
            r2.mNotifier = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.CallbackRegistry.<init>(androidx.databinding.CallbackRegistry$NotifierCallback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void notifyCallbacks(T r4, int r5, A r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            int r0 = r3.mNotificationLevel     // Catch: java.lang.Throwable -> L46
            int r0 = r0 + 1
            r3.mNotificationLevel = r0     // Catch: java.lang.Throwable -> L46
            r3.notifyRecurse(r4, r5, r6)     // Catch: java.lang.Throwable -> L46
            int r4 = r3.mNotificationLevel     // Catch: java.lang.Throwable -> L46
            int r4 = r4 + (-1)
            r3.mNotificationLevel = r4     // Catch: java.lang.Throwable -> L46
            if (r4 != 0) goto L44
            long[] r4 = r3.mRemainderRemoved     // Catch: java.lang.Throwable -> L46
            r5 = 0
            if (r4 == 0) goto L38
            int r4 = r4.length     // Catch: java.lang.Throwable -> L46
            int r4 = r4 + (-1)
        L20:
            if (r4 < 0) goto L38
            long[] r0 = r3.mRemainderRemoved     // Catch: java.lang.Throwable -> L46
            r1 = r0[r4]     // Catch: java.lang.Throwable -> L46
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 == 0) goto L35
            int r0 = r4 + 1
            int r0 = r0 * 64
            r3.removeRemovedCallbacks(r0, r1)     // Catch: java.lang.Throwable -> L46
            long[] r0 = r3.mRemainderRemoved     // Catch: java.lang.Throwable -> L46
            r0[r4] = r5     // Catch: java.lang.Throwable -> L46
        L35:
            int r4 = r4 + (-1)
            goto L20
        L38:
            long r0 = r3.mFirst64Removed     // Catch: java.lang.Throwable -> L46
            int r4 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r4 == 0) goto L44
            r4 = 0
            r3.removeRemovedCallbacks(r4, r0)     // Catch: java.lang.Throwable -> L46
            r3.mFirst64Removed = r5     // Catch: java.lang.Throwable -> L46
        L44:
            monitor-exit(r3)
            return
        L46:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L46
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.CallbackRegistry.notifyCallbacks(java.lang.Object, int, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void notifyFirst64(T r11, int r12, A r13) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<C> r0 = r10.mCallbacks
            int r0 = r0.size()
            r1 = 64
            int r7 = java.lang.Math.min(r1, r0)
            r6 = 0
            long r8 = r10.mFirst64Removed
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r2.notifyCallbacks(r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.CallbackRegistry.notifyFirst64(java.lang.Object, int, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void notifyRecurse(T r10, int r11, A r12) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<C> r0 = r9.mCallbacks
            int r6 = r0.size()
            long[] r0 = r9.mRemainderRemoved
            if (r0 != 0) goto L11
            r0 = -1
            goto L14
        L11:
            int r0 = r0.length
            int r0 = r0 + (-1)
        L14:
            r9.notifyRemainder(r10, r11, r12, r0)
            int r0 = r0 + 2
            int r5 = r0 * 64
            r7 = 0
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r1.notifyCallbacks(r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.CallbackRegistry.notifyRecurse(java.lang.Object, int, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void notifyRemainder(T r10, int r11, A r12, int r13) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r13 >= 0) goto Lb
            r9.notifyFirst64(r10, r11, r12)
            goto L2b
        Lb:
            long[] r0 = r9.mRemainderRemoved
            r7 = r0[r13]
            int r0 = r13 + 1
            int r5 = r0 * 64
            java.util.List<C> r0 = r9.mCallbacks
            int r0 = r0.size()
            int r1 = r5 + 64
            int r6 = java.lang.Math.min(r0, r1)
            int r13 = r13 + (-1)
            r9.notifyRemainder(r10, r11, r12, r13)
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r1.notifyCallbacks(r2, r3, r4, r5, r6, r7)
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.CallbackRegistry.notifyRemainder(java.lang.Object, int, java.lang.Object, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void notifyCallbacks(T r7, int r8, A r9, int r10, int r11, long r12) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
        L7:
            if (r10 >= r11) goto L21
            long r2 = r12 & r0
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L1c
            androidx.databinding.CallbackRegistry$NotifierCallback<C, T, A> r2 = r6.mNotifier
            java.util.List<C> r3 = r6.mCallbacks
            java.lang.Object r3 = r3.get(r10)
            r2.onNotifyCallback(r3, r7, r8, r9)
        L1c:
            r2 = 1
            long r0 = r0 << r2
            int r10 = r10 + 1
            goto L7
        L21:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.CallbackRegistry.notifyCallbacks(java.lang.Object, int, java.lang.Object, int, int, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void add(C r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            if (r2 == 0) goto L1f
            java.util.List<C> r0 = r1.mCallbacks     // Catch: java.lang.Throwable -> L1d
            int r0 = r0.lastIndexOf(r2)     // Catch: java.lang.Throwable -> L1d
            if (r0 < 0) goto L16
            boolean r0 = r1.isRemoved(r0)     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L1b
        L16:
            java.util.List<C> r0 = r1.mCallbacks     // Catch: java.lang.Throwable -> L1d
            r0.add(r2)     // Catch: java.lang.Throwable -> L1d
        L1b:
            monitor-exit(r1)
            return
        L1d:
            r2 = move-exception
            goto L27
        L1f:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L1d
            java.lang.String r0 = "callback cannot be null"
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L1d
            throw r2     // Catch: java.lang.Throwable -> L1d
        L27:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1d
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.CallbackRegistry.add(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isRemoved(int r11) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r2 = 1
            r4 = 1
            r5 = 0
            r6 = 64
            if (r11 >= r6) goto L1a
            long r2 = r2 << r11
            long r6 = r10.mFirst64Removed
            long r2 = r2 & r6
            int r11 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r11 == 0) goto L18
            goto L19
        L18:
            r4 = r5
        L19:
            return r4
        L1a:
            long[] r7 = r10.mRemainderRemoved
            if (r7 != 0) goto L1f
            return r5
        L1f:
            int r8 = r11 / 64
            int r8 = r8 - r4
            int r9 = r7.length
            if (r8 < r9) goto L26
            return r5
        L26:
            r8 = r7[r8]
            int r11 = r11 % r6
            long r2 = r2 << r11
            long r2 = r2 & r8
            int r11 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r11 == 0) goto L30
            goto L31
        L30:
            r4 = r5
        L31:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.CallbackRegistry.isRemoved(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void removeRemovedCallbacks(int r8, long r9) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r8 + 63
            r1 = -9223372036854775808
        L9:
            if (r0 < r8) goto L1d
            long r3 = r9 & r1
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L18
            java.util.List<C> r3 = r7.mCallbacks
            r3.remove(r0)
        L18:
            r3 = 1
            long r1 = r1 >>> r3
            int r0 = r0 + (-1)
            goto L9
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.CallbackRegistry.removeRemovedCallbacks(int, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void remove(C r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            int r0 = r1.mNotificationLevel     // Catch: java.lang.Throwable -> L1d
            if (r0 != 0) goto L10
            java.util.List<C> r0 = r1.mCallbacks     // Catch: java.lang.Throwable -> L1d
            r0.remove(r2)     // Catch: java.lang.Throwable -> L1d
            goto L1b
        L10:
            java.util.List<C> r0 = r1.mCallbacks     // Catch: java.lang.Throwable -> L1d
            int r2 = r0.lastIndexOf(r2)     // Catch: java.lang.Throwable -> L1d
            if (r2 < 0) goto L1b
            r1.setRemovalBit(r2)     // Catch: java.lang.Throwable -> L1d
        L1b:
            monitor-exit(r1)
            return
        L1d:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1d
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.CallbackRegistry.remove(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setRemovalBit(int r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r2 = 64
            if (r9 >= r2) goto L12
            long r0 = r0 << r9
            long r2 = r8.mFirst64Removed
            long r0 = r0 | r2
            r8.mFirst64Removed = r0
            goto L44
        L12:
            int r3 = r9 / 64
            int r3 = r3 + (-1)
            long[] r4 = r8.mRemainderRemoved
            if (r4 != 0) goto L26
            java.util.List<C> r4 = r8.mCallbacks
            int r4 = r4.size()
            int r4 = r4 / r2
            long[] r4 = new long[r4]
            r8.mRemainderRemoved = r4
            goto L3b
        L26:
            int r4 = r4.length
            if (r4 > r3) goto L3b
            java.util.List<C> r4 = r8.mCallbacks
            int r4 = r4.size()
            int r4 = r4 / r2
            long[] r4 = new long[r4]
            long[] r5 = r8.mRemainderRemoved
            int r6 = r5.length
            r7 = 0
            java.lang.System.arraycopy(r5, r7, r4, r7, r6)
            r8.mRemainderRemoved = r4
        L3b:
            int r9 = r9 % r2
            long r0 = r0 << r9
            long[] r9 = r8.mRemainderRemoved
            r4 = r9[r3]
            long r0 = r0 | r4
            r9[r3] = r0
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.CallbackRegistry.setRemovalBit(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized java.util.ArrayList<C> copyCallbacks() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r4)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L2e
            java.util.List<C> r1 = r4.mCallbacks     // Catch: java.lang.Throwable -> L2e
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L2e
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L2e
            java.util.List<C> r1 = r4.mCallbacks     // Catch: java.lang.Throwable -> L2e
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L2e
            r2 = 0
        L18:
            if (r2 >= r1) goto L2c
            boolean r3 = r4.isRemoved(r2)     // Catch: java.lang.Throwable -> L2e
            if (r3 != 0) goto L29
            java.util.List<C> r3 = r4.mCallbacks     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r3 = r3.get(r2)     // Catch: java.lang.Throwable -> L2e
            r0.add(r3)     // Catch: java.lang.Throwable -> L2e
        L29:
            int r2 = r2 + 1
            goto L18
        L2c:
            monitor-exit(r4)
            return r0
        L2e:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2e
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.CallbackRegistry.copyCallbacks():java.util.ArrayList");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void copyCallbacks(java.util.List<C> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            r4.clear()     // Catch: java.lang.Throwable -> L26
            java.util.List<C> r0 = r3.mCallbacks     // Catch: java.lang.Throwable -> L26
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L26
            r1 = 0
        L10:
            if (r1 >= r0) goto L24
            boolean r2 = r3.isRemoved(r1)     // Catch: java.lang.Throwable -> L26
            if (r2 != 0) goto L21
            java.util.List<C> r2 = r3.mCallbacks     // Catch: java.lang.Throwable -> L26
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Throwable -> L26
            r4.add(r2)     // Catch: java.lang.Throwable -> L26
        L21:
            int r1 = r1 + 1
            goto L10
        L24:
            monitor-exit(r3)
            return
        L26:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L26
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.CallbackRegistry.copyCallbacks(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized boolean isEmpty() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r5)
            java.util.List<C> r0 = r5.mCallbacks     // Catch: java.lang.Throwable -> L2e
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L2e
            r1 = 1
            if (r0 == 0) goto L11
            monitor-exit(r5)
            return r1
        L11:
            int r0 = r5.mNotificationLevel     // Catch: java.lang.Throwable -> L2e
            r2 = 0
            if (r0 != 0) goto L18
            monitor-exit(r5)
            return r2
        L18:
            java.util.List<C> r0 = r5.mCallbacks     // Catch: java.lang.Throwable -> L2e
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L2e
            r3 = r2
        L1f:
            if (r3 >= r0) goto L2c
            boolean r4 = r5.isRemoved(r3)     // Catch: java.lang.Throwable -> L2e
            if (r4 != 0) goto L29
            monitor-exit(r5)
            return r2
        L29:
            int r3 = r3 + 1
            goto L1f
        L2c:
            monitor-exit(r5)
            return r1
        L2e:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L2e
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.CallbackRegistry.isEmpty():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void clear() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            int r0 = r1.mNotificationLevel     // Catch: java.lang.Throwable -> L2a
            if (r0 != 0) goto L10
            java.util.List<C> r0 = r1.mCallbacks     // Catch: java.lang.Throwable -> L2a
            r0.clear()     // Catch: java.lang.Throwable -> L2a
            goto L28
        L10:
            java.util.List<C> r0 = r1.mCallbacks     // Catch: java.lang.Throwable -> L2a
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L2a
            if (r0 != 0) goto L28
            java.util.List<C> r0 = r1.mCallbacks     // Catch: java.lang.Throwable -> L2a
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L2a
            int r0 = r0 + (-1)
        L20:
            if (r0 < 0) goto L28
            r1.setRemovalBit(r0)     // Catch: java.lang.Throwable -> L2a
            int r0 = r0 + (-1)
            goto L20
        L28:
            monitor-exit(r1)
            return
        L2a:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2a
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.CallbackRegistry.clear():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized androidx.databinding.CallbackRegistry<C, T, A> clone() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r6)
            r0 = 0
            java.lang.Object r1 = super.clone()     // Catch: java.lang.Throwable -> L3b java.lang.CloneNotSupportedException -> L3d
            androidx.databinding.CallbackRegistry r1 = (androidx.databinding.CallbackRegistry) r1     // Catch: java.lang.Throwable -> L3b java.lang.CloneNotSupportedException -> L3d
            r2 = 0
            r1.mFirst64Removed = r2     // Catch: java.lang.CloneNotSupportedException -> L39 java.lang.Throwable -> L3b
            r1.mRemainderRemoved = r0     // Catch: java.lang.CloneNotSupportedException -> L39 java.lang.Throwable -> L3b
            r0 = 0
            r1.mNotificationLevel = r0     // Catch: java.lang.CloneNotSupportedException -> L39 java.lang.Throwable -> L3b
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.CloneNotSupportedException -> L39 java.lang.Throwable -> L3b
            r2.<init>()     // Catch: java.lang.CloneNotSupportedException -> L39 java.lang.Throwable -> L3b
            r1.mCallbacks = r2     // Catch: java.lang.CloneNotSupportedException -> L39 java.lang.Throwable -> L3b
            java.util.List<C> r2 = r6.mCallbacks     // Catch: java.lang.CloneNotSupportedException -> L39 java.lang.Throwable -> L3b
            int r2 = r2.size()     // Catch: java.lang.CloneNotSupportedException -> L39 java.lang.Throwable -> L3b
        L23:
            if (r0 >= r2) goto L44
            boolean r3 = r6.isRemoved(r0)     // Catch: java.lang.CloneNotSupportedException -> L39 java.lang.Throwable -> L3b
            if (r3 != 0) goto L36
            java.util.List<C> r3 = r1.mCallbacks     // Catch: java.lang.CloneNotSupportedException -> L39 java.lang.Throwable -> L3b
            java.util.List<C> r4 = r6.mCallbacks     // Catch: java.lang.CloneNotSupportedException -> L39 java.lang.Throwable -> L3b
            java.lang.Object r4 = r4.get(r0)     // Catch: java.lang.CloneNotSupportedException -> L39 java.lang.Throwable -> L3b
            r3.add(r4)     // Catch: java.lang.CloneNotSupportedException -> L39 java.lang.Throwable -> L3b
        L36:
            int r0 = r0 + 1
            goto L23
        L39:
            r0 = move-exception
            goto L41
        L3b:
            r0 = move-exception
            goto L46
        L3d:
            r1 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
        L41:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L3b
        L44:
            monitor-exit(r6)
            return r1
        L46:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L3b
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.CallbackRegistry.clone():androidx.databinding.CallbackRegistry");
    }

    public static abstract class NotifierCallback<C, T, A> {
        public abstract void onNotifyCallback(C callback, T sender, int arg, A arg2);

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public NotifierCallback() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.CallbackRegistry.NotifierCallback.<init>():void");
        }
    }
}
