package com.samp.autotools;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.PixelFormat;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import android.view.WindowMetrics;

import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;

import com.example.R;

import java.nio.ByteBuffer;

/**
 * Foreground service managing MediaProjection screen capture for real-time frame analysis.
 * Complies with Android 14/15 foregroundServiceType="mediaProjection" and callback rules.
 */
public class ScreenCaptureService extends Service {

    private static final String TAG = "ScreenCaptureService";
    private static final String CHANNEL_ID = "samp_autox_capture_channel";
    private static final int NOTIFICATION_ID = 1001;

    public static final String ACTION_START = "com.samp.autotools.action.START_CAPTURE";
    public static final String ACTION_STOP = "com.samp.autotools.action.STOP_CAPTURE";
    public static final String ACTION_EMERGENCY_STOP = "com.samp.autotools.action.EMERGENCY_STOP";

    private static volatile ScreenCaptureService instance;
    private static volatile int pendingResultCode = Activity.RESULT_CANCELED;
    private static volatile Intent pendingResultData = null;

    private MediaProjection mediaProjection;
    private VirtualDisplay virtualDisplay;
    private ImageReader imageReader;
    private HandlerThread imageThread;
    private Handler imageHandler;
    private DisplayManager displayManager;
    private boolean displayListenerRegistered = false;

    private int captureWidth;
    private int captureHeight;
    private int captureDensityDpi;

    private final Object frameLock = new Object();

    public static void setProjectionPermission(int resultCode, Intent data) {
        pendingResultCode = resultCode;
        pendingResultData = data;
    }

    public static boolean hasPendingPermission() {
        return pendingResultCode == Activity.RESULT_OK && pendingResultData != null;
    }

    @Nullable
    public static ScreenCaptureService getInstance() {
        return instance;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        instance = this;
        createNotificationChannel();
        imageThread = new HandlerThread("SampAutoXScreenCapture");
        imageThread.start();
        imageHandler = new Handler(imageThread.getLooper());
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        String action = intent != null ? intent.getAction() : ACTION_START;

        if (ACTION_STOP.equals(action)) {
            stopCaptureInternal(false);
            stopSelf();
            return START_NOT_STICKY;
        }

        if (ACTION_EMERGENCY_STOP.equals(action)) {
            GameStateManager.getInstance().triggerEmergencyStop("หยุดระบบจากแถบแจ้งเตือน");
            return START_NOT_STICKY;
        }

        startForegroundWithType();

        if (mediaProjection == null) {
            if (!hasPendingPermission()) {
                GameStateManager.getInstance().setScreenCaptureActive(false);
                GameStateManager.getInstance().reportError("ไม่พบสิทธิ์จับภาพหน้าจอ (MediaProjection)");
                stopSelf();
                return START_NOT_STICKY;
            }
            startMediaProjection();
        }
        return START_STICKY;
    }

    private void startForegroundWithType() {
        Notification notification = buildNotification();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            startForeground(NOTIFICATION_ID, notification, ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PROJECTION);
        } else {
            startForeground(NOTIFICATION_ID, notification);
        }
    }

    private void startMediaProjection() {
        try {
            MediaProjectionManager manager =
                    (MediaProjectionManager) getSystemService(Context.MEDIA_PROJECTION_SERVICE);
            if (manager == null) {
                throw new IllegalStateException("MediaProjectionManager unavailable");
            }
            Intent data = pendingResultData;
            int code = pendingResultCode;
            // Clear consumed Intent token so stale grants are never reused silently
            pendingResultData = null;
            pendingResultCode = Activity.RESULT_CANCELED;

            mediaProjection = manager.getMediaProjection(code, data);
            if (mediaProjection == null) {
                throw new IllegalStateException("getMediaProjection returned null");
            }

            // Register callback BEFORE createVirtualDisplay() as required on Android 14+
            mediaProjection.registerCallback(projectionCallback, imageHandler);
            resolveScreenMetrics();
            setupVirtualDisplay(captureWidth, captureHeight);
            registerDisplayListener();

            GameStateManager.getInstance().setScreenCaptureActive(true);
            Log.i(TAG, "MediaProjection started: " + captureWidth + "x" + captureHeight);
        } catch (Exception e) {
            Log.e(TAG, "Failed to start MediaProjection", e);
            GameStateManager.getInstance().setScreenCaptureActive(false);
            GameStateManager.getInstance().reportError("ไม่สามารถเริ่มจับภาพหน้าจอได้: " + e.getMessage());
            stopCaptureInternal(false);
            stopSelf();
        }
    }

    private final DisplayManager.DisplayListener displayListener = new DisplayManager.DisplayListener() {
        @Override
        public void onDisplayAdded(int displayId) {}

        @Override
        public void onDisplayRemoved(int displayId) {}

        @Override
        public void onDisplayChanged(int displayId) {
            handlePossibleScreenResize();
        }
    };

    private void registerDisplayListener() {
        if (!displayListenerRegistered) {
            displayManager = (DisplayManager) getSystemService(Context.DISPLAY_SERVICE);
            if (displayManager != null) {
                displayManager.registerDisplayListener(displayListener, imageHandler);
                displayListenerRegistered = true;
            }
        }
    }

    private void unregisterDisplayListener() {
        if (displayListenerRegistered && displayManager != null) {
            try {
                displayManager.unregisterDisplayListener(displayListener);
            } catch (Exception ignored) {}
            displayListenerRegistered = false;
        }
    }

    private void handlePossibleScreenResize() {
        if (mediaProjection == null) return;
        int prevW = captureWidth;
        int prevH = captureHeight;
        resolveScreenMetrics();
        if (captureWidth != prevW || captureHeight != prevH) {
            Log.i(TAG, "Display metrics changed: " + prevW + "x" + prevH + " -> " + captureWidth + "x" + captureHeight);
            setupVirtualDisplay(captureWidth, captureHeight);
        }
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        if (imageHandler != null) {
            imageHandler.post(this::handlePossibleScreenResize);
        }
    }

    private void resolveScreenMetrics() {
        WindowManager wm = (WindowManager) getSystemService(Context.WINDOW_SERVICE);
        DisplayMetrics metrics = new DisplayMetrics();
        if (wm != null) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                WindowMetrics windowMetrics = wm.getMaximumWindowMetrics();
                captureWidth = windowMetrics.getBounds().width();
                captureHeight = windowMetrics.getBounds().height();
                captureDensityDpi = getResources().getDisplayMetrics().densityDpi;
            } else {
                wm.getDefaultDisplay().getRealMetrics(metrics);
                captureWidth = metrics.widthPixels;
                captureHeight = metrics.heightPixels;
                captureDensityDpi = metrics.densityDpi;
            }
        }
        if (captureWidth <= 0) captureWidth = 1080;
        if (captureHeight <= 0) captureHeight = 1920;
        if (captureDensityDpi <= 0) captureDensityDpi = 320;
    }

    private void setupVirtualDisplay(int width, int height) {
        synchronized (frameLock) {
            releaseDisplayResourcesLocked();
            captureWidth = Math.max(128, width);
            captureHeight = Math.max(128, height);
            imageReader = ImageReader.newInstance(captureWidth, captureHeight, PixelFormat.RGBA_8888, 2);
            virtualDisplay = mediaProjection.createVirtualDisplay(
                    "SampAutoXDisplay",
                    captureWidth,
                    captureHeight,
                    captureDensityDpi,
                    DisplayManager.VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR,
                    imageReader.getSurface(),
                    null,
                    imageHandler
            );
        }
    }

    private final MediaProjection.Callback projectionCallback = new MediaProjection.Callback() {
        @Override
        public void onStop() {
            Log.w(TAG, "MediaProjection stopped by system or user");
            stopCaptureInternal(true);
            stopSelf();
        }

        @Override
        public void onCapturedContentResize(int width, int height) {
            if (width > 0 && height > 0 && (width != captureWidth || height != captureHeight)) {
                Log.i(TAG, "Captured content resized to " + width + "x" + height);
                if (mediaProjection != null) {
                    setupVirtualDisplay(width, height);
                }
            }
        }
    };

    /**
     * Captures the latest frame as an ARGB_8888 Bitmap, or returns null if no new frame is available.
     * Caller is responsible for recycling the returned Bitmap after analysis.
     */
    @Nullable
    public Bitmap captureLatestFrame() {
        synchronized (frameLock) {
            if (imageReader == null || mediaProjection == null) {
                return null;
            }
            Image image = null;
            try {
                image = imageReader.acquireLatestImage();
                if (image == null) {
                    return null;
                }
                int width = image.getWidth();
                int height = image.getHeight();
                Image.Plane[] planes = image.getPlanes();
                if (planes == null || planes.length == 0) {
                    return null;
                }
                ByteBuffer buffer = planes[0].getBuffer();
                int pixelStride = planes[0].getPixelStride();
                int rowStride = planes[0].getRowStride();
                int rowPadding = rowStride - pixelStride * width;

                Bitmap paddedBitmap = Bitmap.createBitmap(
                        width + rowPadding / pixelStride,
                        height,
                        Bitmap.Config.ARGB_8888
                );
                paddedBitmap.copyPixelsFromBuffer(buffer);
                if (rowPadding == 0) {
                    return paddedBitmap;
                }
                Bitmap cropped = Bitmap.createBitmap(paddedBitmap, 0, 0, width, height);
                paddedBitmap.recycle();
                return cropped;
            } catch (Exception e) {
                Log.e(TAG, "Error acquiring latest frame", e);
                return null;
            } finally {
                if (image != null) {
                    image.close();
                }
            }
        }
    }

    public int getCaptureWidth() {
        return captureWidth;
    }

    public int getCaptureHeight() {
        return captureHeight;
    }

    private void releaseDisplayResourcesLocked() {
        if (virtualDisplay != null) {
            try {
                virtualDisplay.release();
            } catch (Exception ignored) {}
            virtualDisplay = null;
        }
        if (imageReader != null) {
            try {
                imageReader.close();
            } catch (Exception ignored) {}
            imageReader = null;
        }
    }

    private void stopCaptureInternal(boolean revokedBySystem) {
        unregisterDisplayListener();
        synchronized (frameLock) {
            releaseDisplayResourcesLocked();
            if (mediaProjection != null) {
                try {
                    mediaProjection.unregisterCallback(projectionCallback);
                } catch (Exception ignored) {}
                try {
                    mediaProjection.stop();
                } catch (Exception ignored) {}
                mediaProjection = null;
            }
        }
        GameStateManager.getInstance().setScreenCaptureActive(false);
        if (revokedBySystem && GameStateManager.getInstance().isRunning()) {
            GameStateManager.getInstance().triggerEmergencyStop(getString(R.string.err_capture_revoked));
        }
    }

    @Override
    public void onDestroy() {
        stopCaptureInternal(false);
        if (imageThread != null) {
            imageThread.quitSafely();
            imageThread = null;
        }
        instance = null;
        super.onDestroy();
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    getString(R.string.notif_channel_name),
                    NotificationManager.IMPORTANCE_LOW
            );
            channel.setDescription(getString(R.string.notif_channel_desc));
            NotificationManager manager = getSystemService(NotificationManager.class);
            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }
    }

    private Notification buildNotification() {
        Intent openAppIntent = new Intent(this, MainActivity.class);
        PendingIntent contentIntent = PendingIntent.getActivity(
                this, 0, openAppIntent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        Intent stopIntent = new Intent(this, ScreenCaptureService.class);
        stopIntent.setAction(ACTION_EMERGENCY_STOP);
        PendingIntent stopPendingIntent = PendingIntent.getService(
                this, 1, stopIntent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        return new NotificationCompat.Builder(this, CHANNEL_ID)
                .setContentTitle(getString(R.string.app_name))
                .setContentText("Screen Capture กำลังทำงานอยู่ (แตะ STOP เพื่อหยุดฉุกเฉิน)")
                .setSmallIcon(R.drawable.ic_shield)
                .setOngoing(true)
                .setContentIntent(contentIntent)
                .addAction(R.drawable.ic_stop, "STOP", stopPendingIntent)
                .build();
    }
}
