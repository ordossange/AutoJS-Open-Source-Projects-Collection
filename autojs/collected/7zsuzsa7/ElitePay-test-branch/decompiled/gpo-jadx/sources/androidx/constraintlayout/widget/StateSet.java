package androidx.constraintlayout.widget;

import android.util.SparseArray;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class StateSet {
    private static final boolean DEBUG = false;
    public static final String TAG = "ConstraintLayoutStates";
    private SparseArray<ConstraintSet> mConstraintSetMap;
    private ConstraintsChangedListener mConstraintsChangedListener;
    int mCurrentConstraintNumber;
    int mCurrentStateId;
    ConstraintSet mDefaultConstraintSet;
    int mDefaultState;
    private SparseArray<State> mStateList;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public StateSet(android.content.Context r2, org.xmlpull.v1.XmlPullParser r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = -1
            r1.mDefaultState = r0
            r1.mCurrentStateId = r0
            r1.mCurrentConstraintNumber = r0
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            r1.mStateList = r0
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            r1.mConstraintSetMap = r0
            r0 = 0
            r1.mConstraintsChangedListener = r0
            r1.load(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.StateSet.<init>(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void load(android.content.Context r9, org.xmlpull.v1.XmlPullParser r10) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.util.AttributeSet r0 = android.util.Xml.asAttributeSet(r10)
            int[] r1 = androidx.constraintlayout.widget.R.styleable.StateSet
            android.content.res.TypedArray r0 = r9.obtainStyledAttributes(r0, r1)
            int r1 = r0.getIndexCount()
            r2 = 0
            r3 = r2
        L15:
            if (r3 >= r1) goto L2a
            int r4 = r0.getIndex(r3)
            int r5 = androidx.constraintlayout.widget.R.styleable.StateSet_defaultState
            if (r4 != r5) goto L27
            int r5 = r8.mDefaultState
            int r4 = r0.getResourceId(r4, r5)
            r8.mDefaultState = r4
        L27:
            int r3 = r3 + 1
            goto L15
        L2a:
            r0.recycle()
            int r0 = r10.getEventType()     // Catch: java.io.IOException -> La2 org.xmlpull.v1.XmlPullParserException -> La7
            r1 = 0
        L32:
            r3 = 1
            if (r0 == r3) goto Lab
            if (r0 == 0) goto L9a
            java.lang.String r4 = "StateSet"
            r5 = 3
            r6 = 2
            if (r0 == r6) goto L4b
            if (r0 == r5) goto L40
            goto L9d
        L40:
            java.lang.String r0 = r10.getName()     // Catch: java.io.IOException -> La2 org.xmlpull.v1.XmlPullParserException -> La7
            boolean r0 = r4.equals(r0)     // Catch: java.io.IOException -> La2 org.xmlpull.v1.XmlPullParserException -> La7
            if (r0 == 0) goto L9d
            return
        L4b:
            java.lang.String r0 = r10.getName()     // Catch: java.io.IOException -> La2 org.xmlpull.v1.XmlPullParserException -> La7
            int r7 = r0.hashCode()     // Catch: java.io.IOException -> La2 org.xmlpull.v1.XmlPullParserException -> La7
            switch(r7) {
                case 80204913: goto L72;
                case 1301459538: goto L68;
                case 1382829617: goto L61;
                case 1901439077: goto L57;
                default: goto L56;
            }     // Catch: java.io.IOException -> La2 org.xmlpull.v1.XmlPullParserException -> La7
        L56:
            goto L7c
        L57:
            java.lang.String r3 = "Variant"
            boolean r0 = r0.equals(r3)     // Catch: java.io.IOException -> La2 org.xmlpull.v1.XmlPullParserException -> La7
            if (r0 == 0) goto L7c
            r3 = r5
            goto L7d
        L61:
            boolean r0 = r0.equals(r4)     // Catch: java.io.IOException -> La2 org.xmlpull.v1.XmlPullParserException -> La7
            if (r0 == 0) goto L7c
            goto L7d
        L68:
            java.lang.String r3 = "LayoutDescription"
            boolean r0 = r0.equals(r3)     // Catch: java.io.IOException -> La2 org.xmlpull.v1.XmlPullParserException -> La7
            if (r0 == 0) goto L7c
            r3 = r2
            goto L7d
        L72:
            java.lang.String r3 = "State"
            boolean r0 = r0.equals(r3)     // Catch: java.io.IOException -> La2 org.xmlpull.v1.XmlPullParserException -> La7
            if (r0 == 0) goto L7c
            r3 = r6
            goto L7d
        L7c:
            r3 = -1
        L7d:
            if (r3 == r6) goto L8d
            if (r3 == r5) goto L82
            goto L9d
        L82:
            androidx.constraintlayout.widget.StateSet$Variant r0 = new androidx.constraintlayout.widget.StateSet$Variant     // Catch: java.io.IOException -> La2 org.xmlpull.v1.XmlPullParserException -> La7
            r0.<init>(r9, r10)     // Catch: java.io.IOException -> La2 org.xmlpull.v1.XmlPullParserException -> La7
            if (r1 == 0) goto L9d
            r1.add(r0)     // Catch: java.io.IOException -> La2 org.xmlpull.v1.XmlPullParserException -> La7
            goto L9d
        L8d:
            androidx.constraintlayout.widget.StateSet$State r1 = new androidx.constraintlayout.widget.StateSet$State     // Catch: java.io.IOException -> La2 org.xmlpull.v1.XmlPullParserException -> La7
            r1.<init>(r9, r10)     // Catch: java.io.IOException -> La2 org.xmlpull.v1.XmlPullParserException -> La7
            android.util.SparseArray<androidx.constraintlayout.widget.StateSet$State> r0 = r8.mStateList     // Catch: java.io.IOException -> La2 org.xmlpull.v1.XmlPullParserException -> La7
            int r3 = r1.mId     // Catch: java.io.IOException -> La2 org.xmlpull.v1.XmlPullParserException -> La7
            r0.put(r3, r1)     // Catch: java.io.IOException -> La2 org.xmlpull.v1.XmlPullParserException -> La7
            goto L9d
        L9a:
            r10.getName()     // Catch: java.io.IOException -> La2 org.xmlpull.v1.XmlPullParserException -> La7
        L9d:
            int r0 = r10.next()     // Catch: java.io.IOException -> La2 org.xmlpull.v1.XmlPullParserException -> La7
            goto L32
        La2:
            r9 = move-exception
            r9.printStackTrace()
            goto Lab
        La7:
            r9 = move-exception
            r9.printStackTrace()
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.StateSet.load(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean needsToChange(int r5, float r6, float r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.mCurrentStateId
            r1 = 1
            if (r0 == r5) goto Lb
            return r1
        Lb:
            r2 = -1
            r3 = 0
            if (r5 != r2) goto L16
            android.util.SparseArray<androidx.constraintlayout.widget.StateSet$State> r5 = r4.mStateList
            java.lang.Object r5 = r5.valueAt(r3)
            goto L1c
        L16:
            android.util.SparseArray<androidx.constraintlayout.widget.StateSet$State> r5 = r4.mStateList
            java.lang.Object r5 = r5.get(r0)
        L1c:
            androidx.constraintlayout.widget.StateSet$State r5 = (androidx.constraintlayout.widget.StateSet.State) r5
            int r0 = r4.mCurrentConstraintNumber
            if (r0 == r2) goto L33
            java.util.ArrayList<androidx.constraintlayout.widget.StateSet$Variant> r0 = r5.mVariants
            int r2 = r4.mCurrentConstraintNumber
            java.lang.Object r0 = r0.get(r2)
            androidx.constraintlayout.widget.StateSet$Variant r0 = (androidx.constraintlayout.widget.StateSet.Variant) r0
            boolean r0 = r0.match(r6, r7)
            if (r0 == 0) goto L33
            return r3
        L33:
            int r0 = r4.mCurrentConstraintNumber
            int r5 = r5.findMatch(r6, r7)
            if (r0 != r5) goto L3c
            return r3
        L3c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.StateSet.needsToChange(int, float, float):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setOnConstraintsChanged(androidx.constraintlayout.widget.ConstraintsChangedListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mConstraintsChangedListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.StateSet.setOnConstraintsChanged(androidx.constraintlayout.widget.ConstraintsChangedListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int stateGetConstraintID(int r2, int r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r3 = (float) r3
            float r4 = (float) r4
            r0 = -1
            int r2 = r1.updateConstraints(r0, r2, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.StateSet.stateGetConstraintID(int, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int convertToConstraintSet(int r5, int r6, float r7, float r8) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.util.SparseArray<androidx.constraintlayout.widget.StateSet$State> r0 = r4.mStateList
            java.lang.Object r0 = r0.get(r6)
            androidx.constraintlayout.widget.StateSet$State r0 = (androidx.constraintlayout.widget.StateSet.State) r0
            if (r0 != 0) goto L10
            return r6
        L10:
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r1 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r1 == 0) goto L43
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 != 0) goto L1b
            goto L43
        L1b:
            java.util.ArrayList<androidx.constraintlayout.widget.StateSet$Variant> r6 = r0.mVariants
            java.util.Iterator r6 = r6.iterator()
            r1 = 0
        L22:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L3b
            java.lang.Object r2 = r6.next()
            androidx.constraintlayout.widget.StateSet$Variant r2 = (androidx.constraintlayout.widget.StateSet.Variant) r2
            boolean r3 = r2.match(r7, r8)
            if (r3 == 0) goto L22
            int r1 = r2.mConstraintID
            if (r5 != r1) goto L39
            return r5
        L39:
            r1 = r2
            goto L22
        L3b:
            if (r1 == 0) goto L40
            int r5 = r1.mConstraintID
            return r5
        L40:
            int r5 = r0.mConstraintID
            return r5
        L43:
            int r6 = r0.mConstraintID
            if (r6 != r5) goto L48
            return r5
        L48:
            java.util.ArrayList<androidx.constraintlayout.widget.StateSet$Variant> r6 = r0.mVariants
            java.util.Iterator r6 = r6.iterator()
        L4e:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L5f
            java.lang.Object r7 = r6.next()
            androidx.constraintlayout.widget.StateSet$Variant r7 = (androidx.constraintlayout.widget.StateSet.Variant) r7
            int r7 = r7.mConstraintID
            if (r5 != r7) goto L4e
            return r5
        L5f:
            int r5 = r0.mConstraintID
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.StateSet.convertToConstraintSet(int, int, float, float):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int updateConstraints(int r3, int r4, float r5, float r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -1
            if (r3 != r4) goto L4b
            if (r4 != r0) goto L14
            android.util.SparseArray<androidx.constraintlayout.widget.StateSet$State> r4 = r2.mStateList
            r1 = 0
            java.lang.Object r4 = r4.valueAt(r1)
            androidx.constraintlayout.widget.StateSet$State r4 = (androidx.constraintlayout.widget.StateSet.State) r4
            goto L1e
        L14:
            android.util.SparseArray<androidx.constraintlayout.widget.StateSet$State> r4 = r2.mStateList
            int r1 = r2.mCurrentStateId
            java.lang.Object r4 = r4.get(r1)
            androidx.constraintlayout.widget.StateSet$State r4 = (androidx.constraintlayout.widget.StateSet.State) r4
        L1e:
            if (r4 != 0) goto L21
            return r0
        L21:
            int r1 = r2.mCurrentConstraintNumber
            if (r1 == r0) goto L34
            java.util.ArrayList<androidx.constraintlayout.widget.StateSet$Variant> r1 = r4.mVariants
            java.lang.Object r1 = r1.get(r3)
            androidx.constraintlayout.widget.StateSet$Variant r1 = (androidx.constraintlayout.widget.StateSet.Variant) r1
            boolean r1 = r1.match(r5, r6)
            if (r1 == 0) goto L34
            return r3
        L34:
            int r5 = r4.findMatch(r5, r6)
            if (r3 != r5) goto L3b
            return r3
        L3b:
            if (r5 != r0) goto L40
            int r3 = r4.mConstraintID
            goto L4a
        L40:
            java.util.ArrayList<androidx.constraintlayout.widget.StateSet$Variant> r3 = r4.mVariants
            java.lang.Object r3 = r3.get(r5)
            androidx.constraintlayout.widget.StateSet$Variant r3 = (androidx.constraintlayout.widget.StateSet.Variant) r3
            int r3 = r3.mConstraintID
        L4a:
            return r3
        L4b:
            android.util.SparseArray<androidx.constraintlayout.widget.StateSet$State> r3 = r2.mStateList
            java.lang.Object r3 = r3.get(r4)
            androidx.constraintlayout.widget.StateSet$State r3 = (androidx.constraintlayout.widget.StateSet.State) r3
            if (r3 != 0) goto L56
            return r0
        L56:
            int r4 = r3.findMatch(r5, r6)
            if (r4 != r0) goto L5f
            int r3 = r3.mConstraintID
            goto L69
        L5f:
            java.util.ArrayList<androidx.constraintlayout.widget.StateSet$Variant> r3 = r3.mVariants
            java.lang.Object r3 = r3.get(r4)
            androidx.constraintlayout.widget.StateSet$Variant r3 = (androidx.constraintlayout.widget.StateSet.Variant) r3
            int r3 = r3.mConstraintID
        L69:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.StateSet.updateConstraints(int, int, float, float):int");
    }

    static class State {
        int mConstraintID;
        int mId;
        boolean mIsLayout;
        ArrayList<Variant> mVariants;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public State(android.content.Context r6, org.xmlpull.v1.XmlPullParser r7) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r5.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r5.mVariants = r0
                r0 = -1
                r5.mConstraintID = r0
                r0 = 0
                r5.mIsLayout = r0
                android.util.AttributeSet r7 = android.util.Xml.asAttributeSet(r7)
                int[] r1 = androidx.constraintlayout.widget.R.styleable.State
                android.content.res.TypedArray r7 = r6.obtainStyledAttributes(r7, r1)
                int r1 = r7.getIndexCount()
            L23:
                if (r0 >= r1) goto L63
                int r2 = r7.getIndex(r0)
                int r3 = androidx.constraintlayout.widget.R.styleable.State_android_id
                if (r2 != r3) goto L36
                int r3 = r5.mId
                int r2 = r7.getResourceId(r2, r3)
                r5.mId = r2
                goto L60
            L36:
                int r3 = androidx.constraintlayout.widget.R.styleable.State_constraints
                if (r2 != r3) goto L60
                int r3 = r5.mConstraintID
                int r2 = r7.getResourceId(r2, r3)
                r5.mConstraintID = r2
                android.content.res.Resources r2 = r6.getResources()
                int r3 = r5.mConstraintID
                java.lang.String r2 = r2.getResourceTypeName(r3)
                android.content.res.Resources r3 = r6.getResources()
                int r4 = r5.mConstraintID
                r3.getResourceName(r4)
                java.lang.String r3 = "layout"
                boolean r2 = r3.equals(r2)
                if (r2 == 0) goto L60
                r2 = 1
                r5.mIsLayout = r2
            L60:
                int r0 = r0 + 1
                goto L23
            L63:
                r7.recycle()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.StateSet.State.<init>(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void add(androidx.constraintlayout.widget.StateSet.Variant r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.ArrayList<androidx.constraintlayout.widget.StateSet$Variant> r0 = r1.mVariants
                r0.add(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.StateSet.State.add(androidx.constraintlayout.widget.StateSet$Variant):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int findMatch(float r3, float r4) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
            L6:
                java.util.ArrayList<androidx.constraintlayout.widget.StateSet$Variant> r1 = r2.mVariants
                int r1 = r1.size()
                if (r0 >= r1) goto L20
                java.util.ArrayList<androidx.constraintlayout.widget.StateSet$Variant> r1 = r2.mVariants
                java.lang.Object r1 = r1.get(r0)
                androidx.constraintlayout.widget.StateSet$Variant r1 = (androidx.constraintlayout.widget.StateSet.Variant) r1
                boolean r1 = r1.match(r3, r4)
                if (r1 == 0) goto L1d
                return r0
            L1d:
                int r0 = r0 + 1
                goto L6
            L20:
                r3 = -1
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.StateSet.State.findMatch(float, float):int");
        }
    }

    static class Variant {
        int mConstraintID;
        int mId;
        boolean mIsLayout;
        float mMaxHeight;
        float mMaxWidth;
        float mMinHeight;
        float mMinWidth;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Variant(android.content.Context r6, org.xmlpull.v1.XmlPullParser r7) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r5.<init>()
                r0 = 2143289344(0x7fc00000, float:NaN)
                r5.mMinWidth = r0
                r5.mMinHeight = r0
                r5.mMaxWidth = r0
                r5.mMaxHeight = r0
                r0 = -1
                r5.mConstraintID = r0
                r0 = 0
                r5.mIsLayout = r0
                android.util.AttributeSet r7 = android.util.Xml.asAttributeSet(r7)
                int[] r1 = androidx.constraintlayout.widget.R.styleable.Variant
                android.content.res.TypedArray r7 = r6.obtainStyledAttributes(r7, r1)
                int r1 = r7.getIndexCount()
            L26:
                if (r0 >= r1) goto L95
                int r2 = r7.getIndex(r0)
                int r3 = androidx.constraintlayout.widget.R.styleable.Variant_constraints
                if (r2 != r3) goto L57
                int r3 = r5.mConstraintID
                int r2 = r7.getResourceId(r2, r3)
                r5.mConstraintID = r2
                android.content.res.Resources r2 = r6.getResources()
                int r3 = r5.mConstraintID
                java.lang.String r2 = r2.getResourceTypeName(r3)
                android.content.res.Resources r3 = r6.getResources()
                int r4 = r5.mConstraintID
                r3.getResourceName(r4)
                java.lang.String r3 = "layout"
                boolean r2 = r3.equals(r2)
                if (r2 == 0) goto L92
                r2 = 1
                r5.mIsLayout = r2
                goto L92
            L57:
                int r3 = androidx.constraintlayout.widget.R.styleable.Variant_region_heightLessThan
                if (r2 != r3) goto L64
                float r3 = r5.mMaxHeight
                float r2 = r7.getDimension(r2, r3)
                r5.mMaxHeight = r2
                goto L92
            L64:
                int r3 = androidx.constraintlayout.widget.R.styleable.Variant_region_heightMoreThan
                if (r2 != r3) goto L71
                float r3 = r5.mMinHeight
                float r2 = r7.getDimension(r2, r3)
                r5.mMinHeight = r2
                goto L92
            L71:
                int r3 = androidx.constraintlayout.widget.R.styleable.Variant_region_widthLessThan
                if (r2 != r3) goto L7e
                float r3 = r5.mMaxWidth
                float r2 = r7.getDimension(r2, r3)
                r5.mMaxWidth = r2
                goto L92
            L7e:
                int r3 = androidx.constraintlayout.widget.R.styleable.Variant_region_widthMoreThan
                if (r2 != r3) goto L8b
                float r3 = r5.mMinWidth
                float r2 = r7.getDimension(r2, r3)
                r5.mMinWidth = r2
                goto L92
            L8b:
                java.lang.String r2 = "ConstraintLayoutStates"
                java.lang.String r3 = "Unknown tag"
                android.util.Log.v(r2, r3)
            L92:
                int r0 = r0 + 1
                goto L26
            L95:
                r7.recycle()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.StateSet.Variant.<init>(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        boolean match(float r3, float r4) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                float r0 = r2.mMinWidth
                boolean r0 = java.lang.Float.isNaN(r0)
                r1 = 0
                if (r0 != 0) goto L15
                float r0 = r2.mMinWidth
                int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r0 >= 0) goto L15
                return r1
            L15:
                float r0 = r2.mMinHeight
                boolean r0 = java.lang.Float.isNaN(r0)
                if (r0 != 0) goto L24
                float r0 = r2.mMinHeight
                int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r0 >= 0) goto L24
                return r1
            L24:
                float r0 = r2.mMaxWidth
                boolean r0 = java.lang.Float.isNaN(r0)
                if (r0 != 0) goto L33
                float r0 = r2.mMaxWidth
                int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r3 <= 0) goto L33
                return r1
            L33:
                float r3 = r2.mMaxHeight
                boolean r3 = java.lang.Float.isNaN(r3)
                if (r3 != 0) goto L42
                float r3 = r2.mMaxHeight
                int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
                if (r3 <= 0) goto L42
                return r1
            L42:
                r3 = 1
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.StateSet.Variant.match(float, float):boolean");
        }
    }
}
