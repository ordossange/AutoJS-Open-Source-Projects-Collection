package androidx.fragment.app;

import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.PagerAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class FragmentStatePagerAdapter extends PagerAdapter {
    public static final int BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT = 1;

    @Deprecated
    public static final int BEHAVIOR_SET_USER_VISIBLE_HINT = 0;
    private static final boolean DEBUG = false;
    private static final String TAG = "FragmentStatePagerAdapt";
    private final int mBehavior;
    private FragmentTransaction mCurTransaction;
    private Fragment mCurrentPrimaryItem;
    private boolean mExecutingFinishUpdate;
    private final FragmentManager mFragmentManager;
    private ArrayList<Fragment> mFragments;
    private ArrayList<Fragment.SavedState> mSavedState;

    public abstract Fragment getItem(int i);

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @java.lang.Deprecated
    public FragmentStatePagerAdapter(androidx.fragment.app.FragmentManager r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.<init>(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentStatePagerAdapter.<init>(androidx.fragment.app.FragmentManager):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public FragmentStatePagerAdapter(androidx.fragment.app.FragmentManager r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            r0 = 0
            r2.mCurTransaction = r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2.mSavedState = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2.mFragments = r1
            r2.mCurrentPrimaryItem = r0
            r2.mFragmentManager = r3
            r2.mBehavior = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentStatePagerAdapter.<init>(androidx.fragment.app.FragmentManager, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.viewpager.widget.PagerAdapter
    public void startUpdate(android.view.ViewGroup r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r3 = r3.getId()
            r0 = -1
            if (r3 == r0) goto Ld
            return
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ViewPager with adapter "
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r1 = " requires a view id"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentStatePagerAdapter.startUpdate(android.view.ViewGroup):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.viewpager.widget.PagerAdapter
    public java.lang.Object instantiateItem(android.view.ViewGroup r4, int r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.fragment.app.Fragment> r0 = r3.mFragments
            int r0 = r0.size()
            if (r0 <= r5) goto L18
            java.util.ArrayList<androidx.fragment.app.Fragment> r0 = r3.mFragments
            java.lang.Object r0 = r0.get(r5)
            androidx.fragment.app.Fragment r0 = (androidx.fragment.app.Fragment) r0
            if (r0 == 0) goto L18
            return r0
        L18:
            androidx.fragment.app.FragmentTransaction r0 = r3.mCurTransaction
            if (r0 != 0) goto L24
            androidx.fragment.app.FragmentManager r0 = r3.mFragmentManager
            androidx.fragment.app.FragmentTransaction r0 = r0.beginTransaction()
            r3.mCurTransaction = r0
        L24:
            androidx.fragment.app.Fragment r0 = r3.getItem(r5)
            java.util.ArrayList<androidx.fragment.app.Fragment$SavedState> r1 = r3.mSavedState
            int r1 = r1.size()
            if (r1 <= r5) goto L3d
            java.util.ArrayList<androidx.fragment.app.Fragment$SavedState> r1 = r3.mSavedState
            java.lang.Object r1 = r1.get(r5)
            androidx.fragment.app.Fragment$SavedState r1 = (androidx.fragment.app.Fragment.SavedState) r1
            if (r1 == 0) goto L3d
            r0.setInitialSavedState(r1)
        L3d:
            java.util.ArrayList<androidx.fragment.app.Fragment> r1 = r3.mFragments
            int r1 = r1.size()
            if (r1 > r5) goto L4c
            java.util.ArrayList<androidx.fragment.app.Fragment> r1 = r3.mFragments
            r2 = 0
            r1.add(r2)
            goto L3d
        L4c:
            r1 = 0
            r0.setMenuVisibility(r1)
            int r2 = r3.mBehavior
            if (r2 != 0) goto L57
            r0.setUserVisibleHint(r1)
        L57:
            java.util.ArrayList<androidx.fragment.app.Fragment> r1 = r3.mFragments
            r1.set(r5, r0)
            androidx.fragment.app.FragmentTransaction r5 = r3.mCurTransaction
            int r4 = r4.getId()
            r5.add(r4, r0)
            int r4 = r3.mBehavior
            r5 = 1
            if (r4 != r5) goto L71
            androidx.fragment.app.FragmentTransaction r4 = r3.mCurTransaction
            androidx.lifecycle.Lifecycle$State r5 = androidx.lifecycle.Lifecycle.State.STARTED
            r4.setMaxLifecycle(r0, r5)
        L71:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentStatePagerAdapter.instantiateItem(android.view.ViewGroup, int):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(android.view.ViewGroup r3, int r4, java.lang.Object r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.fragment.app.Fragment r5 = (androidx.fragment.app.Fragment) r5
            androidx.fragment.app.FragmentTransaction r3 = r2.mCurTransaction
            if (r3 != 0) goto L13
            androidx.fragment.app.FragmentManager r3 = r2.mFragmentManager
            androidx.fragment.app.FragmentTransaction r3 = r3.beginTransaction()
            r2.mCurTransaction = r3
        L13:
            java.util.ArrayList<androidx.fragment.app.Fragment$SavedState> r3 = r2.mSavedState
            int r3 = r3.size()
            r0 = 0
            if (r3 > r4) goto L22
            java.util.ArrayList<androidx.fragment.app.Fragment$SavedState> r3 = r2.mSavedState
            r3.add(r0)
            goto L13
        L22:
            java.util.ArrayList<androidx.fragment.app.Fragment$SavedState> r3 = r2.mSavedState
            boolean r1 = r5.isAdded()
            if (r1 == 0) goto L31
            androidx.fragment.app.FragmentManager r1 = r2.mFragmentManager
            androidx.fragment.app.Fragment$SavedState r1 = r1.saveFragmentInstanceState(r5)
            goto L32
        L31:
            r1 = r0
        L32:
            r3.set(r4, r1)
            java.util.ArrayList<androidx.fragment.app.Fragment> r3 = r2.mFragments
            r3.set(r4, r0)
            androidx.fragment.app.FragmentTransaction r3 = r2.mCurTransaction
            r3.remove(r5)
            androidx.fragment.app.Fragment r3 = r2.mCurrentPrimaryItem
            boolean r3 = r5.equals(r3)
            if (r3 == 0) goto L49
            r2.mCurrentPrimaryItem = r0
        L49:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentStatePagerAdapter.destroyItem(android.view.ViewGroup, int, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(android.view.ViewGroup r3, int r4, java.lang.Object r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.fragment.app.Fragment r5 = (androidx.fragment.app.Fragment) r5
            androidx.fragment.app.Fragment r3 = r2.mCurrentPrimaryItem
            if (r5 == r3) goto L51
            r4 = 1
            if (r3 == 0) goto L31
            r0 = 0
            r3.setMenuVisibility(r0)
            int r3 = r2.mBehavior
            if (r3 != r4) goto L2c
            androidx.fragment.app.FragmentTransaction r3 = r2.mCurTransaction
            if (r3 != 0) goto L22
            androidx.fragment.app.FragmentManager r3 = r2.mFragmentManager
            androidx.fragment.app.FragmentTransaction r3 = r3.beginTransaction()
            r2.mCurTransaction = r3
        L22:
            androidx.fragment.app.FragmentTransaction r3 = r2.mCurTransaction
            androidx.fragment.app.Fragment r0 = r2.mCurrentPrimaryItem
            androidx.lifecycle.Lifecycle$State r1 = androidx.lifecycle.Lifecycle.State.STARTED
            r3.setMaxLifecycle(r0, r1)
            goto L31
        L2c:
            androidx.fragment.app.Fragment r3 = r2.mCurrentPrimaryItem
            r3.setUserVisibleHint(r0)
        L31:
            r5.setMenuVisibility(r4)
            int r3 = r2.mBehavior
            if (r3 != r4) goto L4c
            androidx.fragment.app.FragmentTransaction r3 = r2.mCurTransaction
            if (r3 != 0) goto L44
            androidx.fragment.app.FragmentManager r3 = r2.mFragmentManager
            androidx.fragment.app.FragmentTransaction r3 = r3.beginTransaction()
            r2.mCurTransaction = r3
        L44:
            androidx.fragment.app.FragmentTransaction r3 = r2.mCurTransaction
            androidx.lifecycle.Lifecycle$State r4 = androidx.lifecycle.Lifecycle.State.RESUMED
            r3.setMaxLifecycle(r5, r4)
            goto L4f
        L4c:
            r5.setUserVisibleHint(r4)
        L4f:
            r2.mCurrentPrimaryItem = r5
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentStatePagerAdapter.setPrimaryItem(android.view.ViewGroup, int, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.viewpager.widget.PagerAdapter
    public void finishUpdate(android.view.ViewGroup r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.fragment.app.FragmentTransaction r3 = r2.mCurTransaction
            if (r3 == 0) goto L1e
            boolean r0 = r2.mExecutingFinishUpdate
            if (r0 != 0) goto L1b
            r0 = 1
            r1 = 0
            r2.mExecutingFinishUpdate = r0     // Catch: java.lang.Throwable -> L17
            r3.commitNowAllowingStateLoss()     // Catch: java.lang.Throwable -> L17
            r2.mExecutingFinishUpdate = r1
            goto L1b
        L17:
            r3 = move-exception
            r2.mExecutingFinishUpdate = r1
            throw r3
        L1b:
            r3 = 0
            r2.mCurTransaction = r3
        L1e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentStatePagerAdapter.finishUpdate(android.view.ViewGroup):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(android.view.View r2, java.lang.Object r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.fragment.app.Fragment r3 = (androidx.fragment.app.Fragment) r3
            android.view.View r3 = r3.getView()
            if (r3 != r2) goto Lf
            r2 = 1
            goto L10
        Lf:
            r2 = 0
        L10:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentStatePagerAdapter.isViewFromObject(android.view.View, java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.viewpager.widget.PagerAdapter
    public android.os.Parcelable saveState() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.fragment.app.Fragment$SavedState> r0 = r5.mSavedState
            int r0 = r0.size()
            if (r0 <= 0) goto L25
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.util.ArrayList<androidx.fragment.app.Fragment$SavedState> r1 = r5.mSavedState
            int r1 = r1.size()
            androidx.fragment.app.Fragment$SavedState[] r1 = new androidx.fragment.app.Fragment.SavedState[r1]
            java.util.ArrayList<androidx.fragment.app.Fragment$SavedState> r2 = r5.mSavedState
            r2.toArray(r1)
            java.lang.String r2 = "states"
            r0.putParcelableArray(r2, r1)
            goto L26
        L25:
            r0 = 0
        L26:
            r1 = 0
        L27:
            java.util.ArrayList<androidx.fragment.app.Fragment> r2 = r5.mFragments
            int r2 = r2.size()
            if (r1 >= r2) goto L5d
            java.util.ArrayList<androidx.fragment.app.Fragment> r2 = r5.mFragments
            java.lang.Object r2 = r2.get(r1)
            androidx.fragment.app.Fragment r2 = (androidx.fragment.app.Fragment) r2
            if (r2 == 0) goto L5a
            boolean r3 = r2.isAdded()
            if (r3 == 0) goto L5a
            if (r0 != 0) goto L46
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
        L46:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "f"
            r3.<init>(r4)
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.String r3 = r3.toString()
            androidx.fragment.app.FragmentManager r4 = r5.mFragmentManager
            r4.putFragment(r0, r3, r2)
        L5a:
            int r1 = r1 + 1
            goto L27
        L5d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentStatePagerAdapter.saveState():android.os.Parcelable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.viewpager.widget.PagerAdapter
    public void restoreState(android.os.Parcelable r6, java.lang.ClassLoader r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r6 == 0) goto L89
            android.os.Bundle r6 = (android.os.Bundle) r6
            r6.setClassLoader(r7)
            java.lang.String r7 = "states"
            android.os.Parcelable[] r7 = r6.getParcelableArray(r7)
            java.util.ArrayList<androidx.fragment.app.Fragment$SavedState> r0 = r5.mSavedState
            r0.clear()
            java.util.ArrayList<androidx.fragment.app.Fragment> r0 = r5.mFragments
            r0.clear()
            r0 = 0
            if (r7 == 0) goto L2f
            r1 = r0
        L20:
            int r2 = r7.length
            if (r1 >= r2) goto L2f
            java.util.ArrayList<androidx.fragment.app.Fragment$SavedState> r2 = r5.mSavedState
            r3 = r7[r1]
            androidx.fragment.app.Fragment$SavedState r3 = (androidx.fragment.app.Fragment.SavedState) r3
            r2.add(r3)
            int r1 = r1 + 1
            goto L20
        L2f:
            java.util.Set r7 = r6.keySet()
            java.util.Iterator r7 = r7.iterator()
        L37:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L89
            java.lang.Object r1 = r7.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "f"
            boolean r2 = r1.startsWith(r2)
            if (r2 == 0) goto L37
            r2 = 1
            java.lang.String r2 = r1.substring(r2)
            int r2 = java.lang.Integer.parseInt(r2)
            androidx.fragment.app.FragmentManager r3 = r5.mFragmentManager
            androidx.fragment.app.Fragment r3 = r3.getFragment(r6, r1)
            if (r3 == 0) goto L74
        L5c:
            java.util.ArrayList<androidx.fragment.app.Fragment> r1 = r5.mFragments
            int r1 = r1.size()
            if (r1 > r2) goto L6b
            java.util.ArrayList<androidx.fragment.app.Fragment> r1 = r5.mFragments
            r4 = 0
            r1.add(r4)
            goto L5c
        L6b:
            r3.setMenuVisibility(r0)
            java.util.ArrayList<androidx.fragment.app.Fragment> r1 = r5.mFragments
            r1.set(r2, r3)
            goto L37
        L74:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Bad fragment at key "
            r2.<init>(r3)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "FragmentStatePagerAdapt"
            android.util.Log.w(r2, r1)
            goto L37
        L89:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentStatePagerAdapter.restoreState(android.os.Parcelable, java.lang.ClassLoader):void");
    }
}
