package com.google.firebase.database.core.view;

import com.google.firebase.database.core.WriteTreeRef;
import com.google.firebase.database.core.view.filter.NodeFilter;
import com.google.firebase.database.snapshot.Node;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ViewProcessor {
    private static NodeFilter.CompleteChildSource NO_COMPLETE_SOURCE;
    private final NodeFilter filter;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ViewProcessor(com.google.firebase.database.core.view.filter.NodeFilter r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.filter = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.ViewProcessor.<init>(com.google.firebase.database.core.view.filter.NodeFilter):void");
    }

    public static class ProcessorResult {
        public final List<Change> changes;
        public final ViewCache viewCache;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public ProcessorResult(com.google.firebase.database.core.view.ViewCache r2, java.util.List<com.google.firebase.database.core.view.Change> r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.viewCache = r2
                r1.changes = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.ViewProcessor.ProcessorResult.<init>(com.google.firebase.database.core.view.ViewCache, java.util.List):void");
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
    public com.google.firebase.database.core.view.ViewProcessor.ProcessorResult applyOperation(com.google.firebase.database.core.view.ViewCache r10, com.google.firebase.database.core.operation.Operation r11, com.google.firebase.database.core.WriteTreeRef r12, com.google.firebase.database.snapshot.Node r13) {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.ViewProcessor.applyOperation(com.google.firebase.database.core.view.ViewCache, com.google.firebase.database.core.operation.Operation, com.google.firebase.database.core.WriteTreeRef, com.google.firebase.database.snapshot.Node):com.google.firebase.database.core.view.ViewProcessor$ProcessorResult");
    }

    /* JADX INFO: renamed from: com.google.firebase.database.core.view.ViewProcessor$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$google$firebase$database$core$operation$Operation$OperationType;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.core.operation.Operation$OperationType[] r0 = com.google.firebase.database.core.operation.Operation.OperationType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.google.firebase.database.core.view.ViewProcessor.AnonymousClass2.$SwitchMap$com$google$firebase$database$core$operation$Operation$OperationType = r0
                com.google.firebase.database.core.operation.Operation$OperationType r1 = com.google.firebase.database.core.operation.Operation.OperationType.Overwrite     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = com.google.firebase.database.core.view.ViewProcessor.AnonymousClass2.$SwitchMap$com$google$firebase$database$core$operation$Operation$OperationType     // Catch: java.lang.NoSuchFieldError -> L22
                com.google.firebase.database.core.operation.Operation$OperationType r1 = com.google.firebase.database.core.operation.Operation.OperationType.Merge     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                int[] r0 = com.google.firebase.database.core.view.ViewProcessor.AnonymousClass2.$SwitchMap$com$google$firebase$database$core$operation$Operation$OperationType     // Catch: java.lang.NoSuchFieldError -> L2d
                com.google.firebase.database.core.operation.Operation$OperationType r1 = com.google.firebase.database.core.operation.Operation.OperationType.AckUserWrite     // Catch: java.lang.NoSuchFieldError -> L2d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2d
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2d
            L2d:
                int[] r0 = com.google.firebase.database.core.view.ViewProcessor.AnonymousClass2.$SwitchMap$com$google$firebase$database$core$operation$Operation$OperationType     // Catch: java.lang.NoSuchFieldError -> L38
                com.google.firebase.database.core.operation.Operation$OperationType r1 = com.google.firebase.database.core.operation.Operation.OperationType.ListenComplete     // Catch: java.lang.NoSuchFieldError -> L38
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L38
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L38
            L38:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.ViewProcessor.AnonymousClass2.<clinit>():void");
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
    private void maybeAddValueEvent(com.google.firebase.database.core.view.ViewCache r3, com.google.firebase.database.core.view.ViewCache r4, java.util.List<com.google.firebase.database.core.view.Change> r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.CacheNode r4 = r4.getEventCache()
            boolean r0 = r4.isFullyInitialized()
            if (r0 == 0) goto L68
            com.google.firebase.database.snapshot.Node r0 = r4.getNode()
            boolean r0 = r0.isLeafNode()
            if (r0 != 0) goto L26
            com.google.firebase.database.snapshot.Node r0 = r4.getNode()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L24
            goto L26
        L24:
            r0 = 0
            goto L27
        L26:
            r0 = 1
        L27:
            boolean r1 = r5.isEmpty()
            if (r1 == 0) goto L5d
            com.google.firebase.database.core.view.CacheNode r1 = r3.getEventCache()
            boolean r1 = r1.isFullyInitialized()
            if (r1 == 0) goto L5d
            if (r0 == 0) goto L47
            com.google.firebase.database.snapshot.Node r0 = r4.getNode()
            com.google.firebase.database.snapshot.Node r1 = r3.getCompleteEventSnap()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L5d
        L47:
            com.google.firebase.database.snapshot.Node r0 = r4.getNode()
            com.google.firebase.database.snapshot.Node r0 = r0.getPriority()
            com.google.firebase.database.snapshot.Node r3 = r3.getCompleteEventSnap()
            com.google.firebase.database.snapshot.Node r3 = r3.getPriority()
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L68
        L5d:
            com.google.firebase.database.snapshot.IndexedNode r3 = r4.getIndexedNode()
            com.google.firebase.database.core.view.Change r3 = com.google.firebase.database.core.view.Change.valueChange(r3)
            r5.add(r3)
        L68:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.ViewProcessor.maybeAddValueEvent(com.google.firebase.database.core.view.ViewCache, com.google.firebase.database.core.view.ViewCache, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.core.view.ViewCache generateEventCacheAfterServerEvent(com.google.firebase.database.core.view.ViewCache r17, com.google.firebase.database.core.Path r18, com.google.firebase.database.core.WriteTreeRef r19, com.google.firebase.database.core.view.filter.NodeFilter.CompleteChildSource r20, com.google.firebase.database.core.view.filter.ChildChangeAccumulator r21) {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.ViewProcessor.generateEventCacheAfterServerEvent(com.google.firebase.database.core.view.ViewCache, com.google.firebase.database.core.Path, com.google.firebase.database.core.WriteTreeRef, com.google.firebase.database.core.view.filter.NodeFilter$CompleteChildSource, com.google.firebase.database.core.view.filter.ChildChangeAccumulator):com.google.firebase.database.core.view.ViewCache");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.core.view.ViewCache applyServerOverwrite(com.google.firebase.database.core.view.ViewCache r16, com.google.firebase.database.core.Path r17, com.google.firebase.database.snapshot.Node r18, com.google.firebase.database.core.WriteTreeRef r19, com.google.firebase.database.snapshot.Node r20, boolean r21, com.google.firebase.database.core.view.filter.ChildChangeAccumulator r22) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.ViewProcessor.applyServerOverwrite(com.google.firebase.database.core.view.ViewCache, com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node, com.google.firebase.database.core.WriteTreeRef, com.google.firebase.database.snapshot.Node, boolean, com.google.firebase.database.core.view.filter.ChildChangeAccumulator):com.google.firebase.database.core.view.ViewCache");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.core.view.ViewCache applyUserOverwrite(com.google.firebase.database.core.view.ViewCache r9, com.google.firebase.database.core.Path r10, com.google.firebase.database.snapshot.Node r11, com.google.firebase.database.core.WriteTreeRef r12, com.google.firebase.database.snapshot.Node r13, com.google.firebase.database.core.view.filter.ChildChangeAccumulator r14) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.CacheNode r0 = r9.getEventCache()
            com.google.firebase.database.core.view.ViewProcessor$WriteTreeCompleteChildSource r6 = new com.google.firebase.database.core.view.ViewProcessor$WriteTreeCompleteChildSource
            r6.<init>(r12, r9, r13)
            boolean r12 = r10.isEmpty()
            if (r12 == 0) goto L39
            com.google.firebase.database.core.view.filter.NodeFilter r10 = r8.filter
            com.google.firebase.database.snapshot.Index r10 = r10.getIndex()
            com.google.firebase.database.snapshot.IndexedNode r10 = com.google.firebase.database.snapshot.IndexedNode.from(r11, r10)
            com.google.firebase.database.core.view.filter.NodeFilter r11 = r8.filter
            com.google.firebase.database.core.view.CacheNode r12 = r9.getEventCache()
            com.google.firebase.database.snapshot.IndexedNode r12 = r12.getIndexedNode()
            com.google.firebase.database.snapshot.IndexedNode r10 = r11.updateFullNode(r12, r10, r14)
            com.google.firebase.database.core.view.filter.NodeFilter r11 = r8.filter
            boolean r11 = r11.filtersNodes()
            r12 = 1
            com.google.firebase.database.core.view.ViewCache r9 = r9.updateEventSnap(r10, r12, r11)
            goto Lbb
        L39:
            com.google.firebase.database.snapshot.ChildKey r3 = r10.getFront()
            boolean r12 = r3.isPriorityChildName()
            if (r12 == 0) goto L5e
            com.google.firebase.database.core.view.filter.NodeFilter r10 = r8.filter
            com.google.firebase.database.core.view.CacheNode r12 = r9.getEventCache()
            com.google.firebase.database.snapshot.IndexedNode r12 = r12.getIndexedNode()
            com.google.firebase.database.snapshot.IndexedNode r10 = r10.updatePriority(r12, r11)
            boolean r11 = r0.isFullyInitialized()
            boolean r12 = r0.isFiltered()
            com.google.firebase.database.core.view.ViewCache r9 = r9.updateEventSnap(r10, r11, r12)
            goto Lbb
        L5e:
            com.google.firebase.database.core.Path r5 = r10.popFront()
            com.google.firebase.database.snapshot.Node r10 = r0.getNode()
            com.google.firebase.database.snapshot.Node r10 = r10.getImmediateChild(r3)
            boolean r12 = r5.isEmpty()
            if (r12 == 0) goto L72
        L70:
            r4 = r11
            goto L9c
        L72:
            com.google.firebase.database.snapshot.Node r12 = r6.getCompleteChild(r3)
            if (r12 == 0) goto L97
            com.google.firebase.database.snapshot.ChildKey r13 = r5.getBack()
            boolean r13 = r13.isPriorityChildName()
            if (r13 == 0) goto L92
            com.google.firebase.database.core.Path r13 = r5.getParent()
            com.google.firebase.database.snapshot.Node r13 = r12.getChild(r13)
            boolean r13 = r13.isEmpty()
            if (r13 == 0) goto L92
            r4 = r12
            goto L9c
        L92:
            com.google.firebase.database.snapshot.Node r11 = r12.updateChild(r5, r11)
            goto L70
        L97:
            com.google.firebase.database.snapshot.EmptyNode r11 = com.google.firebase.database.snapshot.EmptyNode.Empty()
            goto L70
        L9c:
            boolean r10 = r10.equals(r4)
            if (r10 != 0) goto Lbb
            com.google.firebase.database.core.view.filter.NodeFilter r1 = r8.filter
            com.google.firebase.database.snapshot.IndexedNode r2 = r0.getIndexedNode()
            r7 = r14
            com.google.firebase.database.snapshot.IndexedNode r10 = r1.updateChild(r2, r3, r4, r5, r6, r7)
            boolean r11 = r0.isFullyInitialized()
            com.google.firebase.database.core.view.filter.NodeFilter r12 = r8.filter
            boolean r12 = r12.filtersNodes()
            com.google.firebase.database.core.view.ViewCache r9 = r9.updateEventSnap(r10, r11, r12)
        Lbb:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.ViewProcessor.applyUserOverwrite(com.google.firebase.database.core.view.ViewCache, com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node, com.google.firebase.database.core.WriteTreeRef, com.google.firebase.database.snapshot.Node, com.google.firebase.database.core.view.filter.ChildChangeAccumulator):com.google.firebase.database.core.view.ViewCache");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean cacheHasChild(com.google.firebase.database.core.view.ViewCache r1, com.google.firebase.database.snapshot.ChildKey r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.CacheNode r1 = r1.getEventCache()
            boolean r1 = r1.isCompleteForChild(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.ViewProcessor.cacheHasChild(com.google.firebase.database.core.view.ViewCache, com.google.firebase.database.snapshot.ChildKey):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.core.view.ViewCache applyUserMerge(com.google.firebase.database.core.view.ViewCache r13, com.google.firebase.database.core.Path r14, com.google.firebase.database.core.CompoundWrite r15, com.google.firebase.database.core.WriteTreeRef r16, com.google.firebase.database.snapshot.Node r17, com.google.firebase.database.core.view.filter.ChildChangeAccumulator r18) {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r13
            r1 = r14
            com.google.firebase.database.snapshot.Node r2 = r15.rootWrite()
            if (r2 != 0) goto Lf
            r2 = 1
            goto L10
        Lf:
            r2 = 0
        L10:
            java.lang.String r3 = "Can't have a merge that is an overwrite"
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r2, r3)
            java.util.Iterator r2 = r15.iterator()
            r4 = r0
        L1a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L4d
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r5 = r3.getKey()
            com.google.firebase.database.core.Path r5 = (com.google.firebase.database.core.Path) r5
            com.google.firebase.database.core.Path r5 = r14.child(r5)
            com.google.firebase.database.snapshot.ChildKey r6 = r5.getFront()
            boolean r6 = cacheHasChild(r13, r6)
            if (r6 == 0) goto L1a
            java.lang.Object r3 = r3.getValue()
            r6 = r3
            com.google.firebase.database.snapshot.Node r6 = (com.google.firebase.database.snapshot.Node) r6
            r3 = r12
            r7 = r16
            r8 = r17
            r9 = r18
            com.google.firebase.database.core.view.ViewCache r4 = r3.applyUserOverwrite(r4, r5, r6, r7, r8, r9)
            goto L1a
        L4d:
            java.util.Iterator r2 = r15.iterator()
            r6 = r4
        L52:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L86
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            com.google.firebase.database.core.Path r4 = (com.google.firebase.database.core.Path) r4
            com.google.firebase.database.core.Path r7 = r14.child(r4)
            com.google.firebase.database.snapshot.ChildKey r4 = r7.getFront()
            boolean r4 = cacheHasChild(r13, r4)
            if (r4 != 0) goto L52
            java.lang.Object r3 = r3.getValue()
            r8 = r3
            com.google.firebase.database.snapshot.Node r8 = (com.google.firebase.database.snapshot.Node) r8
            r5 = r12
            r9 = r16
            r10 = r17
            r11 = r18
            com.google.firebase.database.core.view.ViewCache r3 = r5.applyUserOverwrite(r6, r7, r8, r9, r10, r11)
            r6 = r3
            goto L52
        L86:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.ViewProcessor.applyUserMerge(com.google.firebase.database.core.view.ViewCache, com.google.firebase.database.core.Path, com.google.firebase.database.core.CompoundWrite, com.google.firebase.database.core.WriteTreeRef, com.google.firebase.database.snapshot.Node, com.google.firebase.database.core.view.filter.ChildChangeAccumulator):com.google.firebase.database.core.view.ViewCache");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.core.view.ViewCache applyServerMerge(com.google.firebase.database.core.view.ViewCache r16, com.google.firebase.database.core.Path r17, com.google.firebase.database.core.CompoundWrite r18, com.google.firebase.database.core.WriteTreeRef r19, com.google.firebase.database.snapshot.Node r20, boolean r21, com.google.firebase.database.core.view.filter.ChildChangeAccumulator r22) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.ViewProcessor.applyServerMerge(com.google.firebase.database.core.view.ViewCache, com.google.firebase.database.core.Path, com.google.firebase.database.core.CompoundWrite, com.google.firebase.database.core.WriteTreeRef, com.google.firebase.database.snapshot.Node, boolean, com.google.firebase.database.core.view.filter.ChildChangeAccumulator):com.google.firebase.database.core.view.ViewCache");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.core.view.ViewCache ackUserWrite(com.google.firebase.database.core.view.ViewCache r10, com.google.firebase.database.core.Path r11, com.google.firebase.database.core.utilities.ImmutableTree<java.lang.Boolean> r12, com.google.firebase.database.core.WriteTreeRef r13, com.google.firebase.database.snapshot.Node r14, com.google.firebase.database.core.view.filter.ChildChangeAccumulator r15) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Node r0 = r13.shadowingWrite(r11)
            if (r0 == 0) goto Lc
            return r10
        Lc:
            com.google.firebase.database.core.view.CacheNode r0 = r10.getServerCache()
            boolean r7 = r0.isFiltered()
            com.google.firebase.database.core.view.CacheNode r0 = r10.getServerCache()
            java.lang.Object r1 = r12.getValue()
            if (r1 == 0) goto L7a
            boolean r12 = r11.isEmpty()
            if (r12 == 0) goto L2a
            boolean r12 = r0.isFullyInitialized()
            if (r12 != 0) goto L30
        L2a:
            boolean r12 = r0.isCompleteForPath(r11)
            if (r12 == 0) goto L43
        L30:
            com.google.firebase.database.snapshot.Node r12 = r0.getNode()
            com.google.firebase.database.snapshot.Node r4 = r12.getChild(r11)
            r1 = r9
            r2 = r10
            r3 = r11
            r5 = r13
            r6 = r14
            r8 = r15
            com.google.firebase.database.core.view.ViewCache r10 = r1.applyServerOverwrite(r2, r3, r4, r5, r6, r7, r8)
            return r10
        L43:
            boolean r12 = r11.isEmpty()
            if (r12 == 0) goto L79
            com.google.firebase.database.core.CompoundWrite r12 = com.google.firebase.database.core.CompoundWrite.emptyWrite()
            com.google.firebase.database.snapshot.Node r0 = r0.getNode()
            java.util.Iterator r0 = r0.iterator()
            r4 = r12
        L56:
            boolean r12 = r0.hasNext()
            if (r12 == 0) goto L6f
            java.lang.Object r12 = r0.next()
            com.google.firebase.database.snapshot.NamedNode r12 = (com.google.firebase.database.snapshot.NamedNode) r12
            com.google.firebase.database.snapshot.ChildKey r1 = r12.getName()
            com.google.firebase.database.snapshot.Node r12 = r12.getNode()
            com.google.firebase.database.core.CompoundWrite r4 = r4.addWrite(r1, r12)
            goto L56
        L6f:
            r1 = r9
            r2 = r10
            r3 = r11
            r5 = r13
            r6 = r14
            r8 = r15
            com.google.firebase.database.core.view.ViewCache r10 = r1.applyServerMerge(r2, r3, r4, r5, r6, r7, r8)
        L79:
            return r10
        L7a:
            com.google.firebase.database.core.CompoundWrite r1 = com.google.firebase.database.core.CompoundWrite.emptyWrite()
            java.util.Iterator r12 = r12.iterator()
            r4 = r1
        L83:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto Lac
            java.lang.Object r1 = r12.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getKey()
            com.google.firebase.database.core.Path r1 = (com.google.firebase.database.core.Path) r1
            com.google.firebase.database.core.Path r2 = r11.child(r1)
            boolean r3 = r0.isCompleteForPath(r2)
            if (r3 == 0) goto L83
            com.google.firebase.database.snapshot.Node r3 = r0.getNode()
            com.google.firebase.database.snapshot.Node r2 = r3.getChild(r2)
            com.google.firebase.database.core.CompoundWrite r4 = r4.addWrite(r1, r2)
            goto L83
        Lac:
            r1 = r9
            r2 = r10
            r3 = r11
            r5 = r13
            r6 = r14
            r8 = r15
            com.google.firebase.database.core.view.ViewCache r10 = r1.applyServerMerge(r2, r3, r4, r5, r6, r7, r8)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.ViewProcessor.ackUserWrite(com.google.firebase.database.core.view.ViewCache, com.google.firebase.database.core.Path, com.google.firebase.database.core.utilities.ImmutableTree, com.google.firebase.database.core.WriteTreeRef, com.google.firebase.database.snapshot.Node, com.google.firebase.database.core.view.filter.ChildChangeAccumulator):com.google.firebase.database.core.view.ViewCache");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.view.ViewCache revertUserWrite(com.google.firebase.database.core.view.ViewCache r9, com.google.firebase.database.core.Path r10, com.google.firebase.database.core.WriteTreeRef r11, com.google.firebase.database.snapshot.Node r12, com.google.firebase.database.core.view.filter.ChildChangeAccumulator r13) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.ViewProcessor.revertUserWrite(com.google.firebase.database.core.view.ViewCache, com.google.firebase.database.core.Path, com.google.firebase.database.core.WriteTreeRef, com.google.firebase.database.snapshot.Node, com.google.firebase.database.core.view.filter.ChildChangeAccumulator):com.google.firebase.database.core.view.ViewCache");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.core.view.ViewCache listenComplete(com.google.firebase.database.core.view.ViewCache r9, com.google.firebase.database.core.Path r10, com.google.firebase.database.core.WriteTreeRef r11, com.google.firebase.database.snapshot.Node r12, com.google.firebase.database.core.view.filter.ChildChangeAccumulator r13) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.CacheNode r12 = r9.getServerCache()
            com.google.firebase.database.snapshot.IndexedNode r0 = r12.getIndexedNode()
            boolean r1 = r12.isFullyInitialized()
            if (r1 != 0) goto L1c
            boolean r1 = r10.isEmpty()
            if (r1 == 0) goto L1a
            goto L1c
        L1a:
            r1 = 0
            goto L1d
        L1c:
            r1 = 1
        L1d:
            boolean r12 = r12.isFiltered()
            com.google.firebase.database.core.view.ViewCache r3 = r9.updateServerSnap(r0, r1, r12)
            com.google.firebase.database.core.view.filter.NodeFilter$CompleteChildSource r6 = com.google.firebase.database.core.view.ViewProcessor.NO_COMPLETE_SOURCE
            r2 = r8
            r4 = r10
            r5 = r11
            r7 = r13
            com.google.firebase.database.core.view.ViewCache r9 = r2.generateEventCacheAfterServerEvent(r3, r4, r5, r6, r7)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.ViewProcessor.listenComplete(com.google.firebase.database.core.view.ViewCache, com.google.firebase.database.core.Path, com.google.firebase.database.core.WriteTreeRef, com.google.firebase.database.snapshot.Node, com.google.firebase.database.core.view.filter.ChildChangeAccumulator):com.google.firebase.database.core.view.ViewCache");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.ViewProcessor$1 r0 = new com.google.firebase.database.core.view.ViewProcessor$1
            r0.<init>()
            com.google.firebase.database.core.view.ViewProcessor.NO_COMPLETE_SOURCE = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.ViewProcessor.<clinit>():void");
    }

    private static class WriteTreeCompleteChildSource implements NodeFilter.CompleteChildSource {
        private final Node optCompleteServerCache;
        private final ViewCache viewCache;
        private final WriteTreeRef writes;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public WriteTreeCompleteChildSource(com.google.firebase.database.core.WriteTreeRef r2, com.google.firebase.database.core.view.ViewCache r3, com.google.firebase.database.snapshot.Node r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.writes = r2
                r1.viewCache = r3
                r1.optCompleteServerCache = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.ViewProcessor.WriteTreeCompleteChildSource.<init>(com.google.firebase.database.core.WriteTreeRef, com.google.firebase.database.core.view.ViewCache, com.google.firebase.database.snapshot.Node):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.core.view.filter.NodeFilter.CompleteChildSource
        public com.google.firebase.database.snapshot.Node getCompleteChild(com.google.firebase.database.snapshot.ChildKey r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.core.view.ViewCache r0 = r4.viewCache
                com.google.firebase.database.core.view.CacheNode r0 = r0.getEventCache()
                boolean r1 = r0.isCompleteForChild(r5)
                if (r1 == 0) goto L1a
                com.google.firebase.database.snapshot.Node r0 = r0.getNode()
                com.google.firebase.database.snapshot.Node r5 = r0.getImmediateChild(r5)
                return r5
            L1a:
                com.google.firebase.database.snapshot.Node r0 = r4.optCompleteServerCache
                if (r0 == 0) goto L30
                com.google.firebase.database.core.view.CacheNode r0 = new com.google.firebase.database.core.view.CacheNode
                com.google.firebase.database.snapshot.Node r1 = r4.optCompleteServerCache
                com.google.firebase.database.snapshot.KeyIndex r2 = com.google.firebase.database.snapshot.KeyIndex.getInstance()
                com.google.firebase.database.snapshot.IndexedNode r1 = com.google.firebase.database.snapshot.IndexedNode.from(r1, r2)
                r2 = 1
                r3 = 0
                r0.<init>(r1, r2, r3)
                goto L36
            L30:
                com.google.firebase.database.core.view.ViewCache r0 = r4.viewCache
                com.google.firebase.database.core.view.CacheNode r0 = r0.getServerCache()
            L36:
                com.google.firebase.database.core.WriteTreeRef r1 = r4.writes
                com.google.firebase.database.snapshot.Node r5 = r1.calcCompleteChild(r5, r0)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.ViewProcessor.WriteTreeCompleteChildSource.getCompleteChild(com.google.firebase.database.snapshot.ChildKey):com.google.firebase.database.snapshot.Node");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.core.view.filter.NodeFilter.CompleteChildSource
        public com.google.firebase.database.snapshot.NamedNode getChildAfterChild(com.google.firebase.database.snapshot.Index r3, com.google.firebase.database.snapshot.NamedNode r4, boolean r5) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.snapshot.Node r0 = r2.optCompleteServerCache
                if (r0 == 0) goto La
                goto L10
            La:
                com.google.firebase.database.core.view.ViewCache r0 = r2.viewCache
                com.google.firebase.database.snapshot.Node r0 = r0.getCompleteServerSnap()
            L10:
                com.google.firebase.database.core.WriteTreeRef r1 = r2.writes
                com.google.firebase.database.snapshot.NamedNode r3 = r1.calcNextNodeAfterPost(r0, r4, r5, r3)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.ViewProcessor.WriteTreeCompleteChildSource.getChildAfterChild(com.google.firebase.database.snapshot.Index, com.google.firebase.database.snapshot.NamedNode, boolean):com.google.firebase.database.snapshot.NamedNode");
        }
    }
}
