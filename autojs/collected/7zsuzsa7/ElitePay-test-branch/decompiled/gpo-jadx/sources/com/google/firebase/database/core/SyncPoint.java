package com.google.firebase.database.core;

import com.google.firebase.database.core.persistence.PersistenceManager;
import com.google.firebase.database.core.view.QueryParams;
import com.google.firebase.database.core.view.View;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class SyncPoint {
    private final PersistenceManager persistenceManager;
    private final Map<QueryParams, View> views;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public SyncPoint(com.google.firebase.database.core.persistence.PersistenceManager r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.views = r0
            r1.persistenceManager = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncPoint.<init>(com.google.firebase.database.core.persistence.PersistenceManager):void");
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
            java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.view.View> r0 = r1.views
            boolean r0 = r0.isEmpty()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncPoint.isEmpty():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<com.google.firebase.database.core.view.DataEvent> applyOperationToView(com.google.firebase.database.core.view.View r5, com.google.firebase.database.core.operation.Operation r6, com.google.firebase.database.core.WriteTreeRef r7, com.google.firebase.database.snapshot.Node r8) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.View$OperationResult r6 = r5.applyOperation(r6, r7, r8)
            com.google.firebase.database.core.view.QuerySpec r7 = r5.getQuery()
            boolean r7 = r7.loadsAllData()
            if (r7 != 0) goto L60
            java.util.HashSet r7 = new java.util.HashSet
            r7.<init>()
            java.util.HashSet r8 = new java.util.HashSet
            r8.<init>()
            java.util.List<com.google.firebase.database.core.view.Change> r0 = r6.changes
            java.util.Iterator r0 = r0.iterator()
        L23:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L4b
            java.lang.Object r1 = r0.next()
            com.google.firebase.database.core.view.Change r1 = (com.google.firebase.database.core.view.Change) r1
            com.google.firebase.database.core.view.Event$EventType r2 = r1.getEventType()
            com.google.firebase.database.core.view.Event$EventType r3 = com.google.firebase.database.core.view.Event.EventType.CHILD_ADDED
            if (r2 != r3) goto L3f
            com.google.firebase.database.snapshot.ChildKey r1 = r1.getChildKey()
            r8.add(r1)
            goto L23
        L3f:
            com.google.firebase.database.core.view.Event$EventType r3 = com.google.firebase.database.core.view.Event.EventType.CHILD_REMOVED
            if (r2 != r3) goto L23
            com.google.firebase.database.snapshot.ChildKey r1 = r1.getChildKey()
            r7.add(r1)
            goto L23
        L4b:
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto L57
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto L60
        L57:
            com.google.firebase.database.core.persistence.PersistenceManager r0 = r4.persistenceManager
            com.google.firebase.database.core.view.QuerySpec r5 = r5.getQuery()
            r0.updateTrackedQueryKeys(r5, r8, r7)
        L60:
            java.util.List<com.google.firebase.database.core.view.DataEvent> r5 = r6.events
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncPoint.applyOperationToView(com.google.firebase.database.core.view.View, com.google.firebase.database.core.operation.Operation, com.google.firebase.database.core.WriteTreeRef, com.google.firebase.database.snapshot.Node):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<com.google.firebase.database.core.view.DataEvent> applyOperation(com.google.firebase.database.core.operation.Operation r4, com.google.firebase.database.core.WriteTreeRef r5, com.google.firebase.database.snapshot.Node r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.operation.OperationSource r0 = r4.getSource()
            com.google.firebase.database.core.view.QueryParams r0 = r0.getQueryParams()
            if (r0 == 0) goto L24
            java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.view.View> r1 = r3.views
            java.lang.Object r0 = r1.get(r0)
            com.google.firebase.database.core.view.View r0 = (com.google.firebase.database.core.view.View) r0
            if (r0 == 0) goto L1b
            r1 = 1
            goto L1c
        L1b:
            r1 = 0
        L1c:
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r1)
            java.util.List r4 = r3.applyOperationToView(r0, r4, r5, r6)
            return r4
        L24:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.view.View> r1 = r3.views
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L33:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L4d
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getValue()
            com.google.firebase.database.core.view.View r2 = (com.google.firebase.database.core.view.View) r2
            java.util.List r2 = r3.applyOperationToView(r2, r4, r5, r6)
            r0.addAll(r2)
            goto L33
        L4d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncPoint.applyOperation(com.google.firebase.database.core.operation.Operation, com.google.firebase.database.core.WriteTreeRef, com.google.firebase.database.snapshot.Node):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.view.View getView(com.google.firebase.database.core.view.QuerySpec r5, com.google.firebase.database.core.WriteTreeRef r6, com.google.firebase.database.core.view.CacheNode r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.view.View> r0 = r4.views
            com.google.firebase.database.core.view.QueryParams r1 = r5.getParams()
            java.lang.Object r0 = r0.get(r1)
            com.google.firebase.database.core.view.View r0 = (com.google.firebase.database.core.view.View) r0
            if (r0 != 0) goto L54
            boolean r0 = r7.isFullyInitialized()
            if (r0 == 0) goto L1e
            com.google.firebase.database.snapshot.Node r0 = r7.getNode()
            goto L1f
        L1e:
            r0 = 0
        L1f:
            com.google.firebase.database.snapshot.Node r0 = r6.calcCompleteEventCache(r0)
            r1 = 0
            if (r0 == 0) goto L28
            r6 = 1
            goto L3c
        L28:
            com.google.firebase.database.snapshot.Node r0 = r7.getNode()
            if (r0 == 0) goto L33
            com.google.firebase.database.snapshot.Node r0 = r7.getNode()
            goto L37
        L33:
            com.google.firebase.database.snapshot.EmptyNode r0 = com.google.firebase.database.snapshot.EmptyNode.Empty()
        L37:
            com.google.firebase.database.snapshot.Node r0 = r6.calcCompleteEventChildren(r0)
            r6 = r1
        L3c:
            com.google.firebase.database.snapshot.Index r2 = r5.getIndex()
            com.google.firebase.database.snapshot.IndexedNode r0 = com.google.firebase.database.snapshot.IndexedNode.from(r0, r2)
            com.google.firebase.database.core.view.ViewCache r2 = new com.google.firebase.database.core.view.ViewCache
            com.google.firebase.database.core.view.CacheNode r3 = new com.google.firebase.database.core.view.CacheNode
            r3.<init>(r0, r6, r1)
            r2.<init>(r3, r7)
            com.google.firebase.database.core.view.View r6 = new com.google.firebase.database.core.view.View
            r6.<init>(r5, r2)
            return r6
        L54:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncPoint.getView(com.google.firebase.database.core.view.QuerySpec, com.google.firebase.database.core.WriteTreeRef, com.google.firebase.database.core.view.CacheNode):com.google.firebase.database.core.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<com.google.firebase.database.core.view.DataEvent> addEventRegistration(com.google.firebase.database.core.EventRegistration r4, com.google.firebase.database.core.WriteTreeRef r5, com.google.firebase.database.core.view.CacheNode r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.QuerySpec r0 = r4.getQuerySpec()
            com.google.firebase.database.core.view.View r5 = r3.getView(r0, r5, r6)
            boolean r6 = r0.loadsAllData()
            if (r6 != 0) goto L39
            java.util.HashSet r6 = new java.util.HashSet
            r6.<init>()
            com.google.firebase.database.snapshot.Node r1 = r5.getEventCache()
            java.util.Iterator r1 = r1.iterator()
        L20:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L34
            java.lang.Object r2 = r1.next()
            com.google.firebase.database.snapshot.NamedNode r2 = (com.google.firebase.database.snapshot.NamedNode) r2
            com.google.firebase.database.snapshot.ChildKey r2 = r2.getName()
            r6.add(r2)
            goto L20
        L34:
            com.google.firebase.database.core.persistence.PersistenceManager r1 = r3.persistenceManager
            r1.setTrackedQueryKeys(r0, r6)
        L39:
            java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.view.View> r6 = r3.views
            com.google.firebase.database.core.view.QueryParams r1 = r0.getParams()
            boolean r6 = r6.containsKey(r1)
            if (r6 != 0) goto L4e
            java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.view.View> r6 = r3.views
            com.google.firebase.database.core.view.QueryParams r1 = r0.getParams()
            r6.put(r1, r5)
        L4e:
            java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.view.View> r6 = r3.views
            com.google.firebase.database.core.view.QueryParams r0 = r0.getParams()
            r6.put(r0, r5)
            r5.addEventRegistration(r4)
            java.util.List r4 = r5.getInitialEvents(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncPoint.addEventRegistration(com.google.firebase.database.core.EventRegistration, com.google.firebase.database.core.WriteTreeRef, com.google.firebase.database.core.view.CacheNode):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.utilities.Pair<java.util.List<com.google.firebase.database.core.view.QuerySpec>, java.util.List<com.google.firebase.database.core.view.Event>> removeEventRegistration(com.google.firebase.database.core.view.QuerySpec r7, com.google.firebase.database.core.EventRegistration r8, com.google.firebase.database.DatabaseError r9) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            boolean r2 = r6.hasCompleteView()
            boolean r3 = r7.isDefault()
            if (r3 == 0) goto L57
            java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.view.View> r3 = r6.views
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L23:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L8c
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r4 = r4.getValue()
            com.google.firebase.database.core.view.View r4 = (com.google.firebase.database.core.view.View) r4
            java.util.List r5 = r4.removeEventRegistration(r8, r9)
            r1.addAll(r5)
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L23
            r3.remove()
            com.google.firebase.database.core.view.QuerySpec r5 = r4.getQuery()
            boolean r5 = r5.loadsAllData()
            if (r5 != 0) goto L23
            com.google.firebase.database.core.view.QuerySpec r4 = r4.getQuery()
            r0.add(r4)
            goto L23
        L57:
            java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.view.View> r3 = r6.views
            com.google.firebase.database.core.view.QueryParams r4 = r7.getParams()
            java.lang.Object r3 = r3.get(r4)
            com.google.firebase.database.core.view.View r3 = (com.google.firebase.database.core.view.View) r3
            if (r3 == 0) goto L8c
            java.util.List r8 = r3.removeEventRegistration(r8, r9)
            r1.addAll(r8)
            boolean r8 = r3.isEmpty()
            if (r8 == 0) goto L8c
            java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.view.View> r8 = r6.views
            com.google.firebase.database.core.view.QueryParams r9 = r7.getParams()
            r8.remove(r9)
            com.google.firebase.database.core.view.QuerySpec r8 = r3.getQuery()
            boolean r8 = r8.loadsAllData()
            if (r8 != 0) goto L8c
            com.google.firebase.database.core.view.QuerySpec r8 = r3.getQuery()
            r0.add(r8)
        L8c:
            if (r2 == 0) goto L9f
            boolean r8 = r6.hasCompleteView()
            if (r8 != 0) goto L9f
            com.google.firebase.database.core.Path r7 = r7.getPath()
            com.google.firebase.database.core.view.QuerySpec r7 = com.google.firebase.database.core.view.QuerySpec.defaultQueryAtPath(r7)
            r0.add(r7)
        L9f:
            com.google.firebase.database.core.utilities.Pair r7 = new com.google.firebase.database.core.utilities.Pair
            r7.<init>(r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncPoint.removeEventRegistration(com.google.firebase.database.core.view.QuerySpec, com.google.firebase.database.core.EventRegistration, com.google.firebase.database.DatabaseError):com.google.firebase.database.core.utilities.Pair");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<com.google.firebase.database.core.view.View> getQueryViews() {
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
            java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.view.View> r1 = r4.views
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L14:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L34
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getValue()
            com.google.firebase.database.core.view.View r2 = (com.google.firebase.database.core.view.View) r2
            com.google.firebase.database.core.view.QuerySpec r3 = r2.getQuery()
            boolean r3 = r3.loadsAllData()
            if (r3 != 0) goto L14
            r0.add(r2)
            goto L14
        L34:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncPoint.getQueryViews():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.Node getCompleteServerCache(com.google.firebase.database.core.Path r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.view.View> r0 = r3.views
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L26
            java.lang.Object r1 = r0.next()
            com.google.firebase.database.core.view.View r1 = (com.google.firebase.database.core.view.View) r1
            com.google.firebase.database.snapshot.Node r2 = r1.getCompleteServerCache(r4)
            if (r2 == 0) goto Lf
            com.google.firebase.database.snapshot.Node r4 = r1.getCompleteServerCache(r4)
            return r4
        L26:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncPoint.getCompleteServerCache(com.google.firebase.database.core.Path):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.view.View viewForQuery(com.google.firebase.database.core.view.QuerySpec r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.loadsAllData()
            if (r0 == 0) goto L10
            com.google.firebase.database.core.view.View r2 = r1.getCompleteView()
            return r2
        L10:
            java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.view.View> r0 = r1.views
            com.google.firebase.database.core.view.QueryParams r2 = r2.getParams()
            java.lang.Object r2 = r0.get(r2)
            com.google.firebase.database.core.view.View r2 = (com.google.firebase.database.core.view.View) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncPoint.viewForQuery(com.google.firebase.database.core.view.QuerySpec):com.google.firebase.database.core.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean viewExistsForQuery(com.google.firebase.database.core.view.QuerySpec r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.View r2 = r1.viewForQuery(r2)
            if (r2 == 0) goto Ld
            r2 = 1
            goto Le
        Ld:
            r2 = 0
        Le:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncPoint.viewExistsForQuery(com.google.firebase.database.core.view.QuerySpec):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean hasCompleteView() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.View r0 = r1.getCompleteView()
            if (r0 == 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncPoint.hasCompleteView():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.view.View getCompleteView() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.view.View> r0 = r3.views
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2c
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getValue()
            com.google.firebase.database.core.view.View r1 = (com.google.firebase.database.core.view.View) r1
            com.google.firebase.database.core.view.QuerySpec r2 = r1.getQuery()
            boolean r2 = r2.loadsAllData()
            if (r2 == 0) goto Lf
            return r1
        L2c:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncPoint.getCompleteView():com.google.firebase.database.core.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.view.View> getViews() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<com.google.firebase.database.core.view.QueryParams, com.google.firebase.database.core.view.View> r0 = r1.views
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.SyncPoint.getViews():java.util.Map");
    }
}
