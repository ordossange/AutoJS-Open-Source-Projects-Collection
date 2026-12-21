package org.greenrobot.eventbus;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public class EventBus {
    private static final EventBusBuilder DEFAULT_BUILDER;
    public static String TAG = "EventBus";
    static volatile EventBus defaultInstance;
    private static final Map<Class<?>, List<Class<?>>> eventTypesCache;
    private final AsyncPoster asyncPoster;
    private final BackgroundPoster backgroundPoster;
    private final ThreadLocal<PostingThreadState> currentPostingThreadState;
    private final boolean eventInheritance;
    private final ExecutorService executorService;
    private final int indexCount;
    private final boolean logNoSubscriberMessages;
    private final boolean logSubscriberExceptions;
    private final Logger logger;
    private final Poster mainThreadPoster;
    private final MainThreadSupport mainThreadSupport;
    private final boolean sendNoSubscriberEvent;
    private final boolean sendSubscriberExceptionEvent;
    private final Map<Class<?>, Object> stickyEvents;
    private final SubscriberMethodFinder subscriberMethodFinder;
    private final Map<Class<?>, CopyOnWriteArrayList<Subscription>> subscriptionsByEventType;
    private final boolean throwSubscriberException;
    private final Map<Object, List<Class<?>>> typesBySubscriber;

    interface PostCallback {
        void onPostCompleted(List<SubscriberExceptionEvent> list);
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
            org.greenrobot.eventbus.EventBusBuilder r0 = new org.greenrobot.eventbus.EventBusBuilder
            r0.<init>()
            org.greenrobot.eventbus.EventBus.DEFAULT_BUILDER = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            org.greenrobot.eventbus.EventBus.eventTypesCache = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.greenrobot.eventbus.EventBus getDefault() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.defaultInstance
            if (r0 != 0) goto L1c
            java.lang.Class<org.greenrobot.eventbus.EventBus> r1 = org.greenrobot.eventbus.EventBus.class
            monitor-enter(r1)
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.defaultInstance     // Catch: java.lang.Throwable -> L19
            if (r0 != 0) goto L17
            org.greenrobot.eventbus.EventBus r0 = new org.greenrobot.eventbus.EventBus     // Catch: java.lang.Throwable -> L19
            r0.<init>()     // Catch: java.lang.Throwable -> L19
            org.greenrobot.eventbus.EventBus.defaultInstance = r0     // Catch: java.lang.Throwable -> L19
        L17:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L19
            goto L1c
        L19:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L19
            throw r0
        L1c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.getDefault():org.greenrobot.eventbus.EventBus");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.greenrobot.eventbus.EventBusBuilder builder() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.eventbus.EventBusBuilder r0 = new org.greenrobot.eventbus.EventBusBuilder
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.builder():org.greenrobot.eventbus.EventBusBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void clearCaches() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.eventbus.SubscriberMethodFinder.clearCaches()
            java.util.Map<java.lang.Class<?>, java.util.List<java.lang.Class<?>>> r0 = org.greenrobot.eventbus.EventBus.eventTypesCache
            r0.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.clearCaches():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public EventBus() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.eventbus.EventBusBuilder r0 = org.greenrobot.eventbus.EventBus.DEFAULT_BUILDER
            r1.<init>(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    EventBus(org.greenrobot.eventbus.EventBusBuilder r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.<init>()
            org.greenrobot.eventbus.EventBus$1 r0 = new org.greenrobot.eventbus.EventBus$1
            r0.<init>(r4)
            r4.currentPostingThreadState = r0
            org.greenrobot.eventbus.Logger r0 = r5.getLogger()
            r4.logger = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r4.subscriptionsByEventType = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r4.typesBySubscriber = r0
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r4.stickyEvents = r0
            org.greenrobot.eventbus.MainThreadSupport r0 = r5.getMainThreadSupport()
            r4.mainThreadSupport = r0
            if (r0 == 0) goto L37
            org.greenrobot.eventbus.Poster r0 = r0.createPoster(r4)
            goto L38
        L37:
            r0 = 0
        L38:
            r4.mainThreadPoster = r0
            org.greenrobot.eventbus.BackgroundPoster r0 = new org.greenrobot.eventbus.BackgroundPoster
            r0.<init>(r4)
            r4.backgroundPoster = r0
            org.greenrobot.eventbus.AsyncPoster r0 = new org.greenrobot.eventbus.AsyncPoster
            r0.<init>(r4)
            r4.asyncPoster = r0
            java.util.List<org.greenrobot.eventbus.meta.SubscriberInfoIndex> r0 = r5.subscriberInfoIndexes
            if (r0 == 0) goto L53
            java.util.List<org.greenrobot.eventbus.meta.SubscriberInfoIndex> r0 = r5.subscriberInfoIndexes
            int r0 = r0.size()
            goto L54
        L53:
            r0 = 0
        L54:
            r4.indexCount = r0
            org.greenrobot.eventbus.SubscriberMethodFinder r0 = new org.greenrobot.eventbus.SubscriberMethodFinder
            java.util.List<org.greenrobot.eventbus.meta.SubscriberInfoIndex> r1 = r5.subscriberInfoIndexes
            boolean r2 = r5.strictMethodVerification
            boolean r3 = r5.ignoreGeneratedIndex
            r0.<init>(r1, r2, r3)
            r4.subscriberMethodFinder = r0
            boolean r0 = r5.logSubscriberExceptions
            r4.logSubscriberExceptions = r0
            boolean r0 = r5.logNoSubscriberMessages
            r4.logNoSubscriberMessages = r0
            boolean r0 = r5.sendSubscriberExceptionEvent
            r4.sendSubscriberExceptionEvent = r0
            boolean r0 = r5.sendNoSubscriberEvent
            r4.sendNoSubscriberEvent = r0
            boolean r0 = r5.throwSubscriberException
            r4.throwSubscriberException = r0
            boolean r0 = r5.eventInheritance
            r4.eventInheritance = r0
            java.util.concurrent.ExecutorService r5 = r5.executorService
            r4.executorService = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.<init>(org.greenrobot.eventbus.EventBusBuilder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void register(java.lang.Object r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = org.greenrobot.eventbus.android.AndroidDependenciesDetector.isAndroidSDKAvailable()
            if (r0 == 0) goto L1a
            boolean r0 = org.greenrobot.eventbus.android.AndroidDependenciesDetector.areAndroidComponentsAvailable()
            if (r0 == 0) goto L12
            goto L1a
        L12:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r0 = "It looks like you are using EventBus on Android, make sure to add the \"eventbus\" Android library to your dependencies."
            r3.<init>(r0)
            throw r3
        L1a:
            java.lang.Class r0 = r3.getClass()
            org.greenrobot.eventbus.SubscriberMethodFinder r1 = r2.subscriberMethodFinder
            java.util.List r0 = r1.findSubscriberMethods(r0)
            monitor-enter(r2)
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L3b
        L29:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L3b
            if (r1 == 0) goto L39
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L3b
            org.greenrobot.eventbus.SubscriberMethod r1 = (org.greenrobot.eventbus.SubscriberMethod) r1     // Catch: java.lang.Throwable -> L3b
            r2.subscribe(r3, r1)     // Catch: java.lang.Throwable -> L3b
            goto L29
        L39:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3b
            return
        L3b:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3b
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.register(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void subscribe(java.lang.Object r8, org.greenrobot.eventbus.SubscriberMethod r9) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<?> r0 = r9.eventType
            org.greenrobot.eventbus.Subscription r1 = new org.greenrobot.eventbus.Subscription
            r1.<init>(r8, r9)
            java.util.Map<java.lang.Class<?>, java.util.concurrent.CopyOnWriteArrayList<org.greenrobot.eventbus.Subscription>> r2 = r7.subscriptionsByEventType
            java.lang.Object r2 = r2.get(r0)
            java.util.concurrent.CopyOnWriteArrayList r2 = (java.util.concurrent.CopyOnWriteArrayList) r2
            if (r2 != 0) goto L21
            java.util.concurrent.CopyOnWriteArrayList r2 = new java.util.concurrent.CopyOnWriteArrayList
            r2.<init>()
            java.util.Map<java.lang.Class<?>, java.util.concurrent.CopyOnWriteArrayList<org.greenrobot.eventbus.Subscription>> r3 = r7.subscriptionsByEventType
            r3.put(r0, r2)
            goto L27
        L21:
            boolean r3 = r2.contains(r1)
            if (r3 != 0) goto L98
        L27:
            int r3 = r2.size()
            r4 = 0
        L2c:
            if (r4 > r3) goto L45
            if (r4 == r3) goto L42
            int r5 = r9.priority
            java.lang.Object r6 = r2.get(r4)
            org.greenrobot.eventbus.Subscription r6 = (org.greenrobot.eventbus.Subscription) r6
            org.greenrobot.eventbus.SubscriberMethod r6 = r6.subscriberMethod
            int r6 = r6.priority
            if (r5 <= r6) goto L3f
            goto L42
        L3f:
            int r4 = r4 + 1
            goto L2c
        L42:
            r2.add(r4, r1)
        L45:
            java.util.Map<java.lang.Object, java.util.List<java.lang.Class<?>>> r2 = r7.typesBySubscriber
            java.lang.Object r2 = r2.get(r8)
            java.util.List r2 = (java.util.List) r2
            if (r2 != 0) goto L59
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Map<java.lang.Object, java.util.List<java.lang.Class<?>>> r3 = r7.typesBySubscriber
            r3.put(r8, r2)
        L59:
            r2.add(r0)
            boolean r8 = r9.sticky
            if (r8 == 0) goto L97
            boolean r8 = r7.eventInheritance
            if (r8 == 0) goto L8e
            java.util.Map<java.lang.Class<?>, java.lang.Object> r8 = r7.stickyEvents
            java.util.Set r8 = r8.entrySet()
            java.util.Iterator r8 = r8.iterator()
        L6e:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L97
            java.lang.Object r9 = r8.next()
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            java.lang.Object r2 = r9.getKey()
            java.lang.Class r2 = (java.lang.Class) r2
            boolean r2 = r0.isAssignableFrom(r2)
            if (r2 == 0) goto L6e
            java.lang.Object r9 = r9.getValue()
            r7.checkPostStickyEventToSubscription(r1, r9)
            goto L6e
        L8e:
            java.util.Map<java.lang.Class<?>, java.lang.Object> r8 = r7.stickyEvents
            java.lang.Object r8 = r8.get(r0)
            r7.checkPostStickyEventToSubscription(r1, r8)
        L97:
            return
        L98:
            org.greenrobot.eventbus.EventBusException r9 = new org.greenrobot.eventbus.EventBusException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Subscriber "
            r1.<init>(r2)
            java.lang.Class r8 = r8.getClass()
            java.lang.StringBuilder r8 = r1.append(r8)
            java.lang.String r1 = " already registered to event "
            java.lang.StringBuilder r8 = r8.append(r1)
            java.lang.StringBuilder r8 = r8.append(r0)
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.subscribe(java.lang.Object, org.greenrobot.eventbus.SubscriberMethod):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void checkPostStickyEventToSubscription(org.greenrobot.eventbus.Subscription r2, java.lang.Object r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto Le
            boolean r0 = r1.isMainThread()
            r1.postToSubscription(r2, r3, r0)
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.checkPostStickyEventToSubscription(org.greenrobot.eventbus.Subscription, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isMainThread() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.eventbus.MainThreadSupport r0 = r1.mainThreadSupport
            if (r0 == 0) goto L12
            boolean r0 = r0.isMainThread()
            if (r0 == 0) goto L10
            goto L12
        L10:
            r0 = 0
            goto L13
        L12:
            r0 = 1
        L13:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.isMainThread():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized boolean isRegistered(java.lang.Object r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            java.util.Map<java.lang.Object, java.util.List<java.lang.Class<?>>> r0 = r1.typesBySubscriber     // Catch: java.lang.Throwable -> Le
            boolean r2 = r0.containsKey(r2)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r1)
            return r2
        Le:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Le
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.isRegistered(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void unsubscribeByEventType(java.lang.Object r6, java.lang.Class<?> r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.Class<?>, java.util.concurrent.CopyOnWriteArrayList<org.greenrobot.eventbus.Subscription>> r0 = r5.subscriptionsByEventType
            java.lang.Object r7 = r0.get(r7)
            java.util.List r7 = (java.util.List) r7
            if (r7 == 0) goto L2d
            int r0 = r7.size()
            r1 = 0
            r2 = r1
        L15:
            if (r2 >= r0) goto L2d
            java.lang.Object r3 = r7.get(r2)
            org.greenrobot.eventbus.Subscription r3 = (org.greenrobot.eventbus.Subscription) r3
            java.lang.Object r4 = r3.subscriber
            if (r4 != r6) goto L2a
            r3.active = r1
            r7.remove(r2)
            int r2 = r2 + (-1)
            int r0 = r0 + (-1)
        L2a:
            int r2 = r2 + 1
            goto L15
        L2d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.unsubscribeByEventType(java.lang.Object, java.lang.Class):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void unregister(java.lang.Object r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Subscriber to unregister was not registered before: "
            monitor-enter(r4)
            java.util.Map<java.lang.Object, java.util.List<java.lang.Class<?>>> r1 = r4.typesBySubscriber     // Catch: java.lang.Throwable -> L46
            java.lang.Object r1 = r1.get(r5)     // Catch: java.lang.Throwable -> L46
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L46
            if (r1 == 0) goto L2c
            java.util.Iterator r0 = r1.iterator()     // Catch: java.lang.Throwable -> L46
        L16:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L46
            if (r1 == 0) goto L26
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L46
            java.lang.Class r1 = (java.lang.Class) r1     // Catch: java.lang.Throwable -> L46
            r4.unsubscribeByEventType(r5, r1)     // Catch: java.lang.Throwable -> L46
            goto L16
        L26:
            java.util.Map<java.lang.Object, java.util.List<java.lang.Class<?>>> r0 = r4.typesBySubscriber     // Catch: java.lang.Throwable -> L46
            r0.remove(r5)     // Catch: java.lang.Throwable -> L46
            goto L44
        L2c:
            org.greenrobot.eventbus.Logger r1 = r4.logger     // Catch: java.lang.Throwable -> L46
            java.util.logging.Level r2 = java.util.logging.Level.WARNING     // Catch: java.lang.Throwable -> L46
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L46
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L46
            java.lang.Class r5 = r5.getClass()     // Catch: java.lang.Throwable -> L46
            java.lang.StringBuilder r5 = r3.append(r5)     // Catch: java.lang.Throwable -> L46
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L46
            r1.log(r2, r5)     // Catch: java.lang.Throwable -> L46
        L44:
            monitor-exit(r4)
            return
        L46:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L46
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.unregister(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void post(java.lang.Object r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.ThreadLocal<org.greenrobot.eventbus.EventBus$PostingThreadState> r0 = r3.currentPostingThreadState
            java.lang.Object r0 = r0.get()
            org.greenrobot.eventbus.EventBus$PostingThreadState r0 = (org.greenrobot.eventbus.EventBus.PostingThreadState) r0
            java.util.List<java.lang.Object> r1 = r0.eventQueue
            r1.add(r4)
            boolean r4 = r0.isPosting
            if (r4 != 0) goto L45
            boolean r4 = r3.isMainThread()
            r0.isMainThread = r4
            r4 = 1
            r0.isPosting = r4
            boolean r4 = r0.canceled
            if (r4 != 0) goto L3d
        L23:
            r4 = 0
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Throwable -> L37
            if (r2 != 0) goto L32
            java.lang.Object r2 = r1.remove(r4)     // Catch: java.lang.Throwable -> L37
            r3.postSingleEvent(r2, r0)     // Catch: java.lang.Throwable -> L37
            goto L23
        L32:
            r0.isPosting = r4
            r0.isMainThread = r4
            goto L45
        L37:
            r1 = move-exception
            r0.isPosting = r4
            r0.isMainThread = r4
            throw r1
        L3d:
            org.greenrobot.eventbus.EventBusException r4 = new org.greenrobot.eventbus.EventBusException
            java.lang.String r0 = "Internal error. Abort state was not reset"
            r4.<init>(r0)
            throw r4
        L45:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.post(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void cancelEventDelivery(java.lang.Object r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.ThreadLocal<org.greenrobot.eventbus.EventBus$PostingThreadState> r0 = r2.currentPostingThreadState
            java.lang.Object r0 = r0.get()
            org.greenrobot.eventbus.EventBus$PostingThreadState r0 = (org.greenrobot.eventbus.EventBus.PostingThreadState) r0
            boolean r1 = r0.isPosting
            if (r1 == 0) goto L3d
            if (r3 == 0) goto L35
            java.lang.Object r1 = r0.event
            if (r1 != r3) goto L2d
            org.greenrobot.eventbus.Subscription r3 = r0.subscription
            org.greenrobot.eventbus.SubscriberMethod r3 = r3.subscriberMethod
            org.greenrobot.eventbus.ThreadMode r3 = r3.threadMode
            org.greenrobot.eventbus.ThreadMode r1 = org.greenrobot.eventbus.ThreadMode.POSTING
            if (r3 != r1) goto L25
            r3 = 1
            r0.canceled = r3
            return
        L25:
            org.greenrobot.eventbus.EventBusException r3 = new org.greenrobot.eventbus.EventBusException
            java.lang.String r0 = " event handlers may only abort the incoming event"
            r3.<init>(r0)
            throw r3
        L2d:
            org.greenrobot.eventbus.EventBusException r3 = new org.greenrobot.eventbus.EventBusException
            java.lang.String r0 = "Only the currently handled event may be aborted"
            r3.<init>(r0)
            throw r3
        L35:
            org.greenrobot.eventbus.EventBusException r3 = new org.greenrobot.eventbus.EventBusException
            java.lang.String r0 = "Event may not be null"
            r3.<init>(r0)
            throw r3
        L3d:
            org.greenrobot.eventbus.EventBusException r3 = new org.greenrobot.eventbus.EventBusException
            java.lang.String r0 = "This method may only be called from inside event handling methods on the posting thread"
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.cancelEventDelivery(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void postSticky(java.lang.Object r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.Class<?>, java.lang.Object> r0 = r3.stickyEvents
            monitor-enter(r0)
            java.util.Map<java.lang.Class<?>, java.lang.Object> r1 = r3.stickyEvents     // Catch: java.lang.Throwable -> L16
            java.lang.Class r2 = r4.getClass()     // Catch: java.lang.Throwable -> L16
            r1.put(r2, r4)     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            r3.post(r4)
            return
        L16:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.postSticky(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public <T> T getStickyEvent(java.lang.Class<T> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.Class<?>, java.lang.Object> r0 = r2.stickyEvents
            monitor-enter(r0)
            java.util.Map<java.lang.Class<?>, java.lang.Object> r1 = r2.stickyEvents     // Catch: java.lang.Throwable -> L14
            java.lang.Object r1 = r1.get(r3)     // Catch: java.lang.Throwable -> L14
            java.lang.Object r3 = r3.cast(r1)     // Catch: java.lang.Throwable -> L14
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            return r3
        L14:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.getStickyEvent(java.lang.Class):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public <T> T removeStickyEvent(java.lang.Class<T> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.Class<?>, java.lang.Object> r0 = r2.stickyEvents
            monitor-enter(r0)
            java.util.Map<java.lang.Class<?>, java.lang.Object> r1 = r2.stickyEvents     // Catch: java.lang.Throwable -> L14
            java.lang.Object r1 = r1.remove(r3)     // Catch: java.lang.Throwable -> L14
            java.lang.Object r3 = r3.cast(r1)     // Catch: java.lang.Throwable -> L14
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            return r3
        L14:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.removeStickyEvent(java.lang.Class):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean removeStickyEvent(java.lang.Object r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.Class<?>, java.lang.Object> r0 = r3.stickyEvents
            monitor-enter(r0)
            java.lang.Class r1 = r4.getClass()     // Catch: java.lang.Throwable -> L23
            java.util.Map<java.lang.Class<?>, java.lang.Object> r2 = r3.stickyEvents     // Catch: java.lang.Throwable -> L23
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Throwable -> L23
            boolean r4 = r4.equals(r2)     // Catch: java.lang.Throwable -> L23
            if (r4 == 0) goto L20
            java.util.Map<java.lang.Class<?>, java.lang.Object> r4 = r3.stickyEvents     // Catch: java.lang.Throwable -> L23
            r4.remove(r1)     // Catch: java.lang.Throwable -> L23
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            r4 = 1
            return r4
        L20:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            r4 = 0
            return r4
        L23:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.removeStickyEvent(java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void removeAllStickyEvents() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.Class<?>, java.lang.Object> r0 = r2.stickyEvents
            monitor-enter(r0)
            java.util.Map<java.lang.Class<?>, java.lang.Object> r1 = r2.stickyEvents     // Catch: java.lang.Throwable -> Lf
            r1.clear()     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return
        Lf:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.removeAllStickyEvents():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean hasSubscriberForEvent(java.lang.Class<?> r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r6 = lookupAllEventTypes(r6)
            r0 = 0
            if (r6 == 0) goto L33
            int r1 = r6.size()
            r2 = r0
        L11:
            if (r2 >= r1) goto L33
            java.lang.Object r3 = r6.get(r2)
            java.lang.Class r3 = (java.lang.Class) r3
            monitor-enter(r5)
            java.util.Map<java.lang.Class<?>, java.util.concurrent.CopyOnWriteArrayList<org.greenrobot.eventbus.Subscription>> r4 = r5.subscriptionsByEventType     // Catch: java.lang.Throwable -> L30
            java.lang.Object r3 = r4.get(r3)     // Catch: java.lang.Throwable -> L30
            java.util.concurrent.CopyOnWriteArrayList r3 = (java.util.concurrent.CopyOnWriteArrayList) r3     // Catch: java.lang.Throwable -> L30
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L30
            if (r3 == 0) goto L2d
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L2d
            r6 = 1
            return r6
        L2d:
            int r2 = r2 + 1
            goto L11
        L30:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L30
            throw r6
        L33:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.hasSubscriberForEvent(java.lang.Class):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void postSingleEvent(java.lang.Object r7, org.greenrobot.eventbus.EventBus.PostingThreadState r8) throws java.lang.Error {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class r0 = r7.getClass()
            boolean r1 = r6.eventInheritance
            if (r1 == 0) goto L27
            java.util.List r1 = lookupAllEventTypes(r0)
            int r2 = r1.size()
            r3 = 0
            r4 = r3
        L17:
            if (r3 >= r2) goto L2b
            java.lang.Object r5 = r1.get(r3)
            java.lang.Class r5 = (java.lang.Class) r5
            boolean r5 = r6.postSingleEventForEventType(r7, r8, r5)
            r4 = r4 | r5
            int r3 = r3 + 1
            goto L17
        L27:
            boolean r4 = r6.postSingleEventForEventType(r7, r8, r0)
        L2b:
            if (r4 != 0) goto L5b
            boolean r8 = r6.logNoSubscriberMessages
            if (r8 == 0) goto L47
            org.greenrobot.eventbus.Logger r8 = r6.logger
            java.util.logging.Level r1 = java.util.logging.Level.FINE
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "No subscribers registered for event "
            r2.<init>(r3)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            r8.log(r1, r2)
        L47:
            boolean r8 = r6.sendNoSubscriberEvent
            if (r8 == 0) goto L5b
            java.lang.Class<org.greenrobot.eventbus.NoSubscriberEvent> r8 = org.greenrobot.eventbus.NoSubscriberEvent.class
            if (r0 == r8) goto L5b
            java.lang.Class<org.greenrobot.eventbus.SubscriberExceptionEvent> r8 = org.greenrobot.eventbus.SubscriberExceptionEvent.class
            if (r0 == r8) goto L5b
            org.greenrobot.eventbus.NoSubscriberEvent r8 = new org.greenrobot.eventbus.NoSubscriberEvent
            r8.<init>(r6, r7)
            r6.post(r8)
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.postSingleEvent(java.lang.Object, org.greenrobot.eventbus.EventBus$PostingThreadState):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean postSingleEventForEventType(java.lang.Object r5, org.greenrobot.eventbus.EventBus.PostingThreadState r6, java.lang.Class<?> r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r4)
            java.util.Map<java.lang.Class<?>, java.util.concurrent.CopyOnWriteArrayList<org.greenrobot.eventbus.Subscription>> r0 = r4.subscriptionsByEventType     // Catch: java.lang.Throwable -> L48
            java.lang.Object r7 = r0.get(r7)     // Catch: java.lang.Throwable -> L48
            java.util.concurrent.CopyOnWriteArrayList r7 = (java.util.concurrent.CopyOnWriteArrayList) r7     // Catch: java.lang.Throwable -> L48
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L48
            r0 = 0
            if (r7 == 0) goto L47
            boolean r1 = r7.isEmpty()
            if (r1 != 0) goto L47
            java.util.Iterator r7 = r7.iterator()
        L1c:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L45
            java.lang.Object r1 = r7.next()
            org.greenrobot.eventbus.Subscription r1 = (org.greenrobot.eventbus.Subscription) r1
            r6.event = r5
            r6.subscription = r1
            r2 = 0
            boolean r3 = r6.isMainThread     // Catch: java.lang.Throwable -> L3d
            r4.postToSubscription(r1, r5, r3)     // Catch: java.lang.Throwable -> L3d
            boolean r1 = r6.canceled     // Catch: java.lang.Throwable -> L3d
            r6.event = r2
            r6.subscription = r2
            r6.canceled = r0
            if (r1 == 0) goto L1c
            goto L45
        L3d:
            r5 = move-exception
            r6.event = r2
            r6.subscription = r2
            r6.canceled = r0
            throw r5
        L45:
            r5 = 1
            return r5
        L47:
            return r0
        L48:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L48
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.postSingleEventForEventType(java.lang.Object, org.greenrobot.eventbus.EventBus$PostingThreadState, java.lang.Class):boolean");
    }

    /* JADX INFO: renamed from: org.greenrobot.eventbus.EventBus$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$org$greenrobot$eventbus$ThreadMode;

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
                org.greenrobot.eventbus.ThreadMode[] r0 = org.greenrobot.eventbus.ThreadMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                org.greenrobot.eventbus.EventBus.AnonymousClass2.$SwitchMap$org$greenrobot$eventbus$ThreadMode = r0
                org.greenrobot.eventbus.ThreadMode r1 = org.greenrobot.eventbus.ThreadMode.POSTING     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = org.greenrobot.eventbus.EventBus.AnonymousClass2.$SwitchMap$org$greenrobot$eventbus$ThreadMode     // Catch: java.lang.NoSuchFieldError -> L22
                org.greenrobot.eventbus.ThreadMode r1 = org.greenrobot.eventbus.ThreadMode.MAIN     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                int[] r0 = org.greenrobot.eventbus.EventBus.AnonymousClass2.$SwitchMap$org$greenrobot$eventbus$ThreadMode     // Catch: java.lang.NoSuchFieldError -> L2d
                org.greenrobot.eventbus.ThreadMode r1 = org.greenrobot.eventbus.ThreadMode.MAIN_ORDERED     // Catch: java.lang.NoSuchFieldError -> L2d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2d
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2d
            L2d:
                int[] r0 = org.greenrobot.eventbus.EventBus.AnonymousClass2.$SwitchMap$org$greenrobot$eventbus$ThreadMode     // Catch: java.lang.NoSuchFieldError -> L38
                org.greenrobot.eventbus.ThreadMode r1 = org.greenrobot.eventbus.ThreadMode.BACKGROUND     // Catch: java.lang.NoSuchFieldError -> L38
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L38
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L38
            L38:
                int[] r0 = org.greenrobot.eventbus.EventBus.AnonymousClass2.$SwitchMap$org$greenrobot$eventbus$ThreadMode     // Catch: java.lang.NoSuchFieldError -> L43
                org.greenrobot.eventbus.ThreadMode r1 = org.greenrobot.eventbus.ThreadMode.ASYNC     // Catch: java.lang.NoSuchFieldError -> L43
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.AnonymousClass2.<clinit>():void");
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
    private void postToSubscription(org.greenrobot.eventbus.Subscription r3, java.lang.Object r4, boolean r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = org.greenrobot.eventbus.EventBus.AnonymousClass2.$SwitchMap$org$greenrobot$eventbus$ThreadMode
            org.greenrobot.eventbus.SubscriberMethod r1 = r3.subscriberMethod
            org.greenrobot.eventbus.ThreadMode r1 = r1.threadMode
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L63
            r1 = 2
            if (r0 == r1) goto L57
            r1 = 3
            if (r0 == r1) goto L4b
            r1 = 4
            if (r0 == r1) goto L3f
            r5 = 5
            if (r0 != r5) goto L26
            org.greenrobot.eventbus.AsyncPoster r5 = r2.asyncPoster
            r5.enqueue(r3, r4)
            goto L66
        L26:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Unknown thread mode: "
            r5.<init>(r0)
            org.greenrobot.eventbus.SubscriberMethod r3 = r3.subscriberMethod
            org.greenrobot.eventbus.ThreadMode r3 = r3.threadMode
            java.lang.StringBuilder r3 = r5.append(r3)
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        L3f:
            if (r5 == 0) goto L47
            org.greenrobot.eventbus.BackgroundPoster r5 = r2.backgroundPoster
            r5.enqueue(r3, r4)
            goto L66
        L47:
            r2.invokeSubscriber(r3, r4)
            goto L66
        L4b:
            org.greenrobot.eventbus.Poster r5 = r2.mainThreadPoster
            if (r5 == 0) goto L53
            r5.enqueue(r3, r4)
            goto L66
        L53:
            r2.invokeSubscriber(r3, r4)
            goto L66
        L57:
            if (r5 == 0) goto L5d
            r2.invokeSubscriber(r3, r4)
            goto L66
        L5d:
            org.greenrobot.eventbus.Poster r5 = r2.mainThreadPoster
            r5.enqueue(r3, r4)
            goto L66
        L63:
            r2.invokeSubscriber(r3, r4)
        L66:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.postToSubscription(org.greenrobot.eventbus.Subscription, java.lang.Object, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.util.List<java.lang.Class<?>> lookupAllEventTypes(java.lang.Class<?> r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.Class<?>, java.util.List<java.lang.Class<?>>> r0 = org.greenrobot.eventbus.EventBus.eventTypesCache
            monitor-enter(r0)
            java.lang.Object r1 = r0.get(r4)     // Catch: java.lang.Throwable -> L2e
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L2e
            if (r1 != 0) goto L2c
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L2e
            r1.<init>()     // Catch: java.lang.Throwable -> L2e
            r2 = r4
        L16:
            if (r2 == 0) goto L27
            r1.add(r2)     // Catch: java.lang.Throwable -> L2e
            java.lang.Class[] r3 = r2.getInterfaces()     // Catch: java.lang.Throwable -> L2e
            addInterfaces(r1, r3)     // Catch: java.lang.Throwable -> L2e
            java.lang.Class r2 = r2.getSuperclass()     // Catch: java.lang.Throwable -> L2e
            goto L16
        L27:
            java.util.Map<java.lang.Class<?>, java.util.List<java.lang.Class<?>>> r2 = org.greenrobot.eventbus.EventBus.eventTypesCache     // Catch: java.lang.Throwable -> L2e
            r2.put(r4, r1)     // Catch: java.lang.Throwable -> L2e
        L2c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2e
            return r1
        L2e:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2e
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.lookupAllEventTypes(java.lang.Class):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static void addInterfaces(java.util.List<java.lang.Class<?>> r4, java.lang.Class<?>[] r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.length
            r1 = 0
        L7:
            if (r1 >= r0) goto L1e
            r2 = r5[r1]
            boolean r3 = r4.contains(r2)
            if (r3 != 0) goto L1b
            r4.add(r2)
            java.lang.Class[] r2 = r2.getInterfaces()
            addInterfaces(r4, r2)
        L1b:
            int r1 = r1 + 1
            goto L7
        L1e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.addInterfaces(java.util.List, java.lang.Class[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void invokeSubscriber(org.greenrobot.eventbus.PendingPost r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r3.event
            org.greenrobot.eventbus.Subscription r1 = r3.subscription
            org.greenrobot.eventbus.PendingPost.releasePendingPost(r3)
            boolean r3 = r1.active
            if (r3 == 0) goto L13
            r2.invokeSubscriber(r1, r0)
        L13:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.invokeSubscriber(org.greenrobot.eventbus.PendingPost):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void invokeSubscriber(org.greenrobot.eventbus.Subscription r4, java.lang.Object r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.eventbus.SubscriberMethod r0 = r4.subscriberMethod     // Catch: java.lang.IllegalAccessException -> L13 java.lang.reflect.InvocationTargetException -> L1c
            java.lang.reflect.Method r0 = r0.method     // Catch: java.lang.IllegalAccessException -> L13 java.lang.reflect.InvocationTargetException -> L1c
            java.lang.Object r1 = r4.subscriber     // Catch: java.lang.IllegalAccessException -> L13 java.lang.reflect.InvocationTargetException -> L1c
            java.lang.Object[] r2 = new java.lang.Object[]{r5}     // Catch: java.lang.IllegalAccessException -> L13 java.lang.reflect.InvocationTargetException -> L1c
            r0.invoke(r1, r2)     // Catch: java.lang.IllegalAccessException -> L13 java.lang.reflect.InvocationTargetException -> L1c
            goto L24
        L13:
            r4 = move-exception
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Unexpected exception"
            r5.<init>(r0, r4)
            throw r5
        L1c:
            r0 = move-exception
            java.lang.Throwable r0 = r0.getCause()
            r3.handleSubscriberException(r4, r5, r0)
        L24:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.invokeSubscriber(org.greenrobot.eventbus.Subscription, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void handleSubscriberException(org.greenrobot.eventbus.Subscription r5, java.lang.Object r6, java.lang.Throwable r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r6 instanceof org.greenrobot.eventbus.SubscriberExceptionEvent
            if (r0 == 0) goto L58
            boolean r0 = r4.logSubscriberExceptions
            if (r0 == 0) goto L98
            org.greenrobot.eventbus.Logger r0 = r4.logger
            java.util.logging.Level r1 = java.util.logging.Level.SEVERE
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "SubscriberExceptionEvent subscriber "
            r2.<init>(r3)
            java.lang.Object r5 = r5.subscriber
            java.lang.Class r5 = r5.getClass()
            java.lang.StringBuilder r5 = r2.append(r5)
            java.lang.String r2 = " threw an exception"
            java.lang.StringBuilder r5 = r5.append(r2)
            java.lang.String r5 = r5.toString()
            r0.log(r1, r5, r7)
            org.greenrobot.eventbus.SubscriberExceptionEvent r6 = (org.greenrobot.eventbus.SubscriberExceptionEvent) r6
            org.greenrobot.eventbus.Logger r5 = r4.logger
            java.util.logging.Level r7 = java.util.logging.Level.SEVERE
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Initial event "
            r0.<init>(r1)
            java.lang.Object r1 = r6.causingEvent
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " caused exception in "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.Object r1 = r6.causingSubscriber
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.Throwable r6 = r6.throwable
            r5.log(r7, r0, r6)
            goto L98
        L58:
            boolean r0 = r4.throwSubscriberException
            if (r0 != 0) goto L99
            boolean r0 = r4.logSubscriberExceptions
            if (r0 == 0) goto L8a
            org.greenrobot.eventbus.Logger r0 = r4.logger
            java.util.logging.Level r1 = java.util.logging.Level.SEVERE
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Could not dispatch event: "
            r2.<init>(r3)
            java.lang.Class r3 = r6.getClass()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = " to subscribing class "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.Object r3 = r5.subscriber
            java.lang.Class r3 = r3.getClass()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r0.log(r1, r2, r7)
        L8a:
            boolean r0 = r4.sendSubscriberExceptionEvent
            if (r0 == 0) goto L98
            org.greenrobot.eventbus.SubscriberExceptionEvent r0 = new org.greenrobot.eventbus.SubscriberExceptionEvent
            java.lang.Object r5 = r5.subscriber
            r0.<init>(r4, r7, r6, r5)
            r4.post(r0)
        L98:
            return
        L99:
            org.greenrobot.eventbus.EventBusException r5 = new org.greenrobot.eventbus.EventBusException
            java.lang.String r6 = "Invoking subscriber failed"
            r5.<init>(r6, r7)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.handleSubscriberException(org.greenrobot.eventbus.Subscription, java.lang.Object, java.lang.Throwable):void");
    }

    static final class PostingThreadState {
        boolean canceled;
        Object event;
        final List<Object> eventQueue;
        boolean isMainThread;
        boolean isPosting;
        Subscription subscription;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        PostingThreadState() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.eventQueue = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.PostingThreadState.<init>():void");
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
    java.util.concurrent.ExecutorService getExecutorService() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.ExecutorService r0 = r1.executorService
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.getExecutorService():java.util.concurrent.ExecutorService");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public org.greenrobot.eventbus.Logger getLogger() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.eventbus.Logger r0 = r1.logger
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.getLogger():org.greenrobot.eventbus.Logger");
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
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EventBus[indexCount="
            r0.<init>(r1)
            int r1 = r2.indexCount
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", eventInheritance="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.eventInheritance
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "]"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.EventBus.toString():java.lang.String");
    }
}
