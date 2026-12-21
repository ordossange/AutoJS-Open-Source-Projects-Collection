/**
 * YOLO目标检测类
 * @class
 * @classdesc 用于初始化和运行YOLO目标检测模型的类
 * @param {Object[]} initConfig - 初始化配置数组
 * @param {string} initConfig[].model - 模型名称
 * @param {string[]} [initConfig[].className] - 类别名数组,默认使用内置类别名
 * @param {boolean} [initConfig[].useGPU=false] - 是否使用GPU加速
 * @param {Object} [initConfig[].config] - 其他配置参数
 * @throws {Error} 初始化失败时抛出错误
 */
function Yolo(initConfig) {
    this.allclass = {};
    this.completeInti = false;
    this.config = initConfig;
    this.className = [
        "关闭",
        "跳过",
        "X",
        "放弃福利",
        "立即下载",
        "下载应用",
        "立即打开",
        "下载领取",
        "立即安装",
        "极速下载",
        "<",
        "下载",
        "官方下载",
        "免费安装",
        "点击安装",
        "点击跳过",
        "立即领取",
        "安全下载",
        "点击广告拿奖励",
        "领取奖励",
        "残忍离开",
        "继续观看",
        "下载游戏",
        "点击下载",
        "一键下载",
        "免费下载",
        "坚持退出",
        "立即关闭",
        "同意",
        "放弃奖励",
    ];

    initConfig.forEach((item) => {
        this._initYolo(
            item.model,
            files.path("./modules/modules/Yolo/model"),
            item.className || this.className,
            !!item.useGPU
        );
    });
}

/**
 * 初始化YOLO v11模型
 * @private
 * @throws {Error} 初始化失败时抛出错误
 */
Yolo.prototype._yolov11Init = function () {
    let __dirname = files.cwd();
    let sopath = `${__dirname}/modules/modules/Yolo/lib/${android.os.Build.CPU_ABI}/liby11.so`;
    let dexPath = `${__dirname}/modules/modules/Yolo/dex/xiuyi.dex`;

    let dirPath = context
        .getDir("dex", android.app.Activity.MODE_PRIVATE)
        .getAbsolutePath();

    let jniPath = context.getDir("lib", android.app.Activity.MODE_PRIVATE);
    let myFile = new java.io.File(jniPath + "/xiuyi");

    if (!myFile.exists()) {
        myFile.mkdirs();
    } else {
        this._deleteDirectory(myFile, true);
    }
    let spath = new java.io.File(
        myFile,
        new Date() - 4 + "/libyolov11.so"
    ).getAbsolutePath();
    files.copy(sopath, spath);

    if (!files.exists(spath)) {
        files.copy(sopath, spath);
    }

    this.dcl = new Packages.dalvik.system.DexClassLoader(
        dexPath,
        dirPath,
        jniPath,
        java.lang.ClassLoader.getSystemClassLoader()
    );

    let cls = this.dcl.loadClass("com.xiuyi.yolov11ncnn.Yolov11Ncnn");
    this.YOLOINSTANCE = cls.newInstance();
    this.YOLOINSTANCE.LoadSO(spath, spath);
    this.completeInti = true;
};

/**
 * 删除指定目录或文件
 * @private
 * @param {java.io.File} dir - 要删除的目录或文件对象
 * @param {boolean} flag - 是否删除目录本身。true表示删除目录本身,false只删除目录内容
 * @returns {boolean} 删除是否成功
 * @throws {Error} 删除失败时抛出错误
 */
Yolo.prototype._deleteDirectory = function (dir, flag) {
    if (dir.isDirectory()) {
        let subFiles = dir.listFiles();

        for (let i = 0; i < subFiles.length; i++) {
            let success = this._deleteDirectory(subFiles[i], true);
            if (!success) {
                return false;
            }
        }
    }
    if (flag) {
        return dir.delete();
    } else {
        return true;
    }
};

/**
 * 初始化YOLO模型
 * @private
 * @param {string} yoloName - 模型名称
 * @param {string} modolPath - 模型文件路径
 * @param {string[]} className - 类别名数组
 * @param {boolean} [cpugpu=false] - 是否使用GPU加速
 * @returns {boolean} 初始化是否成功
 * @throws {Error} 初始化失败时抛出错误
 */
Yolo.prototype._initYolo = function (yoloName, modolPath, className, cpugpu) {
    if (Object.keys(this.allclass).length === 0) {
        this.allclass[yoloName] = className;
    } else {
        let keys = Object.keys(this.allclass);
        if (keys.includes(yoloName)) {
            toastLog("模型重复初始化");
        } else {
            this.allclass[yoloName] = className;
        }
    }

    if (!this.completeInti) {
        this._yolov11Init();
    }
    try {
        let res = this.YOLOINSTANCE.initYolo(yoloName, modolPath, cpugpu);

        if (res) {
            toastLog("yolo 初始化成功");
            return true;
        } else {
            toastLog("yolo 初始化失败");
            return false;
        }
    } catch (e) {
        toastLog("yolo 初始化失败" + e.message);
        return false;
    }
};

/**
 * 执行目标检测
 * @public
 * @param {android.graphics.Bitmap} img - 要检测的图片
 * @param {number} [prob=0.3] - 置信度阈值,取值范围[0,1]
 * @param {number} [Nms=0.45] - 非极大值抑制阈值,取值范围[0,1]
 * @param {number} [imageSize=640] - 输入图片大小,可选值:320或640
 * @param {string} yoloName - 使用的模型名称
 * @returns {Array<Object>} 检测结果数组
 * @returns {number} returns[].x1 - 边界框左上角x坐标
 * @returns {number} returns[].y1 - 边界框左上角y坐标
 * @returns {number} returns[].x2 - 边界框右下角x坐标
 * @returns {number} returns[].y2 - 边界框右下角y坐标
 * @returns {number} returns[].prob - 检测置信度
 * @returns {string} returns[].label - 检测到的类别名称
 * @throws {Error} 检测失败时抛出错误
 */
Yolo.prototype.detect = function (img, prob, Nms, imageSize, yoloName) {
    let className2 = this.allclass[yoloName];
    let res = [];
    let detectRes = this.YOLOINSTANCE.Detect(
        img.bitmap,
        prob,
        Nms,
        imageSize,
        yoloName
    );
    if (detectRes) {
        detectRes.forEach((e) => {
            res.push({
                x1: e[0],
                y1: e[1],
                x2: e[2],
                y2: e[3],
                prob: e[4],
                label: className2[e[5]],
            });
        });
    }

    if (res.length === 0) {
        return [];
    }

    return res;
};

module.exports = Yolo;