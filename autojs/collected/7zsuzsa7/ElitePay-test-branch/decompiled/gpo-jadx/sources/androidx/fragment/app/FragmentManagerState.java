package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR;
    ArrayList<FragmentState> mActive;
    ArrayList<String> mAdded;
    BackStackState[] mBackStack;
    int mBackStackIndex;
    ArrayList<FragmentManager.LaunchedFragmentInfo> mLaunchedFragments;
    String mPrimaryNavActiveWho;
    ArrayList<String> mResultKeys;
    ArrayList<Bundle> mResults;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.os.Parcelable
    public int describeContents() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManagerState.describeContents():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public FragmentManagerState() {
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
            r1.mPrimaryNavActiveWho = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mResultKeys = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mResults = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManagerState.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public FragmentManagerState(android.os.Parcel r2) {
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
            r1.mPrimaryNavActiveWho = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mResultKeys = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mResults = r0
            android.os.Parcelable$Creator<androidx.fragment.app.FragmentState> r0 = androidx.fragment.app.FragmentState.CREATOR
            java.util.ArrayList r0 = r2.createTypedArrayList(r0)
            r1.mActive = r0
            java.util.ArrayList r0 = r2.createStringArrayList()
            r1.mAdded = r0
            android.os.Parcelable$Creator<androidx.fragment.app.BackStackState> r0 = androidx.fragment.app.BackStackState.CREATOR
            java.lang.Object[] r0 = r2.createTypedArray(r0)
            androidx.fragment.app.BackStackState[] r0 = (androidx.fragment.app.BackStackState[]) r0
            r1.mBackStack = r0
            int r0 = r2.readInt()
            r1.mBackStackIndex = r0
            java.lang.String r0 = r2.readString()
            r1.mPrimaryNavActiveWho = r0
            java.util.ArrayList r0 = r2.createStringArrayList()
            r1.mResultKeys = r0
            android.os.Parcelable$Creator r0 = android.os.Bundle.CREATOR
            java.util.ArrayList r0 = r2.createTypedArrayList(r0)
            r1.mResults = r0
            android.os.Parcelable$Creator<androidx.fragment.app.FragmentManager$LaunchedFragmentInfo> r0 = androidx.fragment.app.FragmentManager.LaunchedFragmentInfo.CREATOR
            java.util.ArrayList r2 = r2.createTypedArrayList(r0)
            r1.mLaunchedFragments = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManagerState.<init>(android.os.Parcel):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList<androidx.fragment.app.FragmentState> r0 = r1.mActive
            r2.writeTypedList(r0)
            java.util.ArrayList<java.lang.String> r0 = r1.mAdded
            r2.writeStringList(r0)
            androidx.fragment.app.BackStackState[] r0 = r1.mBackStack
            r2.writeTypedArray(r0, r3)
            int r3 = r1.mBackStackIndex
            r2.writeInt(r3)
            java.lang.String r3 = r1.mPrimaryNavActiveWho
            r2.writeString(r3)
            java.util.ArrayList<java.lang.String> r3 = r1.mResultKeys
            r2.writeStringList(r3)
            java.util.ArrayList<android.os.Bundle> r3 = r1.mResults
            r2.writeTypedList(r3)
            java.util.ArrayList<androidx.fragment.app.FragmentManager$LaunchedFragmentInfo> r3 = r1.mLaunchedFragments
            r2.writeTypedList(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManagerState.writeToParcel(android.os.Parcel, int):void");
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
            androidx.fragment.app.FragmentManagerState$1 r0 = new androidx.fragment.app.FragmentManagerState$1
            r0.<init>()
            androidx.fragment.app.FragmentManagerState.CREATOR = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManagerState.<clinit>():void");
    }
}
