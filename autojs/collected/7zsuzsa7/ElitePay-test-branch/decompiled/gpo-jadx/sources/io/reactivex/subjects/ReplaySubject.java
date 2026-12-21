package io.reactivex.subjects;

import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class ReplaySubject<T> extends Subject<T> {
    static final ReplayDisposable[] EMPTY;
    private static final Object[] EMPTY_ARRAY;
    static final ReplayDisposable[] TERMINATED;
    final ReplayBuffer<T> buffer;
    boolean done;
    final AtomicReference<ReplayDisposable<T>[]> observers;

    interface ReplayBuffer<T> {
        void add(T t);

        void addFinal(Object obj);

        boolean compareAndSet(Object obj, Object obj2);

        Object get();

        T getValue();

        T[] getValues(T[] tArr);

        void replay(ReplayDisposable<T> replayDisposable);

        int size();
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
            io.reactivex.subjects.ReplaySubject$ReplayDisposable[] r1 = new io.reactivex.subjects.ReplaySubject.ReplayDisposable[r0]
            io.reactivex.subjects.ReplaySubject.EMPTY = r1
            io.reactivex.subjects.ReplaySubject$ReplayDisposable[] r1 = new io.reactivex.subjects.ReplaySubject.ReplayDisposable[r0]
            io.reactivex.subjects.ReplaySubject.TERMINATED = r1
            java.lang.Object[] r0 = new java.lang.Object[r0]
            io.reactivex.subjects.ReplaySubject.EMPTY_ARRAY = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @io.reactivex.annotations.CheckReturnValue
    public static <T> io.reactivex.subjects.ReplaySubject<T> create() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.subjects.ReplaySubject r0 = new io.reactivex.subjects.ReplaySubject
            io.reactivex.subjects.ReplaySubject$UnboundedReplayBuffer r1 = new io.reactivex.subjects.ReplaySubject$UnboundedReplayBuffer
            r2 = 16
            r1.<init>(r2)
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.create():io.reactivex.subjects.ReplaySubject");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @io.reactivex.annotations.CheckReturnValue
    public static <T> io.reactivex.subjects.ReplaySubject<T> create(int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.subjects.ReplaySubject r0 = new io.reactivex.subjects.ReplaySubject
            io.reactivex.subjects.ReplaySubject$UnboundedReplayBuffer r1 = new io.reactivex.subjects.ReplaySubject$UnboundedReplayBuffer
            r1.<init>(r2)
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.create(int):io.reactivex.subjects.ReplaySubject");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @io.reactivex.annotations.CheckReturnValue
    public static <T> io.reactivex.subjects.ReplaySubject<T> createWithSize(int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.subjects.ReplaySubject r0 = new io.reactivex.subjects.ReplaySubject
            io.reactivex.subjects.ReplaySubject$SizeBoundReplayBuffer r1 = new io.reactivex.subjects.ReplaySubject$SizeBoundReplayBuffer
            r1.<init>(r2)
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.createWithSize(int):io.reactivex.subjects.ReplaySubject");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static <T> io.reactivex.subjects.ReplaySubject<T> createUnbounded() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.subjects.ReplaySubject r0 = new io.reactivex.subjects.ReplaySubject
            io.reactivex.subjects.ReplaySubject$SizeBoundReplayBuffer r1 = new io.reactivex.subjects.ReplaySubject$SizeBoundReplayBuffer
            r2 = 2147483647(0x7fffffff, float:NaN)
            r1.<init>(r2)
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.createUnbounded():io.reactivex.subjects.ReplaySubject");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @io.reactivex.annotations.CheckReturnValue
    public static <T> io.reactivex.subjects.ReplaySubject<T> createWithTime(long r8, java.util.concurrent.TimeUnit r10, io.reactivex.Scheduler r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.subjects.ReplaySubject r0 = new io.reactivex.subjects.ReplaySubject
            io.reactivex.subjects.ReplaySubject$SizeAndTimeBoundReplayBuffer r7 = new io.reactivex.subjects.ReplaySubject$SizeAndTimeBoundReplayBuffer
            r2 = 2147483647(0x7fffffff, float:NaN)
            r1 = r7
            r3 = r8
            r5 = r10
            r6 = r11
            r1.<init>(r2, r3, r5, r6)
            r0.<init>(r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.createWithTime(long, java.util.concurrent.TimeUnit, io.reactivex.Scheduler):io.reactivex.subjects.ReplaySubject");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @io.reactivex.annotations.CheckReturnValue
    public static <T> io.reactivex.subjects.ReplaySubject<T> createWithTimeAndSize(long r8, java.util.concurrent.TimeUnit r10, io.reactivex.Scheduler r11, int r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.subjects.ReplaySubject r0 = new io.reactivex.subjects.ReplaySubject
            io.reactivex.subjects.ReplaySubject$SizeAndTimeBoundReplayBuffer r7 = new io.reactivex.subjects.ReplaySubject$SizeAndTimeBoundReplayBuffer
            r1 = r7
            r2 = r12
            r3 = r8
            r5 = r10
            r6 = r11
            r1.<init>(r2, r3, r5, r6)
            r0.<init>(r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.createWithTimeAndSize(long, java.util.concurrent.TimeUnit, io.reactivex.Scheduler, int):io.reactivex.subjects.ReplaySubject");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    ReplaySubject(io.reactivex.subjects.ReplaySubject.ReplayBuffer<T> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.buffer = r2
            java.util.concurrent.atomic.AtomicReference r2 = new java.util.concurrent.atomic.AtomicReference
            io.reactivex.subjects.ReplaySubject$ReplayDisposable[] r0 = io.reactivex.subjects.ReplaySubject.EMPTY
            r2.<init>(r0)
            r1.observers = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.<init>(io.reactivex.subjects.ReplaySubject$ReplayBuffer):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.Observable
    protected void subscribeActual(io.reactivex.Observer<? super T> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.subjects.ReplaySubject$ReplayDisposable r0 = new io.reactivex.subjects.ReplaySubject$ReplayDisposable
            r0.<init>(r2, r1)
            r2.onSubscribe(r0)
            boolean r2 = r0.cancelled
            if (r2 != 0) goto L24
            boolean r2 = r1.add(r0)
            if (r2 == 0) goto L1f
            boolean r2 = r0.cancelled
            if (r2 == 0) goto L1f
            r1.remove(r0)
            return
        L1f:
            io.reactivex.subjects.ReplaySubject$ReplayBuffer<T> r2 = r1.buffer
            r2.replay(r0)
        L24:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.subscribeActual(io.reactivex.Observer):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.Observer
    public void onSubscribe(io.reactivex.disposables.Disposable r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.done
            if (r0 == 0) goto Lc
            r2.dispose()
        Lc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.onSubscribe(io.reactivex.disposables.Disposable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.Observer
    public void onNext(T r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 != 0) goto L12
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r0 = "onNext called with null. Null values are generally not allowed in 2.x operators and sources."
            r5.<init>(r0)
            r4.onError(r5)
            return
        L12:
            boolean r0 = r4.done
            if (r0 == 0) goto L17
            return
        L17:
            io.reactivex.subjects.ReplaySubject$ReplayBuffer<T> r0 = r4.buffer
            r0.add(r5)
            java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.ReplaySubject$ReplayDisposable<T>[]> r5 = r4.observers
            java.lang.Object r5 = r5.get()
            io.reactivex.subjects.ReplaySubject$ReplayDisposable[] r5 = (io.reactivex.subjects.ReplaySubject.ReplayDisposable[]) r5
            int r1 = r5.length
            r2 = 0
        L26:
            if (r2 >= r1) goto L30
            r3 = r5[r2]
            r0.replay(r3)
            int r2 = r2 + 1
            goto L26
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.onNext(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.Observer
    public void onError(java.lang.Throwable r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 != 0) goto Le
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r0 = "onError called with null. Null values are generally not allowed in 2.x operators and sources."
            r5.<init>(r0)
        Le:
            boolean r0 = r4.done
            if (r0 == 0) goto L16
            io.reactivex.plugins.RxJavaPlugins.onError(r5)
            return
        L16:
            r0 = 1
            r4.done = r0
            java.lang.Object r5 = io.reactivex.internal.util.NotificationLite.error(r5)
            io.reactivex.subjects.ReplaySubject$ReplayBuffer<T> r0 = r4.buffer
            r0.addFinal(r5)
            io.reactivex.subjects.ReplaySubject$ReplayDisposable[] r5 = r4.terminate(r5)
            int r1 = r5.length
            r2 = 0
        L28:
            if (r2 >= r1) goto L32
            r3 = r5[r2]
            r0.replay(r3)
            int r2 = r2 + 1
            goto L28
        L32:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.onError(java.lang.Throwable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.Observer
    public void onComplete() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5.done
            if (r0 == 0) goto La
            return
        La:
            r0 = 1
            r5.done = r0
            java.lang.Object r0 = io.reactivex.internal.util.NotificationLite.complete()
            io.reactivex.subjects.ReplaySubject$ReplayBuffer<T> r1 = r5.buffer
            r1.addFinal(r0)
            io.reactivex.subjects.ReplaySubject$ReplayDisposable[] r0 = r5.terminate(r0)
            int r2 = r0.length
            r3 = 0
        L1c:
            if (r3 >= r2) goto L26
            r4 = r0[r3]
            r1.replay(r4)
            int r3 = r3 + 1
            goto L1c
        L26:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.onComplete():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.subjects.Subject
    public boolean hasObservers() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.ReplaySubject$ReplayDisposable<T>[]> r0 = r1.observers
            java.lang.Object r0 = r0.get()
            io.reactivex.subjects.ReplaySubject$ReplayDisposable[] r0 = (io.reactivex.subjects.ReplaySubject.ReplayDisposable[]) r0
            int r0 = r0.length
            if (r0 == 0) goto L12
            r0 = 1
            goto L13
        L12:
            r0 = 0
        L13:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.hasObservers():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int observerCount() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.ReplaySubject$ReplayDisposable<T>[]> r0 = r1.observers
            java.lang.Object r0 = r0.get()
            io.reactivex.subjects.ReplaySubject$ReplayDisposable[] r0 = (io.reactivex.subjects.ReplaySubject.ReplayDisposable[]) r0
            int r0 = r0.length
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.observerCount():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.subjects.Subject
    public java.lang.Throwable getThrowable() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.subjects.ReplaySubject$ReplayBuffer<T> r0 = r2.buffer
            java.lang.Object r0 = r0.get()
            boolean r1 = io.reactivex.internal.util.NotificationLite.isError(r0)
            if (r1 == 0) goto L16
            java.lang.Throwable r0 = io.reactivex.internal.util.NotificationLite.getError(r0)
            return r0
        L16:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.getThrowable():java.lang.Throwable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public T getValue() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.subjects.ReplaySubject$ReplayBuffer<T> r0 = r1.buffer
            java.lang.Object r0 = r0.getValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.getValue():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.Object[] getValues() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object[] r0 = io.reactivex.subjects.ReplaySubject.EMPTY_ARRAY
            r1 = r0
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            java.lang.Object[] r1 = r2.getValues(r1)
            if (r1 != r0) goto L14
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            return r0
        L14:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.getValues():java.lang.Object[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public T[] getValues(T[] r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.subjects.ReplaySubject$ReplayBuffer<T> r0 = r1.buffer
            java.lang.Object[] r2 = r0.getValues(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.getValues(java.lang.Object[]):java.lang.Object[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.subjects.Subject
    public boolean hasComplete() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.subjects.ReplaySubject$ReplayBuffer<T> r0 = r1.buffer
            java.lang.Object r0 = r0.get()
            boolean r0 = io.reactivex.internal.util.NotificationLite.isComplete(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.hasComplete():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.subjects.Subject
    public boolean hasThrowable() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.subjects.ReplaySubject$ReplayBuffer<T> r0 = r1.buffer
            java.lang.Object r0 = r0.get()
            boolean r0 = io.reactivex.internal.util.NotificationLite.isError(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.hasThrowable():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean hasValue() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.subjects.ReplaySubject$ReplayBuffer<T> r0 = r1.buffer
            int r0 = r0.size()
            if (r0 == 0) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = 0
        L10:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.hasValue():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int size() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.subjects.ReplaySubject$ReplayBuffer<T> r0 = r1.buffer
            int r0 = r0.size()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.size():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean add(io.reactivex.subjects.ReplaySubject.ReplayDisposable<T> r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.ReplaySubject$ReplayDisposable<T>[]> r0 = r4.observers
            java.lang.Object r0 = r0.get()
            io.reactivex.subjects.ReplaySubject$ReplayDisposable[] r0 = (io.reactivex.subjects.ReplaySubject.ReplayDisposable[]) r0
            io.reactivex.subjects.ReplaySubject$ReplayDisposable[] r1 = io.reactivex.subjects.ReplaySubject.TERMINATED
            r2 = 0
            if (r0 != r1) goto L13
            return r2
        L13:
            int r1 = r0.length
            int r3 = r1 + 1
            io.reactivex.subjects.ReplaySubject$ReplayDisposable[] r3 = new io.reactivex.subjects.ReplaySubject.ReplayDisposable[r3]
            java.lang.System.arraycopy(r0, r2, r3, r2, r1)
            r3[r1] = r5
            java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.ReplaySubject$ReplayDisposable<T>[]> r1 = r4.observers
            boolean r0 = android.view.LifecycleKt$$ExternalSyntheticBackportWithForwarding0.m(r1, r0, r3)
            if (r0 == 0) goto L5
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.add(io.reactivex.subjects.ReplaySubject$ReplayDisposable):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void remove(io.reactivex.subjects.ReplaySubject.ReplayDisposable<T> r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.ReplaySubject$ReplayDisposable<T>[]> r0 = r6.observers
            java.lang.Object r0 = r0.get()
            io.reactivex.subjects.ReplaySubject$ReplayDisposable[] r0 = (io.reactivex.subjects.ReplaySubject.ReplayDisposable[]) r0
            io.reactivex.subjects.ReplaySubject$ReplayDisposable[] r1 = io.reactivex.subjects.ReplaySubject.TERMINATED
            if (r0 == r1) goto L44
            io.reactivex.subjects.ReplaySubject$ReplayDisposable[] r1 = io.reactivex.subjects.ReplaySubject.EMPTY
            if (r0 != r1) goto L16
            goto L44
        L16:
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L19:
            if (r3 >= r1) goto L23
            r4 = r0[r3]
            if (r4 != r7) goto L20
            goto L24
        L20:
            int r3 = r3 + 1
            goto L19
        L23:
            r3 = -1
        L24:
            if (r3 >= 0) goto L27
            return
        L27:
            r4 = 1
            if (r1 != r4) goto L2d
            io.reactivex.subjects.ReplaySubject$ReplayDisposable[] r1 = io.reactivex.subjects.ReplaySubject.EMPTY
            goto L3c
        L2d:
            int r5 = r1 + (-1)
            io.reactivex.subjects.ReplaySubject$ReplayDisposable[] r5 = new io.reactivex.subjects.ReplaySubject.ReplayDisposable[r5]
            java.lang.System.arraycopy(r0, r2, r5, r2, r3)
            int r2 = r3 + 1
            int r1 = r1 - r3
            int r1 = r1 - r4
            java.lang.System.arraycopy(r0, r2, r5, r3, r1)
            r1 = r5
        L3c:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.ReplaySubject$ReplayDisposable<T>[]> r2 = r6.observers
            boolean r0 = android.view.LifecycleKt$$ExternalSyntheticBackportWithForwarding0.m(r2, r0, r1)
            if (r0 == 0) goto L5
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.remove(io.reactivex.subjects.ReplaySubject$ReplayDisposable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    io.reactivex.subjects.ReplaySubject.ReplayDisposable<T>[] terminate(java.lang.Object r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.subjects.ReplaySubject$ReplayBuffer<T> r0 = r2.buffer
            r1 = 0
            boolean r3 = r0.compareAndSet(r1, r3)
            if (r3 == 0) goto L19
            java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.ReplaySubject$ReplayDisposable<T>[]> r3 = r2.observers
            io.reactivex.subjects.ReplaySubject$ReplayDisposable[] r0 = io.reactivex.subjects.ReplaySubject.TERMINATED
            java.lang.Object r3 = r3.getAndSet(r0)
            io.reactivex.subjects.ReplaySubject$ReplayDisposable[] r3 = (io.reactivex.subjects.ReplaySubject.ReplayDisposable[]) r3
            return r3
        L19:
            io.reactivex.subjects.ReplaySubject$ReplayDisposable[] r3 = io.reactivex.subjects.ReplaySubject.TERMINATED
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.terminate(java.lang.Object):io.reactivex.subjects.ReplaySubject$ReplayDisposable[]");
    }

    static final class ReplayDisposable<T> extends AtomicInteger implements Disposable {
        private static final long serialVersionUID = 466549804534799122L;
        final Observer<? super T> actual;
        volatile boolean cancelled;
        Object index;
        final ReplaySubject<T> state;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        ReplayDisposable(io.reactivex.Observer<? super T> r2, io.reactivex.subjects.ReplaySubject<T> r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.actual = r2
                r1.state = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.ReplayDisposable.<init>(io.reactivex.Observer, io.reactivex.subjects.ReplaySubject):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.cancelled
                if (r0 != 0) goto L11
                r0 = 1
                r1.cancelled = r0
                io.reactivex.subjects.ReplaySubject<T> r0 = r1.state
                r0.remove(r1)
            L11:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.ReplayDisposable.dispose():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.cancelled
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.ReplayDisposable.isDisposed():boolean");
        }
    }

    static final class UnboundedReplayBuffer<T> extends AtomicReference<Object> implements ReplayBuffer<T> {
        private static final long serialVersionUID = -733876083048047795L;
        final List<Object> buffer;
        volatile boolean done;
        volatile int size;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        UnboundedReplayBuffer(int r3) {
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
                java.lang.String r1 = "capacityHint"
                int r3 = io.reactivex.internal.functions.ObjectHelper.verifyPositive(r3, r1)
                r0.<init>(r3)
                r2.buffer = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.UnboundedReplayBuffer.<init>(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void add(T r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<java.lang.Object> r0 = r1.buffer
                r0.add(r2)
                int r2 = r1.size
                int r2 = r2 + 1
                r1.size = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.UnboundedReplayBuffer.add(java.lang.Object):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void addFinal(java.lang.Object r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<java.lang.Object> r0 = r1.buffer
                r0.add(r2)
                int r2 = r1.size
                r0 = 1
                int r2 = r2 + r0
                r1.size = r2
                r1.done = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.UnboundedReplayBuffer.addFinal(java.lang.Object):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public T getValue() {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r5.size
                r1 = 0
                if (r0 == 0) goto L2b
                java.util.List<java.lang.Object> r2 = r5.buffer
                int r3 = r0 + (-1)
                java.lang.Object r3 = r2.get(r3)
                boolean r4 = io.reactivex.internal.util.NotificationLite.isComplete(r3)
                if (r4 != 0) goto L20
                boolean r4 = io.reactivex.internal.util.NotificationLite.isError(r3)
                if (r4 == 0) goto L1f
                goto L20
            L1f:
                return r3
            L20:
                r3 = 1
                if (r0 != r3) goto L24
                return r1
            L24:
                int r0 = r0 + (-2)
                java.lang.Object r0 = r2.get(r0)
                return r0
            L2b:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.UnboundedReplayBuffer.getValue():java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public T[] getValues(T[] r7) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r6.size
                r1 = 0
                r2 = 0
                if (r0 != 0) goto L11
                int r0 = r7.length
                if (r0 == 0) goto L10
                r7[r2] = r1
            L10:
                return r7
            L11:
                java.util.List<java.lang.Object> r3 = r6.buffer
                int r4 = r0 + (-1)
                java.lang.Object r4 = r3.get(r4)
                boolean r5 = io.reactivex.internal.util.NotificationLite.isComplete(r4)
                if (r5 != 0) goto L25
                boolean r4 = io.reactivex.internal.util.NotificationLite.isError(r4)
                if (r4 == 0) goto L2f
            L25:
                int r0 = r0 + (-1)
                if (r0 != 0) goto L2f
                int r0 = r7.length
                if (r0 == 0) goto L2e
                r7[r2] = r1
            L2e:
                return r7
            L2f:
                int r4 = r7.length
                if (r4 >= r0) goto L42
                java.lang.Class r7 = r7.getClass()
                java.lang.Class r7 = r7.getComponentType()
                java.lang.Object r7 = java.lang.reflect.Array.newInstance(r7, r0)
                java.lang.Object[] r7 = (java.lang.Object[]) r7
                java.lang.Object[] r7 = (java.lang.Object[]) r7
            L42:
                if (r2 >= r0) goto L4d
                java.lang.Object r4 = r3.get(r2)
                r7[r2] = r4
                int r2 = r2 + 1
                goto L42
            L4d:
                int r2 = r7.length
                if (r2 <= r0) goto L52
                r7[r0] = r1
            L52:
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.UnboundedReplayBuffer.getValues(java.lang.Object[]):java.lang.Object[]");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void replay(io.reactivex.subjects.ReplaySubject.ReplayDisposable<T> r10) {
            /*
                r9 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r10.getAndIncrement()
                if (r0 == 0) goto Lc
                return
            Lc:
                java.util.List<java.lang.Object> r0 = r9.buffer
                io.reactivex.Observer<? super T> r1 = r10.actual
                java.lang.Object r2 = r10.index
                java.lang.Integer r2 = (java.lang.Integer) r2
                r3 = 1
                if (r2 == 0) goto L1c
                int r2 = r2.intValue()
                goto L23
            L1c:
                r2 = 0
                java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
                r10.index = r4
            L23:
                r4 = r3
            L24:
                boolean r5 = r10.cancelled
                r6 = 0
                if (r5 == 0) goto L2c
                r10.index = r6
                return
            L2c:
                int r5 = r9.size
            L2e:
                if (r5 == r2) goto L63
                boolean r7 = r10.cancelled
                if (r7 == 0) goto L37
                r10.index = r6
                return
            L37:
                java.lang.Object r7 = r0.get(r2)
                boolean r8 = r9.done
                if (r8 == 0) goto L5d
                int r8 = r2 + 1
                if (r8 != r5) goto L5d
                int r5 = r9.size
                if (r8 != r5) goto L5d
                boolean r0 = io.reactivex.internal.util.NotificationLite.isComplete(r7)
                if (r0 == 0) goto L51
                r1.onComplete()
                goto L58
            L51:
                java.lang.Throwable r0 = io.reactivex.internal.util.NotificationLite.getError(r7)
                r1.onError(r0)
            L58:
                r10.index = r6
                r10.cancelled = r3
                return
            L5d:
                r1.onNext(r7)
                int r2 = r2 + 1
                goto L2e
            L63:
                int r5 = r9.size
                if (r2 == r5) goto L68
                goto L24
            L68:
                java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
                r10.index = r5
                int r4 = -r4
                int r4 = r10.addAndGet(r4)
                if (r4 != 0) goto L24
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.UnboundedReplayBuffer.replay(io.reactivex.subjects.ReplaySubject$ReplayDisposable):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public int size() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r4.size
                if (r0 == 0) goto L20
                java.util.List<java.lang.Object> r1 = r4.buffer
                int r2 = r0 + (-1)
                java.lang.Object r1 = r1.get(r2)
                boolean r3 = io.reactivex.internal.util.NotificationLite.isComplete(r1)
                if (r3 != 0) goto L1f
                boolean r1 = io.reactivex.internal.util.NotificationLite.isError(r1)
                if (r1 == 0) goto L1e
                goto L1f
            L1e:
                return r0
            L1f:
                return r2
            L20:
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.UnboundedReplayBuffer.size():int");
        }
    }

    static final class Node<T> extends AtomicReference<Node<T>> {
        private static final long serialVersionUID = 6404226426336033100L;
        final T value;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Node(T r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.value = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.Node.<init>(java.lang.Object):void");
        }
    }

    static final class TimedNode<T> extends AtomicReference<TimedNode<T>> {
        private static final long serialVersionUID = 6404226426336033100L;
        final long time;
        final T value;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        TimedNode(T r2, long r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.value = r2
                r1.time = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.TimedNode.<init>(java.lang.Object, long):void");
        }
    }

    static final class SizeBoundReplayBuffer<T> extends AtomicReference<Object> implements ReplayBuffer<T> {
        private static final long serialVersionUID = 1107649250281456395L;
        volatile boolean done;
        volatile Node<Object> head;
        final int maxSize;
        int size;
        Node<Object> tail;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        SizeBoundReplayBuffer(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                java.lang.String r0 = "maxSize"
                int r2 = io.reactivex.internal.functions.ObjectHelper.verifyPositive(r2, r0)
                r1.maxSize = r2
                io.reactivex.subjects.ReplaySubject$Node r2 = new io.reactivex.subjects.ReplaySubject$Node
                r0 = 0
                r2.<init>(r0)
                r1.tail = r2
                r1.head = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.SizeBoundReplayBuffer.<init>(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void trim() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r2.size
                int r1 = r2.maxSize
                if (r0 <= r1) goto L19
                int r0 = r0 + (-1)
                r2.size = r0
                io.reactivex.subjects.ReplaySubject$Node<java.lang.Object> r0 = r2.head
                java.lang.Object r0 = r0.get()
                io.reactivex.subjects.ReplaySubject$Node r0 = (io.reactivex.subjects.ReplaySubject.Node) r0
                r2.head = r0
            L19:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.SizeBoundReplayBuffer.trim():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void add(T r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.subjects.ReplaySubject$Node r0 = new io.reactivex.subjects.ReplaySubject$Node
                r0.<init>(r3)
                io.reactivex.subjects.ReplaySubject$Node<java.lang.Object> r3 = r2.tail
                r2.tail = r0
                int r1 = r2.size
                int r1 = r1 + 1
                r2.size = r1
                r3.set(r0)
                r2.trim()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.SizeBoundReplayBuffer.add(java.lang.Object):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void addFinal(java.lang.Object r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.subjects.ReplaySubject$Node r0 = new io.reactivex.subjects.ReplaySubject$Node
                r0.<init>(r4)
                io.reactivex.subjects.ReplaySubject$Node<java.lang.Object> r4 = r3.tail
                r3.tail = r0
                int r1 = r3.size
                r2 = 1
                int r1 = r1 + r2
                r3.size = r1
                r4.lazySet(r0)
                r3.done = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.SizeBoundReplayBuffer.addFinal(java.lang.Object):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public T getValue() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.subjects.ReplaySubject$Node<java.lang.Object> r0 = r4.head
                r1 = 0
                r2 = r1
            L9:
                java.lang.Object r3 = r0.get()
                io.reactivex.subjects.ReplaySubject$Node r3 = (io.reactivex.subjects.ReplaySubject.Node) r3
                if (r3 != 0) goto L27
                T r0 = r0.value
                if (r0 != 0) goto L16
                return r1
            L16:
                boolean r1 = io.reactivex.internal.util.NotificationLite.isComplete(r0)
                if (r1 != 0) goto L24
                boolean r1 = io.reactivex.internal.util.NotificationLite.isError(r0)
                if (r1 == 0) goto L23
                goto L24
            L23:
                return r0
            L24:
                T r0 = r2.value
                return r0
            L27:
                r2 = r0
                r0 = r3
                goto L9
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.SizeBoundReplayBuffer.getValue():java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public T[] getValues(T[] r6) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.subjects.ReplaySubject$Node<java.lang.Object> r0 = r5.head
                int r1 = r5.size()
                r2 = 0
                r3 = 0
                if (r1 != 0) goto L15
                int r0 = r6.length
                if (r0 == 0) goto L3c
                r6[r3] = r2
                goto L3c
            L15:
                int r4 = r6.length
                if (r4 >= r1) goto L28
                java.lang.Class r6 = r6.getClass()
                java.lang.Class r6 = r6.getComponentType()
                java.lang.Object r6 = java.lang.reflect.Array.newInstance(r6, r1)
                java.lang.Object[] r6 = (java.lang.Object[]) r6
                java.lang.Object[] r6 = (java.lang.Object[]) r6
            L28:
                if (r3 == r1) goto L37
                java.lang.Object r0 = r0.get()
                io.reactivex.subjects.ReplaySubject$Node r0 = (io.reactivex.subjects.ReplaySubject.Node) r0
                T r4 = r0.value
                r6[r3] = r4
                int r3 = r3 + 1
                goto L28
            L37:
                int r0 = r6.length
                if (r0 <= r1) goto L3c
                r6[r1] = r2
            L3c:
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.SizeBoundReplayBuffer.getValues(java.lang.Object[]):java.lang.Object[]");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void replay(io.reactivex.subjects.ReplaySubject.ReplayDisposable<T> r8) {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r8.getAndIncrement()
                if (r0 == 0) goto Lc
                return
            Lc:
                io.reactivex.Observer<? super T> r0 = r8.actual
                java.lang.Object r1 = r8.index
                io.reactivex.subjects.ReplaySubject$Node r1 = (io.reactivex.subjects.ReplaySubject.Node) r1
                r2 = 1
                if (r1 != 0) goto L17
                io.reactivex.subjects.ReplaySubject$Node<java.lang.Object> r1 = r7.head
            L17:
                r3 = r2
            L18:
                boolean r4 = r8.cancelled
                r5 = 0
                if (r4 == 0) goto L20
                r8.index = r5
                return
            L20:
                java.lang.Object r4 = r1.get()
                io.reactivex.subjects.ReplaySubject$Node r4 = (io.reactivex.subjects.ReplaySubject.Node) r4
                if (r4 != 0) goto L39
                java.lang.Object r4 = r1.get()
                if (r4 == 0) goto L2f
                goto L18
            L2f:
                r8.index = r1
                int r3 = -r3
                int r3 = r8.addAndGet(r3)
                if (r3 != 0) goto L18
                return
            L39:
                T r1 = r4.value
                boolean r6 = r7.done
                if (r6 == 0) goto L5b
                java.lang.Object r6 = r4.get()
                if (r6 != 0) goto L5b
                boolean r3 = io.reactivex.internal.util.NotificationLite.isComplete(r1)
                if (r3 == 0) goto L4f
                r0.onComplete()
                goto L56
            L4f:
                java.lang.Throwable r1 = io.reactivex.internal.util.NotificationLite.getError(r1)
                r0.onError(r1)
            L56:
                r8.index = r5
                r8.cancelled = r2
                return
            L5b:
                r0.onNext(r1)
                r1 = r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.SizeBoundReplayBuffer.replay(io.reactivex.subjects.ReplaySubject$ReplayDisposable):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public int size() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.subjects.ReplaySubject$Node<java.lang.Object> r0 = r3.head
                r1 = 0
            L8:
                r2 = 2147483647(0x7fffffff, float:NaN)
                if (r1 == r2) goto L2a
                java.lang.Object r2 = r0.get()
                io.reactivex.subjects.ReplaySubject$Node r2 = (io.reactivex.subjects.ReplaySubject.Node) r2
                if (r2 != 0) goto L26
                T r0 = r0.value
                boolean r2 = io.reactivex.internal.util.NotificationLite.isComplete(r0)
                if (r2 != 0) goto L23
                boolean r0 = io.reactivex.internal.util.NotificationLite.isError(r0)
                if (r0 == 0) goto L2a
            L23:
                int r1 = r1 + (-1)
                goto L2a
            L26:
                int r1 = r1 + 1
                r0 = r2
                goto L8
            L2a:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.SizeBoundReplayBuffer.size():int");
        }
    }

    static final class SizeAndTimeBoundReplayBuffer<T> extends AtomicReference<Object> implements ReplayBuffer<T> {
        private static final long serialVersionUID = -8056260896137901749L;
        volatile boolean done;
        volatile TimedNode<Object> head;
        final long maxAge;
        final int maxSize;
        final Scheduler scheduler;
        int size;
        TimedNode<Object> tail;
        final TimeUnit unit;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        SizeAndTimeBoundReplayBuffer(int r2, long r3, java.util.concurrent.TimeUnit r5, io.reactivex.Scheduler r6) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                java.lang.String r0 = "maxSize"
                int r2 = io.reactivex.internal.functions.ObjectHelper.verifyPositive(r2, r0)
                r1.maxSize = r2
                java.lang.String r2 = "maxAge"
                long r2 = io.reactivex.internal.functions.ObjectHelper.verifyPositive(r3, r2)
                r1.maxAge = r2
                java.lang.String r2 = "unit is null"
                java.lang.Object r2 = io.reactivex.internal.functions.ObjectHelper.requireNonNull(r5, r2)
                java.util.concurrent.TimeUnit r2 = (java.util.concurrent.TimeUnit) r2
                r1.unit = r2
                java.lang.String r2 = "scheduler is null"
                java.lang.Object r2 = io.reactivex.internal.functions.ObjectHelper.requireNonNull(r6, r2)
                io.reactivex.Scheduler r2 = (io.reactivex.Scheduler) r2
                r1.scheduler = r2
                io.reactivex.subjects.ReplaySubject$TimedNode r2 = new io.reactivex.subjects.ReplaySubject$TimedNode
                r3 = 0
                r4 = 0
                r2.<init>(r3, r4)
                r1.tail = r2
                r1.head = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.SizeAndTimeBoundReplayBuffer.<init>(int, long, java.util.concurrent.TimeUnit, io.reactivex.Scheduler):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void trim() {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r6.size
                int r1 = r6.maxSize
                if (r0 <= r1) goto L19
                int r0 = r0 + (-1)
                r6.size = r0
                io.reactivex.subjects.ReplaySubject$TimedNode<java.lang.Object> r0 = r6.head
                java.lang.Object r0 = r0.get()
                io.reactivex.subjects.ReplaySubject$TimedNode r0 = (io.reactivex.subjects.ReplaySubject.TimedNode) r0
                r6.head = r0
            L19:
                io.reactivex.Scheduler r0 = r6.scheduler
                java.util.concurrent.TimeUnit r1 = r6.unit
                long r0 = r0.now(r1)
                long r2 = r6.maxAge
                long r0 = r0 - r2
                io.reactivex.subjects.ReplaySubject$TimedNode<java.lang.Object> r2 = r6.head
            L26:
                java.lang.Object r3 = r2.get()
                io.reactivex.subjects.ReplaySubject$TimedNode r3 = (io.reactivex.subjects.ReplaySubject.TimedNode) r3
                if (r3 != 0) goto L31
                r6.head = r2
                goto L39
            L31:
                long r4 = r3.time
                int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r4 <= 0) goto L3a
                r6.head = r2
            L39:
                return
            L3a:
                r2 = r3
                goto L26
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.SizeAndTimeBoundReplayBuffer.trim():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void trimFinal() {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.Scheduler r0 = r6.scheduler
                java.util.concurrent.TimeUnit r1 = r6.unit
                long r0 = r0.now(r1)
                long r2 = r6.maxAge
                long r0 = r0 - r2
                io.reactivex.subjects.ReplaySubject$TimedNode<java.lang.Object> r2 = r6.head
            L12:
                java.lang.Object r3 = r2.get()
                io.reactivex.subjects.ReplaySubject$TimedNode r3 = (io.reactivex.subjects.ReplaySubject.TimedNode) r3
                java.lang.Object r4 = r3.get()
                if (r4 != 0) goto L21
                r6.head = r2
                goto L29
            L21:
                long r4 = r3.time
                int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r4 <= 0) goto L2a
                r6.head = r2
            L29:
                return
            L2a:
                r2 = r3
                goto L12
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.SizeAndTimeBoundReplayBuffer.trimFinal():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void add(T r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.subjects.ReplaySubject$TimedNode r0 = new io.reactivex.subjects.ReplaySubject$TimedNode
                io.reactivex.Scheduler r1 = r3.scheduler
                java.util.concurrent.TimeUnit r2 = r3.unit
                long r1 = r1.now(r2)
                r0.<init>(r4, r1)
                io.reactivex.subjects.ReplaySubject$TimedNode<java.lang.Object> r4 = r3.tail
                r3.tail = r0
                int r1 = r3.size
                int r1 = r1 + 1
                r3.size = r1
                r4.set(r0)
                r3.trim()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.SizeAndTimeBoundReplayBuffer.add(java.lang.Object):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void addFinal(java.lang.Object r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.subjects.ReplaySubject$TimedNode r0 = new io.reactivex.subjects.ReplaySubject$TimedNode
                r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r0.<init>(r4, r1)
                io.reactivex.subjects.ReplaySubject$TimedNode<java.lang.Object> r4 = r3.tail
                r3.tail = r0
                int r1 = r3.size
                r2 = 1
                int r1 = r1 + r2
                r3.size = r1
                r4.lazySet(r0)
                r3.trimFinal()
                r3.done = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.SizeAndTimeBoundReplayBuffer.addFinal(java.lang.Object):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public T getValue() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.subjects.ReplaySubject$TimedNode<java.lang.Object> r0 = r4.head
                r1 = 0
                r2 = r1
            L9:
                java.lang.Object r3 = r0.get()
                io.reactivex.subjects.ReplaySubject$TimedNode r3 = (io.reactivex.subjects.ReplaySubject.TimedNode) r3
                if (r3 != 0) goto L27
                T r0 = r0.value
                if (r0 != 0) goto L16
                return r1
            L16:
                boolean r1 = io.reactivex.internal.util.NotificationLite.isComplete(r0)
                if (r1 != 0) goto L24
                boolean r1 = io.reactivex.internal.util.NotificationLite.isError(r0)
                if (r1 == 0) goto L23
                goto L24
            L23:
                return r0
            L24:
                T r0 = r2.value
                return r0
            L27:
                r2 = r0
                r0 = r3
                goto L9
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.SizeAndTimeBoundReplayBuffer.getValue():java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        io.reactivex.subjects.ReplaySubject.TimedNode<java.lang.Object> getHead() {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.subjects.ReplaySubject$TimedNode<java.lang.Object> r0 = r7.head
                io.reactivex.Scheduler r1 = r7.scheduler
                java.util.concurrent.TimeUnit r2 = r7.unit
                long r1 = r1.now(r2)
                long r3 = r7.maxAge
                long r1 = r1 - r3
                java.lang.Object r3 = r0.get()
                io.reactivex.subjects.ReplaySubject$TimedNode r3 = (io.reactivex.subjects.ReplaySubject.TimedNode) r3
            L18:
                r6 = r3
                r3 = r0
                r0 = r6
                if (r0 == 0) goto L2b
                long r4 = r0.time
                int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                if (r4 <= 0) goto L24
                goto L2b
            L24:
                java.lang.Object r3 = r0.get()
                io.reactivex.subjects.ReplaySubject$TimedNode r3 = (io.reactivex.subjects.ReplaySubject.TimedNode) r3
                goto L18
            L2b:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.SizeAndTimeBoundReplayBuffer.getHead():io.reactivex.subjects.ReplaySubject$TimedNode");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public T[] getValues(T[] r6) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.subjects.ReplaySubject$TimedNode r0 = r5.getHead()
                int r1 = r5.size(r0)
                r2 = 0
                r3 = 0
                if (r1 != 0) goto L17
                int r0 = r6.length
                if (r0 == 0) goto L3e
                r6[r3] = r2
                goto L3e
            L17:
                int r4 = r6.length
                if (r4 >= r1) goto L2a
                java.lang.Class r6 = r6.getClass()
                java.lang.Class r6 = r6.getComponentType()
                java.lang.Object r6 = java.lang.reflect.Array.newInstance(r6, r1)
                java.lang.Object[] r6 = (java.lang.Object[]) r6
                java.lang.Object[] r6 = (java.lang.Object[]) r6
            L2a:
                if (r3 == r1) goto L39
                java.lang.Object r0 = r0.get()
                io.reactivex.subjects.ReplaySubject$TimedNode r0 = (io.reactivex.subjects.ReplaySubject.TimedNode) r0
                T r4 = r0.value
                r6[r3] = r4
                int r3 = r3 + 1
                goto L2a
            L39:
                int r0 = r6.length
                if (r0 <= r1) goto L3e
                r6[r1] = r2
            L3e:
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.SizeAndTimeBoundReplayBuffer.getValues(java.lang.Object[]):java.lang.Object[]");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void replay(io.reactivex.subjects.ReplaySubject.ReplayDisposable<T> r8) {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r8.getAndIncrement()
                if (r0 == 0) goto Lc
                return
            Lc:
                io.reactivex.Observer<? super T> r0 = r8.actual
                java.lang.Object r1 = r8.index
                io.reactivex.subjects.ReplaySubject$TimedNode r1 = (io.reactivex.subjects.ReplaySubject.TimedNode) r1
                r2 = 1
                if (r1 != 0) goto L19
                io.reactivex.subjects.ReplaySubject$TimedNode r1 = r7.getHead()
            L19:
                r3 = r2
            L1a:
                boolean r4 = r8.cancelled
                r5 = 0
                if (r4 == 0) goto L22
                r8.index = r5
                return
            L22:
                boolean r4 = r8.cancelled
                if (r4 == 0) goto L29
                r8.index = r5
                return
            L29:
                java.lang.Object r4 = r1.get()
                io.reactivex.subjects.ReplaySubject$TimedNode r4 = (io.reactivex.subjects.ReplaySubject.TimedNode) r4
                if (r4 != 0) goto L42
                java.lang.Object r4 = r1.get()
                if (r4 == 0) goto L38
                goto L1a
            L38:
                r8.index = r1
                int r3 = -r3
                int r3 = r8.addAndGet(r3)
                if (r3 != 0) goto L1a
                return
            L42:
                T r1 = r4.value
                boolean r6 = r7.done
                if (r6 == 0) goto L64
                java.lang.Object r6 = r4.get()
                if (r6 != 0) goto L64
                boolean r3 = io.reactivex.internal.util.NotificationLite.isComplete(r1)
                if (r3 == 0) goto L58
                r0.onComplete()
                goto L5f
            L58:
                java.lang.Throwable r1 = io.reactivex.internal.util.NotificationLite.getError(r1)
                r0.onError(r1)
            L5f:
                r8.index = r5
                r8.cancelled = r2
                return
            L64:
                r0.onNext(r1)
                r1 = r4
                goto L22
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.SizeAndTimeBoundReplayBuffer.replay(io.reactivex.subjects.ReplaySubject$ReplayDisposable):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public int size() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.subjects.ReplaySubject$TimedNode r0 = r1.getHead()
                int r0 = r1.size(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.SizeAndTimeBoundReplayBuffer.size():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        int size(io.reactivex.subjects.ReplaySubject.TimedNode<java.lang.Object> r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
            L6:
                r1 = 2147483647(0x7fffffff, float:NaN)
                if (r0 == r1) goto L28
                java.lang.Object r1 = r3.get()
                io.reactivex.subjects.ReplaySubject$TimedNode r1 = (io.reactivex.subjects.ReplaySubject.TimedNode) r1
                if (r1 != 0) goto L24
                T r3 = r3.value
                boolean r1 = io.reactivex.internal.util.NotificationLite.isComplete(r3)
                if (r1 != 0) goto L21
                boolean r3 = io.reactivex.internal.util.NotificationLite.isError(r3)
                if (r3 == 0) goto L28
            L21:
                int r0 = r0 + (-1)
                goto L28
            L24:
                int r0 = r0 + 1
                r3 = r1
                goto L6
            L28:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.SizeAndTimeBoundReplayBuffer.size(io.reactivex.subjects.ReplaySubject$TimedNode):int");
        }
    }
}
