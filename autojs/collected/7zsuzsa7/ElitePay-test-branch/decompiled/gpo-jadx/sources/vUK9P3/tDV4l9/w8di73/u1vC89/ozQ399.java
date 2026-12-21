package vUK9P3.tDV4l9.w8di73.u1vC89;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.media.ImageReader;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;
import vUK9P3.tDV4l9.dYbz07.tK9bD1;
import vUK9P3.tDV4l9.dYbz07.thAGC1;
import vUK9P3.tDV4l9.dYbz07.ukEOb0;
import vUK9P3.tDV4l9.w8di73.eDbGV9;
import vUK9P3.tDV4l9.w8di73.fjBtI0;
import vUK9P3.tDV4l9.w8di73.lxpgy5;
import vUK9P3.tDV4l9.w8di73.rCbuf4;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u009d\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006*\u0001D\b\u0007\u0018\u0000 Y2\u00020\u00012\u00020\u0002:\u0002ZYB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J2\u0010\u000f\u001a\u00020\r2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0012J\u0018\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0096\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u0012J\u0010\u0010\u001b\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u0012J\u0010\u0010\u001c\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u001c\u0010\u0012J\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\u0012J\u000f\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010\u0012J\u0017\u0010%\u001a\u00020\r2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\r2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\r2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\r2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b/\u0010*J\u0017\u00102\u001a\u00020\r2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\rH\u0016¢\u0006\u0004\b4\u0010\u0012J\u000f\u00105\u001a\u00020\rH\u0002¢\u0006\u0004\b5\u0010\u0012R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00106R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010:\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010=\u001a\u00020<8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0014\u0010B\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010H\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010J\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010LR\u0018\u0010N\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR3\u0010P\u001a\u001f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010S\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010V\u001a\u00020U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010X\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010K¨\u0006["}, d2 = {"LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;", "LvUK9P3/tDV4l9/w8di73/rCbuf4;", "LvUK9P3/tDV4l9/w8di73/lxpgy5;", "eventsDelegate", "Landroid/content/Context;", "context", "<init>", "(LvUK9P3/tDV4l9/w8di73/lxpgy5;Landroid/content/Context;)V", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", AppMeasurementSdk.ConditionalUserProperty.NAME, "jpeg", "", "callback", "capturePhoto", "(Lkotlin/jvm/functions/Function1;)V", "vx98Q7", "()V", "mpYCQ3", "onCameraClosed", "onCameraError", "LvUK9P3/tDV4l9/w8di73/fjBtI0;", "cameraAttributes", "onCameraOpened", "(LvUK9P3/tDV4l9/w8di73/fjBtI0;)V", "onPreviewError", "onPreviewStarted", "onPreviewStopped", "LvUK9P3/tDV4l9/dYbz07/thAGC1;", "facing", AbstractCircuitBreaker.PROPERTY_NAME, "(LvUK9P3/tDV4l9/dYbz07/thAGC1;)V", "release", "h6rYu2", "LvUK9P3/tDV4l9/dYbz07/tK9bD1;", "flash", "setFlash", "(LvUK9P3/tDV4l9/dYbz07/tK9bD1;)V", "LvUK9P3/tDV4l9/dYbz07/ukEOb0;", "size", "setPhotoSize", "(LvUK9P3/tDV4l9/dYbz07/ukEOb0;)V", "", "degrees", "setPreviewOrientation", "(I)V", "setPreviewSize", "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "startPreview", "(Landroid/graphics/SurfaceTexture;)V", "stopPreview", "ya7ww6", "LvUK9P3/tDV4l9/w8di73/fjBtI0;", "Landroid/hardware/camera2/CameraDevice;", "cameraDevice", "Landroid/hardware/camera2/CameraDevice;", "cameraFacing", "LvUK9P3/tDV4l9/dYbz07/thAGC1;", "LvUK9P3/tDV4l9/w8di73/eDbGV9;", "cameraHandler", "LvUK9P3/tDV4l9/w8di73/eDbGV9;", "getCameraHandler", "()LvUK9P3/tDV4l9/w8di73/eDbGV9;", "Landroid/hardware/camera2/CameraManager;", "cameraManager", "Landroid/hardware/camera2/CameraManager;", "vUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$pCKnE9$1", "captureCallback", "LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$pCKnE9$1;", "Landroid/hardware/camera2/CameraCaptureSession;", "captureSession", "Landroid/hardware/camera2/CameraCaptureSession;", "captureState", "I", "LvUK9P3/tDV4l9/dYbz07/tK9bD1;", "Landroid/media/ImageReader;", "imageReader", "Landroid/media/ImageReader;", "photoCallback", "Lkotlin/jvm/functions/Function1;", "Landroid/hardware/camera2/CaptureRequest$Builder;", "previewRequestBuilder", "Landroid/hardware/camera2/CaptureRequest$Builder;", "", "previewStarted", "Z", "waitingFrames", "zF51s4", "eRePQ2", "camerakit_release"}, k = 1, mv = {1, 4, 0}, xi = 0)
public final class ozQ399 implements rCbuf4, lxpgy5 {
    public static final zF51s4 Companion;
    private static final int STATE_PICTURE_TAKEN = 4;
    private static final int STATE_PREVIEW = 0;
    private static final int STATE_WAITING_LOCK = 1;
    private static final int STATE_WAITING_NON_PRECAPTURE = 3;
    private static final int STATE_WAITING_PRECAPTURE = 2;
    private final /* synthetic */ lxpgy5 $$delegate_0;
    private fjBtI0 cameraAttributes;
    private CameraDevice cameraDevice;
    private thAGC1 cameraFacing;
    private final eDbGV9 cameraHandler;
    private final CameraManager cameraManager;
    private final ozQ399$pCKnE9$1 captureCallback;
    private CameraCaptureSession captureSession;
    private int captureState;
    private tK9bD1 flash;
    private ImageReader imageReader;
    private Function1<? super byte[], Unit> photoCallback;
    private CaptureRequest.Builder previewRequestBuilder;
    private boolean previewStarted;
    private int waitingFrames;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$eRePQ2;", "LvUK9P3/tDV4l9/w8di73/fjBtI0;", "Landroid/hardware/camera2/CameraCharacteristics;", "cameraCharacteristics", "LvUK9P3/tDV4l9/dYbz07/thAGC1;", "cameraFacing", "<init>", "(Landroid/hardware/camera2/CameraCharacteristics;LvUK9P3/tDV4l9/dYbz07/thAGC1;)V", "facing", "LvUK9P3/tDV4l9/dYbz07/thAGC1;", "getFacing", "()LvUK9P3/tDV4l9/dYbz07/thAGC1;", "", "LvUK9P3/tDV4l9/dYbz07/tK9bD1;", "flashes", "[LvUK9P3/tDV4l9/dYbz07/tK9bD1;", "yZYKQ7", "()[LvUK9P3/tDV4l9/dYbz07/tK9bD1;", "LvUK9P3/tDV4l9/dYbz07/ukEOb0;", "photoSizes", "[LvUK9P3/tDV4l9/dYbz07/ukEOb0;", "zQ8qI9", "()[LvUK9P3/tDV4l9/dYbz07/ukEOb0;", "previewSizes", "getPreviewSizes", "", "sensorOrientation", "I", "getSensorOrientation", "()I", "camerakit_release"}, k = 1, mv = {1, 4, 0}, xi = 0)
    static final class eRePQ2 implements fjBtI0 {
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
        public eRePQ2(android.hardware.camera2.CameraCharacteristics r2, vUK9P3.tDV4l9.dYbz07.thAGC1 r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = "nTr"
                java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
                kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0)
                java.lang.String r0 = "nTX"
                java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
                kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r3, r0)
                r1.<init>()
                r1.facing = r3
                int r3 = vUK9P3.tDV4l9.w8di73.u1vC89.nioWw9.mU1Nx6.getSensorOrientation(r2)
                r1.sensorOrientation = r3
                vUK9P3.tDV4l9.dYbz07.ukEOb0[] r3 = vUK9P3.tDV4l9.w8di73.u1vC89.nioWw9.mU1Nx6.getPreviewSizes(r2)
                r1.previewSizes = r3
                vUK9P3.tDV4l9.dYbz07.ukEOb0[] r3 = vUK9P3.tDV4l9.w8di73.u1vC89.nioWw9.mU1Nx6.zQ8qI9(r2)
                r1.photoSizes = r3
                vUK9P3.tDV4l9.dYbz07.tK9bD1[] r2 = vUK9P3.tDV4l9.w8di73.u1vC89.nioWw9.mU1Nx6.yZYKQ7(r2)
                r1.flashes = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.eRePQ2.<init>(android.hardware.camera2.CameraCharacteristics, vUK9P3.tDV4l9.dYbz07.thAGC1):void");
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.eRePQ2.getFacing():vUK9P3.tDV4l9.dYbz07.thAGC1");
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.eRePQ2.getPreviewSizes():vUK9P3.tDV4l9.dYbz07.ukEOb0[]");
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.eRePQ2.getSensorOrientation():int");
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.eRePQ2.yZYKQ7():vUK9P3.tDV4l9.dYbz07.tK9bD1[]");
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.eRePQ2.zQ8qI9():vUK9P3.tDV4l9.dYbz07.ukEOb0[]");
        }
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 13})
    public final /* synthetic */ class n2cJZ8 {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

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
                vUK9P3.tDV4l9.dYbz07.tK9bD1[] r0 = vUK9P3.tDV4l9.dYbz07.tK9bD1.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.n2cJZ8.$EnumSwitchMapping$0 = r0
                vUK9P3.tDV4l9.dYbz07.tK9bD1 r1 = vUK9P3.tDV4l9.dYbz07.tK9bD1.ON
                int r1 = r1.ordinal()
                r2 = 1
                r0[r1] = r2
                vUK9P3.tDV4l9.dYbz07.tK9bD1[] r0 = vUK9P3.tDV4l9.dYbz07.tK9bD1.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.n2cJZ8.$EnumSwitchMapping$1 = r0
                vUK9P3.tDV4l9.dYbz07.tK9bD1 r1 = vUK9P3.tDV4l9.dYbz07.tK9bD1.ON
                int r1 = r1.ordinal()
                r0[r1] = r2
                vUK9P3.tDV4l9.dYbz07.tK9bD1[] r0 = vUK9P3.tDV4l9.dYbz07.tK9bD1.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.n2cJZ8.$EnumSwitchMapping$2 = r0
                vUK9P3.tDV4l9.dYbz07.tK9bD1 r1 = vUK9P3.tDV4l9.dYbz07.tK9bD1.ON
                int r1 = r1.ordinal()
                r0[r1] = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.n2cJZ8.<clinit>():void");
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$zF51s4;", "", "<init>", "()V", "", "STATE_PICTURE_TAKEN", "I", "STATE_PREVIEW", "STATE_WAITING_LOCK", "STATE_WAITING_NON_PRECAPTURE", "STATE_WAITING_PRECAPTURE", "camerakit_release"}, k = 1, mv = {1, 4, 0}, xi = 0)
    public static final class zF51s4 {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private zF51s4() {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.zF51s4.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public /* synthetic */ zF51s4(kotlin.jvm.internal.DefaultConstructorMarker r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.zF51s4.<init>(kotlin.jvm.internal.DefaultConstructorMarker):void");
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
    static {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399$zF51s4 r0 = new vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399$zF51s4
            r1 = 0
            r0.<init>(r1)
            vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.Companion = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ozQ399(vUK9P3.tDV4l9.w8di73.lxpgy5 r2, android.content.Context r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nTe"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0)
            java.lang.String r0 = "nTm"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r3, r0)
            r1.<init>()
            r1.$$delegate_0 = r2
            vUK9P3.tDV4l9.w8di73.eDbGV9$zF51s4 r2 = vUK9P3.tDV4l9.w8di73.eDbGV9.Companion
            vUK9P3.tDV4l9.w8di73.eDbGV9 r2 = r2.get()
            r1.cameraHandler = r2
            java.lang.String r2 = "nTI"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            java.lang.Object r2 = r3.getSystemService(r2)
            if (r2 == 0) goto L44
            android.hardware.camera2.CameraManager r2 = (android.hardware.camera2.CameraManager) r2
            r1.cameraManager = r2
            vUK9P3.tDV4l9.dYbz07.tK9bD1 r2 = vUK9P3.tDV4l9.dYbz07.tK9bD1.OFF
            r1.flash = r2
            vUK9P3.tDV4l9.dYbz07.thAGC1 r2 = vUK9P3.tDV4l9.dYbz07.thAGC1.BACK
            r1.cameraFacing = r2
            vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399$pCKnE9$1 r2 = new vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399$pCKnE9$1
            r2.<init>(r1)
            r1.captureCallback = r2
            return
        L44:
            kotlin.TypeCastException r2 = new kotlin.TypeCastException
            java.lang.String r3 = "nT0"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.<init>(vUK9P3.tDV4l9.w8di73.lxpgy5, android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void h6rYu2() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.camera2.CaptureRequest$Builder r0 = r7.previewRequestBuilder
            android.hardware.camera2.CameraCaptureSession r1 = r7.captureSession
            if (r0 == 0) goto L58
            if (r1 == 0) goto L58
            android.hardware.camera2.CaptureRequest$Key r2 = android.hardware.camera2.CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER
            r3 = 1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r0.set(r2, r4)
            r2 = 2
            r7.captureState = r2
            android.hardware.camera2.CaptureRequest r4 = r0.build()
            vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399$pCKnE9$1 r5 = r7.captureCallback
            android.hardware.camera2.CameraCaptureSession$CaptureCallback r5 = (android.hardware.camera2.CameraCaptureSession.CaptureCallback) r5
            vUK9P3.tDV4l9.w8di73.eDbGV9 r6 = r7.getCameraHandler()
            android.os.Handler r6 = (android.os.Handler) r6
            r1.capture(r4, r5, r6)
            android.hardware.camera2.CaptureRequest$Key r4 = android.hardware.camera2.CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER
            r5 = 0
            r0.set(r4, r5)
            android.hardware.camera2.CaptureRequest$Key r4 = android.hardware.camera2.CaptureRequest.FLASH_MODE
            vUK9P3.tDV4l9.dYbz07.tK9bD1 r5 = r7.flash
            int[] r6 = vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.n2cJZ8.$EnumSwitchMapping$0
            int r5 = r5.ordinal()
            r5 = r6[r5]
            if (r5 == r3) goto L40
            r2 = 0
        L40:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.set(r4, r2)
            android.hardware.camera2.CaptureRequest r0 = r0.build()
            vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399$pCKnE9$1 r2 = r7.captureCallback
            android.hardware.camera2.CameraCaptureSession$CaptureCallback r2 = (android.hardware.camera2.CameraCaptureSession.CaptureCallback) r2
            vUK9P3.tDV4l9.w8di73.eDbGV9 r3 = r7.getCameraHandler()
            android.os.Handler r3 = (android.os.Handler) r3
            r1.setRepeatingRequest(r0, r2, r3)
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.h6rYu2():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void mpYCQ3() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.camera2.CaptureRequest$Builder r0 = r5.previewRequestBuilder
            android.hardware.camera2.CameraCaptureSession r1 = r5.captureSession
            if (r0 == 0) goto L33
            if (r1 == 0) goto L33
            android.hardware.camera2.CaptureRequest$Key r2 = android.hardware.camera2.CaptureRequest.CONTROL_AF_TRIGGER     // Catch: java.lang.Exception -> L33
            r3 = 1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Exception -> L33
            r0.set(r2, r4)     // Catch: java.lang.Exception -> L33
            r5.captureState = r3     // Catch: java.lang.Exception -> L33
            r2 = 0
            r5.waitingFrames = r2     // Catch: java.lang.Exception -> L33
            android.hardware.camera2.CaptureRequest r2 = r0.build()     // Catch: java.lang.Exception -> L33
            vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399$pCKnE9$1 r3 = r5.captureCallback     // Catch: java.lang.Exception -> L33
            android.hardware.camera2.CameraCaptureSession$CaptureCallback r3 = (android.hardware.camera2.CameraCaptureSession.CaptureCallback) r3     // Catch: java.lang.Exception -> L33
            vUK9P3.tDV4l9.w8di73.eDbGV9 r4 = r5.getCameraHandler()     // Catch: java.lang.Exception -> L33
            android.os.Handler r4 = (android.os.Handler) r4     // Catch: java.lang.Exception -> L33
            r1.capture(r2, r3, r4)     // Catch: java.lang.Exception -> L33
            android.hardware.camera2.CaptureRequest$Key r1 = android.hardware.camera2.CaptureRequest.CONTROL_AF_TRIGGER     // Catch: java.lang.Exception -> L33
            r2 = 0
            r0.set(r1, r2)     // Catch: java.lang.Exception -> L33
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.mpYCQ3():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ int uMgWR6$cFaJF1$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.captureState
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.uMgWR6$cFaJF1$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ void uMgWR6$cN4Rz4$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399 r1, boolean r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.previewStarted = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.uMgWR6$cN4Rz4$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ void uMgWR6$cNjDH1$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399 r1, vUK9P3.tDV4l9.w8di73.fjBtI0 r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.cameraAttributes = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.uMgWR6$cNjDH1$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399, vUK9P3.tDV4l9.w8di73.fjBtI0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ android.hardware.camera2.CaptureRequest.Builder uMgWR6$cRB2I5$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.camera2.CaptureRequest$Builder r1 = r1.previewRequestBuilder
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.uMgWR6$cRB2I5$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399):android.hardware.camera2.CaptureRequest$Builder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ boolean uMgWR6$e3ZHg5$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = r1.previewStarted
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.uMgWR6$e3ZHg5$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ vUK9P3.tDV4l9.w8di73.fjBtI0 uMgWR6$eywAa1$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.w8di73.fjBtI0 r1 = r1.cameraAttributes
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.uMgWR6$eywAa1$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399):vUK9P3.tDV4l9.w8di73.fjBtI0");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ android.hardware.camera2.CameraManager uMgWR6$fpbg27$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.camera2.CameraManager r1 = r1.cameraManager
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.uMgWR6$fpbg27$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399):android.hardware.camera2.CameraManager");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ void uMgWR6$h6rYu2(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.h6rYu2()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.uMgWR6$h6rYu2(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ android.media.ImageReader uMgWR6$hhqcM6$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.media.ImageReader r1 = r1.imageReader
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.uMgWR6$hhqcM6$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399):android.media.ImageReader");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ void uMgWR6$iQBgI6$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399 r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.waitingFrames = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.uMgWR6$iQBgI6$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ void uMgWR6$l9NvG7$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399 r1, android.hardware.camera2.CaptureRequest.Builder r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.previewRequestBuilder = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.uMgWR6$l9NvG7$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399, android.hardware.camera2.CaptureRequest$Builder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399$pCKnE9$1 uMgWR6$logDV9$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399$pCKnE9$1 r1 = r1.captureCallback
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.uMgWR6$logDV9$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399):vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399$pCKnE9$1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ kotlin.jvm.functions.Function1 uMgWR6$mDT1Q1$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlin.jvm.functions.Function1<? super byte[], kotlin.Unit> r1 = r1.photoCallback
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.uMgWR6$mDT1Q1$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399):kotlin.jvm.functions.Function1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ void uMgWR6$mYdx74$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399 r1, android.media.ImageReader r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.imageReader = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.uMgWR6$mYdx74$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399, android.media.ImageReader):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ void uMgWR6$n5HYB6$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399 r1, android.hardware.camera2.CameraDevice r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.cameraDevice = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.uMgWR6$n5HYB6$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399, android.hardware.camera2.CameraDevice):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ void uMgWR6$qHdtW6$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399 r1, kotlin.jvm.functions.Function1 r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.photoCallback = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.uMgWR6$qHdtW6$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399, kotlin.jvm.functions.Function1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ void uMgWR6$qOn9U5$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399 r1, android.hardware.camera2.CameraCaptureSession r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.captureSession = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.uMgWR6$qOn9U5$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399, android.hardware.camera2.CameraCaptureSession):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ android.hardware.camera2.CameraCaptureSession uMgWR6$sbzj92$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.camera2.CameraCaptureSession r1 = r1.captureSession
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.uMgWR6$sbzj92$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399):android.hardware.camera2.CameraCaptureSession");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ int uMgWR6$u14Kp1$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.waitingFrames
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.uMgWR6$u14Kp1$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ void uMgWR6$vx98Q7(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.vx98Q7()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.uMgWR6$vx98Q7(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ void uMgWR6$waq6W4$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399 r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.captureState = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.uMgWR6$waq6W4$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ void uMgWR6$ya7ww6(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.ya7ww6()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.uMgWR6$ya7ww6(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ android.hardware.camera2.CameraDevice uMgWR6$zqa8M7$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.camera2.CameraDevice r1 = r1.cameraDevice
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.uMgWR6$zqa8M7$p(vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399):android.hardware.camera2.CameraDevice");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void vx98Q7() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.camera2.CameraCaptureSession r0 = r6.captureSession
            android.hardware.camera2.CameraDevice r1 = r6.cameraDevice
            android.media.ImageReader r2 = r6.imageReader
            if (r0 == 0) goto L5f
            if (r1 == 0) goto L5f
            if (r2 == 0) goto L5f
            r3 = 2
            android.hardware.camera2.CaptureRequest$Builder r1 = r1.createCaptureRequest(r3)
            android.view.Surface r2 = r2.getSurface()
            r1.addTarget(r2)
            android.hardware.camera2.CaptureRequest$Key r2 = android.hardware.camera2.CaptureRequest.CONTROL_AF_MODE
            r3 = 4
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1.set(r2, r3)
            android.hardware.camera2.CaptureRequest$Key r2 = android.hardware.camera2.CaptureRequest.FLASH_MODE
            vUK9P3.tDV4l9.dYbz07.tK9bD1 r3 = r6.flash
            int[] r4 = vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.n2cJZ8.$EnumSwitchMapping$1
            int r3 = r3.ordinal()
            r3 = r4[r3]
            r4 = 1
            if (r3 == r4) goto L38
            r3 = 0
            goto L39
        L38:
            r3 = r4
        L39:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1.set(r2, r3)
            vUK9P3.tDV4l9.dYbz07.tK9bD1 r2 = r6.flash
            int[] r3 = vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.n2cJZ8.$EnumSwitchMapping$2
            int r2 = r2.ordinal()
            r2 = r3[r2]
            if (r2 == r4) goto L4f
            r2 = 0
            goto L51
        L4f:
            r2 = 75
        L51:
            vUK9P3.tDV4l9.w8di73.eDbGV9 r4 = r6.getCameraHandler()
            vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399$vx98Q7$1 r5 = new vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399$vx98Q7$1
            r5.<init>(r6, r0, r1)
            java.lang.Runnable r5 = (java.lang.Runnable) r5
            r4.postDelayed(r5, r2)
        L5f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.vx98Q7():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void ya7ww6() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.hardware.camera2.CaptureRequest$Builder r0 = r5.previewRequestBuilder
            android.hardware.camera2.CameraCaptureSession r1 = r5.captureSession
            if (r0 == 0) goto L4b
            if (r1 == 0) goto L4b
            android.hardware.camera2.CaptureRequest$Key r2 = android.hardware.camera2.CaptureRequest.CONTROL_AF_TRIGGER
            r3 = 2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.set(r2, r3)
            android.hardware.camera2.CaptureRequest r2 = r0.build()
            vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399$pCKnE9$1 r3 = r5.captureCallback
            android.hardware.camera2.CameraCaptureSession$CaptureCallback r3 = (android.hardware.camera2.CameraCaptureSession.CaptureCallback) r3
            vUK9P3.tDV4l9.w8di73.eDbGV9 r4 = r5.getCameraHandler()
            android.os.Handler r4 = (android.os.Handler) r4
            r1.capture(r2, r3, r4)
            r2 = 0
            r5.captureState = r2
            android.hardware.camera2.CaptureRequest$Key r3 = android.hardware.camera2.CaptureRequest.CONTROL_AF_TRIGGER
            r4 = 0
            r0.set(r3, r4)
            android.hardware.camera2.CaptureRequest$Key r3 = android.hardware.camera2.CaptureRequest.FLASH_MODE
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.set(r3, r2)
            android.hardware.camera2.CaptureRequest r0 = r0.build()
            vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399$pCKnE9$1 r2 = r5.captureCallback
            android.hardware.camera2.CameraCaptureSession$CaptureCallback r2 = (android.hardware.camera2.CameraCaptureSession.CaptureCallback) r2
            vUK9P3.tDV4l9.w8di73.eDbGV9 r3 = r5.getCameraHandler()
            android.os.Handler r3 = (android.os.Handler) r3
            r1.setRepeatingRequest(r0, r2, r3)
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.ya7ww6():void");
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
    public synchronized void capturePhoto(kotlin.jvm.functions.Function1<? super byte[], kotlin.Unit> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0)     // Catch: java.lang.Throwable -> L1c
            r1.photoCallback = r2     // Catch: java.lang.Throwable -> L1c
            vUK9P3.tDV4l9.dYbz07.thAGC1 r2 = r1.cameraFacing     // Catch: java.lang.Throwable -> L1c
            vUK9P3.tDV4l9.dYbz07.thAGC1 r0 = vUK9P3.tDV4l9.dYbz07.thAGC1.BACK     // Catch: java.lang.Throwable -> L1c
            if (r2 != r0) goto L17
            r1.mpYCQ3()     // Catch: java.lang.Throwable -> L1c
            goto L1a
        L17:
            r1.vx98Q7()     // Catch: java.lang.Throwable -> L1c
        L1a:
            monitor-exit(r1)
            return
        L1c:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1c
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.capturePhoto(kotlin.jvm.functions.Function1):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.getCameraHandler():vUK9P3.tDV4l9.w8di73.eDbGV9");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.onCameraClosed():void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.onCameraError():void");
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
            java.lang.String r0 = "nTL"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0)
            vUK9P3.tDV4l9.w8di73.lxpgy5 r0 = r1.$$delegate_0
            r0.onCameraOpened(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.onCameraOpened(vUK9P3.tDV4l9.w8di73.fjBtI0):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.onPreviewError():void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.onPreviewStarted():void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.onPreviewStopped():void");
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
    public synchronized void open(vUK9P3.tDV4l9.dYbz07.thAGC1 r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r5)
            java.lang.String r0 = "facing"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r6, r0)     // Catch: java.lang.Throwable -> L37
            r5.cameraFacing = r6     // Catch: java.lang.Throwable -> L37
            android.hardware.camera2.CameraManager r0 = r5.cameraManager     // Catch: java.lang.Throwable -> L37
            java.lang.String r0 = vUK9P3.tDV4l9.w8di73.u1vC89.nioWw9.kyJpX8.getCameraId(r0, r6)     // Catch: java.lang.Throwable -> L37
            if (r0 == 0) goto L2f
            android.hardware.camera2.CameraManager r1 = r5.cameraManager     // Catch: java.lang.Throwable -> L37
            android.hardware.camera2.CameraCharacteristics r1 = r1.getCameraCharacteristics(r0)     // Catch: java.lang.Throwable -> L37
            android.hardware.camera2.CameraManager r2 = r5.cameraManager     // Catch: java.lang.Throwable -> L37
            vUK9P3.tDV4l9.w8di73.eDbGV9 r3 = r5.getCameraHandler()     // Catch: java.lang.Throwable -> L37
            android.os.Handler r3 = (android.os.Handler) r3     // Catch: java.lang.Throwable -> L37
            vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399$qromm0$1 r4 = new vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399$qromm0$1     // Catch: java.lang.Throwable -> L37
            r4.<init>(r5, r0, r1, r6)     // Catch: java.lang.Throwable -> L37
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4     // Catch: java.lang.Throwable -> L37
            vUK9P3.tDV4l9.w8di73.u1vC89.nioWw9.kyJpX8.fLjjJ7(r2, r0, r3, r4)     // Catch: java.lang.Throwable -> L37
            monitor-exit(r5)
            return
        L2f:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L37
            r6.<init>()     // Catch: java.lang.Throwable -> L37
            java.lang.Throwable r6 = (java.lang.Throwable) r6     // Catch: java.lang.Throwable -> L37
            throw r6     // Catch: java.lang.Throwable -> L37
        L37:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L37
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.open(vUK9P3.tDV4l9.dYbz07.thAGC1):void");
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
            android.hardware.camera2.CameraDevice r0 = r2.cameraDevice     // Catch: java.lang.Throwable -> L38
            if (r0 == 0) goto Ld
            r0.close()     // Catch: java.lang.Throwable -> L38
        Ld:
            r0 = 0
            r1 = r0
            android.hardware.camera2.CameraDevice r1 = (android.hardware.camera2.CameraDevice) r1     // Catch: java.lang.Throwable -> L38
            r2.cameraDevice = r0     // Catch: java.lang.Throwable -> L38
            android.hardware.camera2.CameraCaptureSession r1 = r2.captureSession     // Catch: java.lang.Throwable -> L38
            if (r1 == 0) goto L1a
            r1.close()     // Catch: java.lang.Throwable -> L38
        L1a:
            r1 = r0
            android.hardware.camera2.CameraCaptureSession r1 = (android.hardware.camera2.CameraCaptureSession) r1     // Catch: java.lang.Throwable -> L38
            r2.captureSession = r0     // Catch: java.lang.Throwable -> L38
            r1 = r0
            vUK9P3.tDV4l9.w8di73.fjBtI0 r1 = (vUK9P3.tDV4l9.w8di73.fjBtI0) r1     // Catch: java.lang.Throwable -> L38
            r2.cameraAttributes = r0     // Catch: java.lang.Throwable -> L38
            android.media.ImageReader r1 = r2.imageReader     // Catch: java.lang.Throwable -> L38
            if (r1 == 0) goto L2b
            r1.close()     // Catch: java.lang.Throwable -> L38
        L2b:
            r1 = r0
            android.media.ImageReader r1 = (android.media.ImageReader) r1     // Catch: java.lang.Throwable -> L38
            r2.imageReader = r0     // Catch: java.lang.Throwable -> L38
            r0 = 0
            r2.previewStarted = r0     // Catch: java.lang.Throwable -> L38
            r2.onCameraClosed()     // Catch: java.lang.Throwable -> L38
            monitor-exit(r2)
            return
        L38:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L38
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.release():void");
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
    public synchronized void setFlash(vUK9P3.tDV4l9.dYbz07.tK9bD1 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            java.lang.String r0 = "flash"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0)     // Catch: java.lang.Throwable -> Lf
            r1.flash = r2     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r1)
            return
        Lf:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.setFlash(vUK9P3.tDV4l9.dYbz07.tK9bD1):void");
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
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r4, r0)     // Catch: java.lang.Throwable -> L1e
            int r0 = r4.getWidth()     // Catch: java.lang.Throwable -> L1e
            int r4 = r4.getHeight()     // Catch: java.lang.Throwable -> L1e
            r1 = 256(0x100, float:3.59E-43)
            r2 = 2
            android.media.ImageReader r4 = android.media.ImageReader.newInstance(r0, r4, r1, r2)     // Catch: java.lang.Throwable -> L1e
            r3.imageReader = r4     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r3)
            return
        L1e:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1e
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.setPhotoSize(vUK9P3.tDV4l9.dYbz07.ukEOb0):void");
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
            monitor-exit(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.setPreviewOrientation(int):void");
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
    public synchronized void setPreviewSize(vUK9P3.tDV4l9.dYbz07.ukEOb0 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            java.lang.String r0 = "size"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0)     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r1)
            return
        Ld:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.setPreviewSize(vUK9P3.tDV4l9.dYbz07.ukEOb0):void");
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
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r5, r0)     // Catch: java.lang.Throwable -> L2a
            android.hardware.camera2.CameraDevice r0 = r4.cameraDevice     // Catch: java.lang.Throwable -> L2a
            android.media.ImageReader r1 = r4.imageReader     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L28
            if (r1 == 0) goto L28
            android.view.Surface r2 = new android.view.Surface     // Catch: java.lang.Throwable -> L2a
            r2.<init>(r5)     // Catch: java.lang.Throwable -> L2a
            vUK9P3.tDV4l9.w8di73.eDbGV9 r5 = r4.getCameraHandler()     // Catch: java.lang.Throwable -> L2a
            android.os.Handler r5 = (android.os.Handler) r5     // Catch: java.lang.Throwable -> L2a
            vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399$lHnuY8$1 r3 = new vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399$lHnuY8$1     // Catch: java.lang.Throwable -> L2a
            r3.<init>(r4, r0, r2)     // Catch: java.lang.Throwable -> L2a
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3     // Catch: java.lang.Throwable -> L2a
            vUK9P3.tDV4l9.w8di73.u1vC89.nioWw9.bXAGM3.sbzj92(r0, r2, r1, r5, r3)     // Catch: java.lang.Throwable -> L2a
        L28:
            monitor-exit(r4)
            return
        L2a:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2a
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.startPreview(android.graphics.SurfaceTexture):void");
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
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            android.hardware.camera2.CameraCaptureSession r0 = r3.captureSession     // Catch: java.lang.Throwable -> L27
            r1 = 0
            r2 = r1
            android.hardware.camera2.CameraCaptureSession r2 = (android.hardware.camera2.CameraCaptureSession) r2     // Catch: java.lang.Throwable -> L27
            r3.captureSession = r1     // Catch: java.lang.Throwable -> L27
            if (r0 == 0) goto L22
            r0.stopRepeating()     // Catch: java.lang.Exception -> L19 java.lang.Throwable -> L1d
            r0.abortCaptures()     // Catch: java.lang.Exception -> L19 java.lang.Throwable -> L1d
            r0.close()     // Catch: java.lang.Exception -> L19 java.lang.Throwable -> L1d
        L19:
            r3.onPreviewStopped()     // Catch: java.lang.Throwable -> L27
            goto L22
        L1d:
            r0 = move-exception
            r3.onPreviewStopped()     // Catch: java.lang.Throwable -> L27
            throw r0     // Catch: java.lang.Throwable -> L27
        L22:
            r0 = 0
            r3.previewStarted = r0     // Catch: java.lang.Throwable -> L27
            monitor-exit(r3)
            return
        L27:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399.stopPreview():void");
    }
}
