/** Unified ncnn PP-OCRv6 AutoJS Pro plugin glue: CPU / Vulkan GPU / Auto fallback. */
module.exports = function (plugin) {
    function ppocrv6ncnn() {}

    ppocrv6ncnn.MODEL_TINY = 0;
    ppocrv6ncnn.MODEL_SMALL = 1;

    ppocrv6ncnn.SIZE_320 = 0;
    ppocrv6ncnn.SIZE_400 = 1;
    ppocrv6ncnn.SIZE_480 = 2;
    ppocrv6ncnn.SIZE_560 = 3;
    ppocrv6ncnn.SIZE_640 = 4;

    ppocrv6ncnn.DEVICE_AUTO = -1;
    ppocrv6ncnn.DEVICE_CPU = 0;
    ppocrv6ncnn.DEVICE_GPU = 1;
    ppocrv6ncnn.DEVICE_VULKAN = 1;
    ppocrv6ncnn.DEVICE_TURNIP = 2;

    ppocrv6ncnn.init = function (modelType, targetSize, cpuGpu) {
        modelType = modelType !== undefined ? modelType : ppocrv6ncnn.MODEL_TINY;
        targetSize = targetSize !== undefined ? targetSize : ppocrv6ncnn.SIZE_480;
        cpuGpu = cpuGpu !== undefined ? cpuGpu : ppocrv6ncnn.DEVICE_CPU;
        if (cpuGpu === ppocrv6ncnn.DEVICE_AUTO) return ppocrv6ncnn.initAuto(modelType, targetSize);
        return plugin.init(modelType, targetSize, cpuGpu);
    };

    ppocrv6ncnn.initDefault = function () { return plugin.initDefault(); };
    ppocrv6ncnn.initCpu = function (modelType, targetSize) {
        modelType = modelType !== undefined ? modelType : ppocrv6ncnn.MODEL_TINY;
        targetSize = targetSize !== undefined ? targetSize : ppocrv6ncnn.SIZE_480;
        return plugin.initCpu(modelType, targetSize);
    };
    ppocrv6ncnn.initGpuDefault = function () { return plugin.initGpuDefault(); };
    ppocrv6ncnn.initGpu = function (modelType, targetSize) {
        modelType = modelType !== undefined ? modelType : ppocrv6ncnn.MODEL_TINY;
        targetSize = targetSize !== undefined ? targetSize : ppocrv6ncnn.SIZE_480;
        return plugin.initGpu(modelType, targetSize);
    };
    ppocrv6ncnn.initAuto = function (modelType, targetSize) {
        modelType = modelType !== undefined ? modelType : ppocrv6ncnn.MODEL_TINY;
        targetSize = targetSize !== undefined ? targetSize : ppocrv6ncnn.SIZE_480;
        return plugin.initAuto(modelType, targetSize);
    };

    function lastError() {
        try { return typeof plugin.getLastError === "function" ? String(plugin.getLastError() || "") : ""; }
        catch (e) { return ""; }
    }

    function throwWithLastError(action, detail) {
        var msg = "PPOCRv6 " + action + " failed";
        if (detail) msg += ": " + detail;
        var le = lastError();
        if (le) msg += " | lastError=" + le;
        msg += " | tips: check screenshot permission/region/model/device; if APK just updated, restart AutoJS once.";
        throw new Error(msg);
    }

    ppocrv6ncnn.getLastError = lastError;

    ppocrv6ncnn.initOrThrow = function (modelType, targetSize, cpuGpu) {
        if (!ppocrv6ncnn.init(modelType, targetSize, cpuGpu)) throwWithLastError("init", "model=" + modelType + ", size=" + targetSize + ", device=" + cpuGpu);
        return true;
    };
    ppocrv6ncnn.initCpuOrThrow = function (modelType, targetSize) {
        if (!ppocrv6ncnn.initCpu(modelType, targetSize)) throwWithLastError("initCpu", "model=" + modelType + ", size=" + targetSize);
        return true;
    };
    ppocrv6ncnn.initGpuOrThrow = function (modelType, targetSize) {
        if (!ppocrv6ncnn.initGpu(modelType, targetSize)) throwWithLastError("initGpu", "model=" + modelType + ", size=" + targetSize);
        return true;
    };
    ppocrv6ncnn.initAutoOrThrow = function (modelType, targetSize) {
        if (!ppocrv6ncnn.initAuto(modelType, targetSize)) throwWithLastError("initAuto", "model=" + modelType + ", size=" + targetSize);
        return true;
    };

    ppocrv6ncnn.getBackend = function () {
        return typeof plugin.getBackend === 'function' ? String(plugin.getBackend()) : "unknown";
    };
    ppocrv6ncnn.getModelType = function () {
        return typeof plugin.getModelType === 'function' ? Number(plugin.getModelType()) : -1;
    };
    ppocrv6ncnn.getTargetSize = function () {
        return typeof plugin.getTargetSize === 'function' ? Number(plugin.getTargetSize()) : -1;
    };
    ppocrv6ncnn.getDeviceType = function () {
        return typeof plugin.getDeviceType === 'function' ? Number(plugin.getDeviceType()) : -1;
    };

    function getBitmap(image) {
        if (!image) throw new Error("Image cannot be null");
        if (typeof image.getBitmap === 'function') return image.getBitmap();
        if (image.getClass && image.getClass().getName() === 'android.graphics.Bitmap') return image;
        throw new Error("Unsupported image type. Expected Image or Bitmap.");
    }

    function parseResult(jsonResult) {
        try { return JSON.parse(jsonResult); } catch (e) { return { error: jsonResult }; }
    }

    ppocrv6ncnn.detect = function (image) { return parseResult(plugin.detect(getBitmap(image))); };

    ppocrv6ncnn.detectOrThrow = function (image) {
        var results = ppocrv6ncnn.detect(image);
        if (results && results.error) throwWithLastError("detect", results.error);
        return results;
    };

    ppocrv6ncnn.detectText = function (image, separator) {
        separator = separator !== undefined ? separator : String.fromCharCode(10);
        var results = ppocrv6ncnn.detect(image);
        if (results.error) {
            if (typeof console !== "undefined" && console.error) console.error("PPOCRv6 ncnn detectText error: " + results.error);
            return "";
        }
        var texts = [];
        for (var i = 0; i < results.length; i++) if (results[i].text) texts.push(results[i].text);
        return texts.join(separator);
    };

    ppocrv6ncnn.detectTextOrThrow = function (image, separator) {
        separator = separator !== undefined ? separator : String.fromCharCode(10);
        var results = ppocrv6ncnn.detectOrThrow(image);
        var texts = [];
        for (var i = 0; i < results.length; i++) if (results[i].text) texts.push(results[i].text);
        return texts.join(separator);
    };

    ppocrv6ncnn.isInitialized = function () { return plugin.isInitialized(); };
    ppocrv6ncnn.reset = function () { return typeof plugin.reset === "function" ? plugin.reset() : false; };
    ppocrv6ncnn.release = function () { plugin.release(); };

    return ppocrv6ncnn;
};

