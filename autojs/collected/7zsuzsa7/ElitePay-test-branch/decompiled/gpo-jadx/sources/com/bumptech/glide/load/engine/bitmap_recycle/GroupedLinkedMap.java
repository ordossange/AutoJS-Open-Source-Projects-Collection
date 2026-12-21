package com.bumptech.glide.load.engine.bitmap_recycle;

import com.bumptech.glide.load.engine.bitmap_recycle.Poolable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class GroupedLinkedMap<K extends Poolable, V> {
    private final LinkedEntry<K, V> head;
    private final Map<K, LinkedEntry<K, V>> keyToEntry;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    GroupedLinkedMap() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry r0 = new com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry
            r0.<init>()
            r1.head = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.keyToEntry = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void put(K r3, V r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<K extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable, com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry<K extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable, V>> r0 = r2.keyToEntry
            java.lang.Object r0 = r0.get(r3)
            com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry r0 = (com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap.LinkedEntry) r0
            if (r0 != 0) goto L1d
            com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry r0 = new com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry
            r0.<init>(r3)
            r2.makeTail(r0)
            java.util.Map<K extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable, com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry<K extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable, V>> r1 = r2.keyToEntry
            r1.put(r3, r0)
            goto L20
        L1d:
            r3.offer()
        L20:
            r0.add(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap.put(com.bumptech.glide.load.engine.bitmap_recycle.Poolable, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public V get(K r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<K extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable, com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry<K extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable, V>> r0 = r2.keyToEntry
            java.lang.Object r0 = r0.get(r3)
            com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry r0 = (com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap.LinkedEntry) r0
            if (r0 != 0) goto L1a
            com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry r0 = new com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry
            r0.<init>(r3)
            java.util.Map<K extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable, com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry<K extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable, V>> r1 = r2.keyToEntry
            r1.put(r3, r0)
            goto L1d
        L1a:
            r3.offer()
        L1d:
            r2.makeHead(r0)
            java.lang.Object r3 = r0.removeLast()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap.get(com.bumptech.glide.load.engine.bitmap_recycle.Poolable):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public V removeLast() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry<K extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable, V> r0 = r3.head
            com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry<K, V> r0 = r0.prev
        L9:
            com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry<K extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable, V> r1 = r3.head
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L2c
            java.lang.Object r1 = r0.removeLast()
            if (r1 == 0) goto L18
            return r1
        L18:
            removeEntry(r0)
            java.util.Map<K extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable, com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry<K extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable, V>> r1 = r3.keyToEntry
            K r2 = r0.key
            r1.remove(r2)
            K r1 = r0.key
            com.bumptech.glide.load.engine.bitmap_recycle.Poolable r1 = (com.bumptech.glide.load.engine.bitmap_recycle.Poolable) r1
            r1.offer()
            com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry<K, V> r0 = r0.prev
            goto L9
        L2c:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap.removeLast():java.lang.Object");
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
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "GroupedLinkedMap( "
            r0.<init>(r1)
            com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry<K extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable, V> r1 = r4.head
            com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry<K, V> r1 = r1.next
            r2 = 0
        L11:
            com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry<K extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable, V> r3 = r4.head
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L3c
            r2 = 123(0x7b, float:1.72E-43)
            java.lang.StringBuilder r2 = r0.append(r2)
            K r3 = r1.key
            java.lang.StringBuilder r2 = r2.append(r3)
            r3 = 58
            java.lang.StringBuilder r2 = r2.append(r3)
            int r3 = r1.size()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = "}, "
            r2.append(r3)
            com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry<K, V> r1 = r1.next
            r2 = 1
            goto L11
        L3c:
            if (r2 == 0) goto L4b
            int r1 = r0.length()
            int r1 = r1 + (-2)
            int r2 = r0.length()
            r0.delete(r1, r2)
        L4b:
            java.lang.String r1 = " )"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void makeHead(com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap.LinkedEntry<K, V> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            removeEntry(r2)
            com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry<K extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable, V> r0 = r1.head
            r2.prev = r0
            com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry<K extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable, V> r0 = r1.head
            com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry<K, V> r0 = r0.next
            r2.next = r0
            updateEntry(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap.makeHead(com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void makeTail(com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap.LinkedEntry<K, V> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            removeEntry(r2)
            com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry<K extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable, V> r0 = r1.head
            com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry<K, V> r0 = r0.prev
            r2.prev = r0
            com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry<K extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable, V> r0 = r1.head
            r2.next = r0
            updateEntry(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap.makeTail(com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static <K, V> void updateEntry(com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap.LinkedEntry<K, V> r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry<K, V> r0 = r1.next
            r0.prev = r1
            com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry<K, V> r0 = r1.prev
            r0.next = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap.updateEntry(com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static <K, V> void removeEntry(com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap.LinkedEntry<K, V> r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry<K, V> r0 = r2.prev
            com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry<K, V> r1 = r2.next
            r0.next = r1
            com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry<K, V> r0 = r2.next
            com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry<K, V> r2 = r2.prev
            r0.prev = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap.removeEntry(com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap$LinkedEntry):void");
    }

    private static class LinkedEntry<K, V> {
        final K key;
        LinkedEntry<K, V> next;
        LinkedEntry<K, V> prev;
        private List<V> values;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        LinkedEntry() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                r1.<init>(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap.LinkedEntry.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        LinkedEntry(K r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.prev = r1
                r1.next = r1
                r1.key = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap.LinkedEntry.<init>(java.lang.Object):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public V removeLast() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.size()
                if (r0 <= 0) goto L14
                java.util.List<V> r1 = r2.values
                int r0 = r0 + (-1)
                java.lang.Object r0 = r1.remove(r0)
                goto L15
            L14:
                r0 = 0
            L15:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap.LinkedEntry.removeLast():java.lang.Object");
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
                java.util.List<V> r0 = r1.values
                if (r0 == 0) goto Le
                int r0 = r0.size()
                goto Lf
            Le:
                r0 = 0
            Lf:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap.LinkedEntry.size():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void add(V r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<V> r0 = r1.values
                if (r0 != 0) goto L10
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.values = r0
            L10:
                java.util.List<V> r0 = r1.values
                r0.add(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.bitmap_recycle.GroupedLinkedMap.LinkedEntry.add(java.lang.Object):void");
        }
    }
}
