package org.autojs.plugin.runtime;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import androidx.test.platform.app.InstrumentationRegistry;
import org.autojs.plugin.common.api.PluginInfo;
import org.autojs.plugin.common.api.PluginCapabilityKeys;
import org.autojs.plugin.paddle.ocr.api.IOcrPlugin;
import org.autojs.plugin.paddle.ocr.api.OcrOptions;
import org.autojs.plugin.paddle.ocr.api.OcrResult;
import org.autojs.plugin.paddle.ocr.api.PaddleOcrOptionExtraKeys;
import org.junit.Test;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;
import static org.junit.Assert.*;

/** Requires a compatible native ABI. These tests execute real AIDL parcels and real OCR inference. */
public class PluginBinderContractTest {
    private static final int IMAGE_WIDTH = 640;
    private static final int IMAGE_HEIGHT = 160;
    private static final String EXPECTED_WORD = "Hello";
    /** Padded rows exercise the stride path of the raw ARGB_8888 transport. */
    private static final int RAW_ROW_PADDING = 64;

    @Test(timeout = 300000) public void discoveryMetadataInferenceInvalidInputAndRebind() throws Exception {
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        Intent discovery = new Intent("org.autojs.plugin.PADDLE_OCR").addCategory("rapid-ocr").setPackage(context.getPackageName());
        List<ResolveInfo> services = context.getPackageManager().queryIntentServices(discovery, 0);
        assertEquals(1, services.size());
        ServiceInfo service = services.get(0).serviceInfo;
        assertTrue(service.exported);
        assertEquals("org.autojs.permission.PLUGIN", service.permission);
        Intent wake = new Intent("org.autojs.plugin.action.WAKE").addCategory(Intent.CATEGORY_DEFAULT).setPackage(context.getPackageName());
        List<ResolveInfo> activities = context.getPackageManager().queryIntentActivities(wake, 0);
        assertEquals(1, activities.size());
        assertTrue(activities.get(0).activityInfo.exported);
        assertEquals("org.autojs.permission.PLUGIN", activities.get(0).activityInfo.permission);
        Bundle metadata = context.getPackageManager().getApplicationInfo(context.getPackageName(), PackageManager.GET_META_DATA).metaData;
        assertNotNull(metadata.getString("org.autojs.plugin.WAKE_ACTIVITY"));
        assertEquals(16384, metadata.getInt("org.autojs.plugin.contract.NATIVE_PAGE_ALIGNMENT"));
        Bitmap source = renderText();
        File image = File.createTempFile("binder-text-", ".png", context.getCacheDir());
        try {
            try (FileOutputStream stream = new FileOutputStream(image)) { assertTrue(source.compress(Bitmap.CompressFormat.PNG, 100, stream)); }
            byte[] raw = paddedRaw(source);
            for (int repetition = 0; repetition < 2; repetition++) {
                ArrayBlockingQueue<IBinder> connectionResult = new ArrayBlockingQueue<>(1);
                ServiceConnection connection = new ServiceConnection() {
                    @Override public void onServiceConnected(ComponentName name, IBinder binder) { connectionResult.add(binder); }
                    @Override public void onServiceDisconnected(ComponentName name) {}
                };
                boolean bound = context.bindService(new Intent().setComponent(new ComponentName(service.packageName, service.name)), connection, Context.BIND_AUTO_CREATE);
                assertTrue(bound);
                try {
                    IBinder binder = connectionResult.poll(30, TimeUnit.SECONDS);
                    assertNotNull(binder);
                    assertEquals("org.autojs.plugin.paddle.ocr.api.IOcrPlugin", binder.getInterfaceDescriptor());
                    // Force the generated proxy even when instrumentation shares the service process.
                    Binder transport = new Binder() {
                        @Override protected boolean onTransact(int code, Parcel input, Parcel output, int flags) throws RemoteException {
                            return binder.transact(code, input, output, flags);
                        }
                    };
                    IOcrPlugin plugin = IOcrPlugin.Stub.asInterface(transport);
                    PluginInfo info = plugin.getInfo();
                    PackageInfo installed = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                    assertEquals(installed.versionName, info.getVersionName());
                    assertEquals(installed.versionCode, info.getVersionCode());
                    assertEquals(InstalledPackageIdentity.stringResource(context, "app_name"), info.getName());
                    assertEquals(InstalledPackageIdentity.stringResource(context, "plugin_description"), info.getDescription());
                    assertArrayEquals(InstalledPackageIdentity.supportedAbis(context), info.getSupportedAbis());
                    assertFalse(info.getId().isEmpty());
                    assertFalse(info.getEngine().isEmpty());
                    assertFalse(info.getVariant().isEmpty());
                    assertTrue(info.getCapabilities().getInt(PluginCapabilityKeys.REQUIRES_HOST_VERSION) > 0);

                    try (ParcelFileDescriptor fd = ParcelFileDescriptor.open(image, ParcelFileDescriptor.MODE_READ_ONLY)) {
                        assertRecognized("encoded file", plugin.recognizeText(fd, new OcrOptions()));
                    }
                    try (InputStream encoded = new FileInputStream(image)) {
                        assertDetected("encoded pipe", detectThroughPipe(plugin, encoded, new OcrOptions()));
                    }
                    assertDetected("raw pipe", detectThroughPipe(plugin, new java.io.ByteArrayInputStream(raw), rawOptions(IMAGE_WIDTH, IMAGE_HEIGHT, rawStride())));
                    try {
                        plugin.detect(null, new OcrOptions());
                        fail("Null input must be rejected");
                    } catch (RuntimeException | RemoteException expected) {
                        assertNotNull(expected);
                    }
                    try (ParcelFileDescriptor fd = ParcelFileDescriptor.open(image, ParcelFileDescriptor.MODE_READ_ONLY)) {
                        plugin.detect(fd, rawOptions(IMAGE_WIDTH, IMAGE_HEIGHT, IMAGE_WIDTH * 4 - 1));
                        fail("A raw stride shorter than one ARGB_8888 row must be rejected");
                    } catch (RuntimeException | RemoteException expected) {
                        assertNotNull(expected);
                    }
                } finally {
                    context.unbindService(connection);
                }
            }
        } finally {
            source.recycle();
            assertTrue(image.delete() || !image.exists());
        }
    }

    private static Bitmap renderText() {
        Bitmap bitmap = Bitmap.createBitmap(IMAGE_WIDTH, IMAGE_HEIGHT, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(Color.WHITE);
        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        paint.setColor(Color.BLACK);
        paint.setTextSize(48);
        canvas.drawText(EXPECTED_WORD + " AutoJs6", 30, 90, paint);
        return bitmap;
    }

    private static int rawStride() {
        return IMAGE_WIDTH * 4 + RAW_ROW_PADDING;
    }

    private static byte[] paddedRaw(Bitmap bitmap) {
        int rowBytes = bitmap.getWidth() * 4;
        ByteBuffer packed = ByteBuffer.allocate(rowBytes * bitmap.getHeight());
        bitmap.copyPixelsToBuffer(packed);
        byte[] raw = new byte[rawStride() * bitmap.getHeight()];
        for (int row = 0; row < bitmap.getHeight(); row++) {
            System.arraycopy(packed.array(), row * rowBytes, raw, row * rawStride(), rowBytes);
        }
        return raw;
    }

    private static OcrOptions rawOptions(int width, int height, int stride) {
        OcrOptions options = new OcrOptions();
        options.extras = new Bundle();
        options.extras.putBoolean(PaddleOcrOptionExtraKeys.RAW_IMAGE, true);
        options.extras.putInt(PaddleOcrOptionExtraKeys.RAW_WIDTH, width);
        options.extras.putInt(PaddleOcrOptionExtraKeys.RAW_HEIGHT, height);
        options.extras.putInt(PaddleOcrOptionExtraKeys.RAW_STRIDE, stride);
        return options;
    }

    /** Hosts send non-seekable pipes; the writer must finish and must not leak. */
    private static List<OcrResult> detectThroughPipe(IOcrPlugin plugin, InputStream source, OcrOptions options) throws Exception {
        ParcelFileDescriptor[] pipe = ParcelFileDescriptor.createPipe();
        AtomicReference<Throwable> pipeFailure = new AtomicReference<>();
        Thread writer = new Thread(() -> {
            try (InputStream input = source;
                 OutputStream target = new ParcelFileDescriptor.AutoCloseOutputStream(pipe[1])) {
                byte[] bytes = new byte[8192];
                int count;
                while ((count = input.read(bytes)) != -1) target.write(bytes, 0, count);
            } catch (Throwable error) { pipeFailure.set(error); }
        }, "binder-image-pipe");
        writer.setDaemon(true);
        writer.start();
        List<OcrResult> results;
        try (ParcelFileDescriptor fd = pipe[0]) {
            results = plugin.detect(fd, options);
        }
        writer.join(10000);
        assertFalse("Image pipe writer leaked", writer.isAlive());
        assertNull(pipeFailure.get());
        return results;
    }

    private static void assertRecognized(String transport, List<String> texts) {
        assertNotNull(transport, texts);
        assertTrue(transport + " recognized " + texts, String.join(" ", texts).contains(EXPECTED_WORD));
    }

    private static void assertDetected(String transport, List<OcrResult> results) {
        assertNotNull(transport, results);
        StringBuilder texts = new StringBuilder();
        boolean found = false;
        for (OcrResult result : results) {
            texts.append('[').append(result.text).append(']');
            if (result.text == null || !result.text.contains(EXPECTED_WORD)) continue;
            found = true;
            Rect bounds = result.bounds;
            assertNotNull(transport + " bounds", bounds);
            assertTrue(transport + " bounds " + bounds, bounds.width() > 0 && bounds.height() > 0);
            // Unclipped boxes may extend past the edges; their centers must stay on the rendered text.
            assertTrue(transport + " bounds " + bounds, new Rect(0, 0, IMAGE_WIDTH, IMAGE_HEIGHT).contains(bounds.centerX(), bounds.centerY()));
            assertTrue(transport + " confidence " + result.confidence, result.confidence > 0f && result.confidence <= 1f);
        }
        assertTrue(transport + " detected " + texts, found);
    }
}
