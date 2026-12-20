#include "ui/ImageLib.h"
#include "ui/Overlay.h"         // 截图流程：captureStart 最小化主窗 + 框选
#include "ui/Schema.h"          // findAction/compileParam/decompileParam（重命名联动步骤）
#include "ui/UiRender.h"        // 主题感知语义色（提示文字随主题深浅）
#include "core/Config.h"        // g_cfg.image_dir
#include "core/Logger.h"        // exeDir / utf8ToWstring / wstringToUtf8
#include "vision/ImageFinder.h" // captureScreen（截图存 PNG）
#include "imgui.h"
#include <Windows.h>
#include <d3d11.h>
#include <commdlg.h>
#include <shellapi.h>
#include <opencv2/core.hpp>
#include <opencv2/imgproc.hpp>
#include <opencv2/imgcodecs.hpp>
#include <algorithm>
#include <cstdio>
#include <cstring>
#include <cwctype>
#include <map>
#include <set>
#include <vector>

namespace axui {

// ================= DX11 设备（main.cpp 注入） =================
static ID3D11Device*        s_dev = nullptr;
static ID3D11DeviceContext* s_ctx = nullptr;

void imageLibSetDevice(ID3D11Device* dev, ID3D11DeviceContext* ctx) {
    s_dev = dev;
    s_ctx = ctx;
}

static bool fileExistsW(const std::wstring& p) {
    return GetFileAttributesW(p.c_str()) != INVALID_FILE_ATTRIBUTES;
}

// ---- 引擎查找顺序（与 ImageFinder::resolveImagePath 一致）----
std::string imageResolvePath(const std::string& imageName) {
    std::wstring name = ax::utf8ToWstring(imageName);
    if (!ax::g_cfg.image_dir.empty()) {
        std::wstring p = ax::utf8ToWstring(ax::g_cfg.image_dir);
        if (!p.empty() && p.back() != L'\\') p += L'\\';
        p += name;
        if (fileExistsW(p)) return ax::wstringToUtf8(p);
    }
    std::wstring p1 = ax::utf8ToWstring(ax::exeDir()) + L"\\" + name;
    if (fileExistsW(p1)) return ax::wstringToUtf8(p1);
    std::wstring p2 = ax::utf8ToWstring(ax::exeDir()) + L"\\image\\" + name;
    if (fileExistsW(p2)) return ax::wstringToUtf8(p2);
    return {};
}

// 图片库展示目录：配置表「图片存放位置」优先，否则 exe目录\image
static std::string imageDir() {
    std::string d = ax::g_cfg.image_dir.empty() ? (ax::exeDir() + "\\image") : ax::g_cfg.image_dir;
    // 去尾部斜杠：否则 dir + "\\" + name 会出现双反斜杠，与 imageResolvePath 的解析结果字符串不一致，
    // 导致卡片「运行使用另一位置同名文件」全量误报
    while (!d.empty() && (d.back() == '\\' || d.back() == '/')) d.pop_back();
    if (d.empty()) d = ax::exeDir() + "\\image";
    return d;
}

// ---- 目录扫描（非递归，仅常见图片扩展名）----
static std::vector<std::string> scanImages() {
    std::vector<std::string> out;
    std::wstring dir = ax::utf8ToWstring(imageDir());
    WIN32_FIND_DATAW fd;
    HANDLE h = FindFirstFileW((dir + L"\\*").c_str(), &fd);
    if (h == INVALID_HANDLE_VALUE) return out;
    do {
        if (fd.dwFileAttributes & FILE_ATTRIBUTE_DIRECTORY) continue;
        std::wstring fn = fd.cFileName;
        auto pos = fn.find_last_of(L'.');
        if (pos == std::wstring::npos) continue;
        std::wstring ext = fn.substr(pos);
        for (auto& c : ext) c = (wchar_t)towlower(c);
        if (ext == L".png" || ext == L".jpg" || ext == L".jpeg" || ext == L".bmp")
            out.push_back(ax::wstringToUtf8(fn));
    } while (FindNextFileW(h, &fd));
    FindClose(h);
    std::sort(out.begin(), out.end());
    return out;
}

// 审计修复：目录列表缓存（扫描结果 + 目录 mtime），仅目录变化/导入删除重命名后重新扫描，
// 不再每帧 FindFirstFileW 遍历整个图片目录并 sort
static std::vector<std::string> s_dirNames;
static std::string s_dirCachedPath;
static long long s_dirStamp = -2;
static bool s_dirDirty = true;

static long long dirStampOf(const std::string& dir) {
    WIN32_FILE_ATTRIBUTE_DATA ad{};
    if (!GetFileAttributesExW(ax::utf8ToWstring(dir).c_str(), GetFileExInfoStandard, &ad))
        return -1;
    return ((long long)ad.ftLastWriteTime.dwHighDateTime << 32) | (long long)ad.ftLastWriteTime.dwLowDateTime;
}

static const std::vector<std::string>& cachedImageNames(const std::string& dir) {
    long long st = dirStampOf(dir);
    if (s_dirDirty || dir != s_dirCachedPath || st != s_dirStamp) {
        s_dirNames = scanImages();
        s_dirCachedPath = dir;
        s_dirStamp = st;
        s_dirDirty = false;
    }
    return s_dirNames;
}

// ---- 缩略图纹理缓存（OpenCV 解码 → RGBA → D3D11 纹理；失败缓存空 = 同版本不再重试）----
// 缓存条目带文件版本（mtime+size）：外部删除/替换同名图片后旧纹理必须失效，
// 否则会一直显示删除前的旧缩略图（用户反馈的缓存问题根因）。
struct ThumbTex {
    ID3D11ShaderResourceView* srv = nullptr;
    int w = 0, h = 0;                 // 缩略图纹理尺寸
    int origW = 0, origH = 0;         // 原图尺寸（信息栏显示用，不放大 96px 纹理当原图）
    bool statValid = false;          // 是否已记录文件版本（false = 命中时按版本变化处理）
    long long stamp = -2;            // 文件 LastWriteTime（64 位 FILETIME；-1 = 文件不存在/不可读）
    unsigned long long fsize = 0;    // 文件大小
    double checkAt = 0.0;            // 上次文件版本校验时间（节流：0.25s 内重复查询不再 stat）
};
static std::map<std::string, ThumbTex> s_tex;
static std::map<std::string, std::string> s_resolveCache; // 图片名 → 运行解析路径（随目录 mtime 失效）
static long long s_resolveStamp = -2;                     // 缓存对应的目录版本戳
static int s_loadBudget = 0; // 每帧最多加载几张（drawImageLib 开头重置）
static std::set<std::string> s_selImgs; // 多选集合（点击/Ctrl+点击；拖拽时按 | 拼成多目标）
static std::vector<std::string> s_selOrder; // 多选的点击顺序（set 只保证唯一、不保序；拖拽按这个顺序拼）
static bool s_capturing = false;        // 截图导入：框选流程进行中

// 审计修复：删除/重命名时本帧 ImGui 绘制数据仍引用该 SRV，不能立刻 Release；
// 先移出 s_tex 并放入待释放列表，下一帧开头（上一帧 RenderDrawData 已提交）统一回收
static std::vector<ID3D11ShaderResourceView*> s_retiredTex;

static void retireThumb(const std::string& path) {
    auto it = s_tex.find(path);
    if (it == s_tex.end()) return;
    if (it->second.srv) s_retiredTex.push_back(it->second.srv);
    s_tex.erase(it);
}

static void releaseRetiredThumbs() {
    for (ID3D11ShaderResourceView* srv : s_retiredTex)
        if (srv) srv->Release();
    s_retiredTex.clear();
}

// 目录列表刷新后清理已不存在的路径缓存：外部删除的图片不再遍历，旧 SRV 需释放；
// 同名替换/原地覆盖由 loadThumb 的文件版本校验处理。
static void releaseStaleThumbs(const std::string& dir, const std::vector<std::string>& names) {
    const std::string prefix = dir + "\\";
    std::vector<std::string> drop;
    for (const auto& kv : s_tex) {
        if (kv.first.rfind(prefix, 0) != 0) continue;
        if (std::find(names.begin(), names.end(), kv.first.substr(prefix.size())) == names.end())
            drop.push_back(kv.first);
    }
    for (const auto& p : drop) retireThumb(p);
}

// 审计修复：导入同名素材时生成唯一文件名（名.png → 名(1).png），绝不覆盖已有素材
static std::string uniqueImagePath(const std::string& dir, const std::string& name) {
    std::string first = dir + "\\" + name;
    if (!fileExistsW(ax::utf8ToWstring(first))) return first;
    auto dot = name.find_last_of('.');
    std::string stem = (dot == std::string::npos) ? name : name.substr(0, dot);
    std::string ext = (dot == std::string::npos) ? std::string() : name.substr(dot);
    for (int i = 1; i < 10000; ++i) {
        std::string cand = dir + "\\" + stem + "(" + std::to_string(i) + ")" + ext;
        if (!fileExistsW(ax::utf8ToWstring(cand))) return cand;
    }
    return {};
}

// 截图保存：OpenCV 抓屏 → PNG 字节 → 写文件（imwrite 不支持中文路径，用 _wfopen）
static void saveCapture(UiApp& app, const std::string& dir, const PickResult& pr) {
    ax::ScreenRect reg{ pr.x, pr.y, pr.w, pr.h };
    cv::Mat bgr;
    if (!ax::ImageFinder::captureScreen(reg, bgr) || bgr.empty()) {
        app.status = "截图失败（抓屏出错）";
        return;
    }
    std::vector<uchar> buf;
    if (!cv::imencode(".png", bgr, buf)) {
        app.status = "截图失败（PNG 编码出错）";
        return;
    }
    // 固定开头 ImageN（N 从 1 递增避开已有文件）
    std::string name;
    for (int i = 1; i < 1000; ++i) {
        std::string cand = "Image" + std::to_string(i) + ".png";
        if (GetFileAttributesW(ax::utf8ToWstring(dir + "\\" + cand).c_str()) == INVALID_FILE_ATTRIBUTES) {
            name = cand;
            break;
        }
    }
    if (name.empty()) {
        // 不再回退覆盖 Image1：用 (n) 后缀生成唯一名（与导入同一个唯一命名规则）
        std::string uniq = uniqueImagePath(dir, "Image_capture.png");
        if (uniq.empty()) { app.status = "截图失败（文件名已用满）"; return; }
        auto p = uniq.find_last_of("\\/");
        name = (p == std::string::npos) ? uniq : uniq.substr(p + 1);
    }
    CreateDirectoryW(ax::utf8ToWstring(dir).c_str(), nullptr);
    std::string dest = dir + "\\" + name;
    // 独占新建（"x"）：文件已存在则失败，绝不覆盖旧素材；
    // 写入/关闭都检查结果，磁盘满或写入不完整时清理残留并明确报错
    FILE* fp = _wfopen(ax::utf8ToWstring(dest).c_str(), L"wbx");
    if (!fp) { app.status = "截图失败（无法新建文件，可能已存在）"; return; }
    const size_t wrote = fwrite(buf.data(), 1, buf.size(), fp);
    const int closed = fclose(fp);
    if (wrote != buf.size() || closed != 0) {
        DeleteFileW(ax::utf8ToWstring(dest).c_str());
        app.status = "截图失败（写入不完整，已清理残留）";
        return;
    }
    retireThumb(dest); // 新截图路径可能残留旧/失败缓存（同名 ImageN 之前被删过）
    app.status = std::string("已保存截图 ") + name + "（可直接拖进步骤列表）";
}

// 导入前校验：能真正解码成图片（避免把伪装成图片/损坏的文件复制进素材目录）
static bool canDecodeImage(const std::string& path) {
    FILE* fp = _wfopen(ax::utf8ToWstring(path).c_str(), L"rb");
    if (!fp) return false;
    std::vector<uchar> buf;
    const size_t kMaxBytes = 64ull * 1024ull * 1024ull; // 上限 64MB：避免伪装成图片的巨型文件占满内存
    uchar tmp[8192];
    size_t n;
    while ((n = fread(tmp, 1, sizeof(tmp), fp)) > 0) {
        buf.insert(buf.end(), tmp, tmp + n);
        if (buf.size() > kMaxBytes) {
            fclose(fp);
            return false;
        }
    }
    fclose(fp);
    if (buf.empty()) return false;
    return !cv::imdecode(buf, cv::IMREAD_COLOR).empty();
}

// 图片名归一化：去两端空白 + 小写（Windows 文件名不区分大小写，引擎解析也会 trim）
static std::string normImageName(std::string t) {
    while (!t.empty() && (t.front() == ' ' || t.front() == '\t')) t.erase(t.begin());
    while (!t.empty() && (t.back() == ' ' || t.back() == '\t')) t.pop_back();
    for (auto& c : t) c = (char)tolower((unsigned char)c);
    return t;
}

// 当前工作簿里引用这张图的步骤数（主表 + 宏块；「图片识别」行的 image 参数按 | 分段比较）
static int countImageRefs(const UiApp& app, const std::string& name) {
    const ActionDef* a = findAction("图片识别");
    if (!a) return 0;
    const std::string want = normImageName(name);
    auto countIn = [&](const std::vector<UiStep>& steps) {
        int n = 0;
        for (const auto& s : steps) {
            if (!s.ctrl.empty() || s.action != "图片识别") continue;
            auto f = decompileParam(*a, s.param);
            std::string imgs = f["image"];
            if (imgs.empty()) continue;
            std::string cur;
            bool hit = false;
            for (char ch : imgs + "|") {
                if (ch == '|') {
                    if (!hit && normImageName(cur) == want) { hit = true; ++n; }
                    cur.clear();
                } else {
                    cur += ch;
                }
            }
        }
        return n;
    };
    int n = countIn(app.steps);
    for (const auto& b : app.blocks) n += countIn(b.second);
    return n;
}

// 删除到回收站（FOF_ALLOWUNDO）：图片库删除不再直接永久删除。
// FOF_ALLOWUNDO 只对完全限定路径生效，先转绝对路径（配置为相对路径时也不会变成永久删除）
static bool recycleImageFile(const std::string& path) {
    wchar_t full[MAX_PATH]{};
    if (!GetFullPathNameW(ax::utf8ToWstring(path).c_str(), MAX_PATH, full, nullptr)) return false;
    std::wstring w = full;
    w.push_back(L'\0');
    w.push_back(L'\0');
    SHFILEOPSTRUCTW op{};
    op.wFunc = FO_DELETE;
    op.pFrom = w.c_str();
    op.fFlags = FOF_ALLOWUNDO | FOF_NOCONFIRMATION | FOF_SILENT | FOF_NOERRORUI;
    return SHFileOperationW(&op) == 0;
}

// 重命名联动：把步骤/宏块里「图片识别」image 参数中引用旧名的段改成新名（支持 A|B 多目标）
// 返回被修改的步骤数；比较时去两端空白 + 不区分大小写（与引擎解析/Windows 文件名语义一致）
static int renameImageRefs(UiApp& app, const std::string& oldName, const std::string& newName) {
    const ActionDef* a = findAction("图片识别");
    if (!a) return 0;
    auto norm = [](std::string t) {
        while (!t.empty() && (t.front() == ' ' || t.front() == '\t')) t.erase(t.begin());
        while (!t.empty() && (t.back() == ' ' || t.back() == '\t')) t.pop_back();
        for (auto& c : t) c = (char)tolower((unsigned char)c);
        return t;
    };
    const std::string want = norm(oldName);
    auto fixSteps = [&](std::vector<UiStep>& steps) -> int {
        int n = 0;
        for (UiStep& s : steps) {
            if (!s.ctrl.empty() || s.action != "图片识别") continue;
            auto f = decompileParam(*a, s.param);
            std::string imgs = f["image"];
            if (imgs.empty()) continue;
            std::vector<std::string> parts;
            std::string cur;
            for (char ch : imgs + "|") {
                if (ch == '|') { parts.push_back(cur); cur.clear(); }
                else cur += ch;
            }
            bool hit = false;
            for (auto& p : parts) if (norm(p) == want) { p = newName; hit = true; }
            if (!hit) continue;
            std::string joined;
            for (size_t i = 0; i < parts.size(); ++i)
                joined += (i ? "|" : "") + parts[i];
            f["image"] = joined;
            s.param = compileParam(*a, f);
            ++n;
        }
        return n;
    };
    int n = fixSteps(app.steps);
    for (auto& b : app.blocks) n += fixSteps(b.second);
    return n;
}

/** 读取文件版本（mtime + 大小）；文件不存在或不可读返回 false。
 *  缩略图缓存命中前用它校验，外部删除/替换同名文件后自动失效重载。 */
static bool statFileVersion(const std::string& path, long long& stamp, unsigned long long& fsize) {
    WIN32_FILE_ATTRIBUTE_DATA ad{};
    if (!GetFileAttributesExW(ax::utf8ToWstring(path).c_str(), GetFileExInfoStandard, &ad))
        return false;
    stamp = ((long long)ad.ftLastWriteTime.dwHighDateTime << 32) | (long long)ad.ftLastWriteTime.dwLowDateTime;
    fsize = ((unsigned long long)ad.nFileSizeHigh << 32) | ad.nFileSizeLow;
    return true;
}

static bool loadThumb(const std::string& path, bool ignoreBudget = false) {
    auto it = s_tex.find(path);
    const double now = ImGui::GetTime();
    // 节流：0.25s 内重复查询直接命中，避免大目录时每帧对每张图 GetFileAttributesExW（实测 300 张≈1.6ms/帧）
    if (it != s_tex.end() && it->second.statValid && now - it->second.checkAt < 0.25)
        return it->second.srv != nullptr;
    long long curStamp = -1;
    unsigned long long curSize = 0;
    const bool fileOk = statFileVersion(path, curStamp, curSize);
    if (it != s_tex.end()) {
        // 版本一致才命中（失败缓存同版本也不重试）；文件被删除/替换/同名新文件 → 丢弃旧缓存重新加载
        if (it->second.statValid && it->second.stamp == curStamp && it->second.fsize == curSize) {
            it->second.checkAt = now;
            return it->second.srv != nullptr;
        }
        retireThumb(path);
    }
    if (!fileOk) {
        // 文件不存在/不可读：记录空缓存（版本 -1），文件出现后 stat 成功即自动重试
        ThumbTex miss;
        miss.statValid = true;
        miss.stamp = -1;
        miss.fsize = 0;
        miss.checkAt = now;
        s_tex[path] = miss;
        return false;
    }
    // 完善：预览缩略图不受 s_loadBudget 限制（参数检查器一次最多 8 张，且图片库窗口打开时预算可能已耗尽）
    if (!s_dev || (!ignoreBudget && s_loadBudget <= 0)) return false;
    if (!ignoreBudget) --s_loadBudget;
    auto cacheFail = [&]() {
        ThumbTex t;
        t.statValid = true;
        t.stamp = curStamp;
        t.fsize = curSize;
        t.checkAt = now;
        s_tex[path] = t; // 失败缓存带版本：同文件不重试，文件变化后重试
        return false;
    };
    cv::Mat bgr;
    {
        FILE* fp = _wfopen(ax::utf8ToWstring(path).c_str(), L"rb");
        if (!fp) return cacheFail();
        std::vector<uchar> buf;
        uchar tmp[8192];
        size_t n;
        while ((n = fread(tmp, 1, sizeof(tmp), fp)) > 0)
            buf.insert(buf.end(), tmp, tmp + n);
        fclose(fp);
        bgr = cv::imdecode(buf, cv::IMREAD_COLOR);
    }
    if (bgr.empty()) return cacheFail();
    cv::Mat scaled;
    double r = std::min(96.0 / (double)bgr.cols, 96.0 / (double)bgr.rows);
    if (r < 1.0 && r > 0) cv::resize(bgr, scaled, cv::Size(), r, r, cv::INTER_AREA);
    else scaled = bgr;
    cv::Mat rgba;
    cv::cvtColor(scaled, rgba, cv::COLOR_BGR2RGBA);
    D3D11_TEXTURE2D_DESC d{};
    d.Width  = rgba.cols;
    d.Height = rgba.rows;
    d.MipLevels = 1;
    d.ArraySize = 1;
    d.Format = DXGI_FORMAT_R8G8B8A8_UNORM;
    d.SampleDesc.Count = 1;
    d.Usage = D3D11_USAGE_DEFAULT;
    d.BindFlags = D3D11_BIND_SHADER_RESOURCE;
    D3D11_SUBRESOURCE_DATA sd{};
    sd.pSysMem = rgba.data;
    sd.SysMemPitch = (UINT)rgba.step[0];
    ID3D11Texture2D* tex = nullptr;
    if (FAILED(s_dev->CreateTexture2D(&d, &sd, &tex))) return cacheFail();
    ID3D11ShaderResourceView* srv = nullptr;
    HRESULT hr = s_dev->CreateShaderResourceView(tex, nullptr, &srv);
    tex->Release();
    if (FAILED(hr)) return cacheFail();
    ThumbTex t;
    t.srv = srv;
    t.w = rgba.cols;
    t.h = rgba.rows;
    t.origW = bgr.cols;   // 缩放前的原图尺寸（信息栏/Tooltip 显示真实宽高）
    t.origH = bgr.rows;
    t.statValid = true;
    t.stamp = curStamp;
    t.fsize = curSize;
    t.checkAt = now;
    s_tex[path] = t;
    return true;
}

// 完善：参数检查器图片预览缩略图——imageResolvePath 解析 + loadThumb（忽略每帧预算）加载，
// 成功按原始比例显示（最大边 maxSize），失败画红框 + 「缺失」；悬停显示文件名/解析路径。
void imageLibDrawPreviewThumb(const std::string& imageName, float maxSize) {
    const std::string path = imageResolvePath(imageName);
    const ImVec2 p = ImGui::GetCursorScreenPos();
    if (!path.empty() && loadThumb(path, true)) {
        ThumbTex& t = s_tex[path];
        float w = (float)t.w, h = (float)t.h;
        if (w <= 0.0f || h <= 0.0f) { w = maxSize; h = maxSize; } // 纹理尺寸异常时用占位方块
        const float k = std::min(maxSize / w, maxSize / h);
        if (k < 1.0f) { w *= k; h *= k; } // 只缩小不放大：小图保持原尺寸
        ImGui::Image((ImTextureID)(intptr_t)t.srv, ImVec2(w, h));
        // ImGui 1.92 的 Image 是 id=0 的 item（IsItemHovered 不生效），用鼠标矩形判断缩略图悬停；
        // 再叠加窗口 hover 判断，避免右栏被其它窗口遮挡时仍弹 tooltip
        if (ImGui::IsWindowHovered(ImGuiHoveredFlags_ChildWindows)
            && ImGui::IsMouseHoveringRect(p, ImVec2(p.x + w, p.y + h))) {
            ImGui::BeginTooltip();
            ImGui::Text("%s", imageName.c_str());
            ImGui::TextDisabled("%s", path.c_str());
            ImGui::EndTooltip();
        }
        return;
    }
    // 缺失/解码失败：固定方块红框 + 居中红字（不占图片库窗口的失败缓存，路径每次重新解析）
    ImGui::Dummy(ImVec2(maxSize, maxSize));
    ImDrawList* dl = ImGui::GetWindowDrawList();
    dl->AddRect(p, ImVec2(p.x + maxSize, p.y + maxSize), IM_COL32(210, 70, 70, 255), 3.0f, 0, 2.0f);
    const char* miss = "缺失";
    const ImVec2 ts = ImGui::CalcTextSize(miss);
    dl->AddText(ImVec2(p.x + (maxSize - ts.x) * 0.5f, p.y + (maxSize - ts.y) * 0.5f),
                IM_COL32(225, 90, 90, 255), miss);
    if (ImGui::IsWindowHovered(ImGuiHoveredFlags_ChildWindows)
        && ImGui::IsMouseHoveringRect(p, ImVec2(p.x + maxSize, p.y + maxSize))) {
        ImGui::BeginTooltip();
        ImGui::Text("%s", imageName.c_str());
        ImGui::TextDisabled("%s", path.empty()
            ? "未找到：配置图片目录 / exe目录 / exe目录\\image 均无此文件"
            : (path + "（解码失败）").c_str());
        ImGui::EndTooltip();
    }
}

// ---- 导入：单文件选择（png/jpg/bmp）----
static std::string pickImageFile() {
    wchar_t buf[4096] = {};
    OPENFILENAMEW ofn{};
    ofn.lStructSize = sizeof(ofn);
    ofn.lpstrFilter = L"图片文件 (*.png;*.jpg;*.jpeg;*.bmp)\0*.png;*.jpg;*.jpeg;*.bmp\0所有文件 (*.*)\0*.*\0";
    ofn.lpstrFile = buf;
    ofn.nMaxFile = 4096;
    ofn.Flags = OFN_NOCHANGEDIR | OFN_FILEMUSTEXIST;
    if (!GetOpenFileNameW(&ofn)) return {};
    return ax::wstringToUtf8(buf);
}

// 按像素宽度截断文件名：以完整 UTF-8 字符为单位，避免把中文截成半个字符变乱码
static std::string truncateForWidth(const std::string& s, float maxW) {
    if (ImGui::CalcTextSize(s.c_str()).x <= maxW) return s;
    const char* ell = "…";
    const float ellW = ImGui::CalcTextSize(ell).x;
    std::string out;
    size_t i = 0;
    while (i < s.size()) {
        const unsigned char c = (unsigned char)s[i];
        size_t len = (c < 0x80) ? 1 : ((c >> 5) == 0x6 ? 2 : ((c >> 4) == 0xE ? 3 : 4));
        if (i + len > s.size()) break;
        const std::string cand = out + s.substr(i, len);
        if (ImGui::CalcTextSize((cand + ell).c_str()).x > maxW) break;
        out = cand;
        i += len;
    }
    return out + ell;
}

void drawImageLib(UiApp& app) {
    static std::set<std::string> s_ackDel; // 删除二次确认（键 = 完整路径，换目录/关闭窗口即失效）
    static std::string s_ackDelDir;        // s_ackDel 所属目录（切目录时清空确认态）
    // 改名：与「执行方案管理」一致——卡片名称行内编辑（Enter 或「确定」提交，「取消」还原）；
    // 不用弹窗（本项目 ImGui 配置下 modal/popup 按钮点不动，普通弹窗又会让卡片布局跳动）
    static std::string s_renaming; // 正在改名的文件名（空 = 非编辑态）
    static char s_renameBuf[128];
    static bool s_focusRename = false; // 刚进入编辑态：下一帧把键盘焦点放到输入框
    releaseRetiredThumbs(); // 审计修复：上一帧绘制数据已提交，这里统一释放延迟回收的缩略图 SRV
    if (!app.showImages) {
        // 审计修复2：截图期间关闭图片库也要收尾——轮询框选结果，结束/取消后恢复主窗并清 s_capturing。
        // 原实现直接 return：重开图片库会消费上一次已完成的截图（主窗已恢复，可能把 AutoX 截进去），
        // 或一直停在"在屏幕上拖框选区域…"的假状态（M7）。
        if (s_capturing) {
            PickResult pr = pickPoll();
            if (pr.done || pr.canceled) {
                s_capturing = false;
                captureDone(); // 截图流程没有 Overlay 的恢复路径，必须由这里恢复主窗
                if (pr.done)
                    app.status = "截图已放弃（截图期间图片库被关闭），请重新点「截图导入」";
            }
        }
        s_selImgs.clear();
        s_ackDel.clear(); // 关闭窗口清掉删除确认态（原来会保留到重开/换目录）
        s_ackDelDir.clear();
        s_renaming.clear(); // 关闭窗口也清掉改名编辑态（输入不保留）
        s_focusRename = false;
        return;
    }
    s_loadBudget = 6; // 每帧最多解码 6 张

    ImGui::SetNextWindowSize(ImVec2(660, 500), ImGuiCond_FirstUseEver);
    ImGui::Begin("图片库", &app.showImages, ImGuiWindowFlags_NoCollapse);
    std::string dir = imageDir();
    if (s_ackDelDir != dir) { // 换目录：旧的确认态失效（同名文件不继承）
        s_ackDel.clear();
        s_ackDelDir = dir;
        s_renaming.clear(); // 换目录：改名编辑态同样失效
        s_focusRename = false;
    }
    {
        std::string shortDir = dir;
        if (shortDir.size() > 52) shortDir = "…" + shortDir.substr(shortDir.size() - 50);
        ImGui::TextDisabled("目录：%s", shortDir.c_str()); // 长路径截断成尾段，悬停看完整
        if (ImGui::IsItemHovered()) ImGui::SetTooltip("%s", dir.c_str());
    }
    if (ImGui::SmallButton("打开目录"))
        ShellExecuteW(nullptr, L"open", ax::utf8ToWstring(dir).c_str(), nullptr, nullptr, SW_SHOWNORMAL);
    ImGui::SameLine();
    if (ImGui::SmallButton("导入图片…")) {
        std::string src = pickImageFile();
        if (!src.empty()) {
            auto pos = src.find_last_of("\\/");
            std::string name = pos == std::string::npos ? src : src.substr(pos + 1);
            std::string lower = name;
            for (auto& c : lower) c = (char)tolower((unsigned char)c);
            auto endsWith = [&](const char* ext) {
                const size_t n = std::strlen(ext);
                return lower.size() >= n && lower.compare(lower.size() - n, n, ext) == 0;
            };
            // 列表只显示 PNG/JPG/JPEG/BMP：导入前就用同一套扩展名规则 + 解码校验，避免导入后找不到
            const bool extOk = endsWith(".png") || endsWith(".jpg") || endsWith(".jpeg") || endsWith(".bmp");
            CreateDirectoryW(ax::utf8ToWstring(dir).c_str(), nullptr);
            // 同名不覆盖——自动生成唯一文件名（名(1).png…），成功后刷新目录/缩略图缓存
            std::string unique = extOk ? uniqueImagePath(dir, name) : std::string();
            if (!extOk) {
                app.status = "导入失败：仅支持 PNG/JPG/JPEG/BMP（当前：" + name + "）";
            } else if (src == dir + "\\" + name) {
                app.status = "已存在同路径图片 " + name;
            } else if (unique.empty()) {
                app.status = "导入失败（同名文件过多，无法生成唯一文件名）";
            } else if (!canDecodeImage(src)) {
                app.status = "导入失败：无法解码该图片（文件损坏或扩展名与实际格式不符）";
            } else if (CopyFileW(ax::utf8ToWstring(src).c_str(), ax::utf8ToWstring(unique).c_str(), TRUE)) {
                auto p = unique.find_last_of("\\/");
                std::string newName = p == std::string::npos ? unique : unique.substr(p + 1);
                retireThumb(unique); // 清掉该路径可能残留的旧/失败缓存
                s_dirDirty = true;
                s_ackDel.clear();
                s_selImgs.clear();
                s_selOrder.clear();
                s_selImgs.insert(newName); // 导入成功后直接选中新卡片，便于继续操作
                s_selOrder.push_back(newName);
                app.status = (newName == name)
                    ? "已导入图片 " + newName
                    : "已导入图片 " + newName + "（原名已存在，已自动改名，未覆盖原素材）";
            } else {
                app.status = "导入失败：" + ax::winErrText(GetLastError());
            }
        }
    }
    ImGui::SameLine();
    if (!s_capturing) {
        // 截图导入——最小化主窗，屏幕上拖框选区域，截 PNG 存进图片目录
        if (ImGui::SmallButton("截图导入")) {
            if (captureStart()) s_capturing = true;
            else app.status = "无法启动截图（浮层未初始化）";
        }
        if (ImGui::IsItemHovered())
            ImGui::SetTooltip("最小化本窗口 → 屏幕上拖框选区域 → 截成 PNG 存进图片目录");
    } else {
        ImGui::TextColored(uiColWarn(), "在屏幕上拖框选区域…（右键取消）");
        PickResult pr = pickPoll(); // drawRight 只在自身拾取时轮询，此处互不干扰
        if (pr.done || pr.canceled) {
            s_capturing = false;
            // 审计修复：先在主窗仍最小化时抓屏，再恢复主窗（原来先 captureDone 再抓屏，可能截到 AutoX 自己）；
            // 用 RAII 保证抓屏失败/异常时也一定 captureDone（try/finally 语义）
            struct CaptureDoneGuard {
                ~CaptureDoneGuard() { captureDone(); }
            } guard;
            (void)guard;
            if (pr.done) {
                saveCapture(app, dir, pr);
                s_dirDirty = true; // 新增截图 → 刷新目录缓存
            }
        }
    }
    if (!s_selImgs.empty()) {
        ImGui::SameLine();
        ImGui::TextDisabled("已选 %d 张", (int)s_selImgs.size());
        ImGui::SameLine();
        if (ImGui::SmallButton("清空选择")) { s_selImgs.clear(); s_selOrder.clear(); }
    }
    // 操作说明不再常驻两行：工具栏「?」悬停查看；空目录时在正文里直接给出
    ImGui::SameLine();
    ImGui::TextDisabled("?");
    if (ImGui::IsItemHovered()) {
        ImGui::SetTooltip("点击=单选 · Ctrl+点击=多选\n"
                          "拖已选中=集拼(图A|图B|图C) · Ctrl+拖未选中=加入集拼\n"
                          "拖未选中=只拖本张 · 复制=复制文件名到剪贴板");
    }
    ImGui::Separator();

    // 审计修复：目录列表走缓存（目录 mtime / 操作后置脏才重新扫描）
    const std::vector<std::string>& names = cachedImageNames(dir);
    releaseStaleThumbs(dir, names); // 外部删除的旧缩略图缓存/失败缓存一并释放
    // 05：目录刷新后剔除已失效的选中项（外部删图/换目录后不会拖出旧名）
    for (auto it = s_selImgs.begin(); it != s_selImgs.end();) {
        if (std::find(names.begin(), names.end(), *it) == names.end()) it = s_selImgs.erase(it);
        else ++it;
    }
    s_selOrder.erase(std::remove_if(s_selOrder.begin(), s_selOrder.end(),
                                    [](const std::string& n) { return s_selImgs.count(n) == 0; }),
                     s_selOrder.end());
    // 运行解析路径缓存：原来每帧每张卡都查盘（最多 3 次 GetFileAttributesW），目录没变就复用
    if (s_resolveStamp != s_dirStamp) {
        s_resolveCache.clear();
        s_resolveStamp = s_dirStamp;
    }
    auto resolvedFor = [&](const std::string& n) -> const std::string& {
        auto it = s_resolveCache.find(n);
        if (it != s_resolveCache.end()) return it->second;
        return s_resolveCache[n] = imageResolvePath(n);
    };
    if (names.empty()) {
        ImGui::TextDisabled("目录里还没有图片：点「导入图片…」把 PNG/JPG/BMP 放进素材目录。");
        ImGui::TextDisabled("引擎查找顺序：配置表「图片存放位置」→ exe 目录 → exe目录\\image");
        ImGui::TextDisabled("点击=单选 · Ctrl+点击=多选 · 拖已选中=集拼");
        ImGui::End();
        return;
    }

    // ===== 网格卡片：每张图一张卡片（缩略图 + 名称 + 操作按钮）=====
    const float kThumbMax = 72.0f;  // 缩略图最大边长（等比缩放到这个框内）
    const float kFs = ImGui::GetFontSize();
    // 卡片宽度随字号缩放：三个 2 字按钮要放得下（18px→200、22px→242），否则按钮文字被裁
    const float kCardW = (std::max)(200.0f, kFs * 11.0f);
    const float kCardPad = 8.0f;    // 卡片内边距
    const float kNameH = ImGui::GetTextLineHeight();
    const float kBtnH = ImGui::GetFrameHeight();
    const float kGap = ImGui::GetStyle().ItemSpacing.x;
    const float kCardH = kCardPad + kThumbMax + 6.0f + kNameH + 4.0f + kBtnH + kCardPad;
    const float kAvailW = ImGui::GetContentRegionAvail().x;
    int cardCols = (int)((kAvailW + kGap) / (kCardW + kGap));
    if (cardCols < 1) cardCols = 1;

    // 底部预留状态行高度：网格 child 用 (0,0) 会占满剩余空间，把状态行挤出窗口
    const float kFooterH = ImGui::GetTextLineHeightWithSpacing() + 12.0f;
    ImGui::BeginChild("##imggrid", ImVec2(0, -kFooterH), false, ImGuiWindowFlags_HorizontalScrollbar);
    int cardIdx = 0;
    for (const std::string& name : names) {
        if (cardIdx % cardCols != 0) ImGui::SameLine();
        ++cardIdx;
        ImGui::PushID(name.c_str());
        std::string path = dir + "\\" + name;
        bool selected = s_selImgs.count(name) > 0;
        const float cardH = kCardH; // 高度恒定：改名用名称行内编辑（输入框压到名称行高），卡片不加高
        ImGui::PushStyleVar(ImGuiStyleVar_ChildRounding, 8.0f);
        const ImVec2 cardMin = ImGui::GetCursorScreenPos();
        ImGui::BeginChild("##card", ImVec2(kCardW, cardH), ImGuiChildFlags_Borders,
                          ImGuiWindowFlags_NoScrollbar); // 卡片内容由固定布局保证，不允许内层滚动条
        // 缩略图槽：固定 72 高、图片在槽内水平+垂直居中；名称/按钮随后用绝对 Y 定位，
        // 不随图片实际宽高比移动（横图/竖图信息行位置一致，名称不会压到图片上）
        const float slotY = kCardPad;
        if (loadThumb(path)) {
            ThumbTex& t = s_tex[path];
            const float base = (float)(std::max)(t.w, t.h);
            float tw = kThumbMax, th = kThumbMax;
            if (base > 0.0f) { tw = kThumbMax * (float)t.w / base; th = kThumbMax * (float)t.h / base; }
            if (tw < 1.0f) tw = 1.0f;
            if (th < 1.0f) th = 1.0f;
            ImGui::SetCursorPosY(slotY + (kThumbMax - th) * 0.5f);
            ImGui::SetCursorPosX(kCardPad + (kCardW - kCardPad * 2.0f - tw) * 0.5f);
            ImGui::Image((ImTextureID)(intptr_t)t.srv, ImVec2(tw, th));
            if (ImGui::IsItemHovered()) {
                ImGui::BeginTooltip();
                // 预览用缩略图纹理放大，但尺寸文字给原图（原图尺寸解码时已记录）
                ImGui::Image((ImTextureID)(intptr_t)t.srv, ImVec2((float)t.w * 2.0f, (float)t.h * 2.0f));
                ImGui::Text("%s\n原图 %dx%d（预览为缩略图）", name.c_str(),
                            t.origW > 0 ? t.origW : t.w, t.origH > 0 ? t.origH : t.h);
                ImGui::EndTooltip();
            }
        } else {
            // 区分「本帧加载额度用完（下一帧会加载）」和「确实读取/解码失败」（可点击重试）
            const float thumbX = kCardPad + (kCardW - kCardPad * 2.0f - kThumbMax) * 0.5f;
            ImGui::SetCursorPosX(thumbX);
            if (s_loadBudget <= 0) {
                ImGui::BeginDisabled();
                ImGui::Button("加载中…", ImVec2(kThumbMax, kThumbMax));
                ImGui::EndDisabled();
            } else {
                if (ImGui::Button("无法读取", ImVec2(kThumbMax, kThumbMax))) {
                    retireThumb(path); // 点击重试：清失败缓存，下一帧重新解码
                    s_loadBudget = 6;
                }
                if (ImGui::IsItemHovered()) ImGui::SetTooltip("读取或解码失败，点击重试");
            }
        }
        // 选择（资源管理器同款时序）：按下未选中 → 清空+选中；松开（仍在图上）→ Ctrl 加/取消、普通单选
        // 同时维护 s_selOrder：set 只保证唯一、不保序，拖拽/提示按点击顺序
        auto selAdd = [&](const std::string& n) {
            s_selImgs.insert(n);
            if (std::find(s_selOrder.begin(), s_selOrder.end(), n) == s_selOrder.end())
                s_selOrder.push_back(n);
        };
        auto selRemove = [&](const std::string& n) {
            s_selImgs.erase(n);
            s_selOrder.erase(std::remove(s_selOrder.begin(), s_selOrder.end(), n), s_selOrder.end());
        };
        auto selClear = [&]() { s_selImgs.clear(); s_selOrder.clear(); };
        if (ImGui::IsItemClicked(ImGuiMouseButton_Left) && !ImGui::GetIO().KeyCtrl && !selected) {
            selClear();
            selAdd(name);
        }
        if (ImGui::IsMouseReleased(ImGuiMouseButton_Left) && ImGui::IsItemHovered()) {
            if (ImGui::GetIO().KeyCtrl) {
                if (s_selImgs.count(name)) selRemove(name);
                else selAdd(name);
            } else {
                selClear();
                selAdd(name);
            }
        }
        selected = s_selImgs.count(name) > 0; // 按下/松开可能已改，重新取（卡片边框据此高亮）
        // 拖拽：
        //   按住已选中的 → 整个选中集按 | 集拼（按不按 Ctrl 都一样）
        //   Ctrl+按住未选中的 → 加入选中集并集拼拖出（不清空已有选中）
        //   直接按住未选中的 → 清空选中、只拖本张（与单独拖一张等效）
        //   PayloadAutoExpire：重命名后旧名行不再提交 → 携带旧名的载荷自动过期，杜绝"拖出旧名字"
        if (ImGui::BeginDragDropSource(ImGuiDragDropFlags_SourceAllowNullID
                                       | ImGuiDragDropFlags_PayloadAutoExpire)) {
            // 05：按点击顺序拼 payload（s_selOrder），不再按文件名排序；顺序即引擎的识别优先级
            if (ImGui::GetIO().KeyCtrl && !selected) selAdd(name);
            if (!selected && s_selImgs.empty()) selAdd(name);
            if (!selected && !ImGui::GetIO().KeyCtrl && s_selImgs.size() > 1) { selClear(); selAdd(name); }
            std::string payload;
            for (const auto& s : s_selOrder)
                if (s_selImgs.count(s)) payload += (payload.empty() ? "" : "|") + s;
            if (payload.empty()) { selClear(); selAdd(name); payload = name; }
            ImGui::SetDragDropPayload("IMAGE", payload.c_str(), payload.size() + 1);
            std::string pretty;
            int k = 0;
            for (const auto& s : s_selOrder)
                if (s_selImgs.count(s))
                    pretty += (k ? " → " : "") + std::to_string(++k) + "." + s;
            ImGui::Text("识别顺序：%s", pretty.c_str());
            ImGui::EndDragDropSource();
        }
        // 名称：固定写在缩略图槽下方（绝对 Y），不随图片宽高比移动；按字符宽度截断（UTF-8 安全）
        // 改名时（与「执行方案管理」一致）名称处直接变成输入框，Enter 提交
        const bool editing = (s_renaming == name);
        ImGui::SetCursorPosY(slotY + kThumbMax + 6.0f);
        ImGui::SetCursorPosX(kCardPad);
        const float nameW = kCardW - kCardPad * 2.0f;
        bool renameEnter = false;
        if (editing) {
            // 输入框高度压到名称行高、整体上移 2px：蓝色焦点框与下方按钮行保持间隙，不相交
            ImGui::PushStyleVar(ImGuiStyleVar_FramePadding, ImVec2(6.0f, 0.0f));
            ImGui::SetCursorPosY(slotY + kThumbMax + 6.0f - 2.0f);
            if (s_focusRename) { ImGui::SetKeyboardFocusHere(); s_focusRename = false; }
            ImGui::SetNextItemWidth(nameW);
            renameEnter = ImGui::InputText("##editname", s_renameBuf, sizeof(s_renameBuf),
                                           ImGuiInputTextFlags_EnterReturnsTrue);
            ImGui::PopStyleVar();
            if (ImGui::IsKeyPressed(ImGuiKey_Escape) && !renameEnter) {
                s_renaming.clear(); // Esc = 取消（不落盘）
            }
        } else {
            ImGui::TextUnformatted(truncateForWidth(name, nameW).c_str());
        }
        const bool nameHovered = !editing && ImGui::IsItemHovered();
        const std::string& resolved = resolvedFor(name);
        const bool conflict = !resolved.empty() && resolved != path;
        if (conflict) {
            ImGui::SameLine();
            ImGui::TextColored(uiColWarn(), "⚠");
        }
        if (nameHovered) {
            auto it = s_tex.find(path);
            std::string tip = name;
            if (it != s_tex.end() && it->second.origW > 0)
                tip += "\n原图 " + std::to_string(it->second.origW) + "x" + std::to_string(it->second.origH);
            if (conflict)
                tip += "\n⚠ 运行时会优先使用另一位置的同名文件：\n" + resolved;
            ImGui::SetTooltip("%s", tip.c_str());
        }
        // 提交本次改名（与旧弹窗逻辑一致：去空格/补扩展名/MoveFile/清缓存/联动步骤引用）
        auto applyRename = [&](const std::string& oldName) {
            std::string nn = s_renameBuf;
            while (!nn.empty() && (nn.front() == ' ' || nn.front() == '\t')) nn.erase(nn.begin());
            while (!nn.empty() && (nn.back() == ' ' || nn.back() == '\t')) nn.pop_back();
            if (nn.empty() || nn == oldName) { s_renaming.clear(); return; }
            auto dot = oldName.find_last_of('.');
            std::string ext = (dot == std::string::npos) ? "" : oldName.substr(dot);
            if (nn.find('.') == std::string::npos && !ext.empty()) nn += ext;
            const std::string oldPath = dir + "\\" + oldName;
            const std::string np = dir + "\\" + nn;
            if (MoveFileW(ax::utf8ToWstring(oldPath).c_str(), ax::utf8ToWstring(np).c_str())) {
                // 审计修复：重命名延迟释放（本帧绘制数据仍引用旧 SRV）；新路径也要清缓存
                retireThumb(oldPath);
                retireThumb(np);
                s_dirDirty = true;
                if (s_selImgs.erase(oldName)) {
                    s_selImgs.insert(nn);
                    for (auto& o : s_selOrder) if (o == oldName) o = nn; // 改名后保持选择顺序
                }
                const int refN = renameImageRefs(app, oldName, nn); // 联动步骤/宏块里的旧引用
                app.loadedSel = -2;      // 表单缓存失效：防止每帧 compile 把旧名写回选中行
                app.blockLoadedSel = -2;
                app.status = "已重命名 " + oldName + " → " + nn
                           + (refN ? "（步骤引用已同步 " + std::to_string(refN) + " 处）"
                                   : "（没有步骤引用这张图）");
                s_renaming.clear();
            } else {
                app.status = "重命名失败（同名文件已存在或文件被占用），输入已保留";
            }
        };
        // 按钮行：三等分固定宽度（不覆盖整行）；改名编辑时只把「改名/删除」原位换成「确定/取消」，
        // 「复制」始终保持原功能
        const float btnW = (kCardW - kCardPad * 2.0f - kGap * 2.0f) / 3.0f;
        ImGui::SetCursorPosY(slotY + kThumbMax + 6.0f + kNameH + 4.0f);
        ImGui::SetCursorPosX(kCardPad);
        if (ImGui::Button("复制", ImVec2(btnW, 0))) {
            ImGui::SetClipboardText(name.c_str());
            app.status = "已复制文件名 " + name + "（粘到图片识别参数）";
        }
        ImGui::SameLine();
        if (editing) {
            // 原「改名」位置 = 确定（Enter 已可提交，点这里也提交）
            if (ImGui::Button("确定", ImVec2(btnW, 0)) || renameEnter) applyRename(name);
        } else {
            if (ImGui::Button("改名", ImVec2(btnW, 0))) {
                s_renaming = name;
                std::memset(s_renameBuf, 0, sizeof(s_renameBuf));
                std::strncpy(s_renameBuf, name.c_str(), sizeof(s_renameBuf) - 1);
                s_focusRename = true; // 下一帧把焦点放到名称输入框
                s_ackDel.erase(path); // 进入改名时不保留删除确认态，避免两种行态叠加
            }
        }
        ImGui::SameLine();
        if (editing) {
            // 原「删除」位置 = 取消（Esc 也可取消）
            if (ImGui::Button("取消", ImVec2(btnW, 0))) s_renaming.clear();
        } else if (s_ackDel.count(path)) { // 确认态绑定完整路径：换目录/关闭窗口后自动失效
            if (ImGui::Button("确认", ImVec2(btnW, 0))) {
                s_ackDel.erase(path);
                if (recycleImageFile(path)) {
                    s_selImgs.erase(name);
                    s_selOrder.erase(std::remove(s_selOrder.begin(), s_selOrder.end(), name), s_selOrder.end());
                    // 审计修复：不立即 Release 本帧绘制数据仍在引用的 SRV，改为延迟到下一帧开头回收
                    retireThumb(path);
                    s_dirDirty = true;
                    app.status = "已把图片移入回收站 " + name;
                } else {
                    // 删除失败（占用/只读/权限）：保留文件与缓存，明确提示，避免误以为已删除
                    app.status = "删除失败：" + name + "（文件可能被占用或无权限）";
                }
            }
        } else if (ImGui::Button("删除", ImVec2(btnW, 0))) {
            const int refN = countImageRefs(app, name);
            s_ackDel.insert(path);
            app.status = refN
                ? ("「" + name + "」被 " + std::to_string(refN) + " 个步骤引用，再点「确认」移入回收站")
                : ("「" + name + "」没有步骤引用，再点「确认」移入回收站");
        }
        ImGui::EndChild();        // ##card
        // 选中描边单独画在卡片矩形上：不再用 PushStyleColor(ImGuiCol_Border) 包整个卡片，
        // 避免「进入时按旧选中态压栈、退出按点击后新选中态出栈」造成颜色栈失衡（断言构建会报错）
        if (selected) {
            ImGui::GetWindowDrawList()->AddRect(cardMin,
                ImVec2(cardMin.x + kCardW, cardMin.y + cardH),
                ImGui::GetColorU32(uiColWarn()), 8.0f, 0, 2.0f);
        }
        ImGui::PopStyleVar();
        ImGui::PopID();
    }
    ImGui::EndChild();
    // 12：图片库内状态行——导入/改名/删除/截图的结果在这里也能看到，不用回头看主界面状态栏
    ImGui::Separator();
    {
        const std::string m = app.status.empty() ? std::string("就绪") : app.status;
        ImGui::TextDisabled("%s", truncateForWidth(m, ImGui::GetContentRegionAvail().x).c_str());
        if (ImGui::IsItemHovered()) ImGui::SetTooltip("%s", m.c_str());
    }
    ImGui::End();
}

} // namespace axui
