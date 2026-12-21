package com.google.firebase.database.core;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ZombieEventManager implements EventRegistrationZombieListener {
    private static ZombieEventManager defaultInstance;
    final HashMap<EventRegistration, List<EventRegistration>> globalEventRegistrations;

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
            com.google.firebase.database.core.ZombieEventManager r0 = new com.google.firebase.database.core.ZombieEventManager
            r0.<init>()
            com.google.firebase.database.core.ZombieEventManager.defaultInstance = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ZombieEventManager.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private ZombieEventManager() {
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
            r1.globalEventRegistrations = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ZombieEventManager.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.database.core.ZombieEventManager getInstance() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.core.ZombieEventManager r0 = com.google.firebase.database.core.ZombieEventManager.defaultInstance
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ZombieEventManager.getInstance():com.google.firebase.database.core.ZombieEventManager");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void recordEventRegistration(com.google.firebase.database.core.EventRegistration r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap<com.google.firebase.database.core.EventRegistration, java.util.List<com.google.firebase.database.core.EventRegistration>> r0 = r4.globalEventRegistrations
            monitor-enter(r0)
            java.util.HashMap<com.google.firebase.database.core.EventRegistration, java.util.List<com.google.firebase.database.core.EventRegistration>> r1 = r4.globalEventRegistrations     // Catch: java.lang.Throwable -> L59
            java.lang.Object r1 = r1.get(r5)     // Catch: java.lang.Throwable -> L59
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L59
            if (r1 != 0) goto L1c
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L59
            r1.<init>()     // Catch: java.lang.Throwable -> L59
            java.util.HashMap<com.google.firebase.database.core.EventRegistration, java.util.List<com.google.firebase.database.core.EventRegistration>> r2 = r4.globalEventRegistrations     // Catch: java.lang.Throwable -> L59
            r2.put(r5, r1)     // Catch: java.lang.Throwable -> L59
        L1c:
            r1.add(r5)     // Catch: java.lang.Throwable -> L59
            com.google.firebase.database.core.view.QuerySpec r1 = r5.getQuerySpec()     // Catch: java.lang.Throwable -> L59
            boolean r1 = r1.isDefault()     // Catch: java.lang.Throwable -> L59
            if (r1 != 0) goto L50
            com.google.firebase.database.core.view.QuerySpec r1 = r5.getQuerySpec()     // Catch: java.lang.Throwable -> L59
            com.google.firebase.database.core.Path r1 = r1.getPath()     // Catch: java.lang.Throwable -> L59
            com.google.firebase.database.core.view.QuerySpec r1 = com.google.firebase.database.core.view.QuerySpec.defaultQueryAtPath(r1)     // Catch: java.lang.Throwable -> L59
            com.google.firebase.database.core.EventRegistration r1 = r5.clone(r1)     // Catch: java.lang.Throwable -> L59
            java.util.HashMap<com.google.firebase.database.core.EventRegistration, java.util.List<com.google.firebase.database.core.EventRegistration>> r2 = r4.globalEventRegistrations     // Catch: java.lang.Throwable -> L59
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Throwable -> L59
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L59
            if (r2 != 0) goto L4d
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L59
            r2.<init>()     // Catch: java.lang.Throwable -> L59
            java.util.HashMap<com.google.firebase.database.core.EventRegistration, java.util.List<com.google.firebase.database.core.EventRegistration>> r3 = r4.globalEventRegistrations     // Catch: java.lang.Throwable -> L59
            r3.put(r1, r2)     // Catch: java.lang.Throwable -> L59
        L4d:
            r2.add(r5)     // Catch: java.lang.Throwable -> L59
        L50:
            r1 = 1
            r5.setIsUserInitiated(r1)     // Catch: java.lang.Throwable -> L59
            r5.setOnZombied(r4)     // Catch: java.lang.Throwable -> L59
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L59
            return
        L59:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L59
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ZombieEventManager.recordEventRegistration(com.google.firebase.database.core.EventRegistration):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void unRecordEventRegistration(com.google.firebase.database.core.EventRegistration r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap<com.google.firebase.database.core.EventRegistration, java.util.List<com.google.firebase.database.core.EventRegistration>> r0 = r6.globalEventRegistrations
            monitor-enter(r0)
            java.util.HashMap<com.google.firebase.database.core.EventRegistration, java.util.List<com.google.firebase.database.core.EventRegistration>> r1 = r6.globalEventRegistrations     // Catch: java.lang.Throwable -> L86
            java.lang.Object r1 = r1.get(r7)     // Catch: java.lang.Throwable -> L86
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L86
            r2 = 1
            r3 = 0
            r4 = r3
            if (r1 == 0) goto L35
        L15:
            int r5 = r1.size()     // Catch: java.lang.Throwable -> L86
            if (r4 >= r5) goto L29
            java.lang.Object r5 = r1.get(r4)     // Catch: java.lang.Throwable -> L86
            if (r5 != r7) goto L26
            r1.remove(r4)     // Catch: java.lang.Throwable -> L86
            r4 = r2
            goto L2a
        L26:
            int r4 = r4 + 1
            goto L15
        L29:
            r4 = r3
        L2a:
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L86
            if (r1 == 0) goto L35
            java.util.HashMap<com.google.firebase.database.core.EventRegistration, java.util.List<com.google.firebase.database.core.EventRegistration>> r1 = r6.globalEventRegistrations     // Catch: java.lang.Throwable -> L86
            r1.remove(r7)     // Catch: java.lang.Throwable -> L86
        L35:
            if (r4 != 0) goto L3f
            boolean r1 = r7.isUserInitiated()     // Catch: java.lang.Throwable -> L86
            if (r1 != 0) goto L3e
            goto L3f
        L3e:
            r2 = r3
        L3f:
            com.google.firebase.database.core.utilities.Utilities.hardAssert(r2)     // Catch: java.lang.Throwable -> L86
            com.google.firebase.database.core.view.QuerySpec r1 = r7.getQuerySpec()     // Catch: java.lang.Throwable -> L86
            boolean r1 = r1.isDefault()     // Catch: java.lang.Throwable -> L86
            if (r1 != 0) goto L84
            com.google.firebase.database.core.view.QuerySpec r1 = r7.getQuerySpec()     // Catch: java.lang.Throwable -> L86
            com.google.firebase.database.core.Path r1 = r1.getPath()     // Catch: java.lang.Throwable -> L86
            com.google.firebase.database.core.view.QuerySpec r1 = com.google.firebase.database.core.view.QuerySpec.defaultQueryAtPath(r1)     // Catch: java.lang.Throwable -> L86
            com.google.firebase.database.core.EventRegistration r1 = r7.clone(r1)     // Catch: java.lang.Throwable -> L86
            java.util.HashMap<com.google.firebase.database.core.EventRegistration, java.util.List<com.google.firebase.database.core.EventRegistration>> r2 = r6.globalEventRegistrations     // Catch: java.lang.Throwable -> L86
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Throwable -> L86
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L86
            if (r2 == 0) goto L84
        L66:
            int r4 = r2.size()     // Catch: java.lang.Throwable -> L86
            if (r3 >= r4) goto L79
            java.lang.Object r4 = r2.get(r3)     // Catch: java.lang.Throwable -> L86
            if (r4 != r7) goto L76
            r2.remove(r3)     // Catch: java.lang.Throwable -> L86
            goto L79
        L76:
            int r3 = r3 + 1
            goto L66
        L79:
            boolean r7 = r2.isEmpty()     // Catch: java.lang.Throwable -> L86
            if (r7 == 0) goto L84
            java.util.HashMap<com.google.firebase.database.core.EventRegistration, java.util.List<com.google.firebase.database.core.EventRegistration>> r7 = r6.globalEventRegistrations     // Catch: java.lang.Throwable -> L86
            r7.remove(r1)     // Catch: java.lang.Throwable -> L86
        L84:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L86
            return
        L86:
            r7 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L86
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ZombieEventManager.unRecordEventRegistration(com.google.firebase.database.core.EventRegistration):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void zombifyForRemove(com.google.firebase.database.core.EventRegistration r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap<com.google.firebase.database.core.EventRegistration, java.util.List<com.google.firebase.database.core.EventRegistration>> r0 = r5.globalEventRegistrations
            monitor-enter(r0)
            java.util.HashMap<com.google.firebase.database.core.EventRegistration, java.util.List<com.google.firebase.database.core.EventRegistration>> r1 = r5.globalEventRegistrations     // Catch: java.lang.Throwable -> L58
            java.lang.Object r1 = r1.get(r6)     // Catch: java.lang.Throwable -> L58
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L58
            if (r1 == 0) goto L56
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Throwable -> L58
            if (r2 != 0) goto L56
            com.google.firebase.database.core.view.QuerySpec r6 = r6.getQuerySpec()     // Catch: java.lang.Throwable -> L58
            boolean r6 = r6.isDefault()     // Catch: java.lang.Throwable -> L58
            if (r6 == 0) goto L4c
            java.util.HashSet r6 = new java.util.HashSet     // Catch: java.lang.Throwable -> L58
            r6.<init>()     // Catch: java.lang.Throwable -> L58
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L58
            int r2 = r2 + (-1)
        L2d:
            if (r2 < 0) goto L56
            java.lang.Object r3 = r1.get(r2)     // Catch: java.lang.Throwable -> L58
            com.google.firebase.database.core.EventRegistration r3 = (com.google.firebase.database.core.EventRegistration) r3     // Catch: java.lang.Throwable -> L58
            com.google.firebase.database.core.view.QuerySpec r4 = r3.getQuerySpec()     // Catch: java.lang.Throwable -> L58
            boolean r4 = r6.contains(r4)     // Catch: java.lang.Throwable -> L58
            if (r4 != 0) goto L49
            com.google.firebase.database.core.view.QuerySpec r4 = r3.getQuerySpec()     // Catch: java.lang.Throwable -> L58
            r6.add(r4)     // Catch: java.lang.Throwable -> L58
            r3.zombify()     // Catch: java.lang.Throwable -> L58
        L49:
            int r2 = r2 + (-1)
            goto L2d
        L4c:
            r6 = 0
            java.lang.Object r6 = r1.get(r6)     // Catch: java.lang.Throwable -> L58
            com.google.firebase.database.core.EventRegistration r6 = (com.google.firebase.database.core.EventRegistration) r6     // Catch: java.lang.Throwable -> L58
            r6.zombify()     // Catch: java.lang.Throwable -> L58
        L56:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L58
            return
        L58:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L58
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ZombieEventManager.zombifyForRemove(com.google.firebase.database.core.EventRegistration):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.firebase.database.core.EventRegistrationZombieListener
    public void onZombied(com.google.firebase.database.core.EventRegistration r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.unRecordEventRegistration(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.ZombieEventManager.onZombied(com.google.firebase.database.core.EventRegistration):void");
    }
}
