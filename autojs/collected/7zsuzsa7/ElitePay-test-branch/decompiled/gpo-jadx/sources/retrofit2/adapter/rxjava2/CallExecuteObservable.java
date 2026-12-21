package retrofit2.adapter.rxjava2;

import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import retrofit2.Call;
import retrofit2.Response;

/* JADX INFO: loaded from: classes2.dex */
final class CallExecuteObservable<T> extends Observable<Response<T>> {
    private final Call<T> originalCall;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    CallExecuteObservable(retrofit2.Call<T> r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.adapter.rxjava2.CallExecuteObservable.<init>(retrofit2.Call):void");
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
    protected void subscribeActual(io.reactivex.Observer<? super retrofit2.Response<T>> r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            retrofit2.Call<T> r0 = r5.originalCall
            retrofit2.Call r0 = r0.mo1700clone()
            retrofit2.adapter.rxjava2.CallExecuteObservable$CallDisposable r1 = new retrofit2.adapter.rxjava2.CallExecuteObservable$CallDisposable
            r1.<init>(r0)
            r6.onSubscribe(r1)
            r1 = 1
            r2 = 0
            retrofit2.Response r3 = r0.execute()     // Catch: java.lang.Throwable -> L2f
            boolean r4 = r0.isCanceled()     // Catch: java.lang.Throwable -> L2f
            if (r4 != 0) goto L22
            r6.onNext(r3)     // Catch: java.lang.Throwable -> L2f
        L22:
            boolean r3 = r0.isCanceled()     // Catch: java.lang.Throwable -> L2f
            if (r3 != 0) goto L57
            r6.onComplete()     // Catch: java.lang.Throwable -> L2c
            goto L57
        L2c:
            r3 = move-exception
            r4 = r1
            goto L31
        L2f:
            r3 = move-exception
            r4 = r2
        L31:
            io.reactivex.exceptions.Exceptions.throwIfFatal(r3)
            if (r4 == 0) goto L3a
            io.reactivex.plugins.RxJavaPlugins.onError(r3)
            goto L57
        L3a:
            boolean r0 = r0.isCanceled()
            if (r0 != 0) goto L57
            r6.onError(r3)     // Catch: java.lang.Throwable -> L44
            goto L57
        L44:
            r6 = move-exception
            io.reactivex.exceptions.Exceptions.throwIfFatal(r6)
            io.reactivex.exceptions.CompositeException r0 = new io.reactivex.exceptions.CompositeException
            r4 = 2
            java.lang.Throwable[] r4 = new java.lang.Throwable[r4]
            r4[r2] = r3
            r4[r1] = r6
            r0.<init>(r4)
            io.reactivex.plugins.RxJavaPlugins.onError(r0)
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.adapter.rxjava2.CallExecuteObservable.subscribeActual(io.reactivex.Observer):void");
    }

    private static final class CallDisposable implements Disposable {
        private final Call<?> call;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        CallDisposable(retrofit2.Call<?> r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.call = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.adapter.rxjava2.CallExecuteObservable.CallDisposable.<init>(retrofit2.Call):void");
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
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.adapter.rxjava2.CallExecuteObservable.CallDisposable.dispose():void");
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
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.adapter.rxjava2.CallExecuteObservable.CallDisposable.isDisposed():boolean");
        }
    }
}
