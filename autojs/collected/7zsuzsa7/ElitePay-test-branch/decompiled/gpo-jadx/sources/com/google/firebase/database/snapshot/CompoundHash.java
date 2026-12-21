package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.Path;
import java.util.List;
import java.util.Stack;

/* JADX INFO: loaded from: classes.dex */
public class CompoundHash {
    private final List<String> hashes;
    private final List<Path> posts;

    public interface SplitStrategy {
        boolean shouldSplit(CompoundHashBuilder compoundHashBuilder);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$500(com.google.firebase.database.snapshot.Node r1, com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            processNode(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.access$500(com.google.firebase.database.snapshot.Node, com.google.firebase.database.snapshot.CompoundHash$CompoundHashBuilder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private CompoundHash(java.util.List<com.google.firebase.database.core.Path> r3, java.util.List<java.lang.String> r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            int r0 = r3.size()
            int r1 = r4.size()
            int r1 = r1 + (-1)
            if (r0 != r1) goto L19
            r2.posts = r3
            r2.hashes = r4
            return
        L19:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Number of posts need to be n-1 for n hashes in CompoundHash"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.<init>(java.util.List, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<com.google.firebase.database.core.Path> getPosts() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<com.google.firebase.database.core.Path> r0 = r1.posts
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.getPosts():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<java.lang.String> getHashes() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<java.lang.String> r0 = r1.hashes
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.getHashes():java.util.List");
    }

    private static class SimpleSizeSplitStrategy implements SplitStrategy {
        private final long splitThreshold;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public SimpleSizeSplitStrategy(com.google.firebase.database.snapshot.Node r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r4.<init>()
                long r0 = com.google.firebase.database.core.utilities.NodeSizeEstimator.estimateSerializedNodeSize(r5)
                r2 = 100
                long r0 = r0 * r2
                double r0 = (double) r0
                double r0 = java.lang.Math.sqrt(r0)
                long r0 = (long) r0
                r2 = 512(0x200, double:2.53E-321)
                long r0 = java.lang.Math.max(r2, r0)
                r4.splitThreshold = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.SimpleSizeSplitStrategy.<init>(com.google.firebase.database.snapshot.Node):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.database.snapshot.CompoundHash.SplitStrategy
        public boolean shouldSplit(com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder r5) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r5.currentHashLength()
                long r0 = (long) r0
                long r2 = r4.splitThreshold
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 <= 0) goto L2e
                com.google.firebase.database.core.Path r0 = r5.currentPath()
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L2c
                com.google.firebase.database.core.Path r5 = r5.currentPath()
                com.google.firebase.database.snapshot.ChildKey r5 = r5.getBack()
                com.google.firebase.database.snapshot.ChildKey r0 = com.google.firebase.database.snapshot.ChildKey.getPriorityKey()
                boolean r5 = r5.equals(r0)
                if (r5 != 0) goto L2e
            L2c:
                r5 = 1
                goto L2f
            L2e:
                r5 = 0
            L2f:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.SimpleSizeSplitStrategy.shouldSplit(com.google.firebase.database.snapshot.CompoundHash$CompoundHashBuilder):boolean");
        }
    }

    static class CompoundHashBuilder {
        private final List<String> currentHashes;
        private Stack<ChildKey> currentPath;
        private int currentPathDepth;
        private final List<Path> currentPaths;
        private int lastLeafDepth;
        private boolean needsComma;
        private StringBuilder optHashValueBuilder;
        private final SplitStrategy splitStrategy;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ void access$000(com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.finishHashing()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder.access$000(com.google.firebase.database.snapshot.CompoundHash$CompoundHashBuilder):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.List access$100(com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<com.google.firebase.database.core.Path> r1 = r1.currentPaths
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder.access$100(com.google.firebase.database.snapshot.CompoundHash$CompoundHashBuilder):java.util.List");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.util.List access$200(com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<java.lang.String> r1 = r1.currentHashes
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder.access$200(com.google.firebase.database.snapshot.CompoundHash$CompoundHashBuilder):java.util.List");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ void access$300(com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder r1, com.google.firebase.database.snapshot.LeafNode r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.processLeaf(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder.access$300(com.google.firebase.database.snapshot.CompoundHash$CompoundHashBuilder, com.google.firebase.database.snapshot.LeafNode):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ void access$400(com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder r1, com.google.firebase.database.snapshot.ChildKey r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.startChild(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder.access$400(com.google.firebase.database.snapshot.CompoundHash$CompoundHashBuilder, com.google.firebase.database.snapshot.ChildKey):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ void access$600(com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.endChild()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder.access$600(com.google.firebase.database.snapshot.CompoundHash$CompoundHashBuilder):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public CompoundHashBuilder(com.google.firebase.database.snapshot.CompoundHash.SplitStrategy r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r0 = 0
                r1.optHashValueBuilder = r0
                java.util.Stack r0 = new java.util.Stack
                r0.<init>()
                r1.currentPath = r0
                r0 = -1
                r1.lastLeafDepth = r0
                r0 = 1
                r1.needsComma = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.currentPaths = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.currentHashes = r0
                r1.splitStrategy = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder.<init>(com.google.firebase.database.snapshot.CompoundHash$SplitStrategy):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean buildingRange() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.StringBuilder r0 = r1.optHashValueBuilder
                if (r0 == 0) goto Lb
                r0 = 1
                goto Lc
            Lb:
                r0 = 0
            Lc:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder.buildingRange():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int currentHashLength() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.StringBuilder r0 = r1.optHashValueBuilder
                int r0 = r0.length()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder.currentHashLength():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.google.firebase.database.core.Path currentPath() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.currentPathDepth
                com.google.firebase.database.core.Path r0 = r1.currentPath(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder.currentPath():com.google.firebase.database.core.Path");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private com.google.firebase.database.core.Path currentPath(int r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.snapshot.ChildKey[] r0 = new com.google.firebase.database.snapshot.ChildKey[r4]
                r1 = 0
            L8:
                if (r1 >= r4) goto L17
                java.util.Stack<com.google.firebase.database.snapshot.ChildKey> r2 = r3.currentPath
                java.lang.Object r2 = r2.get(r1)
                com.google.firebase.database.snapshot.ChildKey r2 = (com.google.firebase.database.snapshot.ChildKey) r2
                r0[r1] = r2
                int r1 = r1 + 1
                goto L8
            L17:
                com.google.firebase.database.core.Path r4 = new com.google.firebase.database.core.Path
                r4.<init>(r0)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder.currentPath(int):com.google.firebase.database.core.Path");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void ensureRange() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r3.buildingRange()
                if (r0 != 0) goto L3d
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r3.optHashValueBuilder = r0
                java.lang.String r1 = "("
                r0.append(r1)
                int r0 = r3.currentPathDepth
                com.google.firebase.database.core.Path r0 = r3.currentPath(r0)
                java.util.Iterator r0 = r0.iterator()
            L21:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L3a
                java.lang.Object r1 = r0.next()
                com.google.firebase.database.snapshot.ChildKey r1 = (com.google.firebase.database.snapshot.ChildKey) r1
                java.lang.StringBuilder r2 = r3.optHashValueBuilder
                r3.appendKey(r2, r1)
                java.lang.StringBuilder r1 = r3.optHashValueBuilder
                java.lang.String r2 = ":("
                r1.append(r2)
                goto L21
            L3a:
                r0 = 0
                r3.needsComma = r0
            L3d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder.ensureRange():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void appendKey(java.lang.StringBuilder r2, com.google.firebase.database.snapshot.ChildKey r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r3 = r3.asString()
                java.lang.String r3 = com.google.firebase.database.core.utilities.Utilities.stringHashV2Representation(r3)
                r2.append(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder.appendKey(java.lang.StringBuilder, com.google.firebase.database.snapshot.ChildKey):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void processLeaf(com.google.firebase.database.snapshot.LeafNode<?> r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.ensureRange()
                int r0 = r2.currentPathDepth
                r2.lastLeafDepth = r0
                java.lang.StringBuilder r0 = r2.optHashValueBuilder
                com.google.firebase.database.snapshot.Node$HashVersion r1 = com.google.firebase.database.snapshot.Node.HashVersion.V2
                java.lang.String r3 = r3.getHashRepresentation(r1)
                r0.append(r3)
                r3 = 1
                r2.needsComma = r3
                com.google.firebase.database.snapshot.CompoundHash$SplitStrategy r3 = r2.splitStrategy
                boolean r3 = r3.shouldSplit(r2)
                if (r3 == 0) goto L25
                r2.endRange()
            L25:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder.processLeaf(com.google.firebase.database.snapshot.LeafNode):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void startChild(com.google.firebase.database.snapshot.ChildKey r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.ensureRange()
                boolean r0 = r2.needsComma
                if (r0 == 0) goto L13
                java.lang.StringBuilder r0 = r2.optHashValueBuilder
                java.lang.String r1 = ","
                r0.append(r1)
            L13:
                java.lang.StringBuilder r0 = r2.optHashValueBuilder
                r2.appendKey(r0, r3)
                java.lang.StringBuilder r0 = r2.optHashValueBuilder
                java.lang.String r1 = ":("
                r0.append(r1)
                int r0 = r2.currentPathDepth
                java.util.Stack<com.google.firebase.database.snapshot.ChildKey> r1 = r2.currentPath
                int r1 = r1.size()
                if (r0 != r1) goto L2f
                java.util.Stack<com.google.firebase.database.snapshot.ChildKey> r0 = r2.currentPath
                r0.add(r3)
                goto L36
            L2f:
                java.util.Stack<com.google.firebase.database.snapshot.ChildKey> r0 = r2.currentPath
                int r1 = r2.currentPathDepth
                r0.set(r1, r3)
            L36:
                int r3 = r2.currentPathDepth
                int r3 = r3 + 1
                r2.currentPathDepth = r3
                r3 = 0
                r2.needsComma = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder.startChild(com.google.firebase.database.snapshot.ChildKey):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void endChild() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r3.currentPathDepth
                r1 = 1
                int r0 = r0 - r1
                r3.currentPathDepth = r0
                boolean r0 = r3.buildingRange()
                if (r0 == 0) goto L18
                java.lang.StringBuilder r0 = r3.optHashValueBuilder
                java.lang.String r2 = ")"
                r0.append(r2)
            L18:
                r3.needsComma = r1
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder.endChild():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void finishHashing() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.currentPathDepth
                if (r0 != 0) goto Lb
                r0 = 1
                goto Lc
            Lb:
                r0 = 0
            Lc:
                java.lang.String r1 = "Can't finish hashing in the middle processing a child"
                com.google.firebase.database.core.utilities.Utilities.hardAssert(r0, r1)
                boolean r0 = r2.buildingRange()
                if (r0 == 0) goto L1a
                r2.endRange()
            L1a:
                java.util.List<java.lang.String> r0 = r2.currentHashes
                java.lang.String r1 = ""
                r0.add(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder.finishHashing():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void endRange() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r3.buildingRange()
                java.lang.String r1 = "Can't end range without starting a range!"
                com.google.firebase.database.core.utilities.Utilities.hardAssert(r0, r1)
                r0 = 0
            Lf:
                int r1 = r3.currentPathDepth
                java.lang.String r2 = ")"
                if (r0 >= r1) goto L1d
                java.lang.StringBuilder r1 = r3.optHashValueBuilder
                r1.append(r2)
                int r0 = r0 + 1
                goto Lf
            L1d:
                java.lang.StringBuilder r0 = r3.optHashValueBuilder
                r0.append(r2)
                int r0 = r3.lastLeafDepth
                com.google.firebase.database.core.Path r0 = r3.currentPath(r0)
                java.lang.StringBuilder r1 = r3.optHashValueBuilder
                java.lang.String r1 = r1.toString()
                java.lang.String r1 = com.google.firebase.database.core.utilities.Utilities.sha1HexDigest(r1)
                java.util.List<java.lang.String> r2 = r3.currentHashes
                r2.add(r1)
                java.util.List<com.google.firebase.database.core.Path> r1 = r3.currentPaths
                r1.add(r0)
                r0 = 0
                r3.optHashValueBuilder = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder.endRange():void");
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
    public static com.google.firebase.database.snapshot.CompoundHash fromNode(com.google.firebase.database.snapshot.Node r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.CompoundHash$SimpleSizeSplitStrategy r0 = new com.google.firebase.database.snapshot.CompoundHash$SimpleSizeSplitStrategy
            r0.<init>(r1)
            com.google.firebase.database.snapshot.CompoundHash r1 = fromNode(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.fromNode(com.google.firebase.database.snapshot.Node):com.google.firebase.database.snapshot.CompoundHash");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.database.snapshot.CompoundHash fromNode(com.google.firebase.database.snapshot.Node r1, com.google.firebase.database.snapshot.CompoundHash.SplitStrategy r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L1b
            com.google.firebase.database.snapshot.CompoundHash r1 = new com.google.firebase.database.snapshot.CompoundHash
            java.util.List r2 = java.util.Collections.emptyList()
            java.lang.String r0 = ""
            java.util.List r0 = java.util.Collections.singletonList(r0)
            r1.<init>(r2, r0)
            return r1
        L1b:
            com.google.firebase.database.snapshot.CompoundHash$CompoundHashBuilder r0 = new com.google.firebase.database.snapshot.CompoundHash$CompoundHashBuilder
            r0.<init>(r2)
            processNode(r1, r0)
            com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder.access$000(r0)
            com.google.firebase.database.snapshot.CompoundHash r1 = new com.google.firebase.database.snapshot.CompoundHash
            java.util.List r2 = com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder.access$100(r0)
            java.util.List r0 = com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder.access$200(r0)
            r1.<init>(r2, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.fromNode(com.google.firebase.database.snapshot.Node, com.google.firebase.database.snapshot.CompoundHash$SplitStrategy):com.google.firebase.database.snapshot.CompoundHash");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void processNode(com.google.firebase.database.snapshot.Node r2, com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isLeafNode()
            if (r0 == 0) goto L11
            com.google.firebase.database.snapshot.LeafNode r2 = (com.google.firebase.database.snapshot.LeafNode) r2
            com.google.firebase.database.snapshot.CompoundHash.CompoundHashBuilder.access$300(r3, r2)
            goto L26
        L11:
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L3c
            boolean r0 = r2 instanceof com.google.firebase.database.snapshot.ChildrenNode
            if (r0 == 0) goto L27
            com.google.firebase.database.snapshot.ChildrenNode r2 = (com.google.firebase.database.snapshot.ChildrenNode) r2
            com.google.firebase.database.snapshot.CompoundHash$1 r0 = new com.google.firebase.database.snapshot.CompoundHash$1
            r0.<init>(r3)
            r3 = 1
            r2.forEachChild(r0, r3)
        L26:
            return
        L27:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Expected children node, but got: "
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        L3c:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Can't calculate hash on empty node!"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.snapshot.CompoundHash.processNode(com.google.firebase.database.snapshot.Node, com.google.firebase.database.snapshot.CompoundHash$CompoundHashBuilder):void");
    }
}
