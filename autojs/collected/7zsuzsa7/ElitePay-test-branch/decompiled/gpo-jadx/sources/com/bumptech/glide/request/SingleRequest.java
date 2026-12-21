package com.bumptech.glide.request;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.util.Pools;
import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.TransitionFactory;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.StateVerifier;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class SingleRequest<R> implements Request, SizeReadyCallback, ResourceCallback, FactoryPools.Poolable {
    private static final String GLIDE_TAG = "Glide";
    private static final boolean IS_VERBOSE_LOGGABLE;
    private static final Pools.Pool<SingleRequest<?>> POOL;
    private static final String TAG = "Request";
    private TransitionFactory<? super R> animationFactory;
    private Executor callbackExecutor;
    private Context context;
    private Engine engine;
    private Drawable errorDrawable;
    private Drawable fallbackDrawable;
    private GlideContext glideContext;
    private int height;
    private boolean isCallingCallbacks;
    private Engine.LoadStatus loadStatus;
    private Object model;
    private int overrideHeight;
    private int overrideWidth;
    private Drawable placeholderDrawable;
    private Priority priority;
    private RequestCoordinator requestCoordinator;
    private List<RequestListener<R>> requestListeners;
    private BaseRequestOptions<?> requestOptions;
    private RuntimeException requestOrigin;
    private Resource<R> resource;
    private long startTime;
    private final StateVerifier stateVerifier;
    private Status status;
    private final String tag;
    private Target<R> target;
    private RequestListener<R> targetListener;
    private Class<R> transcodeClass;
    private int width;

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
            com.bumptech.glide.request.SingleRequest$1 r0 = new com.bumptech.glide.request.SingleRequest$1
            r0.<init>()
            r1 = 150(0x96, float:2.1E-43)
            androidx.core.util.Pools$Pool r0 = com.bumptech.glide.util.pool.FactoryPools.threadSafe(r1, r0)
            com.bumptech.glide.request.SingleRequest.POOL = r0
            java.lang.String r0 = "Request"
            r1 = 2
            boolean r0 = android.util.Log.isLoggable(r0, r1)
            com.bumptech.glide.request.SingleRequest.IS_VERBOSE_LOGGABLE = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.<clinit>():void");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    private static final class Status {
        private static final /* synthetic */ Status[] $VALUES;
        public static final Status CLEARED;
        public static final Status COMPLETE;
        public static final Status FAILED;
        public static final Status PENDING;
        public static final Status RUNNING;
        public static final Status WAITING_FOR_SIZE;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Status(java.lang.String r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.Status.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.bumptech.glide.request.SingleRequest.Status valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<com.bumptech.glide.request.SingleRequest$Status> r0 = com.bumptech.glide.request.SingleRequest.Status.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.bumptech.glide.request.SingleRequest$Status r1 = (com.bumptech.glide.request.SingleRequest.Status) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.Status.valueOf(java.lang.String):com.bumptech.glide.request.SingleRequest$Status");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.bumptech.glide.request.SingleRequest.Status[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.request.SingleRequest$Status[] r0 = com.bumptech.glide.request.SingleRequest.Status.$VALUES
                java.lang.Object r0 = r0.clone()
                com.bumptech.glide.request.SingleRequest$Status[] r0 = (com.bumptech.glide.request.SingleRequest.Status[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.Status.values():com.bumptech.glide.request.SingleRequest$Status[]");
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
                com.bumptech.glide.request.SingleRequest$Status r0 = new com.bumptech.glide.request.SingleRequest$Status
                java.lang.String r1 = "PENDING"
                r2 = 0
                r0.<init>(r1, r2)
                com.bumptech.glide.request.SingleRequest.Status.PENDING = r0
                com.bumptech.glide.request.SingleRequest$Status r1 = new com.bumptech.glide.request.SingleRequest$Status
                java.lang.String r2 = "RUNNING"
                r3 = 1
                r1.<init>(r2, r3)
                com.bumptech.glide.request.SingleRequest.Status.RUNNING = r1
                com.bumptech.glide.request.SingleRequest$Status r2 = new com.bumptech.glide.request.SingleRequest$Status
                java.lang.String r3 = "WAITING_FOR_SIZE"
                r4 = 2
                r2.<init>(r3, r4)
                com.bumptech.glide.request.SingleRequest.Status.WAITING_FOR_SIZE = r2
                com.bumptech.glide.request.SingleRequest$Status r3 = new com.bumptech.glide.request.SingleRequest$Status
                java.lang.String r4 = "COMPLETE"
                r5 = 3
                r3.<init>(r4, r5)
                com.bumptech.glide.request.SingleRequest.Status.COMPLETE = r3
                com.bumptech.glide.request.SingleRequest$Status r4 = new com.bumptech.glide.request.SingleRequest$Status
                java.lang.String r5 = "FAILED"
                r6 = 4
                r4.<init>(r5, r6)
                com.bumptech.glide.request.SingleRequest.Status.FAILED = r4
                com.bumptech.glide.request.SingleRequest$Status r5 = new com.bumptech.glide.request.SingleRequest$Status
                java.lang.String r6 = "CLEARED"
                r7 = 5
                r5.<init>(r6, r7)
                com.bumptech.glide.request.SingleRequest.Status.CLEARED = r5
                com.bumptech.glide.request.SingleRequest$Status[] r0 = new com.bumptech.glide.request.SingleRequest.Status[]{r0, r1, r2, r3, r4, r5}
                com.bumptech.glide.request.SingleRequest.Status.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.Status.<clinit>():void");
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
    public static <R> com.bumptech.glide.request.SingleRequest<R> obtain(android.content.Context r17, com.bumptech.glide.GlideContext r18, java.lang.Object r19, java.lang.Class<R> r20, com.bumptech.glide.request.BaseRequestOptions<?> r21, int r22, int r23, com.bumptech.glide.Priority r24, com.bumptech.glide.request.target.Target<R> r25, com.bumptech.glide.request.RequestListener<R> r26, java.util.List<com.bumptech.glide.request.RequestListener<R>> r27, com.bumptech.glide.request.RequestCoordinator r28, com.bumptech.glide.load.engine.Engine r29, com.bumptech.glide.request.transition.TransitionFactory<? super R> r30, java.util.concurrent.Executor r31) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.util.Pools$Pool<com.bumptech.glide.request.SingleRequest<?>> r0 = com.bumptech.glide.request.SingleRequest.POOL
            java.lang.Object r0 = r0.acquire()
            com.bumptech.glide.request.SingleRequest r0 = (com.bumptech.glide.request.SingleRequest) r0
            if (r0 != 0) goto L14
            com.bumptech.glide.request.SingleRequest r0 = new com.bumptech.glide.request.SingleRequest
            r0.<init>()
        L14:
            r1 = r0
            r2 = r17
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = r24
            r10 = r25
            r11 = r26
            r12 = r27
            r13 = r28
            r14 = r29
            r15 = r30
            r16 = r31
            r1.init(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.obtain(android.content.Context, com.bumptech.glide.GlideContext, java.lang.Object, java.lang.Class, com.bumptech.glide.request.BaseRequestOptions, int, int, com.bumptech.glide.Priority, com.bumptech.glide.request.target.Target, com.bumptech.glide.request.RequestListener, java.util.List, com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.load.engine.Engine, com.bumptech.glide.request.transition.TransitionFactory, java.util.concurrent.Executor):com.bumptech.glide.request.SingleRequest");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    SingleRequest() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            boolean r0 = com.bumptech.glide.request.SingleRequest.IS_VERBOSE_LOGGABLE
            if (r0 == 0) goto L15
            int r0 = super.hashCode()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            goto L16
        L15:
            r0 = 0
        L16:
            r1.tag = r0
            com.bumptech.glide.util.pool.StateVerifier r0 = com.bumptech.glide.util.pool.StateVerifier.newInstance()
            r1.stateVerifier = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.<init>():void");
    }

    private synchronized void init(Context context, GlideContext glideContext, Object obj, Class<R> cls, BaseRequestOptions<?> baseRequestOptions, int i, int i2, Priority priority, Target<R> target, RequestListener<R> requestListener, List<RequestListener<R>> list, RequestCoordinator requestCoordinator, Engine engine, TransitionFactory<? super R> transitionFactory, Executor executor) {
        this.context = context;
        this.glideContext = glideContext;
        this.model = obj;
        this.transcodeClass = cls;
        this.requestOptions = baseRequestOptions;
        this.overrideWidth = i;
        this.overrideHeight = i2;
        this.priority = priority;
        this.target = target;
        this.targetListener = requestListener;
        this.requestListeners = list;
        this.requestCoordinator = requestCoordinator;
        this.engine = engine;
        this.animationFactory = transitionFactory;
        this.callbackExecutor = executor;
        this.status = Status.PENDING;
        if (this.requestOrigin == null && glideContext.isLoggingRequestOriginsEnabled()) {
            this.requestOrigin = new RuntimeException("Glide request origin trace");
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
    @Override // com.bumptech.glide.util.pool.FactoryPools.Poolable
    public com.bumptech.glide.util.pool.StateVerifier getVerifier() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.util.pool.StateVerifier r0 = r1.stateVerifier
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.getVerifier():com.bumptech.glide.util.pool.StateVerifier");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.request.Request
    public synchronized void recycle() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            r2.assertNotCallingCallbacks()     // Catch: java.lang.Throwable -> L38
            r0 = 0
            r2.context = r0     // Catch: java.lang.Throwable -> L38
            r2.glideContext = r0     // Catch: java.lang.Throwable -> L38
            r2.model = r0     // Catch: java.lang.Throwable -> L38
            r2.transcodeClass = r0     // Catch: java.lang.Throwable -> L38
            r2.requestOptions = r0     // Catch: java.lang.Throwable -> L38
            r1 = -1
            r2.overrideWidth = r1     // Catch: java.lang.Throwable -> L38
            r2.overrideHeight = r1     // Catch: java.lang.Throwable -> L38
            r2.target = r0     // Catch: java.lang.Throwable -> L38
            r2.requestListeners = r0     // Catch: java.lang.Throwable -> L38
            r2.targetListener = r0     // Catch: java.lang.Throwable -> L38
            r2.requestCoordinator = r0     // Catch: java.lang.Throwable -> L38
            r2.animationFactory = r0     // Catch: java.lang.Throwable -> L38
            r2.loadStatus = r0     // Catch: java.lang.Throwable -> L38
            r2.errorDrawable = r0     // Catch: java.lang.Throwable -> L38
            r2.placeholderDrawable = r0     // Catch: java.lang.Throwable -> L38
            r2.fallbackDrawable = r0     // Catch: java.lang.Throwable -> L38
            r2.width = r1     // Catch: java.lang.Throwable -> L38
            r2.height = r1     // Catch: java.lang.Throwable -> L38
            r2.requestOrigin = r0     // Catch: java.lang.Throwable -> L38
            androidx.core.util.Pools$Pool<com.bumptech.glide.request.SingleRequest<?>> r0 = com.bumptech.glide.request.SingleRequest.POOL     // Catch: java.lang.Throwable -> L38
            r0.release(r2)     // Catch: java.lang.Throwable -> L38
            monitor-exit(r2)
            return
        L38:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L38
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.recycle():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.request.Request
    public synchronized void begin() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "finished run method in "
            monitor-enter(r4)
            r4.assertNotCallingCallbacks()     // Catch: java.lang.Throwable -> Lb0
            com.bumptech.glide.util.pool.StateVerifier r1 = r4.stateVerifier     // Catch: java.lang.Throwable -> Lb0
            r1.throwIfRecycled()     // Catch: java.lang.Throwable -> Lb0
            long r1 = com.bumptech.glide.util.LogTime.getLogTime()     // Catch: java.lang.Throwable -> Lb0
            r4.startTime = r1     // Catch: java.lang.Throwable -> Lb0
            java.lang.Object r1 = r4.model     // Catch: java.lang.Throwable -> Lb0
            if (r1 != 0) goto L41
            int r0 = r4.overrideWidth     // Catch: java.lang.Throwable -> Lb0
            int r1 = r4.overrideHeight     // Catch: java.lang.Throwable -> Lb0
            boolean r0 = com.bumptech.glide.util.Util.isValidDimensions(r0, r1)     // Catch: java.lang.Throwable -> Lb0
            if (r0 == 0) goto L2c
            int r0 = r4.overrideWidth     // Catch: java.lang.Throwable -> Lb0
            r4.width = r0     // Catch: java.lang.Throwable -> Lb0
            int r0 = r4.overrideHeight     // Catch: java.lang.Throwable -> Lb0
            r4.height = r0     // Catch: java.lang.Throwable -> Lb0
        L2c:
            android.graphics.drawable.Drawable r0 = r4.getFallbackDrawable()     // Catch: java.lang.Throwable -> Lb0
            if (r0 != 0) goto L34
            r0 = 5
            goto L35
        L34:
            r0 = 3
        L35:
            com.bumptech.glide.load.engine.GlideException r1 = new com.bumptech.glide.load.engine.GlideException     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r2 = "Received null model"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> Lb0
            r4.onLoadFailed(r1, r0)     // Catch: java.lang.Throwable -> Lb0
            monitor-exit(r4)
            return
        L41:
            com.bumptech.glide.request.SingleRequest$Status r1 = r4.status     // Catch: java.lang.Throwable -> Lb0
            com.bumptech.glide.request.SingleRequest$Status r2 = com.bumptech.glide.request.SingleRequest.Status.RUNNING     // Catch: java.lang.Throwable -> Lb0
            if (r1 == r2) goto La8
            com.bumptech.glide.request.SingleRequest$Status r1 = r4.status     // Catch: java.lang.Throwable -> Lb0
            com.bumptech.glide.request.SingleRequest$Status r2 = com.bumptech.glide.request.SingleRequest.Status.COMPLETE     // Catch: java.lang.Throwable -> Lb0
            if (r1 != r2) goto L56
            com.bumptech.glide.load.engine.Resource<R> r0 = r4.resource     // Catch: java.lang.Throwable -> Lb0
            com.bumptech.glide.load.DataSource r1 = com.bumptech.glide.load.DataSource.MEMORY_CACHE     // Catch: java.lang.Throwable -> Lb0
            r4.onResourceReady(r0, r1)     // Catch: java.lang.Throwable -> Lb0
            monitor-exit(r4)
            return
        L56:
            com.bumptech.glide.request.SingleRequest$Status r1 = com.bumptech.glide.request.SingleRequest.Status.WAITING_FOR_SIZE     // Catch: java.lang.Throwable -> Lb0
            r4.status = r1     // Catch: java.lang.Throwable -> Lb0
            int r1 = r4.overrideWidth     // Catch: java.lang.Throwable -> Lb0
            int r2 = r4.overrideHeight     // Catch: java.lang.Throwable -> Lb0
            boolean r1 = com.bumptech.glide.util.Util.isValidDimensions(r1, r2)     // Catch: java.lang.Throwable -> Lb0
            if (r1 == 0) goto L6c
            int r1 = r4.overrideWidth     // Catch: java.lang.Throwable -> Lb0
            int r2 = r4.overrideHeight     // Catch: java.lang.Throwable -> Lb0
            r4.onSizeReady(r1, r2)     // Catch: java.lang.Throwable -> Lb0
            goto L71
        L6c:
            com.bumptech.glide.request.target.Target<R> r1 = r4.target     // Catch: java.lang.Throwable -> Lb0
            r1.getSize(r4)     // Catch: java.lang.Throwable -> Lb0
        L71:
            com.bumptech.glide.request.SingleRequest$Status r1 = r4.status     // Catch: java.lang.Throwable -> Lb0
            com.bumptech.glide.request.SingleRequest$Status r2 = com.bumptech.glide.request.SingleRequest.Status.RUNNING     // Catch: java.lang.Throwable -> Lb0
            if (r1 == r2) goto L7d
            com.bumptech.glide.request.SingleRequest$Status r1 = r4.status     // Catch: java.lang.Throwable -> Lb0
            com.bumptech.glide.request.SingleRequest$Status r2 = com.bumptech.glide.request.SingleRequest.Status.WAITING_FOR_SIZE     // Catch: java.lang.Throwable -> Lb0
            if (r1 != r2) goto L8c
        L7d:
            boolean r1 = r4.canNotifyStatusChanged()     // Catch: java.lang.Throwable -> Lb0
            if (r1 == 0) goto L8c
            com.bumptech.glide.request.target.Target<R> r1 = r4.target     // Catch: java.lang.Throwable -> Lb0
            android.graphics.drawable.Drawable r2 = r4.getPlaceholderDrawable()     // Catch: java.lang.Throwable -> Lb0
            r1.onLoadStarted(r2)     // Catch: java.lang.Throwable -> Lb0
        L8c:
            boolean r1 = com.bumptech.glide.request.SingleRequest.IS_VERBOSE_LOGGABLE     // Catch: java.lang.Throwable -> Lb0
            if (r1 == 0) goto La6
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb0
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Lb0
            long r2 = r4.startTime     // Catch: java.lang.Throwable -> Lb0
            double r2 = com.bumptech.glide.util.LogTime.getElapsedMillis(r2)     // Catch: java.lang.Throwable -> Lb0
            java.lang.StringBuilder r0 = r1.append(r2)     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lb0
            r4.logV(r0)     // Catch: java.lang.Throwable -> Lb0
        La6:
            monitor-exit(r4)
            return
        La8:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r1 = "Cannot restart a running request"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lb0
            throw r0     // Catch: java.lang.Throwable -> Lb0
        Lb0:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lb0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.begin():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void cancel() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.assertNotCallingCallbacks()
            com.bumptech.glide.util.pool.StateVerifier r0 = r1.stateVerifier
            r0.throwIfRecycled()
            com.bumptech.glide.request.target.Target<R> r0 = r1.target
            r0.removeCallback(r1)
            com.bumptech.glide.load.engine.Engine$LoadStatus r0 = r1.loadStatus
            if (r0 == 0) goto L1c
            r0.cancel()
            r0 = 0
            r1.loadStatus = r0
        L1c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.cancel():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void assertNotCallingCallbacks() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isCallingCallbacks
            if (r0 != 0) goto La
            return
        La:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.assertNotCallingCallbacks():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.request.Request
    public synchronized void clear() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            r2.assertNotCallingCallbacks()     // Catch: java.lang.Throwable -> L35
            com.bumptech.glide.util.pool.StateVerifier r0 = r2.stateVerifier     // Catch: java.lang.Throwable -> L35
            r0.throwIfRecycled()     // Catch: java.lang.Throwable -> L35
            com.bumptech.glide.request.SingleRequest$Status r0 = r2.status     // Catch: java.lang.Throwable -> L35
            com.bumptech.glide.request.SingleRequest$Status r1 = com.bumptech.glide.request.SingleRequest.Status.CLEARED     // Catch: java.lang.Throwable -> L35
            if (r0 != r1) goto L16
            monitor-exit(r2)
            return
        L16:
            r2.cancel()     // Catch: java.lang.Throwable -> L35
            com.bumptech.glide.load.engine.Resource<R> r0 = r2.resource     // Catch: java.lang.Throwable -> L35
            if (r0 == 0) goto L20
            r2.releaseResource(r0)     // Catch: java.lang.Throwable -> L35
        L20:
            boolean r0 = r2.canNotifyCleared()     // Catch: java.lang.Throwable -> L35
            if (r0 == 0) goto L2f
            com.bumptech.glide.request.target.Target<R> r0 = r2.target     // Catch: java.lang.Throwable -> L35
            android.graphics.drawable.Drawable r1 = r2.getPlaceholderDrawable()     // Catch: java.lang.Throwable -> L35
            r0.onLoadCleared(r1)     // Catch: java.lang.Throwable -> L35
        L2f:
            com.bumptech.glide.request.SingleRequest$Status r0 = com.bumptech.glide.request.SingleRequest.Status.CLEARED     // Catch: java.lang.Throwable -> L35
            r2.status = r0     // Catch: java.lang.Throwable -> L35
            monitor-exit(r2)
            return
        L35:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L35
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.clear():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void releaseResource(com.bumptech.glide.load.engine.Resource<?> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.engine.Engine r0 = r1.engine
            r0.release(r2)
            r2 = 0
            r1.resource = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.releaseResource(com.bumptech.glide.load.engine.Resource):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.request.Request
    public synchronized boolean isRunning() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            com.bumptech.glide.request.SingleRequest$Status r0 = r2.status     // Catch: java.lang.Throwable -> L18
            com.bumptech.glide.request.SingleRequest$Status r1 = com.bumptech.glide.request.SingleRequest.Status.RUNNING     // Catch: java.lang.Throwable -> L18
            if (r0 == r1) goto L15
            com.bumptech.glide.request.SingleRequest$Status r0 = r2.status     // Catch: java.lang.Throwable -> L18
            com.bumptech.glide.request.SingleRequest$Status r1 = com.bumptech.glide.request.SingleRequest.Status.WAITING_FOR_SIZE     // Catch: java.lang.Throwable -> L18
            if (r0 != r1) goto L13
            goto L15
        L13:
            r0 = 0
            goto L16
        L15:
            r0 = 1
        L16:
            monitor-exit(r2)
            return r0
        L18:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L18
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.isRunning():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.request.Request
    public synchronized boolean isComplete() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            com.bumptech.glide.request.SingleRequest$Status r0 = r2.status     // Catch: java.lang.Throwable -> L11
            com.bumptech.glide.request.SingleRequest$Status r1 = com.bumptech.glide.request.SingleRequest.Status.COMPLETE     // Catch: java.lang.Throwable -> L11
            if (r0 != r1) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            monitor-exit(r2)
            return r0
        L11:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L11
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.isComplete():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.request.Request
    public synchronized boolean isResourceSet() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            boolean r0 = r1.isComplete()     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r1)
            return r0
        Lc:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.isResourceSet():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.request.Request
    public synchronized boolean isCleared() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            com.bumptech.glide.request.SingleRequest$Status r0 = r2.status     // Catch: java.lang.Throwable -> L11
            com.bumptech.glide.request.SingleRequest$Status r1 = com.bumptech.glide.request.SingleRequest.Status.CLEARED     // Catch: java.lang.Throwable -> L11
            if (r0 != r1) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            monitor-exit(r2)
            return r0
        L11:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L11
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.isCleared():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.request.Request
    public synchronized boolean isFailed() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            com.bumptech.glide.request.SingleRequest$Status r0 = r2.status     // Catch: java.lang.Throwable -> L11
            com.bumptech.glide.request.SingleRequest$Status r1 = com.bumptech.glide.request.SingleRequest.Status.FAILED     // Catch: java.lang.Throwable -> L11
            if (r0 != r1) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            monitor-exit(r2)
            return r0
        L11:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L11
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.isFailed():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private android.graphics.drawable.Drawable getErrorDrawable() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.drawable.Drawable r0 = r1.errorDrawable
            if (r0 != 0) goto L27
            com.bumptech.glide.request.BaseRequestOptions<?> r0 = r1.requestOptions
            android.graphics.drawable.Drawable r0 = r0.getErrorPlaceholder()
            r1.errorDrawable = r0
            if (r0 != 0) goto L27
            com.bumptech.glide.request.BaseRequestOptions<?> r0 = r1.requestOptions
            int r0 = r0.getErrorId()
            if (r0 <= 0) goto L27
            com.bumptech.glide.request.BaseRequestOptions<?> r0 = r1.requestOptions
            int r0 = r0.getErrorId()
            android.graphics.drawable.Drawable r0 = r1.loadDrawable(r0)
            r1.errorDrawable = r0
        L27:
            android.graphics.drawable.Drawable r0 = r1.errorDrawable
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.getErrorDrawable():android.graphics.drawable.Drawable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private android.graphics.drawable.Drawable getPlaceholderDrawable() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.drawable.Drawable r0 = r1.placeholderDrawable
            if (r0 != 0) goto L27
            com.bumptech.glide.request.BaseRequestOptions<?> r0 = r1.requestOptions
            android.graphics.drawable.Drawable r0 = r0.getPlaceholderDrawable()
            r1.placeholderDrawable = r0
            if (r0 != 0) goto L27
            com.bumptech.glide.request.BaseRequestOptions<?> r0 = r1.requestOptions
            int r0 = r0.getPlaceholderId()
            if (r0 <= 0) goto L27
            com.bumptech.glide.request.BaseRequestOptions<?> r0 = r1.requestOptions
            int r0 = r0.getPlaceholderId()
            android.graphics.drawable.Drawable r0 = r1.loadDrawable(r0)
            r1.placeholderDrawable = r0
        L27:
            android.graphics.drawable.Drawable r0 = r1.placeholderDrawable
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.getPlaceholderDrawable():android.graphics.drawable.Drawable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private android.graphics.drawable.Drawable getFallbackDrawable() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.drawable.Drawable r0 = r1.fallbackDrawable
            if (r0 != 0) goto L27
            com.bumptech.glide.request.BaseRequestOptions<?> r0 = r1.requestOptions
            android.graphics.drawable.Drawable r0 = r0.getFallbackDrawable()
            r1.fallbackDrawable = r0
            if (r0 != 0) goto L27
            com.bumptech.glide.request.BaseRequestOptions<?> r0 = r1.requestOptions
            int r0 = r0.getFallbackId()
            if (r0 <= 0) goto L27
            com.bumptech.glide.request.BaseRequestOptions<?> r0 = r1.requestOptions
            int r0 = r0.getFallbackId()
            android.graphics.drawable.Drawable r0 = r1.loadDrawable(r0)
            r1.fallbackDrawable = r0
        L27:
            android.graphics.drawable.Drawable r0 = r1.fallbackDrawable
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.getFallbackDrawable():android.graphics.drawable.Drawable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private android.graphics.drawable.Drawable loadDrawable(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.request.BaseRequestOptions<?> r0 = r2.requestOptions
            android.content.res.Resources$Theme r0 = r0.getTheme()
            if (r0 == 0) goto L14
            com.bumptech.glide.request.BaseRequestOptions<?> r0 = r2.requestOptions
            android.content.res.Resources$Theme r0 = r0.getTheme()
            goto L1a
        L14:
            android.content.Context r0 = r2.context
            android.content.res.Resources$Theme r0 = r0.getTheme()
        L1a:
            com.bumptech.glide.GlideContext r1 = r2.glideContext
            android.graphics.drawable.Drawable r3 = com.bumptech.glide.load.resource.drawable.DrawableDecoderCompat.getDrawable(r1, r3, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.loadDrawable(int):android.graphics.drawable.Drawable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private synchronized void setErrorPlaceholder() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            boolean r0 = r2.canNotifyStatusChanged()     // Catch: java.lang.Throwable -> L2b
            if (r0 != 0) goto Le
            monitor-exit(r2)
            return
        Le:
            java.lang.Object r0 = r2.model     // Catch: java.lang.Throwable -> L2b
            if (r0 != 0) goto L17
            android.graphics.drawable.Drawable r0 = r2.getFallbackDrawable()     // Catch: java.lang.Throwable -> L2b
            goto L18
        L17:
            r0 = 0
        L18:
            if (r0 != 0) goto L1e
            android.graphics.drawable.Drawable r0 = r2.getErrorDrawable()     // Catch: java.lang.Throwable -> L2b
        L1e:
            if (r0 != 0) goto L24
            android.graphics.drawable.Drawable r0 = r2.getPlaceholderDrawable()     // Catch: java.lang.Throwable -> L2b
        L24:
            com.bumptech.glide.request.target.Target<R> r1 = r2.target     // Catch: java.lang.Throwable -> L2b
            r1.onLoadFailed(r0)     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r2)
            return
        L2b:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2b
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.setErrorPlaceholder():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.request.target.SizeReadyCallback
    public synchronized void onSizeReady(int r24, int r25) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.onSizeReady(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int maybeApplySizeMultiplier(int r1, float r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != r0) goto La
            goto L10
        La:
            float r1 = (float) r1
            float r2 = r2 * r1
            int r1 = java.lang.Math.round(r2)
        L10:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.maybeApplySizeMultiplier(int, float):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean canSetResource() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.request.RequestCoordinator r0 = r1.requestCoordinator
            if (r0 == 0) goto L12
            boolean r0 = r0.canSetImage(r1)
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.canSetResource():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean canNotifyCleared() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.request.RequestCoordinator r0 = r1.requestCoordinator
            if (r0 == 0) goto L12
            boolean r0 = r0.canNotifyCleared(r1)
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.canNotifyCleared():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean canNotifyStatusChanged() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.request.RequestCoordinator r0 = r1.requestCoordinator
            if (r0 == 0) goto L12
            boolean r0 = r0.canNotifyStatusChanged(r1)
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
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.canNotifyStatusChanged():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean isFirstReadyResource() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.request.RequestCoordinator r0 = r1.requestCoordinator
            if (r0 == 0) goto L12
            boolean r0 = r0.isAnyResourceSet()
            if (r0 != 0) goto L10
            goto L12
        L10:
            r0 = 0
            goto L13
        L12:
            r0 = 1
        L13:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.isFirstReadyResource():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void notifyLoadSuccess() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.request.RequestCoordinator r0 = r1.requestCoordinator
            if (r0 == 0) goto Lc
            r0.onRequestSuccess(r1)
        Lc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.notifyLoadSuccess():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void notifyLoadFailed() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.request.RequestCoordinator r0 = r1.requestCoordinator
            if (r0 == 0) goto Lc
            r0.onRequestFailed(r1)
        Lc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.notifyLoadFailed():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.request.ResourceCallback
    public synchronized void onResourceReady(com.bumptech.glide.load.engine.Resource<?> r5, com.bumptech.glide.load.DataSource r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Expected to receive an object of "
            java.lang.String r1 = "Expected to receive a Resource<R> with an object of "
            monitor-enter(r4)
            com.bumptech.glide.util.pool.StateVerifier r2 = r4.stateVerifier     // Catch: java.lang.Throwable -> Lae
            r2.throwIfRecycled()     // Catch: java.lang.Throwable -> Lae
            r2 = 0
            r4.loadStatus = r2     // Catch: java.lang.Throwable -> Lae
            if (r5 != 0) goto L33
            com.bumptech.glide.load.engine.GlideException r5 = new com.bumptech.glide.load.engine.GlideException     // Catch: java.lang.Throwable -> Lae
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lae
            r6.<init>(r1)     // Catch: java.lang.Throwable -> Lae
            java.lang.Class<R> r0 = r4.transcodeClass     // Catch: java.lang.Throwable -> Lae
            java.lang.StringBuilder r6 = r6.append(r0)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = " inside, but instead got null."
            java.lang.StringBuilder r6 = r6.append(r0)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> Lae
            r5.<init>(r6)     // Catch: java.lang.Throwable -> Lae
            r4.onLoadFailed(r5)     // Catch: java.lang.Throwable -> Lae
            monitor-exit(r4)
            return
        L33:
            java.lang.Object r1 = r5.get()     // Catch: java.lang.Throwable -> Lae
            if (r1 == 0) goto L5a
            java.lang.Class<R> r2 = r4.transcodeClass     // Catch: java.lang.Throwable -> Lae
            java.lang.Class r3 = r1.getClass()     // Catch: java.lang.Throwable -> Lae
            boolean r2 = r2.isAssignableFrom(r3)     // Catch: java.lang.Throwable -> Lae
            if (r2 != 0) goto L46
            goto L5a
        L46:
            boolean r0 = r4.canSetResource()     // Catch: java.lang.Throwable -> Lae
            if (r0 != 0) goto L55
            r4.releaseResource(r5)     // Catch: java.lang.Throwable -> Lae
            com.bumptech.glide.request.SingleRequest$Status r5 = com.bumptech.glide.request.SingleRequest.Status.COMPLETE     // Catch: java.lang.Throwable -> Lae
            r4.status = r5     // Catch: java.lang.Throwable -> Lae
            monitor-exit(r4)
            return
        L55:
            r4.onResourceReady(r5, r1, r6)     // Catch: java.lang.Throwable -> Lae
            monitor-exit(r4)
            return
        L5a:
            r4.releaseResource(r5)     // Catch: java.lang.Throwable -> Lae
            com.bumptech.glide.load.engine.GlideException r6 = new com.bumptech.glide.load.engine.GlideException     // Catch: java.lang.Throwable -> Lae
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lae
            r2.<init>(r0)     // Catch: java.lang.Throwable -> Lae
            java.lang.Class<R> r0 = r4.transcodeClass     // Catch: java.lang.Throwable -> Lae
            java.lang.StringBuilder r0 = r2.append(r0)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r2 = " but instead got "
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.Throwable -> Lae
            if (r1 == 0) goto L77
            java.lang.Class r2 = r1.getClass()     // Catch: java.lang.Throwable -> Lae
            goto L79
        L77:
            java.lang.String r2 = ""
        L79:
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r2 = "{"
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.Throwable -> Lae
            java.lang.StringBuilder r0 = r0.append(r1)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r2 = "} inside Resource{"
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.Throwable -> Lae
            java.lang.StringBuilder r5 = r0.append(r5)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = "}."
            java.lang.StringBuilder r5 = r5.append(r0)     // Catch: java.lang.Throwable -> Lae
            if (r1 == 0) goto L9c
            java.lang.String r0 = ""
            goto L9e
        L9c:
            java.lang.String r0 = " To indicate failure return a null Resource object, rather than a Resource object containing null data."
        L9e:
            java.lang.StringBuilder r5 = r5.append(r0)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> Lae
            r6.<init>(r5)     // Catch: java.lang.Throwable -> Lae
            r4.onLoadFailed(r6)     // Catch: java.lang.Throwable -> Lae
            monitor-exit(r4)
            return
        Lae:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lae
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.onResourceReady(com.bumptech.glide.load.engine.Resource, com.bumptech.glide.load.DataSource):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private synchronized void onResourceReady(com.bumptech.glide.load.engine.Resource<R> r11, R r12, com.bumptech.glide.load.DataSource r13) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.onResourceReady(com.bumptech.glide.load.engine.Resource, java.lang.Object, com.bumptech.glide.load.DataSource):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.request.ResourceCallback
    public synchronized void onLoadFailed(com.bumptech.glide.load.engine.GlideException r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            r0 = 5
            r1.onLoadFailed(r2, r0)     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r1)
            return
        Lc:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.onLoadFailed(com.bumptech.glide.load.engine.GlideException):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private synchronized void onLoadFailed(com.bumptech.glide.load.engine.GlideException r8, int r9) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Load failed for "
            monitor-enter(r7)
            com.bumptech.glide.util.pool.StateVerifier r1 = r7.stateVerifier     // Catch: java.lang.Throwable -> La9
            r1.throwIfRecycled()     // Catch: java.lang.Throwable -> La9
            java.lang.RuntimeException r1 = r7.requestOrigin     // Catch: java.lang.Throwable -> La9
            r8.setOrigin(r1)     // Catch: java.lang.Throwable -> La9
            com.bumptech.glide.GlideContext r1 = r7.glideContext     // Catch: java.lang.Throwable -> La9
            int r1 = r1.getLogLevel()     // Catch: java.lang.Throwable -> La9
            if (r1 > r9) goto L54
            java.lang.String r9 = "Glide"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La9
            r2.<init>(r0)     // Catch: java.lang.Throwable -> La9
            java.lang.Object r0 = r7.model     // Catch: java.lang.Throwable -> La9
            java.lang.StringBuilder r0 = r2.append(r0)     // Catch: java.lang.Throwable -> La9
            java.lang.String r2 = " with size ["
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.Throwable -> La9
            int r2 = r7.width     // Catch: java.lang.Throwable -> La9
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.Throwable -> La9
            java.lang.String r2 = "x"
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.Throwable -> La9
            int r2 = r7.height     // Catch: java.lang.Throwable -> La9
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.Throwable -> La9
            java.lang.String r2 = "]"
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.Throwable -> La9
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> La9
            android.util.Log.w(r9, r0, r8)     // Catch: java.lang.Throwable -> La9
            r9 = 4
            if (r1 > r9) goto L54
            java.lang.String r9 = "Glide"
            r8.logRootCauses(r9)     // Catch: java.lang.Throwable -> La9
        L54:
            r9 = 0
            r7.loadStatus = r9     // Catch: java.lang.Throwable -> La9
            com.bumptech.glide.request.SingleRequest$Status r9 = com.bumptech.glide.request.SingleRequest.Status.FAILED     // Catch: java.lang.Throwable -> La9
            r7.status = r9     // Catch: java.lang.Throwable -> La9
            r9 = 1
            r7.isCallingCallbacks = r9     // Catch: java.lang.Throwable -> La9
            r0 = 0
            java.util.List<com.bumptech.glide.request.RequestListener<R>> r1 = r7.requestListeners     // Catch: java.lang.Throwable -> La5
            if (r1 == 0) goto L82
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> La5
            r2 = r0
        L68:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Throwable -> La5
            if (r3 == 0) goto L83
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> La5
            com.bumptech.glide.request.RequestListener r3 = (com.bumptech.glide.request.RequestListener) r3     // Catch: java.lang.Throwable -> La5
            java.lang.Object r4 = r7.model     // Catch: java.lang.Throwable -> La5
            com.bumptech.glide.request.target.Target<R> r5 = r7.target     // Catch: java.lang.Throwable -> La5
            boolean r6 = r7.isFirstReadyResource()     // Catch: java.lang.Throwable -> La5
            boolean r3 = r3.onLoadFailed(r8, r4, r5, r6)     // Catch: java.lang.Throwable -> La5
            r2 = r2 | r3
            goto L68
        L82:
            r2 = r0
        L83:
            com.bumptech.glide.request.RequestListener<R> r1 = r7.targetListener     // Catch: java.lang.Throwable -> La5
            if (r1 == 0) goto L96
            java.lang.Object r3 = r7.model     // Catch: java.lang.Throwable -> La5
            com.bumptech.glide.request.target.Target<R> r4 = r7.target     // Catch: java.lang.Throwable -> La5
            boolean r5 = r7.isFirstReadyResource()     // Catch: java.lang.Throwable -> La5
            boolean r8 = r1.onLoadFailed(r8, r3, r4, r5)     // Catch: java.lang.Throwable -> La5
            if (r8 == 0) goto L96
            goto L97
        L96:
            r9 = r0
        L97:
            r8 = r2 | r9
            if (r8 != 0) goto L9e
            r7.setErrorPlaceholder()     // Catch: java.lang.Throwable -> La5
        L9e:
            r7.isCallingCallbacks = r0     // Catch: java.lang.Throwable -> La9
            r7.notifyLoadFailed()     // Catch: java.lang.Throwable -> La9
            monitor-exit(r7)
            return
        La5:
            r8 = move-exception
            r7.isCallingCallbacks = r0     // Catch: java.lang.Throwable -> La9
            throw r8     // Catch: java.lang.Throwable -> La9
        La9:
            r8 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> La9
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.onLoadFailed(com.bumptech.glide.load.engine.GlideException, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.request.Request
    public synchronized boolean isEquivalentTo(com.bumptech.glide.request.Request r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            boolean r0 = r4 instanceof com.bumptech.glide.request.SingleRequest     // Catch: java.lang.Throwable -> L4d
            r1 = 0
            if (r0 == 0) goto L4b
            com.bumptech.glide.request.SingleRequest r4 = (com.bumptech.glide.request.SingleRequest) r4     // Catch: java.lang.Throwable -> L4d
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L4d
            int r0 = r3.overrideWidth     // Catch: java.lang.Throwable -> L48
            int r2 = r4.overrideWidth     // Catch: java.lang.Throwable -> L48
            if (r0 != r2) goto L45
            int r0 = r3.overrideHeight     // Catch: java.lang.Throwable -> L48
            int r2 = r4.overrideHeight     // Catch: java.lang.Throwable -> L48
            if (r0 != r2) goto L45
            java.lang.Object r0 = r3.model     // Catch: java.lang.Throwable -> L48
            java.lang.Object r2 = r4.model     // Catch: java.lang.Throwable -> L48
            boolean r0 = com.bumptech.glide.util.Util.bothModelsNullEquivalentOrEquals(r0, r2)     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto L45
            java.lang.Class<R> r0 = r3.transcodeClass     // Catch: java.lang.Throwable -> L48
            java.lang.Class<R> r2 = r4.transcodeClass     // Catch: java.lang.Throwable -> L48
            boolean r0 = r0.equals(r2)     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto L45
            com.bumptech.glide.request.BaseRequestOptions<?> r0 = r3.requestOptions     // Catch: java.lang.Throwable -> L48
            com.bumptech.glide.request.BaseRequestOptions<?> r2 = r4.requestOptions     // Catch: java.lang.Throwable -> L48
            boolean r0 = r0.equals(r2)     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto L45
            com.bumptech.glide.Priority r0 = r3.priority     // Catch: java.lang.Throwable -> L48
            com.bumptech.glide.Priority r2 = r4.priority     // Catch: java.lang.Throwable -> L48
            if (r0 != r2) goto L45
            boolean r0 = r3.listenerCountEquals(r4)     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto L45
            r1 = 1
        L45:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L48
            monitor-exit(r3)
            return r1
        L48:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L48
            throw r0     // Catch: java.lang.Throwable -> L4d
        L4b:
            monitor-exit(r3)
            return r1
        L4d:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L4d
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.isEquivalentTo(com.bumptech.glide.request.Request):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private synchronized boolean listenerCountEquals(com.bumptech.glide.request.SingleRequest<?> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L25
            java.util.List<com.bumptech.glide.request.RequestListener<R>> r0 = r3.requestListeners     // Catch: java.lang.Throwable -> L22
            r1 = 0
            if (r0 != 0) goto Le
            r0 = r1
            goto L12
        Le:
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L22
        L12:
            java.util.List<com.bumptech.glide.request.RequestListener<R>> r2 = r4.requestListeners     // Catch: java.lang.Throwable -> L22
            if (r2 != 0) goto L18
            r2 = r1
            goto L1c
        L18:
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L22
        L1c:
            if (r0 != r2) goto L1f
            r1 = 1
        L1f:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L22
            monitor-exit(r3)
            return r1
        L22:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L22
            throw r0     // Catch: java.lang.Throwable -> L25
        L25:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.listenerCountEquals(com.bumptech.glide.request.SingleRequest):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void logV(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r2 = r0.append(r2)
            java.lang.String r0 = " this: "
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r0 = r1.tag
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            java.lang.String r0 = "Request"
            android.util.Log.v(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.logV(java.lang.String):void");
    }
}
