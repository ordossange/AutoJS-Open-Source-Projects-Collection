package org.greenrobot.greendao.internal;

/* JADX INFO: loaded from: classes2.dex */
public final class LongHashMap<T> {
    private int capacity;
    private int size;
    private Entry<T>[] table;
    private int threshold;

    static final class Entry<T> {
        final long key;
        Entry<T> next;
        T value;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Entry(long r2, T r4, org.greenrobot.greendao.internal.LongHashMap.Entry<T> r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.key = r2
                r1.value = r4
                r1.next = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.LongHashMap.Entry.<init>(long, java.lang.Object, org.greenrobot.greendao.internal.LongHashMap$Entry):void");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public LongHashMap() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 16
            r1.<init>(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.LongHashMap.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public LongHashMap(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.capacity = r2
            int r0 = r2 * 4
            int r0 = r0 / 3
            r1.threshold = r0
            org.greenrobot.greendao.internal.LongHashMap$Entry[] r2 = new org.greenrobot.greendao.internal.LongHashMap.Entry[r2]
            r1.table = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.LongHashMap.<init>(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean containsKey(long r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 32
            long r0 = r4 >>> r0
            int r0 = (int) r0
            int r1 = (int) r4
            r0 = r0 ^ r1
            r1 = 2147483647(0x7fffffff, float:NaN)
            r0 = r0 & r1
            int r1 = r3.capacity
            int r0 = r0 % r1
            org.greenrobot.greendao.internal.LongHashMap$Entry<T>[] r1 = r3.table
            r0 = r1[r0]
        L17:
            if (r0 == 0) goto L24
            long r1 = r0.key
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 != 0) goto L21
            r4 = 1
            return r4
        L21:
            org.greenrobot.greendao.internal.LongHashMap$Entry<T> r0 = r0.next
            goto L17
        L24:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.LongHashMap.containsKey(long):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public T get(long r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 32
            long r0 = r4 >>> r0
            int r0 = (int) r0
            int r1 = (int) r4
            r0 = r0 ^ r1
            r1 = 2147483647(0x7fffffff, float:NaN)
            r0 = r0 & r1
            int r1 = r3.capacity
            int r0 = r0 % r1
            org.greenrobot.greendao.internal.LongHashMap$Entry<T>[] r1 = r3.table
            r0 = r1[r0]
        L17:
            if (r0 == 0) goto L25
            long r1 = r0.key
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 != 0) goto L22
            T r4 = r0.value
            return r4
        L22:
            org.greenrobot.greendao.internal.LongHashMap$Entry<T> r0 = r0.next
            goto L17
        L25:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.LongHashMap.get(long):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public T put(long r6, T r8) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 32
            long r0 = r6 >>> r0
            int r0 = (int) r0
            int r1 = (int) r6
            r0 = r0 ^ r1
            r1 = 2147483647(0x7fffffff, float:NaN)
            r0 = r0 & r1
            int r1 = r5.capacity
            int r0 = r0 % r1
            org.greenrobot.greendao.internal.LongHashMap$Entry<T>[] r1 = r5.table
            r1 = r1[r0]
            r2 = r1
        L18:
            if (r2 == 0) goto L28
            long r3 = r2.key
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 != 0) goto L25
            T r6 = r2.value
            r2.value = r8
            return r6
        L25:
            org.greenrobot.greendao.internal.LongHashMap$Entry<T> r2 = r2.next
            goto L18
        L28:
            org.greenrobot.greendao.internal.LongHashMap$Entry<T>[] r2 = r5.table
            org.greenrobot.greendao.internal.LongHashMap$Entry r3 = new org.greenrobot.greendao.internal.LongHashMap$Entry
            r3.<init>(r6, r8, r1)
            r2[r0] = r3
            int r6 = r5.size
            int r6 = r6 + 1
            r5.size = r6
            int r7 = r5.threshold
            if (r6 <= r7) goto L42
            int r6 = r5.capacity
            int r6 = r6 * 2
            r5.setCapacity(r6)
        L42:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.LongHashMap.put(long, java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public T remove(long r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 32
            long r0 = r8 >>> r0
            int r0 = (int) r0
            int r1 = (int) r8
            r0 = r0 ^ r1
            r1 = 2147483647(0x7fffffff, float:NaN)
            r0 = r0 & r1
            int r1 = r7.capacity
            int r0 = r0 % r1
            org.greenrobot.greendao.internal.LongHashMap$Entry<T>[] r1 = r7.table
            r1 = r1[r0]
            r2 = 0
            r3 = r2
        L19:
            if (r1 == 0) goto L38
            org.greenrobot.greendao.internal.LongHashMap$Entry<T> r4 = r1.next
            long r5 = r1.key
            int r5 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r5 != 0) goto L35
            if (r3 != 0) goto L2a
            org.greenrobot.greendao.internal.LongHashMap$Entry<T>[] r8 = r7.table
            r8[r0] = r4
            goto L2c
        L2a:
            r3.next = r4
        L2c:
            int r8 = r7.size
            int r8 = r8 + (-1)
            r7.size = r8
            T r8 = r1.value
            return r8
        L35:
            r3 = r1
            r1 = r4
            goto L19
        L38:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.LongHashMap.remove(long):java.lang.Object");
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
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r2.size = r0
            org.greenrobot.greendao.internal.LongHashMap$Entry<T>[] r0 = r2.table
            r1 = 0
            java.util.Arrays.fill(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.LongHashMap.clear():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int size() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.size
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.LongHashMap.size():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setCapacity(int r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.internal.LongHashMap$Entry[] r0 = new org.greenrobot.greendao.internal.LongHashMap.Entry[r9]
            org.greenrobot.greendao.internal.LongHashMap$Entry<T>[] r1 = r8.table
            int r1 = r1.length
            r2 = 0
        Lb:
            if (r2 >= r1) goto L2e
            org.greenrobot.greendao.internal.LongHashMap$Entry<T>[] r3 = r8.table
            r3 = r3[r2]
        L11:
            if (r3 == 0) goto L2b
            long r4 = r3.key
            r6 = 32
            long r6 = r4 >>> r6
            int r6 = (int) r6
            int r4 = (int) r4
            r4 = r4 ^ r6
            r5 = 2147483647(0x7fffffff, float:NaN)
            r4 = r4 & r5
            int r4 = r4 % r9
            org.greenrobot.greendao.internal.LongHashMap$Entry<T> r5 = r3.next
            r6 = r0[r4]
            r3.next = r6
            r0[r4] = r3
            r3 = r5
            goto L11
        L2b:
            int r2 = r2 + 1
            goto Lb
        L2e:
            r8.table = r0
            r8.capacity = r9
            int r9 = r9 * 4
            int r9 = r9 / 3
            r8.threshold = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.LongHashMap.setCapacity(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void reserveRoom(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2 * 5
            int r2 = r2 / 3
            r1.setCapacity(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.LongHashMap.reserveRoom(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void logStats() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.greendao.internal.LongHashMap$Entry<T>[] r0 = r6.table
            int r1 = r0.length
            r2 = 0
            r3 = r2
        La:
            if (r2 >= r1) goto L1c
            r4 = r0[r2]
        Le:
            if (r4 == 0) goto L19
            org.greenrobot.greendao.internal.LongHashMap$Entry<T> r5 = r4.next
            if (r5 == 0) goto L19
            int r3 = r3 + 1
            org.greenrobot.greendao.internal.LongHashMap$Entry<T> r4 = r4.next
            goto Le
        L19:
            int r2 = r2 + 1
            goto La
        L1c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "load: "
            r0.<init>(r1)
            int r1 = r6.size
            float r1 = (float) r1
            int r2 = r6.capacity
            float r2 = (float) r2
            float r1 = r1 / r2
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", size: "
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r6.size
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", capa: "
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r6.capacity
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", collisions: "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r1 = ", collision ratio: "
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = (float) r3
            int r2 = r6.size
            float r2 = (float) r2
            float r1 = r1 / r2
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            org.greenrobot.greendao.DaoLog.d(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.internal.LongHashMap.logStats():void");
    }
}
