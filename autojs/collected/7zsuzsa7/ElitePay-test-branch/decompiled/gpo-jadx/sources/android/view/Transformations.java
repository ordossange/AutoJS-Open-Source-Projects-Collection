package android.view;

import kotlin.Metadata;

/* JADX INFO: compiled from: Transformations.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a%\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001aI\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00012\u001c\u0010\u0007\u001a\u0018\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\u0006\u0012\t\u0012\u00078\u0001¢\u0006\u0002\b\u00060\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a?\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\nH\u0007¢\u0006\u0004\b\b\u0010\f\u001aQ\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00012$\u0010\u0007\u001a \u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\u0006\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0001¢\u0006\u0002\b\u00060\u0005H\u0007¢\u0006\u0004\b\r\u0010\t\u001aE\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\f¨\u0006\u000f"}, d2 = {"X", "Landroidx/lifecycle/LiveData;", "distinctUntilChanged", "(Landroidx/lifecycle/LiveData;)Landroidx/lifecycle/LiveData;", "Y", "Lkotlin/Function1;", "Lkotlin/jvm/JvmSuppressWildcards;", "transform", "map", "(Landroidx/lifecycle/LiveData;Lkotlin/jvm/functions/Function1;)Landroidx/lifecycle/LiveData;", "Landroidx/arch/core/util/Function;", "mapFunction", "(Landroidx/lifecycle/LiveData;Landroidx/arch/core/util/Function;)Landroidx/lifecycle/LiveData;", "switchMap", "switchMapFunction", "lifecycle-livedata_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class Transformations {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final <X, Y> android.view.LiveData<Y> map(android.view.LiveData<X> r2, kotlin.jvm.functions.Function1<X, Y> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "transform"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            androidx.lifecycle.MediatorLiveData r0 = new androidx.lifecycle.MediatorLiveData
            r0.<init>()
            androidx.lifecycle.Transformations$map$1 r1 = new androidx.lifecycle.Transformations$map$1
            r1.<init>(r0, r3)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0 r3 = new androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0
            r3.<init>(r1)
            androidx.lifecycle.Observer r3 = (android.view.Observer) r3
            r0.addSource(r2, r3)
            androidx.lifecycle.LiveData r0 = (android.view.LiveData) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.Transformations.map(androidx.lifecycle.LiveData, kotlin.jvm.functions.Function1):androidx.lifecycle.LiveData");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Use kotlin functions, instead of outdated arch core Functions")
    public static final /* synthetic */ android.view.LiveData map(android.view.LiveData r2, androidx.arch.core.util.Function r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "mapFunction"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            androidx.lifecycle.MediatorLiveData r0 = new androidx.lifecycle.MediatorLiveData
            r0.<init>()
            androidx.lifecycle.Transformations$map$2 r1 = new androidx.lifecycle.Transformations$map$2
            r1.<init>(r0, r3)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0 r3 = new androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0
            r3.<init>(r1)
            androidx.lifecycle.Observer r3 = (android.view.Observer) r3
            r0.addSource(r2, r3)
            androidx.lifecycle.LiveData r0 = (android.view.LiveData) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.Transformations.map(androidx.lifecycle.LiveData, androidx.arch.core.util.Function):androidx.lifecycle.LiveData");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final <X, Y> android.view.LiveData<Y> switchMap(android.view.LiveData<X> r2, kotlin.jvm.functions.Function1<X, android.view.LiveData<Y>> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "transform"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            androidx.lifecycle.MediatorLiveData r0 = new androidx.lifecycle.MediatorLiveData
            r0.<init>()
            androidx.lifecycle.Transformations$switchMap$1 r1 = new androidx.lifecycle.Transformations$switchMap$1
            r1.<init>(r3, r0)
            androidx.lifecycle.Observer r1 = (android.view.Observer) r1
            r0.addSource(r2, r1)
            androidx.lifecycle.LiveData r0 = (android.view.LiveData) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.Transformations.switchMap(androidx.lifecycle.LiveData, kotlin.jvm.functions.Function1):androidx.lifecycle.LiveData");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Use kotlin functions, instead of outdated arch core Functions")
    public static final /* synthetic */ android.view.LiveData switchMap(android.view.LiveData r2, androidx.arch.core.util.Function r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "switchMapFunction"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            androidx.lifecycle.MediatorLiveData r0 = new androidx.lifecycle.MediatorLiveData
            r0.<init>()
            androidx.lifecycle.Transformations$switchMap$2 r1 = new androidx.lifecycle.Transformations$switchMap$2
            r1.<init>(r3, r0)
            androidx.lifecycle.Observer r1 = (android.view.Observer) r1
            r0.addSource(r2, r1)
            androidx.lifecycle.LiveData r0 = (android.view.LiveData) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.Transformations.switchMap(androidx.lifecycle.LiveData, androidx.arch.core.util.Function):androidx.lifecycle.LiveData");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final <X> android.view.LiveData<X> distinctUntilChanged(android.view.LiveData<X> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            androidx.lifecycle.MediatorLiveData r0 = new androidx.lifecycle.MediatorLiveData
            r0.<init>()
            kotlin.jvm.internal.Ref$BooleanRef r1 = new kotlin.jvm.internal.Ref$BooleanRef
            r1.<init>()
            r2 = 1
            r1.element = r2
            boolean r2 = r3.isInitialized()
            if (r2 == 0) goto L27
            java.lang.Object r2 = r3.getValue()
            r0.setValue(r2)
            r2 = 0
            r1.element = r2
        L27:
            androidx.lifecycle.Transformations$distinctUntilChanged$1 r2 = new androidx.lifecycle.Transformations$distinctUntilChanged$1
            r2.<init>(r0, r1)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0 r1 = new androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0
            r1.<init>(r2)
            androidx.lifecycle.Observer r1 = (android.view.Observer) r1
            r0.addSource(r3, r1)
            androidx.lifecycle.LiveData r0 = (android.view.LiveData) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.Transformations.distinctUntilChanged(androidx.lifecycle.LiveData):androidx.lifecycle.LiveData");
    }
}
