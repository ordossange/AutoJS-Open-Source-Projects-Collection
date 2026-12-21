package com.google.firebase.database.core.view;

import com.google.firebase.database.snapshot.Index;

/* JADX INFO: loaded from: classes.dex */
public class EventGenerator {
    private final Index index;
    private final QuerySpec query;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.snapshot.Index access$000(com.google.firebase.database.core.view.EventGenerator r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Index r1 = r1.index
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.EventGenerator.access$000(com.google.firebase.database.core.view.EventGenerator):com.google.firebase.database.snapshot.Index");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public EventGenerator(com.google.firebase.database.core.view.QuerySpec r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.query = r2
            com.google.firebase.database.snapshot.Index r2 = r2.getIndex()
            r1.index = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.EventGenerator.<init>(com.google.firebase.database.core.view.QuerySpec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void generateEventsForType(java.util.List<com.google.firebase.database.core.view.DataEvent> r5, com.google.firebase.database.core.view.Event.EventType r6, java.util.List<com.google.firebase.database.core.view.Change> r7, java.util.List<com.google.firebase.database.core.EventRegistration> r8, com.google.firebase.database.snapshot.IndexedNode r9) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r7 = r7.iterator()
        Le:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L28
            java.lang.Object r1 = r7.next()
            com.google.firebase.database.core.view.Change r1 = (com.google.firebase.database.core.view.Change) r1
            com.google.firebase.database.core.view.Event$EventType r2 = r1.getEventType()
            boolean r2 = r2.equals(r6)
            if (r2 == 0) goto Le
            r0.add(r1)
            goto Le
        L28:
            java.util.Comparator r7 = r4.changeComparator()
            java.util.Collections.sort(r0, r7)
            java.util.Iterator r7 = r0.iterator()
        L33:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L5d
            java.lang.Object r0 = r7.next()
            com.google.firebase.database.core.view.Change r0 = (com.google.firebase.database.core.view.Change) r0
            java.util.Iterator r1 = r8.iterator()
        L43:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L33
            java.lang.Object r2 = r1.next()
            com.google.firebase.database.core.EventRegistration r2 = (com.google.firebase.database.core.EventRegistration) r2
            boolean r3 = r2.respondsTo(r6)
            if (r3 == 0) goto L43
            com.google.firebase.database.core.view.DataEvent r2 = r4.generateEvent(r0, r2, r9)
            r5.add(r2)
            goto L43
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.EventGenerator.generateEventsForType(java.util.List, com.google.firebase.database.core.view.Event$EventType, java.util.List, java.util.List, com.google.firebase.database.snapshot.IndexedNode):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.core.view.DataEvent generateEvent(com.google.firebase.database.core.view.Change r4, com.google.firebase.database.core.EventRegistration r5, com.google.firebase.database.snapshot.IndexedNode r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.Event$EventType r0 = r4.getEventType()
            com.google.firebase.database.core.view.Event$EventType r1 = com.google.firebase.database.core.view.Event.EventType.VALUE
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L34
            com.google.firebase.database.core.view.Event$EventType r0 = r4.getEventType()
            com.google.firebase.database.core.view.Event$EventType r1 = com.google.firebase.database.core.view.Event.EventType.CHILD_REMOVED
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L1e
            goto L34
        L1e:
            com.google.firebase.database.snapshot.ChildKey r0 = r4.getChildKey()
            com.google.firebase.database.snapshot.IndexedNode r1 = r4.getIndexedNode()
            com.google.firebase.database.snapshot.Node r1 = r1.getNode()
            com.google.firebase.database.snapshot.Index r2 = r3.index
            com.google.firebase.database.snapshot.ChildKey r6 = r6.getPredecessorChildName(r0, r1, r2)
            com.google.firebase.database.core.view.Change r4 = r4.changeWithPrevName(r6)
        L34:
            com.google.firebase.database.core.view.QuerySpec r6 = r3.query
            com.google.firebase.database.core.view.DataEvent r4 = r5.createEvent(r4, r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.EventGenerator.generateEvent(com.google.firebase.database.core.view.Change, com.google.firebase.database.core.EventRegistration, com.google.firebase.database.snapshot.IndexedNode):com.google.firebase.database.core.view.DataEvent");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<com.google.firebase.database.core.view.DataEvent> generateEventsForChanges(java.util.List<com.google.firebase.database.core.view.Change> r9, com.google.firebase.database.snapshot.IndexedNode r10, java.util.List<com.google.firebase.database.core.EventRegistration> r11) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r0 = r9.iterator()
        L13:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L53
            java.lang.Object r1 = r0.next()
            com.google.firebase.database.core.view.Change r1 = (com.google.firebase.database.core.view.Change) r1
            com.google.firebase.database.core.view.Event$EventType r2 = r1.getEventType()
            com.google.firebase.database.core.view.Event$EventType r3 = com.google.firebase.database.core.view.Event.EventType.CHILD_CHANGED
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L13
            com.google.firebase.database.snapshot.Index r2 = r8.index
            com.google.firebase.database.snapshot.IndexedNode r3 = r1.getOldIndexedNode()
            com.google.firebase.database.snapshot.Node r3 = r3.getNode()
            com.google.firebase.database.snapshot.IndexedNode r4 = r1.getIndexedNode()
            com.google.firebase.database.snapshot.Node r4 = r4.getNode()
            boolean r2 = r2.indexedValueChanged(r3, r4)
            if (r2 == 0) goto L13
            com.google.firebase.database.snapshot.ChildKey r2 = r1.getChildKey()
            com.google.firebase.database.snapshot.IndexedNode r1 = r1.getIndexedNode()
            com.google.firebase.database.core.view.Change r1 = com.google.firebase.database.core.view.Change.childMovedChange(r2, r1)
            r7.add(r1)
            goto L13
        L53:
            com.google.firebase.database.core.view.Event$EventType r2 = com.google.firebase.database.core.view.Event.EventType.CHILD_REMOVED
            r0 = r8
            r1 = r6
            r3 = r9
            r4 = r11
            r5 = r10
            r0.generateEventsForType(r1, r2, r3, r4, r5)
            com.google.firebase.database.core.view.Event$EventType r2 = com.google.firebase.database.core.view.Event.EventType.CHILD_ADDED
            r0.generateEventsForType(r1, r2, r3, r4, r5)
            com.google.firebase.database.core.view.Event$EventType r2 = com.google.firebase.database.core.view.Event.EventType.CHILD_MOVED
            r3 = r7
            r0.generateEventsForType(r1, r2, r3, r4, r5)
            com.google.firebase.database.core.view.Event$EventType r2 = com.google.firebase.database.core.view.Event.EventType.CHILD_CHANGED
            r3 = r9
            r0.generateEventsForType(r1, r2, r3, r4, r5)
            com.google.firebase.database.core.view.Event$EventType r2 = com.google.firebase.database.core.view.Event.EventType.VALUE
            r0.generateEventsForType(r1, r2, r3, r4, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.EventGenerator.generateEventsForChanges(java.util.List, com.google.firebase.database.snapshot.IndexedNode, java.util.List):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.Comparator<com.google.firebase.database.core.view.Change> changeComparator() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.EventGenerator$1 r0 = new com.google.firebase.database.core.view.EventGenerator$1
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.EventGenerator.changeComparator():java.util.Comparator");
    }
}
