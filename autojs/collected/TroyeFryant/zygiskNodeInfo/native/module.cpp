// ZygiskNodeInfo — Zygisk 注入侧
//
// 作用：把一份 in-memory dex（agent）注入到「配置文件里指定的目标 App 主进程」，
// 由 agent 在进程内起一个 TCP loopback 服务端，按需回传当前前台窗口的 View 树 JSON。
//
// 流程：
//   preAppSpecialize  读模块目录下的 config.prop（目标包名/端口），判断当前进程是否目标；
//                     是则把 agent/classes.dex 读进内存（getModuleDir 的 fd 仅此阶段有效）。
//   postAppSpecialize ART 就绪，用 InMemoryDexClassLoader 加载 agent，调用 NodeAgent.start(port, pkg)。
//
// 依赖官方 zygisk.hpp（build.sh 自动拉取到本目录）。

#include <android/log.h>
#include <jni.h>
#include <vector>
#include <string>
#include <cstring>
#include <cstdlib>
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>

#include "zygisk.hpp"
#include "config.h"

#define LOGD(...) __android_log_print(ANDROID_LOG_DEBUG, LOG_TAG, __VA_ARGS__)
#define LOGE(...) __android_log_print(ANDROID_LOG_ERROR, LOG_TAG, __VA_ARGS__)

using zygisk::Api;
using zygisk::AppSpecializeArgs;

static bool read_full(int fd, void *buf, size_t len) {
    size_t off = 0;
    auto *p = (uint8_t *) buf;
    while (off < len) {
        ssize_t n = read(fd, p + off, len - off);
        if (n <= 0) return false;
        off += (size_t) n;
    }
    return true;
}

static std::string trim(const std::string &s) {
    size_t a = s.find_first_not_of(" \t\r\n");
    size_t b = s.find_last_not_of(" \t\r\n");
    if (a == std::string::npos) return "";
    return s.substr(a, b - a + 1);
}

class NodeModule : public zygisk::ModuleBase {
public:
    void onLoad(Api *api, JNIEnv *env) override {
        this->api = api;
        this->env = env;
    }

    // getModuleDir() 的 fd 仅在 specialize 前有效，进程 specialize 后即被关闭。
    // 因此配置与 dex 都必须在 preAppSpecialize 读入内存。
    void preAppSpecialize(AppSpecializeArgs *args) override {
        is_target = false;

        std::string nice;
        if (args->nice_name) {
            const char *n = env->GetStringUTFChars(args->nice_name, nullptr);
            if (n) { nice = n; env->ReleaseStringUTFChars(args->nice_name, n); }
        }

        int dir_fd = api->getModuleDir();
        if (dir_fd >= 0) {
            loadConfig(dir_fd);
            // 仅匹配「主进程」：nice_name == 包名本身（跳过 pkg:xxx 子进程）
            for (const auto &p : targets) {
                if (nice == p) { is_target = true; matched = p; break; }
            }
            if (is_target) readDex(dir_fd);
        }

        if (!is_target) {
            api->setOption(zygisk::DLCLOSE_MODULE_LIBRARY); // 非目标进程零残留
        }
    }

    void postAppSpecialize(const AppSpecializeArgs *) override {
        if (!is_target) return;
        LOGD("target=%s port=%d dex=%zuB", matched.c_str(), port, dex.size());
        if (dex.empty()) { LOGE("dex not preloaded"); return; }
        loadAndStartAgent();
    }

private:
    Api *api = nullptr;
    JNIEnv *env = nullptr;
    bool is_target = false;
    int port = DEFAULT_PORT;
    std::string matched;
    std::vector<std::string> targets;
    std::vector<uint8_t> dex;

    // 解析 config.prop：package=com.a,com.b   port=28900
    void loadConfig(int dir_fd) {
        targets.clear();
        port = DEFAULT_PORT;
        int fd = openat(dir_fd, CONFIG_NAME, O_RDONLY);
        if (fd < 0) { LOGE("open %s failed", CONFIG_NAME); return; }
        std::string content;
        char buf[1024];
        ssize_t n;
        while ((n = read(fd, buf, sizeof(buf))) > 0) content.append(buf, n);
        close(fd);

        size_t pos = 0;
        while (pos < content.size()) {
            size_t nl = content.find('\n', pos);
            std::string line = content.substr(pos, nl == std::string::npos ? std::string::npos : nl - pos);
            pos = (nl == std::string::npos) ? content.size() : nl + 1;
            line = trim(line);
            if (line.empty() || line[0] == '#') continue;
            size_t eq = line.find('=');
            if (eq == std::string::npos) continue;
            std::string key = trim(line.substr(0, eq));
            std::string val = trim(line.substr(eq + 1));
            if (key == "package") {
                size_t p = 0;
                while (p < val.size()) {
                    size_t c = val.find(',', p);
                    std::string one = trim(val.substr(p, c == std::string::npos ? std::string::npos : c - p));
                    if (!one.empty()) targets.push_back(one);
                    p = (c == std::string::npos) ? val.size() : c + 1;
                }
            } else if (key == "port") {
                int v = atoi(val.c_str());
                if (v > 0 && v < 65536) port = v;
            }
        }
    }

    void readDex(int dir_fd) {
        int fd = openat(dir_fd, AGENT_DEX_NAME, O_RDONLY);
        if (fd < 0) { LOGE("open dex failed"); return; }
        struct stat st{};
        if (fstat(fd, &st) != 0 || st.st_size <= 0) { close(fd); LOGE("stat dex failed"); return; }
        dex.resize(st.st_size);
        if (!read_full(fd, dex.data(), dex.size())) { close(fd); dex.clear(); LOGE("read dex failed"); return; }
        close(fd);
    }

    void loadAndStartAgent() {
        jclass cls_bb = env->FindClass("java/nio/ByteBuffer");
        jmethodID m_wrap = env->GetStaticMethodID(cls_bb, "wrap", "([B)Ljava/nio/ByteBuffer;");
        jbyteArray arr = env->NewByteArray((jsize) dex.size());
        env->SetByteArrayRegion(arr, 0, (jsize) dex.size(), (const jbyte *) dex.data());
        jobject buffer = env->CallStaticObjectMethod(cls_bb, m_wrap, arr);

        // postAppSpecialize 时 Application 尚未创建，用系统类加载器作父加载器即可
        // （agent 只依赖框架类 + 反射，不需要宿主自身的类）。
        jobject parent = getSystemClassLoader();
        if (parent == nullptr) { LOGE("parent classloader null"); return; }

        jclass cls_imdcl = env->FindClass("dalvik/system/InMemoryDexClassLoader");
        jmethodID ctor = env->GetMethodID(cls_imdcl, "<init>",
                                          "(Ljava/nio/ByteBuffer;Ljava/lang/ClassLoader;)V");
        jobject loader = env->NewObject(cls_imdcl, ctor, buffer, parent);
        if (checkAndClear("new InMemoryDexClassLoader")) return;

        jclass cls_cl = env->GetObjectClass(loader);
        jmethodID m_load = env->GetMethodID(cls_cl, "loadClass",
                                            "(Ljava/lang/String;)Ljava/lang/Class;");
        jstring name = env->NewStringUTF(dotToSlashKeep(AGENT_ENTRY_CLASS));
        auto agent_cls = (jclass) env->CallObjectMethod(loader, m_load, name);
        if (checkAndClear("loadClass agent")) return;

        jmethodID m_start = env->GetStaticMethodID(agent_cls, "start", "(ILjava/lang/String;)V");
        if (m_start == nullptr) { checkAndClear("find start()"); LOGE("no start(int,String)"); return; }
        jstring jpkg = env->NewStringUTF(matched.c_str());
        env->CallStaticVoidMethod(agent_cls, m_start, (jint) port, jpkg);
        if (checkAndClear("call start()")) return;
        LOGD("agent started on 127.0.0.1:%d", port);
    }

    // loadClass 接受点分类名，这里直接返回原字符串（保留点）
    static const char *dotToSlashKeep(const char *s) { return s; }

    bool checkAndClear(const char *where) {
        if (env->ExceptionCheck()) {
            LOGE("JNI exception at: %s", where);
            env->ExceptionDescribe();
            env->ExceptionClear();
            return true;
        }
        return false;
    }

    jobject getSystemClassLoader() {
        jclass cl = env->FindClass("java/lang/ClassLoader");
        jmethodID m = env->GetStaticMethodID(cl, "getSystemClassLoader", "()Ljava/lang/ClassLoader;");
        jobject sys = env->CallStaticObjectMethod(cl, m);
        if (checkAndClear("getSystemClassLoader")) return nullptr;
        return sys;
    }
};

REGISTER_ZYGISK_MODULE(NodeModule)
