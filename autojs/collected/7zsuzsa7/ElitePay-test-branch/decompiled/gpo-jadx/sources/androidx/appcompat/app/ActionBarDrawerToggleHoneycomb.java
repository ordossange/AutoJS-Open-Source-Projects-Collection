package androidx.appcompat.app;

import android.widget.ImageView;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
class ActionBarDrawerToggleHoneycomb {
    private static final String TAG = "ActionBarDrawerToggleHC";
    private static final int[] THEME_ATTRS;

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
            r0 = 16843531(0x101030b, float:2.369574E-38)
            int[] r0 = new int[]{r0}
            androidx.appcompat.app.ActionBarDrawerToggleHoneycomb.THEME_ATTRS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.ActionBarDrawerToggleHoneycomb.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.appcompat.app.ActionBarDrawerToggleHoneycomb.SetIndicatorInfo setActionBarUpIndicator(android.app.Activity r3, android.graphics.drawable.Drawable r4, int r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.appcompat.app.ActionBarDrawerToggleHoneycomb$SetIndicatorInfo r0 = new androidx.appcompat.app.ActionBarDrawerToggleHoneycomb$SetIndicatorInfo
            r0.<init>(r3)
            java.lang.reflect.Method r1 = r0.setHomeAsUpIndicator
            java.lang.String r2 = "ActionBarDrawerToggleHC"
            if (r1 == 0) goto L32
            android.app.ActionBar r3 = r3.getActionBar()     // Catch: java.lang.Exception -> L2b
            java.lang.reflect.Method r1 = r0.setHomeAsUpIndicator     // Catch: java.lang.Exception -> L2b
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: java.lang.Exception -> L2b
            r1.invoke(r3, r4)     // Catch: java.lang.Exception -> L2b
            java.lang.reflect.Method r4 = r0.setHomeActionContentDescription     // Catch: java.lang.Exception -> L2b
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Exception -> L2b
            java.lang.Object[] r5 = new java.lang.Object[]{r5}     // Catch: java.lang.Exception -> L2b
            r4.invoke(r3, r5)     // Catch: java.lang.Exception -> L2b
            goto L41
        L2b:
            r3 = move-exception
            java.lang.String r4 = "Couldn't set home-as-up indicator via JB-MR2 API"
            android.util.Log.w(r2, r4, r3)
            goto L41
        L32:
            android.widget.ImageView r3 = r0.upIndicatorView
            if (r3 == 0) goto L3c
            android.widget.ImageView r3 = r0.upIndicatorView
            r3.setImageDrawable(r4)
            goto L41
        L3c:
            java.lang.String r3 = "Couldn't set home-as-up indicator"
            android.util.Log.w(r2, r3)
        L41:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.ActionBarDrawerToggleHoneycomb.setActionBarUpIndicator(android.app.Activity, android.graphics.drawable.Drawable, int):androidx.appcompat.app.ActionBarDrawerToggleHoneycomb$SetIndicatorInfo");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static androidx.appcompat.app.ActionBarDrawerToggleHoneycomb.SetIndicatorInfo setActionBarDescription(androidx.appcompat.app.ActionBarDrawerToggleHoneycomb.SetIndicatorInfo r1, android.app.Activity r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 != 0) goto Lc
            androidx.appcompat.app.ActionBarDrawerToggleHoneycomb$SetIndicatorInfo r1 = new androidx.appcompat.app.ActionBarDrawerToggleHoneycomb$SetIndicatorInfo
            r1.<init>(r2)
        Lc:
            java.lang.reflect.Method r0 = r1.setHomeAsUpIndicator
            if (r0 == 0) goto L2a
            android.app.ActionBar r2 = r2.getActionBar()     // Catch: java.lang.Exception -> L22
            java.lang.reflect.Method r0 = r1.setHomeActionContentDescription     // Catch: java.lang.Exception -> L22
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Exception -> L22
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: java.lang.Exception -> L22
            r0.invoke(r2, r3)     // Catch: java.lang.Exception -> L22
            goto L2a
        L22:
            r2 = move-exception
            java.lang.String r3 = "ActionBarDrawerToggleHC"
            java.lang.String r0 = "Couldn't set content description via JB-MR2 API"
            android.util.Log.w(r3, r0, r2)
        L2a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.ActionBarDrawerToggleHoneycomb.setActionBarDescription(androidx.appcompat.app.ActionBarDrawerToggleHoneycomb$SetIndicatorInfo, android.app.Activity, int):androidx.appcompat.app.ActionBarDrawerToggleHoneycomb$SetIndicatorInfo");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static android.graphics.drawable.Drawable getThemeUpIndicator(android.app.Activity r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = androidx.appcompat.app.ActionBarDrawerToggleHoneycomb.THEME_ATTRS
            android.content.res.TypedArray r1 = r1.obtainStyledAttributes(r0)
            r0 = 0
            android.graphics.drawable.Drawable r0 = r1.getDrawable(r0)
            r1.recycle()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.ActionBarDrawerToggleHoneycomb.getThemeUpIndicator(android.app.Activity):android.graphics.drawable.Drawable");
    }

    static class SetIndicatorInfo {
        public Method setHomeActionContentDescription;
        public Method setHomeAsUpIndicator;
        public ImageView upIndicatorView;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        SetIndicatorInfo(android.app.Activity r7) {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r6.<init>()
                r0 = 0
                r1 = 1
                java.lang.Class<android.app.ActionBar> r2 = android.app.ActionBar.class
                java.lang.String r3 = "setHomeAsUpIndicator"
                java.lang.Class[] r4 = new java.lang.Class[r1]     // Catch: java.lang.NoSuchMethodException -> L2b
                java.lang.Class<android.graphics.drawable.Drawable> r5 = android.graphics.drawable.Drawable.class
                r4[r0] = r5     // Catch: java.lang.NoSuchMethodException -> L2b
                java.lang.reflect.Method r2 = ucu082.y1W6L6.hAAsG3.f6ISi2(r2, r3, r4)     // Catch: java.lang.NoSuchMethodException -> L2b
                r6.setHomeAsUpIndicator = r2     // Catch: java.lang.NoSuchMethodException -> L2b
                java.lang.Class<android.app.ActionBar> r2 = android.app.ActionBar.class
                java.lang.String r3 = "setHomeActionContentDescription"
                java.lang.Class[] r4 = new java.lang.Class[r1]     // Catch: java.lang.NoSuchMethodException -> L2b
                java.lang.Class r5 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> L2b
                r4[r0] = r5     // Catch: java.lang.NoSuchMethodException -> L2b
                java.lang.reflect.Method r2 = ucu082.y1W6L6.hAAsG3.f6ISi2(r2, r3, r4)     // Catch: java.lang.NoSuchMethodException -> L2b
                r6.setHomeActionContentDescription = r2     // Catch: java.lang.NoSuchMethodException -> L2b
                return
            L2b:
                r2 = 16908332(0x102002c, float:2.3877352E-38)
                android.view.View r7 = r7.findViewById(r2)
                if (r7 != 0) goto L35
                return
            L35:
                android.view.ViewParent r7 = r7.getParent()
                android.view.ViewGroup r7 = (android.view.ViewGroup) r7
                int r3 = r7.getChildCount()
                r4 = 2
                if (r3 == r4) goto L43
                return
            L43:
                android.view.View r0 = r7.getChildAt(r0)
                android.view.View r7 = r7.getChildAt(r1)
                int r1 = r0.getId()
                if (r1 != r2) goto L52
                r0 = r7
            L52:
                boolean r7 = r0 instanceof android.widget.ImageView
                if (r7 == 0) goto L5b
                android.widget.ImageView r0 = (android.widget.ImageView) r0
                r6.upIndicatorView = r0
            L5b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.ActionBarDrawerToggleHoneycomb.SetIndicatorInfo.<init>(android.app.Activity):void");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private ActionBarDrawerToggleHoneycomb() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.ActionBarDrawerToggleHoneycomb.<init>():void");
    }
}
