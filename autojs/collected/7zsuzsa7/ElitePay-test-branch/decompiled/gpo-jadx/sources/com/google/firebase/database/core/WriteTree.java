package com.google.firebase.database.core;

import com.google.firebase.database.core.utilities.Predicate;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class WriteTree {
    private static final Predicate<UserWriteRecord> DEFAULT_FILTER;
    private List<UserWriteRecord> allWrites;
    private Long lastWriteId;
    private CompoundWrite visibleWrites;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public WriteTree() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            com.google.firebase.database.core.CompoundWrite r0 = com.google.firebase.database.core.CompoundWrite.emptyWrite()
            r2.visibleWrites = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.allWrites = r0
            r0 = -1
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.lastWriteId = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.WriteTree.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.WriteTreeRef childWrites(com.google.firebase.database.core.Path r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.WriteTreeRef r0 = new com.google.firebase.database.core.WriteTreeRef
            r0.<init>(r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.WriteTree.childWrites(com.google.firebase.database.core.Path):com.google.firebase.database.core.WriteTreeRef");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addOverwrite(com.google.firebase.database.core.Path r9, com.google.firebase.database.snapshot.Node r10, java.lang.Long r11, boolean r12) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r11.longValue()
            java.lang.Long r2 = r8.lastWriteId
            long r2 = r2.longValue()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r0)
            java.util.List<com.google.firebase.database.core.UserWriteRecord> r0 = r8.allWrites
            com.google.firebase.database.core.UserWriteRecord r7 = new com.google.firebase.database.core.UserWriteRecord
            long r2 = r11.longValue()
            r1 = r7
            r4 = r9
            r5 = r10
            r6 = r12
            r1.<init>(r2, r4, r5, r6)
            r0.add(r7)
            if (r12 == 0) goto L35
            com.google.firebase.database.core.CompoundWrite r12 = r8.visibleWrites
            com.google.firebase.database.core.CompoundWrite r9 = r12.addWrite(r9, r10)
            r8.visibleWrites = r9
        L35:
            r8.lastWriteId = r11
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.WriteTree.addOverwrite(com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node, java.lang.Long, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addMerge(com.google.firebase.database.core.Path r5, com.google.firebase.database.core.CompoundWrite r6, java.lang.Long r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r7.longValue()
            java.lang.Long r2 = r4.lastWriteId
            long r2 = r2.longValue()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r0)
            java.util.List<com.google.firebase.database.core.UserWriteRecord> r0 = r4.allWrites
            com.google.firebase.database.core.UserWriteRecord r1 = new com.google.firebase.database.core.UserWriteRecord
            long r2 = r7.longValue()
            r1.<init>(r2, r5, r6)
            r0.add(r1)
            com.google.firebase.database.core.CompoundWrite r0 = r4.visibleWrites
            com.google.firebase.database.core.CompoundWrite r5 = r0.addWrites(r5, r6)
            r4.visibleWrites = r5
            r4.lastWriteId = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.WriteTree.addMerge(com.google.firebase.database.core.Path, com.google.firebase.database.core.CompoundWrite, java.lang.Long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.UserWriteRecord getWrite(long r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.google.firebase.database.core.UserWriteRecord> r0 = r4.allWrites
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L20
            java.lang.Object r1 = r0.next()
            com.google.firebase.database.core.UserWriteRecord r1 = (com.google.firebase.database.core.UserWriteRecord) r1
            long r2 = r1.getWriteId()
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto Lb
            return r1
        L20:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.WriteTree.getWrite(long):com.google.firebase.database.core.UserWriteRecord");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<com.google.firebase.database.core.UserWriteRecord> purgeAllWrites() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List<com.google.firebase.database.core.UserWriteRecord> r1 = r2.allWrites
            r0.<init>(r1)
            com.google.firebase.database.core.CompoundWrite r1 = com.google.firebase.database.core.CompoundWrite.emptyWrite()
            r2.visibleWrites = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2.allWrites = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.WriteTree.purgeAllWrites():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean removeWrite(long r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.google.firebase.database.core.UserWriteRecord> r0 = r7.allWrites
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
            r2 = r1
        Ld:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L25
            java.lang.Object r3 = r0.next()
            com.google.firebase.database.core.UserWriteRecord r3 = (com.google.firebase.database.core.UserWriteRecord) r3
            long r4 = r3.getWriteId()
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r4 != 0) goto L22
            goto L26
        L22:
            int r2 = r2 + 1
            goto Ld
        L25:
            r3 = 0
        L26:
            r8 = 1
            if (r3 == 0) goto L2b
            r9 = r8
            goto L2c
        L2b:
            r9 = r1
        L2c:
            java.lang.String r0 = "removeWrite called with nonexistent writeId"
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r9, r0)
            java.util.List<com.google.firebase.database.core.UserWriteRecord> r9 = r7.allWrites
            r9.remove(r3)
            boolean r9 = r3.isVisible()
            java.util.List<com.google.firebase.database.core.UserWriteRecord> r0 = r7.allWrites
            int r0 = r0.size()
            int r0 = r0 - r8
            r4 = r1
        L42:
            if (r9 == 0) goto L74
            if (r0 < 0) goto L74
            java.util.List<com.google.firebase.database.core.UserWriteRecord> r5 = r7.allWrites
            java.lang.Object r5 = r5.get(r0)
            com.google.firebase.database.core.UserWriteRecord r5 = (com.google.firebase.database.core.UserWriteRecord) r5
            boolean r6 = r5.isVisible()
            if (r6 == 0) goto L71
            if (r0 < r2) goto L62
            com.google.firebase.database.core.Path r6 = r3.getPath()
            boolean r6 = r7.recordContainsPath(r5, r6)
            if (r6 == 0) goto L62
            r9 = r1
            goto L71
        L62:
            com.google.firebase.database.core.Path r6 = r3.getPath()
            com.google.firebase.database.core.Path r5 = r5.getPath()
            boolean r5 = r6.contains(r5)
            if (r5 == 0) goto L71
            r4 = r8
        L71:
            int r0 = r0 + (-1)
            goto L42
        L74:
            if (r9 != 0) goto L77
            return r1
        L77:
            if (r4 == 0) goto L7d
            r7.resetTree()
            return r8
        L7d:
            boolean r9 = r3.isOverwrite()
            if (r9 == 0) goto L90
            com.google.firebase.database.core.CompoundWrite r9 = r7.visibleWrites
            com.google.firebase.database.core.Path r0 = r3.getPath()
            com.google.firebase.database.core.CompoundWrite r9 = r9.removeWrite(r0)
            r7.visibleWrites = r9
            goto Lbb
        L90:
            com.google.firebase.database.core.CompoundWrite r9 = r3.getMerge()
            java.util.Iterator r9 = r9.iterator()
        L98:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto Lbb
            java.lang.Object r0 = r9.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getKey()
            com.google.firebase.database.core.Path r0 = (com.google.firebase.database.core.Path) r0
            com.google.firebase.database.core.CompoundWrite r1 = r7.visibleWrites
            com.google.firebase.database.core.Path r2 = r3.getPath()
            com.google.firebase.database.core.Path r0 = r2.child(r0)
            com.google.firebase.database.core.CompoundWrite r0 = r1.removeWrite(r0)
            r7.visibleWrites = r0
            goto L98
        Lbb:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.WriteTree.removeWrite(long):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.Node getCompleteWriteData(com.google.firebase.database.core.Path r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.CompoundWrite r0 = r1.visibleWrites
            com.google.firebase.database.snapshot.Node r2 = r0.getCompleteNode(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.WriteTree.getCompleteWriteData(com.google.firebase.database.core.Path):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.Node calcCompleteEventCache(com.google.firebase.database.core.Path r2, com.google.firebase.database.snapshot.Node r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.google.firebase.database.snapshot.Node r2 = r1.calcCompleteEventCache(r2, r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.WriteTree.calcCompleteEventCache(com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.Node calcCompleteEventCache(com.google.firebase.database.core.Path r2, com.google.firebase.database.snapshot.Node r3, java.util.List<java.lang.Long> r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            com.google.firebase.database.snapshot.Node r2 = r1.calcCompleteEventCache(r2, r3, r4, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.WriteTree.calcCompleteEventCache(com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node, java.util.List):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.Node calcCompleteEventCache(com.google.firebase.database.core.Path r4, com.google.firebase.database.snapshot.Node r5, java.util.List<java.lang.Long> r6, boolean r7) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r6.isEmpty()
            r1 = 0
            if (r0 == 0) goto L3d
            if (r7 != 0) goto L3d
            com.google.firebase.database.core.CompoundWrite r6 = r3.visibleWrites
            com.google.firebase.database.snapshot.Node r6 = r6.getCompleteNode(r4)
            if (r6 == 0) goto L17
            return r6
        L17:
            com.google.firebase.database.core.CompoundWrite r6 = r3.visibleWrites
            com.google.firebase.database.core.CompoundWrite r4 = r6.childCompoundWrite(r4)
            boolean r6 = r4.isEmpty()
            if (r6 == 0) goto L24
            return r5
        L24:
            if (r5 != 0) goto L31
            com.google.firebase.database.core.Path r6 = com.google.firebase.database.core.Path.getEmptyPath()
            boolean r6 = r4.hasCompleteWrite(r6)
            if (r6 != 0) goto L31
            return r1
        L31:
            if (r5 == 0) goto L34
            goto L38
        L34:
            com.google.firebase.database.snapshot.EmptyNode r5 = com.google.firebase.database.snapshot.EmptyNode.Empty()
        L38:
            com.google.firebase.database.snapshot.Node r4 = r4.apply(r5)
            return r4
        L3d:
            com.google.firebase.database.core.CompoundWrite r0 = r3.visibleWrites
            com.google.firebase.database.core.CompoundWrite r0 = r0.childCompoundWrite(r4)
            if (r7 != 0) goto L4c
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L4c
            return r5
        L4c:
            if (r7 != 0) goto L5b
            if (r5 != 0) goto L5b
            com.google.firebase.database.core.Path r2 = com.google.firebase.database.core.Path.getEmptyPath()
            boolean r0 = r0.hasCompleteWrite(r2)
            if (r0 != 0) goto L5b
            return r1
        L5b:
            com.google.firebase.database.core.WriteTree$1 r0 = new com.google.firebase.database.core.WriteTree$1
            r0.<init>(r3, r7, r6, r4)
            java.util.List<com.google.firebase.database.core.UserWriteRecord> r6 = r3.allWrites
            com.google.firebase.database.core.CompoundWrite r4 = layerTree(r6, r0, r4)
            if (r5 == 0) goto L69
            goto L6d
        L69:
            com.google.firebase.database.snapshot.EmptyNode r5 = com.google.firebase.database.snapshot.EmptyNode.Empty()
        L6d:
            com.google.firebase.database.snapshot.Node r4 = r4.apply(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.WriteTree.calcCompleteEventCache(com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node, java.util.List, boolean):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.Node calcCompleteEventChildren(com.google.firebase.database.core.Path r7, com.google.firebase.database.snapshot.Node r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.EmptyNode r0 = com.google.firebase.database.snapshot.EmptyNode.Empty()
            com.google.firebase.database.core.CompoundWrite r1 = r6.visibleWrites
            com.google.firebase.database.snapshot.Node r1 = r1.getCompleteNode(r7)
            if (r1 == 0) goto L35
            boolean r7 = r1.isLeafNode()
            if (r7 != 0) goto L34
            java.util.Iterator r7 = r1.iterator()
        L1b:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L34
            java.lang.Object r8 = r7.next()
            com.google.firebase.database.snapshot.NamedNode r8 = (com.google.firebase.database.snapshot.NamedNode) r8
            com.google.firebase.database.snapshot.ChildKey r1 = r8.getName()
            com.google.firebase.database.snapshot.Node r8 = r8.getNode()
            com.google.firebase.database.snapshot.Node r0 = r0.updateImmediateChild(r1, r8)
            goto L1b
        L34:
            return r0
        L35:
            com.google.firebase.database.core.CompoundWrite r1 = r6.visibleWrites
            com.google.firebase.database.core.CompoundWrite r7 = r1.childCompoundWrite(r7)
            java.util.Iterator r8 = r8.iterator()
        L3f:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L6f
            java.lang.Object r1 = r8.next()
            com.google.firebase.database.snapshot.NamedNode r1 = (com.google.firebase.database.snapshot.NamedNode) r1
            com.google.firebase.database.core.Path r2 = new com.google.firebase.database.core.Path
            r3 = 1
            com.google.firebase.database.snapshot.ChildKey[] r3 = new com.google.firebase.database.snapshot.ChildKey[r3]
            r4 = 0
            com.google.firebase.database.snapshot.ChildKey r5 = r1.getName()
            r3[r4] = r5
            r2.<init>(r3)
            com.google.firebase.database.core.CompoundWrite r2 = r7.childCompoundWrite(r2)
            com.google.firebase.database.snapshot.Node r3 = r1.getNode()
            com.google.firebase.database.snapshot.Node r2 = r2.apply(r3)
            com.google.firebase.database.snapshot.ChildKey r1 = r1.getName()
            com.google.firebase.database.snapshot.Node r0 = r0.updateImmediateChild(r1, r2)
            goto L3f
        L6f:
            java.util.List r7 = r7.getCompleteChildren()
            java.util.Iterator r7 = r7.iterator()
        L77:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L90
            java.lang.Object r8 = r7.next()
            com.google.firebase.database.snapshot.NamedNode r8 = (com.google.firebase.database.snapshot.NamedNode) r8
            com.google.firebase.database.snapshot.ChildKey r1 = r8.getName()
            com.google.firebase.database.snapshot.Node r8 = r8.getNode()
            com.google.firebase.database.snapshot.Node r0 = r0.updateImmediateChild(r1, r8)
            goto L77
        L90:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.WriteTree.calcCompleteEventChildren(com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.Node calcEventCacheAfterServerOverwrite(com.google.firebase.database.core.Path r2, com.google.firebase.database.core.Path r3, com.google.firebase.database.snapshot.Node r4, com.google.firebase.database.snapshot.Node r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 != 0) goto Lc
            if (r5 == 0) goto La
            goto Lc
        La:
            r4 = 0
            goto Ld
        Lc:
            r4 = 1
        Ld:
            java.lang.String r0 = "Either existingEventSnap or existingServerSnap must exist"
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r4, r0)
            com.google.firebase.database.core.Path r2 = r2.child(r3)
            com.google.firebase.database.core.CompoundWrite r4 = r1.visibleWrites
            boolean r4 = r4.hasCompleteWrite(r2)
            if (r4 == 0) goto L20
            r2 = 0
            return r2
        L20:
            com.google.firebase.database.core.CompoundWrite r4 = r1.visibleWrites
            com.google.firebase.database.core.CompoundWrite r2 = r4.childCompoundWrite(r2)
            boolean r4 = r2.isEmpty()
            if (r4 == 0) goto L31
            com.google.firebase.database.snapshot.Node r2 = r5.getChild(r3)
            return r2
        L31:
            com.google.firebase.database.snapshot.Node r3 = r5.getChild(r3)
            com.google.firebase.database.snapshot.Node r2 = r2.apply(r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.WriteTree.calcEventCacheAfterServerOverwrite(com.google.firebase.database.core.Path, com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node, com.google.firebase.database.snapshot.Node):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.Node calcCompleteChild(com.google.firebase.database.core.Path r2, com.google.firebase.database.snapshot.ChildKey r3, com.google.firebase.database.core.view.CacheNode r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r2 = r2.child(r3)
            com.google.firebase.database.core.CompoundWrite r0 = r1.visibleWrites
            com.google.firebase.database.snapshot.Node r0 = r0.getCompleteNode(r2)
            if (r0 == 0) goto L12
            return r0
        L12:
            boolean r0 = r4.isCompleteForChild(r3)
            if (r0 == 0) goto L2b
            com.google.firebase.database.core.CompoundWrite r0 = r1.visibleWrites
            com.google.firebase.database.core.CompoundWrite r2 = r0.childCompoundWrite(r2)
            com.google.firebase.database.snapshot.Node r4 = r4.getNode()
            com.google.firebase.database.snapshot.Node r3 = r4.getImmediateChild(r3)
            com.google.firebase.database.snapshot.Node r2 = r2.apply(r3)
            return r2
        L2b:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.WriteTree.calcCompleteChild(com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.ChildKey, com.google.firebase.database.core.view.CacheNode):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.Node shadowingWrite(com.google.firebase.database.core.Path r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.CompoundWrite r0 = r1.visibleWrites
            com.google.firebase.database.snapshot.Node r2 = r0.getCompleteNode(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.WriteTree.shadowingWrite(com.google.firebase.database.core.Path):com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.NamedNode calcNextNodeAfterPost(com.google.firebase.database.core.Path r3, com.google.firebase.database.snapshot.Node r4, com.google.firebase.database.snapshot.NamedNode r5, boolean r6, com.google.firebase.database.snapshot.Index r7) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.CompoundWrite r0 = r2.visibleWrites
            com.google.firebase.database.core.CompoundWrite r3 = r0.childCompoundWrite(r3)
            com.google.firebase.database.core.Path r0 = com.google.firebase.database.core.Path.getEmptyPath()
            com.google.firebase.database.snapshot.Node r0 = r3.getCompleteNode(r0)
            r1 = 0
            if (r0 == 0) goto L17
            goto L1d
        L17:
            if (r4 == 0) goto L3d
            com.google.firebase.database.snapshot.Node r0 = r3.apply(r4)
        L1d:
            java.util.Iterator r3 = r0.iterator()
        L21:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L3d
            java.lang.Object r4 = r3.next()
            com.google.firebase.database.snapshot.NamedNode r4 = (com.google.firebase.database.snapshot.NamedNode) r4
            int r0 = r7.compare(r4, r5, r6)
            if (r0 <= 0) goto L21
            if (r1 == 0) goto L3b
            int r0 = r7.compare(r4, r1, r6)
            if (r0 >= 0) goto L21
        L3b:
            r1 = r4
            goto L21
        L3d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.WriteTree.calcNextNodeAfterPost(com.google.firebase.database.core.Path, com.google.firebase.database.snapshot.Node, com.google.firebase.database.snapshot.NamedNode, boolean, com.google.firebase.database.snapshot.Index):com.google.firebase.database.snapshot.NamedNode");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean recordContainsPath(com.google.firebase.database.core.UserWriteRecord r4, com.google.firebase.database.core.Path r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.isOverwrite()
            if (r0 == 0) goto L14
            com.google.firebase.database.core.Path r4 = r4.getPath()
            boolean r4 = r4.contains(r5)
            return r4
        L14:
            com.google.firebase.database.core.CompoundWrite r0 = r4.getMerge()
            java.util.Iterator r0 = r0.iterator()
        L1c:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3e
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            com.google.firebase.database.core.Path r2 = r4.getPath()
            java.lang.Object r1 = r1.getKey()
            com.google.firebase.database.core.Path r1 = (com.google.firebase.database.core.Path) r1
            com.google.firebase.database.core.Path r1 = r2.child(r1)
            boolean r1 = r1.contains(r5)
            if (r1 == 0) goto L1c
            r4 = 1
            return r4
        L3e:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.WriteTree.recordContainsPath(com.google.firebase.database.core.UserWriteRecord, com.google.firebase.database.core.Path):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void resetTree() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.google.firebase.database.core.UserWriteRecord> r0 = r3.allWrites
            com.google.firebase.database.core.utilities.Predicate<com.google.firebase.database.core.UserWriteRecord> r1 = com.google.firebase.database.core.WriteTree.DEFAULT_FILTER
            com.google.firebase.database.core.Path r2 = com.google.firebase.database.core.Path.getEmptyPath()
            com.google.firebase.database.core.CompoundWrite r0 = layerTree(r0, r1, r2)
            r3.visibleWrites = r0
            java.util.List<com.google.firebase.database.core.UserWriteRecord> r0 = r3.allWrites
            int r0 = r0.size()
            if (r0 <= 0) goto L34
            java.util.List<com.google.firebase.database.core.UserWriteRecord> r0 = r3.allWrites
            int r1 = r0.size()
            int r1 = r1 + (-1)
            java.lang.Object r0 = r0.get(r1)
            com.google.firebase.database.core.UserWriteRecord r0 = (com.google.firebase.database.core.UserWriteRecord) r0
            long r0 = r0.getWriteId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r3.lastWriteId = r0
            goto L3c
        L34:
            r0 = -1
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r3.lastWriteId = r0
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.WriteTree.resetTree():void");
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
            com.google.firebase.database.core.WriteTree$2 r0 = new com.google.firebase.database.core.WriteTree$2
            r0.<init>()
            com.google.firebase.database.core.WriteTree.DEFAULT_FILTER = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.WriteTree.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.firebase.database.core.CompoundWrite layerTree(java.util.List<com.google.firebase.database.core.UserWriteRecord> r4, com.google.firebase.database.core.utilities.Predicate<com.google.firebase.database.core.UserWriteRecord> r5, com.google.firebase.database.core.Path r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.CompoundWrite r0 = com.google.firebase.database.core.CompoundWrite.emptyWrite()
            java.util.Iterator r4 = r4.iterator()
        Ld:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L9b
            java.lang.Object r1 = r4.next()
            com.google.firebase.database.core.UserWriteRecord r1 = (com.google.firebase.database.core.UserWriteRecord) r1
            boolean r2 = r5.evaluate(r1)
            if (r2 == 0) goto Ld
            com.google.firebase.database.core.Path r2 = r1.getPath()
            boolean r3 = r1.isOverwrite()
            if (r3 == 0) goto L57
            boolean r3 = r6.contains(r2)
            if (r3 == 0) goto L3c
            com.google.firebase.database.core.Path r2 = com.google.firebase.database.core.Path.getRelative(r6, r2)
            com.google.firebase.database.snapshot.Node r1 = r1.getOverwrite()
            com.google.firebase.database.core.CompoundWrite r0 = r0.addWrite(r2, r1)
            goto Ld
        L3c:
            boolean r3 = r2.contains(r6)
            if (r3 == 0) goto Ld
            com.google.firebase.database.core.Path r3 = com.google.firebase.database.core.Path.getEmptyPath()
            com.google.firebase.database.snapshot.Node r1 = r1.getOverwrite()
            com.google.firebase.database.core.Path r2 = com.google.firebase.database.core.Path.getRelative(r2, r6)
            com.google.firebase.database.snapshot.Node r1 = r1.getChild(r2)
            com.google.firebase.database.core.CompoundWrite r0 = r0.addWrite(r3, r1)
            goto Ld
        L57:
            boolean r3 = r6.contains(r2)
            if (r3 == 0) goto L6a
            com.google.firebase.database.core.Path r2 = com.google.firebase.database.core.Path.getRelative(r6, r2)
            com.google.firebase.database.core.CompoundWrite r1 = r1.getMerge()
            com.google.firebase.database.core.CompoundWrite r0 = r0.addWrites(r2, r1)
            goto Ld
        L6a:
            boolean r3 = r2.contains(r6)
            if (r3 == 0) goto Ld
            com.google.firebase.database.core.Path r2 = com.google.firebase.database.core.Path.getRelative(r2, r6)
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L87
            com.google.firebase.database.core.Path r2 = com.google.firebase.database.core.Path.getEmptyPath()
            com.google.firebase.database.core.CompoundWrite r1 = r1.getMerge()
            com.google.firebase.database.core.CompoundWrite r0 = r0.addWrites(r2, r1)
            goto Ld
        L87:
            com.google.firebase.database.core.CompoundWrite r1 = r1.getMerge()
            com.google.firebase.database.snapshot.Node r1 = r1.getCompleteNode(r2)
            if (r1 == 0) goto Ld
            com.google.firebase.database.core.Path r2 = com.google.firebase.database.core.Path.getEmptyPath()
            com.google.firebase.database.core.CompoundWrite r0 = r0.addWrite(r2, r1)
            goto Ld
        L9b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.WriteTree.layerTree(java.util.List, com.google.firebase.database.core.utilities.Predicate, com.google.firebase.database.core.Path):com.google.firebase.database.core.CompoundWrite");
    }
}
