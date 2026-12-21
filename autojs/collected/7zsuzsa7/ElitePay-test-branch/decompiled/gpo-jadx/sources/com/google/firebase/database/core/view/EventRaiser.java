package com.google.firebase.database.core.view;

import com.google.firebase.database.core.EventTarget;
import com.google.firebase.database.logging.LogWrapper;

/* JADX INFO: loaded from: classes.dex */
public class EventRaiser {
    private final EventTarget eventTarget;
    private final LogWrapper logger;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.database.logging.LogWrapper access$000(com.google.firebase.database.core.view.EventRaiser r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.logging.LogWrapper r1 = r1.logger
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.EventRaiser.access$000(com.google.firebase.database.core.view.EventRaiser):com.google.firebase.database.logging.LogWrapper");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public EventRaiser(com.google.firebase.database.core.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            com.google.firebase.database.core.EventTarget r0 = r2.getEventTarget()
            r1.eventTarget = r0
            java.lang.String r0 = "EventRaiser"
            com.google.firebase.database.logging.LogWrapper r2 = r2.getLogger(r0)
            r1.logger = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.EventRaiser.<init>(com.google.firebase.database.core.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void raiseEvents(java.util.List<? extends com.google.firebase.database.core.view.Event> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.logging.LogWrapper r0 = r3.logger
            boolean r0 = r0.logsDebug()
            if (r0 == 0) goto L2e
            com.google.firebase.database.logging.LogWrapper r0 = r3.logger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Raising "
            r1.<init>(r2)
            int r2 = r4.size()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = " event(s)"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r0.debug(r1, r2)
        L2e:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r4)
            com.google.firebase.database.core.EventTarget r4 = r3.eventTarget
            com.google.firebase.database.core.view.EventRaiser$1 r1 = new com.google.firebase.database.core.view.EventRaiser$1
            r1.<init>(r3, r0)
            r4.postEvent(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.view.EventRaiser.raiseEvents(java.util.List):void");
    }
}
