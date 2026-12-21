package androidx.transition;

import android.content.Context;
import androidx.collection.ArrayMap;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes.dex */
public class TransitionInflater {
    private static final ArrayMap<String, Constructor<?>> CONSTRUCTORS;
    private static final Class<?>[] CONSTRUCTOR_SIGNATURE;
    private final Context mContext;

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
            r0 = 2
            java.lang.Class[] r0 = new java.lang.Class[r0]
            r1 = 0
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            r0[r1] = r2
            r1 = 1
            java.lang.Class<android.util.AttributeSet> r2 = android.util.AttributeSet.class
            r0[r1] = r2
            androidx.transition.TransitionInflater.CONSTRUCTOR_SIGNATURE = r0
            androidx.collection.ArrayMap r0 = new androidx.collection.ArrayMap
            r0.<init>()
            androidx.transition.TransitionInflater.CONSTRUCTORS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionInflater.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private TransitionInflater(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.mContext = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionInflater.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.transition.TransitionInflater from(android.content.Context r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.transition.TransitionInflater r0 = new androidx.transition.TransitionInflater
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionInflater.from(android.content.Context):androidx.transition.TransitionInflater");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.Transition inflateTransition(int r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r4.mContext
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.XmlResourceParser r5 = r0.getXml(r5)
            android.util.AttributeSet r0 = android.util.Xml.asAttributeSet(r5)     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e org.xmlpull.v1.XmlPullParserException -> L44
            r1 = 0
            androidx.transition.Transition r0 = r4.createTransitionFromXml(r5, r0, r1)     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e org.xmlpull.v1.XmlPullParserException -> L44
            r5.close()
            return r0
        L1c:
            r0 = move-exception
            goto L4f
        L1e:
            r0 = move-exception
            android.view.InflateException r1 = new android.view.InflateException     // Catch: java.lang.Throwable -> L1c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1c
            r2.<init>()     // Catch: java.lang.Throwable -> L1c
            java.lang.String r3 = r5.getPositionDescription()     // Catch: java.lang.Throwable -> L1c
            java.lang.StringBuilder r2 = r2.append(r3)     // Catch: java.lang.Throwable -> L1c
            java.lang.String r3 = ": "
            java.lang.StringBuilder r2 = r2.append(r3)     // Catch: java.lang.Throwable -> L1c
            java.lang.String r3 = r0.getMessage()     // Catch: java.lang.Throwable -> L1c
            java.lang.StringBuilder r2 = r2.append(r3)     // Catch: java.lang.Throwable -> L1c
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L1c
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> L1c
            throw r1     // Catch: java.lang.Throwable -> L1c
        L44:
            r0 = move-exception
            android.view.InflateException r1 = new android.view.InflateException     // Catch: java.lang.Throwable -> L1c
            java.lang.String r2 = r0.getMessage()     // Catch: java.lang.Throwable -> L1c
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> L1c
            throw r1     // Catch: java.lang.Throwable -> L1c
        L4f:
            r5.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionInflater.inflateTransition(int):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.transition.TransitionManager inflateTransitionManager(int r4, android.view.ViewGroup r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r3.mContext
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.XmlResourceParser r4 = r0.getXml(r4)
            android.util.AttributeSet r0 = android.util.Xml.asAttributeSet(r4)     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d org.xmlpull.v1.XmlPullParserException -> L46
            androidx.transition.TransitionManager r5 = r3.createTransitionManagerFromXml(r4, r0, r5)     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d org.xmlpull.v1.XmlPullParserException -> L46
            r4.close()
            return r5
        L1b:
            r5 = move-exception
            goto L54
        L1d:
            r5 = move-exception
            android.view.InflateException r0 = new android.view.InflateException     // Catch: java.lang.Throwable -> L1b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1b
            r1.<init>()     // Catch: java.lang.Throwable -> L1b
            java.lang.String r2 = r4.getPositionDescription()     // Catch: java.lang.Throwable -> L1b
            java.lang.StringBuilder r1 = r1.append(r2)     // Catch: java.lang.Throwable -> L1b
            java.lang.String r2 = ": "
            java.lang.StringBuilder r1 = r1.append(r2)     // Catch: java.lang.Throwable -> L1b
            java.lang.String r2 = r5.getMessage()     // Catch: java.lang.Throwable -> L1b
            java.lang.StringBuilder r1 = r1.append(r2)     // Catch: java.lang.Throwable -> L1b
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L1b
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L1b
            r0.initCause(r5)     // Catch: java.lang.Throwable -> L1b
            throw r0     // Catch: java.lang.Throwable -> L1b
        L46:
            r5 = move-exception
            android.view.InflateException r0 = new android.view.InflateException     // Catch: java.lang.Throwable -> L1b
            java.lang.String r1 = r5.getMessage()     // Catch: java.lang.Throwable -> L1b
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L1b
            r0.initCause(r5)     // Catch: java.lang.Throwable -> L1b
            throw r0     // Catch: java.lang.Throwable -> L1b
        L54:
            r4.close()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionInflater.inflateTransitionManager(int, android.view.ViewGroup):androidx.transition.TransitionManager");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private androidx.transition.Transition createTransitionFromXml(org.xmlpull.v1.XmlPullParser r8, android.util.AttributeSet r9, androidx.transition.Transition r10) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionInflater.createTransitionFromXml(org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, androidx.transition.Transition):androidx.transition.Transition");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.lang.Object createCustom(android.util.AttributeSet r5, java.lang.Class<?> r6, java.lang.String r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.String r1 = "class"
            java.lang.String r0 = r5.getAttributeValue(r0, r1)
            if (r0 == 0) goto L66
            androidx.collection.ArrayMap<java.lang.String, java.lang.reflect.Constructor<?>> r7 = androidx.transition.TransitionInflater.CONSTRUCTORS     // Catch: java.lang.Exception -> L46
            monitor-enter(r7)     // Catch: java.lang.Exception -> L46
            java.lang.Object r1 = r7.get(r0)     // Catch: java.lang.Throwable -> L43
            java.lang.reflect.Constructor r1 = (java.lang.reflect.Constructor) r1     // Catch: java.lang.Throwable -> L43
            if (r1 != 0) goto L37
            android.content.Context r2 = r4.mContext     // Catch: java.lang.Throwable -> L43
            java.lang.ClassLoader r2 = r2.getClassLoader()     // Catch: java.lang.Throwable -> L43
            r3 = 0
            java.lang.Class r2 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r0, r3, r2)     // Catch: java.lang.Throwable -> L43
            java.lang.Class r2 = r2.asSubclass(r6)     // Catch: java.lang.Throwable -> L43
            if (r2 == 0) goto L37
            java.lang.Class<?>[] r1 = androidx.transition.TransitionInflater.CONSTRUCTOR_SIGNATURE     // Catch: java.lang.Throwable -> L43
            java.lang.reflect.Constructor r1 = r2.getConstructor(r1)     // Catch: java.lang.Throwable -> L43
            r2 = 1
            r1.setAccessible(r2)     // Catch: java.lang.Throwable -> L43
            r7.put(r0, r1)     // Catch: java.lang.Throwable -> L43
        L37:
            android.content.Context r2 = r4.mContext     // Catch: java.lang.Throwable -> L43
            java.lang.Object[] r5 = new java.lang.Object[]{r2, r5}     // Catch: java.lang.Throwable -> L43
            java.lang.Object r5 = r1.newInstance(r5)     // Catch: java.lang.Throwable -> L43
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L43
            return r5
        L43:
            r5 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L43
            throw r5     // Catch: java.lang.Exception -> L46
        L46:
            r5 = move-exception
            android.view.InflateException r7 = new android.view.InflateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Could not instantiate "
            r1.<init>(r2)
            java.lang.StringBuilder r6 = r1.append(r6)
            java.lang.String r1 = " class "
            java.lang.StringBuilder r6 = r6.append(r1)
            java.lang.StringBuilder r6 = r6.append(r0)
            java.lang.String r6 = r6.toString()
            r7.<init>(r6, r5)
            throw r7
        L66:
            android.view.InflateException r5 = new android.view.InflateException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r7 = " tag must have a 'class' attribute"
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionInflater.createCustom(android.util.AttributeSet, java.lang.Class, java.lang.String):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void getTargetIds(org.xmlpull.v1.XmlPullParser r8, android.util.AttributeSet r9, androidx.transition.Transition r10) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r8.getDepth()
        L9:
            int r1 = r8.next()
            r2 = 3
            if (r1 != r2) goto L16
            int r3 = r8.getDepth()
            if (r3 <= r0) goto Lb9
        L16:
            r3 = 1
            if (r1 == r3) goto Lb9
            r4 = 2
            if (r1 == r4) goto L1d
            goto L9
        L1d:
            java.lang.String r1 = r8.getName()
            java.lang.String r5 = "target"
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto La0
            android.content.Context r1 = r7.mContext
            int[] r5 = androidx.transition.Styleable.TRANSITION_TARGET
            android.content.res.TypedArray r1 = r1.obtainStyledAttributes(r9, r5)
            java.lang.String r5 = "targetId"
            r6 = 0
            int r5 = androidx.core.content.res.TypedArrayUtils.getNamedResourceId(r1, r8, r5, r3, r6)
            if (r5 == 0) goto L3e
            r10.addTarget(r5)
            goto L83
        L3e:
            java.lang.String r5 = "excludeId"
            int r4 = androidx.core.content.res.TypedArrayUtils.getNamedResourceId(r1, r8, r5, r4, r6)
            if (r4 == 0) goto L4a
            r10.excludeTarget(r4, r3)
            goto L83
        L4a:
            java.lang.String r4 = "targetName"
            r5 = 4
            java.lang.String r4 = androidx.core.content.res.TypedArrayUtils.getNamedString(r1, r8, r4, r5)
            if (r4 == 0) goto L57
            r10.addTarget(r4)
            goto L83
        L57:
            java.lang.String r4 = "excludeName"
            r5 = 5
            java.lang.String r4 = androidx.core.content.res.TypedArrayUtils.getNamedString(r1, r8, r4, r5)
            if (r4 == 0) goto L64
            r10.excludeTarget(r4, r3)
            goto L83
        L64:
            java.lang.String r4 = "excludeClass"
            java.lang.String r2 = androidx.core.content.res.TypedArrayUtils.getNamedString(r1, r8, r4, r2)
            if (r2 == 0) goto L74
            java.lang.Class r4 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r2)     // Catch: java.lang.ClassNotFoundException -> L87
            r10.excludeTarget(r4, r3)     // Catch: java.lang.ClassNotFoundException -> L87
            goto L83
        L74:
            java.lang.String r3 = "targetClass"
            java.lang.String r2 = androidx.core.content.res.TypedArrayUtils.getNamedString(r1, r8, r3, r6)     // Catch: java.lang.ClassNotFoundException -> L87
            if (r2 == 0) goto L83
            java.lang.Class r3 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r2)     // Catch: java.lang.ClassNotFoundException -> L87
            r10.addTarget(r3)     // Catch: java.lang.ClassNotFoundException -> L87
        L83:
            r1.recycle()
            goto L9
        L87:
            r8 = move-exception
            r1.recycle()
            java.lang.RuntimeException r9 = new java.lang.RuntimeException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "Could not create "
            r10.<init>(r0)
            java.lang.StringBuilder r10 = r10.append(r2)
            java.lang.String r10 = r10.toString()
            r9.<init>(r10, r8)
            throw r9
        La0:
            java.lang.RuntimeException r9 = new java.lang.RuntimeException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "Unknown scene name: "
            r10.<init>(r0)
            java.lang.String r8 = r8.getName()
            java.lang.StringBuilder r8 = r10.append(r8)
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
        Lb9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionInflater.getTargetIds(org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, androidx.transition.Transition):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private androidx.transition.TransitionManager createTransitionManagerFromXml(org.xmlpull.v1.XmlPullParser r5, android.util.AttributeSet r6, android.view.ViewGroup r7) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.getDepth()
            r1 = 0
        La:
            int r2 = r5.next()
            r3 = 3
            if (r2 != r3) goto L17
            int r3 = r5.getDepth()
            if (r3 <= r0) goto L57
        L17:
            r3 = 1
            if (r2 == r3) goto L57
            r3 = 2
            if (r2 == r3) goto L1e
            goto La
        L1e:
            java.lang.String r2 = r5.getName()
            java.lang.String r3 = "transitionManager"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L30
            androidx.transition.TransitionManager r1 = new androidx.transition.TransitionManager
            r1.<init>()
            goto La
        L30:
            java.lang.String r3 = "transition"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L3e
            if (r1 == 0) goto L3e
            r4.loadTransition(r6, r5, r7, r1)
            goto La
        L3e:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Unknown scene name: "
            r7.<init>(r0)
            java.lang.String r5 = r5.getName()
            java.lang.StringBuilder r5 = r7.append(r5)
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        L57:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionInflater.createTransitionManagerFromXml(org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.view.ViewGroup):androidx.transition.TransitionManager");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void loadTransition(android.util.AttributeSet r7, org.xmlpull.v1.XmlPullParser r8, android.view.ViewGroup r9, androidx.transition.TransitionManager r10) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r6.mContext
            int[] r1 = androidx.transition.Styleable.TRANSITION_MANAGER
            android.content.res.TypedArray r7 = r0.obtainStyledAttributes(r7, r1)
            java.lang.String r0 = "transition"
            r1 = 2
            r2 = -1
            int r0 = androidx.core.content.res.TypedArrayUtils.getNamedResourceId(r7, r8, r0, r1, r2)
            java.lang.String r1 = "fromScene"
            r3 = 0
            int r1 = androidx.core.content.res.TypedArrayUtils.getNamedResourceId(r7, r8, r1, r3, r2)
            r3 = 0
            if (r1 >= 0) goto L21
            r1 = r3
            goto L27
        L21:
            android.content.Context r4 = r6.mContext
            androidx.transition.Scene r1 = androidx.transition.Scene.getSceneForLayout(r9, r1, r4)
        L27:
            java.lang.String r4 = "toScene"
            r5 = 1
            int r8 = androidx.core.content.res.TypedArrayUtils.getNamedResourceId(r7, r8, r4, r5, r2)
            if (r8 >= 0) goto L31
            goto L37
        L31:
            android.content.Context r2 = r6.mContext
            androidx.transition.Scene r3 = androidx.transition.Scene.getSceneForLayout(r9, r8, r2)
        L37:
            if (r0 < 0) goto L60
            androidx.transition.Transition r8 = r6.inflateTransition(r0)
            if (r8 == 0) goto L60
            if (r3 == 0) goto L4b
            if (r1 != 0) goto L47
            r10.setTransition(r3, r8)
            goto L60
        L47:
            r10.setTransition(r1, r3, r8)
            goto L60
        L4b:
            java.lang.RuntimeException r7 = new java.lang.RuntimeException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "No toScene for transition ID "
            r8.<init>(r9)
            java.lang.StringBuilder r8 = r8.append(r0)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L60:
            r7.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionInflater.loadTransition(android.util.AttributeSet, org.xmlpull.v1.XmlPullParser, android.view.ViewGroup, androidx.transition.TransitionManager):void");
    }
}
