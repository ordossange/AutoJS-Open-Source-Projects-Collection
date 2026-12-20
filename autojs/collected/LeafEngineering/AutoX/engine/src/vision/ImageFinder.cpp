#include "vision/ImageFinder.h"
#include "input/Mouse.h"
#include "core/Config.h"
#include "core/Logger.h"
#include <Windows.h>
#include <opencv2/opencv.hpp>
#include <chrono>
#include <thread>
#include <algorithm>

namespace ax {

// ---------------- 屏幕截图 ----------------

// 审计修复：校验/规范化截图区域（w/h<=0 表示全屏；越界/负值回退全屏，避免未定义 BitBlt）
ScreenRect ImageFinder::resolveCaptureRect(const ScreenRect& region) {
    ScreenRect full{ GetSystemMetrics(SM_XVIRTUALSCREEN), GetSystemMetrics(SM_YVIRTUALSCREEN),
                     GetSystemMetrics(SM_CXVIRTUALSCREEN), GetSystemMetrics(SM_CYVIRTUALSCREEN) };
    if (full.w <= 0 || full.h <= 0) // 无交互桌面等极端情况：回退主屏
        full = ScreenRect{ 0, 0, GetSystemMetrics(SM_CXSCREEN), GetSystemMetrics(SM_CYSCREEN) };
    if (region.w <= 0 || region.h <= 0) return full; // 全屏

    // 接口不返回裁剪后的 origin：区域部分越界时回退全屏，避免识别坐标与调用方 offset 错位
    long long right  = (long long)region.x + region.w;
    long long bottom = (long long)region.y + region.h;
    if (region.x >= full.x && region.y >= full.y
        && right  <= (long long)full.x + full.w
        && bottom <= (long long)full.y + full.h)
        return region;

    static bool s_warned = false;
    if (!s_warned) {
        g_log.warn("截图: 截图区域 X" + std::to_string(region.x) + "Y" + std::to_string(region.y)
                   + "W" + std::to_string(region.w) + "H" + std::to_string(region.h)
                   + " 超出虚拟桌面，已回退全屏");
        s_warned = true;
    }
    return full;
}

bool ImageFinder::captureScreen(const ScreenRect& region, cv::Mat& outBgr) {
    // 审计修复：先规范化区域；原实现把 region 直接透传 BitBlt（负值/越界未定义）
    ScreenRect r = resolveCaptureRect(region);
    if (r.w <= 0 || r.h <= 0) {
        g_log.error("截图: 截图区域无效 W" + std::to_string(r.w) + "H" + std::to_string(r.h));
        return false;
    }

    HDC hScreen = GetDC(nullptr);
    if (!hScreen) {
        g_log.error("截图: GetDC 失败（" + winErrText(GetLastError()) + "）");
        return false;
    }
    HDC hMem = CreateCompatibleDC(hScreen);
    HBITMAP hBmp = hMem ? CreateCompatibleBitmap(hScreen, r.w, r.h) : nullptr;
    HGDIOBJ old = nullptr;
    bool ok = false;

    // 审计修复：逐句柄判空，任一步失败都走统一清理并返回 false（原实现无条件 return true）
    if (!hMem) {
        g_log.error("截图: CreateCompatibleDC 失败（" + winErrText(GetLastError()) + "）");
    } else if (!hBmp) {
        g_log.error("截图: CreateCompatibleBitmap 失败 W" + std::to_string(r.w)
                    + "H" + std::to_string(r.h) + "（" + winErrText(GetLastError()) + "）");
    } else if ((old = SelectObject(hMem, hBmp)) == nullptr || old == HGDI_ERROR) {
        old = nullptr;
        g_log.error("截图: SelectObject 失败（" + winErrText(GetLastError()) + "）");
    } else if (!BitBlt(hMem, 0, 0, r.w, r.h, hScreen, r.x, r.y, SRCCOPY)) {
        g_log.error("截图: BitBlt 失败（" + winErrText(GetLastError()) + "）");
    } else {
        try {
            BITMAPINFOHEADER bi{};
            bi.biSize = sizeof(BITMAPINFOHEADER);
            bi.biWidth = r.w;
            bi.biHeight = -r.h; // 负值 = 自上而下
            bi.biPlanes = 1;
            bi.biBitCount = 32;
            bi.biCompression = BI_RGB;

            cv::Mat mat(r.h, r.w, CV_8UC4);
            int lines = GetDIBits(hScreen, hBmp, 0, (UINT)r.h, mat.data,
                                  (BITMAPINFO*)&bi, DIB_RGB_COLORS);
            if (lines != r.h) {
                // 审计修复：GetDIBits 返回值必须检查，失败时不再把未初始化内存当截图
                g_log.error("截图: GetDIBits 失败（返回 " + std::to_string(lines) + " 行，期望 "
                            + std::to_string(r.h) + " 行，" + winErrText(GetLastError()) + "）");
            } else {
                cv::cvtColor(mat, outBgr, cv::COLOR_BGRA2BGR);
                ok = true;
            }
        } catch (...) {
            g_log.error("截图: 图像分配/转换异常");
        }
    }

    // 统一清理：异常路径也不会漏 GDI 对象
    if (old) SelectObject(hMem, old);
    if (hBmp) DeleteObject(hBmp);
    if (hMem) DeleteDC(hMem);
    ReleaseDC(nullptr, hScreen);
    return ok;
}

// ---------------- 素材路径解析 ----------------

std::string ImageFinder::resolveImagePath(const std::string& imageName) {
    std::wstring name = utf8ToWstring(imageName);
    std::wstring dir  = utf8ToWstring(exeDir());

    // 1) 配置表指定的图片目录（图片存放位置）
    if (!g_cfg.image_dir.empty()) {
        std::wstring p0 = utf8ToWstring(g_cfg.image_dir);
        if (!p0.empty() && p0.back() != L'\\') p0 += L'\\';
        p0 += name;
        if (GetFileAttributesW(p0.c_str()) != INVALID_FILE_ATTRIBUTES)
            return wstringToUtf8(p0);
    }
    // 2) exe 目录
    std::wstring p1 = dir + L"\\" + name;
    if (GetFileAttributesW(p1.c_str()) != INVALID_FILE_ATTRIBUTES)
        return wstringToUtf8(p1);
    // 3) exe目录/image
    std::wstring p2 = dir + L"\\image\\" + name;
    if (GetFileAttributesW(p2.c_str()) != INVALID_FILE_ATTRIBUTES)
        return wstringToUtf8(p2);
    return {};
}

// ---------------- 模板匹配 ----------------

// 注意：不能叫 Match —— TextFinder.cpp 的 ax::Match 布局不同，同名会触发 ODR 违规
struct ImgMatch {
    Point  center;
    double score;
    int    hitIndex = 0; // 命中的是第几个目标（0 起，多目标 | 查询用）
};

// 按查询方向挑选排序：上=先y小，下=先y大，左=先x小，右=先x大
static void sortMatches(std::vector<ImgMatch>& ms, ScanDirection dir) {
    std::sort(ms.begin(), ms.end(), [dir](const ImgMatch& a, const ImgMatch& b) {
        switch (dir) {
        case ScanDirection::Down:  return a.center.y > b.center.y;
        case ScanDirection::Left:  return a.center.x < b.center.x;
        case ScanDirection::Right: return a.center.x > b.center.x;
        default:                   return a.center.y < b.center.y; // Up
        }
    });
}

ImageFeed ImageFinder::find(const std::string& imageName, const Options& opt) {
    ImageFeed feed;

    double threshold = opt.threshold >= 0.0 ? opt.threshold : g_cfg.image_defaultconfidence;
    double timeout   = opt.timeout   >= 0.0 ? opt.timeout   : g_cfg.image_timeout;
    double poll      = opt.pollInterval >= 0.0 ? opt.pollInterval : g_cfg.image_pollinginterval;
    bool   optimize  = g_cfg.image_optimization; // 识图性能优化：命中一个即结束识别

    // 审计修复：逐行参数来自表格，0/负值会导致忙循环打满 CPU；统一 clamp 并 warn
    if (timeout < 0.1) {
        g_log.warn("图片识别: 查找超时 " + std::to_string(timeout) + " 秒过小，按 0.1 秒处理");
        timeout = 0.1;
    }
    if (poll < 0.05) {
        g_log.warn("图片识别: 轮询间隔 " + std::to_string(poll) + " 秒过小，按 0.05 秒处理");
        poll = 0.05;
    }

    // 多目标：参数第 1 段可用 | 分隔多个图片名（如 目标A|目标B|目标C），任一命中即成功
    // 审计修复：拆分后去掉首尾空白（与文本识别的 splitQueries 一致）
    std::vector<std::string> names;
    {
        std::string cur;
        auto flush = [&]() {
            size_t a = cur.find_first_not_of(" \t");
            if (a != std::string::npos) {
                size_t b = cur.find_last_not_of(" \t");
                names.push_back(cur.substr(a, b - a + 1));
            }
            cur.clear();
        };
        for (char c : imageName) {
            if (c == '|') flush();
            else cur += c;
        }
        flush();
    }
    if (names.empty()) {
        g_log.error("图片识别: 缺少必须参数 图片名，跳过执行");
        g_cfg.image_feedback = feed;
        return feed;
    }

    // 预加载所有模板（命中哪个目标就记哪个序号）
    struct Tpl { std::string name; int index; cv::Mat mat; };
    std::vector<Tpl> tpls;
    for (size_t i = 0; i < names.size(); ++i) {
        std::string path = resolveImagePath(names[i]);
        if (path.empty()) {
            g_log.error("图片识别: 找不到素材 \"" + names[i] + "\""
                + "（已查找: " + (g_cfg.image_dir.empty() ? "无自定义目录" : g_cfg.image_dir)
                + " / exe目录 / exe目录\\image）");
            continue;
        }
        // imread 在 Windows 下不支持非 ASCII 路径，改为读取字节 + imdecode
        cv::Mat tpl;
        FILE* fp = _wfopen(utf8ToWstring(path).c_str(), L"rb");
        if (fp) {
            std::vector<uchar> buf;
            uchar tmp[8192]; size_t n;
            while ((n = fread(tmp, 1, sizeof(tmp), fp)) > 0)
                buf.insert(buf.end(), tmp, tmp + n);
            fclose(fp);
            tpl = cv::imdecode(buf, cv::IMREAD_COLOR);
        }
        if (tpl.empty()) {
            g_log.error("图片识别: 素材读取失败 \"" + path + "\"");
            continue;
        }
        tpls.push_back({ names[i], (int)i, tpl });
    }
    if (tpls.empty()) {
        g_log.error("图片识别: 没有可用的素材，跳过执行");
        g_cfg.image_feedback = feed;
        return feed;
    }

    auto deadline = std::chrono::steady_clock::now() + std::chrono::duration<double>(timeout);
    // 审计修复：截图区域可能回退全屏，偏移量取实际截图区域，避免识别坐标错位
    ScreenRect capRect = resolveCaptureRect(opt.region);
    int offsetX = capRect.x, offsetY = capRect.y;

    while (true) {
        // 轮询期间响应停止热键（ESC 等）：立即中断识别，不点击、不再等待
        if (g_cfg.stop || (GetAsyncKeyState(g_cfg.stop_hotkey) & 1)) {
            g_cfg.stop = true;
            g_log.warn("图片识别: 检测到停止热键，中断查找 \"" + imageName + "\"");
            break;
        }
        cv::Mat screen;
        if (!captureScreen(opt.region, screen)) {
            g_log.error("图片识别: 屏幕截图失败");
            break;
        }

        // 多目标按声明顺序匹配：第一个命中的目标即胜出，不再查询其余目标
        // （规范：匹配了一个就不再查询其他的，避免多个目标同时适配导致乱点）
        std::vector<ImgMatch> matches;
        for (const auto& tp : tpls) {
            if (tp.mat.cols > screen.cols || tp.mat.rows > screen.rows) continue;
            cv::Mat result;
            cv::matchTemplate(screen, tp.mat, result, cv::TM_CCOEFF_NORMED);
            // 审计修复：去掉多余的全尺寸 clone；optimize/NMS 都直接使用 result（之后不再需要原值）
            if (optimize) {
                // 性能优化：只取最高分一次，≥阈值即命中（不做多实例非极大抑制、
                // 不做方向排序、忽略「第N个」），命中一个直接结束识别
                double maxVal; cv::Point maxLoc;
                cv::minMaxLoc(result, nullptr, &maxVal, nullptr, &maxLoc);
                if (maxVal >= threshold)
                    matches.push_back({ { maxLoc.x + tp.mat.cols / 2 + offsetX,
                                          maxLoc.y + tp.mat.rows / 2 + offsetY },
                                        maxVal, tp.index });
                if (!matches.empty()) break;
                continue;
            }
            int guard = 0;
            while (++guard <= 128) { // 非极大抑制：逐个取出最高分（guard 防掩码失效死循环）
                double maxVal; cv::Point maxLoc;
                cv::minMaxLoc(result, nullptr, &maxVal, nullptr, &maxLoc);
                if (maxVal < threshold) break;
                matches.push_back({ { maxLoc.x + tp.mat.cols / 2 + offsetX,
                                      maxLoc.y + tp.mat.rows / 2 + offsetY },
                                    maxVal, tp.index });
                cv::Rect mask(maxLoc.x - tp.mat.cols / 2, maxLoc.y - tp.mat.rows / 2, tp.mat.cols, tp.mat.rows);
                mask &= cv::Rect(0, 0, result.cols, result.rows);
                if (mask.width > 0 && mask.height > 0)
                    result(mask).setTo(-1.0);
                else
                    break; // 掩码失效：跳出，防死循环
            }
            if (!matches.empty()) break; // 第一个命中的目标胜出，不再匹配后面的目标
        }

        if (!matches.empty()) {
            sortMatches(matches, opt.direction);
            int idx = 0; // 性能优化模式只有 1 个匹配；普通模式按第 N 个
            if (!optimize) {
                idx = opt.pickIndex - 1;
                if (idx >= (int)matches.size()) idx = (int)matches.size() - 1;
                if (idx < 0) idx = 0;
            } else if (opt.pickIndex != 1) {
                static bool s_optWarned = false;
                if (!s_optWarned) {
                    g_log.warn("图片识别: 已开启「识图性能优化」，命中一个即结束，「第N个」参数被忽略");
                    s_optWarned = true;
                }
            }

            feed.found = true;
            feed.pos   = matches[idx].center;
            feed.count = (int)matches.size();
            feed.hit_index = matches[idx].hitIndex;

            g_log.info("图片识别: 找到 \"" + names[matches[idx].hitIndex] + "\"（第 "
                       + std::to_string(matches[idx].hitIndex + 1) + "/" + std::to_string(names.size())
                       + " 个目标）共 " + std::to_string(feed.count) + " 处，取第 "
                       + std::to_string(idx + 1) + " 个 @ X"
                       + std::to_string(feed.pos.x) + "Y" + std::to_string(feed.pos.y)
                       + " 匹配度 " + std::to_string(matches[idx].score));

            // 找到后按执行方案行动（点击前再查一次停止标志）
            if (g_cfg.stop || (GetAsyncKeyState(g_cfg.stop_hotkey) & 1)) {
                g_cfg.stop = true;
                g_log.warn("图片识别: 检测到停止热键，已找到但跳过执行方案");
                break;
            }
            switch (opt.action) {
                case RecogAction::LeftClick:  Mouse::click(MouseButton::Left,  &feed.pos); break;
                case RecogAction::RightClick: Mouse::click(MouseButton::Right, &feed.pos); break;
                case RecogAction::LeftDouble: Mouse::doubleClick(MouseButton::Left, &feed.pos); break;
                case RecogAction::LeftDown:   Mouse::moveTo(feed.pos); Mouse::down(MouseButton::Left);  break;
                case RecogAction::RightDown:  Mouse::moveTo(feed.pos); Mouse::down(MouseButton::Right); break;
                case RecogAction::MoveOnly:   Mouse::moveTo(feed.pos); break;
                case RecogAction::Nothing:    break;
                }
                break;
            }

        // 未找到：检查超时，否则按轮询间隔重试（睡眠拆成小片，随时响应停止热键/超时）
        if (std::chrono::steady_clock::now() >= deadline) {
            g_log.warn("图片识别: 超时 " + std::to_string(timeout)
                       + " 秒未找到 \"" + imageName + "\"");
            break;
        }
        double rest = poll;
        while (rest > 0.0 && !g_cfg.stop && std::chrono::steady_clock::now() < deadline) {
            double step = (std::min)(rest, 0.05);
            std::this_thread::sleep_for(std::chrono::duration<double>(step));
            rest -= step;
            if (GetAsyncKeyState(g_cfg.stop_hotkey) & 1) { g_cfg.stop = true; break; }
        }
    }

    g_cfg.image_feedback = feed; // 全局唯一变量，每次使用都会被覆盖
    return feed;
}

} // namespace ax
