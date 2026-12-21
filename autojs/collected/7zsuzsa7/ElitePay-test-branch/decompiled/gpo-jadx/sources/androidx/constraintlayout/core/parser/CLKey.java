package androidx.constraintlayout.core.parser;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class CLKey extends CLContainer {
    private static ArrayList<String> sections;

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
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            androidx.constraintlayout.core.parser.CLKey.sections = r0
            java.lang.String r1 = "ConstraintSets"
            r0.add(r1)
            java.util.ArrayList<java.lang.String> r0 = androidx.constraintlayout.core.parser.CLKey.sections
            java.lang.String r1 = "Variables"
            r0.add(r1)
            java.util.ArrayList<java.lang.String> r0 = androidx.constraintlayout.core.parser.CLKey.sections
            java.lang.String r1 = "Generate"
            r0.add(r1)
            java.util.ArrayList<java.lang.String> r0 = androidx.constraintlayout.core.parser.CLKey.sections
            java.lang.String r1 = "Transitions"
            r0.add(r1)
            java.util.ArrayList<java.lang.String> r0 = androidx.constraintlayout.core.parser.CLKey.sections
            java.lang.String r1 = "KeyFrames"
            r0.add(r1)
            java.util.ArrayList<java.lang.String> r0 = androidx.constraintlayout.core.parser.CLKey.sections
            java.lang.String r1 = "KeyAttributes"
            r0.add(r1)
            java.util.ArrayList<java.lang.String> r0 = androidx.constraintlayout.core.parser.CLKey.sections
            java.lang.String r1 = "KeyPositions"
            r0.add(r1)
            java.util.ArrayList<java.lang.String> r0 = androidx.constraintlayout.core.parser.CLKey.sections
            java.lang.String r1 = "KeyCycles"
            r0.add(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLKey.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public CLKey(char[] r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLKey.<init>(char[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.constraintlayout.core.parser.CLElement allocate(char[] r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.parser.CLKey r0 = new androidx.constraintlayout.core.parser.CLKey
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLKey.allocate(char[]):androidx.constraintlayout.core.parser.CLElement");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.constraintlayout.core.parser.CLElement allocate(java.lang.String r3, androidx.constraintlayout.core.parser.CLElement r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.parser.CLKey r0 = new androidx.constraintlayout.core.parser.CLKey
            char[] r1 = r3.toCharArray()
            r0.<init>(r1)
            r1 = 0
            r0.setStart(r1)
            int r3 = r3.length()
            int r3 = r3 + (-1)
            long r1 = (long) r3
            r0.setEnd(r1)
            r0.set(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLKey.allocate(java.lang.String, androidx.constraintlayout.core.parser.CLElement):androidx.constraintlayout.core.parser.CLElement");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String getName() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r1.content()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLKey.getName():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.parser.CLElement
    protected java.lang.String toJSON() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.constraintlayout.core.parser.CLElement> r0 = r3.mElements
            int r0 = r0.size()
            if (r0 <= 0) goto L3e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r3.getDebugName()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = r3.content()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ": "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.util.ArrayList<androidx.constraintlayout.core.parser.CLElement> r1 = r3.mElements
            r2 = 0
            java.lang.Object r1 = r1.get(r2)
            androidx.constraintlayout.core.parser.CLElement r1 = (androidx.constraintlayout.core.parser.CLElement) r1
            java.lang.String r1 = r1.toJSON()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        L3e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r3.getDebugName()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = r3.content()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ": <> "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLKey.toJSON():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.constraintlayout.core.parser.CLElement
    protected java.lang.String toFormattedJSON(int r6, int r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = r5.getDebugName()
            r0.<init>(r1)
            r5.addIndent(r0, r6)
            java.lang.String r1 = r5.content()
            java.util.ArrayList<androidx.constraintlayout.core.parser.CLElement> r2 = r5.mElements
            int r2 = r2.size()
            if (r2 <= 0) goto L72
            r0.append(r1)
            java.lang.String r2 = ": "
            r0.append(r2)
            java.util.ArrayList<java.lang.String> r2 = androidx.constraintlayout.core.parser.CLKey.sections
            boolean r1 = r2.contains(r1)
            if (r1 == 0) goto L2e
            r7 = 3
        L2e:
            r1 = 0
            if (r7 <= 0) goto L43
            java.util.ArrayList<androidx.constraintlayout.core.parser.CLElement> r2 = r5.mElements
            java.lang.Object r1 = r2.get(r1)
            androidx.constraintlayout.core.parser.CLElement r1 = (androidx.constraintlayout.core.parser.CLElement) r1
            int r7 = r7 + (-1)
            java.lang.String r6 = r1.toFormattedJSON(r6, r7)
            r0.append(r6)
            goto L6d
        L43:
            java.util.ArrayList<androidx.constraintlayout.core.parser.CLElement> r2 = r5.mElements
            java.lang.Object r2 = r2.get(r1)
            androidx.constraintlayout.core.parser.CLElement r2 = (androidx.constraintlayout.core.parser.CLElement) r2
            java.lang.String r2 = r2.toJSON()
            int r3 = r2.length()
            int r3 = r3 + r6
            int r4 = androidx.constraintlayout.core.parser.CLKey.MAX_LINE
            if (r3 >= r4) goto L5c
            r0.append(r2)
            goto L6d
        L5c:
            java.util.ArrayList<androidx.constraintlayout.core.parser.CLElement> r2 = r5.mElements
            java.lang.Object r1 = r2.get(r1)
            androidx.constraintlayout.core.parser.CLElement r1 = (androidx.constraintlayout.core.parser.CLElement) r1
            int r7 = r7 + (-1)
            java.lang.String r6 = r1.toFormattedJSON(r6, r7)
            r0.append(r6)
        L6d:
            java.lang.String r6 = r0.toString()
            return r6
        L72:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.StringBuilder r6 = r6.append(r1)
            java.lang.String r7 = ": <> "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLKey.toFormattedJSON(int, int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void set(androidx.constraintlayout.core.parser.CLElement r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.constraintlayout.core.parser.CLElement> r0 = r2.mElements
            int r0 = r0.size()
            if (r0 <= 0) goto L14
            java.util.ArrayList<androidx.constraintlayout.core.parser.CLElement> r0 = r2.mElements
            r1 = 0
            r0.set(r1, r3)
            goto L19
        L14:
            java.util.ArrayList<androidx.constraintlayout.core.parser.CLElement> r0 = r2.mElements
            r0.add(r3)
        L19:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLKey.set(androidx.constraintlayout.core.parser.CLElement):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.constraintlayout.core.parser.CLElement getValue() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.constraintlayout.core.parser.CLElement> r0 = r2.mElements
            int r0 = r0.size()
            if (r0 <= 0) goto L17
            java.util.ArrayList<androidx.constraintlayout.core.parser.CLElement> r0 = r2.mElements
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            androidx.constraintlayout.core.parser.CLElement r0 = (androidx.constraintlayout.core.parser.CLElement) r0
            return r0
        L17:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.parser.CLKey.getValue():androidx.constraintlayout.core.parser.CLElement");
    }
}
