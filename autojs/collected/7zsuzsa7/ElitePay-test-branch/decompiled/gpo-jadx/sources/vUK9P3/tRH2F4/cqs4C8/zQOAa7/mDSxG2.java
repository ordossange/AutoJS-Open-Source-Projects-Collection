package vUK9P3.tRH2F4.cqs4C8.zQOAa7;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class mDSxG2 {
    private int mContainerViewId;
    private int mCurrentTab;
    private FragmentManager mFragmentManager;
    private ArrayList<Fragment> mFragments;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public mDSxG2(androidx.fragment.app.FragmentManager r2, int r3, java.util.ArrayList<androidx.fragment.app.Fragment> r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.mFragmentManager = r2
            r1.mContainerViewId = r3
            r1.mFragments = r4
            r1.gZLui1()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.zQOAa7.mDSxG2.<init>(androidx.fragment.app.FragmentManager, int, java.util.ArrayList):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void gZLui1() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.fragment.app.Fragment> r0 = r4.mFragments
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2b
            java.lang.Object r1 = r0.next()
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
            androidx.fragment.app.FragmentManager r2 = r4.mFragmentManager
            androidx.fragment.app.FragmentTransaction r2 = r2.beginTransaction()
            int r3 = r4.mContainerViewId
            androidx.fragment.app.FragmentTransaction r2 = r2.add(r3, r1)
            androidx.fragment.app.FragmentTransaction r1 = r2.hide(r1)
            r1.commit()
            goto Lb
        L2b:
            r0 = 0
            r4.setFragments(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.zQOAa7.mDSxG2.gZLui1():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.fragment.app.Fragment getCurrentFragment() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.fragment.app.Fragment> r0 = r2.mFragments
            int r1 = r2.mCurrentTab
            java.lang.Object r0 = r0.get(r1)
            androidx.fragment.app.Fragment r0 = (androidx.fragment.app.Fragment) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.zQOAa7.mDSxG2.getCurrentFragment():androidx.fragment.app.Fragment");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getCurrentTab() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mCurrentTab
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.zQOAa7.mDSxG2.getCurrentTab():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setFragments(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
        L6:
            java.util.ArrayList<androidx.fragment.app.Fragment> r1 = r3.mFragments
            int r1 = r1.size()
            if (r0 >= r1) goto L2b
            androidx.fragment.app.FragmentManager r1 = r3.mFragmentManager
            androidx.fragment.app.FragmentTransaction r1 = r1.beginTransaction()
            java.util.ArrayList<androidx.fragment.app.Fragment> r2 = r3.mFragments
            java.lang.Object r2 = r2.get(r0)
            androidx.fragment.app.Fragment r2 = (androidx.fragment.app.Fragment) r2
            if (r0 != r4) goto L22
            r1.show(r2)
            goto L25
        L22:
            r1.hide(r2)
        L25:
            r1.commit()
            int r0 = r0 + 1
            goto L6
        L2b:
            r3.mCurrentTab = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.zQOAa7.mDSxG2.setFragments(int):void");
    }
}
