package androidx.constraintlayout.motion.widget;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class KeyFrames {
    private static final String CUSTOM_ATTRIBUTE = "CustomAttribute";
    private static final String CUSTOM_METHOD = "CustomMethod";
    private static final String TAG = "KeyFrames";
    public static final int UNSET = -1;
    static HashMap<String, Constructor<? extends Key>> sKeyMakers;
    private HashMap<Integer, ArrayList<Key>> mFramesMap;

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
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            androidx.constraintlayout.motion.widget.KeyFrames.sKeyMakers = r0
            java.lang.String r1 = "KeyAttribute"
            java.lang.Class<androidx.constraintlayout.motion.widget.KeyAttributes> r2 = androidx.constraintlayout.motion.widget.KeyAttributes.class
            r3 = 0
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: java.lang.NoSuchMethodException -> L57
            java.lang.reflect.Constructor r2 = r2.getConstructor(r4)     // Catch: java.lang.NoSuchMethodException -> L57
            r0.put(r1, r2)     // Catch: java.lang.NoSuchMethodException -> L57
            java.util.HashMap<java.lang.String, java.lang.reflect.Constructor<? extends androidx.constraintlayout.motion.widget.Key>> r0 = androidx.constraintlayout.motion.widget.KeyFrames.sKeyMakers     // Catch: java.lang.NoSuchMethodException -> L57
            java.lang.String r1 = "KeyPosition"
            java.lang.Class<androidx.constraintlayout.motion.widget.KeyPosition> r2 = androidx.constraintlayout.motion.widget.KeyPosition.class
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: java.lang.NoSuchMethodException -> L57
            java.lang.reflect.Constructor r2 = r2.getConstructor(r4)     // Catch: java.lang.NoSuchMethodException -> L57
            r0.put(r1, r2)     // Catch: java.lang.NoSuchMethodException -> L57
            java.util.HashMap<java.lang.String, java.lang.reflect.Constructor<? extends androidx.constraintlayout.motion.widget.Key>> r0 = androidx.constraintlayout.motion.widget.KeyFrames.sKeyMakers     // Catch: java.lang.NoSuchMethodException -> L57
            java.lang.String r1 = "KeyCycle"
            java.lang.Class<androidx.constraintlayout.motion.widget.KeyCycle> r2 = androidx.constraintlayout.motion.widget.KeyCycle.class
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: java.lang.NoSuchMethodException -> L57
            java.lang.reflect.Constructor r2 = r2.getConstructor(r4)     // Catch: java.lang.NoSuchMethodException -> L57
            r0.put(r1, r2)     // Catch: java.lang.NoSuchMethodException -> L57
            java.util.HashMap<java.lang.String, java.lang.reflect.Constructor<? extends androidx.constraintlayout.motion.widget.Key>> r0 = androidx.constraintlayout.motion.widget.KeyFrames.sKeyMakers     // Catch: java.lang.NoSuchMethodException -> L57
            java.lang.String r1 = "KeyTimeCycle"
            java.lang.Class<androidx.constraintlayout.motion.widget.KeyTimeCycle> r2 = androidx.constraintlayout.motion.widget.KeyTimeCycle.class
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: java.lang.NoSuchMethodException -> L57
            java.lang.reflect.Constructor r2 = r2.getConstructor(r4)     // Catch: java.lang.NoSuchMethodException -> L57
            r0.put(r1, r2)     // Catch: java.lang.NoSuchMethodException -> L57
            java.util.HashMap<java.lang.String, java.lang.reflect.Constructor<? extends androidx.constraintlayout.motion.widget.Key>> r0 = androidx.constraintlayout.motion.widget.KeyFrames.sKeyMakers     // Catch: java.lang.NoSuchMethodException -> L57
            java.lang.String r1 = "KeyTrigger"
            java.lang.Class<androidx.constraintlayout.motion.widget.KeyTrigger> r2 = androidx.constraintlayout.motion.widget.KeyTrigger.class
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch: java.lang.NoSuchMethodException -> L57
            java.lang.reflect.Constructor r2 = r2.getConstructor(r3)     // Catch: java.lang.NoSuchMethodException -> L57
            r0.put(r1, r2)     // Catch: java.lang.NoSuchMethodException -> L57
            goto L5f
        L57:
            r0 = move-exception
            java.lang.String r1 = "KeyFrames"
            java.lang.String r2 = "unable to load"
            android.util.Log.e(r1, r2, r0)
        L5f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyFrames.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addKey(androidx.constraintlayout.motion.widget.Key r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap<java.lang.Integer, java.util.ArrayList<androidx.constraintlayout.motion.widget.Key>> r0 = r3.mFramesMap
            int r1 = r4.mTargetId
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r0 = r0.containsKey(r1)
            if (r0 != 0) goto L23
            java.util.HashMap<java.lang.Integer, java.util.ArrayList<androidx.constraintlayout.motion.widget.Key>> r0 = r3.mFramesMap
            int r1 = r4.mTargetId
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.put(r1, r2)
        L23:
            java.util.HashMap<java.lang.Integer, java.util.ArrayList<androidx.constraintlayout.motion.widget.Key>> r0 = r3.mFramesMap
            int r1 = r4.mTargetId
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L36
            r0.add(r4)
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyFrames.addKey(androidx.constraintlayout.motion.widget.Key):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public KeyFrames() {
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
            r1.mFramesMap = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyFrames.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public KeyFrames(android.content.Context r7, org.xmlpull.v1.XmlPullParser r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r6.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r6.mFramesMap = r0
            int r0 = r8.getEventType()     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            r1 = 0
        L14:
            r2 = 1
            if (r0 == r2) goto Lba
            r2 = 2
            if (r0 == r2) goto L2c
            r2 = 3
            if (r0 == r2) goto L1f
            goto Lab
        L1f:
            java.lang.String r0 = "KeyFrameSet"
            java.lang.String r2 = r8.getName()     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            boolean r0 = r0.equals(r2)     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            if (r0 == 0) goto Lab
            return
        L2c:
            java.lang.String r0 = r8.getName()     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            java.util.HashMap<java.lang.String, java.lang.reflect.Constructor<? extends androidx.constraintlayout.motion.widget.Key>> r2 = androidx.constraintlayout.motion.widget.KeyFrames.sKeyMakers     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            boolean r2 = r2.containsKey(r0)     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            if (r2 == 0) goto L84
            java.util.HashMap<java.lang.String, java.lang.reflect.Constructor<? extends androidx.constraintlayout.motion.widget.Key>> r2 = androidx.constraintlayout.motion.widget.KeyFrames.sKeyMakers     // Catch: java.lang.Exception -> L77 java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            java.lang.Object r2 = r2.get(r0)     // Catch: java.lang.Exception -> L77 java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            java.lang.reflect.Constructor r2 = (java.lang.reflect.Constructor) r2     // Catch: java.lang.Exception -> L77 java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            if (r2 == 0) goto L58
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Exception -> L77 java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            java.lang.Object r0 = r2.newInstance(r0)     // Catch: java.lang.Exception -> L77 java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            androidx.constraintlayout.motion.widget.Key r0 = (androidx.constraintlayout.motion.widget.Key) r0     // Catch: java.lang.Exception -> L77 java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            android.util.AttributeSet r1 = android.util.Xml.asAttributeSet(r8)     // Catch: java.lang.Exception -> L56 java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            r0.load(r7, r1)     // Catch: java.lang.Exception -> L56 java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            r6.addKey(r0)     // Catch: java.lang.Exception -> L56 java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            goto L82
        L56:
            r1 = move-exception
            goto L7b
        L58:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException     // Catch: java.lang.Exception -> L77 java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L77 java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            r3.<init>()     // Catch: java.lang.Exception -> L77 java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            java.lang.String r4 = "Keymaker for "
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Exception -> L77 java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            java.lang.StringBuilder r0 = r3.append(r0)     // Catch: java.lang.Exception -> L77 java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            java.lang.String r3 = " not found"
            java.lang.StringBuilder r0 = r0.append(r3)     // Catch: java.lang.Exception -> L77 java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L77 java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            r2.<init>(r0)     // Catch: java.lang.Exception -> L77 java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            throw r2     // Catch: java.lang.Exception -> L77 java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
        L77:
            r0 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
        L7b:
            java.lang.String r2 = "KeyFrames"
            java.lang.String r3 = "unable to create "
            android.util.Log.e(r2, r3, r1)     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
        L82:
            r1 = r0
            goto Lab
        L84:
            java.lang.String r2 = "CustomAttribute"
            boolean r2 = r0.equalsIgnoreCase(r2)     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            if (r2 == 0) goto L98
            if (r1 == 0) goto Lab
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r0 = r1.mCustomConstraints     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            if (r0 == 0) goto Lab
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r0 = r1.mCustomConstraints     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            androidx.constraintlayout.widget.ConstraintAttribute.parse(r7, r8, r0)     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            goto Lab
        L98:
            java.lang.String r2 = "CustomMethod"
            boolean r0 = r0.equalsIgnoreCase(r2)     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            if (r0 == 0) goto Lab
            if (r1 == 0) goto Lab
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r0 = r1.mCustomConstraints     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            if (r0 == 0) goto Lab
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r0 = r1.mCustomConstraints     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            androidx.constraintlayout.widget.ConstraintAttribute.parse(r7, r8, r0)     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
        Lab:
            int r0 = r8.next()     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            goto L14
        Lb1:
            r7 = move-exception
            r7.printStackTrace()
            goto Lba
        Lb6:
            r7 = move-exception
            r7.printStackTrace()
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyFrames.<init>(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addAllFrames(androidx.constraintlayout.motion.widget.MotionController r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap<java.lang.Integer, java.util.ArrayList<androidx.constraintlayout.motion.widget.Key>> r0 = r2.mFramesMap
            r1 = -1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L17
            r3.addKeys(r0)
        L17:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyFrames.addAllFrames(androidx.constraintlayout.motion.widget.MotionController):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addFrames(androidx.constraintlayout.motion.widget.MotionController r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap<java.lang.Integer, java.util.ArrayList<androidx.constraintlayout.motion.widget.Key>> r0 = r3.mFramesMap
            int r1 = r4.mId
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L18
            r4.addKeys(r0)
        L18:
            java.util.HashMap<java.lang.Integer, java.util.ArrayList<androidx.constraintlayout.motion.widget.Key>> r0 = r3.mFramesMap
            r1 = -1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L4b
            java.util.Iterator r0 = r0.iterator()
        L2b:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L4b
            java.lang.Object r1 = r0.next()
            androidx.constraintlayout.motion.widget.Key r1 = (androidx.constraintlayout.motion.widget.Key) r1
            android.view.View r2 = r4.mView
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r2 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r2
            java.lang.String r2 = r2.constraintTag
            boolean r2 = r1.matches(r2)
            if (r2 == 0) goto L2b
            r4.addKey(r1)
            goto L2b
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyFrames.addFrames(androidx.constraintlayout.motion.widget.MotionController):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.lang.String name(int r1, android.content.Context r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.res.Resources r2 = r2.getResources()
            java.lang.String r1 = r2.getResourceEntryName(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyFrames.name(int, android.content.Context):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.Set<java.lang.Integer> getKeys() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap<java.lang.Integer, java.util.ArrayList<androidx.constraintlayout.motion.widget.Key>> r0 = r1.mFramesMap
            java.util.Set r0 = r0.keySet()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyFrames.getKeys():java.util.Set");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.ArrayList<androidx.constraintlayout.motion.widget.Key> getKeyFramesForView(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.HashMap<java.lang.Integer, java.util.ArrayList<androidx.constraintlayout.motion.widget.Key>> r0 = r1.mFramesMap
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r2 = r0.get(r2)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyFrames.getKeyFramesForView(int):java.util.ArrayList");
    }
}
