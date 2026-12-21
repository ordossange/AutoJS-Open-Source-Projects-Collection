package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class ObservableSequenceEqualSingle<T> extends Single<Boolean> implements FuseToObservable<Boolean> {
    final int bufferSize;
    final BiPredicate<? super T, ? super T> comparer;
    final ObservableSource<? extends T> first;
    final ObservableSource<? extends T> second;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ObservableSequenceEqualSingle(io.reactivex.ObservableSource<? extends T> r2, io.reactivex.ObservableSource<? extends T> r3, io.reactivex.functions.BiPredicate<? super T, ? super T> r4, int r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.first = r2
            r1.second = r3
            r1.comparer = r4
            r1.bufferSize = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle.<init>(io.reactivex.ObservableSource, io.reactivex.ObservableSource, io.reactivex.functions.BiPredicate, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.Single
    public void subscribeActual(io.reactivex.SingleObserver<? super java.lang.Boolean> r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle$EqualCoordinator r6 = new io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle$EqualCoordinator
            int r2 = r7.bufferSize
            io.reactivex.ObservableSource<? extends T> r3 = r7.first
            io.reactivex.ObservableSource<? extends T> r4 = r7.second
            io.reactivex.functions.BiPredicate<? super T, ? super T> r5 = r7.comparer
            r0 = r6
            r1 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r8.onSubscribe(r6)
            r6.subscribe()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle.subscribeActual(io.reactivex.SingleObserver):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.internal.fuseable.FuseToObservable
    public io.reactivex.Observable<java.lang.Boolean> fuseToObservable() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.internal.operators.observable.ObservableSequenceEqual r0 = new io.reactivex.internal.operators.observable.ObservableSequenceEqual
            io.reactivex.ObservableSource<? extends T> r1 = r5.first
            io.reactivex.ObservableSource<? extends T> r2 = r5.second
            io.reactivex.functions.BiPredicate<? super T, ? super T> r3 = r5.comparer
            int r4 = r5.bufferSize
            r0.<init>(r1, r2, r3, r4)
            io.reactivex.Observable r0 = io.reactivex.plugins.RxJavaPlugins.onAssembly(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle.fuseToObservable():io.reactivex.Observable");
    }

    static final class EqualCoordinator<T> extends AtomicInteger implements Disposable {
        private static final long serialVersionUID = -6178010334400373240L;
        final SingleObserver<? super Boolean> actual;
        volatile boolean cancelled;
        final BiPredicate<? super T, ? super T> comparer;
        final ObservableSource<? extends T> first;
        final EqualObserver<T>[] observers;
        final ArrayCompositeDisposable resources;
        final ObservableSource<? extends T> second;
        T v1;
        T v2;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        EqualCoordinator(io.reactivex.SingleObserver<? super java.lang.Boolean> r2, int r3, io.reactivex.ObservableSource<? extends T> r4, io.reactivex.ObservableSource<? extends T> r5, io.reactivex.functions.BiPredicate<? super T, ? super T> r6) {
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
                r1.first = r4
                r1.second = r5
                r1.comparer = r6
                r2 = 2
                io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle$EqualObserver[] r4 = new io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle.EqualObserver[r2]
                r1.observers = r4
                io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle$EqualObserver r5 = new io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle$EqualObserver
                r6 = 0
                r5.<init>(r1, r6, r3)
                r4[r6] = r5
                io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle$EqualObserver r5 = new io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle$EqualObserver
                r6 = 1
                r5.<init>(r1, r6, r3)
                r4[r6] = r5
                io.reactivex.internal.disposables.ArrayCompositeDisposable r3 = new io.reactivex.internal.disposables.ArrayCompositeDisposable
                r3.<init>(r2)
                r1.resources = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle.EqualCoordinator.<init>(io.reactivex.SingleObserver, int, io.reactivex.ObservableSource, io.reactivex.ObservableSource, io.reactivex.functions.BiPredicate):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        boolean setDisposable(io.reactivex.disposables.Disposable r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.internal.disposables.ArrayCompositeDisposable r0 = r1.resources
                boolean r2 = r0.setResource(r3, r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle.EqualCoordinator.setDisposable(io.reactivex.disposables.Disposable, int):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void subscribe() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle$EqualObserver<T>[] r0 = r3.observers
                io.reactivex.ObservableSource<? extends T> r1 = r3.first
                r2 = 0
                r2 = r0[r2]
                r1.subscribe(r2)
                io.reactivex.ObservableSource<? extends T> r1 = r3.second
                r2 = 1
                r0 = r0[r2]
                r1.subscribe(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle.EqualCoordinator.subscribe():void");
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
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r3.cancelled
                if (r0 != 0) goto L28
                r0 = 1
                r3.cancelled = r0
                io.reactivex.internal.disposables.ArrayCompositeDisposable r1 = r3.resources
                r1.dispose()
                int r1 = r3.getAndIncrement()
                if (r1 != 0) goto L28
                io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle$EqualObserver<T>[] r1 = r3.observers
                r2 = 0
                r2 = r1[r2]
                io.reactivex.internal.queue.SpscLinkedArrayQueue<T> r2 = r2.queue
                r2.clear()
                r0 = r1[r0]
                io.reactivex.internal.queue.SpscLinkedArrayQueue<T> r0 = r0.queue
                r0.clear()
            L28:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle.EqualCoordinator.dispose():void");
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
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle.EqualCoordinator.isDisposed():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void cancel(io.reactivex.internal.queue.SpscLinkedArrayQueue<T> r2, io.reactivex.internal.queue.SpscLinkedArrayQueue<T> r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                r1.cancelled = r0
                r2.clear()
                r3.clear()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle.EqualCoordinator.cancel(io.reactivex.internal.queue.SpscLinkedArrayQueue, io.reactivex.internal.queue.SpscLinkedArrayQueue):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void drain() {
            /*
                r12 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r12.getAndIncrement()
                if (r0 == 0) goto Lc
                return
            Lc:
                io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle$EqualObserver<T>[] r0 = r12.observers
                r1 = 0
                r2 = r0[r1]
                io.reactivex.internal.queue.SpscLinkedArrayQueue<T> r3 = r2.queue
                r4 = 1
                r0 = r0[r4]
                io.reactivex.internal.queue.SpscLinkedArrayQueue<T> r5 = r0.queue
                r6 = r4
            L19:
                boolean r7 = r12.cancelled
                if (r7 == 0) goto L24
                r3.clear()
                r5.clear()
                return
            L24:
                boolean r7 = r2.done
                if (r7 == 0) goto L35
                java.lang.Throwable r8 = r2.error
                if (r8 == 0) goto L35
                r12.cancel(r3, r5)
                io.reactivex.SingleObserver<? super java.lang.Boolean> r0 = r12.actual
                r0.onError(r8)
                return
            L35:
                boolean r8 = r0.done
                if (r8 == 0) goto L46
                java.lang.Throwable r9 = r0.error
                if (r9 == 0) goto L46
                r12.cancel(r3, r5)
                io.reactivex.SingleObserver<? super java.lang.Boolean> r0 = r12.actual
                r0.onError(r9)
                return
            L46:
                T r9 = r12.v1
                if (r9 != 0) goto L50
                java.lang.Object r9 = r3.poll()
                r12.v1 = r9
            L50:
                T r9 = r12.v1
                if (r9 != 0) goto L56
                r9 = r4
                goto L57
            L56:
                r9 = r1
            L57:
                T r10 = r12.v2
                if (r10 != 0) goto L61
                java.lang.Object r10 = r5.poll()
                r12.v2 = r10
            L61:
                T r10 = r12.v2
                if (r10 != 0) goto L67
                r11 = r4
                goto L68
            L67:
                r11 = r1
            L68:
                if (r7 == 0) goto L7a
                if (r8 == 0) goto L7a
                if (r9 == 0) goto L7a
                if (r11 == 0) goto L7a
                io.reactivex.SingleObserver<? super java.lang.Boolean> r0 = r12.actual
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)
                r0.onSuccess(r1)
                return
            L7a:
                if (r7 == 0) goto L8d
                if (r8 == 0) goto L8d
                if (r9 == r11) goto L8d
                r12.cancel(r3, r5)
                io.reactivex.SingleObserver<? super java.lang.Boolean> r0 = r12.actual
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                r0.onSuccess(r1)
                return
            L8d:
                if (r9 != 0) goto Lbb
                if (r11 != 0) goto Lbb
                io.reactivex.functions.BiPredicate<? super T, ? super T> r7 = r12.comparer     // Catch: java.lang.Throwable -> Lae
                T r8 = r12.v1     // Catch: java.lang.Throwable -> Lae
                boolean r7 = r7.test(r8, r10)     // Catch: java.lang.Throwable -> Lae
                if (r7 != 0) goto La8
                r12.cancel(r3, r5)
                io.reactivex.SingleObserver<? super java.lang.Boolean> r0 = r12.actual
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                r0.onSuccess(r1)
                return
            La8:
                r7 = 0
                r12.v1 = r7
                r12.v2 = r7
                goto Lbb
            Lae:
                r0 = move-exception
                io.reactivex.exceptions.Exceptions.throwIfFatal(r0)
                r12.cancel(r3, r5)
                io.reactivex.SingleObserver<? super java.lang.Boolean> r1 = r12.actual
                r1.onError(r0)
                return
            Lbb:
                if (r9 != 0) goto Lbf
                if (r11 == 0) goto L19
            Lbf:
                int r6 = -r6
                int r6 = r12.addAndGet(r6)
                if (r6 != 0) goto L19
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle.EqualCoordinator.drain():void");
        }
    }

    static final class EqualObserver<T> implements Observer<T> {
        volatile boolean done;
        Throwable error;
        final int index;
        final EqualCoordinator<T> parent;
        final SpscLinkedArrayQueue<T> queue;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        EqualObserver(io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle.EqualCoordinator<T> r2, int r3, int r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.parent = r2
                r1.index = r3
                io.reactivex.internal.queue.SpscLinkedArrayQueue r2 = new io.reactivex.internal.queue.SpscLinkedArrayQueue
                r2.<init>(r4)
                r1.queue = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle.EqualObserver.<init>(io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle$EqualCoordinator, int, int):void");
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
        public void onSubscribe(io.reactivex.disposables.Disposable r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle$EqualCoordinator<T> r0 = r2.parent
                int r1 = r2.index
                r0.setDisposable(r3, r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle.EqualObserver.onSubscribe(io.reactivex.disposables.Disposable):void");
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
        public void onNext(T r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.internal.queue.SpscLinkedArrayQueue<T> r0 = r1.queue
                r0.offer(r2)
                io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle$EqualCoordinator<T> r2 = r1.parent
                r2.drain()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle.EqualObserver.onNext(java.lang.Object):void");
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
        public void onError(java.lang.Throwable r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.error = r2
                r2 = 1
                r1.done = r2
                io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle$EqualCoordinator<T> r2 = r1.parent
                r2.drain()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle.EqualObserver.onError(java.lang.Throwable):void");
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
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                r1.done = r0
                io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle$EqualCoordinator<T> r0 = r1.parent
                r0.drain()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle.EqualObserver.onComplete():void");
        }
    }
}
