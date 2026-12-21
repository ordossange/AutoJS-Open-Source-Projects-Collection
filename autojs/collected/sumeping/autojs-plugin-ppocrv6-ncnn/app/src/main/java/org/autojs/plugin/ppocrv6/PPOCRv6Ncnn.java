package org.autojs.plugin.ppocrv6;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;

import java.io.File;

/** JNI wrapper for the independent PP-OCRv6 ncnn/Vulkan backend. */
public class PPOCRv6Ncnn {

    private static boolean soLoaded = false;
    private static final Object loadLock = new Object();

    /**
     * @param modelId 0=ppocrv6_tiny, 1=ppocrv6_small
     * @param sizeId 0=320, 1=400, 2=480, 3=560, 4=640
     * @param cpuGpu 0=CPU, 1=Vulkan GPU, 2=Turnip/Freedreno Vulkan driver path
     */
    public native boolean loadModel(AssetManager mgr, int modelId, int sizeId, int cpuGpu);

    public native String detectBitmap(Bitmap bitmap);

    public native void release();

    /** Force unload current native model so model/device can be switched without force-stopping AutoJS. */
    public native boolean unloadModel();

    public static void ensureLibraryLoaded() {
        ensureLibraryLoaded(null);
    }

    public static void ensureLibraryLoaded(Context context) {
        if (soLoaded) return;
        synchronized (loadLock) {
            if (soLoaded) return;
            try {
                if (context != null && context.getApplicationInfo() != null) {
                    String nativeDir = context.getApplicationInfo().nativeLibraryDir;
                    if (nativeDir != null && nativeDir.length() > 0) {
                        File so = new File(nativeDir, "libppocrv6ncnn.so");
                        if (so.isFile()) {
                            android.util.Log.i("PPOCRv6NcnnPlugin", "loading native so: " + so.getAbsolutePath());
                            System.load(so.getAbsolutePath());
                            soLoaded = true;
                            android.util.Log.i("PPOCRv6NcnnPlugin", "native so loaded");
                            return;
                        }
                    }
                }
                android.util.Log.i("PPOCRv6NcnnPlugin", "loading native library ppocrv6ncnn");
                System.loadLibrary("ppocrv6ncnn");
                soLoaded = true;
                android.util.Log.i("PPOCRv6NcnnPlugin", "native library loaded");
            } catch (UnsatisfiedLinkError e) {
                throw new RuntimeException("Failed to load ppocrv6ncnn library", e);
            }
        }
    }
}
