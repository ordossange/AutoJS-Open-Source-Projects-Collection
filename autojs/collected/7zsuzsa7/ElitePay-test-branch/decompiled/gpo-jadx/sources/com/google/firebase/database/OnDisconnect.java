package com.google.firebase.database;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.Repo;

/* JADX INFO: loaded from: classes.dex */
public class OnDisconnect {
    private Path path;
    private Repo repo;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.core.Path access$000(com.google.firebase.database.OnDisconnect r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r1 = r1.path
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.OnDisconnect.access$000(com.google.firebase.database.OnDisconnect):com.google.firebase.database.core.Path");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.core.Repo access$100(com.google.firebase.database.OnDisconnect r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Repo r1 = r1.repo
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.OnDisconnect.access$100(com.google.firebase.database.OnDisconnect):com.google.firebase.database.core.Repo");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    OnDisconnect(com.google.firebase.database.core.Repo r2, com.google.firebase.database.core.Path r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.repo = r2
            r1.path = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.OnDisconnect.<init>(com.google.firebase.database.core.Repo, com.google.firebase.database.core.Path):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.android.gms.tasks.Task<java.lang.Void> setValue(java.lang.Object r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Node r0 = com.google.firebase.database.snapshot.PriorityUtilities.NullPriority()
            r1 = 0
            com.google.android.gms.tasks.Task r3 = r2.onDisconnectSetInternal(r3, r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.OnDisconnect.setValue(java.lang.Object):com.google.android.gms.tasks.Task");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.android.gms.tasks.Task<java.lang.Void> setValue(java.lang.Object r2, java.lang.String r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r0 = r1.path
            com.google.firebase.database.snapshot.Node r3 = com.google.firebase.database.snapshot.PriorityUtilities.parsePriority(r0, r3)
            r0 = 0
            com.google.android.gms.tasks.Task r2 = r1.onDisconnectSetInternal(r2, r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.OnDisconnect.setValue(java.lang.Object, java.lang.String):com.google.android.gms.tasks.Task");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.android.gms.tasks.Task<java.lang.Void> setValue(java.lang.Object r2, double r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r0 = r1.path
            java.lang.Double r3 = java.lang.Double.valueOf(r3)
            com.google.firebase.database.snapshot.Node r3 = com.google.firebase.database.snapshot.PriorityUtilities.parsePriority(r0, r3)
            r4 = 0
            com.google.android.gms.tasks.Task r2 = r1.onDisconnectSetInternal(r2, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.OnDisconnect.setValue(java.lang.Object, double):com.google.android.gms.tasks.Task");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setValue(java.lang.Object r2, com.google.firebase.database.DatabaseReference.CompletionListener r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.snapshot.Node r0 = com.google.firebase.database.snapshot.PriorityUtilities.NullPriority()
            r1.onDisconnectSetInternal(r2, r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.OnDisconnect.setValue(java.lang.Object, com.google.firebase.database.DatabaseReference$CompletionListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setValue(java.lang.Object r2, java.lang.String r3, com.google.firebase.database.DatabaseReference.CompletionListener r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r0 = r1.path
            com.google.firebase.database.snapshot.Node r3 = com.google.firebase.database.snapshot.PriorityUtilities.parsePriority(r0, r3)
            r1.onDisconnectSetInternal(r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.OnDisconnect.setValue(java.lang.Object, java.lang.String, com.google.firebase.database.DatabaseReference$CompletionListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setValue(java.lang.Object r2, double r3, com.google.firebase.database.DatabaseReference.CompletionListener r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r0 = r1.path
            java.lang.Double r3 = java.lang.Double.valueOf(r3)
            com.google.firebase.database.snapshot.Node r3 = com.google.firebase.database.snapshot.PriorityUtilities.parsePriority(r0, r3)
            r1.onDisconnectSetInternal(r2, r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.OnDisconnect.setValue(java.lang.Object, double, com.google.firebase.database.DatabaseReference$CompletionListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setValue(java.lang.Object r2, java.util.Map r3, com.google.firebase.database.DatabaseReference.CompletionListener r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r0 = r1.path
            com.google.firebase.database.snapshot.Node r3 = com.google.firebase.database.snapshot.PriorityUtilities.parsePriority(r0, r3)
            r1.onDisconnectSetInternal(r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.OnDisconnect.setValue(java.lang.Object, java.util.Map, com.google.firebase.database.DatabaseReference$CompletionListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.android.gms.tasks.Task<java.lang.Void> onDisconnectSetInternal(java.lang.Object r2, com.google.firebase.database.snapshot.Node r3, com.google.firebase.database.DatabaseReference.CompletionListener r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r0 = r1.path
            com.google.firebase.database.core.utilities.Validation.validateWritablePath(r0)
            com.google.firebase.database.core.Path r0 = r1.path
            com.google.firebase.database.core.ValidationPath.validateWithObject(r0, r2)
            java.lang.Object r2 = com.google.firebase.database.core.utilities.encoding.CustomClassMapper.convertToPlainJavaTypes(r2)
            com.google.firebase.database.core.utilities.Validation.validateWritableObject(r2)
            com.google.firebase.database.snapshot.Node r2 = com.google.firebase.database.snapshot.NodeUtilities.NodeFromJSON(r2, r3)
            com.google.firebase.database.core.utilities.Pair r3 = com.google.firebase.database.core.utilities.Utilities.wrapOnComplete(r4)
            com.google.firebase.database.core.Repo r4 = r1.repo
            com.google.firebase.database.OnDisconnect$1 r0 = new com.google.firebase.database.OnDisconnect$1
            r0.<init>(r1, r2, r3)
            r4.scheduleNow(r0)
            java.lang.Object r2 = r3.getFirst()
            com.google.android.gms.tasks.Task r2 = (com.google.android.gms.tasks.Task) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.OnDisconnect.onDisconnectSetInternal(java.lang.Object, com.google.firebase.database.snapshot.Node, com.google.firebase.database.DatabaseReference$CompletionListener):com.google.android.gms.tasks.Task");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.android.gms.tasks.Task<java.lang.Void> updateChildren(java.util.Map<java.lang.String, java.lang.Object> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            com.google.android.gms.tasks.Task r2 = r1.updateChildrenInternal(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.OnDisconnect.updateChildren(java.util.Map):com.google.android.gms.tasks.Task");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void updateChildren(java.util.Map<java.lang.String, java.lang.Object> r2, com.google.firebase.database.DatabaseReference.CompletionListener r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.updateChildrenInternal(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.OnDisconnect.updateChildren(java.util.Map, com.google.firebase.database.DatabaseReference$CompletionListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.android.gms.tasks.Task<java.lang.Void> updateChildrenInternal(java.util.Map<java.lang.String, java.lang.Object> r4, com.google.firebase.database.DatabaseReference.CompletionListener r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Path r0 = r3.path
            java.util.Map r0 = com.google.firebase.database.core.utilities.Validation.parseAndValidateUpdate(r0, r4)
            com.google.firebase.database.core.utilities.Pair r5 = com.google.firebase.database.core.utilities.Utilities.wrapOnComplete(r5)
            com.google.firebase.database.core.Repo r1 = r3.repo
            com.google.firebase.database.OnDisconnect$2 r2 = new com.google.firebase.database.OnDisconnect$2
            r2.<init>(r3, r0, r5, r4)
            r1.scheduleNow(r2)
            java.lang.Object r4 = r5.getFirst()
            com.google.android.gms.tasks.Task r4 = (com.google.android.gms.tasks.Task) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.OnDisconnect.updateChildrenInternal(java.util.Map, com.google.firebase.database.DatabaseReference$CompletionListener):com.google.android.gms.tasks.Task");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.android.gms.tasks.Task<java.lang.Void> removeValue() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            com.google.android.gms.tasks.Task r0 = r1.setValue(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.OnDisconnect.removeValue():com.google.android.gms.tasks.Task");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void removeValue(com.google.firebase.database.DatabaseReference.CompletionListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.setValue(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.OnDisconnect.removeValue(com.google.firebase.database.DatabaseReference$CompletionListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.android.gms.tasks.Task<java.lang.Void> cancel() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            com.google.android.gms.tasks.Task r0 = r1.cancelInternal(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.OnDisconnect.cancel():com.google.android.gms.tasks.Task");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void cancel(com.google.firebase.database.DatabaseReference.CompletionListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.cancelInternal(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.OnDisconnect.cancel(com.google.firebase.database.DatabaseReference$CompletionListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.google.android.gms.tasks.Task<java.lang.Void> cancelInternal(com.google.firebase.database.DatabaseReference.CompletionListener r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.utilities.Pair r3 = com.google.firebase.database.core.utilities.Utilities.wrapOnComplete(r3)
            com.google.firebase.database.core.Repo r0 = r2.repo
            com.google.firebase.database.OnDisconnect$3 r1 = new com.google.firebase.database.OnDisconnect$3
            r1.<init>(r2, r3)
            r0.scheduleNow(r1)
            java.lang.Object r3 = r3.getFirst()
            com.google.android.gms.tasks.Task r3 = (com.google.android.gms.tasks.Task) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.OnDisconnect.cancelInternal(com.google.firebase.database.DatabaseReference$CompletionListener):com.google.android.gms.tasks.Task");
    }
}
