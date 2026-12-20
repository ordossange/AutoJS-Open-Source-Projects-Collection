#include "script/XlsxToCsv.h"
#include "script/FileOps.h" // 审计修复：临时目录清理复用 removeDirTree（不再起 cmd 进程）
#include "core/Logger.h"
#include <Windows.h>
#include <atomic>
#include <cstdio>
#include <fstream>
#include <mutex>
#include <sstream>
#include <utility>
#include <vector>

namespace ax {

// ---------------- 小工具 ----------------

// 审计修复：读失败与空文件区分开（返回 false = 打开/读取失败）
static bool readFileUtf8(const std::wstring& path, std::string& out) {
    out.clear();
    std::ifstream f(path, std::ios::binary);
    if (!f.is_open()) return false;
    std::ostringstream ss;
    ss << f.rdbuf();
    if (f.bad()) return false;
    out = ss.str();
    // 去掉 UTF-8 BOM
    if (out.size() >= 3 && (unsigned char)out[0] == 0xEF &&
        (unsigned char)out[1] == 0xBB && (unsigned char)out[2] == 0xBF)
        out.erase(0, 3);
    return true;
}

// 审计修复：写文件检查 fwrite/fflush/fclose，失败必须上抛（否则半截文件被当成成功）
static bool writeFileUtf8(const std::wstring& path, const std::string& data) {
    FILE* fp = _wfopen(path.c_str(), L"wb");
    if (!fp) return false;
    bool ok = fwrite(data.data(), 1, data.size(), fp) == data.size();
    ok = (fflush(fp) == 0) && ok;
    ok = (fclose(fp) == 0) && ok;
    return ok;
}

// XML 实体解码（含数值实体）
static std::string xmlDecode(const std::string& in) {
    std::string out;
    out.reserve(in.size());
    for (size_t i = 0; i < in.size();) {
        if (in[i] != '&') { out += in[i++]; continue; }
        auto semi = in.find(';', i);
        if (semi == std::string::npos) { out += in[i++]; continue; }
        std::string ent = in.substr(i + 1, semi - i - 1);
        if (ent == "amp")       out += '&';
        else if (ent == "lt")   out += '<';
        else if (ent == "gt")   out += '>';
        else if (ent == "quot") out += '"';
        else if (ent == "apos") out += '\'';
        else if (!ent.empty() && ent[0] == '#') {
            unsigned long cp = 0;
            try {
                cp = (ent.size() > 1 && (ent[1] == 'x' || ent[1] == 'X'))
                     ? std::stoul(ent.substr(2), nullptr, 16)
                     : std::stoul(ent.substr(1), nullptr, 10);
            } catch (...) { cp = 0; }
            // 码点转 UTF-8
            if (cp < 0x80) out += (char)cp;
            else if (cp < 0x800) {
                out += (char)(0xC0 | (cp >> 6));
                out += (char)(0x80 | (cp & 0x3F));
            } else if (cp < 0x10000) {
                out += (char)(0xE0 | (cp >> 12));
                out += (char)(0x80 | ((cp >> 6) & 0x3F));
                out += (char)(0x80 | (cp & 0x3F));
            } else {
                out += (char)(0xF0 | (cp >> 18));
                out += (char)(0x80 | ((cp >> 12) & 0x3F));
                out += (char)(0x80 | ((cp >> 6) & 0x3F));
                out += (char)(0x80 | (cp & 0x3F));
            }
        }
        else { out += '&'; out += ent; out += ';'; }
        i = semi + 1;
    }
    return out;
}

// 取标签属性值：在 tag 片段中找 name="value"
static std::string attrOf(const std::string& tag, const std::string& name) {
    std::string key = name + "=\"";
    auto p = tag.find(key);
    if (p == std::string::npos) return {};
    p += key.size();
    auto e = tag.find('"', p);
    if (e == std::string::npos) return {};
    return tag.substr(p, e - p);
}

// 取 start 之后第一个 <tagName ...> 的整段开标签文本；找不到返回空串
static std::string findTag(const std::string& xml, const std::string& tagName, size_t from = 0) {
    std::string open = "<" + tagName;
    auto p = xml.find(open, from);
    while (p != std::string::npos) {
        // 审计修复：先做边界检查，避免损坏 XML 上越界读取
        if (p + open.size() >= xml.size()) return {};
        // 确保不是 <tagNameXXX
        char next = xml[p + open.size()];
        if (next == ' ' || next == '>' || next == '/' || next == '\t' || next == '\r' || next == '\n') {
            auto e = xml.find('>', p);
            if (e == std::string::npos) return {};
            return xml.substr(p, e - p + 1);
        }
        p = xml.find(open, p + open.size());
    }
    return {};
}

// 提取一对标签之间的内容；失败时 *nextPos 置 npos
static std::string innerOf(const std::string& xml, const std::string& tagName, size_t from, size_t* nextPos = nullptr) {
    auto fail = [&]() -> std::string {
        if (nextPos) *nextPos = std::string::npos;
        return {};
    };
    std::string open = "<" + tagName;
    auto p = xml.find(open, from);
    if (p == std::string::npos) return fail();
    auto e = xml.find('>', p);
    if (e == std::string::npos) return fail();
    std::string close = "</" + tagName + ">";
    auto c = xml.find(close, e);
    if (c == std::string::npos) return fail();
    if (nextPos) *nextPos = c + close.size();
    return xml.substr(e + 1, c - e - 1);
}

// 列字母 -> 0 基列号（A->0, B->1, ..., XFD->16383）
// 审计修复：限制字母数/结果范围，损坏 xlsx 的越界列引用返回 -1（调用方报错）
static int colLetterToIndex(const std::string& letters) {
    if (letters.empty() || letters.size() > 3) return -1;
    int n = 0;
    for (char c : letters) {
        if (c >= 'A' && c <= 'Z') n = n * 26 + (c - 'A' + 1);
        else if (c >= 'a' && c <= 'z') n = n * 26 + (c - 'a' + 1);
        else return -1;
    }
    if (n < 1 || n > 16384) return -1; // Excel 列上限 XFD
    return n - 1;
}

// CSV 字段转义
static std::string csvEscape(const std::string& field) {
    bool need = field.find_first_of(",\"\r\n") != std::string::npos;
    if (!need) return field;
    std::string out = "\"";
    for (char c : field) {
        if (c == '"') out += "\"\"";
        else out += c;
    }
    out += "\"";
    return out;
}

// 直接 CreateProcess 执行并等待结束，返回进程退出码；启动失败返回负值（-错误码）。
// 不用 _wsystem/cmd /c：cmd 会对以引号开头的命令行剥掉首尾引号，导致 exe 名带引号
// 解析失败（"The filename ... syntax is incorrect"），这里彻底绕开这个坑。
// 审计修复：等待改为带超时，超时 TerminateProcess 并清理，避免 tar 被 AV/坏包永久卡死
static const int kRunTimeoutCode = -100000;

static int runAndWait(const std::wstring& app, const std::wstring& args, DWORD timeoutMs = 120000) {
    STARTUPINFOW si{};
    si.cb = sizeof(si);
    PROCESS_INFORMATION pi{};
    std::wstring cmdline = L"\"" + app + L"\" " + args; // CreateProcess 需要可写缓冲区
    if (!CreateProcessW(app.c_str(), cmdline.data(), nullptr, nullptr, FALSE,
                        CREATE_NO_WINDOW, nullptr, nullptr, &si, &pi)) {
        return -(int)GetLastError();
    }
    DWORD w = WaitForSingleObject(pi.hProcess, timeoutMs);
    if (w == WAIT_TIMEOUT) {
        TerminateProcess(pi.hProcess, 1);
        WaitForSingleObject(pi.hProcess, 5000);
        CloseHandle(pi.hThread);
        CloseHandle(pi.hProcess);
        return kRunTimeoutCode;
    }
    DWORD code = 0;
    bool got = GetExitCodeProcess(pi.hProcess, &code) != 0;
    CloseHandle(pi.hThread);
    CloseHandle(pi.hProcess);
    if (w != WAIT_OBJECT_0 || !got) return -1;
    return (int)code;
}

// 审计修复：跨进程命名互斥（进程内 mutex 对多实例无效）；等不到就报错，不无限阻塞
namespace {
struct CrossProcLock {
    HANDLE h = nullptr;
    bool acquire(DWORD timeoutMs) {
        HANDLE m = CreateMutexW(nullptr, FALSE, L"Local\\AutoX_XlsxIo");
        if (!m) return true; // 内核对象创建失败：退化为仅进程内互斥，不阻断正常读写
        DWORD w = WaitForSingleObject(m, timeoutMs);
        if (w == WAIT_OBJECT_0 || w == WAIT_ABANDONED) { h = m; return true; }
        CloseHandle(m);
        return false;
    }
    ~CrossProcLock() { if (h) { ReleaseMutex(h); CloseHandle(h); } }
};
} // namespace

// 规范化绝对路径（去尾斜杠、转大写）；失败返回空串
static std::wstring normalizeFullPath(const std::wstring& p) {
    if (p.empty()) return {};
    std::vector<wchar_t> buf(32768);
    DWORD n = GetFullPathNameW(p.c_str(), (DWORD)buf.size(), buf.data(), nullptr);
    if (n == 0 || n >= buf.size()) return {};
    std::wstring s(buf.data(), n);
    while (s.size() > 3 && s.back() == L'\\') s.pop_back();
    CharUpperW(s.data());
    return s;
}

// 是否 Excel 表格扩展名（传入大写规范化路径）
static bool hasExcelExtension(const std::wstring& upperPath) {
    static const wchar_t* kExts[] = { L".XLSX", L".XLSM", L".XLSB", L".XLS" };
    for (const wchar_t* e : kExts) {
        size_t n = 0;
        while (e[n]) ++n;
        if (upperPath.size() > n && upperPath.compare(upperPath.size() - n, n, e) == 0)
            return true;
    }
    return false;
}

// 审计修复：同一文件检测（硬链接/短路径/符号链接），只读共享打开，不锁文件
static bool isSameFileOnDisk(const std::wstring& a, const std::wstring& b) {
    HANDLE ha = CreateFileW(a.c_str(), GENERIC_READ,
        FILE_SHARE_READ | FILE_SHARE_WRITE | FILE_SHARE_DELETE,
        nullptr, OPEN_EXISTING, FILE_ATTRIBUTE_NORMAL, nullptr);
    if (ha == INVALID_HANDLE_VALUE) return false;
    HANDLE hb = CreateFileW(b.c_str(), GENERIC_READ,
        FILE_SHARE_READ | FILE_SHARE_WRITE | FILE_SHARE_DELETE,
        nullptr, OPEN_EXISTING, FILE_ATTRIBUTE_NORMAL, nullptr);
    bool same = false;
    if (hb != INVALID_HANDLE_VALUE) {
        BY_HANDLE_FILE_INFORMATION ia{}, ib{};
        if (GetFileInformationByHandle(ha, &ia) && GetFileInformationByHandle(hb, &ib))
            same = ia.dwVolumeSerialNumber == ib.dwVolumeSerialNumber
                && ia.nFileIndexHigh == ib.nFileIndexHigh
                && ia.nFileIndexLow == ib.nFileIndexLow;
        CloseHandle(hb);
    }
    CloseHandle(ha);
    return same;
}

static ULONGLONG fileSizeW(const std::wstring& path) {
    HANDLE h = CreateFileW(path.c_str(), GENERIC_READ,
                           FILE_SHARE_READ | FILE_SHARE_WRITE | FILE_SHARE_DELETE,
                           nullptr, OPEN_EXISTING, FILE_ATTRIBUTE_NORMAL, nullptr);
    if (h == INVALID_HANDLE_VALUE) return 0;
    LARGE_INTEGER li{};
    bool ok = GetFileSizeEx(h, &li) != 0;
    CloseHandle(h);
    return ok ? (ULONGLONG)li.QuadPart : 0;
}

// 审计修复：缓存元数据（源表规范化路径 + 工作表名 + CSV 字节数），
// 固定 CSV 路径时不会再把别的表格/别的工作表的数据当成本次结果
struct CacheMeta {
    std::string xlsx;   // 规范化路径（大写 UTF-8）
    std::string sheet;  // 工作表名
    unsigned long long size = 0;
};

static bool readCacheMeta(const std::wstring& csvW, CacheMeta& meta) {
    std::string text;
    if (!readFileUtf8(csvW + L".meta", text)) return false;
    if (text.rfind("v1\n", 0) != 0) return false;
    size_t p = 3;
    while (p < text.size()) {
        size_t e = text.find('\n', p);
        std::string line = text.substr(p, e == std::string::npos ? std::string::npos : e - p);
        auto eq = line.find('=');
        if (eq != std::string::npos) {
            std::string k = line.substr(0, eq), v = line.substr(eq + 1);
            if (k == "xlsx") meta.xlsx = v;
            else if (k == "sheet") meta.sheet = v;
            else if (k == "size") {
                try { meta.size = std::stoull(v); } catch (...) { return false; }
            }
        }
        if (e == std::string::npos) break;
        p = e + 1;
    }
    return !meta.xlsx.empty();
}

static void writeCacheMeta(const std::wstring& csvW, const std::string& xlsxNormUtf8,
                           const std::string& sheetName, unsigned long long csvSize) {
    std::string text = "v1\nxlsx=" + xlsxNormUtf8 + "\nsheet=" + sheetName
                     + "\nsize=" + std::to_string(csvSize) + "\n";
    if (!writeFileUtf8(csvW + L".meta", text))
        g_log.warn("Excel 转换: 写入缓存元数据失败（下次会重新转换）: " + wstringToUtf8(csvW));
}

// 审计修复：每次使用本进程独占的临时目录，避免多实例互删/串读；析构时只清自己的
static std::wstring makeUniqueTempDirPath(const wchar_t* tag) {
    wchar_t buf[MAX_PATH]{};
    DWORD n = GetTempPathW(MAX_PATH, buf);
    if (n == 0 || n >= MAX_PATH) return {}; // 取临时目录失败：交由调用方报错
    static std::atomic<unsigned> seq{ 0 };
    unsigned s = ++seq;
    return std::wstring(buf) + tag + L"_" + std::to_wstring(GetCurrentProcessId())
         + L"_" + std::to_wstring(GetTickCount64()) + L"_" + std::to_wstring(s);
}

namespace {
struct TempDirGuard {
    std::wstring path;
    bool ok = false;
    explicit TempDirGuard(std::wstring p) : path(std::move(p)) {
        ok = CreateDirectoryW(path.c_str(), nullptr) != 0;
    }
    ~TempDirGuard() {
        if (ok && !removeDirTree(path))
            g_log.warn("Excel 转换: 临时目录清理失败（可手动删除）: " + wstringToUtf8(path));
    }
};
} // namespace

// 解析 sharedStrings.xml；结构异常返回 false（由调用方报错）
// 审计修复：显式处理自闭合 <si/>、跳过注音 <rPh> 内文本，解析失败不再静默空串/索引错位
static bool parseSharedStrings(const std::string& xml, std::vector<std::string>& out,
                               std::string& err) {
    out.clear();
    if (xml.empty()) { // 调用方仅在文件存在时进入：空文件/只剩 BOM 视为损坏
        err = "xl/sharedStrings.xml 为空（文件损坏）";
        return false;
    }
    if (xml.find("<sst") == std::string::npos) {
        err = "xl/sharedStrings.xml 结构异常（缺少 <sst> 根节点）";
        return false;
    }
    size_t p = 0;
    while (true) {
        size_t so = xml.find("<si", p);
        if (so == std::string::npos) break;
        char nb = (so + 3 < xml.size()) ? xml[so + 3] : '\0';
        if (!(nb == ' ' || nb == '>' || nb == '/' || nb == '\t' || nb == '\r' || nb == '\n')) {
            p = so + 3;
            continue;
        }
        size_t soe = xml.find('>', so);
        if (soe == std::string::npos) {
            err = "xl/sharedStrings.xml 结构异常（<si> 未闭合）";
            return false;
        }
        if (soe > so && xml[soe - 1] == '/') { // 自闭合 <si/>
            out.push_back(std::string());
            p = soe + 1;
            continue;
        }
        size_t sc = xml.find("</si>", soe);
        if (sc == std::string::npos) {
            err = "xl/sharedStrings.xml 结构异常（缺少 </si>）";
            return false;
        }
        std::string si = xml.substr(soe + 1, sc - soe - 1);
        // 注音 <rPh>...</rPh> 内的 <t> 不属于正文
        size_t rpp = 0;
        while ((rpp = si.find("<rPh", rpp)) != std::string::npos) {
            size_t rpe = si.find("</rPh>", rpp);
            if (rpe == std::string::npos) {
                size_t e = si.find('>', rpp);
                if (e == std::string::npos) break;
                si.erase(rpp, e - rpp + 1); // 自闭合/畸形：只去掉标签本身
                break;
            }
            si.erase(rpp, rpe - rpp + 6);
        }
        std::string text;
        size_t tp = 0;
        while (true) {
            size_t to = si.find("<t", tp);
            if (to == std::string::npos) break;
            char tb = (to + 2 < si.size()) ? si[to + 2] : '\0';
            if (!(tb == ' ' || tb == '>' || tb == '/' || tb == '\t' || tb == '\r' || tb == '\n')) {
                tp = to + 2;
                continue;
            }
            size_t toe = si.find('>', to);
            if (toe == std::string::npos) break;
            if (toe > to && si[toe - 1] == '/') { tp = toe + 1; continue; } // <t/>
            size_t tc = si.find("</t>", toe);
            if (tc == std::string::npos) break;
            text += xmlDecode(si.substr(toe + 1, tc - toe - 1));
            tp = tc + 4;
        }
        out.push_back(text);
        p = sc + 5;
    }
    return true;
}

// ---------------- 主流程 ----------------

bool XlsxToCsv::convert(const std::string& xlsxPath, const std::string& csvPath,
                        const std::string& sheetName, bool quiet, std::string* errOut) {
    // 与保存（xlsxWriteSheets）互斥：防止并发解包/覆盖把表格搞坏
    std::lock_guard<std::mutex> lock(g_xlsxIoMutex);
    if (errOut) errOut->clear();

    // 审计修复：跨进程互斥（多实例同时解包/覆盖会读到对方残留部件），等待超时直接报错
    CrossProcLock crossLock;
    if (!crossLock.acquire(120000)) {
        if (errOut) *errOut = "另一个 AutoX 实例正在读写表格（等待超时）";
        if (!quiet) g_log.error("Excel 转换: 另一个 AutoX 实例正在读写表格，等待超时: " + xlsxPath);
        return false;
    }

    auto fail = [&](const std::string& msg) -> bool {
        if (errOut) *errOut = msg;
        if (!quiet) g_log.error("Excel 转换: " + msg + "（" + xlsxPath + "）");
        return false;
    };

    std::wstring xlsxW = utf8ToWstring(xlsxPath);
    std::wstring csvW  = utf8ToWstring(csvPath);
    std::wstring xlsxNorm = normalizeFullPath(xlsxW);
    std::wstring csvNorm  = normalizeFullPath(csvW);
    if (xlsxNorm.empty() || csvNorm.empty())
        return fail("路径无法规范化");

    // 审计修复：显式拒绝「输出 CSV 就是源工作簿/另一个 Excel 文件」，
    // 配置填错时不再把源表截断成 CSV；同一文件用路径+文件 ID 双重判断
    if (xlsxNorm == csvNorm || isSameFileOnDisk(xlsxW, csvW))
        return fail("临时 CSV 路径与源表格是同一个文件，已拒绝转换");
    if (hasExcelExtension(csvNorm))
        return fail("临时 CSV 路径不能是 Excel 表格文件（.xlsx/.xlsm/.xlsb/.xls）: " + csvPath);

    // 0) 缓存：CSV 比 xlsx 新「且」元数据记录的源表路径/工作表/大小一致才复用
    //    审计修复：原来只比 mtime，固定 CSV 路径会把别的表格/工作表的数据当成当前结果
    {
        auto mtime = [](const std::wstring& p) -> ULONGLONG {
            HANDLE h = CreateFileW(p.c_str(), GENERIC_READ,
                                   FILE_SHARE_READ | FILE_SHARE_WRITE | FILE_SHARE_DELETE,
                                   nullptr, OPEN_EXISTING, FILE_ATTRIBUTE_NORMAL, nullptr);
            if (h == INVALID_HANDLE_VALUE) return 0;
            FILETIME ft{};
            GetFileTime(h, nullptr, nullptr, &ft);
            CloseHandle(h);
            return ((ULONGLONG)ft.dwHighDateTime << 32) | ft.dwLowDateTime;
        };
        ULONGLONG tx = mtime(xlsxW);
        ULONGLONG tc = mtime(csvW);
        CacheMeta meta;
        bool hit = tx && tc && tc > tx && readCacheMeta(csvW, meta);
        if (hit) {
            hit = meta.xlsx == wstringToUtf8(xlsxNorm)
               && meta.sheet == sheetName
               && meta.size == fileSizeW(csvW)
               && meta.size > 0;
        }
        if (hit) return true; // 缓存命中
    }

    // 1) 用系统自带 tar.exe 解包 xlsx 到本进程独占的临时目录（析构时只清自己的）
    TempDirGuard tmpDir(makeUniqueTempDirPath(L"AutoX_xlsx"));
    if (!tmpDir.ok)
        return fail("创建临时目录失败（" + winErrText(GetLastError()) + "）");
    const std::wstring& tmpDirW = tmpDir.path;

    {
        // 直接启动 tar（不再经 cmd），参数引号由子进程自己的 CRT 解析
        int rc = runAndWait(L"C:\\Windows\\System32\\tar.exe",
                            L"-xf \"" + xlsxW + L"\" -C \"" + tmpDirW + L"\"");
        if (rc == kRunTimeoutCode)
            return fail("解包超时（表格过大或被安全软件拦截），已中止");
        if (rc != 0)
            return fail("解包失败（tar 返回 " + std::to_string(rc) + "），文件可能不是 xlsx 或已损坏");
    }

    // 2) workbook.xml：找目标工作表的 r:id（sheetName 为空 = 第一个）
    std::string workbook;
    if (!readFileUtf8(tmpDirW + L"\\xl\\workbook.xml", workbook))
        return fail("读取 xl/workbook.xml 失败（文件可能不是 xlsx）");
    std::string rid;
    {
        size_t p = 0;
        while (true) {
            std::string tag = findTag(workbook, "sheet", p);
            if (tag.empty()) break;
            p += tag.size();
            std::string name   = xmlDecode(attrOf(tag, "name")); // 与写侧/Excel 显示一致：先解 XML 实体再按名匹配
            std::string curRid = attrOf(tag, "r:id");
            if (curRid.empty()) curRid = attrOf(tag, "id"); // 兼容不同命名空间前缀
            if (rid.empty() && sheetName.empty()) rid = curRid;      // 第一个
            if (!sheetName.empty() && name == sheetName) {           // 按名称命中
                rid = curRid;
                break;
            }
        }
    }
    if (rid.empty())
        return fail(sheetName.empty() ? "工作簿中没有工作表"
                                      : "找不到工作表 \"" + sheetName + "\"");

    // 3) workbook.xml.rels：r:id -> 目标 sheet 文件
    std::string rels;
    if (!readFileUtf8(tmpDirW + L"\\xl\\_rels\\workbook.xml.rels", rels))
        return fail("工作表关系解析失败（缺少 workbook.xml.rels）");
    std::string sheetFile;
    {
        size_t p = 0;
        while (true) {
            std::string tag = findTag(rels, "Relationship", p);
            if (tag.empty()) break;
            p += tag.size();
            if (attrOf(tag, "Id") == rid) {
                sheetFile = attrOf(tag, "Target");
                break;
            }
        }
    }
    if (sheetFile.empty())
        return fail("工作表关系解析失败（找不到 r:id=" + rid + " 对应的文件）");
    // Target 可能是 "worksheets/sheet1.xml" 或 "/xl/worksheets/sheet1.xml"
    if (!sheetFile.empty() && sheetFile[0] == '/') sheetFile.erase(0, 1);
    std::wstring sheetPathW = tmpDirW + L"\\" + (sheetFile.rfind("xl/", 0) == 0
        ? utf8ToWstring(sheetFile) : L"xl\\" + utf8ToWstring(sheetFile));

    // 4) sharedStrings.xml
    //    审计修复：解析失败返回错误；缺失但工作表引用了共享字符串时也报错
    std::vector<std::string> shared;
    bool hasSharedFile = false;
    {
        std::string ss;
        hasSharedFile = readFileUtf8(tmpDirW + L"\\xl\\sharedStrings.xml", ss);
        if (hasSharedFile) {
            std::string err;
            if (!parseSharedStrings(ss, shared, err))
                return fail(err);
        }
    }

    // 5) 解析 sheet XML -> 内存行，全部解析成功后才写 CSV（损坏表不会产出半截文件）
    std::string sheet;
    if (!readFileUtf8(sheetPathW, sheet))
        return fail("读取工作表 XML 失败: " + sheetFile);

    std::vector<std::vector<std::string>> sheetRows;
    int badSharedLogs = 0; // 共享字符串异常日志限流
    size_t rp = 0;
    while (rp != std::string::npos) {
        std::string row = innerOf(sheet, "row", rp, &rp);
        if (rp == std::string::npos) break; // 没有更多 <row>

        std::vector<std::string> cells;
        size_t cp = 0;
        while (true) {
            // <c ...> 可能是自闭合 <c r="A1"/>
            std::string ctag = findTag(row, "c", cp);
            if (ctag.empty()) break;

            std::string ref = attrOf(ctag, "r");
            std::string type = attrOf(ctag, "t");
            std::string letters;
            for (char ch : ref) {
                if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) letters += ch;
                else break;
            }
            int colIdx = letters.empty() ? (int)cells.size() : colLetterToIndex(letters);
            // 审计修复：列引用范围校验（A..XFD），损坏 xlsx 报错而不是越界写内存
            if (colIdx < 0 || colIdx > 16383)
                return fail("工作表单元格列引用越界: \"" + ref + "\"");
            if ((int)cells.size() <= colIdx) cells.resize(colIdx + 1);

            std::string value;
            if (ctag.size() >= 2 && ctag[ctag.size() - 2] == '/') {
                // 自闭合空单元格
                cp += ctag.size();
            } else {
                size_t cnext = std::string::npos;
                std::string cellInner = innerOf(row, "c", cp, &cnext);
                cp = cnext;
                if (type == "s") {
                    // 审计修复：引用了共享字符串却没有该部件 -> 明确报错
                    if (!hasSharedFile)
                        return fail("工作表引用了共享字符串，但缺少 xl/sharedStrings.xml");
                    std::string v = innerOf(cellInner, "v", 0);
                    try {
                        int idx = std::stoi(v);
                        if (idx >= 0 && idx < (int)shared.size()) {
                            value = shared[idx];
                        } else if (badSharedLogs++ < 5) {
                            // 索引越界：按空串继续，但记录 error（不再静默串行）
                            g_log.error("Excel 转换: 共享字符串索引越界（" + v + "）: " + xlsxPath);
                        }
                    } catch (...) {
                        if (badSharedLogs++ < 5)
                            g_log.error("Excel 转换: 共享字符串索引非法 \"" + v + "\": " + xlsxPath);
                    }
                } else if (type == "inlineStr") {
                    value = xmlDecode(innerOf(cellInner, "t", 0));
                } else if (type == "b") {
                    // 布尔单元格：输出 TRUE/FALSE 文本（保留类型，防止被当成 0/1 整数）
                    value = (innerOf(cellInner, "v", 0) == "1") ? "TRUE" : "FALSE";
                } else {
                    value = xmlDecode(innerOf(cellInner, "v", 0));
                }
            }
            cells[colIdx] = value;
        }
        sheetRows.push_back(std::move(cells));
    }

    // 6) 写入同目录临时 CSV，全部成功后再原子替换；失败保留旧 CSV 且不更新缓存
    //    审计修复：原来只查 is_open、写失败也返回 true，截断文件会被 mtime 缓存当成完整数据
    std::wstring tmpCsvW = csvW + L".tmp" + std::to_wstring(GetCurrentProcessId())
                         + L"_" + std::to_wstring(GetTickCount64());
    {
        std::ofstream csv(tmpCsvW, std::ios::out | std::ios::binary | std::ios::trunc);
        if (!csv.is_open())
            return fail("无法写入 CSV（目录不存在或无权限）: " + csvPath);
        csv << "\xEF\xBB\xBF"; // UTF-8 BOM
        for (size_t r = 0; r < sheetRows.size(); ++r) {
            const std::vector<std::string>& cells = sheetRows[r];
            for (size_t i = 0; i < cells.size(); ++i) {
                if (i) csv << ',';
                csv << csvEscape(cells[i]);
            }
            csv << "\r\n";
            if (!csv.good()) break;
        }
        csv.flush();
        bool writeOk = csv.good();
        csv.close();
        if (!writeOk || csv.fail()) {
            DeleteFileW(tmpCsvW.c_str());
            return fail("CSV 写入失败（磁盘空间不足或 I/O 错误）: " + csvPath);
        }
    }
    if (!MoveFileExW(tmpCsvW.c_str(), csvW.c_str(),
                     MOVEFILE_REPLACE_EXISTING | MOVEFILE_WRITE_THROUGH)) {
        DWORD e = GetLastError();
        DeleteFileW(tmpCsvW.c_str());
        return fail("替换 CSV 失败（" + winErrText(e) + "）: " + csvPath);
    }
    // 审计修复：转换完整成功后才更新缓存元数据（失败/半截文件不会被缓存）
    writeCacheMeta(csvW, wstringToUtf8(xlsxNorm), sheetName, fileSizeW(csvW));

    if (!quiet) g_log.info("Excel 转换完成: " + xlsxPath + " -> " + csvPath);
    return true;
}

} // namespace ax
