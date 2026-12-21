// =============================================================
// 示例：AI 模型 - YOLO26 / PPOCR
// 默认使用 Stub 后端，loadModel 会成功但实际推理返回空列表
// 接入真实 NCNN/TFLite/ONNX 后端后立即可推理
// =============================================================

// 1) 查看当前可用的模型后端
console.log('当前后端:', models.listBackends());

// 2) 加载 YOLO26 模型（请将 model.ncnn.bin / model.ncnn.param 放到手机）
//    stub 后端不读模型内容，仅校验路径是否存在
const yolo = models.load('yolo26-main', '/sdcard/yolo26/model.ncnn.bin', {
    task: 'detect',
    inputSize: 640,
    classes: ['person', 'car', 'dog'],
});
console.log('YOLO 模型:', yolo);

// 3) 加载 PPOCR 模型
const ocr = models.load('ppocr-mobile', '/sdcard/ppocr/model.ncnn.bin', {
    task: 'ocr',
    inputSize: 320,
});
console.log('OCR 模型:', ocr);

// 4) 列表/查询
console.log('已加载:', models.list());
console.log('单个查询:', models.get('yolo26-main'));

// 5) 推理
const shot = images.captureScreen();
const detections = models.detect('yolo26-main', shot, 0.5);
console.log('检测结果:', detections);
for (const d of detections) {
    console.log(` - ${d.label} conf=${d.confidence.toFixed(3)} @ (${d.x},${d.y},${d.width}x${d.height})`);
}

const ocrLines = models.ocr('ppocr-mobile', shot);
console.log('OCR 文本:');
for (const line of ocrLines) {
    console.log(` - "${line.text}" conf=${line.confidence.toFixed(3)}`);
}

// 6) 分类
const cls = models.classify('yolo26-main', shot);
console.log('分类结果:', cls);

// 7) 卸载
models.unload('yolo26-main');
models.unload('ppocr-mobile');
console.log('已卸载，剩余:', models.list().length);
