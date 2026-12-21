package ucu082.gfVIM4;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/* JADX INFO: loaded from: classes3.dex */
public class ayVf83 {
    private static Sensor accelerometer;
    public static boolean deviceFaceDown;
    private static final Object deviceFaceDownLock;
    public static boolean isRegistered;
    private static final Object isRegisteredLock;
    private static SensorEventListener listener;
    private static SensorManager sensorManager;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: -$$iiRPU3$aGevZ5, reason: not valid java name */
    static /* bridge */ /* synthetic */ android.hardware.SensorEventListener m1715$$iiRPU3$aGevZ5() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.SensorEventListener r0 = ucu082.gfVIM4.ayVf83.listener
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ayVf83.m1715$$iiRPU3$aGevZ5():android.hardware.SensorEventListener");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: -$$iiRPU3$cE0RB6, reason: not valid java name */
    static /* bridge */ /* synthetic */ java.lang.Object m1716$$iiRPU3$cE0RB6() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = ucu082.gfVIM4.ayVf83.deviceFaceDownLock
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ayVf83.m1716$$iiRPU3$cE0RB6():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: -$$iiRPU3$ifQYc5, reason: not valid java name */
    static /* bridge */ /* synthetic */ java.lang.Object m1717$$iiRPU3$ifQYc5() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = ucu082.gfVIM4.ayVf83.isRegisteredLock
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ayVf83.m1717$$iiRPU3$ifQYc5():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: -$$iiRPU3$j1ecz7, reason: not valid java name */
    static /* bridge */ /* synthetic */ android.hardware.SensorManager m1718$$iiRPU3$j1ecz7() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.SensorManager r0 = ucu082.gfVIM4.ayVf83.sensorManager
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ayVf83.m1718$$iiRPU3$j1ecz7():android.hardware.SensorManager");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: -$$iiRPU3$msMfd2, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m1719$$iiRPU3$msMfd2(android.hardware.SensorEventListener r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            ucu082.gfVIM4.ayVf83.listener = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ayVf83.m1719$$iiRPU3$msMfd2(android.hardware.SensorEventListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: -$$iiRPU3$qXJzv2, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m1720$$iiRPU3$qXJzv2(android.hardware.SensorManager r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            ucu082.gfVIM4.ayVf83.sensorManager = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ayVf83.m1720$$iiRPU3$qXJzv2(android.hardware.SensorManager):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: -$$iiRPU3$qvWmN9, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m1721$$iiRPU3$qvWmN9(android.hardware.Sensor r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            ucu082.gfVIM4.ayVf83.accelerometer = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ayVf83.m1721$$iiRPU3$qvWmN9(android.hardware.Sensor):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: -$$iiRPU3$tm5Yw4, reason: not valid java name */
    static /* bridge */ /* synthetic */ android.hardware.Sensor m1722$$iiRPU3$tm5Yw4() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.Sensor r0 = ucu082.gfVIM4.ayVf83.accelerometer
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ayVf83.m1722$$iiRPU3$tm5Yw4():android.hardware.Sensor");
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
            ucu082.gfVIM4.ayVf83.deviceFaceDown = r0
            ucu082.gfVIM4.ayVf83.isRegistered = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            ucu082.gfVIM4.ayVf83.deviceFaceDownLock = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            ucu082.gfVIM4.ayVf83.isRegisteredLock = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ayVf83.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ayVf83() {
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
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ayVf83.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean ikQyd0() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = ucu082.gfVIM4.ayVf83.isRegisteredLock
            monitor-enter(r0)
            boolean r1 = ucu082.gfVIM4.ayVf83.isRegistered     // Catch: java.lang.Throwable -> L1a
            if (r1 != 0) goto Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            r0 = 0
            return r0
        Lf:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r1 = ucu082.gfVIM4.ayVf83.deviceFaceDownLock
            monitor-enter(r1)
            boolean r0 = ucu082.gfVIM4.ayVf83.deviceFaceDown     // Catch: java.lang.Throwable -> L17
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L17
            return r0
        L17:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L17
            throw r0
        L1a:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ayVf83.ikQyd0():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void register(android.content.Context r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            ucu082.gfVIM4.ayVf83$1 r0 = new ucu082.gfVIM4.ayVf83$1
            r0.<init>()
            r1 = 1
            android.content.Context[] r1 = new android.content.Context[r1]
            r2 = 0
            r1[r2] = r3
            r0.execute(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.gfVIM4.ayVf83.register(android.content.Context):void");
    }
}
