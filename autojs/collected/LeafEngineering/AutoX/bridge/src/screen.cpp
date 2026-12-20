// ============================================================
// screen.cpp - 截图（GDI+ 编码 JPG）与窗口枚举（Win32）
//   坐标全部使用物理像素（进程已声明 Per-Monitor DPI Aware V2）。
// ============================================================
#include "screen.h"

#include <Windows.h>   // GDI+ 头依赖 wingdi.h 的 META_* 常量，必须先包含
#include <objidl.h>    // IStream（GdiplusBitmap.h 用到）
#include <gdiplus.h>
#include <algorithm>
#include <cmath>

#include "util.h"

#pragma comment(lib, "gdiplus.lib")

namespace ab {

namespace {

bool g_gdiplusReady = false;

bool ensureGdiplus() {
    if (g_gdiplusReady) return true;
    Gdiplus::GdiplusStartupInput input;
    ULONG_PTR token = 0;
    if (Gdiplus::GdiplusStartup(&token, &input, nullptr) != Gdiplus::Ok) return false;
    g_gdiplusReady = true;
    return true;
}

int getEncoderClsid(const wchar_t* mime, CLSID* clsid) {
    UINT num = 0, size = 0;
    Gdiplus::GetImageEncodersSize(&num, &size);
    if (size == 0) return -1;
    std::vector<unsigned char> buf(size);
    auto* codecs = (Gdiplus::ImageCodecInfo*)buf.data();
    Gdiplus::GetImageEncoders(num, size, codecs);
    for (UINT i = 0; i < num; ++i) {
        if (wcscmp(codecs[i].MimeType, mime) == 0) {
            *clsid = codecs[i].Clsid;
            return (int)i;
        }
    }
    return -1;
}

} // namespace

std::vector<unsigned char> captureJpg(const Rect& region, int maxSide, int jpgQuality, std::string& err) {
    err.clear();
    if (!ensureGdiplus()) {
        err = "GDI+ 初始化失败";
        return {};
    }
    int x = region.x, y = region.y, w = region.w, h = region.h;
    if (w <= 0 || h <= 0) {
        x = GetSystemMetrics(SM_XVIRTUALSCREEN);
        y = GetSystemMetrics(SM_YVIRTUALSCREEN);
        w = GetSystemMetrics(SM_CXVIRTUALSCREEN);
        h = GetSystemMetrics(SM_CYVIRTUALSCREEN);
    }
    if (w <= 0 || h <= 0 || w > 20000 || h > 20000) {
        err = "截图区域无效";
        return {};
    }

    HDC screen = GetDC(nullptr);
    if (!screen) {
        err = "GetDC 失败";
        return {};
    }
    HDC mem = CreateCompatibleDC(screen);
    BITMAPINFO bi{};
    bi.bmiHeader.biSize = sizeof(BITMAPINFOHEADER);
    bi.bmiHeader.biWidth = w;
    bi.bmiHeader.biHeight = -h; // 自上而下
    bi.bmiHeader.biPlanes = 1;
    bi.bmiHeader.biBitCount = 32;
    bi.bmiHeader.biCompression = BI_RGB;
    void* bits = nullptr;
    HBITMAP bmp = CreateDIBSection(screen, &bi, DIB_RGB_COLORS, &bits, nullptr, 0);
    if (!bmp || !bits) {
        DeleteDC(mem);
        ReleaseDC(nullptr, screen);
        err = "创建位图失败";
        return {};
    }
    HGDIOBJ old = SelectObject(mem, bmp);
    const BOOL ok = BitBlt(mem, 0, 0, w, h, screen, x, y, SRCCOPY);
    Gdiplus::Bitmap* bitmap = new Gdiplus::Bitmap(bmp, nullptr);

    int outW = w, outH = h;
    if (maxSide > 0 && std::max(w, h) > maxSide) {
        const double scale = (double)maxSide / (double)std::max(w, h);
        outW = std::max(1, (int)std::lround(w * scale));
        outH = std::max(1, (int)std::lround(h * scale));
    }

    std::vector<unsigned char> result;
    if (ok) {
        IStream* stream = nullptr;
        if (SUCCEEDED(CreateStreamOnHGlobal(nullptr, TRUE, &stream)) && stream) {
            Gdiplus::Bitmap* target = bitmap;
            if (outW != w || outH != h) {
                auto* scaled = new Gdiplus::Bitmap(outW, outH, PixelFormat32bppARGB);
                Gdiplus::Graphics g(scaled);
                g.SetInterpolationMode(Gdiplus::InterpolationModeHighQualityBilinear);
                g.DrawImage(bitmap, 0, 0, outW, outH);
                target = scaled;
            }
            CLSID clsid{};
            if (getEncoderClsid(L"image/jpeg", &clsid) >= 0) {
                Gdiplus::EncoderParameters params;
                ULONG quality = (ULONG)std::clamp(jpgQuality, 10, 100);
                params.Count = 1;
                params.Parameter[0].Guid = Gdiplus::EncoderQuality;
                params.Parameter[0].Type = Gdiplus::EncoderParameterValueTypeLong;
                params.Parameter[0].NumberOfValues = 1;
                params.Parameter[0].Value = &quality;
                if (target->Save(stream, &clsid, &params) == Gdiplus::Ok) {
                    STATSTG stat{};
                    stream->Stat(&stat, STATFLAG_NONAME);
                    const ULONGLONG size = stat.cbSize.QuadPart;
                    LARGE_INTEGER zero{};
                    stream->Seek(zero, STREAM_SEEK_SET, nullptr);
                    result.resize((size_t)size);
                    ULONG read = 0;
                    if (size == 0 ||
                        FAILED(stream->Read(result.data(), (ULONG)size, &read)) ||
                        read != size) {
                        result.clear();
                        err = "读取截图数据失败";
                    }
                } else {
                    err = "JPG 编码失败";
                }
            } else {
                err = "找不到 JPG 编码器";
            }
            if (target != bitmap) delete target;
            stream->Release();
        } else {
            err = "创建内存流失败";
        }
    } else {
        err = "BitBlt 截图失败";
    }
    delete bitmap;
    SelectObject(mem, old);
    DeleteObject(bmp);
    DeleteDC(mem);
    ReleaseDC(nullptr, screen);
    return result;
}

std::vector<WindowInfo> listWindows() {
    std::vector<WindowInfo> out;
    const HWND fg = GetForegroundWindow();
    EnumWindows(
        [](HWND hwnd, LPARAM lp) -> BOOL {
            auto* list = reinterpret_cast<std::vector<WindowInfo>*>(lp);
            if (!IsWindowVisible(hwnd)) return TRUE;
            wchar_t title[512]{};
            GetWindowTextW(hwnd, title, 511);
            if (!title[0]) return TRUE;
            RECT r{};
            GetWindowRect(hwnd, &r);
            WindowInfo wi;
            wi.hwnd = (unsigned long long)(uintptr_t)hwnd;
            wi.title = narrow(title);
            wchar_t cls[256]{};
            GetClassNameW(hwnd, cls, 255);
            wi.cls = narrow(cls);
            DWORD pid = 0;
            GetWindowThreadProcessId(hwnd, &pid);
            wi.pid = pid;
            wi.proc = processNameOf(pid);
            wi.rect = { r.left, r.top, r.right - r.left, r.bottom - r.top };
            wi.active = (hwnd == GetForegroundWindow());
            list->push_back(std::move(wi));
            return TRUE;
        },
        (LPARAM)&out);
    return out;
}

bool activeWindow(WindowInfo& out) {
    const HWND hwnd = GetForegroundWindow();
    if (!hwnd) return false;
    wchar_t title[512]{};
    GetWindowTextW(hwnd, title, 511);
    wchar_t cls[256]{};
    GetClassNameW(hwnd, cls, 255);
    RECT r{};
    GetWindowRect(hwnd, &r);
    DWORD pid = 0;
    GetWindowThreadProcessId(hwnd, &pid);
    out.hwnd = (unsigned long long)(uintptr_t)hwnd;
    out.title = narrow(title);
    out.cls = narrow(cls);
    out.pid = pid;
    out.proc = processNameOf(pid);
    out.rect = { r.left, r.top, r.right - r.left, r.bottom - r.top };
    out.active = true;
    return true;
}

bool windowRectOf(unsigned long long hwnd, Rect& out) {
    RECT r{};
    if (!GetWindowRect((HWND)(uintptr_t)hwnd, &r)) return false;
    out = { r.left, r.top, r.right - r.left, r.bottom - r.top };
    return out.w > 0 && out.h > 0;
}

} // namespace ab
