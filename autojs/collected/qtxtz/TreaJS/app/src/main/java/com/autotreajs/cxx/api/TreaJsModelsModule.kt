package com.autotreajs.cxx.api

import android.content.Context
import android.graphics.Bitmap
import android.os.Handler
import com.autotreajs.cxx.util.LogCollector
import java.io.File
import java.util.concurrent.ConcurrentHashMap

/**
 * TreaJsModelsModule - AI 模型推理 API（YOLO26 / PPOCR / 自定义）
 *
 * 设计目标：
 * 1. 不强依赖具体的 native 库（NCNN / TFLite / MNN），任何 backend 都可作为 BackendProvider 注入。
 * 2. 内置 Stub Backend：当用户没有配置真实 backend 时仍可工作（返回空结果 + 日志），
 *    保证宿主应用不会因为缺少 ML 库而崩溃。
 * 3. 提供加载 / 推理 / 卸载的完整生命周期，支持按模型 ID 复用。
 * 4. 推理统一在缓存的线程池中执行，避免阻塞主线程或 Node.js 通信线程。
 *
 * 后续接入真实 backend 时，只需：
 *  - 实现 [ModelBackend] 接口
 *  - 调用 [TreaJsModelsModule.registerBackend] 注入
 *  - 在 processEngine 配置阶段加载 .param/.bin / .tflite / .onnx 即可
 */
class TreaJsModelsModule(
    private val context: Context,
    @Suppress("unused") private val handler: Handler
) {
    /** 后端类型 */
    enum class BackendType { STUB, NCNN, TFLITE, ONNX, UNKNOWN }

    /** 任务类型 */
    enum class TaskType { DETECT, CLASSIFY, OCR, POSE, SEGMENT }

    /** 检测结果条目 */
    data class Detection(
        val label: String,
        val confidence: Float,
        val x: Int, val y: Int,
        val width: Int, val height: Int
    )

    /** OCR 结果条目 */
    data class OcrLine(
        val text: String,
        val confidence: Float,
        val x: Int, val y: Int,
        val width: Int, val height: Int
    )

    /** 加载的模型信息 */
    data class ModelInfo(
        val id: String,
        val type: BackendType,
        val task: TaskType,
        val path: String,
        val inputSize: Int,
        val classes: List<String>,
        val loadedAt: Long
    )

    // ====== 后端抽象 ======

    interface ModelBackend {
        val type: BackendType
        fun load(modelId: String, modelPath: String, config: Map<String, Any?>): ModelInfo?
        fun detect(modelId: String, bitmap: Bitmap, threshold: Float): List<Detection>
        fun ocr(modelId: String, bitmap: Bitmap): List<OcrLine>
        fun classify(modelId: String, bitmap: Bitmap): List<Pair<String, Float>>
        fun unload(modelId: String): Boolean
    }

    /** 缺省 Stub 后端：不进行实际推理，返回空结果 + 警告日志 */
    class StubBackend : ModelBackend {
        override val type = BackendType.STUB
        override fun load(modelId: String, modelPath: String, config: Map<String, Any?>): ModelInfo? {
            val file = File(modelPath)
            val isDir = file.isDirectory
            val found = file.exists() || isDir
            val task = when (config["task"]?.toString()?.lowercase()) {
                "ocr" -> TaskType.OCR
                "classify" -> TaskType.CLASSIFY
                "pose" -> TaskType.POSE
                "segment" -> TaskType.SEGMENT
                else -> TaskType.DETECT
            }
            val classes = (config["classes"] as? List<*>)?.map { it.toString() } ?: emptyList()
            val inputSize = (config["inputSize"] as? Int) ?: 640
            LogCollector.warn(
                "StubBackend.load($modelId) path=$modelPath exist=$found task=$task - 当前为桩实现，需要注入真实后端（NCNN/TFLite/ONNX）才能推理"
            )
            return ModelInfo(
                id = modelId,
                type = type,
                task = task,
                path = modelPath,
                inputSize = inputSize,
                classes = classes,
                loadedAt = System.currentTimeMillis()
            )
        }

        override fun detect(modelId: String, bitmap: Bitmap, threshold: Float): List<Detection> {
            LogCollector.warn("StubBackend.detect($modelId) - 未注入真实后端，返回空结果")
            return emptyList()
        }

        override fun ocr(modelId: String, bitmap: Bitmap): List<OcrLine> {
            LogCollector.warn("StubBackend.ocr($modelId) - 未注入真实后端，返回空结果")
            return emptyList()
        }

        override fun classify(modelId: String, bitmap: Bitmap): List<Pair<String, Float>> {
            LogCollector.warn("StubBackend.classify($modelId) - 未注入真实后端，返回空结果")
            return emptyList()
        }

        override fun unload(modelId: String): Boolean = true
    }

    // ====== 注册表 ======

    private val backends = ConcurrentHashMap<BackendType, ModelBackend>()
    private val modelInfo = ConcurrentHashMap<String, ModelInfo>()
    private val stub = StubBackend()

    init {
        // 默认注册 Stub 后端，保证 API 可用
        backends[BackendType.STUB] = stub
    }

    /** 注入真实后端（在初始化阶段或 NDK 库加载完成时调用） */
    fun registerBackend(backend: ModelBackend) {
        backends[backend.type] = backend
        LogCollector.log("ModelsModule: 已注册后端 ${backend.type}")
    }

    fun unregisterBackend(type: BackendType) {
        if (type == BackendType.STUB) {
            LogCollector.warn("不允许注销 Stub 后端")
            return
        }
        backends.remove(type)
    }

    fun listBackends(): List<String> = backends.keys.map { it.name }

    // ====== 模型管理 ======

    /**
     * 加载模型。
     * @param modelId 全局唯一 ID
     * @param modelPath 模型路径（文件或目录）
     * @param config 可选参数: backend=STUB/NCNN/TFLITE/ONNX, task=detect/ocr/classify, classes=[], inputSize=640
     * @return 加载结果（包含 backend 类型 + 任务类型 + 输入尺寸）
     */
    fun loadModel(modelId: String, modelPath: String, config: Map<String, Any?> = emptyMap()): ModelInfo? {
        if (modelId.isBlank() || modelPath.isBlank()) {
            LogCollector.warn("ModelsModule.loadModel: 参数非法")
            return null
        }
        val backendType = when (config["backend"]?.toString()?.uppercase()) {
            "NCNN" -> BackendType.NCNN
            "TFLITE" -> BackendType.TFLITE
            "ONNX" -> BackendType.ONNX
            else -> BackendType.STUB
        }
        val backend = backends[backendType] ?: backends[BackendType.STUB]!!
        val resolved = resolveModelPath(modelPath)
        val info = try {
            backend.load(modelId, resolved, config)
        } catch (e: Exception) {
            LogCollector.error("loadModel($modelId) 异常: ${e.message}")
            null
        } ?: return null
        modelInfo[modelId] = info
        return info
    }

    fun unloadModel(modelId: String): Boolean {
        val info = modelInfo.remove(modelId) ?: return false
        val backend = backends[info.type] ?: return true
        return try { backend.unload(modelId) } catch (_: Exception) { true }
    }

    fun listModels(): List<ModelInfo> = modelInfo.values.toList()

    fun getModel(modelId: String): ModelInfo? = modelInfo[modelId]

    // ====== 推理 ======

    /**
     * YOLO26 目标检测。
     * @param modelId 已加载的模型 ID
     * @param bitmap 输入位图
     * @param threshold 置信度阈值 (0~1)
     * @param region [x, y, w, h] 可选，裁剪区域
     * @return 检测结果列表
     */
    fun detect(
        modelId: String,
        bitmap: Bitmap?,
        threshold: Float = 0.5f,
        region: IntArray? = null
    ): List<Detection> {
        if (bitmap == null || bitmap.isRecycled) return emptyList()
        val info = modelInfo[modelId] ?: run {
            LogCollector.warn("detect: 模型 $modelId 未加载")
            return emptyList()
        }
        if (info.task != TaskType.DETECT) {
            LogCollector.warn("detect: 模型 $modelId 任务类型=${info.task}，与 detect 不匹配")
            return emptyList()
        }
        val backend = backends[info.type] ?: return emptyList()

        val input = if (region != null && region.size >= 4) {
            TreaJsImagesModule(context, handler).clip(bitmap, region[0], region[1], region[2], region[3])
                ?: bitmap
        } else bitmap

        return try {
            backend.detect(modelId, input, threshold)
        } catch (e: Exception) {
            LogCollector.error("detect($modelId) 异常: ${e.message}")
            emptyList()
        }
    }

    /**
     * PPOCR 文字识别。
     * @param modelId 已加载的模型 ID（task 必须为 OCR）
     * @param bitmap 输入位图
     * @return 识别结果列表
     */
    fun ocr(modelId: String, bitmap: Bitmap?): List<OcrLine> {
        if (bitmap == null || bitmap.isRecycled) return emptyList()
        val info = modelInfo[modelId] ?: run {
            LogCollector.warn("ocr: 模型 $modelId 未加载")
            return emptyList()
        }
        if (info.task != TaskType.OCR) {
            LogCollector.warn("ocr: 模型 $modelId 任务类型=${info.task}，与 ocr 不匹配")
            return emptyList()
        }
        val backend = backends[info.type] ?: return emptyList()
        return try {
            backend.ocr(modelId, bitmap)
        } catch (e: Exception) {
            LogCollector.error("ocr($modelId) 异常: ${e.message}")
            emptyList()
        }
    }

    /** 图像分类 */
    fun classify(modelId: String, bitmap: Bitmap?): List<Pair<String, Float>> {
        if (bitmap == null || bitmap.isRecycled) return emptyList()
        val info = modelInfo[modelId] ?: return emptyList()
        val backend = backends[info.type] ?: return emptyList()
        return try { backend.classify(modelId, bitmap) } catch (_: Exception) { emptyList() }
    }

    // ====== 路径解析 ======

    private fun resolveModelPath(p: String): String {
        if (p.startsWith("/") || p.startsWith("file://")) return p
        return File(context.filesDir, p).absolutePath
    }

    // ====== JS 绑定 ======

    fun createJsObject(engine: com.autotreajs.cxx.core.TreaJsScriptEngine): Any {
        return object {
            fun loadModel(id: String, path: String, config: Map<String, Any?>) =
                this@TreaJsModelsModule.loadModel(id, path, config)?.let { modelInfoToMap(it) }
            fun unloadModel(id: String) = this@TreaJsModelsModule.unloadModel(id)
            fun listModels() = this@TreaJsModelsModule.listModels().map { modelInfoToMap(it) }
            fun getModel(id: String) = this@TreaJsModelsModule.getModel(id)?.let { modelInfoToMap(it) }
            fun detect(id: String, bitmap: Bitmap?, threshold: Float, region: List<Int>?) =
                this@TreaJsModelsModule.detect(id, bitmap, threshold, region?.toIntArray())
                    .map { detectionToMap(it) }
            fun ocr(id: String, bitmap: Bitmap?) =
                this@TreaJsModelsModule.ocr(id, bitmap).map { ocrToMap(it) }
            fun classify(id: String, bitmap: Bitmap?) =
                this@TreaJsModelsModule.classify(id, bitmap).map { mapOf("label" to it.first, "confidence" to it.second) }
            fun listBackends() = this@TreaJsModelsModule.listBackends()
        }
    }

    private fun modelInfoToMap(info: ModelInfo): Map<String, Any?> = mapOf(
        "id" to info.id,
        "type" to info.type.name,
        "task" to info.task.name,
        "path" to info.path,
        "inputSize" to info.inputSize,
        "classes" to info.classes,
        "loadedAt" to info.loadedAt
    )

    private fun detectionToMap(d: Detection): Map<String, Any> = mapOf(
        "label" to d.label,
        "confidence" to d.confidence,
        "x" to d.x, "y" to d.y,
        "width" to d.width, "height" to d.height
    )

    private fun ocrToMap(o: OcrLine): Map<String, Any> = mapOf(
        "text" to o.text,
        "confidence" to o.confidence,
        "x" to o.x, "y" to o.y,
        "width" to o.width, "height" to o.height
    )
}
