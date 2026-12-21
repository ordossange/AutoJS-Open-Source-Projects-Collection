package com.bumptech.glide.request.target;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;

/* JADX INFO: loaded from: classes.dex */
public class AppWidgetTarget extends SimpleTarget<Bitmap> {
    private final ComponentName componentName;
    private final Context context;
    private final RemoteViews remoteViews;
    private final int viewId;
    private final int[] widgetIds;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.bumptech.glide.request.target.Target
    public /* bridge */ /* synthetic */ void onResourceReady(java.lang.Object r2, com.bumptech.glide.request.transition.Transition r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            r1.onResourceReady(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.AppWidgetTarget.onResourceReady(java.lang.Object, com.bumptech.glide.request.transition.Transition):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AppWidgetTarget(android.content.Context r2, int r3, int r4, int r5, android.widget.RemoteViews r6, int... r7) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r3, r4)
            int r3 = r7.length
            if (r3 == 0) goto L2f
            java.lang.String r3 = "Context can not be null!"
            java.lang.Object r2 = com.bumptech.glide.util.Preconditions.checkNotNull(r2, r3)
            android.content.Context r2 = (android.content.Context) r2
            r1.context = r2
            java.lang.String r2 = "RemoteViews object can not be null!"
            java.lang.Object r2 = com.bumptech.glide.util.Preconditions.checkNotNull(r6, r2)
            android.widget.RemoteViews r2 = (android.widget.RemoteViews) r2
            r1.remoteViews = r2
            java.lang.String r2 = "WidgetIds can not be null!"
            java.lang.Object r2 = com.bumptech.glide.util.Preconditions.checkNotNull(r7, r2)
            int[] r2 = (int[]) r2
            r1.widgetIds = r2
            r1.viewId = r5
            r2 = 0
            r1.componentName = r2
            return
        L2f:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "WidgetIds must have length > 0"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.AppWidgetTarget.<init>(android.content.Context, int, int, int, android.widget.RemoteViews, int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AppWidgetTarget(android.content.Context r8, int r9, android.widget.RemoteViews r10, int... r11) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r7
            r1 = r8
            r4 = r9
            r5 = r10
            r6 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.AppWidgetTarget.<init>(android.content.Context, int, android.widget.RemoteViews, int[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AppWidgetTarget(android.content.Context r2, int r3, int r4, int r5, android.widget.RemoteViews r6, android.content.ComponentName r7) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r3, r4)
            java.lang.String r3 = "Context can not be null!"
            java.lang.Object r2 = com.bumptech.glide.util.Preconditions.checkNotNull(r2, r3)
            android.content.Context r2 = (android.content.Context) r2
            r1.context = r2
            java.lang.String r2 = "RemoteViews object can not be null!"
            java.lang.Object r2 = com.bumptech.glide.util.Preconditions.checkNotNull(r6, r2)
            android.widget.RemoteViews r2 = (android.widget.RemoteViews) r2
            r1.remoteViews = r2
            java.lang.String r2 = "ComponentName can not be null!"
            java.lang.Object r2 = com.bumptech.glide.util.Preconditions.checkNotNull(r7, r2)
            android.content.ComponentName r2 = (android.content.ComponentName) r2
            r1.componentName = r2
            r1.viewId = r5
            r2 = 0
            r1.widgetIds = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.AppWidgetTarget.<init>(android.content.Context, int, int, int, android.widget.RemoteViews, android.content.ComponentName):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AppWidgetTarget(android.content.Context r8, int r9, android.widget.RemoteViews r10, android.content.ComponentName r11) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r7
            r1 = r8
            r4 = r9
            r5 = r10
            r6 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.AppWidgetTarget.<init>(android.content.Context, int, android.widget.RemoteViews, android.content.ComponentName):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void update() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r3.context
            android.appwidget.AppWidgetManager r0 = android.appwidget.AppWidgetManager.getInstance(r0)
            android.content.ComponentName r1 = r3.componentName
            if (r1 == 0) goto L15
            android.widget.RemoteViews r2 = r3.remoteViews
            r0.updateAppWidget(r1, r2)
            goto L1c
        L15:
            int[] r1 = r3.widgetIds
            android.widget.RemoteViews r2 = r3.remoteViews
            r0.updateAppWidget(r1, r2)
        L1c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.AppWidgetTarget.update():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void onResourceReady(android.graphics.Bitmap r2, com.bumptech.glide.request.transition.Transition<? super android.graphics.Bitmap> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.RemoteViews r3 = r1.remoteViews
            int r0 = r1.viewId
            r3.setImageViewBitmap(r0, r2)
            r1.update()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.target.AppWidgetTarget.onResourceReady(android.graphics.Bitmap, com.bumptech.glide.request.transition.Transition):void");
    }
}
