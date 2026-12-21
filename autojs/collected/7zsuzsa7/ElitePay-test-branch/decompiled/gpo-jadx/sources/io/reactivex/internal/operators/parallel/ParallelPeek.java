package io.reactivex.internal.operators.parallel;

import io.reactivex.FlowableSubscriber;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.LongConsumer;
import io.reactivex.parallel.ParallelFlowable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes2.dex */
public final class ParallelPeek<T> extends ParallelFlowable<T> {
    final Consumer<? super T> onAfterNext;
    final Action onAfterTerminated;
    final Action onCancel;
    final Action onComplete;
    final Consumer<? super Throwable> onError;
    final Consumer<? super T> onNext;
    final LongConsumer onRequest;
    final Consumer<? super Subscription> onSubscribe;
    final ParallelFlowable<T> source;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ParallelPeek(io.reactivex.parallel.ParallelFlowable<T> r2, io.reactivex.functions.Consumer<? super T> r3, io.reactivex.functions.Consumer<? super T> r4, io.reactivex.functions.Consumer<? super java.lang.Throwable> r5, io.reactivex.functions.Action r6, io.reactivex.functions.Action r7, io.reactivex.functions.Consumer<? super org.reactivestreams.Subscription> r8, io.reactivex.functions.LongConsumer r9, io.reactivex.functions.Action r10) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.source = r2
            java.lang.String r2 = "onNext is null"
            java.lang.Object r2 = io.reactivex.internal.functions.ObjectHelper.requireNonNull(r3, r2)
            io.reactivex.functions.Consumer r2 = (io.reactivex.functions.Consumer) r2
            r1.onNext = r2
            java.lang.String r2 = "onAfterNext is null"
            java.lang.Object r2 = io.reactivex.internal.functions.ObjectHelper.requireNonNull(r4, r2)
            io.reactivex.functions.Consumer r2 = (io.reactivex.functions.Consumer) r2
            r1.onAfterNext = r2
            java.lang.String r2 = "onError is null"
            java.lang.Object r2 = io.reactivex.internal.functions.ObjectHelper.requireNonNull(r5, r2)
            io.reactivex.functions.Consumer r2 = (io.reactivex.functions.Consumer) r2
            r1.onError = r2
            java.lang.String r2 = "onComplete is null"
            java.lang.Object r2 = io.reactivex.internal.functions.ObjectHelper.requireNonNull(r6, r2)
            io.reactivex.functions.Action r2 = (io.reactivex.functions.Action) r2
            r1.onComplete = r2
            java.lang.String r2 = "onAfterTerminated is null"
            java.lang.Object r2 = io.reactivex.internal.functions.ObjectHelper.requireNonNull(r7, r2)
            io.reactivex.functions.Action r2 = (io.reactivex.functions.Action) r2
            r1.onAfterTerminated = r2
            java.lang.String r2 = "onSubscribe is null"
            java.lang.Object r2 = io.reactivex.internal.functions.ObjectHelper.requireNonNull(r8, r2)
            io.reactivex.functions.Consumer r2 = (io.reactivex.functions.Consumer) r2
            r1.onSubscribe = r2
            java.lang.String r2 = "onRequest is null"
            java.lang.Object r2 = io.reactivex.internal.functions.ObjectHelper.requireNonNull(r9, r2)
            io.reactivex.functions.LongConsumer r2 = (io.reactivex.functions.LongConsumer) r2
            r1.onRequest = r2
            java.lang.String r2 = "onCancel is null"
            java.lang.Object r2 = io.reactivex.internal.functions.ObjectHelper.requireNonNull(r10, r2)
            io.reactivex.functions.Action r2 = (io.reactivex.functions.Action) r2
            r1.onCancel = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelPeek.<init>(io.reactivex.parallel.ParallelFlowable, io.reactivex.functions.Consumer, io.reactivex.functions.Consumer, io.reactivex.functions.Consumer, io.reactivex.functions.Action, io.reactivex.functions.Action, io.reactivex.functions.Consumer, io.reactivex.functions.LongConsumer, io.reactivex.functions.Action):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.parallel.ParallelFlowable
    public void subscribe(org.reactivestreams.Subscriber<? super T>[] r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5.validate(r6)
            if (r0 != 0) goto Lc
            return
        Lc:
            int r0 = r6.length
            org.reactivestreams.Subscriber[] r1 = new org.reactivestreams.Subscriber[r0]
            r2 = 0
        L10:
            if (r2 >= r0) goto L1e
            io.reactivex.internal.operators.parallel.ParallelPeek$ParallelPeekSubscriber r3 = new io.reactivex.internal.operators.parallel.ParallelPeek$ParallelPeekSubscriber
            r4 = r6[r2]
            r3.<init>(r4, r5)
            r1[r2] = r3
            int r2 = r2 + 1
            goto L10
        L1e:
            io.reactivex.parallel.ParallelFlowable<T> r6 = r5.source
            r6.subscribe(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelPeek.subscribe(org.reactivestreams.Subscriber[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.parallel.ParallelFlowable
    public int parallelism() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.parallel.ParallelFlowable<T> r0 = r1.source
            int r0 = r0.parallelism()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelPeek.parallelism():int");
    }

    static final class ParallelPeekSubscriber<T> implements FlowableSubscriber<T>, Subscription {
        final Subscriber<? super T> actual;
        boolean done;
        final ParallelPeek<T> parent;
        Subscription s;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        ParallelPeekSubscriber(org.reactivestreams.Subscriber<? super T> r2, io.reactivex.internal.operators.parallel.ParallelPeek<T> r3) {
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
                r1.parent = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelPeek.ParallelPeekSubscriber.<init>(org.reactivestreams.Subscriber, io.reactivex.internal.operators.parallel.ParallelPeek):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.reactivestreams.Subscription
        public void request(long r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.internal.operators.parallel.ParallelPeek<T> r0 = r1.parent     // Catch: java.lang.Throwable -> Ld
                io.reactivex.functions.LongConsumer r0 = r0.onRequest     // Catch: java.lang.Throwable -> Ld
                r0.accept(r2)     // Catch: java.lang.Throwable -> Ld
                goto L14
            Ld:
                r0 = move-exception
                io.reactivex.exceptions.Exceptions.throwIfFatal(r0)
                io.reactivex.plugins.RxJavaPlugins.onError(r0)
            L14:
                org.reactivestreams.Subscription r0 = r1.s
                r0.request(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelPeek.ParallelPeekSubscriber.request(long):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.reactivestreams.Subscription
        public void cancel() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.internal.operators.parallel.ParallelPeek<T> r0 = r1.parent     // Catch: java.lang.Throwable -> Ld
                io.reactivex.functions.Action r0 = r0.onCancel     // Catch: java.lang.Throwable -> Ld
                r0.run()     // Catch: java.lang.Throwable -> Ld
                goto L14
            Ld:
                r0 = move-exception
                io.reactivex.exceptions.Exceptions.throwIfFatal(r0)
                io.reactivex.plugins.RxJavaPlugins.onError(r0)
            L14:
                org.reactivestreams.Subscription r0 = r1.s
                r0.cancel()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelPeek.ParallelPeekSubscriber.cancel():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(org.reactivestreams.Subscription r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.reactivestreams.Subscription r0 = r2.s
                boolean r0 = io.reactivex.internal.subscriptions.SubscriptionHelper.validate(r0, r3)
                if (r0 == 0) goto L2d
                r2.s = r3
                io.reactivex.internal.operators.parallel.ParallelPeek<T> r0 = r2.parent     // Catch: java.lang.Throwable -> L1c
                io.reactivex.functions.Consumer<? super org.reactivestreams.Subscription> r0 = r0.onSubscribe     // Catch: java.lang.Throwable -> L1c
                r0.accept(r3)     // Catch: java.lang.Throwable -> L1c
                org.reactivestreams.Subscriber<? super T> r3 = r2.actual
                r3.onSubscribe(r2)
                goto L2d
            L1c:
                r0 = move-exception
                io.reactivex.exceptions.Exceptions.throwIfFatal(r0)
                r3.cancel()
                org.reactivestreams.Subscriber<? super T> r3 = r2.actual
                io.reactivex.internal.subscriptions.EmptySubscription r1 = io.reactivex.internal.subscriptions.EmptySubscription.INSTANCE
                r3.onSubscribe(r1)
                r2.onError(r0)
            L2d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelPeek.ParallelPeekSubscriber.onSubscribe(org.reactivestreams.Subscription):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.reactivestreams.Subscriber
        public void onNext(T r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.done
                if (r0 != 0) goto L2c
                io.reactivex.internal.operators.parallel.ParallelPeek<T> r0 = r1.parent     // Catch: java.lang.Throwable -> L25
                io.reactivex.functions.Consumer<? super T> r0 = r0.onNext     // Catch: java.lang.Throwable -> L25
                r0.accept(r2)     // Catch: java.lang.Throwable -> L25
                org.reactivestreams.Subscriber<? super T> r0 = r1.actual
                r0.onNext(r2)
                io.reactivex.internal.operators.parallel.ParallelPeek<T> r0 = r1.parent     // Catch: java.lang.Throwable -> L1d
                io.reactivex.functions.Consumer<? super T> r0 = r0.onAfterNext     // Catch: java.lang.Throwable -> L1d
                r0.accept(r2)     // Catch: java.lang.Throwable -> L1d
                goto L2c
            L1d:
                r2 = move-exception
                io.reactivex.exceptions.Exceptions.throwIfFatal(r2)
                r1.onError(r2)
                goto L2c
            L25:
                r2 = move-exception
                io.reactivex.exceptions.Exceptions.throwIfFatal(r2)
                r1.onError(r2)
            L2c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelPeek.ParallelPeekSubscriber.onNext(java.lang.Object):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.reactivestreams.Subscriber
        public void onError(java.lang.Throwable r6) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r5.done
                if (r0 == 0) goto Ld
                io.reactivex.plugins.RxJavaPlugins.onError(r6)
                return
            Ld:
                r0 = 1
                r5.done = r0
                io.reactivex.internal.operators.parallel.ParallelPeek<T> r1 = r5.parent     // Catch: java.lang.Throwable -> L18
                io.reactivex.functions.Consumer<? super java.lang.Throwable> r1 = r1.onError     // Catch: java.lang.Throwable -> L18
                r1.accept(r6)     // Catch: java.lang.Throwable -> L18
                goto L2a
            L18:
                r1 = move-exception
                io.reactivex.exceptions.Exceptions.throwIfFatal(r1)
                io.reactivex.exceptions.CompositeException r2 = new io.reactivex.exceptions.CompositeException
                r3 = 2
                java.lang.Throwable[] r3 = new java.lang.Throwable[r3]
                r4 = 0
                r3[r4] = r6
                r3[r0] = r1
                r2.<init>(r3)
                r6 = r2
            L2a:
                org.reactivestreams.Subscriber<? super T> r0 = r5.actual
                r0.onError(r6)
                io.reactivex.internal.operators.parallel.ParallelPeek<T> r6 = r5.parent     // Catch: java.lang.Throwable -> L37
                io.reactivex.functions.Action r6 = r6.onAfterTerminated     // Catch: java.lang.Throwable -> L37
                r6.run()     // Catch: java.lang.Throwable -> L37
                goto L3e
            L37:
                r6 = move-exception
                io.reactivex.exceptions.Exceptions.throwIfFatal(r6)
                io.reactivex.plugins.RxJavaPlugins.onError(r6)
            L3e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelPeek.ParallelPeekSubscriber.onError(java.lang.Throwable):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r2.done
                if (r0 != 0) goto L31
                r0 = 1
                r2.done = r0
                io.reactivex.internal.operators.parallel.ParallelPeek<T> r0 = r2.parent     // Catch: java.lang.Throwable -> L28
                io.reactivex.functions.Action r0 = r0.onComplete     // Catch: java.lang.Throwable -> L28
                r0.run()     // Catch: java.lang.Throwable -> L28
                org.reactivestreams.Subscriber<? super T> r0 = r2.actual
                r0.onComplete()
                io.reactivex.internal.operators.parallel.ParallelPeek<T> r0 = r2.parent     // Catch: java.lang.Throwable -> L20
                io.reactivex.functions.Action r0 = r0.onAfterTerminated     // Catch: java.lang.Throwable -> L20
                r0.run()     // Catch: java.lang.Throwable -> L20
                goto L31
            L20:
                r0 = move-exception
                io.reactivex.exceptions.Exceptions.throwIfFatal(r0)
                io.reactivex.plugins.RxJavaPlugins.onError(r0)
                goto L31
            L28:
                r0 = move-exception
                io.reactivex.exceptions.Exceptions.throwIfFatal(r0)
                org.reactivestreams.Subscriber<? super T> r1 = r2.actual
                r1.onError(r0)
            L31:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelPeek.ParallelPeekSubscriber.onComplete():void");
        }
    }
}
