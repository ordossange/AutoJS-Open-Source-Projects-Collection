package com.google.firebase.database.core.view;

import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.Index;
import com.google.firebase.database.snapshot.Node;

/* JADX INFO: loaded from: classes.dex */
public final class QueryParams {
    public static final QueryParams DEFAULT_PARAMS;
    private static final String INDEX = "i";
    private static final String INDEX_END_NAME = "en";
    private static final String INDEX_END_VALUE = "ep";
    private static final String INDEX_START_NAME = "sn";
    private static final String INDEX_START_VALUE = "sp";
    private static final String LIMIT = "l";
    private static final String VIEW_FROM = "vf";
    private Index index;
    private ChildKey indexEndName;
    private Node indexEndValue;
    private ChildKey indexStartName;
    private Node indexStartValue;
    private String jsonSerialization;
    private Integer limit;
    private ViewFrom viewFrom;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public QueryParams() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            r0 = 0
            r2.indexStartValue = r0
            r2.indexStartName = r0
            r2.indexEndValue = r0
            r2.indexEndName = r0
            com.google.firebase.database.snapshot.PriorityIndex r1 = com.google.firebase.database.snapshot.PriorityIndex.getInstance()
            r2.index = r1
            r2.jsonSerialization = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.<init>():void");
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
            com.google.firebase.database.core.view.QueryParams r0 = new com.google.firebase.database.core.view.QueryParams
            r0.<init>()
            com.google.firebase.database.core.view.QueryParams.DEFAULT_PARAMS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.<clinit>():void");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    private static final class ViewFrom {
        private static final /* synthetic */ ViewFrom[] $VALUES;
        public static final ViewFrom LEFT;
        public static final ViewFrom RIGHT;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private ViewFrom(java.lang.String r2, int r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.ViewFrom.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.firebase.database.core.view.QueryParams.ViewFrom valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<com.google.firebase.database.core.view.QueryParams$ViewFrom> r0 = com.google.firebase.database.core.view.QueryParams.ViewFrom.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.firebase.database.core.view.QueryParams$ViewFrom r1 = (com.google.firebase.database.core.view.QueryParams.ViewFrom) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.ViewFrom.valueOf(java.lang.String):com.google.firebase.database.core.view.QueryParams$ViewFrom");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.google.firebase.database.core.view.QueryParams.ViewFrom[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.core.view.QueryParams$ViewFrom[] r0 = com.google.firebase.database.core.view.QueryParams.ViewFrom.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.firebase.database.core.view.QueryParams$ViewFrom[] r0 = (com.google.firebase.database.core.view.QueryParams.ViewFrom[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.ViewFrom.values():com.google.firebase.database.core.view.QueryParams$ViewFrom[]");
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
                com.google.firebase.database.core.view.QueryParams$ViewFrom r0 = new com.google.firebase.database.core.view.QueryParams$ViewFrom
                java.lang.String r1 = "LEFT"
                r2 = 0
                r0.<init>(r1, r2)
                com.google.firebase.database.core.view.QueryParams.ViewFrom.LEFT = r0
                com.google.firebase.database.core.view.QueryParams$ViewFrom r1 = new com.google.firebase.database.core.view.QueryParams$ViewFrom
                java.lang.String r2 = "RIGHT"
                r3 = 1
                r1.<init>(r2, r3)
                com.google.firebase.database.core.view.QueryParams.ViewFrom.RIGHT = r1
                com.google.firebase.database.core.view.QueryParams$ViewFrom[] r0 = new com.google.firebase.database.core.view.QueryParams.ViewFrom[]{r0, r1}
                com.google.firebase.database.core.view.QueryParams.ViewFrom.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.ViewFrom.<clinit>():void");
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
    public boolean hasStart() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Node r0 = r1.indexStartValue
            if (r0 == 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.hasStart():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.Node getIndexStartValue() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.hasStart()
            if (r0 == 0) goto Le
            com.google.firebase.database.snapshot.Node r0 = r2.indexStartValue
            return r0
        Le:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Cannot get index start value if start has not been set"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.getIndexStartValue():com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.ChildKey getIndexStartName() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.hasStart()
            if (r0 == 0) goto L15
            com.google.firebase.database.snapshot.ChildKey r0 = r2.indexStartName
            if (r0 == 0) goto L10
            return r0
        L10:
            com.google.firebase.database.snapshot.ChildKey r0 = com.google.firebase.database.snapshot.ChildKey.getMinName()
            return r0
        L15:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Cannot get index start name if start has not been set"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.getIndexStartName():com.google.firebase.database.snapshot.ChildKey");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean hasEnd() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Node r0 = r1.indexEndValue
            if (r0 == 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.hasEnd():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.Node getIndexEndValue() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.hasEnd()
            if (r0 == 0) goto Le
            com.google.firebase.database.snapshot.Node r0 = r2.indexEndValue
            return r0
        Le:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Cannot get index end value if start has not been set"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.getIndexEndValue():com.google.firebase.database.snapshot.Node");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.ChildKey getIndexEndName() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.hasEnd()
            if (r0 == 0) goto L15
            com.google.firebase.database.snapshot.ChildKey r0 = r2.indexEndName
            if (r0 == 0) goto L10
            return r0
        L10:
            com.google.firebase.database.snapshot.ChildKey r0 = com.google.firebase.database.snapshot.ChildKey.getMaxName()
            return r0
        L15:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Cannot get index end name if start has not been set"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.getIndexEndName():com.google.firebase.database.snapshot.ChildKey");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean hasLimit() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Integer r0 = r1.limit
            if (r0 == 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.hasLimit():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean hasAnchoredLimit() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.hasLimit()
            if (r0 == 0) goto L11
            com.google.firebase.database.core.view.QueryParams$ViewFrom r0 = r1.viewFrom
            if (r0 == 0) goto L11
            r0 = 1
            goto L12
        L11:
            r0 = 0
        L12:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.hasAnchoredLimit():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getLimit() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.hasLimit()
            if (r0 == 0) goto L12
            java.lang.Integer r0 = r2.limit
            int r0 = r0.intValue()
            return r0
        L12:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Cannot get limit if limit has not been set"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.getLimit():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.snapshot.Index getIndex() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Index r0 = r1.index
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.getIndex():com.google.firebase.database.snapshot.Index");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.firebase.database.core.view.QueryParams copy() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.QueryParams r0 = new com.google.firebase.database.core.view.QueryParams
            r0.<init>()
            java.lang.Integer r1 = r2.limit
            r0.limit = r1
            com.google.firebase.database.snapshot.Node r1 = r2.indexStartValue
            r0.indexStartValue = r1
            com.google.firebase.database.snapshot.ChildKey r1 = r2.indexStartName
            r0.indexStartName = r1
            com.google.firebase.database.snapshot.Node r1 = r2.indexEndValue
            r0.indexEndValue = r1
            com.google.firebase.database.snapshot.ChildKey r1 = r2.indexEndName
            r0.indexEndName = r1
            com.google.firebase.database.core.view.QueryParams$ViewFrom r1 = r2.viewFrom
            r0.viewFrom = r1
            com.google.firebase.database.snapshot.Index r1 = r2.index
            r0.index = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.copy():com.google.firebase.database.core.view.QueryParams");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.view.QueryParams limitToFirst(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.QueryParams r0 = r1.copy()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.limit = r2
            com.google.firebase.database.core.view.QueryParams$ViewFrom r2 = com.google.firebase.database.core.view.QueryParams.ViewFrom.LEFT
            r0.viewFrom = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.limitToFirst(int):com.google.firebase.database.core.view.QueryParams");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.view.QueryParams limitToLast(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.QueryParams r0 = r1.copy()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.limit = r2
            com.google.firebase.database.core.view.QueryParams$ViewFrom r2 = com.google.firebase.database.core.view.QueryParams.ViewFrom.RIGHT
            r0.viewFrom = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.limitToLast(int):com.google.firebase.database.core.view.QueryParams");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.view.QueryParams startAt(com.google.firebase.database.snapshot.Node r3, com.google.firebase.database.snapshot.ChildKey r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isLeafNode()
            r1 = 1
            if (r0 != 0) goto L15
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L13
            goto L15
        L13:
            r0 = 0
            goto L16
        L15:
            r0 = r1
        L16:
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r0)
            boolean r0 = r3 instanceof com.google.firebase.database.snapshot.LongNode
            r0 = r0 ^ r1
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r0)
            com.google.firebase.database.core.view.QueryParams r0 = r2.copy()
            r0.indexStartValue = r3
            r0.indexStartName = r4
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.startAt(com.google.firebase.database.snapshot.Node, com.google.firebase.database.snapshot.ChildKey):com.google.firebase.database.core.view.QueryParams");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.view.QueryParams endAt(com.google.firebase.database.snapshot.Node r3, com.google.firebase.database.snapshot.ChildKey r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isLeafNode()
            r1 = 1
            if (r0 != 0) goto L15
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L13
            goto L15
        L13:
            r0 = 0
            goto L16
        L15:
            r0 = r1
        L16:
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r0)
            boolean r0 = r3 instanceof com.google.firebase.database.snapshot.LongNode
            r0 = r0 ^ r1
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r0)
            com.google.firebase.database.core.view.QueryParams r0 = r2.copy()
            r0.indexEndValue = r3
            r0.indexEndName = r4
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.endAt(com.google.firebase.database.snapshot.Node, com.google.firebase.database.snapshot.ChildKey):com.google.firebase.database.core.view.QueryParams");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.view.QueryParams orderBy(com.google.firebase.database.snapshot.Index r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.QueryParams r0 = r1.copy()
            r0.index = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.orderBy(com.google.firebase.database.snapshot.Index):com.google.firebase.database.core.view.QueryParams");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isViewFromLeft() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.QueryParams$ViewFrom r0 = r2.viewFrom
            if (r0 == 0) goto L11
            com.google.firebase.database.core.view.QueryParams$ViewFrom r1 = com.google.firebase.database.core.view.QueryParams.ViewFrom.LEFT
            if (r0 != r1) goto Lf
            r0 = 1
            goto L15
        Lf:
            r0 = 0
            goto L15
        L11:
            boolean r0 = r2.hasStart()
        L15:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.isViewFromLeft():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.Map<java.lang.String, java.lang.Object> getWireProtocolParams() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            boolean r1 = r5.hasStart()
            if (r1 == 0) goto L28
            com.google.firebase.database.snapshot.Node r1 = r5.indexStartValue
            java.lang.Object r1 = r1.getValue()
            java.lang.String r2 = "sp"
            r0.put(r2, r1)
            com.google.firebase.database.snapshot.ChildKey r1 = r5.indexStartName
            if (r1 == 0) goto L28
            java.lang.String r2 = "sn"
            java.lang.String r1 = r1.asString()
            r0.put(r2, r1)
        L28:
            boolean r1 = r5.hasEnd()
            if (r1 == 0) goto L46
            com.google.firebase.database.snapshot.Node r1 = r5.indexEndValue
            java.lang.Object r1 = r1.getValue()
            java.lang.String r2 = "ep"
            r0.put(r2, r1)
            com.google.firebase.database.snapshot.ChildKey r1 = r5.indexEndName
            if (r1 == 0) goto L46
            java.lang.String r2 = "en"
            java.lang.String r1 = r1.asString()
            r0.put(r2, r1)
        L46:
            java.lang.Integer r1 = r5.limit
            if (r1 == 0) goto L78
            java.lang.String r2 = "l"
            r0.put(r2, r1)
            com.google.firebase.database.core.view.QueryParams$ViewFrom r1 = r5.viewFrom
            if (r1 != 0) goto L5e
            boolean r1 = r5.hasStart()
            if (r1 == 0) goto L5c
            com.google.firebase.database.core.view.QueryParams$ViewFrom r1 = com.google.firebase.database.core.view.QueryParams.ViewFrom.LEFT
            goto L5e
        L5c:
            com.google.firebase.database.core.view.QueryParams$ViewFrom r1 = com.google.firebase.database.core.view.QueryParams.ViewFrom.RIGHT
        L5e:
            int[] r3 = com.google.firebase.database.core.view.QueryParams.AnonymousClass1.$SwitchMap$com$google$firebase$database$core$view$QueryParams$ViewFrom
            int r1 = r1.ordinal()
            r1 = r3[r1]
            r3 = 1
            java.lang.String r4 = "vf"
            if (r1 == r3) goto L75
            r2 = 2
            if (r1 == r2) goto L6f
            goto L78
        L6f:
            java.lang.String r1 = "r"
            r0.put(r4, r1)
            goto L78
        L75:
            r0.put(r4, r2)
        L78:
            com.google.firebase.database.snapshot.Index r1 = r5.index
            com.google.firebase.database.snapshot.PriorityIndex r2 = com.google.firebase.database.snapshot.PriorityIndex.getInstance()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L8f
            com.google.firebase.database.snapshot.Index r1 = r5.index
            java.lang.String r1 = r1.getQueryDefinition()
            java.lang.String r2 = "i"
            r0.put(r2, r1)
        L8f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.getWireProtocolParams():java.util.Map");
    }

    /* JADX INFO: renamed from: com.google.firebase.database.core.view.QueryParams$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$firebase$database$core$view$QueryParams$ViewFrom;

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
                com.google.firebase.database.core.view.QueryParams$ViewFrom[] r0 = com.google.firebase.database.core.view.QueryParams.ViewFrom.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.google.firebase.database.core.view.QueryParams.AnonymousClass1.$SwitchMap$com$google$firebase$database$core$view$QueryParams$ViewFrom = r0
                com.google.firebase.database.core.view.QueryParams$ViewFrom r1 = com.google.firebase.database.core.view.QueryParams.ViewFrom.LEFT     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = com.google.firebase.database.core.view.QueryParams.AnonymousClass1.$SwitchMap$com$google$firebase$database$core$view$QueryParams$ViewFrom     // Catch: java.lang.NoSuchFieldError -> L22
                com.google.firebase.database.core.view.QueryParams$ViewFrom r1 = com.google.firebase.database.core.view.QueryParams.ViewFrom.RIGHT     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.AnonymousClass1.<clinit>():void");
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
    public boolean loadsAllData() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.hasStart()
            if (r0 != 0) goto L19
            boolean r0 = r1.hasEnd()
            if (r0 != 0) goto L19
            boolean r0 = r1.hasLimit()
            if (r0 != 0) goto L19
            r0 = 1
            goto L1a
        L19:
            r0 = 0
        L1a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.loadsAllData():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isDefault() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.loadsAllData()
            if (r0 == 0) goto L19
            com.google.firebase.database.snapshot.Index r0 = r2.index
            com.google.firebase.database.snapshot.PriorityIndex r1 = com.google.firebase.database.snapshot.PriorityIndex.getInstance()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L19
            r0 = 1
            goto L1a
        L19:
            r0 = 0
        L1a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.isDefault():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isValid() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.hasStart()
            if (r0 == 0) goto L20
            boolean r0 = r1.hasEnd()
            if (r0 == 0) goto L20
            boolean r0 = r1.hasLimit()
            if (r0 == 0) goto L20
            boolean r0 = r1.hasAnchoredLimit()
            if (r0 == 0) goto L1e
            goto L20
        L1e:
            r0 = 0
            goto L21
        L20:
            r0 = 1
        L21:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.isValid():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String toJSON() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r2.jsonSerialization
            if (r0 != 0) goto L1b
            java.util.Map r0 = r2.getWireProtocolParams()     // Catch: java.io.IOException -> L14
            java.lang.String r0 = com.google.firebase.database.util.JsonMapper.serializeJson(r0)     // Catch: java.io.IOException -> L14
            r2.jsonSerialization = r0     // Catch: java.io.IOException -> L14
            goto L1b
        L14:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L1b:
            java.lang.String r0 = r2.jsonSerialization
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.toJSON():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.database.core.view.QueryParams fromQueryObject(java.util.Map<java.lang.String, java.lang.Object> r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.QueryParams r0 = new com.google.firebase.database.core.view.QueryParams
            r0.<init>()
            java.lang.String r1 = "l"
            java.lang.Object r2 = r4.get(r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            r0.limit = r2
            java.lang.String r2 = "sp"
            boolean r3 = r4.containsKey(r2)
            if (r3 == 0) goto L3a
            java.lang.Object r2 = r4.get(r2)
            com.google.firebase.database.snapshot.Node r2 = com.google.firebase.database.snapshot.NodeUtilities.NodeFromJSON(r2)
            com.google.firebase.database.snapshot.Node r2 = normalizeValue(r2)
            r0.indexStartValue = r2
            java.lang.String r2 = "sn"
            java.lang.Object r2 = r4.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L3a
            com.google.firebase.database.snapshot.ChildKey r2 = com.google.firebase.database.snapshot.ChildKey.fromString(r2)
            r0.indexStartName = r2
        L3a:
            java.lang.String r2 = "ep"
            boolean r3 = r4.containsKey(r2)
            if (r3 == 0) goto L60
            java.lang.Object r2 = r4.get(r2)
            com.google.firebase.database.snapshot.Node r2 = com.google.firebase.database.snapshot.NodeUtilities.NodeFromJSON(r2)
            com.google.firebase.database.snapshot.Node r2 = normalizeValue(r2)
            r0.indexEndValue = r2
            java.lang.String r2 = "en"
            java.lang.Object r2 = r4.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L60
            com.google.firebase.database.snapshot.ChildKey r2 = com.google.firebase.database.snapshot.ChildKey.fromString(r2)
            r0.indexEndName = r2
        L60:
            java.lang.String r2 = "vf"
            java.lang.Object r2 = r4.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L77
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L73
            com.google.firebase.database.core.view.QueryParams$ViewFrom r1 = com.google.firebase.database.core.view.QueryParams.ViewFrom.LEFT
            goto L75
        L73:
            com.google.firebase.database.core.view.QueryParams$ViewFrom r1 = com.google.firebase.database.core.view.QueryParams.ViewFrom.RIGHT
        L75:
            r0.viewFrom = r1
        L77:
            java.lang.String r1 = "i"
            java.lang.Object r4 = r4.get(r1)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L87
            com.google.firebase.database.snapshot.Index r4 = com.google.firebase.database.snapshot.Index.fromQueryDefinition(r4)
            r0.index = r4
        L87:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.fromQueryObject(java.util.Map):com.google.firebase.database.core.view.QueryParams");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.firebase.database.core.view.filter.NodeFilter getNodeFilter() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.loadsAllData()
            if (r0 == 0) goto L15
            com.google.firebase.database.core.view.filter.IndexedFilter r0 = new com.google.firebase.database.core.view.filter.IndexedFilter
            com.google.firebase.database.snapshot.Index r1 = r2.getIndex()
            r0.<init>(r1)
            return r0
        L15:
            boolean r0 = r2.hasLimit()
            if (r0 == 0) goto L21
            com.google.firebase.database.core.view.filter.LimitedFilter r0 = new com.google.firebase.database.core.view.filter.LimitedFilter
            r0.<init>(r2)
            return r0
        L21:
            com.google.firebase.database.core.view.filter.RangedFilter r0 = new com.google.firebase.database.core.view.filter.RangedFilter
            r0.<init>(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.getNodeFilter():com.google.firebase.database.core.view.filter.NodeFilter");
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
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map r0 = r1.getWireProtocolParams()
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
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
            if (r4 != r5) goto L9
            return r0
        L9:
            r1 = 0
            if (r5 == 0) goto L92
            java.lang.Class r2 = r4.getClass()
            java.lang.Class r3 = r5.getClass()
            if (r2 == r3) goto L18
            goto L92
        L18:
            com.google.firebase.database.core.view.QueryParams r5 = (com.google.firebase.database.core.view.QueryParams) r5
            java.lang.Integer r2 = r4.limit
            if (r2 == 0) goto L27
            java.lang.Integer r3 = r5.limit
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L2c
            goto L2b
        L27:
            java.lang.Integer r2 = r5.limit
            if (r2 == 0) goto L2c
        L2b:
            return r1
        L2c:
            com.google.firebase.database.snapshot.Index r2 = r4.index
            if (r2 == 0) goto L39
            com.google.firebase.database.snapshot.Index r3 = r5.index
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L3e
            goto L3d
        L39:
            com.google.firebase.database.snapshot.Index r2 = r5.index
            if (r2 == 0) goto L3e
        L3d:
            return r1
        L3e:
            com.google.firebase.database.snapshot.ChildKey r2 = r4.indexEndName
            if (r2 == 0) goto L4b
            com.google.firebase.database.snapshot.ChildKey r3 = r5.indexEndName
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L50
            goto L4f
        L4b:
            com.google.firebase.database.snapshot.ChildKey r2 = r5.indexEndName
            if (r2 == 0) goto L50
        L4f:
            return r1
        L50:
            com.google.firebase.database.snapshot.Node r2 = r4.indexEndValue
            if (r2 == 0) goto L5d
            com.google.firebase.database.snapshot.Node r3 = r5.indexEndValue
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L62
            goto L61
        L5d:
            com.google.firebase.database.snapshot.Node r2 = r5.indexEndValue
            if (r2 == 0) goto L62
        L61:
            return r1
        L62:
            com.google.firebase.database.snapshot.ChildKey r2 = r4.indexStartName
            if (r2 == 0) goto L6f
            com.google.firebase.database.snapshot.ChildKey r3 = r5.indexStartName
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L74
            goto L73
        L6f:
            com.google.firebase.database.snapshot.ChildKey r2 = r5.indexStartName
            if (r2 == 0) goto L74
        L73:
            return r1
        L74:
            com.google.firebase.database.snapshot.Node r2 = r4.indexStartValue
            if (r2 == 0) goto L81
            com.google.firebase.database.snapshot.Node r3 = r5.indexStartValue
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L86
            goto L85
        L81:
            com.google.firebase.database.snapshot.Node r2 = r5.indexStartValue
            if (r2 == 0) goto L86
        L85:
            return r1
        L86:
            boolean r2 = r4.isViewFromLeft()
            boolean r5 = r5.isViewFromLeft()
            if (r2 == r5) goto L91
            return r1
        L91:
            return r0
        L92:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.equals(java.lang.Object):boolean");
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
            java.lang.Integer r0 = r3.limit
            r1 = 0
            if (r0 == 0) goto Lf
            int r0 = r0.intValue()
            goto L10
        Lf:
            r0 = r1
        L10:
            int r0 = r0 * 31
            boolean r2 = r3.isViewFromLeft()
            if (r2 == 0) goto L1b
            r2 = 1231(0x4cf, float:1.725E-42)
            goto L1d
        L1b:
            r2 = 1237(0x4d5, float:1.733E-42)
        L1d:
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.google.firebase.database.snapshot.Node r2 = r3.indexStartValue
            if (r2 == 0) goto L29
            int r2 = r2.hashCode()
            goto L2a
        L29:
            r2 = r1
        L2a:
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.google.firebase.database.snapshot.ChildKey r2 = r3.indexStartName
            if (r2 == 0) goto L36
            int r2 = r2.hashCode()
            goto L37
        L36:
            r2 = r1
        L37:
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.google.firebase.database.snapshot.Node r2 = r3.indexEndValue
            if (r2 == 0) goto L43
            int r2 = r2.hashCode()
            goto L44
        L43:
            r2 = r1
        L44:
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.google.firebase.database.snapshot.ChildKey r2 = r3.indexEndName
            if (r2 == 0) goto L50
            int r2 = r2.hashCode()
            goto L51
        L50:
            r2 = r1
        L51:
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.google.firebase.database.snapshot.Index r2 = r3.index
            if (r2 == 0) goto L5c
            int r1 = r2.hashCode()
        L5c:
            int r0 = r0 + r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.hashCode():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.firebase.database.snapshot.Node normalizeValue(com.google.firebase.database.snapshot.Node r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3 instanceof com.google.firebase.database.snapshot.StringNode
            if (r0 != 0) goto L4b
            boolean r0 = r3 instanceof com.google.firebase.database.snapshot.BooleanNode
            if (r0 != 0) goto L4b
            boolean r0 = r3 instanceof com.google.firebase.database.snapshot.DoubleNode
            if (r0 != 0) goto L4b
            boolean r0 = r3 instanceof com.google.firebase.database.snapshot.EmptyNode
            if (r0 == 0) goto L16
            goto L4b
        L16:
            boolean r0 = r3 instanceof com.google.firebase.database.snapshot.LongNode
            if (r0 == 0) goto L32
            com.google.firebase.database.snapshot.DoubleNode r0 = new com.google.firebase.database.snapshot.DoubleNode
            java.lang.Object r3 = r3.getValue()
            java.lang.Long r3 = (java.lang.Long) r3
            double r1 = r3.doubleValue()
            java.lang.Double r3 = java.lang.Double.valueOf(r1)
            com.google.firebase.database.snapshot.Node r1 = com.google.firebase.database.snapshot.PriorityUtilities.NullPriority()
            r0.<init>(r3, r1)
            return r0
        L32:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected value passed to normalizeValue: "
            r1.<init>(r2)
            java.lang.Object r3 = r3.getValue()
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        L4b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.QueryParams.normalizeValue(com.google.firebase.database.snapshot.Node):com.google.firebase.database.snapshot.Node");
    }
}
