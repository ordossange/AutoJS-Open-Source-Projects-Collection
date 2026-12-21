package org.greenrobot.eventbus;

import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.meta.SubscriberInfo;
import org.greenrobot.eventbus.meta.SubscriberInfoIndex;

/* JADX INFO: loaded from: classes2.dex */
class SubscriberMethodFinder {
    private static final int BRIDGE = 64;
    private static final FindState[] FIND_STATE_POOL;
    private static final Map<Class<?>, List<SubscriberMethod>> METHOD_CACHE;
    private static final int MODIFIERS_IGNORE = 5192;
    private static final int POOL_SIZE = 4;
    private static final int SYNTHETIC = 4096;
    private final boolean ignoreGeneratedIndex;
    private final boolean strictMethodVerification;
    private List<SubscriberInfoIndex> subscriberInfoIndexes;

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
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            org.greenrobot.eventbus.SubscriberMethodFinder.METHOD_CACHE = r0
            r0 = 4
            org.greenrobot.eventbus.SubscriberMethodFinder$FindState[] r0 = new org.greenrobot.eventbus.SubscriberMethodFinder.FindState[r0]
            org.greenrobot.eventbus.SubscriberMethodFinder.FIND_STATE_POOL = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.SubscriberMethodFinder.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    SubscriberMethodFinder(java.util.List<org.greenrobot.eventbus.meta.SubscriberInfoIndex> r2, boolean r3, boolean r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.subscriberInfoIndexes = r2
            r1.strictMethodVerification = r3
            r1.ignoreGeneratedIndex = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.SubscriberMethodFinder.<init>(java.util.List, boolean, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    java.util.List<org.greenrobot.eventbus.SubscriberMethod> findSubscriberMethods(java.lang.Class<?> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.Class<?>, java.util.List<org.greenrobot.eventbus.SubscriberMethod>> r0 = org.greenrobot.eventbus.SubscriberMethodFinder.METHOD_CACHE
            java.lang.Object r1 = r0.get(r4)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L10
            return r1
        L10:
            boolean r1 = r3.ignoreGeneratedIndex
            if (r1 == 0) goto L19
            java.util.List r1 = r3.findUsingReflection(r4)
            goto L1d
        L19:
            java.util.List r1 = r3.findUsingInfo(r4)
        L1d:
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L27
            r0.put(r4, r1)
            return r1
        L27:
            org.greenrobot.eventbus.EventBusException r0 = new org.greenrobot.eventbus.EventBusException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Subscriber "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = " and its super classes have no public methods with the @Subscribe annotation"
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.SubscriberMethodFinder.findSubscriberMethods(java.lang.Class):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<org.greenrobot.eventbus.SubscriberMethod> findUsingInfo(java.lang.Class<?> r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.eventbus.SubscriberMethodFinder$FindState r0 = r6.prepareFindState()
            r0.initForSubscriber(r7)
        Lc:
            java.lang.Class<?> r7 = r0.clazz
            if (r7 == 0) goto L3f
            org.greenrobot.eventbus.meta.SubscriberInfo r7 = r6.getSubscriberInfo(r0)
            r0.subscriberInfo = r7
            org.greenrobot.eventbus.meta.SubscriberInfo r7 = r0.subscriberInfo
            if (r7 == 0) goto L38
            org.greenrobot.eventbus.meta.SubscriberInfo r7 = r0.subscriberInfo
            org.greenrobot.eventbus.SubscriberMethod[] r7 = r7.getSubscriberMethods()
            int r1 = r7.length
            r2 = 0
        L22:
            if (r2 >= r1) goto L3b
            r3 = r7[r2]
            java.lang.reflect.Method r4 = r3.method
            java.lang.Class<?> r5 = r3.eventType
            boolean r4 = r0.checkAdd(r4, r5)
            if (r4 == 0) goto L35
            java.util.List<org.greenrobot.eventbus.SubscriberMethod> r4 = r0.subscriberMethods
            r4.add(r3)
        L35:
            int r2 = r2 + 1
            goto L22
        L38:
            r6.findUsingReflectionInSingleClass(r0)
        L3b:
            r0.moveToSuperclass()
            goto Lc
        L3f:
            java.util.List r7 = r6.getMethodsAndRelease(r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.SubscriberMethodFinder.findUsingInfo(java.lang.Class):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<org.greenrobot.eventbus.SubscriberMethod> getMethodsAndRelease(org.greenrobot.eventbus.SubscriberMethodFinder.FindState r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List<org.greenrobot.eventbus.SubscriberMethod> r1 = r6.subscriberMethods
            r0.<init>(r1)
            r6.recycle()
            org.greenrobot.eventbus.SubscriberMethodFinder$FindState[] r1 = org.greenrobot.eventbus.SubscriberMethodFinder.FIND_STATE_POOL
            monitor-enter(r1)
            r2 = 0
        L13:
            r3 = 4
            if (r2 >= r3) goto L22
            org.greenrobot.eventbus.SubscriberMethodFinder$FindState[] r3 = org.greenrobot.eventbus.SubscriberMethodFinder.FIND_STATE_POOL     // Catch: java.lang.Throwable -> L24
            r4 = r3[r2]     // Catch: java.lang.Throwable -> L24
            if (r4 != 0) goto L1f
            r3[r2] = r6     // Catch: java.lang.Throwable -> L24
            goto L22
        L1f:
            int r2 = r2 + 1
            goto L13
        L22:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L24
            return r0
        L24:
            r6 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L24
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.SubscriberMethodFinder.getMethodsAndRelease(org.greenrobot.eventbus.SubscriberMethodFinder$FindState):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private org.greenrobot.eventbus.SubscriberMethodFinder.FindState prepareFindState() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.eventbus.SubscriberMethodFinder$FindState[] r0 = org.greenrobot.eventbus.SubscriberMethodFinder.FIND_STATE_POOL
            monitor-enter(r0)
            r1 = 0
        L9:
            r2 = 4
            if (r1 >= r2) goto L1a
            org.greenrobot.eventbus.SubscriberMethodFinder$FindState[] r2 = org.greenrobot.eventbus.SubscriberMethodFinder.FIND_STATE_POOL     // Catch: java.lang.Throwable -> L21
            r3 = r2[r1]     // Catch: java.lang.Throwable -> L21
            if (r3 == 0) goto L17
            r4 = 0
            r2[r1] = r4     // Catch: java.lang.Throwable -> L21
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
            return r3
        L17:
            int r1 = r1 + 1
            goto L9
        L1a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
            org.greenrobot.eventbus.SubscriberMethodFinder$FindState r0 = new org.greenrobot.eventbus.SubscriberMethodFinder$FindState
            r0.<init>()
            return r0
        L21:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.SubscriberMethodFinder.prepareFindState():org.greenrobot.eventbus.SubscriberMethodFinder$FindState");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private org.greenrobot.eventbus.meta.SubscriberInfo getSubscriberInfo(org.greenrobot.eventbus.SubscriberMethodFinder.FindState r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.eventbus.meta.SubscriberInfo r0 = r4.subscriberInfo
            if (r0 == 0) goto L20
            org.greenrobot.eventbus.meta.SubscriberInfo r0 = r4.subscriberInfo
            org.greenrobot.eventbus.meta.SubscriberInfo r0 = r0.getSuperSubscriberInfo()
            if (r0 == 0) goto L20
            org.greenrobot.eventbus.meta.SubscriberInfo r0 = r4.subscriberInfo
            org.greenrobot.eventbus.meta.SubscriberInfo r0 = r0.getSuperSubscriberInfo()
            java.lang.Class<?> r1 = r4.clazz
            java.lang.Class r2 = r0.getSubscriberClass()
            if (r1 != r2) goto L20
            return r0
        L20:
            java.util.List<org.greenrobot.eventbus.meta.SubscriberInfoIndex> r0 = r3.subscriberInfoIndexes
            if (r0 == 0) goto L3d
            java.util.Iterator r0 = r0.iterator()
        L28:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3d
            java.lang.Object r1 = r0.next()
            org.greenrobot.eventbus.meta.SubscriberInfoIndex r1 = (org.greenrobot.eventbus.meta.SubscriberInfoIndex) r1
            java.lang.Class<?> r2 = r4.clazz
            org.greenrobot.eventbus.meta.SubscriberInfo r1 = r1.getSubscriberInfo(r2)
            if (r1 == 0) goto L28
            return r1
        L3d:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.SubscriberMethodFinder.getSubscriberInfo(org.greenrobot.eventbus.SubscriberMethodFinder$FindState):org.greenrobot.eventbus.meta.SubscriberInfo");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.List<org.greenrobot.eventbus.SubscriberMethod> findUsingReflection(java.lang.Class<?> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.eventbus.SubscriberMethodFinder$FindState r0 = r1.prepareFindState()
            r0.initForSubscriber(r2)
        Lc:
            java.lang.Class<?> r2 = r0.clazz
            if (r2 == 0) goto L17
            r1.findUsingReflectionInSingleClass(r0)
            r0.moveToSuperclass()
            goto Lc
        L17:
            java.util.List r2 = r1.getMethodsAndRelease(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.SubscriberMethodFinder.findUsingReflection(java.lang.Class):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void findUsingReflectionInSingleClass(org.greenrobot.eventbus.SubscriberMethodFinder.FindState r15) {
        /*
            Method dump skipped, instruction units count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.SubscriberMethodFinder.findUsingReflectionInSingleClass(org.greenrobot.eventbus.SubscriberMethodFinder$FindState):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void clearCaches() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.Class<?>, java.util.List<org.greenrobot.eventbus.SubscriberMethod>> r0 = org.greenrobot.eventbus.SubscriberMethodFinder.METHOD_CACHE
            r0.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.SubscriberMethodFinder.clearCaches():void");
    }

    static class FindState {
        final Map<Class, Object> anyMethodByEventType;
        Class<?> clazz;
        final StringBuilder methodKeyBuilder;
        boolean skipSuperClasses;
        Class<?> subscriberClass;
        final Map<String, Class> subscriberClassByMethodKey;
        SubscriberInfo subscriberInfo;
        final List<SubscriberMethod> subscriberMethods;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        FindState() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r2.subscriberMethods = r0
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                r2.anyMethodByEventType = r0
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                r2.subscriberClassByMethodKey = r0
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r1 = 128(0x80, float:1.8E-43)
                r0.<init>(r1)
                r2.methodKeyBuilder = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.SubscriberMethodFinder.FindState.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void initForSubscriber(java.lang.Class<?> r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.clazz = r2
                r1.subscriberClass = r2
                r2 = 0
                r1.skipSuperClasses = r2
                r2 = 0
                r1.subscriberInfo = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.SubscriberMethodFinder.FindState.initForSubscriber(java.lang.Class):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void recycle() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<org.greenrobot.eventbus.SubscriberMethod> r0 = r2.subscriberMethods
                r0.clear()
                java.util.Map<java.lang.Class, java.lang.Object> r0 = r2.anyMethodByEventType
                r0.clear()
                java.util.Map<java.lang.String, java.lang.Class> r0 = r2.subscriberClassByMethodKey
                r0.clear()
                java.lang.StringBuilder r0 = r2.methodKeyBuilder
                r1 = 0
                r0.setLength(r1)
                r0 = 0
                r2.subscriberClass = r0
                r2.clazz = r0
                r2.skipSuperClasses = r1
                r2.subscriberInfo = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.SubscriberMethodFinder.FindState.recycle():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        boolean checkAdd(java.lang.reflect.Method r3, java.lang.Class<?> r4) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Map<java.lang.Class, java.lang.Object> r0 = r2.anyMethodByEventType
                java.lang.Object r0 = r0.put(r4, r3)
                if (r0 != 0) goto Lf
                r3 = 1
                return r3
            Lf:
                boolean r1 = r0 instanceof java.lang.reflect.Method
                if (r1 == 0) goto L27
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0
                boolean r0 = r2.checkAddWithMethodSignature(r0, r4)
                if (r0 == 0) goto L21
                java.util.Map<java.lang.Class, java.lang.Object> r0 = r2.anyMethodByEventType
                r0.put(r4, r2)
                goto L27
            L21:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                r3.<init>()
                throw r3
            L27:
                boolean r3 = r2.checkAddWithMethodSignature(r3, r4)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.SubscriberMethodFinder.FindState.checkAdd(java.lang.reflect.Method, java.lang.Class):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private boolean checkAddWithMethodSignature(java.lang.reflect.Method r4, java.lang.Class<?> r5) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.StringBuilder r0 = r3.methodKeyBuilder
                r1 = 0
                r0.setLength(r1)
                java.lang.StringBuilder r0 = r3.methodKeyBuilder
                java.lang.String r2 = r4.getName()
                r0.append(r2)
                java.lang.StringBuilder r0 = r3.methodKeyBuilder
                r2 = 62
                java.lang.StringBuilder r0 = r0.append(r2)
                java.lang.String r5 = r5.getName()
                r0.append(r5)
                java.lang.StringBuilder r5 = r3.methodKeyBuilder
                java.lang.String r5 = r5.toString()
                java.lang.Class r4 = r4.getDeclaringClass()
                java.util.Map<java.lang.String, java.lang.Class> r0 = r3.subscriberClassByMethodKey
                java.lang.Object r0 = r0.put(r5, r4)
                java.lang.Class r0 = (java.lang.Class) r0
                if (r0 == 0) goto L44
                boolean r4 = r0.isAssignableFrom(r4)
                if (r4 == 0) goto L3e
                goto L44
            L3e:
                java.util.Map<java.lang.String, java.lang.Class> r4 = r3.subscriberClassByMethodKey
                r4.put(r5, r0)
                return r1
            L44:
                r4 = 1
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.SubscriberMethodFinder.FindState.checkAddWithMethodSignature(java.lang.reflect.Method, java.lang.Class):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void moveToSuperclass() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r3.skipSuperClasses
                r1 = 0
                if (r0 == 0) goto Ld
                r3.clazz = r1
                goto L3b
            Ld:
                java.lang.Class<?> r0 = r3.clazz
                java.lang.Class r0 = r0.getSuperclass()
                r3.clazz = r0
                java.lang.String r0 = r0.getName()
                java.lang.String r2 = "java."
                boolean r2 = r0.startsWith(r2)
                if (r2 != 0) goto L39
                java.lang.String r2 = "javax."
                boolean r2 = r0.startsWith(r2)
                if (r2 != 0) goto L39
                java.lang.String r2 = "android."
                boolean r2 = r0.startsWith(r2)
                if (r2 != 0) goto L39
                java.lang.String r2 = "androidx."
                boolean r0 = r0.startsWith(r2)
                if (r0 == 0) goto L3b
            L39:
                r3.clazz = r1
            L3b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.SubscriberMethodFinder.FindState.moveToSuperclass():void");
        }
    }
}
