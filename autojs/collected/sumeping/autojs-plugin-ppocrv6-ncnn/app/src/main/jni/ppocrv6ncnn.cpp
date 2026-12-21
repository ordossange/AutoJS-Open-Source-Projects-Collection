// PPOCRv6NcnnCore AutoJs Pro Plugin - JNI Implementation
// Based on ncnn PPOCRv6NcnnCore by Tencent
// Modified for AutoJs Pro plugin static image recognition

#include <android/asset_manager_jni.h>
#include <android/bitmap.h>
#include <android/log.h>

#include <jni.h>

#include <string>
#include <vector>
#include <sstream>

#include <platform.h>
#include <cpu.h>

#include "ppocrv6ncnn_core.h"

#include <opencv2/core/core.hpp>
#include <opencv2/imgproc/imgproc.hpp>

#define LOG_TAG "PPOCRv6Ncnn"
#define LOGI(...) __android_log_print(ANDROID_LOG_INFO, LOG_TAG, __VA_ARGS__)
#define LOGE(...) __android_log_print(ANDROID_LOG_ERROR, LOG_TAG, __VA_ARGS__)

// opencv-mobile 2.4.13.7 was built with an older OpenMP runtime and references this
// cleanup symbol, while recent Android NDK libomp no longer exports it.  OpenCV only uses it
// after parallel dispatch sections; a no-op shim is sufficient for this plugin's OCR usage.
extern "C" void __kmpc_dispatch_deinit(void*, int) {}

// 包含字典定义
#include "ppocrv6_tiny_dict.h"
#include "ppocrv6_small_dict.h"

static PPOCRv6NcnnCore* g_ppocrv6 = nullptr;
static ncnn::Mutex g_lock;
static bool g_gpu_instance_created = false;
static bool g_model_loaded = false;
static int g_loaded_model_id = -1;
static int g_loaded_size_id = -1;
static int g_loaded_cpu_gpu = -1;

static void reset_loaded_config()
{
    g_model_loaded = false;
    g_loaded_model_id = -1;
    g_loaded_size_id = -1;
    g_loaded_cpu_gpu = -1;
}

// 将识别结果转为 JSON 字符串
static std::string objects_to_json(const std::vector<Object>& objects) {
    std::ostringstream json;
    json << "[";

    for (size_t i = 0; i < objects.size(); i++) {
        const Object& obj = objects[i];

        // 将字符 ID 转为文本
        std::string text;
        float total_prob = 0.f;
        int char_count = 0;

        for (size_t j = 0; j < obj.text.size(); j++) {
            const Character& ch = obj.text[j];
            const char** dict = (g_loaded_model_id == 1) ? ppocrv6_small_character_dict : ppocrv6_tiny_character_dict;
            int dict_size = (g_loaded_model_id == 1) ? ppocrv6_small_character_dict_size : ppocrv6_tiny_character_dict_size;
            if (ch.id >= 0 && ch.id < dict_size) {
                text += dict[ch.id];
                total_prob += ch.prob;
                char_count++;
            }
        }

        float avg_confidence = char_count > 0 ? total_prob / char_count : 0.f;

        // 转义 JSON 字符串中的特殊字符
        std::string escaped_text;
        for (size_t k = 0; k < text.size(); k++) {
            char c = text[k];
            if (c == '"') {
                escaped_text += "\\\"";
            } else if (c == '\\') {
                escaped_text += "\\\\";
            } else if (c == '\n') {
                escaped_text += "\\n";
            } else if (c == '\r') {
                escaped_text += "\\r";
            } else if (c == '\t') {
                escaped_text += "\\t";
            } else {
                escaped_text += c;
            }
        }

        if (i > 0) json << ",";

        json << "{";
        json << "\"text\":\"" << escaped_text << "\",";
        json << "\"confidence\":" << avg_confidence << ",";
        json << "\"x\":" << obj.rrect.center.x << ",";
        json << "\"y\":" << obj.rrect.center.y << ",";
        json << "\"width\":" << obj.rrect.size.width << ",";
        json << "\"height\":" << obj.rrect.size.height << ",";
        json << "\"angle\":" << obj.rrect.angle << ",";
        json << "\"orientation\":" << obj.orientation;
        json << "}";
    }

    json << "]";
    return json.str();
}

extern "C" {

JNIEXPORT jint JNI_OnLoad(JavaVM* vm, void* reserved) {
    LOGI("JNI_OnLoad: PPOCRv6NcnnCore Plugin");
    // 全局禁用 OpenMP，防止 load_model 内部的权重 pack 转换触发死掉的线程池。
    // 不在 JNI_OnLoad 里主动 create_gpu_instance：当前 MuMu 路径使用 CPU，
    // 延迟到真正请求 GPU/TURNIP 时再创建，避免 Vulkan/native-bridge 干扰 CPU OCR。
    ncnn::set_omp_num_threads(1);
    return JNI_VERSION_1_4;
}

JNIEXPORT void JNI_OnUnload(JavaVM* vm, void* reserved) {
    LOGI("JNI_OnUnload: PPOCRv6NcnnCore Plugin");

    {
        ncnn::MutexLockGuard g(g_lock);
        delete g_ppocrv6;
        g_ppocrv6 = nullptr;
        reset_loaded_config();
    }

    if (g_gpu_instance_created) {
        ncnn::destroy_gpu_instance();
        g_gpu_instance_created = false;
    }
}

// loadModel(AssetManager mgr, int modelId, int sizeId, int cpuGpu)
JNIEXPORT jboolean JNICALL Java_org_autojs_plugin_ppocrv6_PPOCRv6Ncnn_loadModel(
    JNIEnv* env, jobject thiz, jobject assetManager, jint modelId, jint sizeId, jint cpuGpu)
{
    // 全局禁用 OpenMP，防止 load_model 内部的权重 pack 转换触发死掉的线程池
    ncnn::set_omp_num_threads(1);

    if (modelId < 0 || modelId > 1 || sizeId < 0 || sizeId > 4 || cpuGpu < 0 || cpuGpu > 2) {
        LOGE("loadModel: Invalid parameters modelId=%d, sizeId=%d, cpuGpu=%d", modelId, sizeId, cpuGpu);
        return JNI_FALSE;
    }

    AAssetManager* mgr = AAssetManager_fromJava(env, assetManager);
    if (!mgr) {
        LOGE("loadModel: Failed to get AssetManager");
        return JNI_FALSE;
    }

    LOGI("loadModel: modelId=%d, sizeId=%d, cpuGpu=%d", modelId, sizeId, cpuGpu);

    const char* modeltypes[2] = {"ppocrv6_tiny", "ppocrv6_small"};
    const int sizetypes[5] = {320, 400, 480, 560, 640};

    std::string basepath = std::string("models/") + modeltypes[(int)modelId];
    std::string det_parampath = basepath + "/det/inference.ncnn.param";
    std::string det_modelpath = basepath + "/det/inference.ncnn.bin";
    std::string rec_parampath = basepath + "/rec/inference.ncnn.param";
    std::string rec_modelpath = basepath + "/rec/inference.ncnn.bin";

    bool use_fp16 = true;
    bool use_gpu = (int)cpuGpu == 1;
    bool use_turnip = (int)cpuGpu == 2;

    {
        ncnn::MutexLockGuard g(g_lock);

        if (g_ppocrv6 != nullptr && g_model_loaded) {
            if (g_loaded_model_id == (int)modelId &&
                g_loaded_size_id == (int)sizeId &&
                g_loaded_cpu_gpu == (int)cpuGpu) {
                LOGI("loadModel: reusing existing model instance modelId=%d, sizeId=%d, cpuGpu=%d",
                     g_loaded_model_id, g_loaded_size_id, g_loaded_cpu_gpu);
                return JNI_TRUE;
            }

            LOGI("loadModel: config changed, unloading old model. loaded=(modelId=%d,sizeId=%d,cpuGpu=%d), requested=(modelId=%d,sizeId=%d,cpuGpu=%d)",
                 g_loaded_model_id, g_loaded_size_id, g_loaded_cpu_gpu,
                 (int)modelId, (int)sizeId, (int)cpuGpu);
        }
        delete g_ppocrv6;
        g_ppocrv6 = nullptr;
        reset_loaded_config();
        LOGI("loadModel: old instance deleted, g_gpu_instance_created=%d", g_gpu_instance_created);

        // 仅在需要切换GPU类型时重建实例，CPU模式保留现有GPU实例
        if (use_turnip || use_gpu) {
            if (!g_gpu_instance_created) {
                if (use_turnip) {
                    ncnn::create_gpu_instance("libvulkan_freedreno.so");
                } else {
                    ncnn::create_gpu_instance();
                }
                g_gpu_instance_created = true;
            }
        }

        LOGI("loadModel: creating new PPOCRv6NcnnCore instance");
        g_ppocrv6 = new PPOCRv6NcnnCore;
        LOGI("loadModel: loading model files");

        int ret = g_ppocrv6->load(mgr, det_parampath.c_str(), det_modelpath.c_str(),
                                   rec_parampath.c_str(), rec_modelpath.c_str(),
                                   use_fp16, use_gpu || use_turnip);

        if (ret != 0) {
            LOGE("loadModel: Failed to load model, ret=%d", ret);
            delete g_ppocrv6;
            g_ppocrv6 = nullptr;
            reset_loaded_config();
            return JNI_FALSE;
        }

        g_ppocrv6->set_target_size(sizetypes[(int)sizeId]);
        g_model_loaded = true;
        g_loaded_model_id = (int)modelId;
        g_loaded_size_id = (int)sizeId;
        g_loaded_cpu_gpu = (int)cpuGpu;
    }

    LOGI("loadModel: Success");
    return JNI_TRUE;
}

// detectBitmap(Bitmap bitmap) -> String (JSON)
JNIEXPORT jstring JNICALL Java_org_autojs_plugin_ppocrv6_PPOCRv6Ncnn_detectBitmap(
    JNIEnv* env, jobject thiz, jobject bitmap)
{
    if (!bitmap) {
        LOGE("detectBitmap: Bitmap is null");
        return env->NewStringUTF("{\"error\":\"Bitmap is null\"}");
    }

    AndroidBitmapInfo info;
    if (AndroidBitmap_getInfo(env, bitmap, &info) != ANDROID_BITMAP_RESULT_SUCCESS) {
        LOGE("detectBitmap: Failed to get bitmap info");
        return env->NewStringUTF("{\"error\":\"Failed to get bitmap info\"}");
    }

    if (info.format != ANDROID_BITMAP_FORMAT_RGBA_8888) {
        LOGE("detectBitmap: Unsupported bitmap format %d", info.format);
        return env->NewStringUTF("{\"error\":\"Unsupported bitmap format. Use ARGB_8888.\"}");
    }

    void* pixels = nullptr;
    if (AndroidBitmap_lockPixels(env, bitmap, &pixels) != ANDROID_BITMAP_RESULT_SUCCESS) {
        LOGE("detectBitmap: Failed to lock pixels");
        return env->NewStringUTF("{\"error\":\"Failed to lock bitmap pixels\"}");
    }
    LOGI("detectBitmap: pixels locked, w=%d h=%d stride=%d, pixels=%p", info.width, info.height, info.stride, pixels);

    // 直接从 Bitmap 像素拷贝并转换 RGBA→RGB，一步完成
    // 绕过 cv::cvtColor —— 该函数在跨线程调用时会死锁（OpenCV 全局线程池问题）
    LOGI("detectBitmap: copy+convert RGBA->RGB start");
    cv::Mat rgb(info.height, info.width, CV_8UC3);
    for (uint32_t row = 0; row < info.height; row++) {
        const uint8_t* src = (const uint8_t*)pixels + row * info.stride;
        uint8_t* dst = rgb.ptr(row);
        for (uint32_t col = 0; col < info.width; col++) {
            dst[0] = src[0]; // R
            dst[1] = src[1]; // G
            dst[2] = src[2]; // B
            src += 4;
            dst += 3;
        }
    }

    AndroidBitmap_unlockPixels(env, bitmap);
    LOGI("detectBitmap: copy+convert done, pixels unlocked, rgb size=%dx%d", rgb.cols, rgb.rows);

    std::vector<Object> objects;
    {
        ncnn::MutexLockGuard g(g_lock);
        LOGI("detectBitmap: lock acquired, g_ppocrv6=%p", g_ppocrv6);

        if (g_ppocrv6) {
            g_ppocrv6->detect_and_recognize(rgb, objects);
        } else {
            LOGE("detectBitmap: OCR not initialized");
            return env->NewStringUTF("{\"error\":\"OCR not initialized. Call loadModel() first.\"}");
        }
    }
    LOGI("detectBitmap: detect done, objects=%zu", objects.size());

    std::string json = objects_to_json(objects);
    LOGI("detectBitmap: Found %zu text regions", objects.size());

    return env->NewStringUTF(json.c_str());
}

// release()

JNIEXPORT jboolean JNICALL Java_org_autojs_plugin_ppocrv6_PPOCRv6Ncnn_unloadModel(
    JNIEnv* env, jobject thiz)
{
    ncnn::MutexLockGuard g(g_lock);
    LOGI("unloadModel: force unloading current model, g_ppocrv6=%p, loaded=%d, gpu_instance=%d",
         g_ppocrv6, g_model_loaded, g_gpu_instance_created);
    if (g_ppocrv6) {
        delete g_ppocrv6;
        g_ppocrv6 = nullptr;
    }
    reset_loaded_config();
    // Keep Vulkan global instance alive to avoid driver destroy/recreate instability in emulator.
    // Individual ncnn::Net objects are destroyed above, so CPU/GPU/model hot-switch can reload safely.
    LOGI("unloadModel: done, gpu instance retained=%d", g_gpu_instance_created);
    return JNI_TRUE;
}

JNIEXPORT void JNICALL Java_org_autojs_plugin_ppocrv6_PPOCRv6Ncnn_release(
    JNIEnv* env, jobject thiz)
{
    LOGI("release: model retained until JNI_OnUnload to avoid repeated ncnn load_model");
}

} // extern "C"
