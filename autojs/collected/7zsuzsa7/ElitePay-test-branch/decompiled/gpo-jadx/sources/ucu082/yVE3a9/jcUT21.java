package ucu082.yVE3a9;

import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes3.dex */
public class jcUT21 {
    private static final int MOTION_EVENTS_HANDLING_INTERVAL = 20;
    private long lastEventHash;
    private final List<mb6mI7> motionEventsCallbackList;
    private final ConcurrentLinkedQueue<xQiAE6> motionEventsQueue;

    private static class jAbjb7 {
        private static final jcUT21 INSTANCE;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: -$$iiRPU3$zUJav9, reason: not valid java name */
        static /* bridge */ /* synthetic */ ucu082.yVE3a9.jcUT21 m1735$$iiRPU3$zUJav9() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                ucu082.yVE3a9.jcUT21 r0 = ucu082.yVE3a9.jcUT21.jAbjb7.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: ucu082.yVE3a9.jcUT21.jAbjb7.m1735$$iiRPU3$zUJav9():ucu082.yVE3a9.jcUT21");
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
                ucu082.yVE3a9.jcUT21 r0 = new ucu082.yVE3a9.jcUT21
                r1 = 0
                r0.<init>(r1)
                ucu082.yVE3a9.jcUT21.jAbjb7.INSTANCE = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ucu082.yVE3a9.jcUT21.jAbjb7.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private jAbjb7() {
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
            throw new UnsupportedOperationException("Method not decompiled: ucu082.yVE3a9.jcUT21.jAbjb7.<init>():void");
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
    public static /* synthetic */ void $r8$iSjlZ1$laUV51(ucu082.yVE3a9.jcUT21 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.iSjlZ1$yuXjv7$0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.yVE3a9.jcUT21.$r8$iSjlZ1$laUV51(ucu082.yVE3a9.jcUT21):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private jcUT21() {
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
            r2.lastEventHash = r0
            java.util.concurrent.ConcurrentLinkedQueue r0 = new java.util.concurrent.ConcurrentLinkedQueue
            r0.<init>()
            r2.motionEventsQueue = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.motionEventsCallbackList = r0
            r2.yuXjv7()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.yVE3a9.jcUT21.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* synthetic */ jcUT21(ucu082.yVE3a9.dtIsY0 r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: ucu082.yVE3a9.jcUT21.<init>(ucu082.yVE3a9.dtIsY0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean dBRgU4(android.view.MotionEvent r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.app.Activity r0 = ucu082.bbvhp7.ptVfJ6.yUUEw2.cGP4d2()
            ucu082.yVE3a9.jcUT21 r1 = getInstance()
            ucu082.yVE3a9.xQiAE6 r2 = new ucu082.yVE3a9.xQiAE6
            r2.<init>(r3, r0)
            r1.handleMotionEvent(r2)
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.yVE3a9.jcUT21.dBRgU4(android.view.MotionEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static ucu082.yVE3a9.jcUT21 getInstance() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            ucu082.yVE3a9.jcUT21 r0 = ucu082.yVE3a9.jcUT21.jAbjb7.m1735$$iiRPU3$zUJav9()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.yVE3a9.jcUT21.getInstance():ucu082.yVE3a9.jcUT21");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private /* synthetic */ void iSjlZ1$yuXjv7$0() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
        L6:
            java.util.concurrent.ConcurrentLinkedQueue<ucu082.yVE3a9.xQiAE6> r0 = r4.motionEventsQueue
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1b
            r0 = 20
            java.lang.Thread.sleep(r0)     // Catch: java.lang.InterruptedException -> L14
            goto L1b
        L14:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L1b:
            java.util.concurrent.ConcurrentLinkedQueue<ucu082.yVE3a9.xQiAE6> r0 = r4.motionEventsQueue
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L6
            java.util.concurrent.ConcurrentLinkedQueue<ucu082.yVE3a9.xQiAE6> r0 = r4.motionEventsQueue
            java.lang.Object r0 = r0.poll()
            ucu082.yVE3a9.xQiAE6 r0 = (ucu082.yVE3a9.xQiAE6) r0
            if (r0 != 0) goto L2e
            goto L1b
        L2e:
            java.util.List<ucu082.yVE3a9.mb6mI7> r1 = r4.motionEventsCallbackList
            monitor-enter(r1)
            java.util.List<ucu082.yVE3a9.mb6mI7> r2 = r4.motionEventsCallbackList     // Catch: java.lang.Throwable -> L50
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L50
        L37:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L50
            if (r3 == 0) goto L49
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L50
            ucu082.yVE3a9.mb6mI7 r3 = (ucu082.yVE3a9.mb6mI7) r3     // Catch: java.lang.Throwable -> L50
            r3.handleMotionEvent(r0)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L50
            goto L48
        L47:
            r3 = move-exception
        L48:
            goto L37
        L49:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L50
            if (r0 == 0) goto L4f
            r0.recycleMotionEvent()
        L4f:
            goto L1b
        L50:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L50
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.yVE3a9.jcUT21.iSjlZ1$yuXjv7$0():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static long jZytB1(ucu082.yVE3a9.xQiAE6 r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.MotionEvent r9 = r9.getMotionEvent()
            int r0 = r9.getActionIndex()
            int r0 = r9.getPointerId(r0)
            long r1 = r9.getDownTime()
            long r3 = r9.getEventTime()
            int r9 = r9.getAction()
            long r5 = (long) r0
            r7 = 31
            long r5 = r5 * r7
            r7 = 37
            long r1 = r1 * r7
            long r5 = r5 + r1
            r0 = 41
            long r3 = r3 * r0
            long r5 = r5 + r3
            long r0 = (long) r9
            r2 = 43
            long r0 = r0 * r2
            long r5 = r5 + r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.yVE3a9.jcUT21.jZytB1(ucu082.yVE3a9.xQiAE6):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean wJ8xt1(android.view.MotionEvent r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.app.Activity r0 = ucu082.bbvhp7.ptVfJ6.yUUEw2.cGP4d2()
            ucu082.yVE3a9.jcUT21 r1 = getInstance()
            ucu082.yVE3a9.xQiAE6 r2 = new ucu082.yVE3a9.xQiAE6
            r2.<init>(r3, r0)
            r1.handleMotionEvent(r2)
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.yVE3a9.jcUT21.wJ8xt1(android.view.MotionEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void yuXjv7() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Thread r0 = new java.lang.Thread
            ucu082.yVE3a9.jcUT21$0 r1 = new ucu082.yVE3a9.jcUT21$0
            r1.<init>(r2)
            r0.<init>(r1)
            r0.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.yVE3a9.jcUT21.yuXjv7():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void handleMotionEvent(ucu082.yVE3a9.xQiAE6 r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = jZytB1(r5)
            long r2 = r4.lastEventHash
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L10
            return
        L10:
            r4.lastEventHash = r0
            java.util.concurrent.ConcurrentLinkedQueue<ucu082.yVE3a9.xQiAE6> r0 = r4.motionEventsQueue
            r0.add(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.yVE3a9.jcUT21.handleMotionEvent(ucu082.yVE3a9.xQiAE6):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void registerForMotionEvents(ucu082.yVE3a9.mb6mI7 r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<ucu082.yVE3a9.mb6mI7> r0 = r2.motionEventsCallbackList
            monitor-enter(r0)
            java.util.List<ucu082.yVE3a9.mb6mI7> r1 = r2.motionEventsCallbackList     // Catch: java.lang.Throwable -> Lf
            r1.add(r3)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return
        Lf:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.yVE3a9.jcUT21.registerForMotionEvents(ucu082.yVE3a9.mb6mI7):void");
    }
}
