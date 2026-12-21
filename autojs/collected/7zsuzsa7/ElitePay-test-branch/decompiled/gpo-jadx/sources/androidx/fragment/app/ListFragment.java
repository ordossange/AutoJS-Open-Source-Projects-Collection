package androidx.fragment.app;

import android.os.Handler;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class ListFragment extends Fragment {
    static final int INTERNAL_EMPTY_ID = 16711681;
    static final int INTERNAL_LIST_CONTAINER_ID = 16711683;
    static final int INTERNAL_PROGRESS_CONTAINER_ID = 16711682;
    ListAdapter mAdapter;
    CharSequence mEmptyText;
    View mEmptyView;
    private final Handler mHandler;
    ListView mList;
    View mListContainer;
    boolean mListShown;
    private final AdapterView.OnItemClickListener mOnClickListener;
    View mProgressContainer;
    private final Runnable mRequestFocus;
    TextView mStandardEmptyView;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onListItemClick(android.widget.ListView r2, android.view.View r3, int r4, long r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.ListFragment.onListItemClick(android.widget.ListView, android.view.View, int, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ListFragment() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            android.os.Handler r0 = new android.os.Handler
            r0.<init>()
            r1.mHandler = r0
            androidx.fragment.app.ListFragment$1 r0 = new androidx.fragment.app.ListFragment$1
            r0.<init>(r1)
            r1.mRequestFocus = r0
            androidx.fragment.app.ListFragment$2 r0 = new androidx.fragment.app.ListFragment$2
            r0.<init>(r1)
            r1.mOnClickListener = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.ListFragment.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.fragment.app.Fragment
    public android.view.View onCreateView(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r5 = r4.requireContext()
            android.widget.FrameLayout r6 = new android.widget.FrameLayout
            r6.<init>(r5)
            android.widget.LinearLayout r7 = new android.widget.LinearLayout
            r7.<init>(r5)
            r0 = 16711682(0xff0002, float:2.3418054E-38)
            r7.setId(r0)
            r0 = 1
            r7.setOrientation(r0)
            r0 = 8
            r7.setVisibility(r0)
            r0 = 17
            r7.setGravity(r0)
            android.widget.ProgressBar r1 = new android.widget.ProgressBar
            r2 = 0
            r3 = 16842874(0x101007a, float:2.36939E-38)
            r1.<init>(r5, r2, r3)
            android.widget.FrameLayout$LayoutParams r2 = new android.widget.FrameLayout$LayoutParams
            r3 = -2
            r2.<init>(r3, r3)
            r7.addView(r1, r2)
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
            r2 = -1
            r1.<init>(r2, r2)
            r6.addView(r7, r1)
            android.widget.FrameLayout r7 = new android.widget.FrameLayout
            r7.<init>(r5)
            r1 = 16711683(0xff0003, float:2.3418056E-38)
            r7.setId(r1)
            android.widget.TextView r1 = new android.widget.TextView
            r1.<init>(r5)
            r3 = 16711681(0xff0001, float:2.3418053E-38)
            r1.setId(r3)
            r1.setGravity(r0)
            android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams
            r0.<init>(r2, r2)
            r7.addView(r1, r0)
            android.widget.ListView r0 = new android.widget.ListView
            r0.<init>(r5)
            r5 = 16908298(0x102000a, float:2.3877257E-38)
            r0.setId(r5)
            r5 = 0
            r0.setDrawSelectorOnTop(r5)
            android.widget.FrameLayout$LayoutParams r5 = new android.widget.FrameLayout$LayoutParams
            r5.<init>(r2, r2)
            r7.addView(r0, r5)
            android.widget.FrameLayout$LayoutParams r5 = new android.widget.FrameLayout$LayoutParams
            r5.<init>(r2, r2)
            r6.addView(r7, r5)
            android.widget.FrameLayout$LayoutParams r5 = new android.widget.FrameLayout$LayoutParams
            r5.<init>(r2, r2)
            r6.setLayoutParams(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.ListFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(android.view.View r2, android.os.Bundle r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onViewCreated(r2, r3)
            r1.ensureList()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.ListFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Handler r0 = r2.mHandler
            java.lang.Runnable r1 = r2.mRequestFocus
            r0.removeCallbacks(r1)
            r0 = 0
            r2.mList = r0
            r1 = 0
            r2.mListShown = r1
            r2.mListContainer = r0
            r2.mProgressContainer = r0
            r2.mEmptyView = r0
            r2.mStandardEmptyView = r0
            super.onDestroyView()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.ListFragment.onDestroyView():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setListAdapter(android.widget.ListAdapter r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.ListAdapter r0 = r4.mAdapter
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Ld
            r0 = r2
            goto Le
        Ld:
            r0 = r1
        Le:
            r4.mAdapter = r5
            android.widget.ListView r3 = r4.mList
            if (r3 == 0) goto L2b
            r3.setAdapter(r5)
            boolean r5 = r4.mListShown
            if (r5 != 0) goto L2b
            if (r0 != 0) goto L2b
            android.view.View r5 = r4.requireView()
            android.os.IBinder r5 = r5.getWindowToken()
            if (r5 == 0) goto L28
            r1 = r2
        L28:
            r4.setListShown(r2, r1)
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.ListFragment.setListAdapter(android.widget.ListAdapter):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setSelection(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.ensureList()
            android.widget.ListView r0 = r1.mList
            r0.setSelection(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.ListFragment.setSelection(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getSelectedItemPosition() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.ensureList()
            android.widget.ListView r0 = r1.mList
            int r0 = r0.getSelectedItemPosition()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.ListFragment.getSelectedItemPosition():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public long getSelectedItemId() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.ensureList()
            android.widget.ListView r0 = r2.mList
            long r0 = r0.getSelectedItemId()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.ListFragment.getSelectedItemId():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.widget.ListView getListView() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.ensureList()
            android.widget.ListView r0 = r1.mList
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.ListFragment.getListView():android.widget.ListView");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setEmptyText(java.lang.CharSequence r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.ensureList()
            android.widget.TextView r0 = r2.mStandardEmptyView
            if (r0 == 0) goto L1d
            r0.setText(r3)
            java.lang.CharSequence r0 = r2.mEmptyText
            if (r0 != 0) goto L1a
            android.widget.ListView r0 = r2.mList
            android.widget.TextView r1 = r2.mStandardEmptyView
            r0.setEmptyView(r1)
        L1a:
            r2.mEmptyText = r3
            return
        L1d:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "Can't be used with a custom content view"
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.ListFragment.setEmptyText(java.lang.CharSequence):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setListShown(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1.setListShown(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.ListFragment.setListShown(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setListShownNoAnimation(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.setListShown(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.ListFragment.setListShownNoAnimation(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setListShown(boolean r6, boolean r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5.ensureList()
            android.view.View r0 = r5.mProgressContainer
            if (r0 == 0) goto L79
            boolean r1 = r5.mListShown
            if (r1 != r6) goto L11
            return
        L11:
            r5.mListShown = r6
            r1 = 8
            r2 = 0
            r3 = 17432577(0x10a0001, float:2.53466E-38)
            r4 = 17432576(0x10a0000, float:2.5346597E-38)
            if (r6 == 0) goto L4b
            if (r7 == 0) goto L38
            android.content.Context r6 = r5.getContext()
            android.view.animation.Animation r6 = android.view.animation.AnimationUtils.loadAnimation(r6, r3)
            r0.startAnimation(r6)
            android.view.View r6 = r5.mListContainer
            android.content.Context r7 = r5.getContext()
            android.view.animation.Animation r7 = android.view.animation.AnimationUtils.loadAnimation(r7, r4)
            r6.startAnimation(r7)
            goto L40
        L38:
            r0.clearAnimation()
            android.view.View r6 = r5.mListContainer
            r6.clearAnimation()
        L40:
            android.view.View r6 = r5.mProgressContainer
            r6.setVisibility(r1)
            android.view.View r6 = r5.mListContainer
            r6.setVisibility(r2)
            goto L78
        L4b:
            if (r7 == 0) goto L66
            android.content.Context r6 = r5.getContext()
            android.view.animation.Animation r6 = android.view.animation.AnimationUtils.loadAnimation(r6, r4)
            r0.startAnimation(r6)
            android.view.View r6 = r5.mListContainer
            android.content.Context r7 = r5.getContext()
            android.view.animation.Animation r7 = android.view.animation.AnimationUtils.loadAnimation(r7, r3)
            r6.startAnimation(r7)
            goto L6e
        L66:
            r0.clearAnimation()
            android.view.View r6 = r5.mListContainer
            r6.clearAnimation()
        L6e:
            android.view.View r6 = r5.mProgressContainer
            r6.setVisibility(r2)
            android.view.View r6 = r5.mListContainer
            r6.setVisibility(r1)
        L78:
            return
        L79:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Can't be used with a custom content view"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.ListFragment.setListShown(boolean, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.widget.ListAdapter getListAdapter() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.ListAdapter r0 = r1.mAdapter
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.ListFragment.getListAdapter():android.widget.ListAdapter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final android.widget.ListAdapter requireListAdapter() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.ListAdapter r0 = r3.getListAdapter()
            if (r0 == 0) goto Lc
            return r0
        Lc:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "ListFragment "
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r2 = " does not have a ListAdapter."
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.ListFragment.requireListAdapter():android.widget.ListAdapter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void ensureList() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.ListView r0 = r3.mList
            if (r0 == 0) goto La
            return
        La:
            android.view.View r0 = r3.getView()
            if (r0 == 0) goto La5
            boolean r1 = r0 instanceof android.widget.ListView
            if (r1 == 0) goto L19
            android.widget.ListView r0 = (android.widget.ListView) r0
            r3.mList = r0
            goto L80
        L19:
            r1 = 16711681(0xff0001, float:2.3418053E-38)
            android.view.View r1 = r0.findViewById(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r3.mStandardEmptyView = r1
            if (r1 != 0) goto L30
            r1 = 16908292(0x1020004, float:2.387724E-38)
            android.view.View r1 = r0.findViewById(r1)
            r3.mEmptyView = r1
            goto L35
        L30:
            r2 = 8
            r1.setVisibility(r2)
        L35:
            r1 = 16711682(0xff0002, float:2.3418054E-38)
            android.view.View r1 = r0.findViewById(r1)
            r3.mProgressContainer = r1
            r1 = 16711683(0xff0003, float:2.3418056E-38)
            android.view.View r1 = r0.findViewById(r1)
            r3.mListContainer = r1
            r1 = 16908298(0x102000a, float:2.3877257E-38)
            android.view.View r0 = r0.findViewById(r1)
            boolean r1 = r0 instanceof android.widget.ListView
            if (r1 != 0) goto L64
            if (r0 != 0) goto L5c
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Your content must have a ListView whose id attribute is 'android.R.id.list'"
            r0.<init>(r1)
            throw r0
        L5c:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Content has view with id attribute 'android.R.id.list' that is not a ListView class"
            r0.<init>(r1)
            throw r0
        L64:
            android.widget.ListView r0 = (android.widget.ListView) r0
            r3.mList = r0
            android.view.View r1 = r3.mEmptyView
            if (r1 == 0) goto L70
            r0.setEmptyView(r1)
            goto L80
        L70:
            java.lang.CharSequence r0 = r3.mEmptyText
            if (r0 == 0) goto L80
            android.widget.TextView r1 = r3.mStandardEmptyView
            r1.setText(r0)
            android.widget.ListView r0 = r3.mList
            android.widget.TextView r1 = r3.mStandardEmptyView
            r0.setEmptyView(r1)
        L80:
            r0 = 1
            r3.mListShown = r0
            android.widget.ListView r0 = r3.mList
            android.widget.AdapterView$OnItemClickListener r1 = r3.mOnClickListener
            r0.setOnItemClickListener(r1)
            android.widget.ListAdapter r0 = r3.mAdapter
            if (r0 == 0) goto L95
            r1 = 0
            r3.mAdapter = r1
            r3.setListAdapter(r0)
            goto L9d
        L95:
            android.view.View r0 = r3.mProgressContainer
            if (r0 == 0) goto L9d
            r0 = 0
            r3.setListShown(r0, r0)
        L9d:
            android.os.Handler r0 = r3.mHandler
            java.lang.Runnable r1 = r3.mRequestFocus
            r0.post(r1)
            return
        La5:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Content view not yet created"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.ListFragment.ensureList():void");
    }
}
