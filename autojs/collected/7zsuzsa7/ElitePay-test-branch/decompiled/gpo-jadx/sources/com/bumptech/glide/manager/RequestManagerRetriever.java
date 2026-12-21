package com.bumptech.glide.manager;

import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.collection.ArrayMap;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class RequestManagerRetriever implements Handler.Callback {
    private static final RequestManagerFactory DEFAULT_FACTORY;
    private static final String FRAGMENT_INDEX_KEY = "key";
    static final String FRAGMENT_TAG = "com.bumptech.glide.manager";
    private static final int ID_REMOVE_FRAGMENT_MANAGER = 1;
    private static final int ID_REMOVE_SUPPORT_FRAGMENT_MANAGER = 2;
    private static final String TAG = "RMRetriever";
    private volatile RequestManager applicationManager;
    private final RequestManagerFactory factory;
    private final Handler handler;
    final Map<FragmentManager, RequestManagerFragment> pendingRequestManagerFragments;
    final Map<androidx.fragment.app.FragmentManager, SupportRequestManagerFragment> pendingSupportRequestManagerFragments;
    private final Bundle tempBundle;
    private final ArrayMap<View, Fragment> tempViewToFragment;
    private final ArrayMap<View, androidx.fragment.app.Fragment> tempViewToSupportFragment;

    public interface RequestManagerFactory {
        RequestManager build(Glide glide, Lifecycle lifecycle, RequestManagerTreeNode requestManagerTreeNode, Context context);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public RequestManagerRetriever(com.bumptech.glide.manager.RequestManagerRetriever.RequestManagerFactory r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.pendingRequestManagerFragments = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.pendingSupportRequestManagerFragments = r0
            androidx.collection.ArrayMap r0 = new androidx.collection.ArrayMap
            r0.<init>()
            r1.tempViewToSupportFragment = r0
            androidx.collection.ArrayMap r0 = new androidx.collection.ArrayMap
            r0.<init>()
            r1.tempViewToFragment = r0
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r1.tempBundle = r0
            if (r2 == 0) goto L2e
            goto L30
        L2e:
            com.bumptech.glide.manager.RequestManagerRetriever$RequestManagerFactory r2 = com.bumptech.glide.manager.RequestManagerRetriever.DEFAULT_FACTORY
        L30:
            r1.factory = r2
            android.os.Handler r2 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r2.<init>(r0, r1)
            r1.handler = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.RequestManagerRetriever.<init>(com.bumptech.glide.manager.RequestManagerRetriever$RequestManagerFactory):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.RequestManager getApplicationManager(android.content.Context r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.RequestManager r0 = r4.applicationManager
            if (r0 != 0) goto L31
            monitor-enter(r4)
            com.bumptech.glide.RequestManager r0 = r4.applicationManager     // Catch: java.lang.Throwable -> L2e
            if (r0 != 0) goto L2c
            android.content.Context r0 = r5.getApplicationContext()     // Catch: java.lang.Throwable -> L2e
            com.bumptech.glide.Glide r0 = com.bumptech.glide.Glide.get(r0)     // Catch: java.lang.Throwable -> L2e
            com.bumptech.glide.manager.RequestManagerRetriever$RequestManagerFactory r1 = r4.factory     // Catch: java.lang.Throwable -> L2e
            com.bumptech.glide.manager.ApplicationLifecycle r2 = new com.bumptech.glide.manager.ApplicationLifecycle     // Catch: java.lang.Throwable -> L2e
            r2.<init>()     // Catch: java.lang.Throwable -> L2e
            com.bumptech.glide.manager.EmptyRequestManagerTreeNode r3 = new com.bumptech.glide.manager.EmptyRequestManagerTreeNode     // Catch: java.lang.Throwable -> L2e
            r3.<init>()     // Catch: java.lang.Throwable -> L2e
            android.content.Context r5 = r5.getApplicationContext()     // Catch: java.lang.Throwable -> L2e
            com.bumptech.glide.RequestManager r5 = r1.build(r0, r2, r3, r5)     // Catch: java.lang.Throwable -> L2e
            r4.applicationManager = r5     // Catch: java.lang.Throwable -> L2e
        L2c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2e
            goto L31
        L2e:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2e
            throw r5
        L31:
            com.bumptech.glide.RequestManager r5 = r4.applicationManager
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.RequestManagerRetriever.getApplicationManager(android.content.Context):com.bumptech.glide.RequestManager");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.bumptech.glide.RequestManager get(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L3b
            boolean r0 = com.bumptech.glide.util.Util.isOnMainThread()
            if (r0 == 0) goto L36
            boolean r0 = r2 instanceof android.app.Application
            if (r0 != 0) goto L36
            boolean r0 = r2 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L1c
            androidx.fragment.app.FragmentActivity r2 = (androidx.fragment.app.FragmentActivity) r2
            com.bumptech.glide.RequestManager r2 = r1.get(r2)
            return r2
        L1c:
            boolean r0 = r2 instanceof android.app.Activity
            if (r0 == 0) goto L27
            android.app.Activity r2 = (android.app.Activity) r2
            com.bumptech.glide.RequestManager r2 = r1.get(r2)
            return r2
        L27:
            boolean r0 = r2 instanceof android.content.ContextWrapper
            if (r0 == 0) goto L36
            android.content.ContextWrapper r2 = (android.content.ContextWrapper) r2
            android.content.Context r2 = r2.getBaseContext()
            com.bumptech.glide.RequestManager r2 = r1.get(r2)
            return r2
        L36:
            com.bumptech.glide.RequestManager r2 = r1.getApplicationManager(r2)
            return r2
        L3b:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "You cannot start a load on a null Context"
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.RequestManagerRetriever.get(android.content.Context):com.bumptech.glide.RequestManager");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.bumptech.glide.RequestManager get(androidx.fragment.app.FragmentActivity r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = com.bumptech.glide.util.Util.isOnBackgroundThread()
            if (r0 == 0) goto L14
            android.content.Context r4 = r4.getApplicationContext()
            com.bumptech.glide.RequestManager r4 = r3.get(r4)
            return r4
        L14:
            assertNotDestroyed(r4)
            androidx.fragment.app.FragmentManager r0 = r4.getSupportFragmentManager()
            r1 = 0
            boolean r2 = isActivityVisible(r4)
            com.bumptech.glide.RequestManager r4 = r3.supportFragmentGet(r4, r0, r1, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.RequestManagerRetriever.get(androidx.fragment.app.FragmentActivity):com.bumptech.glide.RequestManager");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.bumptech.glide.RequestManager get(androidx.fragment.app.Fragment r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.fragment.app.FragmentActivity r0 = r4.getActivity()
            java.lang.String r1 = "You cannot start a load on a fragment before it is attached or after it is destroyed"
            com.bumptech.glide.util.Preconditions.checkNotNull(r0, r1)
            boolean r0 = com.bumptech.glide.util.Util.isOnBackgroundThread()
            if (r0 == 0) goto L21
            androidx.fragment.app.FragmentActivity r4 = r4.getActivity()
            android.content.Context r4 = r4.getApplicationContext()
            com.bumptech.glide.RequestManager r4 = r3.get(r4)
            return r4
        L21:
            androidx.fragment.app.FragmentManager r0 = r4.getChildFragmentManager()
            androidx.fragment.app.FragmentActivity r1 = r4.getActivity()
            boolean r2 = r4.isVisible()
            com.bumptech.glide.RequestManager r4 = r3.supportFragmentGet(r1, r0, r4, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.RequestManagerRetriever.get(androidx.fragment.app.Fragment):com.bumptech.glide.RequestManager");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.bumptech.glide.RequestManager get(android.app.Activity r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = com.bumptech.glide.util.Util.isOnBackgroundThread()
            if (r0 == 0) goto L14
            android.content.Context r4 = r4.getApplicationContext()
            com.bumptech.glide.RequestManager r4 = r3.get(r4)
            return r4
        L14:
            assertNotDestroyed(r4)
            android.app.FragmentManager r0 = r4.getFragmentManager()
            r1 = 0
            boolean r2 = isActivityVisible(r4)
            com.bumptech.glide.RequestManager r4 = r3.fragmentGet(r4, r0, r1, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.RequestManagerRetriever.get(android.app.Activity):com.bumptech.glide.RequestManager");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.bumptech.glide.RequestManager get(android.view.View r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = com.bumptech.glide.util.Util.isOnBackgroundThread()
            if (r0 == 0) goto L18
            android.content.Context r3 = r3.getContext()
            android.content.Context r3 = r3.getApplicationContext()
            com.bumptech.glide.RequestManager r3 = r2.get(r3)
            return r3
        L18:
            com.bumptech.glide.util.Preconditions.checkNotNull(r3)
            android.content.Context r0 = r3.getContext()
            java.lang.String r1 = "Unable to obtain a request manager for a view without a Context"
            com.bumptech.glide.util.Preconditions.checkNotNull(r0, r1)
            android.content.Context r0 = r3.getContext()
            android.app.Activity r0 = r2.findActivity(r0)
            if (r0 != 0) goto L3b
            android.content.Context r3 = r3.getContext()
            android.content.Context r3 = r3.getApplicationContext()
            com.bumptech.glide.RequestManager r3 = r2.get(r3)
            return r3
        L3b:
            boolean r1 = r0 instanceof androidx.fragment.app.FragmentActivity
            if (r1 == 0) goto L52
            r1 = r0
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            androidx.fragment.app.Fragment r3 = r2.findSupportFragment(r3, r1)
            if (r3 == 0) goto L4d
            com.bumptech.glide.RequestManager r3 = r2.get(r3)
            goto L51
        L4d:
            com.bumptech.glide.RequestManager r3 = r2.get(r0)
        L51:
            return r3
        L52:
            android.app.Fragment r3 = r2.findFragment(r3, r0)
            if (r3 != 0) goto L5d
            com.bumptech.glide.RequestManager r3 = r2.get(r0)
            return r3
        L5d:
            com.bumptech.glide.RequestManager r3 = r2.get(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.RequestManagerRetriever.get(android.view.View):com.bumptech.glide.RequestManager");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void findAllSupportFragmentsWithViews(java.util.Collection<androidx.fragment.app.Fragment> r2, java.util.Map<android.view.View, androidx.fragment.app.Fragment> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto L8
            return
        L8:
            java.util.Iterator r2 = r2.iterator()
        Lc:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r2.next()
            androidx.fragment.app.Fragment r0 = (androidx.fragment.app.Fragment) r0
            if (r0 == 0) goto Lc
            android.view.View r1 = r0.getView()
            if (r1 != 0) goto L21
            goto Lc
        L21:
            android.view.View r1 = r0.getView()
            r3.put(r1, r0)
            androidx.fragment.app.FragmentManager r0 = r0.getChildFragmentManager()
            java.util.List r0 = r0.getFragments()
            findAllSupportFragmentsWithViews(r0, r3)
            goto Lc
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.RequestManagerRetriever.findAllSupportFragmentsWithViews(java.util.Collection, java.util.Map):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private androidx.fragment.app.Fragment findSupportFragment(android.view.View r3, androidx.fragment.app.FragmentActivity r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.collection.ArrayMap<android.view.View, androidx.fragment.app.Fragment> r0 = r2.tempViewToSupportFragment
            r0.clear()
            androidx.fragment.app.FragmentManager r0 = r4.getSupportFragmentManager()
            java.util.List r0 = r0.getFragments()
            androidx.collection.ArrayMap<android.view.View, androidx.fragment.app.Fragment> r1 = r2.tempViewToSupportFragment
            findAllSupportFragmentsWithViews(r0, r1)
            r0 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r4 = r4.findViewById(r0)
            r0 = 0
        L1f:
            boolean r1 = r3.equals(r4)
            if (r1 != 0) goto L3f
            androidx.collection.ArrayMap<android.view.View, androidx.fragment.app.Fragment> r0 = r2.tempViewToSupportFragment
            java.lang.Object r0 = r0.get(r3)
            androidx.fragment.app.Fragment r0 = (androidx.fragment.app.Fragment) r0
            if (r0 == 0) goto L30
            goto L3f
        L30:
            android.view.ViewParent r1 = r3.getParent()
            boolean r1 = r1 instanceof android.view.View
            if (r1 == 0) goto L3f
            android.view.ViewParent r3 = r3.getParent()
            android.view.View r3 = (android.view.View) r3
            goto L1f
        L3f:
            androidx.collection.ArrayMap<android.view.View, androidx.fragment.app.Fragment> r3 = r2.tempViewToSupportFragment
            r3.clear()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.RequestManagerRetriever.findSupportFragment(android.view.View, androidx.fragment.app.FragmentActivity):androidx.fragment.app.Fragment");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @java.lang.Deprecated
    private android.app.Fragment findFragment(android.view.View r3, android.app.Activity r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.collection.ArrayMap<android.view.View, android.app.Fragment> r0 = r2.tempViewToFragment
            r0.clear()
            android.app.FragmentManager r0 = r4.getFragmentManager()
            androidx.collection.ArrayMap<android.view.View, android.app.Fragment> r1 = r2.tempViewToFragment
            r2.findAllFragmentsWithViews(r0, r1)
            r0 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r4 = r4.findViewById(r0)
            r0 = 0
        L1b:
            boolean r1 = r3.equals(r4)
            if (r1 != 0) goto L3b
            androidx.collection.ArrayMap<android.view.View, android.app.Fragment> r0 = r2.tempViewToFragment
            java.lang.Object r0 = r0.get(r3)
            android.app.Fragment r0 = (android.app.Fragment) r0
            if (r0 == 0) goto L2c
            goto L3b
        L2c:
            android.view.ViewParent r1 = r3.getParent()
            boolean r1 = r1 instanceof android.view.View
            if (r1 == 0) goto L3b
            android.view.ViewParent r3 = r3.getParent()
            android.view.View r3 = (android.view.View) r3
            goto L1b
        L3b:
            androidx.collection.ArrayMap<android.view.View, android.app.Fragment> r3 = r2.tempViewToFragment
            r3.clear()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.RequestManagerRetriever.findFragment(android.view.View, android.app.Activity):android.app.Fragment");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @java.lang.Deprecated
    private void findAllFragmentsWithViews(android.app.FragmentManager r3, androidx.collection.ArrayMap<android.view.View, android.app.Fragment> r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List r3 = r3.getFragments()
            java.util.Iterator r3 = r3.iterator()
        Ld:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r3.next()
            android.app.Fragment r0 = (android.app.Fragment) r0
            android.view.View r1 = r0.getView()
            if (r1 == 0) goto Ld
            android.view.View r1 = r0.getView()
            r4.put(r1, r0)
            android.app.FragmentManager r0 = r0.getChildFragmentManager()
            r2.findAllFragmentsWithViews(r0, r4)
            goto Ld
        L2e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.RequestManagerRetriever.findAllFragmentsWithViews(android.app.FragmentManager, androidx.collection.ArrayMap):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @java.lang.Deprecated
    private void findAllFragmentsWithViewsPreO(android.app.FragmentManager r5, androidx.collection.ArrayMap<android.view.View, android.app.Fragment> r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            android.os.Bundle r1 = r4.tempBundle
            int r2 = r0 + 1
            java.lang.String r3 = "key"
            r1.putInt(r3, r0)
            android.os.Bundle r0 = r4.tempBundle     // Catch: java.lang.Exception -> L16
            android.app.Fragment r0 = r5.getFragment(r0, r3)     // Catch: java.lang.Exception -> L16
            goto L17
        L16:
            r0 = 0
        L17:
            if (r0 != 0) goto L1a
            return
        L1a:
            android.view.View r1 = r0.getView()
            if (r1 == 0) goto L2e
            android.view.View r1 = r0.getView()
            r6.put(r1, r0)
            android.app.FragmentManager r0 = r0.getChildFragmentManager()
            r4.findAllFragmentsWithViews(r0, r6)
        L2e:
            r0 = r2
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.RequestManagerRetriever.findAllFragmentsWithViewsPreO(android.app.FragmentManager, androidx.collection.ArrayMap):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private android.app.Activity findActivity(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2 instanceof android.app.Activity
            if (r0 == 0) goto Lc
            android.app.Activity r2 = (android.app.Activity) r2
            return r2
        Lc:
            boolean r0 = r2 instanceof android.content.ContextWrapper
            if (r0 == 0) goto L1b
            android.content.ContextWrapper r2 = (android.content.ContextWrapper) r2
            android.content.Context r2 = r2.getBaseContext()
            android.app.Activity r2 = r1.findActivity(r2)
            return r2
        L1b:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.RequestManagerRetriever.findActivity(android.content.Context):android.app.Activity");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void assertNotDestroyed(android.app.Activity r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = r1.isDestroyed()
            if (r1 != 0) goto Lc
            return
        Lc:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "You cannot start a load for a destroyed activity"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.RequestManagerRetriever.assertNotDestroyed(android.app.Activity):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @java.lang.Deprecated
    public com.bumptech.glide.RequestManager get(android.app.Fragment r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.app.Activity r0 = r4.getActivity()
            if (r0 == 0) goto L2f
            boolean r0 = com.bumptech.glide.util.Util.isOnBackgroundThread()
            if (r0 != 0) goto L22
            android.app.FragmentManager r0 = r4.getChildFragmentManager()
            android.app.Activity r1 = r4.getActivity()
            boolean r2 = r4.isVisible()
            com.bumptech.glide.RequestManager r4 = r3.fragmentGet(r1, r0, r4, r2)
            return r4
        L22:
            android.app.Activity r4 = r4.getActivity()
            android.content.Context r4 = r4.getApplicationContext()
            com.bumptech.glide.RequestManager r4 = r3.get(r4)
            return r4
        L2f:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "You cannot start a load on a fragment before it is attached"
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.RequestManagerRetriever.get(android.app.Fragment):com.bumptech.glide.RequestManager");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @java.lang.Deprecated
    com.bumptech.glide.manager.RequestManagerFragment getRequestManagerFragment(android.app.Activity r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.app.FragmentManager r0 = r3.getFragmentManager()
            r1 = 0
            boolean r3 = isActivityVisible(r3)
            com.bumptech.glide.manager.RequestManagerFragment r3 = r2.getRequestManagerFragment(r0, r1, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.RequestManagerRetriever.getRequestManagerFragment(android.app.Activity):com.bumptech.glide.manager.RequestManagerFragment");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.manager.RequestManagerFragment getRequestManagerFragment(android.app.FragmentManager r3, android.app.Fragment r4, boolean r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "com.bumptech.glide.manager"
            android.app.Fragment r1 = r3.findFragmentByTag(r0)
            com.bumptech.glide.manager.RequestManagerFragment r1 = (com.bumptech.glide.manager.RequestManagerFragment) r1
            if (r1 != 0) goto L44
            java.util.Map<android.app.FragmentManager, com.bumptech.glide.manager.RequestManagerFragment> r1 = r2.pendingRequestManagerFragments
            java.lang.Object r1 = r1.get(r3)
            com.bumptech.glide.manager.RequestManagerFragment r1 = (com.bumptech.glide.manager.RequestManagerFragment) r1
            if (r1 != 0) goto L44
            com.bumptech.glide.manager.RequestManagerFragment r1 = new com.bumptech.glide.manager.RequestManagerFragment
            r1.<init>()
            r1.setParentFragmentHint(r4)
            if (r5 == 0) goto L2a
            com.bumptech.glide.manager.ActivityFragmentLifecycle r4 = r1.getGlideLifecycle()
            r4.onStart()
        L2a:
            java.util.Map<android.app.FragmentManager, com.bumptech.glide.manager.RequestManagerFragment> r4 = r2.pendingRequestManagerFragments
            r4.put(r3, r1)
            android.app.FragmentTransaction r4 = r3.beginTransaction()
            android.app.FragmentTransaction r4 = r4.add(r1, r0)
            r4.commitAllowingStateLoss()
            android.os.Handler r4 = r2.handler
            r5 = 1
            android.os.Message r3 = r4.obtainMessage(r5, r3)
            r3.sendToTarget()
        L44:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.RequestManagerRetriever.getRequestManagerFragment(android.app.FragmentManager, android.app.Fragment, boolean):com.bumptech.glide.manager.RequestManagerFragment");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @java.lang.Deprecated
    private com.bumptech.glide.RequestManager fragmentGet(android.content.Context r3, android.app.FragmentManager r4, android.app.Fragment r5, boolean r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.manager.RequestManagerFragment r4 = r2.getRequestManagerFragment(r4, r5, r6)
            com.bumptech.glide.RequestManager r5 = r4.getRequestManager()
            if (r5 != 0) goto L24
            com.bumptech.glide.Glide r5 = com.bumptech.glide.Glide.get(r3)
            com.bumptech.glide.manager.RequestManagerRetriever$RequestManagerFactory r6 = r2.factory
            com.bumptech.glide.manager.ActivityFragmentLifecycle r0 = r4.getGlideLifecycle()
            com.bumptech.glide.manager.RequestManagerTreeNode r1 = r4.getRequestManagerTreeNode()
            com.bumptech.glide.RequestManager r5 = r6.build(r5, r0, r1, r3)
            r4.setRequestManager(r5)
        L24:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.RequestManagerRetriever.fragmentGet(android.content.Context, android.app.FragmentManager, android.app.Fragment, boolean):com.bumptech.glide.RequestManager");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    com.bumptech.glide.manager.SupportRequestManagerFragment getSupportRequestManagerFragment(androidx.fragment.app.FragmentActivity r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.fragment.app.FragmentManager r0 = r3.getSupportFragmentManager()
            r1 = 0
            boolean r3 = isActivityVisible(r3)
            com.bumptech.glide.manager.SupportRequestManagerFragment r3 = r2.getSupportRequestManagerFragment(r0, r1, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.RequestManagerRetriever.getSupportRequestManagerFragment(androidx.fragment.app.FragmentActivity):com.bumptech.glide.manager.SupportRequestManagerFragment");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isActivityVisible(android.app.Activity r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = r1.isFinishing()
            r1 = r1 ^ 1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.RequestManagerRetriever.isActivityVisible(android.app.Activity):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.manager.SupportRequestManagerFragment getSupportRequestManagerFragment(androidx.fragment.app.FragmentManager r3, androidx.fragment.app.Fragment r4, boolean r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "com.bumptech.glide.manager"
            androidx.fragment.app.Fragment r1 = r3.findFragmentByTag(r0)
            com.bumptech.glide.manager.SupportRequestManagerFragment r1 = (com.bumptech.glide.manager.SupportRequestManagerFragment) r1
            if (r1 != 0) goto L44
            java.util.Map<androidx.fragment.app.FragmentManager, com.bumptech.glide.manager.SupportRequestManagerFragment> r1 = r2.pendingSupportRequestManagerFragments
            java.lang.Object r1 = r1.get(r3)
            com.bumptech.glide.manager.SupportRequestManagerFragment r1 = (com.bumptech.glide.manager.SupportRequestManagerFragment) r1
            if (r1 != 0) goto L44
            com.bumptech.glide.manager.SupportRequestManagerFragment r1 = new com.bumptech.glide.manager.SupportRequestManagerFragment
            r1.<init>()
            r1.setParentFragmentHint(r4)
            if (r5 == 0) goto L2a
            com.bumptech.glide.manager.ActivityFragmentLifecycle r4 = r1.getGlideLifecycle()
            r4.onStart()
        L2a:
            java.util.Map<androidx.fragment.app.FragmentManager, com.bumptech.glide.manager.SupportRequestManagerFragment> r4 = r2.pendingSupportRequestManagerFragments
            r4.put(r3, r1)
            androidx.fragment.app.FragmentTransaction r4 = r3.beginTransaction()
            androidx.fragment.app.FragmentTransaction r4 = r4.add(r1, r0)
            r4.commitAllowingStateLoss()
            android.os.Handler r4 = r2.handler
            r5 = 2
            android.os.Message r3 = r4.obtainMessage(r5, r3)
            r3.sendToTarget()
        L44:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.RequestManagerRetriever.getSupportRequestManagerFragment(androidx.fragment.app.FragmentManager, androidx.fragment.app.Fragment, boolean):com.bumptech.glide.manager.SupportRequestManagerFragment");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private com.bumptech.glide.RequestManager supportFragmentGet(android.content.Context r3, androidx.fragment.app.FragmentManager r4, androidx.fragment.app.Fragment r5, boolean r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.manager.SupportRequestManagerFragment r4 = r2.getSupportRequestManagerFragment(r4, r5, r6)
            com.bumptech.glide.RequestManager r5 = r4.getRequestManager()
            if (r5 != 0) goto L24
            com.bumptech.glide.Glide r5 = com.bumptech.glide.Glide.get(r3)
            com.bumptech.glide.manager.RequestManagerRetriever$RequestManagerFactory r6 = r2.factory
            com.bumptech.glide.manager.ActivityFragmentLifecycle r0 = r4.getGlideLifecycle()
            com.bumptech.glide.manager.RequestManagerTreeNode r1 = r4.getRequestManagerTreeNode()
            com.bumptech.glide.RequestManager r5 = r6.build(r5, r0, r1, r3)
            r4.setRequestManager(r5)
        L24:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.RequestManagerRetriever.supportFragmentGet(android.content.Context, androidx.fragment.app.FragmentManager, androidx.fragment.app.Fragment, boolean):com.bumptech.glide.RequestManager");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(android.os.Message r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.what
            r1 = 1
            if (r0 == r1) goto L1c
            r2 = 2
            if (r0 == r2) goto L11
            r6 = 0
            r1 = 0
            r0 = r6
            goto L29
        L11:
            java.lang.Object r6 = r6.obj
            androidx.fragment.app.FragmentManager r6 = (androidx.fragment.app.FragmentManager) r6
            java.util.Map<androidx.fragment.app.FragmentManager, com.bumptech.glide.manager.SupportRequestManagerFragment> r0 = r5.pendingSupportRequestManagerFragments
            java.lang.Object r0 = r0.remove(r6)
            goto L26
        L1c:
            java.lang.Object r6 = r6.obj
            android.app.FragmentManager r6 = (android.app.FragmentManager) r6
            java.util.Map<android.app.FragmentManager, com.bumptech.glide.manager.RequestManagerFragment> r0 = r5.pendingRequestManagerFragments
            java.lang.Object r0 = r0.remove(r6)
        L26:
            r4 = r0
            r0 = r6
            r6 = r4
        L29:
            if (r1 == 0) goto L48
            if (r6 != 0) goto L48
            r6 = 5
            java.lang.String r2 = "RMRetriever"
            boolean r6 = android.util.Log.isLoggable(r2, r6)
            if (r6 == 0) goto L48
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to remove expected request manager fragment, manager: "
            r6.<init>(r3)
            java.lang.StringBuilder r6 = r6.append(r0)
            java.lang.String r6 = r6.toString()
            android.util.Log.w(r2, r6)
        L48:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.RequestManagerRetriever.handleMessage(android.os.Message):boolean");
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
            com.bumptech.glide.manager.RequestManagerRetriever$1 r0 = new com.bumptech.glide.manager.RequestManagerRetriever$1
            r0.<init>()
            com.bumptech.glide.manager.RequestManagerRetriever.DEFAULT_FACTORY = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.RequestManagerRetriever.<clinit>():void");
    }
}
