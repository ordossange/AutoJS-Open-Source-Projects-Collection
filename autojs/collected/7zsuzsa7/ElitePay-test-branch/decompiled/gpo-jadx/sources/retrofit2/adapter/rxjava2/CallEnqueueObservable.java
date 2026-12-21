package retrofit2.adapter.rxjava2;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes2.dex */
final class CallEnqueueObservable<T> extends Observable<Response<T>> {
    private final Call<T> originalCall;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    CallEnqueueObservable(retrofit2.Call<T> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.originalCall = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.adapter.rxjava2.CallEnqueueObservable.<init>(retrofit2.Call):void");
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
    protected void subscribeActual(io.reactivex.Observer<? super retrofit2.Response<T>> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            retrofit2.Call<T> r0 = r2.originalCall
            retrofit2.Call r0 = r0.mo1700clone()
            retrofit2.adapter.rxjava2.CallEnqueueObservable$CallCallback r1 = new retrofit2.adapter.rxjava2.CallEnqueueObservable$CallCallback
            r1.<init>(r0, r3)
            r3.onSubscribe(r1)
            r0.enqueue(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.adapter.rxjava2.CallEnqueueObservable.subscribeActual(io.reactivex.Observer):void");
    }

    private static final class CallCallback<T> implements Disposable, Callback<T> {
        private final Call<?> call;
        private final Observer<? super Response<T>> observer;
        boolean terminated;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        CallCallback(retrofit2.Call<?> r2, io.reactivex.Observer<? super retrofit2.Response<T>> r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r0 = 0
                r1.terminated = r0
                r1.call = r2
                r1.observer = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.adapter.rxjava2.CallEnqueueObservable.CallCallback.<init>(retrofit2.Call, io.reactivex.Observer):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // retrofit2.Callback
        public void onResponse(retrofit2.Call<T> r5, retrofit2.Response<T> r6) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r5.isCanceled()
                if (r0 == 0) goto Lc
                return
            Lc:
                r0 = 1
                io.reactivex.Observer<? super retrofit2.Response<T>> r1 = r4.observer     // Catch: java.lang.Throwable -> L20
                r1.onNext(r6)     // Catch: java.lang.Throwable -> L20
                boolean r6 = r5.isCanceled()     // Catch: java.lang.Throwable -> L20
                if (r6 != 0) goto L49
                r4.terminated = r0     // Catch: java.lang.Throwable -> L20
                io.reactivex.Observer<? super retrofit2.Response<T>> r6 = r4.observer     // Catch: java.lang.Throwable -> L20
                r6.onComplete()     // Catch: java.lang.Throwable -> L20
                goto L49
            L20:
                r6 = move-exception
                boolean r1 = r4.terminated
                if (r1 == 0) goto L29
                io.reactivex.plugins.RxJavaPlugins.onError(r6)
                goto L49
            L29:
                boolean r5 = r5.isCanceled()
                if (r5 != 0) goto L49
                io.reactivex.Observer<? super retrofit2.Response<T>> r5 = r4.observer     // Catch: java.lang.Throwable -> L35
                r5.onError(r6)     // Catch: java.lang.Throwable -> L35
                goto L49
            L35:
                r5 = move-exception
                io.reactivex.exceptions.Exceptions.throwIfFatal(r5)
                io.reactivex.exceptions.CompositeException r1 = new io.reactivex.exceptions.CompositeException
                r2 = 2
                java.lang.Throwable[] r2 = new java.lang.Throwable[r2]
                r3 = 0
                r2[r3] = r6
                r2[r0] = r5
                r1.<init>(r2)
                io.reactivex.plugins.RxJavaPlugins.onError(r1)
            L49:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.adapter.rxjava2.CallEnqueueObservable.CallCallback.onResponse(retrofit2.Call, retrofit2.Response):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // retrofit2.Callback
        public void onFailure(retrofit2.Call<T> r4, java.lang.Throwable r5) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r4 = r4.isCanceled()
                if (r4 == 0) goto Lc
                return
            Lc:
                io.reactivex.Observer<? super retrofit2.Response<T>> r4 = r3.observer     // Catch: java.lang.Throwable -> L12
                r4.onError(r5)     // Catch: java.lang.Throwable -> L12
                goto L27
            L12:
                r4 = move-exception
                io.reactivex.exceptions.Exceptions.throwIfFatal(r4)
                io.reactivex.exceptions.CompositeException r0 = new io.reactivex.exceptions.CompositeException
                r1 = 2
                java.lang.Throwable[] r1 = new java.lang.Throwable[r1]
                r2 = 0
                r1[r2] = r5
                r5 = 1
                r1[r5] = r4
                r0.<init>(r1)
                io.reactivex.plugins.RxJavaPlugins.onError(r0)
            L27:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.adapter.rxjava2.CallEnqueueObservable.CallCallback.onFailure(retrofit2.Call, java.lang.Throwable):void");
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
                retrofit2.Call<?> r0 = r1.call
                r0.cancel()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.adapter.rxjava2.CallEnqueueObservable.CallCallback.dispose():void");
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
                retrofit2.Call<?> r0 = r1.call
                boolean r0 = r0.isCanceled()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.adapter.rxjava2.CallEnqueueObservable.CallCallback.isDisposed():boolean");
        }
    }
}
