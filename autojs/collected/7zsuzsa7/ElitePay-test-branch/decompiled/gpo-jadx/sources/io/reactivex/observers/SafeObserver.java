package io.reactivex.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

/* JADX INFO: loaded from: classes2.dex */
public final class SafeObserver<T> implements Observer<T>, Disposable {
    final Observer<? super T> actual;
    boolean done;
    Disposable s;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public SafeObserver(io.reactivex.Observer<? super T> r2) {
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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.observers.SafeObserver.<init>(io.reactivex.Observer):void");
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
    public void onSubscribe(io.reactivex.disposables.Disposable r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.disposables.Disposable r0 = r5.s
            boolean r0 = io.reactivex.internal.disposables.DisposableHelper.validate(r0, r6)
            if (r0 == 0) goto L37
            r5.s = r6
            io.reactivex.Observer<? super T> r0 = r5.actual     // Catch: java.lang.Throwable -> L15
            r0.onSubscribe(r5)     // Catch: java.lang.Throwable -> L15
            goto L37
        L15:
            r0 = move-exception
            io.reactivex.exceptions.Exceptions.throwIfFatal(r0)
            r1 = 1
            r5.done = r1
            r6.dispose()     // Catch: java.lang.Throwable -> L23
            io.reactivex.plugins.RxJavaPlugins.onError(r0)
            goto L37
        L23:
            r6 = move-exception
            io.reactivex.exceptions.Exceptions.throwIfFatal(r6)
            io.reactivex.exceptions.CompositeException r2 = new io.reactivex.exceptions.CompositeException
            r3 = 2
            java.lang.Throwable[] r3 = new java.lang.Throwable[r3]
            r4 = 0
            r3[r4] = r0
            r3[r1] = r6
            r2.<init>(r3)
            io.reactivex.plugins.RxJavaPlugins.onError(r2)
        L37:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.observers.SafeObserver.onSubscribe(io.reactivex.disposables.Disposable):void");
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
            io.reactivex.disposables.Disposable r0 = r1.s
            r0.dispose()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.observers.SafeObserver.dispose():void");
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
            io.reactivex.disposables.Disposable r0 = r1.s
            boolean r0 = r0.isDisposed()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.observers.SafeObserver.isDisposed():boolean");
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
    public void onNext(T r6) {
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
            io.reactivex.disposables.Disposable r0 = r5.s
            if (r0 != 0) goto L12
            r5.onNextNoSubscription()
            return
        L12:
            r0 = 1
            r1 = 0
            r2 = 2
            if (r6 != 0) goto L3a
            java.lang.NullPointerException r6 = new java.lang.NullPointerException
            java.lang.String r3 = "onNext called with null. Null values are generally not allowed in 2.x operators and sources."
            r6.<init>(r3)
            io.reactivex.disposables.Disposable r3 = r5.s     // Catch: java.lang.Throwable -> L27
            r3.dispose()     // Catch: java.lang.Throwable -> L27
            r5.onError(r6)
            return
        L27:
            r3 = move-exception
            io.reactivex.exceptions.Exceptions.throwIfFatal(r3)
            io.reactivex.exceptions.CompositeException r4 = new io.reactivex.exceptions.CompositeException
            java.lang.Throwable[] r2 = new java.lang.Throwable[r2]
            r2[r1] = r6
            r2[r0] = r3
            r4.<init>(r2)
            r5.onError(r4)
            return
        L3a:
            io.reactivex.Observer<? super T> r3 = r5.actual     // Catch: java.lang.Throwable -> L40
            r3.onNext(r6)     // Catch: java.lang.Throwable -> L40
            goto L4c
        L40:
            r6 = move-exception
            io.reactivex.exceptions.Exceptions.throwIfFatal(r6)
            io.reactivex.disposables.Disposable r3 = r5.s     // Catch: java.lang.Throwable -> L4d
            r3.dispose()     // Catch: java.lang.Throwable -> L4d
            r5.onError(r6)
        L4c:
            return
        L4d:
            r3 = move-exception
            io.reactivex.exceptions.Exceptions.throwIfFatal(r3)
            io.reactivex.exceptions.CompositeException r4 = new io.reactivex.exceptions.CompositeException
            java.lang.Throwable[] r2 = new java.lang.Throwable[r2]
            r2[r1] = r6
            r2[r0] = r3
            r4.<init>(r2)
            r5.onError(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.observers.SafeObserver.onNext(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void onNextNoSubscription() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r6.done = r0
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Subscription not set!"
            r1.<init>(r2)
            r2 = 0
            r3 = 2
            io.reactivex.Observer<? super T> r4 = r6.actual     // Catch: java.lang.Throwable -> L31
            io.reactivex.internal.disposables.EmptyDisposable r5 = io.reactivex.internal.disposables.EmptyDisposable.INSTANCE     // Catch: java.lang.Throwable -> L31
            r4.onSubscribe(r5)     // Catch: java.lang.Throwable -> L31
            io.reactivex.Observer<? super T> r4 = r6.actual     // Catch: java.lang.Throwable -> L1e
            r4.onError(r1)     // Catch: java.lang.Throwable -> L1e
            goto L30
        L1e:
            r4 = move-exception
            io.reactivex.exceptions.Exceptions.throwIfFatal(r4)
            io.reactivex.exceptions.CompositeException r5 = new io.reactivex.exceptions.CompositeException
            java.lang.Throwable[] r3 = new java.lang.Throwable[r3]
            r3[r2] = r1
            r3[r0] = r4
            r5.<init>(r3)
            io.reactivex.plugins.RxJavaPlugins.onError(r5)
        L30:
            return
        L31:
            r4 = move-exception
            io.reactivex.exceptions.Exceptions.throwIfFatal(r4)
            io.reactivex.exceptions.CompositeException r5 = new io.reactivex.exceptions.CompositeException
            java.lang.Throwable[] r3 = new java.lang.Throwable[r3]
            r3[r2] = r1
            r3[r0] = r4
            r5.<init>(r3)
            io.reactivex.plugins.RxJavaPlugins.onError(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.observers.SafeObserver.onNextNoSubscription():void");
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
    public void onError(java.lang.Throwable r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r8.done
            if (r0 == 0) goto Ld
            io.reactivex.plugins.RxJavaPlugins.onError(r9)
            return
        Ld:
            r0 = 1
            r8.done = r0
            io.reactivex.disposables.Disposable r1 = r8.s
            r2 = 0
            r3 = 2
            if (r1 != 0) goto L60
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r4 = "Subscription not set!"
            r1.<init>(r4)
            r4 = 3
            io.reactivex.Observer<? super T> r5 = r8.actual     // Catch: java.lang.Throwable -> L4b
            io.reactivex.internal.disposables.EmptyDisposable r6 = io.reactivex.internal.disposables.EmptyDisposable.INSTANCE     // Catch: java.lang.Throwable -> L4b
            r5.onSubscribe(r6)     // Catch: java.lang.Throwable -> L4b
            io.reactivex.Observer<? super T> r5 = r8.actual     // Catch: java.lang.Throwable -> L36
            io.reactivex.exceptions.CompositeException r6 = new io.reactivex.exceptions.CompositeException     // Catch: java.lang.Throwable -> L36
            java.lang.Throwable[] r7 = new java.lang.Throwable[r3]     // Catch: java.lang.Throwable -> L36
            r7[r2] = r9     // Catch: java.lang.Throwable -> L36
            r7[r0] = r1     // Catch: java.lang.Throwable -> L36
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L36
            r5.onError(r6)     // Catch: java.lang.Throwable -> L36
            goto L4a
        L36:
            r5 = move-exception
            io.reactivex.exceptions.Exceptions.throwIfFatal(r5)
            io.reactivex.exceptions.CompositeException r6 = new io.reactivex.exceptions.CompositeException
            java.lang.Throwable[] r4 = new java.lang.Throwable[r4]
            r4[r2] = r9
            r4[r0] = r1
            r4[r3] = r5
            r6.<init>(r4)
            io.reactivex.plugins.RxJavaPlugins.onError(r6)
        L4a:
            return
        L4b:
            r5 = move-exception
            io.reactivex.exceptions.Exceptions.throwIfFatal(r5)
            io.reactivex.exceptions.CompositeException r6 = new io.reactivex.exceptions.CompositeException
            java.lang.Throwable[] r4 = new java.lang.Throwable[r4]
            r4[r2] = r9
            r4[r0] = r1
            r4[r3] = r5
            r6.<init>(r4)
            io.reactivex.plugins.RxJavaPlugins.onError(r6)
            return
        L60:
            if (r9 != 0) goto L69
            java.lang.NullPointerException r9 = new java.lang.NullPointerException
            java.lang.String r1 = "onError called with null. Null values are generally not allowed in 2.x operators and sources."
            r9.<init>(r1)
        L69:
            io.reactivex.Observer<? super T> r1 = r8.actual     // Catch: java.lang.Throwable -> L6f
            r1.onError(r9)     // Catch: java.lang.Throwable -> L6f
            goto L81
        L6f:
            r1 = move-exception
            io.reactivex.exceptions.Exceptions.throwIfFatal(r1)
            io.reactivex.exceptions.CompositeException r4 = new io.reactivex.exceptions.CompositeException
            java.lang.Throwable[] r3 = new java.lang.Throwable[r3]
            r3[r2] = r9
            r3[r0] = r1
            r4.<init>(r3)
            io.reactivex.plugins.RxJavaPlugins.onError(r4)
        L81:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.observers.SafeObserver.onError(java.lang.Throwable):void");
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
            boolean r0 = r1.done
            if (r0 == 0) goto La
            return
        La:
            r0 = 1
            r1.done = r0
            io.reactivex.disposables.Disposable r0 = r1.s
            if (r0 != 0) goto L15
            r1.onCompleteNoSubscription()
            return
        L15:
            io.reactivex.Observer<? super T> r0 = r1.actual     // Catch: java.lang.Throwable -> L1b
            r0.onComplete()     // Catch: java.lang.Throwable -> L1b
            goto L22
        L1b:
            r0 = move-exception
            io.reactivex.exceptions.Exceptions.throwIfFatal(r0)
            io.reactivex.plugins.RxJavaPlugins.onError(r0)
        L22:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.observers.SafeObserver.onComplete():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void onCompleteNoSubscription() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Subscription not set!"
            r0.<init>(r1)
            r1 = 1
            r2 = 0
            r3 = 2
            io.reactivex.Observer<? super T> r4 = r6.actual     // Catch: java.lang.Throwable -> L2f
            io.reactivex.internal.disposables.EmptyDisposable r5 = io.reactivex.internal.disposables.EmptyDisposable.INSTANCE     // Catch: java.lang.Throwable -> L2f
            r4.onSubscribe(r5)     // Catch: java.lang.Throwable -> L2f
            io.reactivex.Observer<? super T> r4 = r6.actual     // Catch: java.lang.Throwable -> L1c
            r4.onError(r0)     // Catch: java.lang.Throwable -> L1c
            goto L2e
        L1c:
            r4 = move-exception
            io.reactivex.exceptions.Exceptions.throwIfFatal(r4)
            io.reactivex.exceptions.CompositeException r5 = new io.reactivex.exceptions.CompositeException
            java.lang.Throwable[] r3 = new java.lang.Throwable[r3]
            r3[r2] = r0
            r3[r1] = r4
            r5.<init>(r3)
            io.reactivex.plugins.RxJavaPlugins.onError(r5)
        L2e:
            return
        L2f:
            r4 = move-exception
            io.reactivex.exceptions.Exceptions.throwIfFatal(r4)
            io.reactivex.exceptions.CompositeException r5 = new io.reactivex.exceptions.CompositeException
            java.lang.Throwable[] r3 = new java.lang.Throwable[r3]
            r3[r2] = r0
            r3[r1] = r4
            r5.<init>(r3)
            io.reactivex.plugins.RxJavaPlugins.onError(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.observers.SafeObserver.onCompleteNoSubscription():void");
    }
}
