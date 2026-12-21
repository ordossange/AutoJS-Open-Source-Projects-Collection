package vUK9P3.tDV4l9.w8di73.u1vC89.nioWw9;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0000H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroid/hardware/camera2/CameraCharacteristics;", "", "LvUK9P3/tDV4l9/dYbz07/tK9bD1;", "yZYKQ7", "(Landroid/hardware/camera2/CameraCharacteristics;)[LvUK9P3/tDV4l9/dYbz07/tK9bD1;", "LvUK9P3/tDV4l9/dYbz07/ukEOb0;", "zQ8qI9", "(Landroid/hardware/camera2/CameraCharacteristics;)[LvUK9P3/tDV4l9/dYbz07/ukEOb0;", "getPreviewSizes", "", "getSensorOrientation", "(Landroid/hardware/camera2/CameraCharacteristics;)I", "camerakit_release"}, k = 2, mv = {1, 4, 0}, xi = 0)
public final class mU1Nx6 {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final vUK9P3.tDV4l9.dYbz07.ukEOb0[] getPreviewSizes(android.hardware.camera2.CameraCharacteristics r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nYm"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r7, r0)
            android.hardware.camera2.CameraCharacteristics$Key r0 = android.hardware.camera2.CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP
            java.lang.Object r7 = r7.get(r0)
            android.hardware.camera2.params.StreamConfigurationMap r7 = (android.hardware.camera2.params.StreamConfigurationMap) r7
            r0 = 0
            if (r7 == 0) goto L69
            java.lang.Class<android.view.SurfaceHolder> r1 = android.view.SurfaceHolder.class
            android.util.Size[] r7 = r7.getOutputSizes(r1)
            if (r7 == 0) goto L66
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r7.length
            r1.<init>(r2)
            java.util.Collection r1 = (java.util.Collection) r1
            int r2 = r7.length
            r3 = r0
        L2b:
            if (r3 >= r2) goto L4b
            r4 = r7[r3]
            vUK9P3.tDV4l9.dYbz07.ukEOb0 r5 = new vUK9P3.tDV4l9.dYbz07.ukEOb0
            java.lang.String r6 = "nYI"
            java.lang.String r6 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r6)
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r4, r6)
            int r6 = r4.getWidth()
            int r4 = r4.getHeight()
            r5.<init>(r6, r4)
            r1.add(r5)
            int r3 = r3 + 1
            goto L2b
        L4b:
            java.util.List r1 = (java.util.List) r1
            java.util.Collection r1 = (java.util.Collection) r1
            vUK9P3.tDV4l9.dYbz07.ukEOb0[] r7 = new vUK9P3.tDV4l9.dYbz07.ukEOb0[r0]
            java.lang.Object[] r7 = r1.toArray(r7)
            if (r7 == 0) goto L5a
            vUK9P3.tDV4l9.dYbz07.ukEOb0[] r7 = (vUK9P3.tDV4l9.dYbz07.ukEOb0[]) r7
            return r7
        L5a:
            kotlin.TypeCastException r7 = new kotlin.TypeCastException
            java.lang.String r0 = "nY0"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r7.<init>(r0)
            throw r7
        L66:
            vUK9P3.tDV4l9.dYbz07.ukEOb0[] r7 = new vUK9P3.tDV4l9.dYbz07.ukEOb0[r0]
            return r7
        L69:
            vUK9P3.tDV4l9.dYbz07.ukEOb0[] r7 = new vUK9P3.tDV4l9.dYbz07.ukEOb0[r0]
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.nioWw9.mU1Nx6.getPreviewSizes(android.hardware.camera2.CameraCharacteristics):vUK9P3.tDV4l9.dYbz07.ukEOb0[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final int getSensorOrientation(android.hardware.camera2.CameraCharacteristics r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nYL"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r1, r0)
            android.hardware.camera2.CameraCharacteristics$Key r0 = android.hardware.camera2.CameraCharacteristics.SENSOR_ORIENTATION
            java.lang.Object r1 = r1.get(r0)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L1d
            int r1 = r1.intValue()
            goto L1e
        L1d:
            r1 = 0
        L1e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.nioWw9.mU1Nx6.getSensorOrientation(android.hardware.camera2.CameraCharacteristics):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final vUK9P3.tDV4l9.dYbz07.tK9bD1[] yZYKQ7(android.hardware.camera2.CameraCharacteristics r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nYn"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0)
            android.hardware.camera2.CameraCharacteristics$Key r0 = android.hardware.camera2.CameraCharacteristics.FLASH_INFO_AVAILABLE
            java.lang.Object r2 = r2.get(r0)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            java.lang.String r0 = "nYD"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r0)
            boolean r2 = r2.booleanValue()
            r0 = 0
            if (r2 == 0) goto L3d
            r2 = 4
            vUK9P3.tDV4l9.dYbz07.tK9bD1[] r2 = new vUK9P3.tDV4l9.dYbz07.tK9bD1[r2]
            vUK9P3.tDV4l9.dYbz07.tK9bD1 r1 = vUK9P3.tDV4l9.dYbz07.tK9bD1.OFF
            r2[r0] = r1
            r0 = 1
            vUK9P3.tDV4l9.dYbz07.tK9bD1 r1 = vUK9P3.tDV4l9.dYbz07.tK9bD1.ON
            r2[r0] = r1
            r0 = 2
            vUK9P3.tDV4l9.dYbz07.tK9bD1 r1 = vUK9P3.tDV4l9.dYbz07.tK9bD1.AUTO
            r2[r0] = r1
            r0 = 3
            vUK9P3.tDV4l9.dYbz07.tK9bD1 r1 = vUK9P3.tDV4l9.dYbz07.tK9bD1.TORCH
            r2[r0] = r1
            return r2
        L3d:
            vUK9P3.tDV4l9.dYbz07.tK9bD1[] r2 = new vUK9P3.tDV4l9.dYbz07.tK9bD1[r0]
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.nioWw9.mU1Nx6.yZYKQ7(android.hardware.camera2.CameraCharacteristics):vUK9P3.tDV4l9.dYbz07.tK9bD1[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final vUK9P3.tDV4l9.dYbz07.ukEOb0[] zQ8qI9(android.hardware.camera2.CameraCharacteristics r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nY7"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r7, r0)
            android.hardware.camera2.CameraCharacteristics$Key r0 = android.hardware.camera2.CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP
            java.lang.Object r7 = r7.get(r0)
            android.hardware.camera2.params.StreamConfigurationMap r7 = (android.hardware.camera2.params.StreamConfigurationMap) r7
            r0 = 0
            if (r7 == 0) goto L69
            r1 = 256(0x100, float:3.59E-43)
            android.util.Size[] r7 = r7.getOutputSizes(r1)
            if (r7 == 0) goto L66
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r7.length
            r1.<init>(r2)
            java.util.Collection r1 = (java.util.Collection) r1
            int r2 = r7.length
            r3 = r0
        L2b:
            if (r3 >= r2) goto L4b
            r4 = r7[r3]
            vUK9P3.tDV4l9.dYbz07.ukEOb0 r5 = new vUK9P3.tDV4l9.dYbz07.ukEOb0
            java.lang.String r6 = "nY8"
            java.lang.String r6 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r6)
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r4, r6)
            int r6 = r4.getWidth()
            int r4 = r4.getHeight()
            r5.<init>(r6, r4)
            r1.add(r5)
            int r3 = r3 + 1
            goto L2b
        L4b:
            java.util.List r1 = (java.util.List) r1
            java.util.Collection r1 = (java.util.Collection) r1
            vUK9P3.tDV4l9.dYbz07.ukEOb0[] r7 = new vUK9P3.tDV4l9.dYbz07.ukEOb0[r0]
            java.lang.Object[] r7 = r1.toArray(r7)
            if (r7 == 0) goto L5a
            vUK9P3.tDV4l9.dYbz07.ukEOb0[] r7 = (vUK9P3.tDV4l9.dYbz07.ukEOb0[]) r7
            return r7
        L5a:
            kotlin.TypeCastException r7 = new kotlin.TypeCastException
            java.lang.String r0 = "nYe"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r7.<init>(r0)
            throw r7
        L66:
            vUK9P3.tDV4l9.dYbz07.ukEOb0[] r7 = new vUK9P3.tDV4l9.dYbz07.ukEOb0[r0]
            return r7
        L69:
            vUK9P3.tDV4l9.dYbz07.ukEOb0[] r7 = new vUK9P3.tDV4l9.dYbz07.ukEOb0[r0]
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.nioWw9.mU1Nx6.zQ8qI9(android.hardware.camera2.CameraCharacteristics):vUK9P3.tDV4l9.dYbz07.ukEOb0[]");
    }
}
