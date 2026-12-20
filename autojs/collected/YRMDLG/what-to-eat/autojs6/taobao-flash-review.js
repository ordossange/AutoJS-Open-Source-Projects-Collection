"auto";
'use strict';

var config = require('./config');
var core = require('./core');
var taobao = require('./taobao-adapter');

var storage = storages.create(config.STORAGE_NAME);
var installationId = getOrCreateInstallationId();
var floatWindow = null;
var captureRunning = false;

function diagnosticPath(fileName) {
  return config.DIAGNOSTIC_DIRECTORY + '/' + fileName;
}

function writeDiagnosticText(fileName, value) {
  try {
    var targetPath = diagnosticPath(fileName);
    files.createWithDirs(targetPath);
    files.write(targetPath, String(value), 'utf-8');
  } catch (error) {
    console.warn('诊断文件写入失败：' + fileName + '：' + (error.message || String(error)));
  }
}

function writeDiagnosticJson(fileName, value) {
  writeDiagnosticText(fileName, JSON.stringify(value, null, 2));
}

function removeDiagnosticFile(fileName) {
  try {
    files.remove(diagnosticPath(fileName));
  } catch (error) {
    console.warn('诊断文件清理失败：' + fileName + '：' + (error.message || String(error)));
  }
}

function clearDiagnosticScreenshots() {
  for (var index = 0; index < config.MAX_SCREENS; index += 1) {
    removeDiagnosticFile('screen-' + (index + 1) + '.png');
  }
}

function saveDiagnosticScreenshot(image, screenIndex) {
  if (!config.SAVE_DEBUG_SCREENSHOTS) return;
  var fileName = 'screen-' + (screenIndex + 1) + '.png';
  try {
    var targetPath = diagnosticPath(fileName);
    files.createWithDirs(targetPath);
    images.save(image, targetPath, 'png', 100);
  } catch (error) {
    console.warn('调试截图保存失败：' + fileName + '：' + (error.message || String(error)));
  }
}

function createUuid() {
  return String(java.util.UUID.randomUUID());
}

function getOrCreateInstallationId() {
  var current = String(storage.get('installationId', ''));
  if (/^[0-9a-f]{8}-[0-9a-f]{4}-4[0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}$/i.test(current)) {
    return current;
  }
  var created = createUuid();
  storage.put('installationId', created);
  return created;
}

function sha256Hex(value) {
  var digest = String(crypto.digest(value, 'SHA-256')).toLowerCase();
  if (!/^[a-f0-9]{64}$/.test(digest)) throw new Error('无法生成内容指纹');
  return digest;
}

function encodeUtf8Base64(value) {
  var bytes = new java.lang.String(value).getBytes('UTF-8');
  return String(android.util.Base64.encodeToString(bytes, android.util.Base64.NO_WRAP));
}

function setFloatPosition(x, y) {
  var update = function () {
    if (floatWindow) floatWindow.setPosition(x, y);
  };
  if (typeof ui !== 'undefined' && ui.run) ui.run(update);
  else update();
}

function hideFloatButton() {
  setFloatPosition(-config.FLOAT_BUTTON_SIZE * 2, -config.FLOAT_BUTTON_SIZE * 2);
}

function restoreFloatButton() {
  setFloatPosition(
    device.width - config.FLOAT_BUTTON_SIZE - config.FLOAT_RIGHT_MARGIN,
    device.height - config.FLOAT_BUTTON_SIZE - config.FLOAT_BOTTOM_MARGIN,
  );
}

function detectOcr(image) {
  if (
    typeof ocr === 'undefined' ||
    !ocr.mlkit ||
    typeof ocr.mlkit.detect !== 'function'
  ) {
    throw new Error('OCR 不可用，请确认 AutoJs6 6.7 的 MLKit OCR 已启用');
  }
  return ocr.mlkit.detect(image) || [];
}

function inspectCurrentScreen(screenIndex) {
  var image = null;
  try {
    image = captureScreen();
    if (!image) throw new Error('截图失败，请重新授权截图权限');
    saveDiagnosticScreenshot(image, screenIndex);
    return taobao.inspectTaobaoScreen({
      packageName: currentPackage(),
      width: image.getWidth(),
      height: image.getHeight(),
      screenIndex: screenIndex,
      ocrResults: detectOcr(image),
    });
  } finally {
    if (image && typeof image.recycle === 'function') image.recycle();
  }
}

function scrollReviews() {
  var swipeX = Math.round(device.width * 0.5);
  var swipeStartY = Math.round(device.height * 0.78);
  var swipeEndY = Math.round(device.height * 0.32);
  swipe(swipeX, swipeStartY, swipeX, swipeEndY, config.SWIPE_DURATION_MS);
}

function collectReviews() {
  var state = taobao.createCaptureState();
  for (var screenIndex = 0; screenIndex < config.MAX_SCREENS; screenIndex += 1) {
    var inspection = inspectCurrentScreen(screenIndex);
    if (!inspection.isReviewPage) {
      if (screenIndex === 0) throw new Error('当前不是淘宝闪购评论页，请进入店铺全部评价后重试');
      break;
    }

    state = taobao.mergeScreenCapture(state, inspection);
    if (state.shouldStop || screenIndex >= config.MAX_SCREENS - 1) break;
    scrollReviews();
    sleep(config.AFTER_SWIPE_MS);
  }

  if (state.reviews.length === 0) {
    throw new Error('没有识别到评论文字，请确认评论已加载后重试');
  }
  return state;
}

function buildImportUrl(state, capturedAt) {
  var fingerprintSource = core.createFingerprintSource({
    reviews: state.reviews,
    shopCandidates: state.shopCandidates,
  });
  var envelope = core.buildCaptureEnvelope({
    captureId: createUuid(),
    contentFingerprint: sha256Hex(fingerprintSource),
    installationId: installationId,
    capturedAt: capturedAt,
    shopCandidates: state.shopCandidates,
    screenCount: state.screenCount,
    reviews: state.reviews,
    recommendedLabels: state.recommendedLabels,
  });
  var importUrl = core.buildCaptureImportUrl(envelope, {
    baseUrl: config.PWA_BASE_URL,
    base64Encoder: encodeUtf8Base64,
  });
  writeDiagnosticJson('last-payload.json', envelope);
  return importUrl;
}

function captureAndOpenPwa() {
  var capturedAt = new Date().toISOString();
  toast('正在截图并识别评论...');
  var state = collectReviews();
  var importUrl = buildImportUrl(state, capturedAt);
  removeDiagnosticFile('last-error.json');
  writeDiagnosticJson('last-result.json', {
    capturedAt: capturedAt,
    screenCount: state.screenCount,
    reviewCount: state.reviews.length,
    importUrlLength: importUrl.length,
  });
  console.log(
    '采集完成：' + state.screenCount + ' 屏，' + state.reviews.length + ' 条评论，导入链接 ' + importUrl.length + ' 字符',
  );
  toast('已识别 ' + state.reviews.length + ' 条评论，正在打开今天吃什么');
  app.openUrl(importUrl);
}

function startCapture() {
  if (captureRunning) {
    toast('采集正在进行，请稍候');
    return;
  }
  captureRunning = true;
  hideFloatButton();
  clearDiagnosticScreenshots();

  try {
    threads.start(function () {
      try {
        sleep(config.HIDE_BEFORE_CAPTURE_MS);
        captureAndOpenPwa();
      } catch (error) {
        var message = error && error.message ? error.message : String(error);
        console.error('采集失败：' + message);
        removeDiagnosticFile('last-result.json');
        writeDiagnosticJson('last-error.json', {
          failedAt: new Date().toISOString(),
          message: message,
        });
        toast('采集失败：' + message);
      } finally {
        captureRunning = false;
        restoreFloatButton();
      }
    });
  } catch (error) {
    captureRunning = false;
    restoreFloatButton();
    toast('无法启动采集线程：' + (error.message || String(error)));
  }
}

var screenCaptureGranted = false;
try {
  screenCaptureGranted = requestScreenCapture(false);
} catch (error) {
  console.error('截图权限申请失败：' + (error.message || String(error)));
}

if (!screenCaptureGranted) {
  toast('未获得截图权限，脚本不会采集或写入任何数据');
  exit();
}

floatWindow = floaty.rawWindow(
  <frame gravity="center">
    <button
      id="captureButton"
      text="识"
      style="width:64;height:64;borderRadius:32;background:#167046;color:#ffffff;fontSize:22;elevation:12;border:none;padding:0;"
    />
  </frame>,
);
floatWindow.captureButton.click(function () {
  startCapture();
});
restoreFloatButton();

toast(config.APP_NAME + ' 已就绪，请打开淘宝闪购评论页后点“识”');
setInterval(function () {}, 3000);
