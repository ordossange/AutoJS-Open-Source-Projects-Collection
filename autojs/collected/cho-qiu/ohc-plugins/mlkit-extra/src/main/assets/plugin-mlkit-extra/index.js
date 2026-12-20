function resolveInput(imgOrPath) {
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
        version: '16.0.1',
        supportedLanguages: ['ja', 'ko', 'sa'],
        raw: plugin,
        ocr: function (imgOrPath, language, rotation) {
            var rot = rotation === undefined || rotation === null ? 0 : rotation;
            var input = resolveInput(imgOrPath);
            var json = input.isPath
                ? plugin.ocrFileJson(input.value, language, rot)
                : plugin.ocrJson(input.value, language, rot);
            return json ? JSON.parse(json) : null;
        },
        ocrText: function (imgOrPath, language, rotation) {
            var rot = rotation === undefined || rotation === null ? 0 : rotation;
            var input = resolveInput(imgOrPath);
            return input.isPath
                ? plugin.ocrFileText(input.value, language, rot)
                : plugin.ocrText(input.value, language, rot);
        }
    };
};
