package io.reactivex.subjects;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class MaybeSubject<T> extends Maybe<T> implements MaybeObserver<T> {
    static final MaybeDisposable[] EMPTY;
    static final MaybeDisposable[] TERMINATED;
    Throwable error;
    final AtomicReference<MaybeDisposable<T>[]> observers;
    final AtomicBoolean once;
    T value;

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
            io.reactivex.subjects.MaybeSubject$MaybeDisposable[] r1 = new io.reactivex.subjects.MaybeSubject.MaybeDisposable[r0]
            io.reactivex.subjects.MaybeSubject.EMPTY = r1
            io.reactivex.subjects.MaybeSubject$MaybeDisposable[] r0 = new io.reactivex.subjects.MaybeSubject.MaybeDisposable[r0]
            io.reactivex.subjects.MaybeSubject.TERMINATED = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.MaybeSubject.<clinit>():void");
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
    public static <T> io.reactivex.subjects.MaybeSubject<T> create() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.subjects.MaybeSubject r0 = new io.reactivex.subjects.MaybeSubject
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.MaybeSubject.create():io.reactivex.subjects.MaybeSubject");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    MaybeSubject() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>()
            r2.once = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            io.reactivex.subjects.MaybeSubject$MaybeDisposable[] r1 = io.reactivex.subjects.MaybeSubject.EMPTY
            r0.<init>(r1)
            r2.observers = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.MaybeSubject.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.MaybeObserver
    public void onSubscribe(io.reactivex.disposables.Disposable r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.MaybeSubject$MaybeDisposable<T>[]> r0 = r2.observers
            java.lang.Object r0 = r0.get()
            io.reactivex.subjects.MaybeSubject$MaybeDisposable[] r1 = io.reactivex.subjects.MaybeSubject.TERMINATED
            if (r0 != r1) goto L12
            r3.dispose()
        L12:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.MaybeSubject.onSubscribe(io.reactivex.disposables.Disposable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.MaybeObserver
    public void onSuccess(T r5) {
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
            java.lang.String r0 = "Null values are not allowed in 2.x"
            r5.<init>(r0)
            r4.onError(r5)
            return
        L12:
            java.util.concurrent.atomic.AtomicBoolean r0 = r4.once
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 == 0) goto L35
            r4.value = r5
            java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.MaybeSubject$MaybeDisposable<T>[]> r0 = r4.observers
            io.reactivex.subjects.MaybeSubject$MaybeDisposable[] r2 = io.reactivex.subjects.MaybeSubject.TERMINATED
            java.lang.Object r0 = r0.getAndSet(r2)
            io.reactivex.subjects.MaybeSubject$MaybeDisposable[] r0 = (io.reactivex.subjects.MaybeSubject.MaybeDisposable[]) r0
            int r2 = r0.length
        L29:
            if (r1 >= r2) goto L35
            r3 = r0[r1]
            io.reactivex.MaybeObserver<? super T> r3 = r3.actual
            r3.onSuccess(r5)
            int r1 = r1 + 1
            goto L29
        L35:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.MaybeSubject.onSuccess(java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.MaybeObserver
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
            java.lang.String r0 = "Null errors are not allowed in 2.x"
            r5.<init>(r0)
        Le:
            java.util.concurrent.atomic.AtomicBoolean r0 = r4.once
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 == 0) goto L31
            r4.error = r5
            java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.MaybeSubject$MaybeDisposable<T>[]> r0 = r4.observers
            io.reactivex.subjects.MaybeSubject$MaybeDisposable[] r2 = io.reactivex.subjects.MaybeSubject.TERMINATED
            java.lang.Object r0 = r0.getAndSet(r2)
            io.reactivex.subjects.MaybeSubject$MaybeDisposable[] r0 = (io.reactivex.subjects.MaybeSubject.MaybeDisposable[]) r0
            int r2 = r0.length
        L25:
            if (r1 >= r2) goto L34
            r3 = r0[r1]
            io.reactivex.MaybeObserver<? super T> r3 = r3.actual
            r3.onError(r5)
            int r1 = r1 + 1
            goto L25
        L31:
            io.reactivex.plugins.RxJavaPlugins.onError(r5)
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.MaybeSubject.onError(java.lang.Throwable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.MaybeObserver
    public void onComplete() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicBoolean r0 = r4.once
            r1 = 1
            r2 = 0
            boolean r0 = r0.compareAndSet(r2, r1)
            if (r0 == 0) goto L26
            java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.MaybeSubject$MaybeDisposable<T>[]> r0 = r4.observers
            io.reactivex.subjects.MaybeSubject$MaybeDisposable[] r1 = io.reactivex.subjects.MaybeSubject.TERMINATED
            java.lang.Object r0 = r0.getAndSet(r1)
            io.reactivex.subjects.MaybeSubject$MaybeDisposable[] r0 = (io.reactivex.subjects.MaybeSubject.MaybeDisposable[]) r0
            int r1 = r0.length
        L1a:
            if (r2 >= r1) goto L26
            r3 = r0[r2]
            io.reactivex.MaybeObserver<? super T> r3 = r3.actual
            r3.onComplete()
            int r2 = r2 + 1
            goto L1a
        L26:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.MaybeSubject.onComplete():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // io.reactivex.Maybe
    protected void subscribeActual(io.reactivex.MaybeObserver<? super T> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.subjects.MaybeSubject$MaybeDisposable r0 = new io.reactivex.subjects.MaybeSubject$MaybeDisposable
            r0.<init>(r3, r2)
            r3.onSubscribe(r0)
            boolean r1 = r2.add(r0)
            if (r1 == 0) goto L1d
            boolean r3 = r0.isDisposed()
            if (r3 == 0) goto L30
            r2.remove(r0)
            goto L30
        L1d:
            java.lang.Throwable r0 = r2.error
            if (r0 == 0) goto L25
            r3.onError(r0)
            goto L30
        L25:
            T r0 = r2.value
            if (r0 != 0) goto L2d
            r3.onComplete()
            goto L30
        L2d:
            r3.onSuccess(r0)
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.MaybeSubject.subscribeActual(io.reactivex.MaybeObserver):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    boolean add(io.reactivex.subjects.MaybeSubject.MaybeDisposable<T> r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.MaybeSubject$MaybeDisposable<T>[]> r0 = r4.observers
            java.lang.Object r0 = r0.get()
            io.reactivex.subjects.MaybeSubject$MaybeDisposable[] r0 = (io.reactivex.subjects.MaybeSubject.MaybeDisposable[]) r0
            io.reactivex.subjects.MaybeSubject$MaybeDisposable[] r1 = io.reactivex.subjects.MaybeSubject.TERMINATED
            r2 = 0
            if (r0 != r1) goto L13
            return r2
        L13:
            int r1 = r0.length
            int r3 = r1 + 1
            io.reactivex.subjects.MaybeSubject$MaybeDisposable[] r3 = new io.reactivex.subjects.MaybeSubject.MaybeDisposable[r3]
            java.lang.System.arraycopy(r0, r2, r3, r2, r1)
            r3[r1] = r5
            java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.MaybeSubject$MaybeDisposable<T>[]> r1 = r4.observers
            boolean r0 = android.view.LifecycleKt$$ExternalSyntheticBackportWithForwarding0.m(r1, r0, r3)
            if (r0 == 0) goto L5
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.MaybeSubject.add(io.reactivex.subjects.MaybeSubject$MaybeDisposable):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void remove(io.reactivex.subjects.MaybeSubject.MaybeDisposable<T> r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.MaybeSubject$MaybeDisposable<T>[]> r0 = r6.observers
            java.lang.Object r0 = r0.get()
            io.reactivex.subjects.MaybeSubject$MaybeDisposable[] r0 = (io.reactivex.subjects.MaybeSubject.MaybeDisposable[]) r0
            int r1 = r0.length
            if (r1 != 0) goto L11
            return
        L11:
            r2 = 0
            r3 = r2
        L13:
            if (r3 >= r1) goto L1d
            r4 = r0[r3]
            if (r4 != r7) goto L1a
            goto L1e
        L1a:
            int r3 = r3 + 1
            goto L13
        L1d:
            r3 = -1
        L1e:
            if (r3 >= 0) goto L21
            return
        L21:
            r4 = 1
            if (r1 != r4) goto L27
            io.reactivex.subjects.MaybeSubject$MaybeDisposable[] r1 = io.reactivex.subjects.MaybeSubject.EMPTY
            goto L36
        L27:
            int r5 = r1 + (-1)
            io.reactivex.subjects.MaybeSubject$MaybeDisposable[] r5 = new io.reactivex.subjects.MaybeSubject.MaybeDisposable[r5]
            java.lang.System.arraycopy(r0, r2, r5, r2, r3)
            int r2 = r3 + 1
            int r1 = r1 - r3
            int r1 = r1 - r4
            java.lang.System.arraycopy(r0, r2, r5, r3, r1)
            r1 = r5
        L36:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.MaybeSubject$MaybeDisposable<T>[]> r2 = r6.observers
            boolean r0 = android.view.LifecycleKt$$ExternalSyntheticBackportWithForwarding0.m(r2, r0, r1)
            if (r0 == 0) goto L5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.MaybeSubject.remove(io.reactivex.subjects.MaybeSubject$MaybeDisposable):void");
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
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.MaybeSubject$MaybeDisposable<T>[]> r0 = r2.observers
            java.lang.Object r0 = r0.get()
            io.reactivex.subjects.MaybeSubject$MaybeDisposable[] r1 = io.reactivex.subjects.MaybeSubject.TERMINATED
            if (r0 != r1) goto L12
            T r0 = r2.value
            return r0
        L12:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.MaybeSubject.getValue():java.lang.Object");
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
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.MaybeSubject$MaybeDisposable<T>[]> r0 = r2.observers
            java.lang.Object r0 = r0.get()
            io.reactivex.subjects.MaybeSubject$MaybeDisposable[] r1 = io.reactivex.subjects.MaybeSubject.TERMINATED
            if (r0 != r1) goto L15
            T r0 = r2.value
            if (r0 == 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.MaybeSubject.hasValue():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.Throwable getThrowable() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.MaybeSubject$MaybeDisposable<T>[]> r0 = r2.observers
            java.lang.Object r0 = r0.get()
            io.reactivex.subjects.MaybeSubject$MaybeDisposable[] r1 = io.reactivex.subjects.MaybeSubject.TERMINATED
            if (r0 != r1) goto L12
            java.lang.Throwable r0 = r2.error
            return r0
        L12:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.MaybeSubject.getThrowable():java.lang.Throwable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean hasThrowable() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.MaybeSubject$MaybeDisposable<T>[]> r0 = r2.observers
            java.lang.Object r0 = r0.get()
            io.reactivex.subjects.MaybeSubject$MaybeDisposable[] r1 = io.reactivex.subjects.MaybeSubject.TERMINATED
            if (r0 != r1) goto L15
            java.lang.Throwable r0 = r2.error
            if (r0 == 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.MaybeSubject.hasThrowable():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean hasComplete() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.MaybeSubject$MaybeDisposable<T>[]> r0 = r2.observers
            java.lang.Object r0 = r0.get()
            io.reactivex.subjects.MaybeSubject$MaybeDisposable[] r1 = io.reactivex.subjects.MaybeSubject.TERMINATED
            if (r0 != r1) goto L19
            T r0 = r2.value
            if (r0 != 0) goto L19
            java.lang.Throwable r0 = r2.error
            if (r0 != 0) goto L19
            r0 = 1
            goto L1a
        L19:
            r0 = 0
        L1a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.MaybeSubject.hasComplete():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean hasObservers() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.MaybeSubject$MaybeDisposable<T>[]> r0 = r1.observers
            java.lang.Object r0 = r0.get()
            io.reactivex.subjects.MaybeSubject$MaybeDisposable[] r0 = (io.reactivex.subjects.MaybeSubject.MaybeDisposable[]) r0
            int r0 = r0.length
            if (r0 == 0) goto L12
            r0 = 1
            goto L13
        L12:
            r0 = 0
        L13:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.MaybeSubject.hasObservers():boolean");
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
            java.util.concurrent.atomic.AtomicReference<io.reactivex.subjects.MaybeSubject$MaybeDisposable<T>[]> r0 = r1.observers
            java.lang.Object r0 = r0.get()
            io.reactivex.subjects.MaybeSubject$MaybeDisposable[] r0 = (io.reactivex.subjects.MaybeSubject.MaybeDisposable[]) r0
            int r0 = r0.length
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.MaybeSubject.observerCount():int");
    }

    static final class MaybeDisposable<T> extends AtomicReference<MaybeSubject<T>> implements Disposable {
        private static final long serialVersionUID = -7650903191002190468L;
        final MaybeObserver<? super T> actual;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        MaybeDisposable(io.reactivex.MaybeObserver<? super T> r2, io.reactivex.subjects.MaybeSubject<T> r3) {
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
                r1.lazySet(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.MaybeSubject.MaybeDisposable.<init>(io.reactivex.MaybeObserver, io.reactivex.subjects.MaybeSubject):void");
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
                r0 = 0
                java.lang.Object r0 = r1.getAndSet(r0)
                io.reactivex.subjects.MaybeSubject r0 = (io.reactivex.subjects.MaybeSubject) r0
                if (r0 == 0) goto L11
                r0.remove(r1)
            L11:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.MaybeSubject.MaybeDisposable.dispose():void");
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
                java.lang.Object r0 = r1.get()
                if (r0 != 0) goto Ld
                r0 = 1
                goto Le
            Ld:
                r0 = 0
            Le:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.MaybeSubject.MaybeDisposable.isDisposed():boolean");
        }
    }
}
