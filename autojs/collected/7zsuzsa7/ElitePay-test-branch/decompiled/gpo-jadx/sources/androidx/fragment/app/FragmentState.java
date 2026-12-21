package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR;
    final Bundle mArguments;
    final String mClassName;
    final int mContainerId;
    final boolean mDetached;
    final int mFragmentId;
    final boolean mFromLayout;
    final boolean mHidden;
    final int mMaxLifecycleState;
    final boolean mRemoving;
    final boolean mRetainInstance;
    Bundle mSavedFragmentState;
    final String mTag;
    final String mWho;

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
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentState.describeContents():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    FragmentState(androidx.fragment.app.Fragment r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.lang.Class r0 = r2.getClass()
            java.lang.String r0 = r0.getName()
            r1.mClassName = r0
            java.lang.String r0 = r2.mWho
            r1.mWho = r0
            boolean r0 = r2.mFromLayout
            r1.mFromLayout = r0
            int r0 = r2.mFragmentId
            r1.mFragmentId = r0
            int r0 = r2.mContainerId
            r1.mContainerId = r0
            java.lang.String r0 = r2.mTag
            r1.mTag = r0
            boolean r0 = r2.mRetainInstance
            r1.mRetainInstance = r0
            boolean r0 = r2.mRemoving
            r1.mRemoving = r0
            boolean r0 = r2.mDetached
            r1.mDetached = r0
            android.os.Bundle r0 = r2.mArguments
            r1.mArguments = r0
            boolean r0 = r2.mHidden
            r1.mHidden = r0
            androidx.lifecycle.Lifecycle$State r2 = r2.mMaxState
            int r2 = r2.ordinal()
            r1.mMaxLifecycleState = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentState.<init>(androidx.fragment.app.Fragment):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    FragmentState(android.os.Parcel r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            java.lang.String r0 = r4.readString()
            r3.mClassName = r0
            java.lang.String r0 = r4.readString()
            r3.mWho = r0
            int r0 = r4.readInt()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L1e
            r0 = r1
            goto L1f
        L1e:
            r0 = r2
        L1f:
            r3.mFromLayout = r0
            int r0 = r4.readInt()
            r3.mFragmentId = r0
            int r0 = r4.readInt()
            r3.mContainerId = r0
            java.lang.String r0 = r4.readString()
            r3.mTag = r0
            int r0 = r4.readInt()
            if (r0 == 0) goto L3b
            r0 = r1
            goto L3c
        L3b:
            r0 = r2
        L3c:
            r3.mRetainInstance = r0
            int r0 = r4.readInt()
            if (r0 == 0) goto L46
            r0 = r1
            goto L47
        L46:
            r0 = r2
        L47:
            r3.mRemoving = r0
            int r0 = r4.readInt()
            if (r0 == 0) goto L51
            r0 = r1
            goto L52
        L51:
            r0 = r2
        L52:
            r3.mDetached = r0
            android.os.Bundle r0 = r4.readBundle()
            r3.mArguments = r0
            int r0 = r4.readInt()
            if (r0 == 0) goto L61
            goto L62
        L61:
            r1 = r2
        L62:
            r3.mHidden = r1
            android.os.Bundle r0 = r4.readBundle()
            r3.mSavedFragmentState = r0
            int r4 = r4.readInt()
            r3.mMaxLifecycleState = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentState.<init>(android.os.Parcel):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String toString() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 128(0x80, float:1.8E-43)
            r0.<init>(r1)
            java.lang.String r1 = "FragmentState{"
            r0.append(r1)
            java.lang.String r1 = r2.mClassName
            r0.append(r1)
            java.lang.String r1 = " ("
            r0.append(r1)
            java.lang.String r1 = r2.mWho
            r0.append(r1)
            java.lang.String r1 = ")}:"
            r0.append(r1)
            boolean r1 = r2.mFromLayout
            if (r1 == 0) goto L2e
            java.lang.String r1 = " fromLayout"
            r0.append(r1)
        L2e:
            int r1 = r2.mContainerId
            if (r1 == 0) goto L40
            java.lang.String r1 = " id=0x"
            r0.append(r1)
            int r1 = r2.mContainerId
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
        L40:
            java.lang.String r1 = r2.mTag
            if (r1 == 0) goto L54
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L54
            java.lang.String r1 = " tag="
            r0.append(r1)
            java.lang.String r1 = r2.mTag
            r0.append(r1)
        L54:
            boolean r1 = r2.mRetainInstance
            if (r1 == 0) goto L5d
            java.lang.String r1 = " retainInstance"
            r0.append(r1)
        L5d:
            boolean r1 = r2.mRemoving
            if (r1 == 0) goto L66
            java.lang.String r1 = " removing"
            r0.append(r1)
        L66:
            boolean r1 = r2.mDetached
            if (r1 == 0) goto L6f
            java.lang.String r1 = " detached"
            r0.append(r1)
        L6f:
            boolean r1 = r2.mHidden
            if (r1 == 0) goto L78
            java.lang.String r1 = " hidden"
            r0.append(r1)
        L78:
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentState.toString():java.lang.String");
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
            java.lang.String r3 = r1.mClassName
            r2.writeString(r3)
            java.lang.String r3 = r1.mWho
            r2.writeString(r3)
            boolean r3 = r1.mFromLayout
            r2.writeInt(r3)
            int r3 = r1.mFragmentId
            r2.writeInt(r3)
            int r3 = r1.mContainerId
            r2.writeInt(r3)
            java.lang.String r3 = r1.mTag
            r2.writeString(r3)
            boolean r3 = r1.mRetainInstance
            r2.writeInt(r3)
            boolean r3 = r1.mRemoving
            r2.writeInt(r3)
            boolean r3 = r1.mDetached
            r2.writeInt(r3)
            android.os.Bundle r3 = r1.mArguments
            r2.writeBundle(r3)
            boolean r3 = r1.mHidden
            r2.writeInt(r3)
            android.os.Bundle r3 = r1.mSavedFragmentState
            r2.writeBundle(r3)
            int r3 = r1.mMaxLifecycleState
            r2.writeInt(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentState.writeToParcel(android.os.Parcel, int):void");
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
            androidx.fragment.app.FragmentState$1 r0 = new androidx.fragment.app.FragmentState$1
            r0.<init>()
            androidx.fragment.app.FragmentState.CREATOR = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentState.<clinit>():void");
    }
}
