'ui';
var pluginUtils = require('./util.js');
require('modules/C/D/E/test.js');
threads.start(function(){
    // 请求截图
    if(!requestScreenCapture()){
        toast("请求截图失败");
        exit();
    }
    
    // 加载模型（简化版：只支持基础检测）
    yolo.load({
        paramPath: "/sdcard/脚本/yolov8n-sim-opt-fp16.param",
        binPath:   "/sdcard/脚本/yolov8n-sim-opt-fp16.bin",
        gpu: false,
        inputSize: 320
    });
    
    let img = pluginUtils.readResourceAsImage("./bus.jpg")
    toast("图片是否唯恐" + img)
    
    // 检测目标
    let dets = yolo.detect(img, { conf: 0.35, nms: 0.5 });
    toastLog('检测到 ' + dets.length + ' 个目标');
    
    // 遍历检测结果
    dets.forEach(function(det) {
        toastLog('类别: ' + det.label + ', 置信度: ' + det.prob.toFixed(2));
        toastLog('位置: [' + det.left + ', ' + det.top + ', ' + det.right + ', ' + det.bottom + ']');
    });
})
