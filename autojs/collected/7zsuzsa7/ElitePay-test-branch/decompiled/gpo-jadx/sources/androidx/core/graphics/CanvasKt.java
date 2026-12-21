package androidx.core.graphics;

import kotlin.Metadata;

/* JADX INFO: compiled from: Canvas.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u001a5\u0010\u0007\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0086\b¢\u0006\u0004\b\u0007\u0010\b\u001a5\u0010\u0007\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0086\b¢\u0006\u0004\b\u0007\u0010\u000b\u001a5\u0010\u0007\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\n\u001a\u00020\f2\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0086\b¢\u0006\u0004\b\u0007\u0010\r\u001aM\u0010\u0007\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0086\b¢\u0006\u0004\b\u0007\u0010\u0013\u001aM\u0010\u0007\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00142\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0086\b¢\u0006\u0004\b\u0007\u0010\u0015\u001a7\u0010\u0018\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0086\b¢\u0006\u0004\b\u0018\u0010\u0019\u001aK\u0010\u001d\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u000e2\b\b\u0002\u0010\u001b\u001a\u00020\u000e2\b\b\u0002\u0010\u001c\u001a\u00020\u000e2\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0086\b¢\u0006\u0004\b\u001d\u0010\u001e\u001a-\u0010\u001f\u001a\u00020\u0004*\u00020\u00002\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0086\b¢\u0006\u0004\b\u001f\u0010 \u001aU\u0010#\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u000e2\b\b\u0002\u0010\"\u001a\u00020\u000e2\b\b\u0002\u0010\u001b\u001a\u00020\u000e2\b\b\u0002\u0010\u001c\u001a\u00020\u000e2\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0086\b¢\u0006\u0004\b#\u0010\u0013\u001aA\u0010$\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u000e2\b\b\u0002\u0010\"\u001a\u00020\u000e2\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0086\b¢\u0006\u0004\b$\u0010%\u001aA\u0010&\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u000e2\b\b\u0002\u0010\"\u001a\u00020\u000e2\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0086\b¢\u0006\u0004\b&\u0010%¨\u0006'"}, d2 = {"Landroid/graphics/Canvas;", "Landroid/graphics/Path;", "clipPath", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "block", "withClip", "(Landroid/graphics/Canvas;Landroid/graphics/Path;Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Rect;", "clipRect", "(Landroid/graphics/Canvas;Landroid/graphics/Rect;Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/RectF;", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;Lkotlin/jvm/functions/Function1;)V", "", "left", "top", "right", "bottom", "(Landroid/graphics/Canvas;FFFFLkotlin/jvm/functions/Function1;)V", "", "(Landroid/graphics/Canvas;IIIILkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Matrix;", "matrix", "withMatrix", "(Landroid/graphics/Canvas;Landroid/graphics/Matrix;Lkotlin/jvm/functions/Function1;)V", "degrees", "pivotX", "pivotY", "withRotation", "(Landroid/graphics/Canvas;FFFLkotlin/jvm/functions/Function1;)V", "withSave", "(Landroid/graphics/Canvas;Lkotlin/jvm/functions/Function1;)V", "x", "y", "withScale", "withSkew", "(Landroid/graphics/Canvas;FFLkotlin/jvm/functions/Function1;)V", "withTranslation", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CanvasKt {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final void withSave(android.graphics.Canvas r2, kotlin.jvm.functions.Function1<? super android.graphics.Canvas, kotlin.Unit> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.save()
            r1 = 1
            r3.invoke(r2)     // Catch: java.lang.Throwable -> L17
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            r2.restoreToCount(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            return
        L17:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            r2.restoreToCount(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.CanvasKt.withSave(android.graphics.Canvas, kotlin.jvm.functions.Function1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final void withTranslation(android.graphics.Canvas r1, float r2, float r3, kotlin.jvm.functions.Function1<? super android.graphics.Canvas, kotlin.Unit> r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.save()
            r1.translate(r2, r3)
            r2 = 1
            r4.invoke(r1)     // Catch: java.lang.Throwable -> L1a
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            return
        L1a:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.CanvasKt.withTranslation(android.graphics.Canvas, float, float, kotlin.jvm.functions.Function1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static /* synthetic */ void withTranslation$default(android.graphics.Canvas r1, float r2, float r3, kotlin.jvm.functions.Function1 r4, int r5, java.lang.Object r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto Lb
            r2 = r0
        Lb:
            r5 = r5 & 2
            if (r5 == 0) goto L10
            r3 = r0
        L10:
            int r5 = r1.save()
            r1.translate(r2, r3)
            r2 = 1
            r4.invoke(r1)     // Catch: java.lang.Throwable -> L25
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r5)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            return
        L25:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r5)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.CanvasKt.withTranslation$default(android.graphics.Canvas, float, float, kotlin.jvm.functions.Function1, int, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final void withRotation(android.graphics.Canvas r1, float r2, float r3, float r4, kotlin.jvm.functions.Function1<? super android.graphics.Canvas, kotlin.Unit> r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.save()
            r1.rotate(r2, r3, r4)
            r2 = 1
            r5.invoke(r1)     // Catch: java.lang.Throwable -> L1a
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            return
        L1a:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.CanvasKt.withRotation(android.graphics.Canvas, float, float, float, kotlin.jvm.functions.Function1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static /* synthetic */ void withRotation$default(android.graphics.Canvas r1, float r2, float r3, float r4, kotlin.jvm.functions.Function1 r5, int r6, java.lang.Object r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto Lb
            r2 = r0
        Lb:
            r7 = r6 & 2
            if (r7 == 0) goto L10
            r3 = r0
        L10:
            r6 = r6 & 4
            if (r6 == 0) goto L15
            r4 = r0
        L15:
            int r6 = r1.save()
            r1.rotate(r2, r3, r4)
            r2 = 1
            r5.invoke(r1)     // Catch: java.lang.Throwable -> L2a
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r6)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            return
        L2a:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r6)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.CanvasKt.withRotation$default(android.graphics.Canvas, float, float, float, kotlin.jvm.functions.Function1, int, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final void withScale(android.graphics.Canvas r1, float r2, float r3, float r4, float r5, kotlin.jvm.functions.Function1<? super android.graphics.Canvas, kotlin.Unit> r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.save()
            r1.scale(r2, r3, r4, r5)
            r2 = 1
            r6.invoke(r1)     // Catch: java.lang.Throwable -> L1a
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            return
        L1a:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.CanvasKt.withScale(android.graphics.Canvas, float, float, float, float, kotlin.jvm.functions.Function1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static /* synthetic */ void withScale$default(android.graphics.Canvas r1, float r2, float r3, float r4, float r5, kotlin.jvm.functions.Function1 r6, int r7, java.lang.Object r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r8 = r7 & 1
            r0 = 1065353216(0x3f800000, float:1.0)
            if (r8 == 0) goto Lc
            r2 = r0
        Lc:
            r8 = r7 & 2
            if (r8 == 0) goto L11
            r3 = r0
        L11:
            r8 = r7 & 4
            r0 = 0
            if (r8 == 0) goto L17
            r4 = r0
        L17:
            r7 = r7 & 8
            if (r7 == 0) goto L1c
            r5 = r0
        L1c:
            int r7 = r1.save()
            r1.scale(r2, r3, r4, r5)
            r2 = 1
            r6.invoke(r1)     // Catch: java.lang.Throwable -> L31
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r7)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            return
        L31:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r7)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.CanvasKt.withScale$default(android.graphics.Canvas, float, float, float, float, kotlin.jvm.functions.Function1, int, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final void withSkew(android.graphics.Canvas r1, float r2, float r3, kotlin.jvm.functions.Function1<? super android.graphics.Canvas, kotlin.Unit> r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.save()
            r1.skew(r2, r3)
            r2 = 1
            r4.invoke(r1)     // Catch: java.lang.Throwable -> L1a
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            return
        L1a:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.CanvasKt.withSkew(android.graphics.Canvas, float, float, kotlin.jvm.functions.Function1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static /* synthetic */ void withSkew$default(android.graphics.Canvas r1, float r2, float r3, kotlin.jvm.functions.Function1 r4, int r5, java.lang.Object r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto Lb
            r2 = r0
        Lb:
            r5 = r5 & 2
            if (r5 == 0) goto L10
            r3 = r0
        L10:
            int r5 = r1.save()
            r1.skew(r2, r3)
            r2 = 1
            r4.invoke(r1)     // Catch: java.lang.Throwable -> L25
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r5)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            return
        L25:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r5)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.CanvasKt.withSkew$default(android.graphics.Canvas, float, float, kotlin.jvm.functions.Function1, int, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static /* synthetic */ void withMatrix$default(android.graphics.Canvas r1, android.graphics.Matrix r2, kotlin.jvm.functions.Function1 r3, int r4, java.lang.Object r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5 = 1
            r4 = r4 & r5
            if (r4 == 0) goto Le
            android.graphics.Matrix r2 = new android.graphics.Matrix
            r2.<init>()
        Le:
            int r4 = r1.save()
            r1.concat(r2)
            r3.invoke(r1)     // Catch: java.lang.Throwable -> L22
            kotlin.jvm.internal.InlineMarker.finallyStart(r5)
            r1.restoreToCount(r4)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r5)
            return
        L22:
            r2 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r5)
            r1.restoreToCount(r4)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r5)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.CanvasKt.withMatrix$default(android.graphics.Canvas, android.graphics.Matrix, kotlin.jvm.functions.Function1, int, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final void withMatrix(android.graphics.Canvas r1, android.graphics.Matrix r2, kotlin.jvm.functions.Function1<? super android.graphics.Canvas, kotlin.Unit> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.save()
            r1.concat(r2)
            r2 = 1
            r3.invoke(r1)     // Catch: java.lang.Throwable -> L1a
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            return
        L1a:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.CanvasKt.withMatrix(android.graphics.Canvas, android.graphics.Matrix, kotlin.jvm.functions.Function1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final void withClip(android.graphics.Canvas r1, android.graphics.Rect r2, kotlin.jvm.functions.Function1<? super android.graphics.Canvas, kotlin.Unit> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.save()
            r1.clipRect(r2)
            r2 = 1
            r3.invoke(r1)     // Catch: java.lang.Throwable -> L1a
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            return
        L1a:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.CanvasKt.withClip(android.graphics.Canvas, android.graphics.Rect, kotlin.jvm.functions.Function1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final void withClip(android.graphics.Canvas r1, android.graphics.RectF r2, kotlin.jvm.functions.Function1<? super android.graphics.Canvas, kotlin.Unit> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.save()
            r1.clipRect(r2)
            r2 = 1
            r3.invoke(r1)     // Catch: java.lang.Throwable -> L1a
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            return
        L1a:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.CanvasKt.withClip(android.graphics.Canvas, android.graphics.RectF, kotlin.jvm.functions.Function1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final void withClip(android.graphics.Canvas r1, int r2, int r3, int r4, int r5, kotlin.jvm.functions.Function1<? super android.graphics.Canvas, kotlin.Unit> r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.save()
            r1.clipRect(r2, r3, r4, r5)
            r2 = 1
            r6.invoke(r1)     // Catch: java.lang.Throwable -> L1a
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            return
        L1a:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.CanvasKt.withClip(android.graphics.Canvas, int, int, int, int, kotlin.jvm.functions.Function1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final void withClip(android.graphics.Canvas r1, float r2, float r3, float r4, float r5, kotlin.jvm.functions.Function1<? super android.graphics.Canvas, kotlin.Unit> r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.save()
            r1.clipRect(r2, r3, r4, r5)
            r2 = 1
            r6.invoke(r1)     // Catch: java.lang.Throwable -> L1a
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            return
        L1a:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.CanvasKt.withClip(android.graphics.Canvas, float, float, float, float, kotlin.jvm.functions.Function1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final void withClip(android.graphics.Canvas r1, android.graphics.Path r2, kotlin.jvm.functions.Function1<? super android.graphics.Canvas, kotlin.Unit> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.save()
            r1.clipPath(r2)
            r2 = 1
            r3.invoke(r1)     // Catch: java.lang.Throwable -> L1a
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            return
        L1a:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r1.restoreToCount(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.CanvasKt.withClip(android.graphics.Canvas, android.graphics.Path, kotlin.jvm.functions.Function1):void");
    }
}
