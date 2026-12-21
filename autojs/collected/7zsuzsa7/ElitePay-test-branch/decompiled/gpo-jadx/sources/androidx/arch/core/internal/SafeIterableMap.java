package androidx.arch.core.internal;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SafeIterableMap<K, V> implements Iterable<Map.Entry<K, V>> {
    private Entry<K, V> mEnd;
    private final WeakHashMap<SupportRemove<K, V>, Boolean> mIterators;
    private int mSize;
    Entry<K, V> mStart;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public SafeIterableMap() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.WeakHashMap r0 = new java.util.WeakHashMap
            r0.<init>()
            r1.mIterators = r0
            r0 = 0
            r1.mSize = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected androidx.arch.core.internal.SafeIterableMap.Entry<K, V> get(K r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r0 = r2.mStart
        L7:
            if (r0 == 0) goto L15
            K r1 = r0.mKey
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L12
            goto L15
        L12:
            androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r0 = r0.mNext
            goto L7
        L15:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.get(java.lang.Object):androidx.arch.core.internal.SafeIterableMap$Entry");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public V putIfAbsent(K r2, V r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.arch.core.internal.SafeIterableMap$Entry r0 = r1.get(r2)
            if (r0 == 0) goto Le
            V r2 = r0.mValue
            return r2
        Le:
            r1.put(r2, r3)
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.putIfAbsent(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    androidx.arch.core.internal.SafeIterableMap.Entry<K, V> put(K r2, V r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.arch.core.internal.SafeIterableMap$Entry r0 = new androidx.arch.core.internal.SafeIterableMap$Entry
            r0.<init>(r2, r3)
            int r2 = r1.mSize
            int r2 = r2 + 1
            r1.mSize = r2
            androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r2 = r1.mEnd
            if (r2 != 0) goto L19
            r1.mStart = r0
            r1.mEnd = r0
            return r0
        L19:
            r2.mNext = r0
            androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r2 = r1.mEnd
            r0.mPrevious = r2
            r1.mEnd = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.put(java.lang.Object, java.lang.Object):androidx.arch.core.internal.SafeIterableMap$Entry");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public V remove(K r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.arch.core.internal.SafeIterableMap$Entry r4 = r3.get(r4)
            r0 = 0
            if (r4 != 0) goto Ld
            return r0
        Ld:
            int r1 = r3.mSize
            int r1 = r1 + (-1)
            r3.mSize = r1
            java.util.WeakHashMap<androidx.arch.core.internal.SafeIterableMap$SupportRemove<K, V>, java.lang.Boolean> r1 = r3.mIterators
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L35
            java.util.WeakHashMap<androidx.arch.core.internal.SafeIterableMap$SupportRemove<K, V>, java.lang.Boolean> r1 = r3.mIterators
            java.util.Set r1 = r1.keySet()
            java.util.Iterator r1 = r1.iterator()
        L25:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L35
            java.lang.Object r2 = r1.next()
            androidx.arch.core.internal.SafeIterableMap$SupportRemove r2 = (androidx.arch.core.internal.SafeIterableMap.SupportRemove) r2
            r2.supportRemove(r4)
            goto L25
        L35:
            androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r1 = r4.mPrevious
            if (r1 == 0) goto L40
            androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r1 = r4.mPrevious
            androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r2 = r4.mNext
            r1.mNext = r2
            goto L44
        L40:
            androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r1 = r4.mNext
            r3.mStart = r1
        L44:
            androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r1 = r4.mNext
            if (r1 == 0) goto L4f
            androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r1 = r4.mNext
            androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r2 = r4.mPrevious
            r1.mPrevious = r2
            goto L53
        L4f:
            androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r1 = r4.mPrevious
            r3.mEnd = r1
        L53:
            r4.mNext = r0
            r4.mPrevious = r0
            V r4 = r4.mValue
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.remove(java.lang.Object):java.lang.Object");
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
            int r0 = r1.mSize
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.size():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.lang.Iterable
    public java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.arch.core.internal.SafeIterableMap$AscendingIterator r0 = new androidx.arch.core.internal.SafeIterableMap$AscendingIterator
            androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r1 = r3.mStart
            androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r2 = r3.mEnd
            r0.<init>(r1, r2)
            java.util.WeakHashMap<androidx.arch.core.internal.SafeIterableMap$SupportRemove<K, V>, java.lang.Boolean> r1 = r3.mIterators
            r2 = 0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.put(r0, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.iterator():java.util.Iterator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.Iterator<java.util.Map.Entry<K, V>> descendingIterator() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.arch.core.internal.SafeIterableMap$DescendingIterator r0 = new androidx.arch.core.internal.SafeIterableMap$DescendingIterator
            androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r1 = r3.mEnd
            androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r2 = r3.mStart
            r0.<init>(r1, r2)
            java.util.WeakHashMap<androidx.arch.core.internal.SafeIterableMap$SupportRemove<K, V>, java.lang.Boolean> r1 = r3.mIterators
            r2 = 0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.put(r0, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.descendingIterator():java.util.Iterator");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.arch.core.internal.SafeIterableMap<K, V>.IteratorWithAdditions iteratorWithAdditions() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions r0 = new androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions
            r0.<init>(r3)
            java.util.WeakHashMap<androidx.arch.core.internal.SafeIterableMap$SupportRemove<K, V>, java.lang.Boolean> r1 = r3.mIterators
            r2 = 0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.put(r0, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.iteratorWithAdditions():androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.Map.Entry<K, V> eldest() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r0 = r1.mStart
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.eldest():java.util.Map$Entry");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.Map.Entry<K, V> newest() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r0 = r1.mEnd
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.newest():java.util.Map$Entry");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r6 != r5) goto L9
            return r0
        L9:
            boolean r1 = r6 instanceof androidx.arch.core.internal.SafeIterableMap
            r2 = 0
            if (r1 != 0) goto Lf
            return r2
        Lf:
            androidx.arch.core.internal.SafeIterableMap r6 = (androidx.arch.core.internal.SafeIterableMap) r6
            int r1 = r5.size()
            int r3 = r6.size()
            if (r1 == r3) goto L1c
            return r2
        L1c:
            java.util.Iterator r1 = r5.iterator()
            java.util.Iterator r6 = r6.iterator()
        L24:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L47
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L47
            java.lang.Object r3 = r1.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r6.next()
            if (r3 != 0) goto L3e
            if (r4 != 0) goto L46
        L3e:
            if (r3 == 0) goto L24
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L24
        L46:
            return r2
        L47:
            boolean r1 = r1.hasNext()
            if (r1 != 0) goto L54
            boolean r6 = r6.hasNext()
            if (r6 != 0) goto L54
            goto L55
        L54:
            r0 = r2
        L55:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.equals(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int hashCode() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Iterator r0 = r3.iterator()
            r1 = 0
        La:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L1c
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            int r2 = r2.hashCode()
            int r1 = r1 + r2
            goto La
        L1c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.hashCode():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String toString() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "["
            r0.<init>(r1)
            java.util.Iterator r1 = r3.iterator()
        L10:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2f
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.String r2 = r2.toString()
            r0.append(r2)
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L10
            java.lang.String r2 = ", "
            r0.append(r2)
            goto L10
        L2f:
            java.lang.String r1 = "]"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.toString():java.lang.String");
    }

    private static abstract class ListIterator<K, V> extends SupportRemove<K, V> implements Iterator<Map.Entry<K, V>> {
        Entry<K, V> mExpectedEnd;
        Entry<K, V> mNext;

        abstract Entry<K, V> backward(Entry<K, V> entry);

        abstract Entry<K, V> forward(Entry<K, V> entry);

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ java.lang.Object next() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Map$Entry r0 = r1.next()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.ListIterator.next():java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        ListIterator(androidx.arch.core.internal.SafeIterableMap.Entry<K, V> r2, androidx.arch.core.internal.SafeIterableMap.Entry<K, V> r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mExpectedEnd = r3
                r1.mNext = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.ListIterator.<init>(androidx.arch.core.internal.SafeIterableMap$Entry, androidx.arch.core.internal.SafeIterableMap$Entry):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.util.Iterator
        public boolean hasNext() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r0 = r1.mNext
                if (r0 == 0) goto Lb
                r0 = 1
                goto Lc
            Lb:
                r0 = 0
            Lc:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.ListIterator.hasNext():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.arch.core.internal.SafeIterableMap.SupportRemove
        public void supportRemove(androidx.arch.core.internal.SafeIterableMap.Entry<K, V> r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r0 = r1.mExpectedEnd
                if (r0 != r2) goto L12
                androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r0 = r1.mNext
                if (r2 != r0) goto L12
                r0 = 0
                r1.mNext = r0
                r1.mExpectedEnd = r0
            L12:
                androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r0 = r1.mExpectedEnd
                if (r0 != r2) goto L1c
                androidx.arch.core.internal.SafeIterableMap$Entry r0 = r1.backward(r0)
                r1.mExpectedEnd = r0
            L1c:
                androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r0 = r1.mNext
                if (r0 != r2) goto L26
                androidx.arch.core.internal.SafeIterableMap$Entry r2 = r1.nextNode()
                r1.mNext = r2
            L26:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.ListIterator.supportRemove(androidx.arch.core.internal.SafeIterableMap$Entry):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private androidx.arch.core.internal.SafeIterableMap.Entry<K, V> nextNode() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r0 = r2.mNext
                androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r1 = r2.mExpectedEnd
                if (r0 == r1) goto L13
                if (r1 != 0) goto Le
                goto L13
            Le:
                androidx.arch.core.internal.SafeIterableMap$Entry r0 = r2.forward(r0)
                return r0
            L13:
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.ListIterator.nextNode():androidx.arch.core.internal.SafeIterableMap$Entry");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.util.Iterator
        public java.util.Map.Entry<K, V> next() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r0 = r2.mNext
                androidx.arch.core.internal.SafeIterableMap$Entry r1 = r2.nextNode()
                r2.mNext = r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.ListIterator.next():java.util.Map$Entry");
        }
    }

    static class AscendingIterator<K, V> extends ListIterator<K, V> {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        AscendingIterator(androidx.arch.core.internal.SafeIterableMap.Entry<K, V> r2, androidx.arch.core.internal.SafeIterableMap.Entry<K, V> r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.AscendingIterator.<init>(androidx.arch.core.internal.SafeIterableMap$Entry, androidx.arch.core.internal.SafeIterableMap$Entry):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        androidx.arch.core.internal.SafeIterableMap.Entry<K, V> forward(androidx.arch.core.internal.SafeIterableMap.Entry<K, V> r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r2 = r2.mNext
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.AscendingIterator.forward(androidx.arch.core.internal.SafeIterableMap$Entry):androidx.arch.core.internal.SafeIterableMap$Entry");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        androidx.arch.core.internal.SafeIterableMap.Entry<K, V> backward(androidx.arch.core.internal.SafeIterableMap.Entry<K, V> r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r2 = r2.mPrevious
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.AscendingIterator.backward(androidx.arch.core.internal.SafeIterableMap$Entry):androidx.arch.core.internal.SafeIterableMap$Entry");
        }
    }

    private static class DescendingIterator<K, V> extends ListIterator<K, V> {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        DescendingIterator(androidx.arch.core.internal.SafeIterableMap.Entry<K, V> r2, androidx.arch.core.internal.SafeIterableMap.Entry<K, V> r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.DescendingIterator.<init>(androidx.arch.core.internal.SafeIterableMap$Entry, androidx.arch.core.internal.SafeIterableMap$Entry):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        androidx.arch.core.internal.SafeIterableMap.Entry<K, V> forward(androidx.arch.core.internal.SafeIterableMap.Entry<K, V> r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r2 = r2.mPrevious
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.DescendingIterator.forward(androidx.arch.core.internal.SafeIterableMap$Entry):androidx.arch.core.internal.SafeIterableMap$Entry");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        androidx.arch.core.internal.SafeIterableMap.Entry<K, V> backward(androidx.arch.core.internal.SafeIterableMap.Entry<K, V> r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r2 = r2.mNext
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.DescendingIterator.backward(androidx.arch.core.internal.SafeIterableMap$Entry):androidx.arch.core.internal.SafeIterableMap$Entry");
        }
    }

    public class IteratorWithAdditions extends SupportRemove<K, V> implements Iterator<Map.Entry<K, V>> {
        private boolean mBeforeStart;
        private Entry<K, V> mCurrent;
        final /* synthetic */ SafeIterableMap this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ java.lang.Object next() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Map$Entry r0 = r1.next()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.IteratorWithAdditions.next():java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        IteratorWithAdditions(androidx.arch.core.internal.SafeIterableMap r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.<init>()
                r2 = 1
                r1.mBeforeStart = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.IteratorWithAdditions.<init>(androidx.arch.core.internal.SafeIterableMap):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.arch.core.internal.SafeIterableMap.SupportRemove
        void supportRemove(androidx.arch.core.internal.SafeIterableMap.Entry<K, V> r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r0 = r1.mCurrent
                if (r2 != r0) goto L14
                androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r2 = r0.mPrevious
                r1.mCurrent = r2
                if (r2 != 0) goto L11
                r2 = 1
                goto L12
            L11:
                r2 = 0
            L12:
                r1.mBeforeStart = r2
            L14:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.IteratorWithAdditions.supportRemove(androidx.arch.core.internal.SafeIterableMap$Entry):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.util.Iterator
        public boolean hasNext() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r3.mBeforeStart
                r1 = 1
                r2 = 0
                if (r0 == 0) goto L14
                androidx.arch.core.internal.SafeIterableMap r0 = r3.this$0
                androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r0 = r0.mStart
                if (r0 == 0) goto L12
                goto L13
            L12:
                r1 = r2
            L13:
                return r1
            L14:
                androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r0 = r3.mCurrent
                if (r0 == 0) goto L1d
                androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r0 = r0.mNext
                if (r0 == 0) goto L1d
                goto L1e
            L1d:
                r1 = r2
            L1e:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.IteratorWithAdditions.hasNext():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.util.Iterator
        public java.util.Map.Entry<K, V> next() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.mBeforeStart
                if (r0 == 0) goto L13
                r0 = 0
                r1.mBeforeStart = r0
                androidx.arch.core.internal.SafeIterableMap r0 = r1.this$0
                androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r0 = r0.mStart
                r1.mCurrent = r0
                goto L1d
            L13:
                androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r0 = r1.mCurrent
                if (r0 == 0) goto L1a
                androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r0 = r0.mNext
                goto L1b
            L1a:
                r0 = 0
            L1b:
                r1.mCurrent = r0
            L1d:
                androidx.arch.core.internal.SafeIterableMap$Entry<K, V> r0 = r1.mCurrent
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.IteratorWithAdditions.next():java.util.Map$Entry");
        }
    }

    public static abstract class SupportRemove<K, V> {
        abstract void supportRemove(Entry<K, V> entry);

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public SupportRemove() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.SupportRemove.<init>():void");
        }
    }

    static class Entry<K, V> implements Map.Entry<K, V> {
        final K mKey;
        Entry<K, V> mNext;
        Entry<K, V> mPrevious;
        final V mValue;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Entry(K r2, V r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mKey = r2
                r1.mValue = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.Entry.<init>(java.lang.Object, java.lang.Object):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.util.Map.Entry
        public K getKey() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                K r0 = r1.mKey
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.Entry.getKey():java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.util.Map.Entry
        public V getValue() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                V r0 = r1.mValue
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.Entry.getValue():java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.util.Map.Entry
        public V setValue(V r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
                java.lang.String r0 = "An entry modification is not supported"
                r2.<init>(r0)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.Entry.setValue(java.lang.Object):java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.String toString() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                K r1 = r2.mKey
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = "="
                java.lang.StringBuilder r0 = r0.append(r1)
                V r1 = r2.mValue
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.Entry.toString():java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.util.Map.Entry
        public boolean equals(java.lang.Object r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                if (r5 != r4) goto L9
                return r0
            L9:
                boolean r1 = r5 instanceof androidx.arch.core.internal.SafeIterableMap.Entry
                r2 = 0
                if (r1 != 0) goto Lf
                return r2
            Lf:
                androidx.arch.core.internal.SafeIterableMap$Entry r5 = (androidx.arch.core.internal.SafeIterableMap.Entry) r5
                K r1 = r4.mKey
                K r3 = r5.mKey
                boolean r1 = r1.equals(r3)
                if (r1 == 0) goto L26
                V r1 = r4.mValue
                V r5 = r5.mValue
                boolean r5 = r1.equals(r5)
                if (r5 == 0) goto L26
                goto L27
            L26:
                r0 = r2
            L27:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.Entry.equals(java.lang.Object):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.util.Map.Entry
        public int hashCode() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                K r0 = r2.mKey
                int r0 = r0.hashCode()
                V r1 = r2.mValue
                int r1 = r1.hashCode()
                r0 = r0 ^ r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.internal.SafeIterableMap.Entry.hashCode():int");
        }
    }
}
