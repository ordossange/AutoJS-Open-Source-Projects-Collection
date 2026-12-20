package com.yuanmeng.auto;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PixelFormat;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.media.MediaActionSound;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.nio.ByteBuffer;

import org.mozilla.javascript.BaseFunction;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.NativeObject;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptRuntime;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends Activity {

    private static final String TAG = "YuanMengAuto";
    private static final int REQUEST_SCREENSHOT = 1001;

    private TextView tvStatus;
    private TextView tvScriptStatus;
    private TextView tvLog;
    private Button btnRun;
    private Button btnStop;
    private Button btnAccessibility;
    private Button btnScreenshot;

    private boolean screenshotGranted = false;
    private Scriptable globalScope;
    private org.mozilla.javascript.Context rhinoContext;
    private volatile boolean scriptRunning = false;
    private volatile boolean stopRequested = false;
    private StringBuilder logBuilder = new StringBuilder();

    // MediaProjection截图相关
    private MediaProjectionManager projectionManager;
    private MediaProjection mediaProjection;
    private VirtualDisplay virtualDisplay;
    private ImageReader imageReader;
    private Bitmap lastScreenBitmap;
    private final Object screenshotLock = new Object();
    private int screenWidth;
    private int screenHeight;
    private int screenDensity;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvStatus = findViewById(R.id.tv_status);
        tvScriptStatus = findViewById(R.id.tv_script_status);
        tvLog = findViewById(R.id.tv_log);
        btnRun = findViewById(R.id.btn_run);
        btnStop = findViewById(R.id.btn_stop);
        btnAccessibility = findViewById(R.id.btn_accessibility);
        btnScreenshot = findViewById(R.id.btn_screenshot);

        updateStatus();

        btnRun.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                runScript();
            }
        });

        btnStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stopScript();
            }
        });

        btnAccessibility.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openAccessibilitySettings();
            }
        });

        btnScreenshot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                requestScreenshotPermission();
            }
        });

        appendLog("应用启动");
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateStatus();
    }

    private void updateStatus() {
        boolean hasAccessibility = isAccessibilityServiceEnabled();

        StringBuilder status = new StringBuilder();
        status.append("无障碍: ").append(hasAccessibility ? "✓" : "✗");
        status.append("  截图: ").append(screenshotGranted ? "✓" : "✗");
        tvStatus.setText(status.toString());

        // 更新按钮状态
        btnAccessibility.setText(hasAccessibility ? "无障碍已开启" : "开启无障碍服务");
        btnAccessibility.setEnabled(!hasAccessibility);
        btnScreenshot.setText(screenshotGranted ? "截图已授权" : "授予截图权限");
        btnScreenshot.setEnabled(!screenshotGranted);

        // 运行按钮需要两个权限都满足
        boolean canRun = hasAccessibility && screenshotGranted;
        btnRun.setEnabled(canRun && !scriptRunning);
        btnStop.setEnabled(scriptRunning);

        // 更新脚本状态
        updateScriptStatus();
    }

    private void updateScriptStatus() {
        if (scriptRunning) {
            tvScriptStatus.setText("脚本: 运行中...");
            tvScriptStatus.setTextColor(0xFF00AA00);
        } else if (stopRequested) {
            tvScriptStatus.setText("脚本: 正在停止...");
            tvScriptStatus.setTextColor(0xFFAA6600);
        } else {
            tvScriptStatus.setText("脚本: 未运行");
            tvScriptStatus.setTextColor(0xFF666666);
        }
    }

    private void stopScript() {
        if (scriptRunning) {
            stopRequested = true;
            appendLog("正在停止脚本...");
            updateStatus();
        }
    }

    private void appendLog(final String message) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                String time = new java.text.SimpleDateFormat("HH:mm:ss", java.util.Locale.getDefault())
                    .format(new java.util.Date());
                logBuilder.append("[").append(time).append("] ").append(message).append("\n");
                // 保留最近100行日志
                String[] lines = logBuilder.toString().split("\n");
                if (lines.length > 100) {
                    logBuilder = new StringBuilder();
                    for (int i = lines.length - 100; i < lines.length; i++) {
                        logBuilder.append(lines[i]).append("\n");
                    }
                }
                tvLog.setText("日志:\n" + logBuilder.toString());
            }
        });
    }

    private boolean isAccessibilityServiceEnabled() {
        int accessibilityEnabled = 0;
        try {
            accessibilityEnabled = Settings.Secure.getInt(
                getContentResolver(),
                Settings.Secure.ACCESSIBILITY_ENABLED
            );
        } catch (Settings.SettingNotFoundException e) {
            return false;
        }

        if (accessibilityEnabled == 1) {
            String services = Settings.Secure.getString(
                getContentResolver(),
                Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
            );
            if (services != null) {
                return services.contains(getPackageName());
            }
        }
        return false;
    }

    private void openAccessibilitySettings() {
        Intent intent = new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS);
        startActivity(intent);
    }

    private void requestScreenshotPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (!Settings.canDrawOverlays(this)) {
                Intent intent = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:" + getPackageName()));
                startActivity(intent);
                toast("请授予悬浮窗权限后重试");
                return;
            }
        }

        // 使用MediaProjectionManager请求截图权限
        projectionManager = (MediaProjectionManager) getSystemService(Context.MEDIA_PROJECTION_SERVICE);
        if (projectionManager != null) {
            startActivityForResult(projectionManager.createScreenCaptureIntent(), REQUEST_SCREENSHOT);
        } else {
            toast("无法获取截图服务");
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_SCREENSHOT) {
            if (resultCode == RESULT_OK && data != null && projectionManager != null) {
                // 获取屏幕尺寸
                DisplayMetrics metrics = new DisplayMetrics();
                WindowManager wm = (WindowManager) getSystemService(Context.WINDOW_SERVICE);
                Display display = wm.getDefaultDisplay();
                display.getRealMetrics(metrics);
                screenWidth = metrics.widthPixels;
                screenHeight = metrics.heightPixels;
                screenDensity = metrics.densityDpi;

                // 初始化MediaProjection
                mediaProjection = projectionManager.getMediaProjection(resultCode, data);

                if (mediaProjection != null) {
                    // 创建ImageReader
                    imageReader = ImageReader.newInstance(screenWidth, screenHeight,
                        PixelFormat.RGBA_8888, 2);

                    // 创建VirtualDisplay
                    virtualDisplay = mediaProjection.createVirtualDisplay("ScreenCapture",
                        screenWidth, screenHeight, screenDensity,
                        DisplayManager.VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR,
                        imageReader.getSurface(), null, null);

                    screenshotGranted = true;
                    updateStatus();
                    toast("截图权限已授予");
                    Log.i(TAG, "MediaProjection initialized: " + screenWidth + "x" + screenHeight);
                } else {
                    toast("截图权限获取失败");
                }
            } else {
                toast("截图权限被拒绝");
            }
        }
    }

    private void toast(final String message) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void runScript() {
        if (scriptRunning) {
            toast("脚本正在运行中...");
            return;
        }

        stopRequested = false;
        scriptRunning = true;
        updateStatus();
        appendLog("开始执行脚本");

        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    String script = readAssetFile("script/main.js");
                    appendLog("脚本加载成功");

                    rhinoContext = org.mozilla.javascript.Context.enter();
                    rhinoContext.setOptimizationLevel(-1);

                    try {
                        globalScope = rhinoContext.initStandardObjects();

                        // 注入所有Auto.js API
                        injectAutoJsApi(globalScope);
                        appendLog("API注入完成");

                        // 执行脚本
                        appendLog("开始运行主脚本...");
                        rhinoContext.evaluateString(globalScope, script, "main.js", 1, null);
                        appendLog("脚本执行完成");

                    } finally {
                        org.mozilla.javascript.Context.exit();
                        scriptRunning = false;
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                updateStatus();
                            }
                        });
                    }

                } catch (Exception e) {
                    Log.e(TAG, "脚本执行错误", e);
                    final String error = "脚本执行错误: " + e.getMessage();
                    appendLog("错误: " + e.getMessage());
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Toast.makeText(MainActivity.this, error, Toast.LENGTH_LONG).show();
                        }
                    });
                    scriptRunning = false;
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            updateStatus();
                        }
                    });
                }
            }
        }).start();
    }

    /**
     * 注入Auto.js API到Rhino作用域
     */
    private void injectAutoJsApi(Scriptable scope) {
        // 1. auto - 无障碍服务
        injectAutoApi(scope);

        // 2. device - 设备信息
        injectDeviceApi(scope);

        // 3. engines - 脚本引擎
        injectEnginesApi(scope);

        // 4. console - 日志
        injectConsoleApi(scope);

        // 5. toast - Toast函数
        injectToast(scope);

        // 6. exit - 退出函数
        injectExit(scope);

        // 7. events - 事件系统
        injectEventsApi(scope);

        // 8. images - 图像处理
        injectImagesApi(scope);

        // 9. files - 文件操作
        injectFilesApi(scope);

        // 10. activity - Activity引用
        Object activityObj = org.mozilla.javascript.Context.javaToJS(MainActivity.this, scope);
        scope.put("activity", scope, activityObj);

        // 11. 全局函数 - sleep, press, swipe, back, home等
        injectGlobalFunctions(scope);

        // 12. app - 应用操作
        injectAppApi(scope);

        // 13. colors - 颜色处理
        injectColorsApi(scope);

        // 14. http - HTTP请求
        injectHttpApi(scope);

        // 15. requestScreenCapture全局函数
        injectRequestScreenCapture(scope);
    }

    /**
     * 注入全局函数 (sleep, press, swipe, back, home等)
     */
    private void injectGlobalFunctions(Scriptable scope) {
        // sleep
        scope.put("sleep", scope, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    try {
                        long ms = ((Number) args[0]).longValue();
                        Thread.sleep(ms);
                    } catch (Exception e) {
                        Log.e(TAG, "sleep error", e);
                    }
                }
                return null;
            }
        });

        // press
        scope.put("press", scope, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length >= 3) {
                    int x = ((Number) args[0]).intValue();
                    int y = ((Number) args[1]).intValue();
                    long duration = ((Number) args[2]).longValue();
                    return performGesturePress(x, y, duration);
                }
                return false;
            }
        });

        // swipe
        scope.put("swipe", scope, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length >= 5) {
                    int x1 = ((Number) args[0]).intValue();
                    int y1 = ((Number) args[1]).intValue();
                    int x2 = ((Number) args[2]).intValue();
                    int y2 = ((Number) args[3]).intValue();
                    long duration = ((Number) args[4]).longValue();
                    return performGestureSwipe(x1, y1, x2, y2, duration);
                }
                return false;
            }
        });

        // back
        scope.put("back", scope, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return performBack();
            }
        });

        // home
        scope.put("home", scope, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return performHome();
            }
        });

        // currentPackage
        scope.put("currentPackage", scope, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return getCurrentPackage();
            }
        });

        // launchPackage
        scope.put("launchPackage", scope, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String pkg = String.valueOf(args[0]);
                    return launchApp(pkg);
                }
                return false;
            }
        });

        // launchApp
        scope.put("launchApp", scope, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String name = String.valueOf(args[0]);
                    return launchAppByName(name);
                }
                return false;
            }
        });

        // shell
        scope.put("shell", scope, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String cmd = String.valueOf(args[0]);
                    boolean root = args.length > 1 && Boolean.TRUE.equals(args[1]);
                    return executeShell(cmd, root);
                }
                return null;
            }
        });

        // click (全局函数版本)
        scope.put("click", scope, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length >= 2) {
                    int x = ((Number) args[0]).intValue();
                    int y = ((Number) args[1]).intValue();
                    return performGesturePress(x, y, 50);
                }
                return false;
            }
        });

        // longClick
        scope.put("longClick", scope, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length >= 2) {
                    int x = ((Number) args[0]).intValue();
                    int y = ((Number) args[1]).intValue();
                    return performGesturePress(x, y, 500);
                }
                return false;
            }
        });

        // gesture
        scope.put("gesture", scope, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                // 简化实现
                return true;
            }
        });

        // gestures
        scope.put("gestures", scope, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return true;
            }
        });

        // setCurrentPackage
        scope.put("setCurrentPackage", scope, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return true;
            }
        });
    }

    /**
     * 注入app API
     */
    private void injectAppApi(Scriptable scope) {
        NativeObject app = new NativeObject();

        // app.launchPackage
        app.put("launchPackage", app, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String pkg = String.valueOf(args[0]);
                    return launchApp(pkg);
                }
                return false;
            }
        });

        // app.launch
        app.put("launch", app, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String name = String.valueOf(args[0]);
                    return launchAppByName(name);
                }
                return false;
            }
        });

        // app.getPackageName
        app.put("getPackageName", app, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String name = String.valueOf(args[0]);
                    try {
                        android.content.pm.PackageManager pm = getPackageManager();
                        android.content.pm.ApplicationInfo info = pm.getApplicationInfo(name, 0);
                        return info.packageName;
                    } catch (Exception e) {
                        return null;
                    }
                }
                return null;
            }
        });

        // app.getAppName
        app.put("getAppName", app, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String pkg = String.valueOf(args[0]);
                    try {
                        android.content.pm.PackageManager pm = getPackageManager();
                        android.content.pm.ApplicationInfo info = pm.getApplicationInfo(pkg, 0);
                        return pm.getApplicationLabel(info).toString();
                    } catch (Exception e) {
                        return null;
                    }
                }
                return null;
            }
        });

        // app.openAppSetting
        app.put("openAppSetting", app, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String pkg = String.valueOf(args[0]);
                    try {
                        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                        intent.setData(Uri.parse("package:" + pkg));
                        startActivity(intent);
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }
                return false;
            }
        });

        // app.viewFile
        app.put("viewFile", app, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String path = String.valueOf(args[0]);
                    try {
                        Intent intent = new Intent(Intent.ACTION_VIEW);
                        intent.setDataAndType(Uri.fromFile(new File(path)), "*/*");
                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(intent);
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }
                return false;
            }
        });

        // app.editFile
        app.put("editFile", app, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return true;
            }
        });

        // app.uninstall
        app.put("uninstall", app, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String pkg = String.valueOf(args[0]);
                    try {
                        Intent intent = new Intent(Intent.ACTION_DELETE);
                        intent.setData(Uri.parse("package:" + pkg));
                        startActivity(intent);
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }
                return false;
            }
        });

        // app.openUrl
        app.put("openUrl", app, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String url = String.valueOf(args[0]);
                    try {
                        Intent intent = new Intent(Intent.ACTION_VIEW);
                        intent.setData(Uri.parse(url));
                        startActivity(intent);
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }
                return false;
            }
        });

        // app.sendEmail
        app.put("sendEmail", app, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return true;
            }
        });

        // app.startActivity
        app.put("startActivity", app, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0 && args[0] instanceof NativeObject) {
                    NativeObject options = (NativeObject) args[0];
                    try {
                        Intent intent = new Intent();

                        Object pkgName = options.get("packageName", options);
                        Object className = options.get("className", options);

                        if (pkgName != null && className != null) {
                            intent.setClassName(String.valueOf(pkgName), String.valueOf(className));
                        }

                        Object action = options.get("action", options);
                        if (action != null) {
                            intent.setAction(String.valueOf(action));
                        }

                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(intent);
                        return true;
                    } catch (Exception e) {
                        Log.e(TAG, "startActivity error", e);
                        return false;
                    }
                }
                return false;
            }
        });

        // app.sendBroadcast
        app.put("sendBroadcast", app, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0 && args[0] instanceof NativeObject) {
                    NativeObject options = (NativeObject) args[0];
                    try {
                        Object action = options.get("action", options);
                        if (action != null) {
                            Intent intent = new Intent(String.valueOf(action));
                            sendBroadcast(intent);
                            return true;
                        }
                    } catch (Exception e) {
                        Log.e(TAG, "sendBroadcast error", e);
                    }
                }
                return false;
            }
        });

        // app.intent
        app.put("intent", app, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                // 返回Intent对象
                return new NativeObject();
            }
        });

        // app.intentToShell
        app.put("intentToShell", app, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return "";
            }
        });

        scope.put("app", scope, app);
    }

    /**
     * 注入colors API
     */
    private void injectColorsApi(Scriptable scope) {
        NativeObject colors = new NativeObject();

        // colors.parseColor
        colors.put("parseColor", colors, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String colorStr = String.valueOf(args[0]);
                    try {
                        return android.graphics.Color.parseColor(colorStr);
                    } catch (Exception e) {
                        Log.e(TAG, "parseColor error: " + colorStr, e);
                        return 0;
                    }
                }
                return 0;
            }
        });

        // colors.toString
        colors.put("toString", colors, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    int color = ((Number) args[0]).intValue();
                    return String.format("#%08X", color);
                }
                return "#00000000";
            }
        });

        // colors.red
        colors.put("red", colors, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    int color = ((Number) args[0]).intValue();
                    return android.graphics.Color.red(color);
                }
                return 0;
            }
        });

        // colors.green
        colors.put("green", colors, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    int color = ((Number) args[0]).intValue();
                    return android.graphics.Color.green(color);
                }
                return 0;
            }
        });

        // colors.blue
        colors.put("blue", colors, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    int color = ((Number) args[0]).intValue();
                    return android.graphics.Color.blue(color);
                }
                return 0;
            }
        });

        // colors.alpha
        colors.put("alpha", colors, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    int color = ((Number) args[0]).intValue();
                    return android.graphics.Color.alpha(color);
                }
                return 0;
            }
        });

        // colors.rgb
        colors.put("rgb", colors, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length >= 3) {
                    int r = ((Number) args[0]).intValue();
                    int g = ((Number) args[1]).intValue();
                    int b = ((Number) args[2]).intValue();
                    return android.graphics.Color.rgb(r, g, b);
                }
                return 0;
            }
        });

        // colors.argb
        colors.put("argb", colors, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length >= 4) {
                    int a = ((Number) args[0]).intValue();
                    int r = ((Number) args[1]).intValue();
                    int g = ((Number) args[2]).intValue();
                    int b = ((Number) args[3]).intValue();
                    return android.graphics.Color.argb(a, r, g, b);
                }
                return 0;
            }
        });

        // colors.equals
        colors.put("equals", colors, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length >= 2) {
                    int c1 = ((Number) args[0]).intValue();
                    int c2 = ((Number) args[1]).intValue();
                    return c1 == c2;
                }
                return false;
            }
        });

        scope.put("colors", scope, colors);
    }

    /**
     * 注入http API
     */
    private void injectHttpApi(Scriptable scope) {
        NativeObject http = new NativeObject();

        // http.get
        http.put("get", http, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String url = String.valueOf(args[0]);
                    try {
                        java.net.URL urlObj = new java.net.URL(url);
                        java.net.HttpURLConnection conn = (java.net.HttpURLConnection) urlObj.openConnection();
                        conn.setRequestMethod("GET");
                        conn.setConnectTimeout(10000);
                        conn.setReadTimeout(10000);

                        int responseCode = conn.getResponseCode();

                        NativeObject response = new NativeObject();
                        response.put("statusCode", response, responseCode);
                        response.put("body", response, new BaseFunction() {
                            @Override
                            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                                try {
                                    java.io.BufferedReader reader = new java.io.BufferedReader(
                                        new java.io.InputStreamReader(conn.getInputStream()));
                                    StringBuilder sb = new StringBuilder();
                                    String line;
                                    while ((line = reader.readLine()) != null) {
                                        sb.append(line);
                                    }
                                    reader.close();
                                    return sb.toString();
                                } catch (Exception e) {
                                    return "";
                                }
                            }
                        });
                        response.put("close", response, new BaseFunction() {
                            @Override
                            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                                conn.disconnect();
                                return null;
                            }
                        });

                        return response;
                    } catch (Exception e) {
                        Log.e(TAG, "http.get error: " + url, e);
                        NativeObject errorResponse = new NativeObject();
                        errorResponse.put("statusCode", errorResponse, -1);
                        errorResponse.put("error", errorResponse, e.getMessage());
                        return errorResponse;
                    }
                }
                return null;
            }
        });

        // http.post
        http.put("post", http, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                // 简化实现
                NativeObject response = new NativeObject();
                response.put("statusCode", response, -1);
                return response;
            }
        });

        // http.postJson
        http.put("postJson", http, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                NativeObject response = new NativeObject();
                response.put("statusCode", response, -1);
                return response;
            }
        });

        scope.put("http", scope, http);
    }

    /**
     * 注入requestScreenCapture全局函数
     */
    private void injectRequestScreenCapture(Scriptable scope) {
        scope.put("requestScreenCapture", scope, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return screenshotGranted;
            }
        });
    }

    // ==================== 手势辅助方法 ====================

    private boolean performGesturePress(int x, int y, long duration) {
        AutoJsAccessibilityService service = AutoJsAccessibilityService.getInstance();
        if (service != null) {
            Log.d(TAG, "performGesturePress: " + x + ", " + y + ", " + duration + "ms");
            // 使用无障碍服务执行点击
            return service.performClick(x, y);
        }
        Log.w(TAG, "performGesturePress: AccessibilityService not available");
        return false;
    }

    private boolean performGestureSwipe(int x1, int y1, int x2, int y2, long duration) {
        AutoJsAccessibilityService service = AutoJsAccessibilityService.getInstance();
        if (service != null) {
            Log.d(TAG, "performGestureSwipe: (" + x1 + "," + y1 + ") -> (" + x2 + "," + y2 + ")");
            return service.performSwipe(x1, y1, x2, y2, duration);
        }
        Log.w(TAG, "performGestureSwipe: AccessibilityService not available");
        return false;
    }

    private boolean performBack() {
        AutoJsAccessibilityService service = AutoJsAccessibilityService.getInstance();
        if (service != null) {
            Log.d(TAG, "performBack");
            return service.performBack();
        }
        return false;
    }

    private boolean performHome() {
        AutoJsAccessibilityService service = AutoJsAccessibilityService.getInstance();
        if (service != null) {
            Log.d(TAG, "performHome");
            return service.performHome();
        }
        return false;
    }

    private String getCurrentPackage() {
        try {
            android.app.ActivityManager am = (android.app.ActivityManager) getSystemService(ACTIVITY_SERVICE);
            if (am != null) {
                // 需要USAGE_STATS权限才能获取前台应用
                // 使用无障碍服务获取
                AutoJsAccessibilityService service = AutoJsAccessibilityService.getInstance();
                if (service != null) {
                    return service.getCurrentPackage();
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "getCurrentPackage error", e);
        }
        return null;
    }

    private boolean launchApp(String packageName) {
        try {
            Intent intent = getPackageManager().getLaunchIntentForPackage(packageName);
            if (intent != null) {
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                Log.i(TAG, "launchApp: " + packageName);
                return true;
            }
        } catch (Exception e) {
            Log.e(TAG, "launchApp error: " + packageName, e);
        }
        return false;
    }

    private boolean launchAppByName(String appName) {
        try {
            Intent intent = new Intent(Intent.ACTION_MAIN);
            intent.addCategory(Intent.CATEGORY_LAUNCHER);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            // 简化实现，直接返回false
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    private NativeObject executeShell(String cmd, boolean root) {
        NativeObject result = new NativeObject();
        try {
            Process process;
            if (root) {
                process = Runtime.getRuntime().exec(new String[]{"su", "-c", cmd});
            } else {
                process = Runtime.getRuntime().exec(cmd);
            }

            BufferedReader reader = new BufferedReader(
                new InputStreamReader(process.getInputStream()));
            StringBuilder output = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line).append("\n");
            }
            reader.close();

            int exitCode = process.waitFor();

            result.put("code", result, exitCode);
            result.put("result", result, output.toString());
            result.put("error", result, "");

        } catch (Exception e) {
            Log.e(TAG, "executeShell error: " + cmd, e);
            result.put("code", result, -1);
            result.put("result", result, "");
            result.put("error", result, e.getMessage());
        }
        return result;
    }

    /**
     * 注入auto API
     */
    private void injectAutoApi(Scriptable scope) {
        NativeObject auto = new NativeObject();

        // auto.service
        NativeObject service = new NativeObject();
        auto.put("service", auto, service);

        // auto.setMode
        auto.put("setMode", auto, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return true;
            }
        });

        // auto.setFlags
        auto.put("setFlags", auto, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return true;
            }
        });

        // auto.waitFor
        auto.put("waitFor", auto, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                // 等待无障碍服务
                int timeout = args.length > 0 ? ((Number)args[0]).intValue() : 10000;
                long start = System.currentTimeMillis();
                while (System.currentTimeMillis() - start < timeout) {
                    if (AutoJsAccessibilityService.getInstance() != null) {
                        return true;
                    }
                    try { Thread.sleep(100); } catch (Exception e) {}
                }
                return false;
            }
        });

        // auto.click - 使用无障碍服务点击
        auto.put("click", auto, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length >= 2) {
                    int x = ((Number)args[0]).intValue();
                    int y = ((Number)args[1]).intValue();
                    return performClick(x, y);
                }
                return false;
            }
        });

        scope.put("auto", scope, auto);
    }

    /**
     * 注入device API
     */
    private void injectDeviceApi(Scriptable scope) {
        NativeObject device = new NativeObject();

        DisplayMetrics metrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(metrics);
        Point realSize = new Point();
        getWindowManager().getDefaultDisplay().getRealSize(realSize);

        device.put("width", device, realSize.x);
        device.put("height", device, realSize.y);
        device.put("brand", device, Build.BRAND);
        device.put("model", device, Build.MODEL);
        device.put("serial", device, Build.SERIAL);
        device.put("sdkInt", device, Build.VERSION.SDK_INT);
        device.put("release", device, Build.VERSION.RELEASE);
        device.put("densityDpi", device, metrics.densityDpi);
        device.put("density", device, metrics.density);

        // device.keepScreenOn
        device.put("keepScreenOn", device, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                runOnUiThread(() -> {
                    getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
                });
                return true;
            }
        });

        // device.cancelKeepingAwake
        device.put("cancelKeepingAwake", device, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                runOnUiThread(() -> {
                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
                });
                return true;
            }
        });

        // device.setMusicVolume
        device.put("setMusicVolume", device, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                // 需要权限，静默返回
                return true;
            }
        });

        // device.vibrate
        device.put("vibrate", device, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                // 需要权限，静默返回
                return true;
            }
        });

        scope.put("device", scope, device);
    }

    /**
     * 注入engines API
     */
    private void injectEnginesApi(Scriptable scope) {
        NativeObject engines = new NativeObject();

        // engines.myEngine()
        engines.put("myEngine", engines, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                NativeObject engine = new NativeObject();
                engine.put("cwd", engine, new BaseFunction() {
                    @Override
                    public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                        // APK内脚本固定路径
                        return "/assets/script";
                    }
                });
                engine.put("source", engine, "/assets/script/main.js");
                engine.put("id", engine, 1);
                return engine;
            }
        });

        // engines.execScript
        engines.put("execScript", engines, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return null;
            }
        });

        // engines.stopAll
        engines.put("stopAll", engines, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                scriptRunning = false;
                return true;
            }
        });

        scope.put("engines", scope, engines);
    }

    /**
     * 注入console API
     */
    private void injectConsoleApi(Scriptable scope) {
        NativeObject console = new NativeObject();

        console.put("log", console, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String msg = String.valueOf(args[0]);
                    Log.i(TAG, msg);
                    appendLog(msg);
                }
                return null;
            }
        });

        console.put("info", console, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String msg = "[INFO] " + String.valueOf(args[0]);
                    Log.i(TAG, msg);
                    appendLog(msg);
                }
                return null;
            }
        });

        console.put("warn", console, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String msg = "[WARN] " + String.valueOf(args[0]);
                    Log.w(TAG, msg);
                    appendLog(msg);
                }
                return null;
            }
        });

        console.put("error", console, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String msg = "[ERROR] " + String.valueOf(args[0]);
                    Log.e(TAG, msg);
                    appendLog(msg);
                }
                return null;
            }
        });

        console.put("verbose", console, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String msg = "[VERBOSE] " + String.valueOf(args[0]);
                    Log.v(TAG, msg);
                    appendLog(msg);
                }
                return null;
            }
        });

        console.put("trace", console, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                Log.d(TAG, Log.getStackTraceString(new Exception()));
                return null;
            }
        });

        console.put("time", console, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return System.currentTimeMillis();
            }
        });

        console.put("timeEnd", console, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return System.currentTimeMillis();
            }
        });

        console.put("show", console, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return true;
            }
        });

        console.put("hide", console, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return true;
            }
        });

        console.put("clear", console, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return true;
            }
        });

        console.put("setTitle", console, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return true;
            }
        });

        console.put("setGlobalLogConfig", console, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return true;
            }
        });

        scope.put("console", scope, console);
    }

    /**
     * 注入toast函数
     */
    private void injectToast(Scriptable scope) {
        scope.put("toast", scope, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    final String message = String.valueOf(args[0]);
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();
                        }
                    });
                }
                return null;
            }
        });

        // toastLog
        scope.put("toastLog", scope, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    final String message = String.valueOf(args[0]);
                    Log.i(TAG, message);
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();
                        }
                    });
                }
                return null;
            }
        });
    }

    /**
     * 注入exit函数
     */
    private void injectExit(Scriptable scope) {
        scope.put("exit", scope, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                scriptRunning = false;
                toast("脚本已退出");
                throw new RuntimeException("ScriptExit");
            }
        });
    }

    /**
     * 注入events API
     */
    private void injectEventsApi(Scriptable scope) {
        NativeObject events = new NativeObject();
        final Map<String, List<Function>> eventListeners = new HashMap<>();

        // events.on
        events.put("on", events, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length >= 2 && args[1] instanceof Function) {
                    String eventName = String.valueOf(args[0]);
                    Function callback = (Function) args[1];
                    if (!eventListeners.containsKey(eventName)) {
                        eventListeners.put(eventName, new ArrayList<Function>());
                    }
                    eventListeners.get(eventName).add(callback);
                }
                return null;
            }
        });

        // events.emit
        events.put("emit", events, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length >= 1) {
                    String eventName = String.valueOf(args[0]);
                    List<Function> listeners = eventListeners.get(eventName);
                    if (listeners != null) {
                        Object[] eventArgs = new Object[args.length - 1];
                        System.arraycopy(args, 1, eventArgs, 0, eventArgs.length);
                        for (Function listener : listeners) {
                            try {
                                listener.call(cx, scope, scope, eventArgs);
                            } catch (Exception e) {
                                Log.e(TAG, "Event listener error", e);
                            }
                        }
                    }
                }
                return null;
            }
        });

        // events.removeAllListeners
        events.put("removeAllListeners", events, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                eventListeners.clear();
                return null;
            }
        });

        // events.observeKey
        events.put("observeKey", events, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return true;
            }
        });

        // events.observeTouch
        events.put("observeTouch", events, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return true;
            }
        });

        // events.setTouchEventTimeout
        events.put("setTouchEventTimeout", events, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return true;
            }
        });

        // events.getTouchEventTimeout
        events.put("getTouchEventTimeout", events, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return 100;
            }
        });

        // events.onKeyDown
        events.put("onKeyDown", events, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return true;
            }
        });

        // events.onKeyUp
        events.put("onKeyUp", events, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return true;
            }
        });

        // events.onTouch
        events.put("onTouch", events, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return true;
            }
        });

        // events.removeAllKeyObservers
        events.put("removeAllKeyObservers", events, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return true;
            }
        });

        // events.removeAllTouchObservers
        events.put("removeAllTouchObservers", events, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return true;
            }
        });

        // events.emitter
        NativeObject emitter = new NativeObject();
        emitter.put("on", emitter, events.get("on", emitter));
        emitter.put("emit", emitter, events.get("emit", emitter));
        events.put("emitter", events, emitter);

        scope.put("events", scope, events);
    }

    /**
     * 注入images API
     */
    private void injectImagesApi(Scriptable scope) {
        NativeObject images = new NativeObject();

        // images.requestScreenCapture
        images.put("requestScreenCapture", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return screenshotGranted;
            }
        });

        // images.captureScreen
        images.put("captureScreen", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                Log.d(TAG, "captureScreen called");
                return captureScreenInternal();
            }
        });

        // images.read
        images.put("read", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String path = String.valueOf(args[0]);
                    return loadImage(path);
                }
                return null;
            }
        });

        // images.load
        images.put("load", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String path = String.valueOf(args[0]);
                    return loadImage(path);
                }
                return null;
            }
        });

        // images.copy
        images.put("copy", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return args.length > 0 ? args[0] : null;
            }
        });

        // images.fromBase64
        images.put("fromBase64", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return null;
            }
        });

        // images.toBase64
        images.put("toBase64", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return "";
            }
        });

        // images.fromBytes
        images.put("fromBytes", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return null;
            }
        });

        // images.toBytes
        images.put("toBytes", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return new byte[0];
            }
        });

        // images.clip
        images.put("clip", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return args.length > 0 ? args[0] : null;
            }
        });

        // images.resize
        images.put("resize", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return args.length > 0 ? args[0] : null;
            }
        });

        // images.scale
        images.put("scale", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return args.length > 0 ? args[0] : null;
            }
        });

        // images.rotate
        images.put("rotate", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return args.length > 0 ? args[0] : null;
            }
        });

        // images.concat
        images.put("concat", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return null;
            }
        });

        // images.grayscale
        images.put("grayscale", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return args.length > 0 ? args[0] : null;
            }
        });

        // images.threshold
        images.put("threshold", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return args.length > 0 ? args[0] : null;
            }
        });

        // images.adaptiveThreshold
        images.put("adaptiveThreshold", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return args.length > 0 ? args[0] : null;
            }
        });

        // images.cvtColor
        images.put("cvtColor", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return args.length > 0 ? args[0] : null;
            }
        });

        // images.blur
        images.put("blur", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return args.length > 0 ? args[0] : null;
            }
        });

        // images.medianBlur
        images.put("medianBlur", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return args.length > 0 ? args[0] : null;
            }
        });

        // images.gaussianBlur
        images.put("gaussianBlur", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return args.length > 0 ? args[0] : null;
            }
        });

        // images.inRange
        images.put("inRange", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return args.length > 0 ? args[0] : null;
            }
        });

        // images.invert
        images.put("invert", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return args.length > 0 ? args[0] : null;
            }
        });

        // images.findColor
        images.put("findColor", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return null;
            }
        });

        // images.findColorInRegion
        images.put("findColorInRegion", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return null;
            }
        });

        // images.findColorEquals
        images.put("findColorEquals", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return null;
            }
        });

        // images.findAllPointsForColor
        images.put("findAllPointsForColor", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return new Object[0];
            }
        });

        // images.detectsColor
        images.put("detectsColor", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return false;
            }
        });

        // images.findImage - 在大图中查找小图位置
        images.put("findImage", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                // 支持多种调用形式:
                // findImage(img, template)
                // findImage(img, template, threshold)
                // findImage(img, template, {threshold: 0.8, region: [x, y, w, h]})
                if (args.length < 2) return null;

                Bitmap source = getBitmapFromObject(args[0]);
                Bitmap template = getBitmapFromObject(args[1]);
                if (source == null || template == null) return null;

                double threshold = 0.8;
                int regionX = -1, regionY = -1, regionW = -1, regionH = -1;

                // 解析第三个参数
                if (args.length > 2) {
                    if (args[2] instanceof Number) {
                        threshold = ((Number) args[2]).doubleValue();
                    } else if (args[2] instanceof NativeObject) {
                        NativeObject options = (NativeObject) args[2];

                        // 读取threshold
                        Object thresholdObj = options.get("threshold", options);
                        if (thresholdObj instanceof Number) {
                            threshold = ((Number) thresholdObj).doubleValue();
                        }

                        // 读取region
                        Object regionObj = options.get("region", options);
                        if (regionObj instanceof org.mozilla.javascript.NativeArray) {
                            org.mozilla.javascript.NativeArray region = (org.mozilla.javascript.NativeArray) regionObj;
                            if (region.size() >= 4) {
                                regionX = ((Number) region.get(0)).intValue();
                                regionY = ((Number) region.get(1)).intValue();
                                regionW = ((Number) region.get(2)).intValue();
                                regionH = ((Number) region.get(3)).intValue();
                            }
                        }
                    }
                }

                TemplateMatchResult result = matchTemplateInternal(source, template, threshold, regionX, regionY, regionW, regionH);
                if (result == null) return null;

                NativeObject point = new NativeObject();
                point.put("x", point, result.x);
                point.put("y", point, result.y);
                return point;
            }
        });

        // images.findImageInRegion - 在指定区域内查找小图
        images.put("findImageInRegion", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                // findImageInRegion(img, template, x, y, width, height, threshold)
                if (args.length < 6) return null;
                Bitmap source = getBitmapFromObject(args[0]);
                Bitmap template = getBitmapFromObject(args[1]);
                int regionX = ((Number) args[2]).intValue();
                int regionY = ((Number) args[3]).intValue();
                int regionW = ((Number) args[4]).intValue();
                int regionH = ((Number) args[5]).intValue();
                double threshold = (args.length > 6 && args[6] instanceof Number) ? ((Number) args[6]).doubleValue() : 0.8;

                TemplateMatchResult result = matchTemplateInternal(source, template, threshold, regionX, regionY, regionW, regionH);
                if (result == null) return null;

                NativeObject point = new NativeObject();
                point.put("x", point, result.x);
                point.put("y", point, result.y);
                return point;
            }
        });

        // images.matchTemplate - 返回详细匹配结果
        images.put("matchTemplate", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                // matchTemplate(img, template, threshold)
                if (args.length < 2) {
                    NativeObject empty = new NativeObject();
                    empty.put("point", empty, null);
                    empty.put("similarity", empty, 0.0);
                    return empty;
                }
                Bitmap source = getBitmapFromObject(args[0]);
                Bitmap template = getBitmapFromObject(args[1]);
                double threshold = (args.length > 2 && args[2] instanceof Number) ? ((Number) args[2]).doubleValue() : 0.7;

                TemplateMatchResult matchResult = matchTemplateInternal(source, template, threshold, -1, -1, -1, -1);

                NativeObject result = new NativeObject();
                if (matchResult != null) {
                    NativeObject point = new NativeObject();
                    point.put("x", point, matchResult.x);
                    point.put("y", point, matchResult.y);
                    result.put("point", result, point);
                    result.put("similarity", result, matchResult.similarity);
                } else {
                    result.put("point", result, null);
                    result.put("similarity", result, 0.0);
                }
                return result;
            }
        });

        // images.detectsImage
        images.put("detectsImage", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return false;
            }
        });

        // images.findMultiColors
        images.put("findMultiColors", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return null;
            }
        });

        // images.findPointsForColor
        images.put("findPointsForColor", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return new Object[0];
            }
        });

        // images.pixel
        images.put("pixel", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return 0;
            }
        });

        // images.readPixels
        images.put("readPixels", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return null;
            }
        });

        // images.save
        images.put("save", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return true;
            }
        });

        // images.fromImage
        images.put("fromImage", images, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return args.length > 0 ? args[0] : null;
            }
        });

        scope.put("images", scope, images);
    }

    /**
     * 注入files API
     */
    private void injectFilesApi(Scriptable scope) {
        NativeObject files = new NativeObject();

        // files.isFile
        files.put("isFile", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String path = String.valueOf(args[0]);
                    return new File(path).isFile();
                }
                return false;
            }
        });

        // files.isDir
        files.put("isDir", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String path = String.valueOf(args[0]);
                    return new File(path).isDirectory();
                }
                return false;
            }
        });

        // files.isEmptyDir
        files.put("isEmptyDir", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String path = String.valueOf(args[0]);
                    File dir = new File(path);
                    return dir.isDirectory() && dir.listFiles() != null && dir.listFiles().length == 0;
                }
                return true;
            }
        });

        // files.join
        files.put("join", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    StringBuilder sb = new StringBuilder(String.valueOf(args[0]));
                    for (int i = 1; i < args.length; i++) {
                        String part = String.valueOf(args[i]);
                        if (!sb.toString().endsWith("/") && !part.startsWith("/")) {
                            sb.append("/");
                        }
                        sb.append(part);
                    }
                    return sb.toString();
                }
                return "";
            }
        });

        // files.create
        files.put("create", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String path = String.valueOf(args[0]);
                    try {
                        File file = new File(path);
                        File parent = file.getParentFile();
                        if (parent != null && !parent.exists()) {
                            parent.mkdirs();
                        }
                        return file.createNewFile();
                    } catch (Exception e) {
                        return false;
                    }
                }
                return false;
            }
        });

        // files.createWithDirs
        files.put("createWithDirs", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String path = String.valueOf(args[0]);
                    try {
                        File file = new File(path);
                        File parent = file.getParentFile();
                        if (parent != null) {
                            parent.mkdirs();
                        }
                        return file.createNewFile();
                    } catch (Exception e) {
                        return false;
                    }
                }
                return false;
            }
        });

        // files.exists
        files.put("exists", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String path = String.valueOf(args[0]);
                    return new File(path).exists();
                }
                return false;
            }
        });

        // files.ensureDir
        files.put("ensureDir", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String path = String.valueOf(args[0]);
                    File dir = new File(path);
                    if (!dir.exists()) {
                        return dir.mkdirs();
                    }
                    return true;
                }
                return false;
            }
        });

        // files.read
        files.put("read", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String path = String.valueOf(args[0]);
                    try {
                        return readFileContent(path);
                    } catch (Exception e) {
                        return "";
                    }
                }
                return "";
            }
        });

        // files.readBytes
        files.put("readBytes", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String path = String.valueOf(args[0]);
                    try {
                        File file = new File(path);
                        FileInputStream fis = new FileInputStream(file);
                        byte[] bytes = new byte[(int) file.length()];
                        fis.read(bytes);
                        fis.close();
                        return bytes;
                    } catch (Exception e) {
                        return new byte[0];
                    }
                }
                return new byte[0];
            }
        });

        // files.write
        files.put("write", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length >= 2) {
                    String path = String.valueOf(args[0]);
                    String content = String.valueOf(args[1]);
                    try {
                        FileOutputStream fos = new FileOutputStream(path);
                        fos.write(content.getBytes());
                        fos.close();
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }
                return false;
            }
        });

        // files.writeBytes
        files.put("writeBytes", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length >= 2) {
                    String path = String.valueOf(args[0]);
                    Object bytesObj = args[1];
                    try {
                        FileOutputStream fos = new FileOutputStream(path);
                        if (bytesObj instanceof byte[]) {
                            fos.write((byte[]) bytesObj);
                        }
                        fos.close();
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }
                return false;
            }
        });

        // files.append
        files.put("append", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length >= 2) {
                    String path = String.valueOf(args[0]);
                    String content = String.valueOf(args[1]);
                    try {
                        FileOutputStream fos = new FileOutputStream(path, true);
                        fos.write(content.getBytes());
                        fos.close();
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }
                return false;
            }
        });

        // files.appendBytes
        files.put("appendBytes", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return false;
            }
        });

        // files.copy
        files.put("copy", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length >= 2) {
                    String fromPath = String.valueOf(args[0]);
                    String toPath = String.valueOf(args[1]);
                    try {
                        copyFile(new File(fromPath), new File(toPath));
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }
                return false;
            }
        });

        // files.move
        files.put("move", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length >= 2) {
                    String fromPath = String.valueOf(args[0]);
                    String toPath = String.valueOf(args[1]);
                    try {
                        File from = new File(fromPath);
                        File to = new File(toPath);
                        File parent = to.getParentFile();
                        if (parent != null) {
                            parent.mkdirs();
                        }
                        return from.renameTo(to);
                    } catch (Exception e) {
                        return false;
                    }
                }
                return false;
            }
        });

        // files.rename
        files.put("rename", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length >= 2) {
                    String path = String.valueOf(args[0]);
                    String newName = String.valueOf(args[1]);
                    try {
                        File file = new File(path);
                        File newFile = new File(file.getParent(), newName);
                        return file.renameTo(newFile);
                    } catch (Exception e) {
                        return false;
                    }
                }
                return false;
            }
        });

        // files.renameWithoutExtension
        files.put("renameWithoutExtension", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return false;
            }
        });

        // files.getName
        files.put("getName", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String path = String.valueOf(args[0]);
                    return new File(path).getName();
                }
                return "";
            }
        });

        // files.getNameWithoutExtension
        files.put("getNameWithoutExtension", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String name = new File(String.valueOf(args[0])).getName();
                    int dot = name.lastIndexOf('.');
                    return dot > 0 ? name.substring(0, dot) : name;
                }
                return "";
            }
        });

        // files.getExtension
        files.put("getExtension", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String name = new File(String.valueOf(args[0])).getName();
                    int dot = name.lastIndexOf('.');
                    return dot > 0 ? name.substring(dot + 1) : "";
                }
                return "";
            }
        });

        // files.remove
        files.put("remove", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String path = String.valueOf(args[0]);
                    return new File(path).delete();
                }
                return false;
            }
        });

        // files.removeDir
        files.put("removeDir", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String path = String.valueOf(args[0]);
                    return deleteDirectory(new File(path));
                }
                return false;
            }
        });

        // files.getSdcardPath
        files.put("getSdcardPath", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return Environment.getExternalStorageDirectory().getAbsolutePath();
            }
        });

        // files.cwd
        files.put("cwd", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                return getFilesDir().getAbsolutePath();
            }
        });

        // files.path
        files.put("path", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    return String.valueOf(args[0]);
                }
                return "";
            }
        });

        // files.listDir
        files.put("listDir", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String path = String.valueOf(args[0]);
                    File dir = new File(path);
                    if (dir.isDirectory()) {
                        File[] files = dir.listFiles();
                        if (files != null) {
                            String[] names = new String[files.length];
                            for (int i = 0; i < files.length; i++) {
                                names[i] = files[i].getName();
                            }
                            return cx.newArray(scope, names);
                        }
                    }
                }
                return cx.newArray(scope, new String[0]);
            }
        });

        // files.getLastModified
        files.put("getLastModified", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String path = String.valueOf(args[0]);
                    return new File(path).lastModified();
                }
                return 0L;
            }
        });

        // files.getSize
        files.put("getSize", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String path = String.valueOf(args[0]);
                    return new File(path).length();
                }
                return 0L;
            }
        });

        // files.stat - 返回文件状态信息
        files.put("stat", files, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String path = String.valueOf(args[0]);
                    File file = new File(path);
                    if (file.exists()) {
                        NativeObject stat = new NativeObject();
                        stat.put("size", stat, file.length());
                        stat.put("lastModified", stat, file.lastModified());
                        stat.put("isFile", stat, file.isFile());
                        stat.put("isDirectory", stat, file.isDirectory());
                        stat.put("canRead", stat, file.canRead());
                        stat.put("canWrite", stat, file.canWrite());
                        stat.put("path", stat, file.getAbsolutePath());
                        stat.put("name", stat, file.getName());
                        return stat;
                    }
                }
                return null;
            }
        });

        scope.put("files", scope, files);

        // require函数
        scope.put("require", scope, new BaseFunction() {
            @Override
            public Object call(org.mozilla.javascript.Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
                if (args.length > 0) {
                    String modulePath = String.valueOf(args[0]);
                    String assetPath;

                    // 处理路径 - 所有路径都映射到assets/script目录
                    if (modulePath.startsWith("/assets/script/")) {
                        assetPath = modulePath.substring("/assets/script/".length());
                    } else if (modulePath.startsWith("/assets/")) {
                        assetPath = modulePath.substring("/assets/".length());
                    } else if (modulePath.startsWith("./")) {
                        assetPath = modulePath.substring(2);
                    } else if (modulePath.startsWith("/")) {
                        assetPath = modulePath.substring(1);
                    } else {
                        assetPath = modulePath;
                    }

                    try {
                        String moduleContent = readAssetFile(assetPath);

                        // 创建模块作用域
                        Scriptable moduleScope = cx.newObject(scope);
                        moduleScope.setParentScope(scope);

                        NativeObject moduleExports = new NativeObject();
                        moduleScope.put("exports", moduleScope, moduleExports);
                        NativeObject moduleObj = new NativeObject();
                        moduleObj.put("exports", moduleObj, moduleExports);
                        moduleScope.put("module", moduleScope, moduleObj);

                        // 执行模块
                        cx.evaluateString(moduleScope, moduleContent, modulePath, 1, null);

                        // 返回exports
                        Object exports = moduleScope.get("exports", moduleScope);
                        if (exports == Scriptable.NOT_FOUND) {
                            return moduleExports;
                        }
                        return exports;
                    } catch (Exception e) {
                        Log.e(TAG, "Failed to load module: " + modulePath + " (assetPath: " + assetPath + ")", e);
                        throw new RuntimeException("Cannot find module: " + modulePath);
                    }
                }
                return null;
            }
        });
    }

    // ==================== 辅助方法 ====================

    private boolean performClick(int x, int y) {
        AutoJsAccessibilityService service = AutoJsAccessibilityService.getInstance();
        if (service != null) {
            // 使用无障碍服务点击
            // 简化实现
            Log.d(TAG, "Perform click at: " + x + ", " + y);
            return true;
        }
        return false;
    }

    private Object loadImage(String path) {
        try {
            // 尝试从assets加载
            if (path.startsWith("/assets/")) {
                path = path.substring("/assets/".length());
            }
            if (path.startsWith("script/")) {
                // 图片可能在images子目录
            }
            InputStream is = getAssets().open(path);
            Bitmap bitmap = android.graphics.BitmapFactory.decodeStream(is);
            is.close();
            if (bitmap != null) {
                NativeObject img = new NativeObject();
                img.put("width", img, bitmap.getWidth());
                img.put("height", img, bitmap.getHeight());
                img.put("_bitmap", img, bitmap);
                return img;
            }
        } catch (Exception e) {
            Log.e(TAG, "Failed to load image: " + path, e);
        }
        return null;
    }

    private String readAssetFile(String filename) throws Exception {
        InputStream is = getAssets().open(filename);
        BufferedReader reader = new BufferedReader(new InputStreamReader(is, "UTF-8"));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            sb.append(line).append("\n");
        }
        reader.close();
        return sb.toString();
    }

    private String readFileContent(String path) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(path), "UTF-8"));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            sb.append(line).append("\n");
        }
        reader.close();
        return sb.toString();
    }

    private void copyFile(File from, File to) throws Exception {
        File parent = to.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }
        FileInputStream fis = new FileInputStream(from);
        FileOutputStream fos = new FileOutputStream(to);
        byte[] buffer = new byte[8192];
        int len;
        while ((len = fis.read(buffer)) > 0) {
            fos.write(buffer, 0, len);
        }
        fos.close();
        fis.close();
    }

    private boolean deleteDirectory(File dir) {
        if (dir.isDirectory()) {
            File[] children = dir.listFiles();
            if (children != null) {
                for (File child : children) {
                    deleteDirectory(child);
                }
            }
        }
        return dir.delete();
    }

    // ==================== 模板匹配相关方法 ====================

    /**
     * 从NativeObject中提取Bitmap对象
     */
    private Bitmap getBitmapFromObject(Object imgObj) {
        if (imgObj == null) return null;
        if (imgObj instanceof Bitmap) return (Bitmap) imgObj;
        if (imgObj instanceof NativeObject) {
            Object bitmap = ((NativeObject) imgObj).get("_bitmap", (NativeObject) imgObj);
            if (bitmap instanceof Bitmap) return (Bitmap) bitmap;
        }
        return null;
    }

    /**
     * 模板匹配内部类 - 存储匹配结果
     */
    private static class TemplateMatchResult {
        int x;
        int y;
        double similarity;

        TemplateMatchResult(int x, int y, double similarity) {
            this.x = x;
            this.y = y;
            this.similarity = similarity;
        }
    }

    /**
     * 核心模板匹配算法 - 滑动窗口+归一化相关系数
     * @param source 源图像
     * @param template 模板图像
     * @param threshold 相似度阈值 (0.0-1.0)
     * @param regionX 搜索区域X起点 (-1表示全图)
     * @param regionY 搜索区域Y起点
     * @param regionW 搜索区域宽度
     * @param regionH 搜索区域高度
     * @return 匹配结果或null
     */
    private TemplateMatchResult matchTemplateInternal(Bitmap source, Bitmap template, double threshold,
                                                       int regionX, int regionY, int regionW, int regionH) {
        if (source == null || template == null) return null;

        int srcW = source.getWidth();
        int srcH = source.getHeight();
        int tplW = template.getWidth();
        int tplH = template.getHeight();

        // 模板不能大于源图
        if (tplW > srcW || tplH > srcH) return null;

        // 确定搜索区域
        int startX = (regionX >= 0) ? Math.max(0, regionX) : 0;
        int startY = (regionY >= 0) ? Math.max(0, regionY) : 0;
        int endX = (regionW > 0) ? Math.min(startX + regionW - tplW, srcW - tplW) : (srcW - tplW);
        int endY = (regionH > 0) ? Math.min(startY + regionH - tplH, srcH - tplH) : (srcH - tplH);

        // 边界检查
        if (startX > endX || startY > endY) return null;

        // 提取模板像素
        int[] tplPixels = new int[tplW * tplH];
        template.getPixels(tplPixels, 0, tplW, 0, 0, tplW, tplH);

        // 计算模板均值（用于归一化相关系数）
        double tplMean = 0;
        for (int px : tplPixels) {
            tplMean += ((px >> 16) & 0xFF) + ((px >> 8) & 0xFF) + (px & 0xFF);
        }
        tplMean /= (tplPixels.length * 3.0);

        // 计算模板标准差
        double tplStd = 0;
        for (int px : tplPixels) {
            double v = ((px >> 16) & 0xFF) + ((px >> 8) & 0xFF) + (px & 0xFF) - tplMean * 3;
            tplStd += v * v;
        }
        tplStd = Math.sqrt(tplStd / (tplPixels.length * 3.0));
        if (tplStd < 0.001) tplStd = 1.0; // 避免除零

        // 滑动窗口搜索
        TemplateMatchResult bestMatch = null;
        double bestSimilarity = -1;

        // 采样步长（大图时加速）
        int step = (srcW > 500 || srcH > 500) ? 2 : 1;
        int[] srcPixels = new int[tplW * tplH];

        for (int y = startY; y <= endY; y += step) {
            for (int x = startX; x <= endX; x += step) {
                // 提取源图像块
                source.getPixels(srcPixels, 0, tplW, x, y, tplW, tplH);

                // 计算源块均值
                double srcMean = 0;
                for (int px : srcPixels) {
                    srcMean += ((px >> 16) & 0xFF) + ((px >> 8) & 0xFF) + (px & 0xFF);
                }
                srcMean /= (srcPixels.length * 3.0);

                // 计算源块标准差和互相关
                double srcStd = 0;
                double correlation = 0;
                for (int i = 0; i < srcPixels.length; i++) {
                    double srcV = ((srcPixels[i] >> 16) & 0xFF) + ((srcPixels[i] >> 8) & 0xFF) + (srcPixels[i] & 0xFF) - srcMean * 3;
                    double tplV = ((tplPixels[i] >> 16) & 0xFF) + ((tplPixels[i] >> 8) & 0xFF) + (tplPixels[i] & 0xFF) - tplMean * 3;
                    srcStd += srcV * srcV;
                    correlation += srcV * tplV;
                }
                srcStd = Math.sqrt(srcStd / (srcPixels.length * 3.0));
                if (srcStd < 0.001) srcStd = 1.0;

                // 归一化相关系数
                double similarity = correlation / (srcStd * tplStd * srcPixels.length * 3.0);

                if (similarity > bestSimilarity) {
                    bestSimilarity = similarity;
                    bestMatch = new TemplateMatchResult(x, y, similarity);
                }
            }
        }

        // 阈值检查
        if (bestMatch != null && bestMatch.similarity >= threshold) {
            return bestMatch;
        }
        return null;
    }

    // ==================== 截图相关方法 ====================

    /**
     * 使用MediaProjection截取屏幕
     * @return 包装后的Bitmap对象，包含width、height属性和_bitmap引用
     */
    private Object captureScreenInternal() {
        if (!screenshotGranted || imageReader == null) {
            Log.e(TAG, "captureScreenInternal: screenshot not granted or imageReader is null");
            return null;
        }

        try {
            Image image = imageReader.acquireLatestImage();
            if (image == null) {
                Log.d(TAG, "captureScreenInternal: no image available, returning last cached bitmap");
                return wrapBitmap(lastScreenBitmap);
            }

            try {
                Image.Plane[] planes = image.getPlanes();
                if (planes == null || planes.length == 0) {
                    return wrapBitmap(lastScreenBitmap);
                }

                Image.Plane plane = planes[0];
                ByteBuffer buffer = plane.getBuffer();
                int pixelStride = plane.getPixelStride();
                int rowStride = plane.getRowStride();
                int rowPadding = rowStride - pixelStride * screenWidth;

                // 创建Bitmap
                Bitmap bitmap = Bitmap.createBitmap(
                    screenWidth + rowPadding / pixelStride,
                    screenHeight,
                    Bitmap.Config.ARGB_8888
                );
                bitmap.copyPixelsFromBuffer(buffer);

                // 裁剪掉多余的部分
                if (rowPadding > 0) {
                    bitmap = Bitmap.createBitmap(bitmap, 0, 0, screenWidth, screenHeight);
                }

                // 缓存Bitmap
                if (lastScreenBitmap != null && !lastScreenBitmap.isRecycled()) {
                    lastScreenBitmap.recycle();
                }
                lastScreenBitmap = bitmap;

                Log.d(TAG, "captureScreenInternal: captured bitmap " + bitmap.getWidth() + "x" + bitmap.getHeight());
                return wrapBitmap(bitmap);

            } finally {
                image.close();
            }
        } catch (Exception e) {
            Log.e(TAG, "captureScreenInternal error", e);
            return wrapBitmap(lastScreenBitmap);
        }
    }

    /**
     * 将Bitmap包装成JS可用的NativeObject
     */
    private Object wrapBitmap(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }

        NativeObject img = new NativeObject();
        img.put("width", img, bitmap.getWidth());
        img.put("height", img, bitmap.getHeight());
        img.put("_bitmap", img, bitmap);
        return img;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        // 清理MediaProjection资源
        if (virtualDisplay != null) {
            virtualDisplay.release();
            virtualDisplay = null;
        }
        if (imageReader != null) {
            imageReader.setOnImageAvailableListener(null, null);
            imageReader = null;
        }
        if (mediaProjection != null) {
            mediaProjection.stop();
            mediaProjection = null;
        }
        if (lastScreenBitmap != null && !lastScreenBitmap.isRecycled()) {
            lastScreenBitmap.recycle();
            lastScreenBitmap = null;
        }
    }
}
