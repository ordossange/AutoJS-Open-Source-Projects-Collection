package android.view;

import android.os.Bundle;
import android.view.SavedStateRegistryOwner;
import android.view.viewmodel.CreationExtras;
import kotlin.Metadata;

/* JADX INFO: compiled from: SavedStateHandleSupport.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a1\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u000bH\u0007¢\u0006\u0004\b\t\u0010\f\u001a!\u0010\u000f\u001a\u00020\u000e\"\f\b\u0000\u0010\r*\u00020\u0000*\u00020\u0002*\u00028\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\"\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00000\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013\"\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015\"\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013\"\u0018\u0010\u001c\u001a\u00020\u0019*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\"\u0018\u0010 \u001a\u00020\u001d*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Landroidx/savedstate/SavedStateRegistryOwner;", "savedStateRegistryOwner", "Landroidx/lifecycle/ViewModelStoreOwner;", "viewModelStoreOwner", "", "key", "Landroid/os/Bundle;", "defaultArgs", "Landroidx/lifecycle/SavedStateHandle;", "createSavedStateHandle", "(Landroidx/savedstate/SavedStateRegistryOwner;Landroidx/lifecycle/ViewModelStoreOwner;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/lifecycle/SavedStateHandle;", "Landroidx/lifecycle/viewmodel/CreationExtras;", "(Landroidx/lifecycle/viewmodel/CreationExtras;)Landroidx/lifecycle/SavedStateHandle;", "T", "", "enableSavedStateHandles", "(Landroidx/savedstate/SavedStateRegistryOwner;)V", "Landroidx/lifecycle/viewmodel/CreationExtras$Key;", "DEFAULT_ARGS_KEY", "Landroidx/lifecycle/viewmodel/CreationExtras$Key;", "SAVED_STATE_KEY", "Ljava/lang/String;", "SAVED_STATE_REGISTRY_OWNER_KEY", "VIEWMODEL_KEY", "VIEW_MODEL_STORE_OWNER_KEY", "Landroidx/lifecycle/SavedStateHandlesProvider;", "getSavedStateHandlesProvider", "(Landroidx/savedstate/SavedStateRegistryOwner;)Landroidx/lifecycle/SavedStateHandlesProvider;", "savedStateHandlesProvider", "Landroidx/lifecycle/SavedStateHandlesVM;", "getSavedStateHandlesVM", "(Landroidx/lifecycle/ViewModelStoreOwner;)Landroidx/lifecycle/SavedStateHandlesVM;", "savedStateHandlesVM", "lifecycle-viewmodel-savedstate_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SavedStateHandleSupport {
    public static final CreationExtras.Key<Bundle> DEFAULT_ARGS_KEY;
    private static final String SAVED_STATE_KEY = "androidx.lifecycle.internal.SavedStateHandlesProvider";
    public static final CreationExtras.Key<SavedStateRegistryOwner> SAVED_STATE_REGISTRY_OWNER_KEY;
    private static final String VIEWMODEL_KEY = "androidx.lifecycle.internal.SavedStateHandlesVM";
    public static final CreationExtras.Key<ViewModelStoreOwner> VIEW_MODEL_STORE_OWNER_KEY;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final <T extends android.view.SavedStateRegistryOwner & android.view.ViewModelStoreOwner> void enableSavedStateHandles(T r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            androidx.lifecycle.Lifecycle r0 = r4.getLifecycle()
            androidx.lifecycle.Lifecycle$State r0 = r0.getCurrentState()
            androidx.lifecycle.Lifecycle$State r1 = androidx.lifecycle.Lifecycle.State.INITIALIZED
            if (r0 == r1) goto L27
            androidx.lifecycle.Lifecycle$State r1 = androidx.lifecycle.Lifecycle.State.CREATED
            if (r0 != r1) goto L1b
            goto L27
        L1b:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Failed requirement."
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
        L27:
            androidx.savedstate.SavedStateRegistry r0 = r4.getSavedStateRegistry()
            java.lang.String r1 = "androidx.lifecycle.internal.SavedStateHandlesProvider"
            androidx.savedstate.SavedStateRegistry$SavedStateProvider r0 = r0.getSavedStateProvider(r1)
            if (r0 != 0) goto L57
            androidx.lifecycle.SavedStateHandlesProvider r0 = new androidx.lifecycle.SavedStateHandlesProvider
            androidx.savedstate.SavedStateRegistry r2 = r4.getSavedStateRegistry()
            r3 = r4
            androidx.lifecycle.ViewModelStoreOwner r3 = (android.view.ViewModelStoreOwner) r3
            r0.<init>(r2, r3)
            androidx.savedstate.SavedStateRegistry r2 = r4.getSavedStateRegistry()
            r3 = r0
            androidx.savedstate.SavedStateRegistry$SavedStateProvider r3 = (androidx.savedstate.SavedStateRegistry.SavedStateProvider) r3
            r2.registerSavedStateProvider(r1, r3)
            androidx.lifecycle.Lifecycle r4 = r4.getLifecycle()
            androidx.lifecycle.SavedStateHandleAttacher r1 = new androidx.lifecycle.SavedStateHandleAttacher
            r1.<init>(r0)
            androidx.lifecycle.LifecycleObserver r1 = (android.view.LifecycleObserver) r1
            r4.addObserver(r1)
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.SavedStateHandleSupport.enableSavedStateHandles(androidx.savedstate.SavedStateRegistryOwner):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final android.view.SavedStateHandle createSavedStateHandle(android.view.SavedStateRegistryOwner r1, android.view.ViewModelStoreOwner r2, java.lang.String r3, android.os.Bundle r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.lifecycle.SavedStateHandlesProvider r1 = getSavedStateHandlesProvider(r1)
            androidx.lifecycle.SavedStateHandlesVM r2 = getSavedStateHandlesVM(r2)
            java.util.Map r0 = r2.getHandles()
            java.lang.Object r0 = r0.get(r3)
            androidx.lifecycle.SavedStateHandle r0 = (android.view.SavedStateHandle) r0
            if (r0 != 0) goto L2a
            androidx.lifecycle.SavedStateHandle$Companion r0 = android.view.SavedStateHandle.INSTANCE
            android.os.Bundle r1 = r1.consumeRestoredStateForKey(r3)
            androidx.lifecycle.SavedStateHandle r0 = r0.createHandle(r1, r4)
            java.util.Map r1 = r2.getHandles()
            r1.put(r3, r0)
        L2a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.SavedStateHandleSupport.createSavedStateHandle(androidx.savedstate.SavedStateRegistryOwner, androidx.lifecycle.ViewModelStoreOwner, java.lang.String, android.os.Bundle):androidx.lifecycle.SavedStateHandle");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final android.view.SavedStateHandle createSavedStateHandle(android.view.viewmodel.CreationExtras r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            androidx.lifecycle.viewmodel.CreationExtras$Key<androidx.savedstate.SavedStateRegistryOwner> r0 = android.view.SavedStateHandleSupport.SAVED_STATE_REGISTRY_OWNER_KEY
            java.lang.Object r0 = r4.get(r0)
            androidx.savedstate.SavedStateRegistryOwner r0 = (android.view.SavedStateRegistryOwner) r0
            if (r0 == 0) goto L45
            androidx.lifecycle.viewmodel.CreationExtras$Key<androidx.lifecycle.ViewModelStoreOwner> r1 = android.view.SavedStateHandleSupport.VIEW_MODEL_STORE_OWNER_KEY
            java.lang.Object r1 = r4.get(r1)
            androidx.lifecycle.ViewModelStoreOwner r1 = (android.view.ViewModelStoreOwner) r1
            if (r1 == 0) goto L3d
            androidx.lifecycle.viewmodel.CreationExtras$Key<android.os.Bundle> r2 = android.view.SavedStateHandleSupport.DEFAULT_ARGS_KEY
            java.lang.Object r2 = r4.get(r2)
            android.os.Bundle r2 = (android.os.Bundle) r2
            androidx.lifecycle.viewmodel.CreationExtras$Key<java.lang.String> r3 = androidx.lifecycle.ViewModelProvider.NewInstanceFactory.VIEW_MODEL_KEY
            java.lang.Object r4 = r4.get(r3)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L35
            androidx.lifecycle.SavedStateHandle r4 = createSavedStateHandle(r0, r1, r4, r2)
            return r4
        L35:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "CreationExtras must have a value by `VIEW_MODEL_KEY`"
            r4.<init>(r0)
            throw r4
        L3d:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`"
            r4.<init>(r0)
            throw r4
        L45:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`"
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.SavedStateHandleSupport.createSavedStateHandle(androidx.lifecycle.viewmodel.CreationExtras):androidx.lifecycle.SavedStateHandle");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final android.view.SavedStateHandlesProvider getSavedStateHandlesProvider(android.view.SavedStateRegistryOwner r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            androidx.savedstate.SavedStateRegistry r1 = r1.getSavedStateRegistry()
            java.lang.String r0 = "androidx.lifecycle.internal.SavedStateHandlesProvider"
            androidx.savedstate.SavedStateRegistry$SavedStateProvider r1 = r1.getSavedStateProvider(r0)
            boolean r0 = r1 instanceof android.view.SavedStateHandlesProvider
            if (r0 == 0) goto L1b
            androidx.lifecycle.SavedStateHandlesProvider r1 = (android.view.SavedStateHandlesProvider) r1
            goto L1c
        L1b:
            r1 = 0
        L1c:
            if (r1 == 0) goto L1f
            return r1
        L1f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.SavedStateHandleSupport.getSavedStateHandlesProvider(androidx.savedstate.SavedStateRegistryOwner):androidx.lifecycle.SavedStateHandlesProvider");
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
            androidx.lifecycle.SavedStateHandleSupport$SAVED_STATE_REGISTRY_OWNER_KEY$1 r0 = new androidx.lifecycle.SavedStateHandleSupport$SAVED_STATE_REGISTRY_OWNER_KEY$1
            r0.<init>()
            androidx.lifecycle.viewmodel.CreationExtras$Key r0 = (androidx.lifecycle.viewmodel.CreationExtras.Key) r0
            android.view.SavedStateHandleSupport.SAVED_STATE_REGISTRY_OWNER_KEY = r0
            androidx.lifecycle.SavedStateHandleSupport$VIEW_MODEL_STORE_OWNER_KEY$1 r0 = new androidx.lifecycle.SavedStateHandleSupport$VIEW_MODEL_STORE_OWNER_KEY$1
            r0.<init>()
            androidx.lifecycle.viewmodel.CreationExtras$Key r0 = (androidx.lifecycle.viewmodel.CreationExtras.Key) r0
            android.view.SavedStateHandleSupport.VIEW_MODEL_STORE_OWNER_KEY = r0
            androidx.lifecycle.SavedStateHandleSupport$DEFAULT_ARGS_KEY$1 r0 = new androidx.lifecycle.SavedStateHandleSupport$DEFAULT_ARGS_KEY$1
            r0.<init>()
            androidx.lifecycle.viewmodel.CreationExtras$Key r0 = (androidx.lifecycle.viewmodel.CreationExtras.Key) r0
            android.view.SavedStateHandleSupport.DEFAULT_ARGS_KEY = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.SavedStateHandleSupport.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final android.view.SavedStateHandlesVM getSavedStateHandlesVM(android.view.ViewModelStoreOwner r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder r0 = new androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder
            r0.<init>()
            androidx.lifecycle.SavedStateHandleSupport$savedStateHandlesVM$1$1 r1 = android.view.SavedStateHandleSupport$savedStateHandlesVM$1$1.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.Class<androidx.lifecycle.SavedStateHandlesVM> r2 = android.view.SavedStateHandlesVM.class
            kotlin.reflect.KClass r2 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r2)
            r0.addInitializer(r2, r1)
            androidx.lifecycle.ViewModelProvider$Factory r0 = r0.build()
            androidx.lifecycle.ViewModelProvider r1 = new androidx.lifecycle.ViewModelProvider
            r1.<init>(r3, r0)
            java.lang.String r3 = "androidx.lifecycle.internal.SavedStateHandlesVM"
            java.lang.Class<androidx.lifecycle.SavedStateHandlesVM> r0 = android.view.SavedStateHandlesVM.class
            androidx.lifecycle.ViewModel r3 = r1.get(r3, r0)
            androidx.lifecycle.SavedStateHandlesVM r3 = (android.view.SavedStateHandlesVM) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.SavedStateHandleSupport.getSavedStateHandlesVM(androidx.lifecycle.ViewModelStoreOwner):androidx.lifecycle.SavedStateHandlesVM");
    }
}
