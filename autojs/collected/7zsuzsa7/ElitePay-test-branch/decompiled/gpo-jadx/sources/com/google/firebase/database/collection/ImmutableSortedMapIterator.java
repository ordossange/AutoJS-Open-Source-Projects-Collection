package com.google.firebase.database.collection;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ImmutableSortedMapIterator<K, V> implements Iterator<Map.Entry<K, V>> {
    private final boolean isReverse;
    private final ArrayDeque<LLRBValueNode<K, V>> nodeStack;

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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.ImmutableSortedMapIterator.next():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    ImmutableSortedMapIterator(com.google.firebase.database.collection.LLRBNode<K, V> r3, K r4, java.util.Comparator<K> r5, boolean r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            r2.nodeStack = r0
            r2.isReverse = r6
        L11:
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L5a
            if (r4 == 0) goto L2d
            if (r6 == 0) goto L24
            java.lang.Object r0 = r3.getKey()
            int r0 = r5.compare(r4, r0)
            goto L2e
        L24:
            java.lang.Object r0 = r3.getKey()
            int r0 = r5.compare(r0, r4)
            goto L2e
        L2d:
            r0 = 1
        L2e:
            if (r0 >= 0) goto L3c
            if (r6 == 0) goto L37
            com.google.firebase.database.collection.LLRBNode r3 = r3.getLeft()
            goto L11
        L37:
            com.google.firebase.database.collection.LLRBNode r3 = r3.getRight()
            goto L11
        L3c:
            if (r0 != 0) goto L46
            java.util.ArrayDeque<com.google.firebase.database.collection.LLRBValueNode<K, V>> r4 = r2.nodeStack
            com.google.firebase.database.collection.LLRBValueNode r3 = (com.google.firebase.database.collection.LLRBValueNode) r3
            r4.push(r3)
            goto L5a
        L46:
            java.util.ArrayDeque<com.google.firebase.database.collection.LLRBValueNode<K, V>> r0 = r2.nodeStack
            r1 = r3
            com.google.firebase.database.collection.LLRBValueNode r1 = (com.google.firebase.database.collection.LLRBValueNode) r1
            r0.push(r1)
            if (r6 == 0) goto L55
            com.google.firebase.database.collection.LLRBNode r3 = r3.getRight()
            goto L11
        L55:
            com.google.firebase.database.collection.LLRBNode r3 = r3.getLeft()
            goto L11
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.ImmutableSortedMapIterator.<init>(com.google.firebase.database.collection.LLRBNode, java.lang.Object, java.util.Comparator, boolean):void");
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
            java.util.ArrayDeque<com.google.firebase.database.collection.LLRBValueNode<K, V>> r0 = r1.nodeStack
            int r0 = r0.size()
            if (r0 <= 0) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = 0
        L10:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.ImmutableSortedMapIterator.hasNext():boolean");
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
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayDeque<com.google.firebase.database.collection.LLRBValueNode<K, V>> r0 = r4.nodeStack     // Catch: java.util.EmptyStackException -> L4d
            java.lang.Object r0 = r0.pop()     // Catch: java.util.EmptyStackException -> L4d
            com.google.firebase.database.collection.LLRBValueNode r0 = (com.google.firebase.database.collection.LLRBValueNode) r0     // Catch: java.util.EmptyStackException -> L4d
            java.util.AbstractMap$SimpleEntry r1 = new java.util.AbstractMap$SimpleEntry     // Catch: java.util.EmptyStackException -> L4d
            java.lang.Object r2 = r0.getKey()     // Catch: java.util.EmptyStackException -> L4d
            java.lang.Object r3 = r0.getValue()     // Catch: java.util.EmptyStackException -> L4d
            r1.<init>(r2, r3)     // Catch: java.util.EmptyStackException -> L4d
            boolean r2 = r4.isReverse     // Catch: java.util.EmptyStackException -> L4d
            if (r2 == 0) goto L35
            com.google.firebase.database.collection.LLRBNode r0 = r0.getLeft()     // Catch: java.util.EmptyStackException -> L4d
        L22:
            boolean r2 = r0.isEmpty()     // Catch: java.util.EmptyStackException -> L4d
            if (r2 != 0) goto L4c
            java.util.ArrayDeque<com.google.firebase.database.collection.LLRBValueNode<K, V>> r2 = r4.nodeStack     // Catch: java.util.EmptyStackException -> L4d
            r3 = r0
            com.google.firebase.database.collection.LLRBValueNode r3 = (com.google.firebase.database.collection.LLRBValueNode) r3     // Catch: java.util.EmptyStackException -> L4d
            r2.push(r3)     // Catch: java.util.EmptyStackException -> L4d
            com.google.firebase.database.collection.LLRBNode r0 = r0.getRight()     // Catch: java.util.EmptyStackException -> L4d
            goto L22
        L35:
            com.google.firebase.database.collection.LLRBNode r0 = r0.getRight()     // Catch: java.util.EmptyStackException -> L4d
        L39:
            boolean r2 = r0.isEmpty()     // Catch: java.util.EmptyStackException -> L4d
            if (r2 != 0) goto L4c
            java.util.ArrayDeque<com.google.firebase.database.collection.LLRBValueNode<K, V>> r2 = r4.nodeStack     // Catch: java.util.EmptyStackException -> L4d
            r3 = r0
            com.google.firebase.database.collection.LLRBValueNode r3 = (com.google.firebase.database.collection.LLRBValueNode) r3     // Catch: java.util.EmptyStackException -> L4d
            r2.push(r3)     // Catch: java.util.EmptyStackException -> L4d
            com.google.firebase.database.collection.LLRBNode r0 = r0.getLeft()     // Catch: java.util.EmptyStackException -> L4d
            goto L39
        L4c:
            return r1
        L4d:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.ImmutableSortedMapIterator.next():java.util.Map$Entry");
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
    public void remove() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "remove called on immutable collection"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.collection.ImmutableSortedMapIterator.remove():void");
    }
}
