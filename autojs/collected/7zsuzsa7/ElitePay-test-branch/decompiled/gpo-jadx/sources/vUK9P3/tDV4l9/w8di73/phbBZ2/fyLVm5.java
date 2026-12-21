package vUK9P3.tDV4l9.w8di73.phbBZ2;

import android.hardware.Camera;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;
import vUK9P3.tDV4l9.dYbz07.tK9bD1;
import vUK9P3.tDV4l9.dYbz07.thAGC1;
import vUK9P3.tDV4l9.dYbz07.ukEOb0;
import vUK9P3.tDV4l9.w8di73.eDbGV9;
import vUK9P3.tDV4l9.w8di73.fjBtI0;
import vUK9P3.tDV4l9.w8di73.lxpgy5;
import vUK9P3.tDV4l9.w8di73.rCbuf4;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u00019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\r\u001a\u00020\u000b2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b\u0011\u0010\u0010J\u0018\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b\u0018\u0010\u0010J\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u0010J\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b*\u0010%J\u0017\u0010-\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u000bH\u0016¢\u0006\u0004\b/\u0010\u0010R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u00103R\u001a\u00105\u001a\u0002048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108¨\u0006:"}, d2 = {"LvUK9P3/tDV4l9/w8di73/phbBZ2/fyLVm5;", "LvUK9P3/tDV4l9/w8di73/rCbuf4;", "LvUK9P3/tDV4l9/w8di73/lxpgy5;", "eventsDelegate", "<init>", "(LvUK9P3/tDV4l9/w8di73/lxpgy5;)V", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", AppMeasurementSdk.ConditionalUserProperty.NAME, "jpeg", "", "callback", "capturePhoto", "(Lkotlin/jvm/functions/Function1;)V", "onCameraClosed", "()V", "onCameraError", "LvUK9P3/tDV4l9/w8di73/fjBtI0;", "cameraAttributes", "onCameraOpened", "(LvUK9P3/tDV4l9/w8di73/fjBtI0;)V", "onPreviewError", "onPreviewStarted", "onPreviewStopped", "LvUK9P3/tDV4l9/dYbz07/thAGC1;", "facing", AbstractCircuitBreaker.PROPERTY_NAME, "(LvUK9P3/tDV4l9/dYbz07/thAGC1;)V", "release", "LvUK9P3/tDV4l9/dYbz07/tK9bD1;", "flash", "setFlash", "(LvUK9P3/tDV4l9/dYbz07/tK9bD1;)V", "LvUK9P3/tDV4l9/dYbz07/ukEOb0;", "size", "setPhotoSize", "(LvUK9P3/tDV4l9/dYbz07/ukEOb0;)V", "", "degrees", "setPreviewOrientation", "(I)V", "setPreviewSize", "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "startPreview", "(Landroid/graphics/SurfaceTexture;)V", "stopPreview", "Landroid/hardware/Camera;", "camera", "Landroid/hardware/Camera;", "LvUK9P3/tDV4l9/w8di73/fjBtI0;", "LvUK9P3/tDV4l9/w8di73/eDbGV9;", "cameraHandler", "LvUK9P3/tDV4l9/w8di73/eDbGV9;", "getCameraHandler", "()LvUK9P3/tDV4l9/w8di73/eDbGV9;", "eRePQ2", "camerakit_release"}, k = 1, mv = {1, 4, 0}, xi = 0)
public final class fyLVm5 implements rCbuf4, lxpgy5 {
    private final /* synthetic */ lxpgy5 $$delegate_0;
    private Camera camera;
    private fjBtI0 cameraAttributes;
    private final eDbGV9 cameraHandler;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u001a\u0010\u001d\u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"LvUK9P3/tDV4l9/w8di73/phbBZ2/fyLVm5$eRePQ2;", "LvUK9P3/tDV4l9/w8di73/fjBtI0;", "Landroid/hardware/Camera$CameraInfo;", "cameraInfo", "Landroid/hardware/Camera$Parameters;", "Landroid/hardware/Camera;", "cameraParameters", "LvUK9P3/tDV4l9/dYbz07/thAGC1;", "cameraFacing", "<init>", "(Landroid/hardware/Camera$CameraInfo;Landroid/hardware/Camera$Parameters;LvUK9P3/tDV4l9/dYbz07/thAGC1;)V", "facing", "LvUK9P3/tDV4l9/dYbz07/thAGC1;", "getFacing", "()LvUK9P3/tDV4l9/dYbz07/thAGC1;", "", "LvUK9P3/tDV4l9/dYbz07/tK9bD1;", "flashes", "[LvUK9P3/tDV4l9/dYbz07/tK9bD1;", "yZYKQ7", "()[LvUK9P3/tDV4l9/dYbz07/tK9bD1;", "LvUK9P3/tDV4l9/dYbz07/ukEOb0;", "photoSizes", "[LvUK9P3/tDV4l9/dYbz07/ukEOb0;", "zQ8qI9", "()[LvUK9P3/tDV4l9/dYbz07/ukEOb0;", "previewSizes", "getPreviewSizes", "", "sensorOrientation", "I", "getSensorOrientation", "()I", "camerakit_release"}, k = 1, mv = {1, 4, 0}, xi = 0)
    private static final class eRePQ2 implements fjBtI0 {
        private final thAGC1 facing;
        private final tK9bD1[] flashes;
        private final ukEOb0[] photoSizes;
        private final ukEOb0[] previewSizes;
        private final int sensorOrientation;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public eRePQ2(android.hardware.Camera.CameraInfo r2, android.hardware.Camera.Parameters r3, vUK9P3.tDV4l9.dYbz07.thAGC1 r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = "nx7"
                java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
                kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0)
                java.lang.String r0 = "nx8"
                java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
                kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r3, r0)
                java.lang.String r0 = "nxe"
                java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
                kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r4, r0)
                r1.<init>()
                r1.facing = r4
                int r2 = r2.orientation
                r1.sensorOrientation = r2
                vUK9P3.tDV4l9.dYbz07.ukEOb0[] r2 = vUK9P3.tDV4l9.w8di73.phbBZ2.nioWw9.naccy0.getPreviewSizes(r3)
                r1.previewSizes = r2
                vUK9P3.tDV4l9.dYbz07.ukEOb0[] r2 = vUK9P3.tDV4l9.w8di73.phbBZ2.nioWw9.naccy0.zQ8qI9(r3)
                r1.photoSizes = r2
                vUK9P3.tDV4l9.dYbz07.tK9bD1[] r2 = vUK9P3.tDV4l9.w8di73.phbBZ2.nioWw9.naccy0.yZYKQ7(r3)
                r1.flashes = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.eRePQ2.<init>(android.hardware.Camera$CameraInfo, android.hardware.Camera$Parameters, vUK9P3.tDV4l9.dYbz07.thAGC1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.tDV4l9.w8di73.fjBtI0
        public vUK9P3.tDV4l9.dYbz07.thAGC1 getFacing() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.tDV4l9.dYbz07.thAGC1 r0 = r1.facing
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.eRePQ2.getFacing():vUK9P3.tDV4l9.dYbz07.thAGC1");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.tDV4l9.w8di73.fjBtI0
        public vUK9P3.tDV4l9.dYbz07.ukEOb0[] getPreviewSizes() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.tDV4l9.dYbz07.ukEOb0[] r0 = r1.previewSizes
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.eRePQ2.getPreviewSizes():vUK9P3.tDV4l9.dYbz07.ukEOb0[]");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.tDV4l9.w8di73.fjBtI0
        public int getSensorOrientation() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.sensorOrientation
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.eRePQ2.getSensorOrientation():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.tDV4l9.w8di73.fjBtI0
        public vUK9P3.tDV4l9.dYbz07.tK9bD1[] yZYKQ7() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.tDV4l9.dYbz07.tK9bD1[] r0 = r1.flashes
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.eRePQ2.yZYKQ7():vUK9P3.tDV4l9.dYbz07.tK9bD1[]");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // vUK9P3.tDV4l9.w8di73.fjBtI0
        public vUK9P3.tDV4l9.dYbz07.ukEOb0[] zQ8qI9() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.tDV4l9.dYbz07.ukEOb0[] r0 = r1.photoSizes
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.eRePQ2.zQ8qI9():vUK9P3.tDV4l9.dYbz07.ukEOb0[]");
        }
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 13})
    public final /* synthetic */ class n2cJZ8 {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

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
                vUK9P3.tDV4l9.dYbz07.thAGC1[] r0 = vUK9P3.tDV4l9.dYbz07.thAGC1.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.n2cJZ8.$EnumSwitchMapping$0 = r0
                vUK9P3.tDV4l9.dYbz07.thAGC1 r1 = vUK9P3.tDV4l9.dYbz07.thAGC1.BACK
                int r1 = r1.ordinal()
                r2 = 1
                r0[r1] = r2
                vUK9P3.tDV4l9.dYbz07.thAGC1 r1 = vUK9P3.tDV4l9.dYbz07.thAGC1.FRONT
                int r1 = r1.ordinal()
                r3 = 2
                r0[r1] = r3
                vUK9P3.tDV4l9.dYbz07.tK9bD1[] r0 = vUK9P3.tDV4l9.dYbz07.tK9bD1.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.n2cJZ8.$EnumSwitchMapping$1 = r0
                vUK9P3.tDV4l9.dYbz07.tK9bD1 r1 = vUK9P3.tDV4l9.dYbz07.tK9bD1.OFF
                int r1 = r1.ordinal()
                r0[r1] = r2
                vUK9P3.tDV4l9.dYbz07.tK9bD1 r1 = vUK9P3.tDV4l9.dYbz07.tK9bD1.ON
                int r1 = r1.ordinal()
                r0[r1] = r3
                vUK9P3.tDV4l9.dYbz07.tK9bD1 r1 = vUK9P3.tDV4l9.dYbz07.tK9bD1.AUTO
                int r1 = r1.ordinal()
                r2 = 3
                r0[r1] = r2
                vUK9P3.tDV4l9.dYbz07.tK9bD1 r1 = vUK9P3.tDV4l9.dYbz07.tK9bD1.TORCH
                int r1 = r1.ordinal()
                r2 = 4
                r0[r1] = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.n2cJZ8.<clinit>():void");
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
    public fyLVm5(vUK9P3.tDV4l9.w8di73.lxpgy5 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nxm"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0)
            r1.<init>()
            r1.$$delegate_0 = r2
            vUK9P3.tDV4l9.w8di73.eDbGV9$zF51s4 r2 = vUK9P3.tDV4l9.w8di73.eDbGV9.Companion
            vUK9P3.tDV4l9.w8di73.eDbGV9 r2 = r2.get()
            r1.cameraHandler = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.<init>(vUK9P3.tDV4l9.w8di73.lxpgy5):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.tDV4l9.w8di73.aclo62
    public synchronized void capturePhoto(kotlin.jvm.functions.Function1<? super byte[], kotlin.Unit> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r4, r0)     // Catch: java.lang.Throwable -> L22
            android.hardware.Camera r0 = r3.camera     // Catch: java.lang.Throwable -> L22
            if (r0 == 0) goto L20
            r1 = 0
            r2 = r1
            android.hardware.Camera$ShutterCallback r2 = (android.hardware.Camera.ShutterCallback) r2     // Catch: java.lang.Throwable -> L22
            r2 = r1
            android.hardware.Camera$PictureCallback r2 = (android.hardware.Camera.PictureCallback) r2     // Catch: java.lang.Throwable -> L22
            vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5$vf3Um5$1 r2 = new vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5$vf3Um5$1     // Catch: java.lang.Throwable -> L22
            r2.<init>(r4, r0)     // Catch: java.lang.Throwable -> L22
            android.hardware.Camera$PictureCallback r2 = (android.hardware.Camera.PictureCallback) r2     // Catch: java.lang.Throwable -> L22
            r0.takePicture(r1, r1, r2)     // Catch: java.lang.Throwable -> L22
        L20:
            monitor-exit(r3)
            return
        L22:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L22
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.capturePhoto(kotlin.jvm.functions.Function1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.tDV4l9.w8di73.rCbuf4
    public vUK9P3.tDV4l9.w8di73.eDbGV9 getCameraHandler() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.w8di73.eDbGV9 r0 = r1.cameraHandler
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.getCameraHandler():vUK9P3.tDV4l9.w8di73.eDbGV9");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.tDV4l9.w8di73.lxpgy5
    public void onCameraClosed() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.w8di73.lxpgy5 r0 = r1.$$delegate_0
            r0.onCameraClosed()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.onCameraClosed():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.tDV4l9.w8di73.lxpgy5
    public void onCameraError() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.w8di73.lxpgy5 r0 = r1.$$delegate_0
            r0.onCameraError()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.onCameraError():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.tDV4l9.w8di73.lxpgy5
    public void onCameraOpened(vUK9P3.tDV4l9.w8di73.fjBtI0 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nxI"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0)
            vUK9P3.tDV4l9.w8di73.lxpgy5 r0 = r1.$$delegate_0
            r0.onCameraOpened(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.onCameraOpened(vUK9P3.tDV4l9.w8di73.fjBtI0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.tDV4l9.w8di73.lxpgy5
    public void onPreviewError() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.w8di73.lxpgy5 r0 = r1.$$delegate_0
            r0.onPreviewError()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.onPreviewError():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.tDV4l9.w8di73.lxpgy5
    public void onPreviewStarted() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.w8di73.lxpgy5 r0 = r1.$$delegate_0
            r0.onPreviewStarted()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.onPreviewStarted():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.tDV4l9.w8di73.lxpgy5
    public void onPreviewStopped() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.w8di73.lxpgy5 r0 = r1.$$delegate_0
            r0.onPreviewStopped()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.onPreviewStopped():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.tDV4l9.w8di73.aclo62
    public synchronized void open(vUK9P3.tDV4l9.dYbz07.thAGC1 r9) {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r8)
            java.lang.String r0 = "facing"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r9, r0)     // Catch: java.lang.Throwable -> L5c
            int[] r0 = vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.n2cJZ8.$EnumSwitchMapping$0     // Catch: java.lang.Throwable -> L5c
            int r1 = r9.ordinal()     // Catch: java.lang.Throwable -> L5c
            r0 = r0[r1]     // Catch: java.lang.Throwable -> L5c
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L21
            r3 = 2
            if (r0 != r3) goto L1b
            goto L22
        L1b:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Throwable -> L5c
            r9.<init>()     // Catch: java.lang.Throwable -> L5c
            throw r9     // Catch: java.lang.Throwable -> L5c
        L21:
            r2 = r1
        L22:
            int r0 = android.hardware.Camera.getNumberOfCameras()     // Catch: java.lang.Throwable -> L5c
            android.hardware.Camera$CameraInfo r3 = new android.hardware.Camera$CameraInfo     // Catch: java.lang.Throwable -> L5c
            r3.<init>()     // Catch: java.lang.Throwable -> L5c
        L2b:
            if (r1 >= r0) goto L5a
            android.hardware.Camera.getCameraInfo(r1, r3)     // Catch: java.lang.Throwable -> L5c
            int r4 = r3.facing     // Catch: java.lang.Throwable -> L5c
            if (r4 != r2) goto L57
            android.hardware.Camera r4 = android.hardware.Camera.open(r1)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r5 = "camera"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r4, r5)     // Catch: java.lang.Throwable -> L5c
            android.hardware.Camera$Parameters r5 = r4.getParameters()     // Catch: java.lang.Throwable -> L5c
            vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5$eRePQ2 r6 = new vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5$eRePQ2     // Catch: java.lang.Throwable -> L5c
            java.lang.String r7 = "cameraParameters"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r5, r7)     // Catch: java.lang.Throwable -> L5c
            r6.<init>(r3, r5, r9)     // Catch: java.lang.Throwable -> L5c
            r8.camera = r4     // Catch: java.lang.Throwable -> L5c
            r4 = r6
            vUK9P3.tDV4l9.w8di73.fjBtI0 r4 = (vUK9P3.tDV4l9.w8di73.fjBtI0) r4     // Catch: java.lang.Throwable -> L5c
            r8.cameraAttributes = r4     // Catch: java.lang.Throwable -> L5c
            vUK9P3.tDV4l9.w8di73.fjBtI0 r6 = (vUK9P3.tDV4l9.w8di73.fjBtI0) r6     // Catch: java.lang.Throwable -> L5c
            r8.onCameraOpened(r6)     // Catch: java.lang.Throwable -> L5c
        L57:
            int r1 = r1 + 1
            goto L2b
        L5a:
            monitor-exit(r8)
            return
        L5c:
            r9 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L5c
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.open(vUK9P3.tDV4l9.dYbz07.thAGC1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.tDV4l9.w8di73.aclo62
    public synchronized void release() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            android.hardware.Camera r0 = r2.camera     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto Ld
            r0.release()     // Catch: java.lang.Throwable -> L1d
        Ld:
            r0 = 0
            r1 = r0
            android.hardware.Camera r1 = (android.hardware.Camera) r1     // Catch: java.lang.Throwable -> L1d
            r2.camera = r0     // Catch: java.lang.Throwable -> L1d
            r1 = r0
            vUK9P3.tDV4l9.w8di73.fjBtI0 r1 = (vUK9P3.tDV4l9.w8di73.fjBtI0) r1     // Catch: java.lang.Throwable -> L1d
            r2.cameraAttributes = r0     // Catch: java.lang.Throwable -> L1d
            r2.onCameraClosed()     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r2)
            return
        L1d:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1d
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.release():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.tDV4l9.w8di73.aclo62
    public synchronized void setFlash(vUK9P3.tDV4l9.dYbz07.tK9bD1 r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            java.lang.String r0 = "flash"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r4, r0)     // Catch: java.lang.Throwable -> L45
            android.hardware.Camera r0 = r3.camera     // Catch: java.lang.Throwable -> L45
            if (r0 == 0) goto L43
            android.hardware.Camera$Parameters r1 = r0.getParameters()     // Catch: java.lang.Throwable -> L45
            java.lang.String r2 = "parameters"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r2)     // Catch: java.lang.Throwable -> L45
            int[] r2 = vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.n2cJZ8.$EnumSwitchMapping$1     // Catch: java.lang.Throwable -> L45
            int r4 = r4.ordinal()     // Catch: java.lang.Throwable -> L45
            r4 = r2[r4]     // Catch: java.lang.Throwable -> L45
            r2 = 1
            if (r4 == r2) goto L3b
            r2 = 2
            if (r4 == r2) goto L38
            r2 = 3
            if (r4 == r2) goto L35
            r2 = 4
            if (r4 != r2) goto L2f
            java.lang.String r4 = "torch"
            goto L3d
        L2f:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Throwable -> L45
            r4.<init>()     // Catch: java.lang.Throwable -> L45
            throw r4     // Catch: java.lang.Throwable -> L45
        L35:
            java.lang.String r4 = "auto"
            goto L3d
        L38:
            java.lang.String r4 = "on"
            goto L3d
        L3b:
            java.lang.String r4 = "off"
        L3d:
            r1.setFlashMode(r4)     // Catch: java.lang.Throwable -> L45
            r0.setParameters(r1)     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L45
        L43:
            monitor-exit(r3)
            return
        L45:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L45
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.setFlash(vUK9P3.tDV4l9.dYbz07.tK9bD1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.tDV4l9.w8di73.aclo62
    public synchronized void setPhotoSize(vUK9P3.tDV4l9.dYbz07.ukEOb0 r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            java.lang.String r0 = "size"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r4, r0)     // Catch: java.lang.Throwable -> L23
            android.hardware.Camera r0 = r3.camera     // Catch: java.lang.Throwable -> L23
            if (r0 == 0) goto L21
            android.hardware.Camera$Parameters r1 = r0.getParameters()     // Catch: java.lang.Throwable -> L23
            int r2 = r4.getWidth()     // Catch: java.lang.Throwable -> L23
            int r4 = r4.getHeight()     // Catch: java.lang.Throwable -> L23
            r1.setPictureSize(r2, r4)     // Catch: java.lang.Throwable -> L23
            r0.setParameters(r1)     // Catch: java.lang.Exception -> L21 java.lang.Throwable -> L23
        L21:
            monitor-exit(r3)
            return
        L23:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L23
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.setPhotoSize(vUK9P3.tDV4l9.dYbz07.ukEOb0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.tDV4l9.w8di73.aclo62
    public synchronized void setPreviewOrientation(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            android.hardware.Camera r0 = r1.camera     // Catch: java.lang.Throwable -> Lf
            if (r0 == 0) goto Ld
            r0.setDisplayOrientation(r2)     // Catch: java.lang.Throwable -> Lf
        Ld:
            monitor-exit(r1)
            return
        Lf:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.setPreviewOrientation(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.tDV4l9.w8di73.aclo62
    public synchronized void setPreviewSize(vUK9P3.tDV4l9.dYbz07.ukEOb0 r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            java.lang.String r0 = "size"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r4, r0)     // Catch: java.lang.Throwable -> L23
            android.hardware.Camera r0 = r3.camera     // Catch: java.lang.Throwable -> L23
            if (r0 == 0) goto L21
            android.hardware.Camera$Parameters r1 = r0.getParameters()     // Catch: java.lang.Throwable -> L23
            int r2 = r4.getWidth()     // Catch: java.lang.Throwable -> L23
            int r4 = r4.getHeight()     // Catch: java.lang.Throwable -> L23
            r1.setPreviewSize(r2, r4)     // Catch: java.lang.Throwable -> L23
            r0.setParameters(r1)     // Catch: java.lang.Throwable -> L23
        L21:
            monitor-exit(r3)
            return
        L23:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L23
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.setPreviewSize(vUK9P3.tDV4l9.dYbz07.ukEOb0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.tDV4l9.w8di73.aclo62
    public synchronized void startPreview(android.graphics.SurfaceTexture r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r4)
            java.lang.String r0 = "surfaceTexture"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r5, r0)     // Catch: java.lang.Throwable -> L44
            android.hardware.Camera r0 = r4.camera     // Catch: java.lang.Throwable -> L44
            if (r0 == 0) goto L42
            android.hardware.Camera$Parameters r1 = r0.getParameters()     // Catch: java.lang.Throwable -> L44
            java.lang.String r2 = "parameters"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r2)     // Catch: java.lang.Throwable -> L44
            java.util.List r2 = r1.getSupportedFocusModes()     // Catch: java.lang.Throwable -> L44
            if (r2 == 0) goto L32
            java.util.List r2 = r1.getSupportedFocusModes()     // Catch: java.lang.Throwable -> L44
            java.lang.String r3 = "continuous-picture"
            boolean r2 = r2.contains(r3)     // Catch: java.lang.Throwable -> L44
            if (r2 == 0) goto L32
            java.lang.String r2 = "continuous-picture"
            r1.setFocusMode(r2)     // Catch: java.lang.Throwable -> L44
            r0.setParameters(r1)     // Catch: java.lang.Throwable -> L44
        L32:
            r0.setPreviewTexture(r5)     // Catch: java.lang.Throwable -> L44
            vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5$lHnuY8$1 r5 = new vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5$lHnuY8$1     // Catch: java.lang.Throwable -> L44
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L44
            android.hardware.Camera$PreviewCallback r5 = (android.hardware.Camera.PreviewCallback) r5     // Catch: java.lang.Throwable -> L44
            r0.setOneShotPreviewCallback(r5)     // Catch: java.lang.Throwable -> L44
            r0.startPreview()     // Catch: java.lang.Throwable -> L44
        L42:
            monitor-exit(r4)
            return
        L44:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L44
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.startPreview(android.graphics.SurfaceTexture):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.tDV4l9.w8di73.aclo62
    public synchronized void stopPreview() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            android.hardware.Camera r0 = r1.camera     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L10
            r0.stopPreview()     // Catch: java.lang.Throwable -> L12
            r1.onPreviewStopped()     // Catch: java.lang.Throwable -> L12
        L10:
            monitor-exit(r1)
            return
        L12:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.phbBZ2.fyLVm5.stopPreview():void");
    }
}
