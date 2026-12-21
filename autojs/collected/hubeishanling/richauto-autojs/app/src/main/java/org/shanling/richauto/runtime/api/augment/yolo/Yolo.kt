package org.shanling.richauto.runtime.api.augment.yolo

import android.graphics.Bitmap
import org.shanling.richauto.annotation.RhinoRuntimeFunctionInterface
import org.shanling.richauto.core.image.ImageWrapper
import org.shanling.richauto.extension.AnyExtensions.isJsNullish
import org.shanling.richauto.extension.ScriptableExtensions.defineProp
import org.shanling.richauto.runtime.ScriptRuntime
import org.shanling.richauto.runtime.api.augment.Augmentable
import org.shanling.richauto.runtime.exception.WrappedIllegalArgumentException
import org.shanling.richauto.util.RhinoUtils.newNativeArray
import org.shanling.richauto.util.RhinoUtils.newNativeObject
import org.shanling.yolo.Yolov8Ncnn
import org.mozilla.javascript.NativeArray
import org.mozilla.javascript.NativeObject
import java.io.File

class Yolo(private val scriptRuntime: ScriptRuntime) : Augmentable(scriptRuntime) {

    override val selfAssignmentFunctions = listOf(
        ::load.name,
        ::detect.name,
    )

    companion object {
        private val engine by lazy { Yolov8Ncnn() }
        private var classLabels: Array<String> = emptyArray()  // 存储类别名称

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun load(scriptRuntime: ScriptRuntime, args: Array<out Any?>): Boolean = ensureArgumentsAtMost(args, 1) { argList ->
            val options = (argList.getOrNull(0) as? NativeObject) ?: newNativeObject()
            val model = (options.get("model", options) as? String) ?: "n"
            val gpu = (options.get("gpu", options) as? Boolean) ?: false
            val input = (options.get("inputSize", options) as? Number)?.toInt() ?: 320
            val paramPath = (options.get("paramPath", options) as? String)
            val binPath = (options.get("binPath", options) as? String)
            val dir = (options.get("dir", options) as? String)
            
            // 获取类别名称数组
            val labelsObj = options.get("labels", options)
            when (labelsObj) {
                is NativeArray -> {
                    // 直接传入数组
                    classLabels = Array(labelsObj.size.toInt()) { i ->
                        labelsObj.get(i) as? String ?: ""
                    }
                }
                is String -> {
                    // 传入文件路径，使用 files.path 处理（支持相对路径和打包资源）
                    try {
                        val fullPath = scriptRuntime.files.path(labelsObj)
                        if (fullPath != null) {
                            val file = File(fullPath)
                            if (file.exists()) {
                                classLabels = file.readLines()
                                    .filter { it.isNotBlank() }
                                    .map { it.trim() }
                                    .toTypedArray()
                            }
                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
            }

            when {
                !paramPath.isNullOrEmpty() && !binPath.isNullOrEmpty() -> {
                    // 使用 files.path 处理模型文件路径（支持相对路径和打包资源）
                    val fullParamPath = scriptRuntime.files.path(paramPath) ?: paramPath
                    val fullBinPath = scriptRuntime.files.path(binPath) ?: binPath
                    engine.loadModelFromFiles(fullParamPath, fullBinPath, gpu, input)
                }
                !dir.isNullOrEmpty() -> {
                    // 处理目录路径
                    val fullDir = scriptRuntime.files.path(dir) ?: dir
                    val base = when {
                        model.startsWith("yolov8", ignoreCase = true) -> model.lowercase()
                        model.equals("n", ignoreCase = true) || model.equals("s", ignoreCase = true) -> "yolov8${model.lowercase()}"
                        else -> model
                    }
                    val p = File(fullDir, "${base}-seg-sim-opt-fp16.param").absolutePath
                    val b = File(fullDir, "${base}-seg-sim-opt-fp16.bin").absolutePath
                    engine.loadModelFromFiles(p, b, gpu, input)
                }
                else -> engine.loadModel(org.shanling.richauto.app.GlobalAppContext.get().assets, model, gpu, input)
            }
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun detect(scriptRuntime: ScriptRuntime, args: Array<out Any?>): NativeArray = ensureArgumentsAtMost(args, 2) { argList ->
            val (arg0, arg1) = argList
            val options = (arg1 as? NativeObject) ?: newNativeObject()
            val conf = (options.get("conf", options) as? Number)?.toFloat() ?: 0.4f
            val nms = (options.get("nms", options) as? Number)?.toFloat() ?: 0.5f

            val image: ImageWrapper = when {
                arg0 is String -> org.shanling.richauto.runtime.api.augment.images.Images.read(scriptRuntime, arrayOf(arg0))
                    ?: throw WrappedIllegalArgumentException("路径输入不合法: $arg0")
                arg0 is ImageWrapper -> arg0
                arg0.isJsNullish() -> throw WrappedIllegalArgumentException("图片不可为空")
                else -> throw WrappedIllegalArgumentException("Unknown first argument for yolo.detect")
            }

            val bmp: Bitmap = image.bitmap
            val detections = engine.detectBitmap(bmp, conf, nms)
            image.shoot()

            val arr = newNativeArray()
            detections.forEachIndexed { idx, d ->
                val o = newNativeObject()
                o.defineProp("left", d.left)
                o.defineProp("top", d.top)
                o.defineProp("right", d.right)
                o.defineProp("bottom", d.bottom)
                o.defineProp("label", d.label)
                o.defineProp("prob", d.prob)
                
                // 添加类别名称
                val labelName = if (d.label >= 0 && d.label < classLabels.size) {
                    classLabels[d.label]
                } else {
                    "class_${d.label}"  // 如果没有提供类别名称，使用默认格式
                }
                o.defineProp("labelName", labelName)
                
                arr.put(idx, arr, o)
            }
            arr
        }
    }
}
