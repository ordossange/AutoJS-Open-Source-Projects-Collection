package vUK9P3.tDV4l9.w8di73;

import android.graphics.SurfaceTexture;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;
import vUK9P3.tDV4l9.dYbz07.tK9bD1;
import vUK9P3.tDV4l9.dYbz07.thAGC1;
import vUK9P3.tDV4l9.dYbz07.ukEOb0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J2\u0010\t\u001a\u00020\u00072!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u001d\u0010\u0018J\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0007H&¢\u0006\u0004\b\"\u0010\u0010¨\u0006#"}, d2 = {"LvUK9P3/tDV4l9/w8di73/aclo62;", "", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", AppMeasurementSdk.ConditionalUserProperty.NAME, "jpeg", "", "callback", "capturePhoto", "(Lkotlin/jvm/functions/Function1;)V", "LvUK9P3/tDV4l9/dYbz07/thAGC1;", "facing", AbstractCircuitBreaker.PROPERTY_NAME, "(LvUK9P3/tDV4l9/dYbz07/thAGC1;)V", "release", "()V", "LvUK9P3/tDV4l9/dYbz07/tK9bD1;", "flash", "setFlash", "(LvUK9P3/tDV4l9/dYbz07/tK9bD1;)V", "LvUK9P3/tDV4l9/dYbz07/ukEOb0;", "size", "setPhotoSize", "(LvUK9P3/tDV4l9/dYbz07/ukEOb0;)V", "", "degrees", "setPreviewOrientation", "(I)V", "setPreviewSize", "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "startPreview", "(Landroid/graphics/SurfaceTexture;)V", "stopPreview", "camerakit_release"}, k = 1, mv = {1, 4, 0}, xi = 0)
public interface aclo62 {
    void capturePhoto(Function1<? super byte[], Unit> callback);

    void open(thAGC1 facing);

    void release();

    void setFlash(tK9bD1 flash);

    void setPhotoSize(ukEOb0 size);

    void setPreviewOrientation(int degrees);

    void setPreviewSize(ukEOb0 size);

    void startPreview(SurfaceTexture surfaceTexture);

    void stopPreview();
}
