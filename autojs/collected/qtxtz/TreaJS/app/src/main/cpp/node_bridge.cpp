#include <jni.h>
#include <string>
#include <cstdlib>
#include <cstring>
#include <mutex>
#include <queue>
#include <thread>
#include <atomic>
#include <unistd.h>
#include <fcntl.h>
#include <node.h>
#include <android/log.h>
#include <dlfcn.h>

#define LOG_TAG "TreaJsNode"
#define LOGI(...) __android_log_print(ANDROID_LOG_INFO, LOG_TAG, __VA_ARGS__)
#define LOGW(...) __android_log_print(ANDROID_LOG_WARN, LOG_TAG, __VA_ARGS__)
#define LOGE(...) __android_log_print(ANDROID_LOG_ERROR, LOG_TAG, __VA_ARGS__)

// ==================== JVM 引用 ====================
// 注意：TreaJsNodeEngine 是 Kotlin object，所有 native 方法都是 @JvmStatic，
// JNI 侧按"静态 native 方法"处理——第二个参数是 jclass，没有 jobject 实例。
static JavaVM *g_jvm = nullptr;
static jclass g_engine_class = nullptr;
static jmethodID g_on_message_method = nullptr;

// ==================== 同步原语 ====================
static std::mutex g_mutex;

// 已启动标记
static volatile bool g_node_started = false;

// ==================== 管道通信 ====================
// Android → Node.js: 写入 stdin_pipe[1], Node.js 从 stdin 读取
static int g_stdin_pipe[2] = {-1, -1};

// Node.js → Android: Node.js 写入 stdout, 读取线程从 stdout_pipe[0] 读取
static int g_stdout_pipe[2] = {-1, -1};

// 原 stdin/stdout fd 备份
static int g_orig_stdin = -1;
static int g_orig_stdout = -1;

// 读线程控制
static std::thread g_reader_thread;
static std::atomic<bool> g_reader_running(false);

// ==================== 管道锁（写端保护） ====================
static std::mutex g_pipe_write_mutex;

// 前向声明 - sendMessageToAndroid 定义在文件后方
extern "C" void sendMessageToAndroid(const char *message);

/**
 * 从 Node.js stdout 读取消息的后台线程
 * 每行一条 JSON 消息，通过 sendMessageToAndroid → JNI 回调 Kotlin
 */
static void stdoutReaderThread() {
    LOGI("stdout reader thread started");
    std::string line;
    char buf[4096];
    
    while (g_reader_running.load()) {
        ssize_t n = read(g_stdout_pipe[0], buf, sizeof(buf) - 1);
        if (n <= 0) {
            if (n == 0) {
                LOGI("stdout pipe closed (Node.js exited)");
            } else if (errno != EAGAIN && errno != EINTR) {
                LOGE("stdout pipe read error: %s", strerror(errno));
            }
            break;
        }
        
        for (ssize_t i = 0; i < n; i++) {
            char c = buf[i];
            if (c == '\n' || c == '\0') {
                if (!line.empty()) {
                    // 完整的一行消息，回调 Android
                    sendMessageToAndroid(line.c_str());
                    line.clear();
                }
            } else {
                line += c;
            }
        }
        
        // 防止行过长
        if (line.size() > 1024 * 1024) {
            LOGE("stdout line too long, truncating");
            line.clear();
        }
    }
    
    // 处理最后可能没有换行符的行
    if (!line.empty()) {
        sendMessageToAndroid(line.c_str());
    }
    
    LOGI("stdout reader thread stopped");
}

// ==================== Android → Node.js 消息入队 ====================

/**
 * 向 Node.js stdin 管道写入一条消息（线程安全）
 * 格式: JSON + 换行符
 * 确保所有字节完整写入管道
 */
extern "C"
void enqueueMessageToNode(const char *message) {
    if (g_stdin_pipe[1] < 0) {
        LOGE("stdin pipe not open, dropping message");
        return;
    }
    
    std::lock_guard<std::mutex> lock(g_pipe_write_mutex);
    
    size_t len = strlen(message);
    std::string framed;
    framed.reserve(len + 2);
    framed.append(message, len);
    framed.append("\n", 1);
    
    const char *data = framed.c_str();
    size_t remaining = framed.size();
    
    while (remaining > 0) {
        ssize_t written = write(g_stdin_pipe[1], data, remaining);
        if (written < 0) {
            if (errno == EINTR) continue;
            LOGE("Failed to write to stdin pipe: %s", strerror(errno));
            return;
        }
        data += written;
        remaining -= static_cast<size_t>(written);
    }
}

// ==================== Node.js 启动 ====================

extern "C"
JNIEXPORT jint JNICALL
Java_com_autotreajs_cxx_core_TreaJsNodeEngine_nativeStartNode(
        JNIEnv *env,
        jclass cls,
        jobjectArray arguments) {

    jsize argc = env->GetArrayLength(arguments);
    char **argv = new char*[argc];
    for (jsize i = 0; i < argc; i++) {
        jstring arg = (jstring) env->GetObjectArrayElement(arguments, i);
        const char *utf = env->GetStringUTFChars(arg, nullptr);
        size_t len = strlen(utf);
        argv[i] = new char[len + 1];
        strcpy(argv[i], utf);
        env->ReleaseStringUTFChars(arg, utf);
        env->DeleteLocalRef(arg);
    }

    LOGI("Node.js starting with %d arguments", argc);
    for (jsize i = 0; i < argc; i++) {
        LOGI("  argv[%d] = %s", i, argv[i]);
    }

    // === 创建管道 ===
    if (pipe(g_stdin_pipe) != 0) {
        LOGE("Failed to create stdin pipe: %s", strerror(errno));
        for (jsize i = 0; i < argc; i++) delete[] argv[i];
        delete[] argv;
        return -1;
    }
    if (pipe(g_stdout_pipe) != 0) {
        LOGE("Failed to create stdout pipe: %s", strerror(errno));
        close(g_stdin_pipe[0]);
        close(g_stdin_pipe[1]);
        g_stdin_pipe[0] = g_stdin_pipe[1] = -1;
        for (jsize i = 0; i < argc; i++) delete[] argv[i];
        delete[] argv;
        return -1;
    }

    // 保持 stdin 写端为阻塞模式，确保消息完整发送
    // Node.js 侧会持续读取管道，写操作不会长时间阻塞

    // === 保存原始 fd 并重定向 stdin/stdout ===
    g_orig_stdin = dup(STDIN_FILENO);
    g_orig_stdout = dup(STDOUT_FILENO);
    
    dup2(g_stdin_pipe[0], STDIN_FILENO);   // Node.js 从管道读端读取
    dup2(g_stdout_pipe[1], STDOUT_FILENO); // Node.js 写入管道写端

    // 关闭 Node.js 不需要的管道端
    close(g_stdin_pipe[0]);
    g_stdin_pipe[0] = -1;
    close(g_stdout_pipe[1]);
    g_stdout_pipe[1] = -1;

    LOGI("Pipes created and stdin/stdout redirected");

    // === 启动 stdout 读取线程 ===
    g_reader_running.store(true);
    g_reader_thread = std::thread(stdoutReaderThread);

    // === 保存 JVM 引用 ===
    env->GetJavaVM(&g_jvm);
    {
        std::lock_guard<std::mutex> lock(g_mutex);
        if (g_engine_class) {
            env->DeleteGlobalRef(g_engine_class);
            g_engine_class = nullptr;
        }
        // 静态 native 方法：第二个参数本身就是 jclass，直接保存全局引用即可
        g_engine_class = (jclass) env->NewGlobalRef(cls);
        g_on_message_method = env->GetStaticMethodID(
            g_engine_class,
            "onMessageFromNode",
            "(Ljava/lang/String;)V"
        );
        g_node_started = true;
    }

    // === 启动 Node.js（阻塞） ===
    LOGI("Calling node::Start...");
    int exit_code = node::Start(static_cast<int>(argc), argv);
    LOGI("Node.js exited with code %d", exit_code);

    // === 清理 ===
    g_reader_running.store(false);
    
    // 关闭写端以通知读线程
    if (g_stdout_pipe[0] >= 0) {
        close(g_stdout_pipe[0]);
        g_stdout_pipe[0] = -1;
    }
    
    if (g_reader_thread.joinable()) {
        g_reader_thread.join();
    }

    // 恢复原始 stdin/stdout
    if (g_orig_stdin >= 0) {
        dup2(g_orig_stdin, STDIN_FILENO);
        close(g_orig_stdin);
        g_orig_stdin = -1;
    }
    if (g_orig_stdout >= 0) {
        dup2(g_orig_stdout, STDOUT_FILENO);
        close(g_orig_stdout);
        g_orig_stdout = -1;
    }

    // 关闭管道
    if (g_stdin_pipe[1] >= 0) {
        close(g_stdin_pipe[1]);
        g_stdin_pipe[1] = -1;
    }

    // 清理 JVM 引用
    {
        std::lock_guard<std::mutex> lock(g_mutex);
        g_node_started = false;
        if (g_engine_class) {
            JNIEnv *cleanEnv = nullptr;
            if (g_jvm->GetEnv((void**)&cleanEnv, JNI_VERSION_1_6) == JNI_OK && cleanEnv) {
                cleanEnv->DeleteGlobalRef(g_engine_class);
            }
            g_engine_class = nullptr;
        }
        g_on_message_method = nullptr;
    }

    // 清理 argv
    for (jsize i = 0; i < argc; i++) delete[] argv[i];
    delete[] argv;

    return exit_code;
}

// ==================== 检查 Node.js 可用性 ====================

extern "C"
JNIEXPORT jboolean JNICALL
Java_com_autotreajs_cxx_core_TreaJsNodeEngine_nativeIsNodeAvailable(
        JNIEnv *env,
        jclass /* cls */) {

    const char *candidates[] = {
        "libnode.so",
        "libtreajs_node.so",
        nullptr
    };

    void *handle = nullptr;
    for (int i = 0; candidates[i] != nullptr; i++) {
        handle = dlopen(candidates[i], RTLD_NOW | RTLD_NOLOAD);
        if (handle != nullptr) break;
        handle = dlopen(candidates[i], RTLD_NOW);
        if (handle != nullptr) break;
    }

    if (handle == nullptr) {
        LOGW("libnode.so not found");
        return JNI_FALSE;
    }

    void *sym = dlsym(handle, "_ZN4node5StartEiPPc");
    if (sym == nullptr) {
        sym = dlsym(handle, "node_start");
    }

    bool available = (sym != nullptr);
    if (!available) {
        LOGW("libnode.so loaded but node::Start symbol missing");
    }
    return available ? JNI_TRUE : JNI_FALSE;
}

// ==================== Android → Node.js 消息发送 ====================

extern "C"
JNIEXPORT void JNICALL
Java_com_autotreajs_cxx_core_TreaJsNodeEngine_nativeSendToNode(
        JNIEnv *env,
        jclass /* cls */,
        jstring message) {

    const char *utf = env->GetStringUTFChars(message, nullptr);
    if (!utf) return;

    LOGI("Sending to Node.js: %.200s...", utf);
    enqueueMessageToNode(utf);

    env->ReleaseStringUTFChars(message, utf);
}

// ==================== 检查 Node.js 是否就绪 ====================

extern "C"
JNIEXPORT jboolean JNICALL
Java_com_autotreajs_cxx_core_TreaJsNodeEngine_nativeIsNodeReady(
        JNIEnv *env,
        jclass /* cls */) {

    std::lock_guard<std::mutex> lock(g_mutex);
    return g_node_started && g_engine_class != nullptr ? JNI_TRUE : JNI_FALSE;
}

// ==================== Node.js → Android 消息回调 ====================

/**
 * 从 Node.js 端（或 stdout 读取线程）调用，将消息发送回 Android 端
 */
extern "C"
void sendMessageToAndroid(const char *message) {
    if (!message || message[0] == '\0') return;
    
    JavaVM *local_jvm = nullptr;
    jclass local_engine_class = nullptr;
    jmethodID local_on_message_method = nullptr;
    
    {
        std::lock_guard<std::mutex> lock(g_mutex);
        local_jvm = g_jvm;
        local_engine_class = g_engine_class;
        local_on_message_method = g_on_message_method;
    }
    
    if (!local_jvm || !local_engine_class || !local_on_message_method) {
        LOGE("Cannot send message: JVM refs not initialized");
        return;
    }

    JNIEnv *env = nullptr;
    bool need_detach = false;

    int status = local_jvm->GetEnv((void**)&env, JNI_VERSION_1_6);
    if (status == JNI_EDETACHED) {
        if (local_jvm->AttachCurrentThread(&env, nullptr) != JNI_OK) {
            LOGE("Failed to attach current thread to JVM");
            return;
        }
        need_detach = true;
    }

    if (env) {
        jstring jmsg = env->NewStringUTF(message);
        if (jmsg) {
            env->CallStaticVoidMethod(local_engine_class, local_on_message_method, jmsg);
            env->DeleteLocalRef(jmsg);
        }
    }

    // 注意：不从 JVM detach，因为此线程会在整个 Node 生命周期内持续回调
}
