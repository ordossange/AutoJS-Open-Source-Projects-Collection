package vUK9P3.tDV4l9;

import android.widget.FrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineDispatcher;
import vUK9P3.tDV4l9.dYbz07.tK9bD1;
import vUK9P3.tDV4l9.dYbz07.thAGC1;
import vUK9P3.tDV4l9.dYbz07.ukEOb0;
import vUK9P3.tDV4l9.w4IV24.roh6a5;
import vUK9P3.tDV4l9.w4IV24.sp1CH9;
import vUK9P3.tDV4l9.w8di73.fjBtI0;
import vUK9P3.tDV4l9.w8di73.lxpgy5;
import vUK9P3.tDV4l9.w8di73.rCbuf4;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 ~2\u00020\u00012\u00020\u0002:\n\u007f~\u0080\u0001\u0081\u0001\u0082\u0001\u0083\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u0012J\u000f\u0010\u001a\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u0012J\u0013\u0010\u001b\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0010J\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u0012J\r\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u0012J\u0015\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0013\u0010\"\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\"\u0010\u0010J\r\u0010#\u001a\u00020\f¢\u0006\u0004\b#\u0010\u0012J\u0013\u0010$\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b$\u0010\u0010R\u0018\u0010%\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010-\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u001e\u00100\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R*\u00104\u001a\u0002022\u0006\u00103\u001a\u0002028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0014\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010D\u001a\u00020=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010?\u001a\u0004\bE\u0010A\"\u0004\bF\u0010CR\"\u0010H\u001a\u00020G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010O\u001a\u00020N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010V\u001a\u00020U8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R$\u0010]\u001a\u0004\u0018\u00010\\8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010d\u001a\u00020c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\"\u0010j\u001a\u00020=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010?\u001a\u0004\bk\u0010A\"\u0004\bl\u0010CR\"\u0010m\u001a\u00020c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010e\u001a\u0004\bn\u0010g\"\u0004\bo\u0010iR\u001e\u0010p\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u00101R\"\u0010q\u001a\u00020c8F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010e\u001a\u0004\br\u0010g\"\u0004\bs\u0010iR\"\u0010u\u001a\u00020t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR\u0018\u0010|\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0084\u0001"}, d2 = {"LvUK9P3/tDV4l9/qlA5F8;", "Landroid/widget/FrameLayout;", "LvUK9P3/tDV4l9/w8di73/lxpgy5;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attributeSet", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "LvUK9P3/tDV4l9/qlA5F8$yaFw94;", "callback", "", "capturePhoto", "(LvUK9P3/tDV4l9/qlA5F8$yaFw94;)V", "closeCamera", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCameraClosed", "()V", "onCameraError", "LvUK9P3/tDV4l9/w8di73/fjBtI0;", "cameraAttributes", "onCameraOpened", "(LvUK9P3/tDV4l9/w8di73/fjBtI0;)V", "onPreviewError", "onPreviewStarted", "onPreviewStopped", "openCamera", "pause", "resume", "LvUK9P3/tDV4l9/dYbz07/thAGC1;", "facing", "start", "(LvUK9P3/tDV4l9/dYbz07/thAGC1;)V", "startPreview", "stop", "stopPreview", "attributes", "LvUK9P3/tDV4l9/w8di73/fjBtI0;", "LvUK9P3/tDV4l9/w8di73/rCbuf4;", "cameraApi", "LvUK9P3/tDV4l9/w8di73/rCbuf4;", "Lkotlinx/coroutines/CoroutineDispatcher;", "cameraDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "cameraFacing", "LvUK9P3/tDV4l9/dYbz07/thAGC1;", "Lkotlin/coroutines/Continuation;", "cameraOpenContinuation", "Lkotlin/coroutines/Continuation;", "LvUK9P3/tDV4l9/qlA5F8$bJpIw5;", "state", "cameraState", "LvUK9P3/tDV4l9/qlA5F8$bJpIw5;", "getCameraState", "()LvUK9P3/tDV4l9/qlA5F8$bJpIw5;", "setCameraState", "(LvUK9P3/tDV4l9/qlA5F8$bJpIw5;)V", "LvUK9P3/tDV4l9/w4IV24/roh6a5;", "cameraSurfaceView", "LvUK9P3/tDV4l9/w4IV24/roh6a5;", "", "captureOrientation", "I", "getCaptureOrientation", "()I", "setCaptureOrientation", "(I)V", "displayOrientation", "getDisplayOrientation", "setDisplayOrientation", "LvUK9P3/tDV4l9/dYbz07/tK9bD1;", "flash", "LvUK9P3/tDV4l9/dYbz07/tK9bD1;", "getFlash", "()LvUK9P3/tDV4l9/dYbz07/tK9bD1;", "setFlash", "(LvUK9P3/tDV4l9/dYbz07/tK9bD1;)V", "", "imageMegaPixels", "F", "getImageMegaPixels", "()F", "setImageMegaPixels", "(F)V", "LvUK9P3/tDV4l9/qlA5F8$whkJe1;", "lifecycleState", "LvUK9P3/tDV4l9/qlA5F8$whkJe1;", "getLifecycleState", "()LvUK9P3/tDV4l9/qlA5F8$whkJe1;", "setLifecycleState", "(LvUK9P3/tDV4l9/qlA5F8$whkJe1;)V", "LvUK9P3/tDV4l9/qlA5F8$sHXGh2;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "LvUK9P3/tDV4l9/qlA5F8$sHXGh2;", "getListener", "()LvUK9P3/tDV4l9/qlA5F8$sHXGh2;", "setListener", "(LvUK9P3/tDV4l9/qlA5F8$sHXGh2;)V", "LvUK9P3/tDV4l9/dYbz07/ukEOb0;", "photoSize", "LvUK9P3/tDV4l9/dYbz07/ukEOb0;", "getPhotoSize", "()LvUK9P3/tDV4l9/dYbz07/ukEOb0;", "setPhotoSize", "(LvUK9P3/tDV4l9/dYbz07/ukEOb0;)V", "previewOrientation", "getPreviewOrientation", "setPreviewOrientation", "previewSize", "getPreviewSize", "setPreviewSize", "previewStartContinuation", "surfaceSize", "getSurfaceSize", "setSurfaceSize", "LvUK9P3/tDV4l9/qlA5F8$olJcc2;", "surfaceState", "LvUK9P3/tDV4l9/qlA5F8$olJcc2;", "getSurfaceState", "()LvUK9P3/tDV4l9/qlA5F8$olJcc2;", "setSurfaceState", "(LvUK9P3/tDV4l9/qlA5F8$olJcc2;)V", "LvUK9P3/tDV4l9/w4IV24/sp1CH9;", "surfaceTexture", "LvUK9P3/tDV4l9/w4IV24/sp1CH9;", "zF51s4", "bJpIw5", "whkJe1", "sHXGh2", "yaFw94", "olJcc2", "camerakit_release"}, k = 1, mv = {1, 4, 0}, xi = 0)
public final class qlA5F8 extends FrameLayout implements lxpgy5 {
    public static final zF51s4 Companion;
    private static final boolean FORCE_DEPRECATED_API = false;
    private fjBtI0 attributes;
    private final rCbuf4 cameraApi;
    private final CoroutineDispatcher cameraDispatcher;
    private thAGC1 cameraFacing;
    private Continuation<? super Unit> cameraOpenContinuation;
    private bJpIw5 cameraState;
    private final roh6a5 cameraSurfaceView;
    private int captureOrientation;
    private int displayOrientation;
    private tK9bD1 flash;
    private float imageMegaPixels;
    private whkJe1 lifecycleState;
    private sHXGh2 listener;
    private ukEOb0 photoSize;
    private int previewOrientation;
    private ukEOb0 previewSize;
    private Continuation<? super Unit> previewStartContinuation;
    private ukEOb0 surfaceSize;
    private olJcc2 surfaceState;
    private sp1CH9 surfaceTexture;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"LvUK9P3/tDV4l9/qlA5F8$bJpIw5;", "", "<init>", "(Ljava/lang/String;I)V", "CAMERA_OPENING", "CAMERA_OPENED", "PREVIEW_STARTING", "PREVIEW_STARTED", "PREVIEW_STOPPING", "PREVIEW_STOPPED", "CAMERA_CLOSING", "CAMERA_CLOSED", "camerakit_release"}, k = 1, mv = {1, 4, 0}, xi = 0)
    public static final class bJpIw5 {
        private static final /* synthetic */ bJpIw5[] $VALUES;
        public static final bJpIw5 CAMERA_CLOSED;
        public static final bJpIw5 CAMERA_CLOSING;
        public static final bJpIw5 CAMERA_OPENED;
        public static final bJpIw5 CAMERA_OPENING;
        public static final bJpIw5 PREVIEW_STARTED;
        public static final bJpIw5 PREVIEW_STARTING;
        public static final bJpIw5 PREVIEW_STOPPED;
        public static final bJpIw5 PREVIEW_STOPPING;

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
                vUK9P3.tDV4l9.qlA5F8$bJpIw5 r0 = new vUK9P3.tDV4l9.qlA5F8$bJpIw5
                java.lang.String r1 = "nLQ"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 0
                r0.<init>(r1, r2)
                vUK9P3.tDV4l9.qlA5F8.bJpIw5.CAMERA_OPENING = r0
                vUK9P3.tDV4l9.qlA5F8$bJpIw5 r1 = new vUK9P3.tDV4l9.qlA5F8$bJpIw5
                java.lang.String r2 = "nLF"
                java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
                r3 = 1
                r1.<init>(r2, r3)
                vUK9P3.tDV4l9.qlA5F8.bJpIw5.CAMERA_OPENED = r1
                vUK9P3.tDV4l9.qlA5F8$bJpIw5 r2 = new vUK9P3.tDV4l9.qlA5F8$bJpIw5
                java.lang.String r3 = "nLP"
                java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
                r4 = 2
                r2.<init>(r3, r4)
                vUK9P3.tDV4l9.qlA5F8.bJpIw5.PREVIEW_STARTING = r2
                vUK9P3.tDV4l9.qlA5F8$bJpIw5 r3 = new vUK9P3.tDV4l9.qlA5F8$bJpIw5
                java.lang.String r4 = "nLB"
                java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
                r5 = 3
                r3.<init>(r4, r5)
                vUK9P3.tDV4l9.qlA5F8.bJpIw5.PREVIEW_STARTED = r3
                vUK9P3.tDV4l9.qlA5F8$bJpIw5 r4 = new vUK9P3.tDV4l9.qlA5F8$bJpIw5
                java.lang.String r5 = "nLj"
                java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
                r6 = 4
                r4.<init>(r5, r6)
                vUK9P3.tDV4l9.qlA5F8.bJpIw5.PREVIEW_STOPPING = r4
                vUK9P3.tDV4l9.qlA5F8$bJpIw5 r5 = new vUK9P3.tDV4l9.qlA5F8$bJpIw5
                java.lang.String r6 = "nLb"
                java.lang.String r6 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r6)
                r7 = 5
                r5.<init>(r6, r7)
                vUK9P3.tDV4l9.qlA5F8.bJpIw5.PREVIEW_STOPPED = r5
                vUK9P3.tDV4l9.qlA5F8$bJpIw5 r6 = new vUK9P3.tDV4l9.qlA5F8$bJpIw5
                java.lang.String r7 = "nLN"
                java.lang.String r7 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r7)
                r8 = 6
                r6.<init>(r7, r8)
                vUK9P3.tDV4l9.qlA5F8.bJpIw5.CAMERA_CLOSING = r6
                vUK9P3.tDV4l9.qlA5F8$bJpIw5 r7 = new vUK9P3.tDV4l9.qlA5F8$bJpIw5
                java.lang.String r8 = "nLns"
                java.lang.String r8 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r8)
                r9 = 7
                r7.<init>(r8, r9)
                vUK9P3.tDV4l9.qlA5F8.bJpIw5.CAMERA_CLOSED = r7
                vUK9P3.tDV4l9.qlA5F8$bJpIw5[] r0 = new vUK9P3.tDV4l9.qlA5F8.bJpIw5[]{r0, r1, r2, r3, r4, r5, r6, r7}
                vUK9P3.tDV4l9.qlA5F8.bJpIw5.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.bJpIw5.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        protected bJpIw5(java.lang.String r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.bJpIw5.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static vUK9P3.tDV4l9.qlA5F8.bJpIw5 valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<vUK9P3.tDV4l9.qlA5F8$bJpIw5> r0 = vUK9P3.tDV4l9.qlA5F8.bJpIw5.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                vUK9P3.tDV4l9.qlA5F8$bJpIw5 r1 = (vUK9P3.tDV4l9.qlA5F8.bJpIw5) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.bJpIw5.valueOf(java.lang.String):vUK9P3.tDV4l9.qlA5F8$bJpIw5");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static vUK9P3.tDV4l9.qlA5F8.bJpIw5[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.tDV4l9.qlA5F8$bJpIw5[] r0 = vUK9P3.tDV4l9.qlA5F8.bJpIw5.$VALUES
                java.lang.Object r0 = r0.clone()
                vUK9P3.tDV4l9.qlA5F8$bJpIw5[] r0 = (vUK9P3.tDV4l9.qlA5F8.bJpIw5[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.bJpIw5.values():vUK9P3.tDV4l9.qlA5F8$bJpIw5[]");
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
                vUK9P3.tDV4l9.qlA5F8$bJpIw5[] r0 = vUK9P3.tDV4l9.qlA5F8.bJpIw5.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                vUK9P3.tDV4l9.qlA5F8.n2cJZ8.$EnumSwitchMapping$0 = r0
                vUK9P3.tDV4l9.qlA5F8$bJpIw5 r1 = vUK9P3.tDV4l9.qlA5F8.bJpIw5.CAMERA_OPENED
                int r1 = r1.ordinal()
                r2 = 1
                r0[r1] = r2
                vUK9P3.tDV4l9.qlA5F8$bJpIw5 r1 = vUK9P3.tDV4l9.qlA5F8.bJpIw5.PREVIEW_STARTED
                int r1 = r1.ordinal()
                r3 = 2
                r0[r1] = r3
                vUK9P3.tDV4l9.qlA5F8$bJpIw5 r1 = vUK9P3.tDV4l9.qlA5F8.bJpIw5.PREVIEW_STOPPED
                int r1 = r1.ordinal()
                r4 = 3
                r0[r1] = r4
                vUK9P3.tDV4l9.qlA5F8$bJpIw5 r1 = vUK9P3.tDV4l9.qlA5F8.bJpIw5.CAMERA_CLOSING
                int r1 = r1.ordinal()
                r4 = 4
                r0[r1] = r4
                vUK9P3.tDV4l9.dYbz07.thAGC1[] r0 = vUK9P3.tDV4l9.dYbz07.thAGC1.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                vUK9P3.tDV4l9.qlA5F8.n2cJZ8.$EnumSwitchMapping$1 = r0
                vUK9P3.tDV4l9.dYbz07.thAGC1 r1 = vUK9P3.tDV4l9.dYbz07.thAGC1.BACK
                int r1 = r1.ordinal()
                r0[r1] = r2
                vUK9P3.tDV4l9.dYbz07.thAGC1 r1 = vUK9P3.tDV4l9.dYbz07.thAGC1.FRONT
                int r1 = r1.ordinal()
                r0[r1] = r3
                vUK9P3.tDV4l9.dYbz07.thAGC1[] r0 = vUK9P3.tDV4l9.dYbz07.thAGC1.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                vUK9P3.tDV4l9.qlA5F8.n2cJZ8.$EnumSwitchMapping$2 = r0
                vUK9P3.tDV4l9.dYbz07.thAGC1 r1 = vUK9P3.tDV4l9.dYbz07.thAGC1.BACK
                int r1 = r1.ordinal()
                r0[r1] = r2
                vUK9P3.tDV4l9.dYbz07.thAGC1 r1 = vUK9P3.tDV4l9.dYbz07.thAGC1.FRONT
                int r1 = r1.ordinal()
                r0[r1] = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.n2cJZ8.<clinit>():void");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"LvUK9P3/tDV4l9/qlA5F8$olJcc2;", "", "<init>", "(Ljava/lang/String;I)V", "SURFACE_AVAILABLE", "SURFACE_WAITING", "camerakit_release"}, k = 1, mv = {1, 4, 0}, xi = 0)
    public static final class olJcc2 {
        private static final /* synthetic */ olJcc2[] $VALUES;
        public static final olJcc2 SURFACE_AVAILABLE;
        public static final olJcc2 SURFACE_WAITING;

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
                vUK9P3.tDV4l9.qlA5F8$olJcc2 r0 = new vUK9P3.tDV4l9.qlA5F8$olJcc2
                java.lang.String r1 = "nLk"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 0
                r0.<init>(r1, r2)
                vUK9P3.tDV4l9.qlA5F8.olJcc2.SURFACE_AVAILABLE = r0
                vUK9P3.tDV4l9.qlA5F8$olJcc2 r1 = new vUK9P3.tDV4l9.qlA5F8$olJcc2
                java.lang.String r2 = "nLg"
                java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
                r3 = 1
                r1.<init>(r2, r3)
                vUK9P3.tDV4l9.qlA5F8.olJcc2.SURFACE_WAITING = r1
                vUK9P3.tDV4l9.qlA5F8$olJcc2[] r0 = new vUK9P3.tDV4l9.qlA5F8.olJcc2[]{r0, r1}
                vUK9P3.tDV4l9.qlA5F8.olJcc2.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.olJcc2.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        protected olJcc2(java.lang.String r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.olJcc2.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static vUK9P3.tDV4l9.qlA5F8.olJcc2 valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<vUK9P3.tDV4l9.qlA5F8$olJcc2> r0 = vUK9P3.tDV4l9.qlA5F8.olJcc2.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                vUK9P3.tDV4l9.qlA5F8$olJcc2 r1 = (vUK9P3.tDV4l9.qlA5F8.olJcc2) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.olJcc2.valueOf(java.lang.String):vUK9P3.tDV4l9.qlA5F8$olJcc2");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static vUK9P3.tDV4l9.qlA5F8.olJcc2[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.tDV4l9.qlA5F8$olJcc2[] r0 = vUK9P3.tDV4l9.qlA5F8.olJcc2.$VALUES
                java.lang.Object r0 = r0.clone()
                vUK9P3.tDV4l9.qlA5F8$olJcc2[] r0 = (vUK9P3.tDV4l9.qlA5F8.olJcc2[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.olJcc2.values():vUK9P3.tDV4l9.qlA5F8$olJcc2[]");
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"LvUK9P3/tDV4l9/qlA5F8$sHXGh2;", "", "", "onCameraClosed", "()V", "onCameraOpened", "onPreviewStarted", "onPreviewStopped", "camerakit_release"}, k = 1, mv = {1, 4, 0}, xi = 0)
    public interface sHXGh2 {
        void onCameraClosed();

        void onCameraOpened();

        void onPreviewStarted();

        void onPreviewStopped();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"LvUK9P3/tDV4l9/qlA5F8$whkJe1;", "", "<init>", "(Ljava/lang/String;I)V", "STARTED", "RESUMED", "PAUSED", "STOPPED", "camerakit_release"}, k = 1, mv = {1, 4, 0}, xi = 0)
    public static final class whkJe1 {
        private static final /* synthetic */ whkJe1[] $VALUES;
        public static final whkJe1 PAUSED;
        public static final whkJe1 RESUMED;
        public static final whkJe1 STARTED;
        public static final whkJe1 STOPPED;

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
                vUK9P3.tDV4l9.qlA5F8$whkJe1 r0 = new vUK9P3.tDV4l9.qlA5F8$whkJe1
                java.lang.String r1 = "nLu"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 0
                r0.<init>(r1, r2)
                vUK9P3.tDV4l9.qlA5F8.whkJe1.STARTED = r0
                vUK9P3.tDV4l9.qlA5F8$whkJe1 r1 = new vUK9P3.tDV4l9.qlA5F8$whkJe1
                java.lang.String r2 = "nLc"
                java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
                r3 = 1
                r1.<init>(r2, r3)
                vUK9P3.tDV4l9.qlA5F8.whkJe1.RESUMED = r1
                vUK9P3.tDV4l9.qlA5F8$whkJe1 r2 = new vUK9P3.tDV4l9.qlA5F8$whkJe1
                java.lang.String r3 = "nLO"
                java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
                r4 = 2
                r2.<init>(r3, r4)
                vUK9P3.tDV4l9.qlA5F8.whkJe1.PAUSED = r2
                vUK9P3.tDV4l9.qlA5F8$whkJe1 r3 = new vUK9P3.tDV4l9.qlA5F8$whkJe1
                java.lang.String r4 = "nLo"
                java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
                r5 = 3
                r3.<init>(r4, r5)
                vUK9P3.tDV4l9.qlA5F8.whkJe1.STOPPED = r3
                vUK9P3.tDV4l9.qlA5F8$whkJe1[] r0 = new vUK9P3.tDV4l9.qlA5F8.whkJe1[]{r0, r1, r2, r3}
                vUK9P3.tDV4l9.qlA5F8.whkJe1.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.whkJe1.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        protected whkJe1(java.lang.String r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.whkJe1.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static vUK9P3.tDV4l9.qlA5F8.whkJe1 valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<vUK9P3.tDV4l9.qlA5F8$whkJe1> r0 = vUK9P3.tDV4l9.qlA5F8.whkJe1.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                vUK9P3.tDV4l9.qlA5F8$whkJe1 r1 = (vUK9P3.tDV4l9.qlA5F8.whkJe1) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.whkJe1.valueOf(java.lang.String):vUK9P3.tDV4l9.qlA5F8$whkJe1");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static vUK9P3.tDV4l9.qlA5F8.whkJe1[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.tDV4l9.qlA5F8$whkJe1[] r0 = vUK9P3.tDV4l9.qlA5F8.whkJe1.$VALUES
                java.lang.Object r0 = r0.clone()
                vUK9P3.tDV4l9.qlA5F8$whkJe1[] r0 = (vUK9P3.tDV4l9.qlA5F8.whkJe1[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.whkJe1.values():vUK9P3.tDV4l9.qlA5F8$whkJe1[]");
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LvUK9P3/tDV4l9/qlA5F8$yaFw94;", "", "", "jpeg", "", "onCapture", "([B)V", "camerakit_release"}, k = 1, mv = {1, 4, 0}, xi = 0)
    public interface yaFw94 {
        void onCapture(byte[] jpeg);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LvUK9P3/tDV4l9/qlA5F8$zF51s4;", "", "<init>", "()V", "", "FORCE_DEPRECATED_API", "Z", "camerakit_release"}, k = 1, mv = {1, 4, 0}, xi = 0)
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.zF51s4.<init>():void");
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.zF51s4.<init>(kotlin.jvm.internal.DefaultConstructorMarker):void");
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
            vUK9P3.tDV4l9.qlA5F8$zF51s4 r0 = new vUK9P3.tDV4l9.qlA5F8$zF51s4
            r1 = 0
            r0.<init>(r1)
            vUK9P3.tDV4l9.qlA5F8.Companion = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public qlA5F8(android.content.Context r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nLn"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r6, r0)
            r5.<init>(r6)
            vUK9P3.tDV4l9.qlA5F8$whkJe1 r6 = vUK9P3.tDV4l9.qlA5F8.whkJe1.STOPPED
            r5.lifecycleState = r6
            vUK9P3.tDV4l9.qlA5F8$olJcc2 r6 = vUK9P3.tDV4l9.qlA5F8.olJcc2.SURFACE_WAITING
            r5.surfaceState = r6
            vUK9P3.tDV4l9.qlA5F8$bJpIw5 r6 = vUK9P3.tDV4l9.qlA5F8.bJpIw5.CAMERA_CLOSED
            r5.cameraState = r6
            vUK9P3.tDV4l9.dYbz07.ukEOb0 r6 = new vUK9P3.tDV4l9.dYbz07.ukEOb0
            r1 = 0
            r6.<init>(r1, r1)
            r5.previewSize = r6
            vUK9P3.tDV4l9.dYbz07.ukEOb0 r6 = new vUK9P3.tDV4l9.dYbz07.ukEOb0
            r6.<init>(r1, r1)
            r5.surfaceSize = r6
            vUK9P3.tDV4l9.dYbz07.ukEOb0 r6 = new vUK9P3.tDV4l9.dYbz07.ukEOb0
            r6.<init>(r1, r1)
            r5.photoSize = r6
            vUK9P3.tDV4l9.dYbz07.tK9bD1 r6 = vUK9P3.tDV4l9.dYbz07.tK9bD1.OFF
            r5.flash = r6
            r6 = 1073741824(0x40000000, float:2.0)
            r5.imageMegaPixels = r6
            vUK9P3.tDV4l9.dYbz07.thAGC1 r6 = vUK9P3.tDV4l9.dYbz07.thAGC1.BACK
            r5.cameraFacing = r6
            vUK9P3.tDV4l9.w4IV24.roh6a5 r6 = new vUK9P3.tDV4l9.w4IV24.roh6a5
            android.content.Context r1 = r5.getContext()
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            r6.<init>(r1)
            r5.cameraSurfaceView = r6
            java.lang.String r1 = "nLD"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            kotlinx.coroutines.ExecutorCoroutineDispatcher r1 = kotlinx.coroutines.ThreadPoolDispatcherKt.newSingleThreadContext(r1)
            kotlinx.coroutines.CoroutineDispatcher r1 = (kotlinx.coroutines.CoroutineDispatcher) r1
            r5.cameraDispatcher = r1
            vUK9P3.tDV4l9.w8di73.efSdt7 r1 = new vUK9P3.tDV4l9.w8di73.efSdt7
            vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399 r2 = new vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399
            r3 = r5
            vUK9P3.tDV4l9.w8di73.lxpgy5 r3 = (vUK9P3.tDV4l9.w8di73.lxpgy5) r3
            android.content.Context r4 = r5.getContext()
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r4, r0)
            r2.<init>(r3, r4)
            vUK9P3.tDV4l9.w8di73.rCbuf4 r2 = (vUK9P3.tDV4l9.w8di73.rCbuf4) r2
            r1.<init>(r2)
            vUK9P3.tDV4l9.w8di73.rCbuf4 r1 = (vUK9P3.tDV4l9.w8di73.rCbuf4) r1
            r5.cameraApi = r1
            android.content.Context r0 = r5.getContext()
            java.lang.String r1 = "nL7"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.Object r0 = r0.getSystemService(r1)
            if (r0 == 0) goto Lac
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            android.view.Display r0 = r0.getDefaultDisplay()
            java.lang.String r1 = "nL8"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1)
            int r0 = r0.getRotation()
            int r0 = r0 * 90
            r5.displayOrientation = r0
            vUK9P3.tDV4l9.qlA5F8$1 r0 = new vUK9P3.tDV4l9.qlA5F8$1
            r0.<init>(r5)
            vUK9P3.tDV4l9.w4IV24.xBOZY7 r0 = (vUK9P3.tDV4l9.w4IV24.xBOZY7) r0
            r6.setCameraSurfaceTextureListener(r0)
            android.view.View r6 = (android.view.View) r6
            r5.addView(r6)
            return
        Lac:
            kotlin.TypeCastException r6 = new kotlin.TypeCastException
            java.lang.String r0 = "nLe"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public qlA5F8(android.content.Context r5, android.util.AttributeSet r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nLm"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r5, r0)
            java.lang.String r1 = "nLI"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r6, r1)
            r4.<init>(r5, r6)
            vUK9P3.tDV4l9.qlA5F8$whkJe1 r5 = vUK9P3.tDV4l9.qlA5F8.whkJe1.STOPPED
            r4.lifecycleState = r5
            vUK9P3.tDV4l9.qlA5F8$olJcc2 r5 = vUK9P3.tDV4l9.qlA5F8.olJcc2.SURFACE_WAITING
            r4.surfaceState = r5
            vUK9P3.tDV4l9.qlA5F8$bJpIw5 r5 = vUK9P3.tDV4l9.qlA5F8.bJpIw5.CAMERA_CLOSED
            r4.cameraState = r5
            vUK9P3.tDV4l9.dYbz07.ukEOb0 r5 = new vUK9P3.tDV4l9.dYbz07.ukEOb0
            r6 = 0
            r5.<init>(r6, r6)
            r4.previewSize = r5
            vUK9P3.tDV4l9.dYbz07.ukEOb0 r5 = new vUK9P3.tDV4l9.dYbz07.ukEOb0
            r5.<init>(r6, r6)
            r4.surfaceSize = r5
            vUK9P3.tDV4l9.dYbz07.ukEOb0 r5 = new vUK9P3.tDV4l9.dYbz07.ukEOb0
            r5.<init>(r6, r6)
            r4.photoSize = r5
            vUK9P3.tDV4l9.dYbz07.tK9bD1 r5 = vUK9P3.tDV4l9.dYbz07.tK9bD1.OFF
            r4.flash = r5
            r5 = 1073741824(0x40000000, float:2.0)
            r4.imageMegaPixels = r5
            vUK9P3.tDV4l9.dYbz07.thAGC1 r5 = vUK9P3.tDV4l9.dYbz07.thAGC1.BACK
            r4.cameraFacing = r5
            vUK9P3.tDV4l9.w4IV24.roh6a5 r5 = new vUK9P3.tDV4l9.w4IV24.roh6a5
            android.content.Context r6 = r4.getContext()
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r6, r0)
            r5.<init>(r6)
            r4.cameraSurfaceView = r5
            java.lang.String r6 = "nL0"
            java.lang.String r6 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r6)
            kotlinx.coroutines.ExecutorCoroutineDispatcher r6 = kotlinx.coroutines.ThreadPoolDispatcherKt.newSingleThreadContext(r6)
            kotlinx.coroutines.CoroutineDispatcher r6 = (kotlinx.coroutines.CoroutineDispatcher) r6
            r4.cameraDispatcher = r6
            vUK9P3.tDV4l9.w8di73.efSdt7 r6 = new vUK9P3.tDV4l9.w8di73.efSdt7
            vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399 r1 = new vUK9P3.tDV4l9.w8di73.u1vC89.ozQ399
            r2 = r4
            vUK9P3.tDV4l9.w8di73.lxpgy5 r2 = (vUK9P3.tDV4l9.w8di73.lxpgy5) r2
            android.content.Context r3 = r4.getContext()
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, r0)
            r1.<init>(r2, r3)
            vUK9P3.tDV4l9.w8di73.rCbuf4 r1 = (vUK9P3.tDV4l9.w8di73.rCbuf4) r1
            r6.<init>(r1)
            vUK9P3.tDV4l9.w8di73.rCbuf4 r6 = (vUK9P3.tDV4l9.w8di73.rCbuf4) r6
            r4.cameraApi = r6
            android.content.Context r6 = r4.getContext()
            java.lang.String r0 = "nLL"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.Object r6 = r6.getSystemService(r0)
            if (r6 == 0) goto Lb5
            android.view.WindowManager r6 = (android.view.WindowManager) r6
            android.view.Display r6 = r6.getDefaultDisplay()
            java.lang.String r0 = "nLt"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r6, r0)
            int r6 = r6.getRotation()
            int r6 = r6 * 90
            r4.displayOrientation = r6
            vUK9P3.tDV4l9.qlA5F8$1 r6 = new vUK9P3.tDV4l9.qlA5F8$1
            r6.<init>(r4)
            vUK9P3.tDV4l9.w4IV24.xBOZY7 r6 = (vUK9P3.tDV4l9.w4IV24.xBOZY7) r6
            r5.setCameraSurfaceTextureListener(r6)
            android.view.View r5 = (android.view.View) r5
            r4.addView(r5)
            return
        Lb5:
            kotlin.TypeCastException r5 = new kotlin.TypeCastException
            java.lang.String r6 = "nLx"
            java.lang.String r6 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r6)
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ vUK9P3.tDV4l9.w8di73.rCbuf4 uMgWR6$b8MGI3$p(vUK9P3.tDV4l9.qlA5F8 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.w8di73.rCbuf4 r1 = r1.cameraApi
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.uMgWR6$b8MGI3$p(vUK9P3.tDV4l9.qlA5F8):vUK9P3.tDV4l9.w8di73.rCbuf4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ vUK9P3.tDV4l9.dYbz07.thAGC1 uMgWR6$bJMf70$p(vUK9P3.tDV4l9.qlA5F8 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.dYbz07.thAGC1 r1 = r1.cameraFacing
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.uMgWR6$bJMf70$p(vUK9P3.tDV4l9.qlA5F8):vUK9P3.tDV4l9.dYbz07.thAGC1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ vUK9P3.tDV4l9.w8di73.fjBtI0 uMgWR6$cHBYO4$p(vUK9P3.tDV4l9.qlA5F8 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.w8di73.fjBtI0 r1 = r1.attributes
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.uMgWR6$cHBYO4$p(vUK9P3.tDV4l9.qlA5F8):vUK9P3.tDV4l9.w8di73.fjBtI0");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ void uMgWR6$eTLlv2$p(vUK9P3.tDV4l9.qlA5F8 r1, kotlin.coroutines.Continuation r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.previewStartContinuation = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.uMgWR6$eTLlv2$p(vUK9P3.tDV4l9.qlA5F8, kotlin.coroutines.Continuation):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ void uMgWR6$gznKA5$p(vUK9P3.tDV4l9.qlA5F8 r1, vUK9P3.tDV4l9.dYbz07.thAGC1 r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.cameraFacing = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.uMgWR6$gznKA5$p(vUK9P3.tDV4l9.qlA5F8, vUK9P3.tDV4l9.dYbz07.thAGC1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ kotlin.coroutines.Continuation uMgWR6$oUh6R3$p(vUK9P3.tDV4l9.qlA5F8 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlin.coroutines.Continuation<? super kotlin.Unit> r1 = r1.cameraOpenContinuation
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.uMgWR6$oUh6R3$p(vUK9P3.tDV4l9.qlA5F8):kotlin.coroutines.Continuation");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ vUK9P3.tDV4l9.w4IV24.sp1CH9 uMgWR6$rfb1d4$p(vUK9P3.tDV4l9.qlA5F8 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.w4IV24.sp1CH9 r1 = r1.surfaceTexture
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.uMgWR6$rfb1d4$p(vUK9P3.tDV4l9.qlA5F8):vUK9P3.tDV4l9.w4IV24.sp1CH9");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ void uMgWR6$rlnJC0$p(vUK9P3.tDV4l9.qlA5F8 r1, vUK9P3.tDV4l9.w4IV24.sp1CH9 r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.surfaceTexture = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.uMgWR6$rlnJC0$p(vUK9P3.tDV4l9.qlA5F8, vUK9P3.tDV4l9.w4IV24.sp1CH9):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ kotlin.coroutines.Continuation uMgWR6$y2PJ34$p(vUK9P3.tDV4l9.qlA5F8 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlin.coroutines.Continuation<? super kotlin.Unit> r1 = r1.previewStartContinuation
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.uMgWR6$y2PJ34$p(vUK9P3.tDV4l9.qlA5F8):kotlin.coroutines.Continuation");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ void uMgWR6$yA2bH7$p(vUK9P3.tDV4l9.qlA5F8 r1, vUK9P3.tDV4l9.w8di73.fjBtI0 r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.attributes = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.uMgWR6$yA2bH7$p(vUK9P3.tDV4l9.qlA5F8, vUK9P3.tDV4l9.w8di73.fjBtI0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ void uMgWR6$yA3Bp3$p(vUK9P3.tDV4l9.qlA5F8 r1, kotlin.coroutines.Continuation r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.cameraOpenContinuation = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.uMgWR6$yA3Bp3$p(vUK9P3.tDV4l9.qlA5F8, kotlin.coroutines.Continuation):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void capturePhoto(vUK9P3.tDV4l9.qlA5F8.yaFw94 r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nL2"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r8, r0)
            kotlinx.coroutines.GlobalScope r0 = kotlinx.coroutines.GlobalScope.INSTANCE
            r1 = r0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlinx.coroutines.CoroutineDispatcher r0 = r7.cameraDispatcher
            r2 = r0
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
            vUK9P3.tDV4l9.qlA5F8$vf3Um5$1 r0 = new vUK9P3.tDV4l9.qlA5F8$vf3Um5$1
            r3 = 0
            r0.<init>(r7, r8, r3)
            r4 = r0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 2
            r6 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.capturePhoto(vUK9P3.tDV4l9.qlA5F8$yaFw94):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final /* synthetic */ java.lang.Object closeCamera(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlin.coroutines.SafeContinuation r0 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r5)
            r0.<init>(r1)
            r1 = r0
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            vUK9P3.tDV4l9.qlA5F8$bJpIw5 r2 = vUK9P3.tDV4l9.qlA5F8.bJpIw5.CAMERA_CLOSING
            r4.setCameraState(r2)
            vUK9P3.tDV4l9.w8di73.rCbuf4 r2 = uMgWR6$b8MGI3$p(r4)
            r2.release()
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            kotlin.Result$Companion r3 = kotlin.Result.INSTANCE
            java.lang.Object r2 = kotlin.Result.m120constructorimpl(r2)
            r1.resumeWith(r2)
            java.lang.Object r0 = r0.getOrThrow()
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto L35
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r5)
        L35:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.closeCamera(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final vUK9P3.tDV4l9.qlA5F8.bJpIw5 getCameraState() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.qlA5F8$bJpIw5 r0 = r1.cameraState
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.getCameraState():vUK9P3.tDV4l9.qlA5F8$bJpIw5");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final int getCaptureOrientation() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.captureOrientation
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.getCaptureOrientation():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final int getDisplayOrientation() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.displayOrientation
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.getDisplayOrientation():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final vUK9P3.tDV4l9.dYbz07.tK9bD1 getFlash() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.dYbz07.tK9bD1 r0 = r1.flash
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.getFlash():vUK9P3.tDV4l9.dYbz07.tK9bD1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final float getImageMegaPixels() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.imageMegaPixels
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.getImageMegaPixels():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final vUK9P3.tDV4l9.qlA5F8.whkJe1 getLifecycleState() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.qlA5F8$whkJe1 r0 = r1.lifecycleState
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.getLifecycleState():vUK9P3.tDV4l9.qlA5F8$whkJe1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final vUK9P3.tDV4l9.qlA5F8.sHXGh2 getListener() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.qlA5F8$sHXGh2 r0 = r1.listener
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.getListener():vUK9P3.tDV4l9.qlA5F8$sHXGh2");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final vUK9P3.tDV4l9.dYbz07.ukEOb0 getPhotoSize() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.dYbz07.ukEOb0 r0 = r1.photoSize
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.getPhotoSize():vUK9P3.tDV4l9.dYbz07.ukEOb0");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final int getPreviewOrientation() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.previewOrientation
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.getPreviewOrientation():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final vUK9P3.tDV4l9.dYbz07.ukEOb0 getPreviewSize() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.dYbz07.ukEOb0 r0 = r1.previewSize
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.getPreviewSize():vUK9P3.tDV4l9.dYbz07.ukEOb0");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final vUK9P3.tDV4l9.dYbz07.ukEOb0 getSurfaceSize() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.w4IV24.sp1CH9 r0 = r1.surfaceTexture
            if (r0 == 0) goto L10
            vUK9P3.tDV4l9.dYbz07.ukEOb0 r0 = r0.getSize()
            if (r0 == 0) goto L10
            goto L12
        L10:
            vUK9P3.tDV4l9.dYbz07.ukEOb0 r0 = r1.surfaceSize
        L12:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.getSurfaceSize():vUK9P3.tDV4l9.dYbz07.ukEOb0");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final vUK9P3.tDV4l9.qlA5F8.olJcc2 getSurfaceState() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.qlA5F8$olJcc2 r0 = r1.surfaceState
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.getSurfaceState():vUK9P3.tDV4l9.qlA5F8$olJcc2");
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
            vUK9P3.tDV4l9.qlA5F8$bJpIw5 r0 = vUK9P3.tDV4l9.qlA5F8.bJpIw5.CAMERA_CLOSED
            r1.setCameraState(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.onCameraClosed():void");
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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.onCameraError():void");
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
    public void onCameraOpened(vUK9P3.tDV4l9.w8di73.fjBtI0 r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nLT"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r3, r0)
            vUK9P3.tDV4l9.qlA5F8$bJpIw5 r0 = vUK9P3.tDV4l9.qlA5F8.bJpIw5.CAMERA_OPENED
            r2.setCameraState(r0)
            r2.attributes = r3
            kotlin.coroutines.Continuation<? super kotlin.Unit> r3 = r2.cameraOpenContinuation
            if (r3 == 0) goto L24
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE
            java.lang.Object r0 = kotlin.Result.m120constructorimpl(r0)
            r3.resumeWith(r0)
        L24:
            r3 = 0
            r0 = r3
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            r2.cameraOpenContinuation = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.onCameraOpened(vUK9P3.tDV4l9.w8di73.fjBtI0):void");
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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.onPreviewError():void");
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
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tDV4l9.qlA5F8$bJpIw5 r0 = vUK9P3.tDV4l9.qlA5F8.bJpIw5.PREVIEW_STARTED
            r3.setCameraState(r0)
            kotlin.coroutines.Continuation<? super kotlin.Unit> r0 = r3.previewStartContinuation
            if (r0 == 0) goto L19
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            kotlin.Result$Companion r2 = kotlin.Result.INSTANCE
            java.lang.Object r1 = kotlin.Result.m120constructorimpl(r1)
            r0.resumeWith(r1)
        L19:
            r0 = 0
            r1 = r0
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r3.previewStartContinuation = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.onPreviewStarted():void");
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
            vUK9P3.tDV4l9.qlA5F8$bJpIw5 r0 = vUK9P3.tDV4l9.qlA5F8.bJpIw5.PREVIEW_STOPPED
            r1.setCameraState(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.onPreviewStopped():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final /* synthetic */ java.lang.Object openCamera(kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlin.coroutines.SafeContinuation r0 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r4)
            r0.<init>(r1)
            r1 = r0
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            uMgWR6$yA3Bp3$p(r3, r1)
            vUK9P3.tDV4l9.qlA5F8$bJpIw5 r1 = vUK9P3.tDV4l9.qlA5F8.bJpIw5.CAMERA_OPENING
            r3.setCameraState(r1)
            vUK9P3.tDV4l9.w8di73.rCbuf4 r1 = uMgWR6$b8MGI3$p(r3)
            vUK9P3.tDV4l9.dYbz07.thAGC1 r2 = uMgWR6$bJMf70$p(r3)
            r1.open(r2)
            java.lang.Object r0 = r0.getOrThrow()
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto L31
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r4)
        L31:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.openCamera(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void pause() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlinx.coroutines.GlobalScope r0 = kotlinx.coroutines.GlobalScope.INSTANCE
            r1 = r0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlinx.coroutines.CoroutineDispatcher r0 = r7.cameraDispatcher
            r2 = r0
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
            vUK9P3.tDV4l9.qlA5F8$fzwNo7$1 r0 = new vUK9P3.tDV4l9.qlA5F8$fzwNo7$1
            r3 = 0
            r0.<init>(r7, r3)
            r4 = r0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 2
            r6 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.pause():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void resume() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlinx.coroutines.GlobalScope r0 = kotlinx.coroutines.GlobalScope.INSTANCE
            r1 = r0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlinx.coroutines.CoroutineDispatcher r0 = r7.cameraDispatcher
            r2 = r0
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
            vUK9P3.tDV4l9.qlA5F8$kcaPI4$1 r0 = new vUK9P3.tDV4l9.qlA5F8$kcaPI4$1
            r3 = 0
            r0.<init>(r7, r3)
            r4 = r0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 2
            r6 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.resume():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void setCameraState(vUK9P3.tDV4l9.qlA5F8.bJpIw5 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nLY"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0)
            r1.cameraState = r2
            int[] r0 = vUK9P3.tDV4l9.qlA5F8.n2cJZ8.$EnumSwitchMapping$0
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            if (r2 == r0) goto L3d
            r0 = 2
            if (r2 == r0) goto L35
            r0 = 3
            if (r2 == r0) goto L2d
            r0 = 4
            if (r2 == r0) goto L25
            goto L44
        L25:
            vUK9P3.tDV4l9.qlA5F8$sHXGh2 r2 = r1.listener
            if (r2 == 0) goto L44
            r2.onCameraClosed()
            goto L44
        L2d:
            vUK9P3.tDV4l9.qlA5F8$sHXGh2 r2 = r1.listener
            if (r2 == 0) goto L44
            r2.onPreviewStopped()
            goto L44
        L35:
            vUK9P3.tDV4l9.qlA5F8$sHXGh2 r2 = r1.listener
            if (r2 == 0) goto L44
            r2.onPreviewStarted()
            goto L44
        L3d:
            vUK9P3.tDV4l9.qlA5F8$sHXGh2 r2 = r1.listener
            if (r2 == 0) goto L44
            r2.onCameraOpened()
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.setCameraState(vUK9P3.tDV4l9.qlA5F8$bJpIw5):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void setCaptureOrientation(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.captureOrientation = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.setCaptureOrientation(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void setDisplayOrientation(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.displayOrientation = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.setDisplayOrientation(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void setFlash(vUK9P3.tDV4l9.dYbz07.tK9bD1 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nLE"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0)
            r1.flash = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.setFlash(vUK9P3.tDV4l9.dYbz07.tK9bD1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void setImageMegaPixels(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.imageMegaPixels = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.setImageMegaPixels(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void setLifecycleState(vUK9P3.tDV4l9.qlA5F8.whkJe1 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nLA"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0)
            r1.lifecycleState = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.setLifecycleState(vUK9P3.tDV4l9.qlA5F8$whkJe1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void setListener(vUK9P3.tDV4l9.qlA5F8.sHXGh2 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.listener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.setListener(vUK9P3.tDV4l9.qlA5F8$sHXGh2):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void setPhotoSize(vUK9P3.tDV4l9.dYbz07.ukEOb0 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nL6"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0)
            r1.photoSize = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.setPhotoSize(vUK9P3.tDV4l9.dYbz07.ukEOb0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void setPreviewOrientation(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.previewOrientation = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.setPreviewOrientation(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void setPreviewSize(vUK9P3.tDV4l9.dYbz07.ukEOb0 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nL5"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0)
            r1.previewSize = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.setPreviewSize(vUK9P3.tDV4l9.dYbz07.ukEOb0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void setSurfaceSize(vUK9P3.tDV4l9.dYbz07.ukEOb0 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nL9"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0)
            r1.surfaceSize = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.setSurfaceSize(vUK9P3.tDV4l9.dYbz07.ukEOb0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void setSurfaceState(vUK9P3.tDV4l9.qlA5F8.olJcc2 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nLr"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0)
            r1.surfaceState = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.setSurfaceState(vUK9P3.tDV4l9.qlA5F8$olJcc2):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void start(vUK9P3.tDV4l9.dYbz07.thAGC1 r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nLX"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r8, r0)
            kotlinx.coroutines.GlobalScope r0 = kotlinx.coroutines.GlobalScope.INSTANCE
            r1 = r0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlinx.coroutines.CoroutineDispatcher r0 = r7.cameraDispatcher
            r2 = r0
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
            vUK9P3.tDV4l9.qlA5F8$rt1IF0$1 r0 = new vUK9P3.tDV4l9.qlA5F8$rt1IF0$1
            r3 = 0
            r0.<init>(r7, r8, r3)
            r4 = r0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 2
            r6 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.start(vUK9P3.tDV4l9.dYbz07.thAGC1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final /* synthetic */ java.lang.Object startPreview(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.startPreview(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void stop() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlinx.coroutines.GlobalScope r0 = kotlinx.coroutines.GlobalScope.INSTANCE
            r1 = r0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlinx.coroutines.CoroutineDispatcher r0 = r7.cameraDispatcher
            r2 = r0
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
            vUK9P3.tDV4l9.qlA5F8$tyQD54$1 r0 = new vUK9P3.tDV4l9.qlA5F8$tyQD54$1
            r3 = 0
            r0.<init>(r7, r3)
            r4 = r0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 2
            r6 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.stop():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final /* synthetic */ java.lang.Object stopPreview(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlin.coroutines.SafeContinuation r0 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r5)
            r0.<init>(r1)
            r1 = r0
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            vUK9P3.tDV4l9.qlA5F8$bJpIw5 r2 = vUK9P3.tDV4l9.qlA5F8.bJpIw5.PREVIEW_STOPPING
            r4.setCameraState(r2)
            vUK9P3.tDV4l9.w8di73.rCbuf4 r2 = uMgWR6$b8MGI3$p(r4)
            r2.stopPreview()
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            kotlin.Result$Companion r3 = kotlin.Result.INSTANCE
            java.lang.Object r2 = kotlin.Result.m120constructorimpl(r2)
            r1.resumeWith(r2)
            java.lang.Object r0 = r0.getOrThrow()
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto L35
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r5)
        L35:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tDV4l9.qlA5F8.stopPreview(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
