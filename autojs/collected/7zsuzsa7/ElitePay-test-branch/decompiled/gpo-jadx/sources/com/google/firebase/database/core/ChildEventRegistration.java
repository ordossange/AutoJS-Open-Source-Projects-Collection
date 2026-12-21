package com.google.firebase.database.core;

import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.core.view.QuerySpec;

/* JADX INFO: loaded from: classes.dex */
public class ChildEventRegistration extends EventRegistration {
    private final ChildEventListener eventListener;
    private final Repo repo;
    private final QuerySpec spec;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ChildEventRegistration(com.google.firebase.database.core.Repo r2, com.google.firebase.database.ChildEventListener r3, com.google.firebase.database.core.view.QuerySpec r4) {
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
            r1.eventListener = r3
            r1.spec = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ChildEventRegistration.<init>(com.google.firebase.database.core.Repo, com.google.firebase.database.ChildEventListener, com.google.firebase.database.core.view.QuerySpec):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.EventRegistration
    public boolean respondsTo(com.google.firebase.database.core.view.Event.EventType r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.Event$EventType r0 = com.google.firebase.database.core.view.Event.EventType.VALUE
            if (r2 == r0) goto Lb
            r2 = 1
            goto Lc
        Lb:
            r2 = 0
        Lc:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ChildEventRegistration.respondsTo(com.google.firebase.database.core.view.Event$EventType):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean equals(java.lang.Object r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3 instanceof com.google.firebase.database.core.ChildEventRegistration
            if (r0 == 0) goto L2b
            com.google.firebase.database.core.ChildEventRegistration r3 = (com.google.firebase.database.core.ChildEventRegistration) r3
            com.google.firebase.database.ChildEventListener r0 = r3.eventListener
            com.google.firebase.database.ChildEventListener r1 = r2.eventListener
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L2b
            com.google.firebase.database.core.Repo r0 = r3.repo
            com.google.firebase.database.core.Repo r1 = r2.repo
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L2b
            com.google.firebase.database.core.view.QuerySpec r3 = r3.spec
            com.google.firebase.database.core.view.QuerySpec r0 = r2.spec
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L2b
            r3 = 1
            goto L2c
        L2b:
            r3 = 0
        L2c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ChildEventRegistration.equals(java.lang.Object):boolean");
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
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.ChildEventListener r0 = r2.eventListener
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            com.google.firebase.database.core.Repo r1 = r2.repo
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.google.firebase.database.core.view.QuerySpec r1 = r2.spec
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ChildEventRegistration.hashCode():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.EventRegistration
    public com.google.firebase.database.core.view.DataEvent createEvent(com.google.firebase.database.core.view.Change r3, com.google.firebase.database.core.view.QuerySpec r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Repo r0 = r2.repo
            com.google.firebase.database.core.Path r4 = r4.getPath()
            com.google.firebase.database.snapshot.ChildKey r1 = r3.getChildKey()
            com.google.firebase.database.core.Path r4 = r4.child(r1)
            com.google.firebase.database.DatabaseReference r4 = com.google.firebase.database.InternalHelpers.createReference(r0, r4)
            com.google.firebase.database.snapshot.IndexedNode r0 = r3.getIndexedNode()
            com.google.firebase.database.DataSnapshot r4 = com.google.firebase.database.InternalHelpers.createDataSnapshot(r4, r0)
            com.google.firebase.database.snapshot.ChildKey r0 = r3.getPrevName()
            if (r0 == 0) goto L2e
            com.google.firebase.database.snapshot.ChildKey r0 = r3.getPrevName()
            java.lang.String r0 = r0.asString()
            goto L2f
        L2e:
            r0 = 0
        L2f:
            com.google.firebase.database.core.view.DataEvent r1 = new com.google.firebase.database.core.view.DataEvent
            com.google.firebase.database.core.view.Event$EventType r3 = r3.getEventType()
            r1.<init>(r3, r2, r4, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ChildEventRegistration.createEvent(com.google.firebase.database.core.view.Change, com.google.firebase.database.core.view.QuerySpec):com.google.firebase.database.core.view.DataEvent");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.EventRegistration
    public void fireEvent(com.google.firebase.database.core.view.DataEvent r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isZombied()
            if (r0 == 0) goto Lc
            return
        Lc:
            int[] r0 = com.google.firebase.database.core.ChildEventRegistration.AnonymousClass1.$SwitchMap$com$google$firebase$database$core$view$Event$EventType
            com.google.firebase.database.core.view.Event$EventType r1 = r3.getEventType()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L4b
            r1 = 2
            if (r0 == r1) goto L3d
            r1 = 3
            if (r0 == r1) goto L2f
            r1 = 4
            if (r0 == r1) goto L25
            goto L58
        L25:
            com.google.firebase.database.ChildEventListener r0 = r2.eventListener
            com.google.firebase.database.DataSnapshot r3 = r3.getSnapshot()
            r0.onChildRemoved(r3)
            goto L58
        L2f:
            com.google.firebase.database.ChildEventListener r0 = r2.eventListener
            com.google.firebase.database.DataSnapshot r1 = r3.getSnapshot()
            java.lang.String r3 = r3.getPreviousName()
            r0.onChildMoved(r1, r3)
            goto L58
        L3d:
            com.google.firebase.database.ChildEventListener r0 = r2.eventListener
            com.google.firebase.database.DataSnapshot r1 = r3.getSnapshot()
            java.lang.String r3 = r3.getPreviousName()
            r0.onChildChanged(r1, r3)
            goto L58
        L4b:
            com.google.firebase.database.ChildEventListener r0 = r2.eventListener
            com.google.firebase.database.DataSnapshot r1 = r3.getSnapshot()
            java.lang.String r3 = r3.getPreviousName()
            r0.onChildAdded(r1, r3)
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ChildEventRegistration.fireEvent(com.google.firebase.database.core.view.DataEvent):void");
    }

    /* JADX INFO: renamed from: com.google.firebase.database.core.ChildEventRegistration$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$firebase$database$core$view$Event$EventType;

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
                com.google.firebase.database.core.view.Event$EventType[] r0 = com.google.firebase.database.core.view.Event.EventType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.google.firebase.database.core.ChildEventRegistration.AnonymousClass1.$SwitchMap$com$google$firebase$database$core$view$Event$EventType = r0
                com.google.firebase.database.core.view.Event$EventType r1 = com.google.firebase.database.core.view.Event.EventType.CHILD_ADDED     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = com.google.firebase.database.core.ChildEventRegistration.AnonymousClass1.$SwitchMap$com$google$firebase$database$core$view$Event$EventType     // Catch: java.lang.NoSuchFieldError -> L22
                com.google.firebase.database.core.view.Event$EventType r1 = com.google.firebase.database.core.view.Event.EventType.CHILD_CHANGED     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                int[] r0 = com.google.firebase.database.core.ChildEventRegistration.AnonymousClass1.$SwitchMap$com$google$firebase$database$core$view$Event$EventType     // Catch: java.lang.NoSuchFieldError -> L2d
                com.google.firebase.database.core.view.Event$EventType r1 = com.google.firebase.database.core.view.Event.EventType.CHILD_MOVED     // Catch: java.lang.NoSuchFieldError -> L2d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2d
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2d
            L2d:
                int[] r0 = com.google.firebase.database.core.ChildEventRegistration.AnonymousClass1.$SwitchMap$com$google$firebase$database$core$view$Event$EventType     // Catch: java.lang.NoSuchFieldError -> L38
                com.google.firebase.database.core.view.Event$EventType r1 = com.google.firebase.database.core.view.Event.EventType.CHILD_REMOVED     // Catch: java.lang.NoSuchFieldError -> L38
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L38
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L38
            L38:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ChildEventRegistration.AnonymousClass1.<clinit>():void");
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
    @Override // com.google.firebase.database.core.EventRegistration
    public void fireCancelEvent(com.google.firebase.database.DatabaseError r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.ChildEventListener r0 = r1.eventListener
            r0.onCancelled(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ChildEventRegistration.fireCancelEvent(com.google.firebase.database.DatabaseError):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.EventRegistration
    public com.google.firebase.database.core.EventRegistration clone(com.google.firebase.database.core.view.QuerySpec r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.ChildEventRegistration r0 = new com.google.firebase.database.core.ChildEventRegistration
            com.google.firebase.database.core.Repo r1 = r3.repo
            com.google.firebase.database.ChildEventListener r2 = r3.eventListener
            r0.<init>(r1, r2, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ChildEventRegistration.clone(com.google.firebase.database.core.view.QuerySpec):com.google.firebase.database.core.EventRegistration");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.EventRegistration
    public boolean isSameListener(com.google.firebase.database.core.EventRegistration r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2 instanceof com.google.firebase.database.core.ChildEventRegistration
            if (r0 == 0) goto L17
            com.google.firebase.database.core.ChildEventRegistration r2 = (com.google.firebase.database.core.ChildEventRegistration) r2
            com.google.firebase.database.ChildEventListener r2 = r2.eventListener
            com.google.firebase.database.ChildEventListener r0 = r1.eventListener
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L17
            r2 = 1
            goto L18
        L17:
            r2 = 0
        L18:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ChildEventRegistration.isSameListener(com.google.firebase.database.core.EventRegistration):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.EventRegistration
    public com.google.firebase.database.core.view.QuerySpec getQuerySpec() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.view.QuerySpec r0 = r1.spec
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ChildEventRegistration.getQuerySpec():com.google.firebase.database.core.view.QuerySpec");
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
            java.lang.String r0 = "ChildEventRegistration"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ChildEventRegistration.toString():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.EventRegistration
    com.google.firebase.database.core.Repo getRepo() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.Repo r0 = r1.repo
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ChildEventRegistration.getRepo():com.google.firebase.database.core.Repo");
    }
}
