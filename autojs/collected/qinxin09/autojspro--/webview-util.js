/* eslint-disable */
let __useX5Core = false
const path = require('path')
const {
    RESULT_OK
} = require('./CODE')
const dialogs = require('dialogs')
dialogs.setDefaultDialogType('app') // default app
const engines = require('engines')
let fileChooserType = {
    fromCamera: false,
    captureUri: null,
}
const confirmDialog = (title, btn, activity, msg, confirm, cancel) => {
    const MaterialAlertDialogBuilder = com.google.android.material.dialog.MaterialAlertDialogBuilder

    const dialog = new MaterialAlertDialogBuilder(activity)
        .setTitle(title)
        .setMessage(msg)
        .setNegativeButton(btn.negative, cancel)
        .setPositiveButton(btn.postive, confirm)
    const colors = require('color')

    function getBackgroundDrawable(color) {
        const GradientDrawable = android.graphics.drawable.GradientDrawable
        let gradientDrawable = new GradientDrawable()
        gradientDrawable.setShape(GradientDrawable.RECTANGLE)
        gradientDrawable.setColor(colors.toColorInt(color))
        gradientDrawable.setCornerRadius(60)
        //gradientDrawable.setSize(50, 50);
        return gradientDrawable
    }

    dialog.setBackground(getBackgroundDrawable(0xff999999))
    dialog.show()
}
const scriptUtils = {
    onDownload: `
window.onDownloadClick = (url, filename) => {
    fetch(url)
        .then(response => response.blob())
        .then(blob => {
            const reader = new FileReader();
            reader.onloadend = () => {
                const base64Data = reader.result.split(',')[1]; // 提取 Base64
                console.error("调用")
                AndroidBridge.base64ToFile(base64Data, filename, true); // 调用原生接口
            };
            reader.readAsDataURL(blob);
        });
}
// 保存原生 click 方法
window.originalClick = HTMLAnchorElement.prototype.click

// 劫持 click 方法
HTMLAnchorElement.prototype.click = function () {
    // 捕获 download 属性值
    const __downloadName = this.download
    const __href = this.href
    console.log('捕获到下载文件名:', __downloadName)

    if (__href && __downloadName) {
        window.onDownloadClick(__href, __downloadName);
    } else {
        // 执行原生 click 逻辑
        window.originalClick.call(this)

        // 可选：发送文件名到后台或存储
        // window.trackDownload(downloadName);
    }
}
window.startScan = () => {
    AndroidBridge.callAndroidInUI("scan-qrcode");
}
console.error('onPageFinished')
window._bak_writeText=window.navigator.clipboard.writeText
window.navigator.clipboard.writeText=function(...args){
    AndroidBridge.callAndroidInUI(JSON.stringify({type:"copy",data:args[0]}));
    return Promise.resolve(true)
}
                    `
}

async function init(
    activity,
    webviewContentView,
    fullscreenContainer,
    options = {}
) {
    options = {
        url: null,
        hideZoomControl: true,
        ...options
    }
    const {
        showToast
    } = require('toast')
    const app = require('app')
    const $java = $autojs.java
    const ActivityResultContracts = androidx.activity.result.contract.ActivityResultContracts
    const View = android.view.View
    let WebChromeClient = null
    const ActivityResultCallback = androidx.activity.result.ActivityResultCallback
    const ContextCompat = androidx.core.content.ContextCompat;
    const ActivityCompat = androidx.core.content.ActivityCompat;
    const PackageManager = android.content.pm.PackageManager;
    const CAMERA_PERMISSION_REQUEST = 250;
    const CAPTURE_IMG_RQ = 260
    const Build = android.os.Build
    const WindowManager = android.view.WindowManager
    const ActivityInfo = android.content.pm.ActivityInfo
    const Intent = android.content.Intent
    const Uri = android.net.Uri
    const FrameLayout = android.widget.FrameLayout
    const DownloadManager = android.app.DownloadManager
    const Context = android.content.Context
    const MediaStore = android.provider.MediaStore
    const ContentValues = android.content.ContentValues
    const Environment = android.os.Environment;
    const System = java.lang.System;
    const FileProvider = androidx.core.content.FileProvider;
    // 定义全局变量存储回调引用
    let filePathCallback = null
    let fileChooserResultLauncher = null
    const registChooseFileResult = () => {
        const startActivityForResult = new ActivityResultContracts.StartActivityForResult()
        const activityResultCallback = new ActivityResultCallback({
            // 处理返回的文件URI
            // 在onActivityResult中获取文件路径并传递给WebView：
            onActivityResult: (result) => {
                console.error('onActivityResult')
                const resultCode = result.getResultCode()
                console.log("resultCode=", resultCode);
                if (resultCode === RESULT_OK) {
                    const data = result.getData()
                    let uris = java.lang.reflect.Array.newInstance(
                        java.lang.Class.forName('android.net.Uri'),
                        1
                    )
                    if (data != null) {
                        // parse解析不靠谱，手动URI数组
                        const clipData = data.getClipData()
                        let length = clipData == null ? 1 : clipData.getItemCount()
                        uris = java.lang.reflect.Array.newInstance(
                            java.lang.Class.forName('android.net.Uri'),
                            length
                        )
                        if (clipData != null) {
                            // 是多选
                            for (let i = 0; i < length; i++) {
                                const uri = clipData.getItemAt(i).getUri()
                                uris[i] = uri
                            }
                        } else if (data.getData() != null) {
                            uris[0] = data.getData()
                        }


                    } else if (fileChooserType.fromCamera && fileChooserType.captureUri) {
                        uris[0] = fileChooserType.captureUri;
                        fileChooserType.fromCamera = false
                        fileChooserType.captureUri = null
                    }
                    if (filePathCallback) {
                        console.log({
                            uris
                        })
                        filePathCallback.onReceiveValue(uris)
                    }

                } else {
                    // 用户取消选择时需调用
                    filePathCallback.onReceiveValue(null)
                }
                filePathCallback = null // 清空引用
            }
        })
        fileChooserResultLauncher = activity.registerForActivityResult(
            startActivityForResult,
            activityResultCallback
        )
    }
    // 必须在Activity的onStart之前注册，由于要await不能放到后面，否则注册失败无法选择文件
    registChooseFileResult()
    const WebView = __useX5Core ? com.scave.X5WebView : android.webkit.WebView
    // const WebViewClient = android.webkit.WebViewClient;
    // WebChromeClient = android.webkit.WebChromeClient;
    // const WebSettings = android.webkit.WebSettings;

    const WebViewClient = __useX5Core ? com.tencent.smtt.sdk.WebViewClient : android.webkit.WebViewClient
    WebChromeClient = __useX5Core ? com.tencent.smtt.sdk.WebChromeClient : android.webkit.WebChromeClient
    const WebSettings = __useX5Core ? com.tencent.smtt.sdk.WebSettings : android.webkit.WebSettings


    let AndroidBridge = new com.qx.util.JSInterface().setCallback(
        new com.qx.util.JSInterface$Callback({
            callback: (msg) => {
                // android.util.Toast.makeText(activity)
                // console.error(msg)
                if (msg == 'scan-qrcode') {
                    engines.execScriptFile('./scan-qrcode.js', {
                        arguments: {
                            // 可自定义的json对象
                            serverEngineId: engines.myEngine().id,
                            title: '扫码',
                            content: '扫码...'
                        }
                        // workingDirectory: path.resolve()
                    })
                } else {
                    try {
                        const data = JSON.parse(msg)
                        switch (data.type) {
                            case 'copy':
                                let clipboard = activity.getSystemService(android.content.Context.CLIPBOARD_SERVICE)
                                let clip = android.content.ClipData.newPlainText('Copied Text', data.data)
                                clipboard.setPrimaryClip(clip)
                                return true
                            default:
                                return false
                        }
                    } catch (e) {
                        console.error('不知道处理类型的数据', data)
                    }
                }
                showToast('this is callback')
            },
            error: () => {
                console.error('下载失败')
            },
            success: (filePath) => {
                confirmDialog(
                    '下载完毕', {
                    negative: '取消',
                    postive: '打开'
                },
                    activity,
                    '查看' + filePath,
                    () => {
                        app.viewFile(filePath)
                    },
                    () => { }
                )
            }
        })
    )

    const AndroidWebViewClient = await $java.defineClass(
        class AndroidWebViewClient extends WebViewClient {
            onPageStarted(webView, url, bitmap) {
                console.error('页面正在加载')
            }
            onPageFinished(webview, curUrl) {
                console.error('页面加载完成', curUrl)
                webview.evaluateJavascript(scriptUtils.onDownload, null)
            }
            shouldOverrideUrlLoading(webView, request) {
                console.error('shouldOverrideUrlLoading')
                try {
                    if (request.startsWith('http://') || request.startsWith('https://')) {
                        webView.loadUrl(request)
                        return false
                    } else {
                        confirm('允许网页打开APP？').then((value) => {
                            //当点击确定后会执行这里, value为true或false, 表示点击"确定"或"取消"
                            if (value) {
                                let uri = Uri.parse(request)
                                activity.startActivity(
                                    new Intent(Intent.ACTION_VIEW)
                                        .setData(uri)
                                        .addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP)
                                )
                            }
                        })
                    }
                    // 返回true代表自定义处理，返回false代表触发webview加载
                    return true
                } catch (e) {
                    if (e.javaException instanceof android.content.ActivityNotFoundException) {
                        webView.loadUrl(url)
                    } else {
                        console.trace(e)
                        //toastLog('无法打开URL: ' + url);
                    }
                }
                return false
            }
        }
    )
    // 全屏播放核心实现
    // 通过重写onShowCustomView()和onHideCustomView()处理全屏事件
    const AndroidWebChromeClient = await $java.defineClass(
        class AndroidWebChromeClient extends WebChromeClient {
            // 横屏时，显示视频的view

            constructor() {
                super()
                fullScreenConfig.constructor(this)
                fileConfig.handleWebView(WebViewInstance)
            }
            onConsoleMessage(consoleMessage) {
                console.error('onConsoleMessage')
                let message = consoleMessage.message()
                let line = consoleMessage.lineNumber()
                var sourceID = consoleMessage.sourceId()
                console.log({
                    message,
                    line
                })
                return false //源码里是false，不知原因
            }
            onShowCustomView(view, callback) {
                fullScreenConfig.onShowCustomView(this, view, callback)
            }
            onHideCustomView() {
                fullScreenConfig.onHideCustomView(this)
            }
            onReceivedTitle(webView, title) {
                console.error('标题：' + title)
            }
            onReceivedIcon(webView, icon) {
                console.error('图标：' + icon)
            }
            onShowFileChooser(webView, mfilePathCallback, fileChooserParams) {
                try {
                    let t = fileConfig.onShowFileChooser(webView, mfilePathCallback, fileChooserParams)
                    console.log(t)
                    return t
                } catch (e) {
                    console.error("onShowFileChooser", e)
                    return true
                }
            }
        }
    )
    const WebViewInstance = new WebView(activity, null)
    __useX5Core && WebViewInstance.init()
    webviewContentView.addView(WebViewInstance)
    fullscreenContainer.setVisibility(View.GONE) // 默认隐藏
    const fullScreenConfig = {
        constructor(client) {
            client.customView = null
            client.customViewCallback = null
        },
        onShowCustomView(client, view, callback) {
            // 进入全屏：隐藏WebView，添加全屏视图
            console.error('进入全屏：隐藏WebView，添加全屏视图')
            fullscreenContainer.setVisibility(View.VISIBLE) // 显示容器
            fullscreenContainer.addView(view)
            client.customView = view

            client.customViewCallback = callback
            activity.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE) // 横屏
            activity.getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN) // 隐藏状态栏

            // 重绘
            fullscreenContainer.postInvalidate()
        },
        onHideCustomView(client) {
            // 退出全屏：移除全屏视图，恢复WebView
            console.error(' 退出全屏：移除全屏视图，恢复WebView')
            if (client.customView != null) {
                fullscreenContainer.removeAllViews() // 移除全屏视图
                fullscreenContainer.setVisibility(View.GONE) // 隐藏容器
                client.customViewCallback.onCustomViewHidden()
                client.customView = null
                activity.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT) // 竖屏
                activity.getWindow().clearFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN)

                // 强制布局刷新（针对部分厂商设备）
                fullscreenContainer.post(() => {
                    fullscreenContainer.setVisibility(View.GONE)
                    fullscreenContainer.removeAllViews()
                })
            }
        }
    }
    const fileConfig = {
        // 配置WebView
        // 启用JavaScript和文件访问权限：
        handleWebView: async (webview) => {
            console.error({
                DOWNLOAD_SERVICE: Context.DOWNLOAD_SERVICE
            })
            let settings = WebViewInstance.getSettings()
            settings.setJavaScriptEnabled(true)
            settings.setAllowFileAccess(true)
            settings.setAllowFileAccessFromFileURLs(true) // ajax

            webview.addJavascriptInterface(AndroidBridge, 'AndroidBridge')
            webview.setDownloadListener(
                async (url, userAgent, contentDisposition, mimeType, contentLength) => {
                    console.log({
                        contentDisposition
                    })
                    const name = await dialogs.showInputDialog(url, '输入文件名')
                    if (name != '') {
                        console.log(`hello, ${name}`)
                    }
                    if (url.startsWith('http') || url.startsWith('https')) {
                        const request = new DownloadManager.Request(Uri.parse(url))
                        request.setNotificationVisibility(
                            DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED
                        )
                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, fileName)
                        const dm = activity.getSystemService(DOWNLOAD_SERVICE)
                        dm.enqueue(request)
                    } else {
                        console.error('暂不支持blob')
                    }
                    console.log(url)
                }
            )
        },
        // 处理文件选择回调
        // 重写WebChromeClient的onShowFileChooser方法，启动文件选择器：
        onShowFileChooser: (webView, mfilePathCallback, fileChooserParams) => {
            function openFileChooser() {
                let intent = null
                // 通过这个方法区分 具体是拍照
                fileChooserType.fromCamera = fileChooserParams.isCaptureEnabled();
                if (fileChooserType.fromCamera) {
                    if (ContextCompat.checkSelfPermission(activity, android.Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                        const permissions = java.lang.reflect.Array.newInstance(
                            java.lang.Class.forName('java.lang.String'),
                            1
                        )
                        permissions[0] = "android.Manifest.permission.CAMERA"
                        // If camera permission is not granted, request it
                        ActivityCompat.requestPermissions(activity, permissions, CAMERA_PERMISSION_REQUEST)
                    } else {
                        intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                        let packageManager = activity.getPackageManager()
                        if (intent.resolveActivity(packageManager) != null) {
                            let contentValues = new ContentValues(2)
                            // 拍完保存在Pictures，这里并不需要写文件权限，后续读取是否需要最好加上
                            contentValues.put(MediaStore.Images.Media.DISPLAY_NAME, 'temp.jpg')
                            contentValues.put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
                            // 👇 关键：Android 10+ 建议指定目录
                            if (true && Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                                contentValues.put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES);
                            }
                            // let o = MediaStore.Images.Media
                            // for (let i in o) {
                            //     console.log(i, o[i])
                            // }
                            //key是undefined contentValues.put(MediaStore.Images.Media.DATE_TAKEN, System.currentTimeMillis());
                            const contentResolver = activity.getContentResolver()
                            console.log("MediaStore.Images.Media.EXTERNAL_CONTENT_URI", MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
                            console.log("MediaStore.Files.getContentUri", MediaStore.Files.getContentUri("external"));
                            try{
                                fileChooserType.captureUri = contentResolver.insert(
                                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                                    // MediaStore.Files.getContentUri("external"),
                                    contentValues
                                )
                            } catch(e){
                                console.error(e);
                            }
                            
                            if (fileChooserType.captureUri == null) {
                                let dir = new java.io.File(activity.getExternalFilesDir(Environment.DIRECTORY_PICTURES), "YourApp")
                                dir.mkdirs()
                                let file = new java.io.File(dir, "temp.jpg")

                                // 仍需 FileProvider，但好处是：
                                // - 不需要 WRITE_EXTERNAL_STORAGE 权限
                                // - 文件随 App 卸载自动删除 
                                console.log("activity.getPackageName()", activity.getPackageName())
                                fileChooserType.captureUri = FileProvider.getUriForFile(activity, `${activity.getPackageName()}.fileprovider`, file)
                            }
                            console.log("MediaStore.EXTRA_OUTPUT", MediaStore.EXTRA_OUTPUT)
                            console.log("fileChooserType.captureUri", fileChooserType.captureUri)
                            intent.putExtra(MediaStore.EXTRA_OUTPUT, fileChooserType.captureUri)
                        } else {
                            Log.e(TAG, "no activity handle $intent")
                        }
                    }
                } else {
                    // console.error({ openFileChooser })
                    // 创建包含所有文件类型的Intent
                    intent = new Intent(Intent.ACTION_OPEN_DOCUMENT)
                    intent.setType('*/*')
                    intent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true) // 启用多选
                    intent.addCategory(Intent.CATEGORY_OPENABLE)
                }
                // 启动选择器
                fileChooserResultLauncher.launch(intent)

            }
            filePathCallback = mfilePathCallback
            openFileChooser()
            console.error('before return true')
            return true
        }
    }

    WebViewInstance.setWebViewClient(new AndroidWebViewClient())
    WebViewInstance.setWebChromeClient(new AndroidWebChromeClient())
    let settings = WebViewInstance.getSettings()
    WebViewInstance.setVerticalScrollBarEnabled(false) // 取消Vertical ScrollBar显示
    WebViewInstance.setHorizontalScrollBarEnabled(false) // 取消Horizontal ScrollBar显示
    WebViewInstance.setFocusable(false) // 去掉超链接的外边框
    settings.setJavaScriptEnabled(true)
    settings.setCacheMode(WebSettings.LOAD_NO_CACHE) //设置缓存模式
    settings.setJavaScriptCanOpenWindowsAutomatically(true)
    settings.setUseWideViewPort(true) //  // 支持视口缩放
    settings.setLoadWithOverviewMode(true) // 自适应屏幕宽度
    settings.setDomStorageEnabled(true) // 启用本地存储
    settings.setSupportZoom(true) // 设置支持缩放

    settings.setAllowFileAccess(true)
    settings.setAllowFileAccessFromFileURLs(true) // ajax
    settings.setAllowUniversalAccessFromFileURLs(true)
    settings.setSupportZoom(true)
    settings.setBuiltInZoomControls(true)
    settings.setUseWideViewPort(true)
    settings.setLoadWithOverviewMode(true)
    settings.setDefaultTextEncodingName('UTF-8') //设置文本编码（根据页面要求设置）
    settings.setSupportMultipleWindows(true)
    settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL)
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
        settings.setMixedContentMode(android.webkit.WebSettings.MIXED_CONTENT_ALWAYS_ALLOW)
    }
    settings.setAppCacheEnabled(true)
    settings.setGeolocationEnabled(true) // 允许定位
    settings.setMediaPlaybackRequiresUserGesture(false) // 是否需要通过用户手势后的触发
    // this.getSettingsExtension().setPageCacheCapacity(IX5WebSettings.DEFAULT_CACHE_CAPACITY);//extension

    engines.myEngine().on('scan-qrcode', (data) => {
        console.error('这是扫码的结果', data)
        WebViewInstance.evaluateJavascript(
            `// 创建带数据的自定义事件
const dataEvent = new CustomEvent('scan-result', '${data}');
// 在window上触发事件
window.dispatchEvent(dataEvent);`,
            null
        )
    })

    setInterval(() => {
        // AndroidBridge.callAndroidInUI("callAndroid-test"); // 调用原生接口
    }, 3000)
    const display = activity.getWindowManager().getDefaultDisplay()
    const size = new android.graphics.Point()
    display.getSize(size)
    const params = WebViewInstance.getLayoutParams()
    params.height = size.y
    WebViewInstance.setLayoutParams(params)
    options.url && WebViewInstance.loadUrl(options.url)
    WebViewInstance.setFocusableInTouchMode(true) // 设置WebView是否可以获取焦点
    WebViewInstance.requestFocus() // 设置WebView是否可以获取焦点
    console.log(options)
    if (options.hideZoomControl) {
        console.log("隐藏内置缩放控件")
        const webSettings = WebViewInstance.getSettings()
        // 禁用内置缩放控件（即隐藏 +/- 按钮）
        webSettings.setBuiltInZoomControls(true) // 注意：必须先设为true，才能控制显示与否
        webSettings.setDisplayZoomControls(false) // 关键：隐藏内置缩放控件
    }

    return WebViewInstance
}
async function loadModule(_useX5) {
    if (_useX5) {
        __useX5Core = true;
        const $java = $autojs.java;
        const x5DexPath = path.join(__dirname, "x5.dex");
        await $java.loadDex(x5DexPath);
    }
}



module.exports = {
    init,
    loadModule
};