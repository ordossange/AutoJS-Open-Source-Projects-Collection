package org.autojs.plugin.ppocrv6;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;

import org.autojs.plugin.sdk.Plugin;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/** AutoJS Pro plugin entry for PP-OCRv6 ncnn/Vulkan. */
public class PPOCRv6NcnnPlugin extends Plugin {

    private static final String TAG = "PPOCRv6NcnnPlugin";

    private final PPOCRv6Ncnn mOCR;
    private boolean mInitialized = false;
    private int mModelType = -1;
    private int mTargetSize = -1;
    private int mCpuGpu = -1;
    private String mLastError = "";

    private static final HandlerThread sOcrThread;
    private static final Handler sOcrHandler;

    static {
        sOcrThread = new HandlerThread("PPOCRv6_NCNN_Vulkan_Thread");
        sOcrThread.start();
        sOcrHandler = new Handler(sOcrThread.getLooper());
    }

    public PPOCRv6NcnnPlugin(Context context, Context selfContext, Object runtime, Object topLevelScope) {
        super(context, selfContext, runtime, topLevelScope);
        Log.i(TAG, "constructor: defer native library loading until init()");
        mOCR = new PPOCRv6Ncnn();
    }

    @Override
    public String getAssetsScriptDir() {
        return "plugin-ppocrv6ncnn";
    }

    private <T> T runOnOcrThread(Callable<T> callable) {
        if (Thread.currentThread() == sOcrThread) {
            try { return callable.call(); } catch (Exception e) {
                mLastError = "OCR worker exception: " + e.getClass().getSimpleName() + ": " + e.getMessage();
                Log.e(TAG, mLastError, e);
                return null;
            }
        }
        FutureTask<T> task = new FutureTask<>(callable);
        sOcrHandler.post(task);
        try { return task.get(); } catch (Exception e) {
            mLastError = "OCR worker failed: " + e.getClass().getSimpleName() + ": " + e.getMessage();
            Log.e(TAG, mLastError, e);
            return null;
        }
    }

    public boolean init(int modelType, int targetSize, int cpuGpu) {
        mLastError = "";
        if (mInitialized) {
            if (mModelType == modelType && mTargetSize == targetSize && mCpuGpu == cpuGpu) return true;
            Log.w(TAG, "init: config changed, auto-reset native model. loaded=(modelType=" + mModelType
                    + ",targetSize=" + mTargetSize + ",cpuGpu=" + mCpuGpu
                    + "), requested=(modelType=" + modelType + ",targetSize=" + targetSize
                    + ",cpuGpu=" + cpuGpu + ")");
            Boolean resetOk = runOnOcrThread(new Callable<Boolean>() {
                @Override public Boolean call() {
                    PPOCRv6Ncnn.ensureLibraryLoaded(getSelfContext());
                    return mOCR.unloadModel();
                }
            });
            Log.i(TAG, "init: auto-reset result=" + resetOk);
            mInitialized = false;
            mModelType = -1;
            mTargetSize = -1;
            mCpuGpu = -1;
        }
        Boolean result = runOnOcrThread(new Callable<Boolean>() {
            @Override public Boolean call() {
                PPOCRv6Ncnn.ensureLibraryLoaded(getSelfContext());
                return mOCR.loadModel(getSelfContext().getAssets(), modelType, targetSize, cpuGpu);
            }
        });
        mInitialized = result != null && result;
        if (mInitialized) {
            mLastError = "";
            mModelType = modelType;
            mTargetSize = targetSize;
            mCpuGpu = cpuGpu;
        } else {
            mLastError = "init failed: modelType=" + modelType + ", targetSize=" + targetSize + ", device=" + cpuGpu
                    + ". Try smaller region/model, switch CPU/GPU, or reinstall/restart AutoJS after APK update.";
            Log.e(TAG, mLastError);
        }
        return mInitialized;
    }

    public boolean initDefault() { return init(0, 2, 0); }

    public boolean initCpu(int modelType, int targetSize) { return init(modelType, targetSize, 0); }

    public boolean initGpu(int modelType, int targetSize) { return init(modelType, targetSize, 1); }

    public boolean initGpuDefault() { return init(0, 2, 1); }

    /** Unified Auto mode: prefer Vulkan GPU, then fallback to CPU when GPU init fails. */
    public boolean initAuto(int modelType, int targetSize) {
        if (mInitialized) return true;
        Log.i(TAG, "initAuto: trying Vulkan GPU first");
        if (init(modelType, targetSize, 1)) return true;
        String gpuError = mLastError;
        Log.w(TAG, "initAuto: Vulkan GPU failed, fallback to CPU. gpuError=" + gpuError);
        if (init(modelType, targetSize, 0)) return true;
        mLastError = "initAuto failed. GPU error: " + gpuError + "; CPU error: " + mLastError;
        Log.e(TAG, mLastError);
        return false;
    }

    public String getBackend() {
        if (!mInitialized) return "not_initialized";
        if (mCpuGpu == 1) return "vulkan_gpu";
        if (mCpuGpu == 2) return "turnip_vulkan";
        return "cpu";
    }

    public int getModelType() { return mModelType; }

    public int getTargetSize() { return mTargetSize; }

    public int getDeviceType() { return mCpuGpu; }

    public String detect(Bitmap bitmap) {
        if (!mInitialized) {
            mLastError = "OCR not initialized. Call init/initCpu/initGpu/initAuto first.";
            return "{\"error\":\"OCR not initialized. Call init() first.\"}";
        }
        if (bitmap == null) {
            mLastError = "Bitmap is null";
            return "{\"error\":\"Bitmap is null\"}";
        }
        String result = runOnOcrThread(new Callable<String>() {
            @Override public String call() {
                PPOCRv6Ncnn.ensureLibraryLoaded(getSelfContext());
                return mOCR.detectBitmap(bitmap);
            }
        });
        if (result == null) {
            if (mLastError == null || mLastError.length() == 0) mLastError = "PP-OCRv6 ncnn OCR call failed";
            return "{\"error\":\"PP-OCRv6 ncnn OCR call failed\"}";
        }
        mLastError = "";
        return result;
    }

    public boolean isInitialized() { return mInitialized; }

    public String getLastError() { return mLastError == null ? "" : mLastError; }

    /** Explicitly unload native model. Normally init() auto-resets when config changes. */
    public boolean reset() {
        Boolean result = runOnOcrThread(new Callable<Boolean>() {
            @Override public Boolean call() {
                PPOCRv6Ncnn.ensureLibraryLoaded(getSelfContext());
                return mOCR.unloadModel();
            }
        });
        mInitialized = false;
        mModelType = -1;
        mTargetSize = -1;
        mCpuGpu = -1;
        if (result != null && result) {
            mLastError = "";
            return true;
        }
        mLastError = "reset failed: native unloadModel returned false/null";
        return false;
    }

    public void release() {
        Log.i(TAG, "release: Java instance released, native model retained");
        try { PPOCRv6Ncnn.ensureLibraryLoaded(getSelfContext()); } catch (Throwable t) { Log.e(TAG, "release: native load skipped", t); }
        mOCR.release();
        // Native keeps the loaded model for process-level stability/reuse.
        // Keep Java-side config too, so a later init() with a different config can
        // detect the change and call unloadModel() before loading the new model.
        mInitialized = false;
    }
}
