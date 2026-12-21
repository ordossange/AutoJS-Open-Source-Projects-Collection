package io.reactivex.internal.operators.flowable;

import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.Function;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableSubscriber;

/* JADX INFO: loaded from: classes2.dex */
public final class FlowableDistinctUntilChanged<T, K> extends AbstractFlowableWithUpstream<T, T> {
    final BiPredicate<? super K, ? super K> comparer;
    final Function<? super T, K> keySelector;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public FlowableDistinctUntilChanged(io.reactivex.Flowable<T> r2, io.reactivex.functions.Function<? super T, K> r3, io.reactivex.functions.BiPredicate<? super K, ? super K> r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2)
            r1.keySelector = r3
            r1.comparer = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableDistinctUntilChanged.<init>(io.reactivex.Flowable, io.reactivex.functions.Function, io.reactivex.functions.BiPredicate):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.Flowable
    protected void subscribeActual(org.reactivestreams.Subscriber<? super T> r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5 instanceof io.reactivex.internal.fuseable.ConditionalSubscriber
            if (r0 == 0) goto L1a
            io.reactivex.internal.fuseable.ConditionalSubscriber r5 = (io.reactivex.internal.fuseable.ConditionalSubscriber) r5
            io.reactivex.Flowable<T> r0 = r4.source
            io.reactivex.internal.operators.flowable.FlowableDistinctUntilChanged$DistinctUntilChangedConditionalSubscriber r1 = new io.reactivex.internal.operators.flowable.FlowableDistinctUntilChanged$DistinctUntilChangedConditionalSubscriber
            io.reactivex.functions.Function<? super T, K> r2 = r4.keySelector
            io.reactivex.functions.BiPredicate<? super K, ? super K> r3 = r4.comparer
            r1.<init>(r5, r2, r3)
            r0.subscribe(r1)
            goto L28
        L1a:
            io.reactivex.Flowable<T> r0 = r4.source
            io.reactivex.internal.operators.flowable.FlowableDistinctUntilChanged$DistinctUntilChangedSubscriber r1 = new io.reactivex.internal.operators.flowable.FlowableDistinctUntilChanged$DistinctUntilChangedSubscriber
            io.reactivex.functions.Function<? super T, K> r2 = r4.keySelector
            io.reactivex.functions.BiPredicate<? super K, ? super K> r3 = r4.comparer
            r1.<init>(r5, r2, r3)
            r0.subscribe(r1)
        L28:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableDistinctUntilChanged.subscribeActual(org.reactivestreams.Subscriber):void");
    }

    static final class DistinctUntilChangedSubscriber<T, K> extends BasicFuseableSubscriber<T, T> implements ConditionalSubscriber<T> {
        final BiPredicate<? super K, ? super K> comparer;
        boolean hasValue;
        final Function<? super T, K> keySelector;
        K last;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        DistinctUntilChangedSubscriber(org.reactivestreams.Subscriber<? super T> r2, io.reactivex.functions.Function<? super T, K> r3, io.reactivex.functions.BiPredicate<? super K, ? super K> r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                r1.keySelector = r3
                r1.comparer = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableDistinctUntilChanged.DistinctUntilChangedSubscriber.<init>(org.reactivestreams.Subscriber, io.reactivex.functions.Function, io.reactivex.functions.BiPredicate):void");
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
        public void onNext(T r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r3 = r2.tryOnNext(r3)
                if (r3 != 0) goto L12
                org.reactivestreams.Subscription r3 = r2.s
                r0 = 1
                r3.request(r0)
            L12:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableDistinctUntilChanged.DistinctUntilChangedSubscriber.onNext(java.lang.Object):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        public boolean tryOnNext(T r6) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r5.done
                r1 = 0
                if (r0 == 0) goto Lb
                return r1
            Lb:
                int r0 = r5.sourceMode
                r2 = 1
                if (r0 == 0) goto L16
                org.reactivestreams.Subscriber<? super R> r0 = r5.actual
                r0.onNext(r6)
                return r2
            L16:
                io.reactivex.functions.Function<? super T, K> r0 = r5.keySelector     // Catch: java.lang.Throwable -> L37
                java.lang.Object r0 = r0.apply(r6)     // Catch: java.lang.Throwable -> L37
                boolean r3 = r5.hasValue     // Catch: java.lang.Throwable -> L37
                if (r3 == 0) goto L2d
                io.reactivex.functions.BiPredicate<? super K, ? super K> r3 = r5.comparer     // Catch: java.lang.Throwable -> L37
                K r4 = r5.last     // Catch: java.lang.Throwable -> L37
                boolean r3 = r3.test(r4, r0)     // Catch: java.lang.Throwable -> L37
                r5.last = r0     // Catch: java.lang.Throwable -> L37
                if (r3 == 0) goto L31
                return r1
            L2d:
                r5.hasValue = r2     // Catch: java.lang.Throwable -> L37
                r5.last = r0     // Catch: java.lang.Throwable -> L37
            L31:
                org.reactivestreams.Subscriber<? super R> r0 = r5.actual
                r0.onNext(r6)
                return r2
            L37:
                r6 = move-exception
                r5.fail(r6)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableDistinctUntilChanged.DistinctUntilChangedSubscriber.tryOnNext(java.lang.Object):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r2 = r1.transitiveBoundaryFusion(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableDistinctUntilChanged.DistinctUntilChangedSubscriber.requestFusion(int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public T poll() throws java.lang.Exception {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.internal.fuseable.QueueSubscription<T> r0 = r5.qs
                java.lang.Object r0 = r0.poll()
                if (r0 != 0) goto Lf
                r0 = 0
                return r0
            Lf:
                io.reactivex.functions.Function<? super T, K> r1 = r5.keySelector
                java.lang.Object r1 = r1.apply(r0)
                boolean r2 = r5.hasValue
                r3 = 1
                if (r2 != 0) goto L1f
                r5.hasValue = r3
                r5.last = r1
                return r0
            L1f:
                io.reactivex.functions.BiPredicate<? super K, ? super K> r2 = r5.comparer
                K r4 = r5.last
                boolean r2 = r2.test(r4, r1)
                if (r2 != 0) goto L2c
                r5.last = r1
                return r0
            L2c:
                r5.last = r1
                int r0 = r5.sourceMode
                if (r0 == r3) goto L5
                org.reactivestreams.Subscription r0 = r5.s
                r1 = 1
                r0.request(r1)
                goto L5
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableDistinctUntilChanged.DistinctUntilChangedSubscriber.poll():java.lang.Object");
        }
    }

    static final class DistinctUntilChangedConditionalSubscriber<T, K> extends BasicFuseableConditionalSubscriber<T, T> {
        final BiPredicate<? super K, ? super K> comparer;
        boolean hasValue;
        final Function<? super T, K> keySelector;
        K last;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        DistinctUntilChangedConditionalSubscriber(io.reactivex.internal.fuseable.ConditionalSubscriber<? super T> r2, io.reactivex.functions.Function<? super T, K> r3, io.reactivex.functions.BiPredicate<? super K, ? super K> r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                r1.keySelector = r3
                r1.comparer = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableDistinctUntilChanged.DistinctUntilChangedConditionalSubscriber.<init>(io.reactivex.internal.fuseable.ConditionalSubscriber, io.reactivex.functions.Function, io.reactivex.functions.BiPredicate):void");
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
        public void onNext(T r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r3 = r2.tryOnNext(r3)
                if (r3 != 0) goto L12
                org.reactivestreams.Subscription r3 = r2.s
                r0 = 1
                r3.request(r0)
            L12:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableDistinctUntilChanged.DistinctUntilChangedConditionalSubscriber.onNext(java.lang.Object):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        public boolean tryOnNext(T r6) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r5.done
                r1 = 0
                if (r0 == 0) goto Lb
                return r1
            Lb:
                int r0 = r5.sourceMode
                if (r0 == 0) goto L16
                io.reactivex.internal.fuseable.ConditionalSubscriber<? super R> r0 = r5.actual
                boolean r6 = r0.tryOnNext(r6)
                return r6
            L16:
                r0 = 1
                io.reactivex.functions.Function<? super T, K> r2 = r5.keySelector     // Catch: java.lang.Throwable -> L38
                java.lang.Object r2 = r2.apply(r6)     // Catch: java.lang.Throwable -> L38
                boolean r3 = r5.hasValue     // Catch: java.lang.Throwable -> L38
                if (r3 == 0) goto L2e
                io.reactivex.functions.BiPredicate<? super K, ? super K> r3 = r5.comparer     // Catch: java.lang.Throwable -> L38
                K r4 = r5.last     // Catch: java.lang.Throwable -> L38
                boolean r3 = r3.test(r4, r2)     // Catch: java.lang.Throwable -> L38
                r5.last = r2     // Catch: java.lang.Throwable -> L38
                if (r3 == 0) goto L32
                return r1
            L2e:
                r5.hasValue = r0     // Catch: java.lang.Throwable -> L38
                r5.last = r2     // Catch: java.lang.Throwable -> L38
            L32:
                io.reactivex.internal.fuseable.ConditionalSubscriber<? super R> r1 = r5.actual
                r1.onNext(r6)
                return r0
            L38:
                r6 = move-exception
                r5.fail(r6)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableDistinctUntilChanged.DistinctUntilChangedConditionalSubscriber.tryOnNext(java.lang.Object):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r2 = r1.transitiveBoundaryFusion(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableDistinctUntilChanged.DistinctUntilChangedConditionalSubscriber.requestFusion(int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public T poll() throws java.lang.Exception {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                io.reactivex.internal.fuseable.QueueSubscription<T> r0 = r5.qs
                java.lang.Object r0 = r0.poll()
                if (r0 != 0) goto Lf
                r0 = 0
                return r0
            Lf:
                io.reactivex.functions.Function<? super T, K> r1 = r5.keySelector
                java.lang.Object r1 = r1.apply(r0)
                boolean r2 = r5.hasValue
                r3 = 1
                if (r2 != 0) goto L1f
                r5.hasValue = r3
                r5.last = r1
                return r0
            L1f:
                io.reactivex.functions.BiPredicate<? super K, ? super K> r2 = r5.comparer
                K r4 = r5.last
                boolean r2 = r2.test(r4, r1)
                if (r2 != 0) goto L2c
                r5.last = r1
                return r0
            L2c:
                r5.last = r1
                int r0 = r5.sourceMode
                if (r0 == r3) goto L5
                org.reactivestreams.Subscription r0 = r5.s
                r1 = 1
                r0.request(r1)
                goto L5
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableDistinctUntilChanged.DistinctUntilChangedConditionalSubscriber.poll():java.lang.Object");
        }
    }
}
