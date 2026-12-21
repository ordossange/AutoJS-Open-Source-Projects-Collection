package com.google.firebase.database.core.view;

import com.google.firebase.database.core.EventRegistration;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class View {
    private final EventGenerator eventGenerator;
    private final List<EventRegistration> eventRegistrations;
    private final ViewProcessor processor;
    private final QuerySpec query;
    private ViewCache viewCache;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public View(com.google.firebase.database.core.view.QuerySpec r8, com.google.firebase.database.core.view.ViewCache r9) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r7.<init>()
            r7.query = r8
            com.google.firebase.database.core.view.filter.IndexedFilter r0 = new com.google.firebase.database.core.view.filter.IndexedFilter
            com.google.firebase.database.snapshot.Index r1 = r8.getIndex()
            r0.<init>(r1)
            com.google.firebase.database.core.view.QueryParams r1 = r8.getParams()
            com.google.firebase.database.core.view.filter.NodeFilter r1 = r1.getNodeFilter()
            com.google.firebase.database.core.view.ViewProcessor r2 = new com.google.firebase.database.core.view.ViewProcessor
            r2.<init>(r1)
            r7.processor = r2
            com.google.firebase.database.core.view.CacheNode r2 = r9.getServerCache()
            com.google.firebase.database.core.view.CacheNode r9 = r9.getEventCache()
            com.google.firebase.database.snapshot.EmptyNode r3 = com.google.firebase.database.snapshot.EmptyNode.Empty()
            com.google.firebase.database.snapshot.Index r4 = r8.getIndex()
            com.google.firebase.database.snapshot.IndexedNode r3 = com.google.firebase.database.snapshot.IndexedNode.from(r3, r4)
            com.google.firebase.database.snapshot.IndexedNode r4 = r2.getIndexedNode()
            r5 = 0
            com.google.firebase.database.snapshot.IndexedNode r4 = r0.updateFullNode(r3, r4, r5)
            com.google.firebase.database.snapshot.IndexedNode r6 = r9.getIndexedNode()
            com.google.firebase.database.snapshot.IndexedNode r3 = r1.updateFullNode(r3, r6, r5)
            com.google.firebase.database.core.view.CacheNode r5 = new com.google.firebase.database.core.view.CacheNode
            boolean r2 = r2.isFullyInitialized()
            boolean r0 = r0.filtersNodes()
            r5.<init>(r4, r2, r0)
            com.google.firebase.database.core.view.CacheNode r0 = new com.google.firebase.database.core.view.CacheNode
            boolean r9 = r9.isFullyInitialized()
            boolean r1 = r1.filtersNodes()
            r0.<init>(r3, r9, r1)
            com.google.firebase.database.core.view.ViewCache r9 = new com.google.firebase.database.core.view.ViewCache
            r9.<init>(r0, r5)
            r7.viewCache = r9
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r7.eventRegistrations = r9
            com.google.firebase.database.core.view.EventGenerator r9 = new com.google.firebase.database.core.view.EventGenerator
            r9.<init>(r8)
            r7.eventGenerator = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.View.<init>(com.google.firebase.database.core.view.QuerySpec, com.google.firebase.database.core.view.ViewCache):void");
    }

    public static class OperationResult {
        public final List<Change> changes;
        public final List<DataEvent> events;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public OperationResult(java.util.List<com.google.firebase.database.core.view.DataEvent> r2, java.util.List<com.google.firebase.database.core.view.Change> r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.events = r2
                r1.changes = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.View.OperationResult.<init>(java.util.List, java.util.List):void");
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
    public com.google.firebase.database.core.view.QuerySpec getQuery() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.QuerySpec r0 = r1.query
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.View.getQuery():com.google.firebase.database.core.view.QuerySpec");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.Node getCompleteNode() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.ViewCache r0 = r1.viewCache
            com.google.firebase.database.snapshot.Node r0 = r0.getCompleteEventSnap()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.View.getCompleteNode():com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.Node getServerCache() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.ViewCache r0 = r1.viewCache
            com.google.firebase.database.core.view.CacheNode r0 = r0.getServerCache()
            com.google.firebase.database.snapshot.Node r0 = r0.getNode()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.View.getServerCache():com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.Node getEventCache() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.ViewCache r0 = r1.viewCache
            com.google.firebase.database.core.view.CacheNode r0 = r0.getEventCache()
            com.google.firebase.database.snapshot.Node r0 = r0.getNode()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.View.getEventCache():com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.Node getCompleteServerCache(com.google.firebase.database.core.Path r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.ViewCache r0 = r2.viewCache
            com.google.firebase.database.snapshot.Node r0 = r0.getCompleteServerSnap()
            if (r0 == 0) goto L2e
            com.google.firebase.database.core.view.QuerySpec r1 = r2.query
            boolean r1 = r1.loadsAllData()
            if (r1 != 0) goto L29
            boolean r1 = r3.isEmpty()
            if (r1 != 0) goto L2e
            com.google.firebase.database.snapshot.ChildKey r1 = r3.getFront()
            com.google.firebase.database.snapshot.Node r1 = r0.getImmediateChild(r1)
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L2e
        L29:
            com.google.firebase.database.snapshot.Node r3 = r0.getChild(r3)
            return r3
        L2e:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.View.getCompleteServerCache(com.google.firebase.database.core.Path):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isEmpty() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.google.firebase.database.core.EventRegistration> r0 = r1.eventRegistrations
            boolean r0 = r0.isEmpty()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.View.isEmpty():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addEventRegistration(com.google.firebase.database.core.EventRegistration r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.google.firebase.database.core.EventRegistration> r0 = r1.eventRegistrations
            r0.add(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.View.addEventRegistration(com.google.firebase.database.core.EventRegistration):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<com.google.firebase.database.core.view.Event> removeEventRegistration(com.google.firebase.database.core.EventRegistration r7, com.google.firebase.database.DatabaseError r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r8 == 0) goto L38
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            if (r7 != 0) goto L11
            r2 = 1
            goto L12
        L11:
            r2 = r0
        L12:
            java.lang.String r3 = "A cancel should cancel all event registrations"
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r2, r3)
            com.google.firebase.database.core.view.QuerySpec r2 = r6.query
            com.google.firebase.database.core.Path r2 = r2.getPath()
            java.util.List<com.google.firebase.database.core.EventRegistration> r3 = r6.eventRegistrations
            java.util.Iterator r3 = r3.iterator()
        L23:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L3c
            java.lang.Object r4 = r3.next()
            com.google.firebase.database.core.EventRegistration r4 = (com.google.firebase.database.core.EventRegistration) r4
            com.google.firebase.database.core.view.CancelEvent r5 = new com.google.firebase.database.core.view.CancelEvent
            r5.<init>(r4, r8, r2)
            r1.add(r5)
            goto L23
        L38:
            java.util.List r1 = java.util.Collections.emptyList()
        L3c:
            if (r7 == 0) goto L75
            r8 = -1
            r2 = r8
        L40:
            java.util.List<com.google.firebase.database.core.EventRegistration> r3 = r6.eventRegistrations
            int r3 = r3.size()
            if (r0 >= r3) goto L61
            java.util.List<com.google.firebase.database.core.EventRegistration> r3 = r6.eventRegistrations
            java.lang.Object r3 = r3.get(r0)
            com.google.firebase.database.core.EventRegistration r3 = (com.google.firebase.database.core.EventRegistration) r3
            boolean r4 = r3.isSameListener(r7)
            if (r4 == 0) goto L5e
            boolean r2 = r3.isZombied()
            if (r2 == 0) goto L5d
            goto L62
        L5d:
            r2 = r0
        L5e:
            int r0 = r0 + 1
            goto L40
        L61:
            r0 = r2
        L62:
            if (r0 == r8) goto L90
            java.util.List<com.google.firebase.database.core.EventRegistration> r7 = r6.eventRegistrations
            java.lang.Object r7 = r7.get(r0)
            com.google.firebase.database.core.EventRegistration r7 = (com.google.firebase.database.core.EventRegistration) r7
            java.util.List<com.google.firebase.database.core.EventRegistration> r8 = r6.eventRegistrations
            r8.remove(r0)
            r7.zombify()
            goto L90
        L75:
            java.util.List<com.google.firebase.database.core.EventRegistration> r7 = r6.eventRegistrations
            java.util.Iterator r7 = r7.iterator()
        L7b:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L8b
            java.lang.Object r8 = r7.next()
            com.google.firebase.database.core.EventRegistration r8 = (com.google.firebase.database.core.EventRegistration) r8
            r8.zombify()
            goto L7b
        L8b:
            java.util.List<com.google.firebase.database.core.EventRegistration> r7 = r6.eventRegistrations
            r7.clear()
        L90:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.View.removeEventRegistration(com.google.firebase.database.core.EventRegistration, com.google.firebase.database.DatabaseError):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.view.View.OperationResult applyOperation(com.google.firebase.database.core.operation.Operation r5, com.google.firebase.database.core.WriteTreeRef r6, com.google.firebase.database.snapshot.Node r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.operation.Operation$OperationType r0 = r5.getType()
            com.google.firebase.database.core.operation.Operation$OperationType r1 = com.google.firebase.database.core.operation.Operation.OperationType.Merge
            r2 = 0
            r3 = 1
            if (r0 != r1) goto L39
            com.google.firebase.database.core.operation.OperationSource r0 = r5.getSource()
            com.google.firebase.database.core.view.QueryParams r0 = r0.getQueryParams()
            if (r0 == 0) goto L39
            com.google.firebase.database.core.view.ViewCache r0 = r4.viewCache
            com.google.firebase.database.snapshot.Node r0 = r0.getCompleteServerSnap()
            if (r0 == 0) goto L23
            r0 = r3
            goto L24
        L23:
            r0 = r2
        L24:
            java.lang.String r1 = "We should always have a full cache before handling merges"
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r0, r1)
            com.google.firebase.database.core.view.ViewCache r0 = r4.viewCache
            com.google.firebase.database.snapshot.Node r0 = r0.getCompleteEventSnap()
            if (r0 == 0) goto L33
            r0 = r3
            goto L34
        L33:
            r0 = r2
        L34:
            java.lang.String r1 = "Missing event cache, even though we have a server cache"
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r0, r1)
        L39:
            com.google.firebase.database.core.view.ViewCache r0 = r4.viewCache
            com.google.firebase.database.core.view.ViewProcessor r1 = r4.processor
            com.google.firebase.database.core.view.ViewProcessor$ProcessorResult r5 = r1.applyOperation(r0, r5, r6, r7)
            com.google.firebase.database.core.view.ViewCache r6 = r5.viewCache
            com.google.firebase.database.core.view.CacheNode r6 = r6.getServerCache()
            boolean r6 = r6.isFullyInitialized()
            if (r6 != 0) goto L57
            com.google.firebase.database.core.view.CacheNode r6 = r0.getServerCache()
            boolean r6 = r6.isFullyInitialized()
            if (r6 != 0) goto L58
        L57:
            r2 = r3
        L58:
            java.lang.String r6 = "Once a server snap is complete, it should never go back"
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r2, r6)
            com.google.firebase.database.core.view.ViewCache r6 = r5.viewCache
            r4.viewCache = r6
            java.util.List<com.google.firebase.database.core.view.Change> r6 = r5.changes
            com.google.firebase.database.core.view.ViewCache r7 = r5.viewCache
            com.google.firebase.database.core.view.CacheNode r7 = r7.getEventCache()
            com.google.firebase.database.snapshot.IndexedNode r7 = r7.getIndexedNode()
            r0 = 0
            java.util.List r6 = r4.generateEventsForChanges(r6, r7, r0)
            com.google.firebase.database.core.view.View$OperationResult r7 = new com.google.firebase.database.core.view.View$OperationResult
            java.util.List<com.google.firebase.database.core.view.Change> r5 = r5.changes
            r7.<init>(r6, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.View.applyOperation(com.google.firebase.database.core.operation.Operation, com.google.firebase.database.core.WriteTreeRef, com.google.firebase.database.snapshot.Node):com.google.firebase.database.core.view.View$OperationResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<com.google.firebase.database.core.view.DataEvent> getInitialEvents(com.google.firebase.database.core.EventRegistration r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.ViewCache r0 = r5.viewCache
            com.google.firebase.database.core.view.CacheNode r0 = r0.getEventCache()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.google.firebase.database.snapshot.Node r2 = r0.getNode()
            java.util.Iterator r2 = r2.iterator()
        L18:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L34
            java.lang.Object r3 = r2.next()
            com.google.firebase.database.snapshot.NamedNode r3 = (com.google.firebase.database.snapshot.NamedNode) r3
            com.google.firebase.database.snapshot.ChildKey r4 = r3.getName()
            com.google.firebase.database.snapshot.Node r3 = r3.getNode()
            com.google.firebase.database.core.view.Change r3 = com.google.firebase.database.core.view.Change.childAddedChange(r4, r3)
            r1.add(r3)
            goto L18
        L34:
            boolean r2 = r0.isFullyInitialized()
            if (r2 == 0) goto L45
            com.google.firebase.database.snapshot.IndexedNode r2 = r0.getIndexedNode()
            com.google.firebase.database.core.view.Change r2 = com.google.firebase.database.core.view.Change.valueChange(r2)
            r1.add(r2)
        L45:
            com.google.firebase.database.snapshot.IndexedNode r0 = r0.getIndexedNode()
            java.util.List r6 = r5.generateEventsForChanges(r1, r0, r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.View.getInitialEvents(com.google.firebase.database.core.EventRegistration):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<com.google.firebase.database.core.view.DataEvent> generateEventsForChanges(java.util.List<com.google.firebase.database.core.view.Change> r3, com.google.firebase.database.snapshot.IndexedNode r4, com.google.firebase.database.core.EventRegistration r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 != 0) goto La
            java.util.List<com.google.firebase.database.core.EventRegistration> r5 = r2.eventRegistrations
            goto L14
        La:
            r0 = 1
            com.google.firebase.database.core.EventRegistration[] r0 = new com.google.firebase.database.core.EventRegistration[r0]
            r1 = 0
            r0[r1] = r5
            java.util.List r5 = java.util.Arrays.asList(r0)
        L14:
            com.google.firebase.database.core.view.EventGenerator r0 = r2.eventGenerator
            java.util.List r3 = r0.generateEventsForChanges(r3, r4, r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.View.generateEventsForChanges(java.util.List, com.google.firebase.database.snapshot.IndexedNode, com.google.firebase.database.core.EventRegistration):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.util.List<com.google.firebase.database.core.EventRegistration> getEventRegistrations() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.google.firebase.database.core.EventRegistration> r0 = r1.eventRegistrations
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.View.getEventRegistrations():java.util.List");
    }
}
