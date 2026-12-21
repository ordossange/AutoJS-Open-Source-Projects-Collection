package ucu082.mj6HR6;

import android.content.BroadcastReceiver;
import android.os.Bundle;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class nrIo57 {
    private static String devEventsPermission;
    private static HashMap<String, cpVxl6> eventListeners;
    private static Map<String, List<BroadcastReceiver>> registeredNamesToReceivers;
    private static Map<BroadcastReceiver, List<String>> registeredReceiversToNames;
    private static BroadcastReceiver s_eventsReceiver;

    public interface cpVxl6 {
        void OnEventReceived(Bundle bundle);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: -$$iiRPU3$dQuUt2, reason: not valid java name */
    static /* bridge */ /* synthetic */ java.util.HashMap m1724$$iiRPU3$dQuUt2() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap<java.lang.String, ucu082.mj6HR6.nrIo57$cpVxl6> r0 = ucu082.mj6HR6.nrIo57.eventListeners
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.m1724$$iiRPU3$dQuUt2():java.util.HashMap");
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
            r0 = 0
            ucu082.mj6HR6.nrIo57.s_eventsReceiver = r0
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            ucu082.mj6HR6.nrIo57.eventListeners = r1
            java.util.concurrent.ConcurrentHashMap r1 = new java.util.concurrent.ConcurrentHashMap
            r1.<init>()
            ucu082.mj6HR6.nrIo57.registeredReceiversToNames = r1
            java.util.concurrent.ConcurrentHashMap r1 = new java.util.concurrent.ConcurrentHashMap
            r1.<init>()
            ucu082.mj6HR6.nrIo57.registeredNamesToReceivers = r1
            ucu082.mj6HR6.nrIo57.devEventsPermission = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public nrIo57() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void aAlSu3(java.lang.String r1, ucu082.mj6HR6.nrIo57.cpVxl6 r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            kRT785(r1, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.aAlSu3(java.lang.String, ucu082.mj6HR6.nrIo57$cpVxl6):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void de18h5(android.content.BroadcastReceiver r1, java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            nDNsP8(r2)
            zRKO93(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.de18h5(android.content.BroadcastReceiver, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void eos4x8(java.lang.String r5, android.content.Context r6, android.content.BroadcastReceiver r7, android.content.IntentFilter r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch: java.lang.Exception -> L39
            java.lang.String r0 = "getInstance"
            r1 = 1
            java.lang.Class[] r2 = new java.lang.Class[r1]     // Catch: java.lang.Exception -> L39
            java.lang.Class<android.content.Context> r3 = android.content.Context.class
            r4 = 0
            r2[r4] = r3     // Catch: java.lang.Exception -> L39
            java.lang.reflect.Method r0 = r5.getMethod(r0, r2)     // Catch: java.lang.Exception -> L39
            java.lang.Object[] r6 = new java.lang.Object[]{r6}     // Catch: java.lang.Exception -> L39
            r2 = 0
            java.lang.Object r6 = r0.invoke(r2, r6)     // Catch: java.lang.Exception -> L39
            java.lang.String r0 = "registerReceiver"
            r2 = 2
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch: java.lang.Exception -> L39
            java.lang.Class<android.content.BroadcastReceiver> r3 = android.content.BroadcastReceiver.class
            r2[r4] = r3     // Catch: java.lang.Exception -> L39
            java.lang.Class<android.content.IntentFilter> r3 = android.content.IntentFilter.class
            r2[r1] = r3     // Catch: java.lang.Exception -> L39
            java.lang.reflect.Method r5 = r5.getMethod(r0, r2)     // Catch: java.lang.Exception -> L39
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r8}     // Catch: java.lang.Exception -> L39
            r5.invoke(r6, r7)     // Catch: java.lang.Exception -> L39
            goto L3a
        L39:
            r5 = move-exception
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.eos4x8(java.lang.String, android.content.Context, android.content.BroadcastReceiver, android.content.IntentFilter):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void kRT785(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            kRT785(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.kRT785(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void kRT785(java.lang.String r1, ucu082.mj6HR6.nrIo57.cpVxl6 r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            kRT785(r1, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.kRT785(java.lang.String, ucu082.mj6HR6.nrIo57$cpVxl6):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static synchronized void kRT785(java.lang.String r1, ucu082.mj6HR6.nrIo57.cpVxl6 r2, boolean r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<ucu082.mj6HR6.nrIo57> r3 = ucu082.mj6HR6.nrIo57.class
            monitor-enter(r3)
            java.lang.String r1 = ucu082.bbvhp7.ptVfJ6.xl0hF7.qaVDl5(r1)     // Catch: java.lang.Throwable -> L21
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L21
            if (r0 == 0) goto L14
            monitor-exit(r3)
            return
        L14:
            nDNsP8(r1)     // Catch: java.lang.Throwable -> L21
            ucu082.bbvhp7.ptVfJ6.xl0hF7.b3F5L9(r1)     // Catch: java.lang.Throwable -> L21
            java.util.HashMap<java.lang.String, ucu082.mj6HR6.nrIo57$cpVxl6> r0 = ucu082.mj6HR6.nrIo57.eventListeners     // Catch: java.lang.Throwable -> L21
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L21
            monitor-exit(r3)
            return
        L21:
            r1 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L21
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.kRT785(java.lang.String, ucu082.mj6HR6.nrIo57$cpVxl6, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void mBmXw4() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.BroadcastReceiver r0 = ucu082.mj6HR6.nrIo57.s_eventsReceiver
            if (r0 == 0) goto La
            return
        La:
            ucu082.mj6HR6.nrIo57$1 r0 = new ucu082.mj6HR6.nrIo57$1
            r0.<init>()
            ucu082.mj6HR6.nrIo57.s_eventsReceiver = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.mBmXw4():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static android.content.IntentFilter mVFkM3(java.lang.Object r11, android.content.BroadcastReceiver r12, android.content.IntentFilter r13, android.os.Handler r14, int r15) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.IntentFilter r0 = new android.content.IntentFilter
            r0.<init>()
            int r1 = r13.countActions()
            java.lang.String[] r1 = new java.lang.String[r1]
            r2 = 0
            r3 = r2
        L12:
            int r4 = r13.countActions()
            if (r3 >= r4) goto L21
            java.lang.String r4 = r13.getAction(r3)
            r1[r3] = r4
            int r3 = r3 + 1
            goto L12
        L21:
            boolean[] r3 = ucu082.bbvhp7.ptVfJ6.xl0hF7.l0QNz6(r1)
        L26:
            int r4 = r3.length
            if (r2 >= r4) goto L57
            boolean r4 = r3[r2]
            if (r4 == 0) goto L45
            if (r15 != 0) goto L3a
            r4 = r1[r2]
            yO6SX9(r11, r12, r13, r14, r4)
            r5 = r11
            r6 = r12
            r7 = r13
            r8 = r14
            r10 = r15
            goto L4f
        L3a:
            r9 = r1[r2]
            r5 = r11
            r6 = r12
            r7 = r13
            r8 = r14
            r10 = r15
            yO6SX9(r5, r6, r7, r8, r9, r10)
            goto L4f
        L45:
            r5 = r11
            r6 = r12
            r7 = r13
            r8 = r14
            r10 = r15
            r11 = r1[r2]
            r0.addAction(r11)
        L4f:
            int r2 = r2 + 1
            r11 = r5
            r12 = r6
            r13 = r7
            r14 = r8
            r15 = r10
            goto L26
        L57:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.mVFkM3(java.lang.Object, android.content.BroadcastReceiver, android.content.IntentFilter, android.os.Handler, int):android.content.IntentFilter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void nDNsP8(java.lang.String r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            mBmXw4()
            android.content.Context r0 = ucu082.bbvhp7.ptVfJ6.eFVkT6.get()
            if (r0 != 0) goto Lf
            return
        Lf:
            java.util.HashMap<java.lang.String, ucu082.mj6HR6.nrIo57$cpVxl6> r1 = ucu082.mj6HR6.nrIo57.eventListeners
            boolean r1 = r1.containsKey(r6)
            if (r1 != 0) goto L50
            android.content.IntentFilter r2 = new android.content.IntentFilter
            r2.<init>(r6)
            int r6 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r6 < r1) goto L2e
            android.content.BroadcastReceiver r1 = ucu082.mj6HR6.nrIo57.s_eventsReceiver
            java.lang.String r3 = yMWae8()
            r4 = 0
            r5 = 4
            r0.registerReceiver(r1, r2, r3, r4, r5)
            goto L38
        L2e:
            android.content.BroadcastReceiver r6 = ucu082.mj6HR6.nrIo57.s_eventsReceiver
            java.lang.String r1 = yMWae8()
            r3 = 0
            r0.registerReceiver(r6, r2, r1, r3)
        L38:
            android.content.BroadcastReceiver r6 = ucu082.mj6HR6.nrIo57.s_eventsReceiver
            java.lang.String r1 = "Dn9m"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            eos4x8(r1, r0, r6, r2)
            android.content.BroadcastReceiver r6 = ucu082.mj6HR6.nrIo57.s_eventsReceiver
            java.lang.String r1 = "Dn9I"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            eos4x8(r1, r0, r6, r2)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.nDNsP8(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static synchronized void og4On4(android.content.BroadcastReceiver r3, java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<ucu082.mj6HR6.nrIo57> r0 = ucu082.mj6HR6.nrIo57.class
            monitor-enter(r0)
            java.util.Map<java.lang.String, java.util.List<android.content.BroadcastReceiver>> r1 = ucu082.mj6HR6.nrIo57.registeredNamesToReceivers     // Catch: java.lang.Throwable -> L27
            boolean r1 = r1.containsKey(r4)     // Catch: java.lang.Throwable -> L27
            if (r1 != 0) goto L1a
            java.util.LinkedList r1 = new java.util.LinkedList     // Catch: java.lang.Throwable -> L27
            r1.<init>()     // Catch: java.lang.Throwable -> L27
            java.util.Map<java.lang.String, java.util.List<android.content.BroadcastReceiver>> r2 = ucu082.mj6HR6.nrIo57.registeredNamesToReceivers     // Catch: java.lang.Throwable -> L27
            r2.put(r4, r1)     // Catch: java.lang.Throwable -> L27
        L1a:
            java.util.Map<java.lang.String, java.util.List<android.content.BroadcastReceiver>> r1 = ucu082.mj6HR6.nrIo57.registeredNamesToReceivers     // Catch: java.lang.Throwable -> L27
            java.lang.Object r4 = r1.get(r4)     // Catch: java.lang.Throwable -> L27
            java.util.List r4 = (java.util.List) r4     // Catch: java.lang.Throwable -> L27
            r4.add(r3)     // Catch: java.lang.Throwable -> L27
            monitor-exit(r0)
            return
        L27:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.og4On4(android.content.BroadcastReceiver, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void pfMmd3(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            ucu082.bbvhp7.ptVfJ6.xl0hF7.oD4Dk0(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.pfMmd3(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static synchronized void q6zUM9(java.lang.Object r7, android.content.BroadcastReceiver r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<ucu082.mj6HR6.nrIo57> r0 = ucu082.mj6HR6.nrIo57.class
            monitor-enter(r0)
            r1 = 0
            java.lang.Class r2 = r7.getClass()     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            java.lang.String r3 = "unregisterReceiver"
            r4 = 1
            java.lang.Class[] r5 = new java.lang.Class[r4]     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            java.lang.Class<android.content.BroadcastReceiver> r6 = android.content.BroadcastReceiver.class
            r5[r1] = r6     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            java.lang.reflect.Method r2 = r2.getMethod(r3, r5)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            java.lang.Object[] r3 = new java.lang.Object[]{r8}     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            r2.invoke(r7, r3)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            java.util.Map<android.content.BroadcastReceiver, java.util.List<java.lang.String>> r7 = ucu082.mj6HR6.nrIo57.registeredReceiversToNames     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            java.lang.Object r7 = r7.remove(r8)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            java.util.List r7 = (java.util.List) r7     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            if (r7 == 0) goto L63
            int r2 = r7.size()     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            if (r2 <= 0) goto L63
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
        L35:
            boolean r2 = r7.hasNext()     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            if (r2 == 0) goto L63
            java.lang.Object r2 = r7.next()     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            java.util.Map<java.lang.String, java.util.List<android.content.BroadcastReceiver>> r3 = ucu082.mj6HR6.nrIo57.registeredNamesToReceivers     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            boolean r3 = r3.containsKey(r2)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            if (r3 == 0) goto L62
            java.util.Map<java.lang.String, java.util.List<android.content.BroadcastReceiver>> r3 = ucu082.mj6HR6.nrIo57.registeredNamesToReceivers     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            java.lang.Object r3 = r3.get(r2)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            r3.remove(r8)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            if (r3 >= r4) goto L62
            java.util.Map<java.lang.String, java.util.List<android.content.BroadcastReceiver>> r3 = ucu082.mj6HR6.nrIo57.registeredNamesToReceivers     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            r3.remove(r2)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            pfMmd3(r2)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
        L62:
            goto L35
        L63:
            goto L6a
        L64:
            r7 = move-exception
            goto L6c
        L66:
            r7 = move-exception
            ucu082.bbvhp7.zQOAa7.eA3r66.eq9dz1(r7, r1)     // Catch: java.lang.Throwable -> L64
        L6a:
            monitor-exit(r0)
            return
        L6c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L64
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.q6zUM9(java.lang.Object, android.content.BroadcastReceiver):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final java.lang.String qHVI72() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Dn9e"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.qHVI72():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static android.content.Intent registerReceiver(android.content.BroadcastReceiver r1, android.content.IntentFilter r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r2 != 0) goto L9
            return r0
        L9:
            if (r1 != 0) goto Lc
            return r0
        Lc:
            android.content.Context r0 = ucu082.bbvhp7.ptVfJ6.eFVkT6.get()
            android.content.Intent r1 = registerReceiver(r0, r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.registerReceiver(android.content.BroadcastReceiver, android.content.IntentFilter):android.content.Intent");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static android.content.Intent registerReceiver(java.lang.Object r3, android.content.BroadcastReceiver r4, android.content.IntentFilter r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = 0
            android.content.IntentFilter r5 = mVFkM3(r3, r4, r5, r1, r0)     // Catch: java.lang.Exception -> L19
            int r2 = r5.countActions()     // Catch: java.lang.Exception -> L19
            if (r2 <= 0) goto L18
            android.content.Context r3 = (android.content.Context) r3     // Catch: java.lang.Exception -> L19
            android.content.Intent r3 = r3.registerReceiver(r4, r5)     // Catch: java.lang.Exception -> L19
            return r3
        L18:
            goto L1d
        L19:
            r3 = move-exception
            ucu082.bbvhp7.zQOAa7.eA3r66.eq9dz1(r3, r0)
        L1d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.registerReceiver(java.lang.Object, android.content.BroadcastReceiver, android.content.IntentFilter):android.content.Intent");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static android.content.Intent registerReceiver(java.lang.Object r2, android.content.BroadcastReceiver r3, android.content.IntentFilter r4, int r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            android.content.IntentFilter r4 = mVFkM3(r2, r3, r4, r0, r5)     // Catch: java.lang.Exception -> L19
            int r1 = r4.countActions()     // Catch: java.lang.Exception -> L19
            if (r1 <= 0) goto L18
            android.content.Context r2 = (android.content.Context) r2     // Catch: java.lang.Exception -> L19
            android.content.Intent r2 = r2.registerReceiver(r3, r4, r5)     // Catch: java.lang.Exception -> L19
            return r2
        L18:
            goto L1e
        L19:
            r2 = move-exception
            r3 = 0
            ucu082.bbvhp7.zQOAa7.eA3r66.eq9dz1(r2, r3)
        L1e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.registerReceiver(java.lang.Object, android.content.BroadcastReceiver, android.content.IntentFilter, int):android.content.Intent");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static android.content.Intent registerReceiver(java.lang.Object r2, android.content.BroadcastReceiver r3, android.content.IntentFilter r4, java.lang.String r5, android.os.Handler r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            android.content.IntentFilter r4 = mVFkM3(r2, r3, r4, r6, r0)     // Catch: java.lang.Exception -> L18
            int r1 = r4.countActions()     // Catch: java.lang.Exception -> L18
            if (r1 <= 0) goto L17
            android.content.Context r2 = (android.content.Context) r2     // Catch: java.lang.Exception -> L18
            android.content.Intent r2 = r2.registerReceiver(r3, r4, r5, r6)     // Catch: java.lang.Exception -> L18
            return r2
        L17:
            goto L1c
        L18:
            r2 = move-exception
            ucu082.bbvhp7.zQOAa7.eA3r66.eq9dz1(r2, r0)
        L1c:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.registerReceiver(java.lang.Object, android.content.BroadcastReceiver, android.content.IntentFilter, java.lang.String, android.os.Handler):android.content.Intent");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static android.content.Intent registerReceiver(java.lang.Object r1, android.content.BroadcastReceiver r2, android.content.IntentFilter r3, java.lang.String r4, android.os.Handler r5, int r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.IntentFilter r3 = mVFkM3(r1, r2, r3, r5, r6)     // Catch: java.lang.Exception -> L18
            int r0 = r3.countActions()     // Catch: java.lang.Exception -> L18
            if (r0 <= 0) goto L17
            android.content.Context r1 = (android.content.Context) r1     // Catch: java.lang.Exception -> L18
            android.content.Intent r1 = r1.registerReceiver(r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L18
            return r1
        L17:
            goto L1e
        L18:
            r0 = move-exception
            r1 = r0
            r2 = 0
            ucu082.bbvhp7.zQOAa7.eA3r66.eq9dz1(r1, r2)
        L1e:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.registerReceiver(java.lang.Object, android.content.BroadcastReceiver, android.content.IntentFilter, java.lang.String, android.os.Handler, int):android.content.Intent");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void ssbd99(java.lang.Object r7, android.content.BroadcastReceiver r8, android.content.IntentFilter r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Dn90"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r1 = 2
            r2 = 1
            r3 = 0
            java.lang.Class r4 = r7.getClass()     // Catch: java.lang.Exception -> L24 java.lang.NoSuchMethodException -> L29
            java.lang.Class[] r5 = new java.lang.Class[r1]     // Catch: java.lang.Exception -> L24 java.lang.NoSuchMethodException -> L29
            java.lang.Class<android.content.BroadcastReceiver> r6 = android.content.BroadcastReceiver.class
            r5[r3] = r6     // Catch: java.lang.Exception -> L24 java.lang.NoSuchMethodException -> L29
            java.lang.Class<android.content.IntentFilter> r6 = android.content.IntentFilter.class
            r5[r2] = r6     // Catch: java.lang.Exception -> L24 java.lang.NoSuchMethodException -> L29
            java.lang.reflect.Method r4 = r4.getMethod(r0, r5)     // Catch: java.lang.Exception -> L24 java.lang.NoSuchMethodException -> L29
            z023Z9(r7, r4, r8, r9)     // Catch: java.lang.Exception -> L24 java.lang.NoSuchMethodException -> L29
            goto L47
        L24:
            r7 = move-exception
            ucu082.bbvhp7.zQOAa7.eA3r66.eq9dz1(r7, r3)
            goto L48
        L29:
            r4 = move-exception
            java.lang.Class r4 = r7.getClass()     // Catch: java.lang.Exception -> L43
            java.lang.Class[] r1 = new java.lang.Class[r1]     // Catch: java.lang.Exception -> L43
            java.lang.Class<android.content.BroadcastReceiver> r5 = android.content.BroadcastReceiver.class
            r1[r3] = r5     // Catch: java.lang.Exception -> L43
            java.lang.Class<android.content.IntentFilter> r5 = android.content.IntentFilter.class
            r1[r2] = r5     // Catch: java.lang.Exception -> L43
            java.lang.reflect.Method r0 = r4.getDeclaredMethod(r0, r1)     // Catch: java.lang.Exception -> L43
            r0.setAccessible(r2)     // Catch: java.lang.Exception -> L43
            z023Z9(r7, r0, r8, r9)     // Catch: java.lang.Exception -> L43
            goto L47
        L43:
            r7 = move-exception
            ucu082.bbvhp7.zQOAa7.eA3r66.eq9dz1(r7, r3)
        L47:
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.ssbd99(java.lang.Object, android.content.BroadcastReceiver, android.content.IntentFilter):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean u2Kt29(android.content.BroadcastReceiver r1, android.content.IntentFilter r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1 = 0
            if (r2 == 0) goto L17
            boolean r0 = wVDwN4(r2)
            if (r0 == 0) goto L17
            java.lang.String r1 = r2.getAction(r1)
            boolean r1 = ucu082.bbvhp7.ptVfJ6.xl0hF7.ocmGX4(r1)
            return r1
        L17:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.u2Kt29(android.content.BroadcastReceiver, android.content.IntentFilter):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void unregisterReceiver(java.lang.Object r1, android.content.BroadcastReceiver r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            q6zUM9(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.unregisterReceiver(java.lang.Object, android.content.BroadcastReceiver):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void wBSUs2(android.content.BroadcastReceiver r2, android.content.IntentFilter r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            int r1 = r3.countActions()
            if (r0 >= r1) goto L19
            java.lang.String r1 = r3.getAction(r0)
            nDNsP8(r1)
            zRKO93(r2, r1)
            int r0 = r0 + 1
            goto L6
        L19:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.wBSUs2(android.content.BroadcastReceiver, android.content.IntentFilter):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean wVDwN4(android.content.IntentFilter r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.countActions()
            if (r1 <= 0) goto Ld
            r1 = 1
            goto Le
        Ld:
            r1 = 0
        Le:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.wVDwN4(android.content.IntentFilter):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String yMWae8() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = ucu082.mj6HR6.nrIo57.devEventsPermission
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L34
            java.lang.String r0 = ucu082.bbvhp7.ptVfJ6.xl0hF7.ddOFZ1()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = "Dn97"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "Dn98"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = ucu082.bbvhp7.zQOAa7.o30I09.getString(r1, r0)
            ucu082.mj6HR6.nrIo57.devEventsPermission = r0
        L34:
            java.lang.String r0 = ucu082.mj6HR6.nrIo57.devEventsPermission
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.yMWae8():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static android.content.Intent yO6SX9(java.lang.Object r6, android.content.BroadcastReceiver r7, android.content.IntentFilter r8, android.os.Handler r9, java.lang.String r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            android.content.Intent r6 = yO6SX9(r0, r1, r2, r3, r4, r5)     // Catch: java.lang.Exception -> L11
            return r6
        L11:
            r0 = move-exception
            r6 = r0
            r7 = 0
            ucu082.bbvhp7.zQOAa7.eA3r66.eq9dz1(r6, r7)
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.yO6SX9(java.lang.Object, android.content.BroadcastReceiver, android.content.IntentFilter, android.os.Handler, java.lang.String):android.content.Intent");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static android.content.Intent yO6SX9(java.lang.Object r7, android.content.BroadcastReceiver r8, android.content.IntentFilter r9, android.os.Handler r10, java.lang.String r11, int r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r12 = 0
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L22
            r1 = 33
            if (r0 < r1) goto Lf
            r0 = 4
            r6 = r0
            goto L10
        Lf:
            r6 = r12
        L10:
            java.lang.String r4 = yMWae8()     // Catch: java.lang.Exception -> L22
            r1 = r7
            android.content.Context r1 = (android.content.Context) r1     // Catch: java.lang.Exception -> L22
            r2 = r8
            r3 = r9
            r5 = r10
            android.content.Intent r7 = r1.registerReceiver(r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L22
            de18h5(r2, r11)     // Catch: java.lang.Exception -> L22
            return r7
        L22:
            r0 = move-exception
            r7 = r0
            ucu082.bbvhp7.zQOAa7.eA3r66.eq9dz1(r7, r12)
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.yO6SX9(java.lang.Object, android.content.BroadcastReceiver, android.content.IntentFilter, android.os.Handler, java.lang.String, int):android.content.Intent");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void z023Z9(java.lang.Object r1, java.lang.reflect.Method r2, android.content.BroadcastReceiver r3, android.content.IntentFilter r4) throws java.lang.Exception {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object[] r0 = new java.lang.Object[]{r3, r4}
            r2.invoke(r1, r0)
            wBSUs2(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.z023Z9(java.lang.Object, java.lang.reflect.Method, android.content.BroadcastReceiver, android.content.IntentFilter):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static synchronized void zRKO93(android.content.BroadcastReceiver r3, java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<ucu082.mj6HR6.nrIo57> r0 = ucu082.mj6HR6.nrIo57.class
            monitor-enter(r0)
            ucu082.bbvhp7.ptVfJ6.xl0hF7.b3F5L9(r4)     // Catch: java.lang.Throwable -> L2d
            java.util.Map<android.content.BroadcastReceiver, java.util.List<java.lang.String>> r1 = ucu082.mj6HR6.nrIo57.registeredReceiversToNames     // Catch: java.lang.Throwable -> L2d
            boolean r1 = r1.containsKey(r3)     // Catch: java.lang.Throwable -> L2d
            if (r1 != 0) goto L1d
            java.util.LinkedList r1 = new java.util.LinkedList     // Catch: java.lang.Throwable -> L2d
            r1.<init>()     // Catch: java.lang.Throwable -> L2d
            java.util.Map<android.content.BroadcastReceiver, java.util.List<java.lang.String>> r2 = ucu082.mj6HR6.nrIo57.registeredReceiversToNames     // Catch: java.lang.Throwable -> L2d
            r2.put(r3, r1)     // Catch: java.lang.Throwable -> L2d
        L1d:
            java.util.Map<android.content.BroadcastReceiver, java.util.List<java.lang.String>> r1 = ucu082.mj6HR6.nrIo57.registeredReceiversToNames     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r1 = r1.get(r3)     // Catch: java.lang.Throwable -> L2d
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L2d
            r1.add(r4)     // Catch: java.lang.Throwable -> L2d
            og4On4(r3, r4)     // Catch: java.lang.Throwable -> L2d
            monitor-exit(r0)
            return
        L2d:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2d
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.mj6HR6.nrIo57.zRKO93(android.content.BroadcastReceiver, java.lang.String):void");
    }
}
