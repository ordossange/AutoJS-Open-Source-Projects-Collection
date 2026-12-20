function extractBitmap(imgOrPath) {
    if (typeof imgOrPath === 'string') {
        return { isPath: true, value: imgOrPath };
    }
    if (!imgOrPath) {
        throw new Error('imgOrPath 不能为空');
    }
    if (typeof imgOrPath.getBitmap === 'function') {
        return { isPath: false, value: imgOrPath.getBitmap() };
    }
    if (imgOrPath.bitmap) {
        return { isPath: false, value: imgOrPath.bitmap };
    }
    return { isPath: false, value: imgOrPath };
}

module.exports = function (plugin) {
    return {
        version: '4.8.0',
        raw: plugin,
        createApi: function () {
            return plugin.createApi();
        },
        create: function (dataPath, language, oem) {
            if (oem === undefined || oem === null) {
                return plugin.createAndInit(dataPath, language);
            }
            return plugin.createAndInit(dataPath, language, oem);
        },
        ocr: function (imgOrPath, dataPath, language, psm, oem) {
            var input = extractBitmap(imgOrPath);
            if (input.isPath) {
                if (psm !== undefined && oem !== undefined) {
                    return plugin.recognizeFile(input.value, dataPath, language, psm, oem);
                }
                if (psm !== undefined) {
                    return plugin.recognizeFile(input.value, dataPath, language, psm);
                }
                return plugin.recognizeFile(input.value, dataPath, language);
            }
            if (psm !== undefined && oem !== undefined) {
                return plugin.recognizeBitmap(input.value, dataPath, language, psm, oem);
            }
            if (psm !== undefined) {
                return plugin.recognizeBitmap(input.value, dataPath, language, psm);
            }
            return plugin.recognizeBitmap(input.value, dataPath, language);
        }
    };
};
