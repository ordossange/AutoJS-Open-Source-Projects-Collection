#include "script/XlsxWriter.h"
#include "script/FileOps.h" // 审计修复：临时目录清理复用 removeDirTree（不再起 cmd 进程）
#include "core/Logger.h"
#include <Windows.h>
#include <algorithm>
#include <atomic>
#include <cctype>
#include <cstdio>
#include <fstream>
#include <functional>
#include <map>
#include <mutex>
#include <set>
#include <sstream>
#include <utility>

namespace ax {

// ================= 小工具 =================

// 审计修复：读失败与空文件区分开（返回 false = 打开/读取失败），
// 避免把读取失败的部件当作空内容打进新 zip
static bool readFileUtf8(const std::wstring& path, std::string& out) {
    out.clear();
    std::ifstream f(path, std::ios::binary);
    if (!f.is_open()) return false;
    std::ostringstream ss;
    ss << f.rdbuf();
    if (f.bad()) return false;
    out = ss.str();
    if (out.size() >= 3 && (unsigned char)out[0] == 0xEF &&
        (unsigned char)out[1] == 0xBB && (unsigned char)out[2] == 0xBF)
        out.erase(0, 3);
    return true;
}

// 审计修复：写文件检查 fwrite/fflush/fclose，失败必须上抛（半截写回会毁掉原表）
static bool writeFileUtf8(const std::wstring& path, const std::string& data) {
    FILE* fp = _wfopen(path.c_str(), L"wb");
    if (!fp) return false;
    bool ok = fwrite(data.data(), 1, data.size(), fp) == data.size();
    ok = (fflush(fp) == 0) && ok;
    ok = (fclose(fp) == 0) && ok;
    return ok;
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

static std::wstring dirOfPath(const std::wstring& full) {
    size_t pos = full.find_last_of(L"\\/");
    return pos == std::wstring::npos ? std::wstring(L".") : full.substr(0, pos);
}

static std::string trimCopy(const std::string& s) {
    size_t a = s.find_first_not_of(" \t\r\n");
    if (a == std::string::npos) return {};
    size_t b = s.find_last_not_of(" \t\r\n");
    return s.substr(a, b - a + 1);
}

// 只去尾空格（表名比较约定：Excel 页签名/脚本 .Trim() 对尾空格不敏感）
static std::string trimTrailingSpacesCopy(const std::string& s) {
    std::string r = s;
    while (!r.empty() && r.back() == ' ') r.pop_back();
    return r;
}

static std::string attrOf(const std::string& tag, const std::string& name) {
    std::string key = name + "=\"";
    auto p = tag.find(key);
    if (p == std::string::npos) return {};
    p += key.size();
    auto e = tag.find('"', p);
    if (e == std::string::npos) return {};
    return tag.substr(p, e - p);
}

static std::string findTag(const std::string& xml, const std::string& tagName, size_t from = 0) {
    std::string open = "<" + tagName;
    size_t p = xml.find(open, from);
    while (p != std::string::npos) {
        // 审计修复：边界检查 + 标签名边界校验（原来 <sheets> 会被当成 <sheet> 匹配）
        if (p + open.size() >= xml.size()) return {};
        char next = xml[p + open.size()];
        if (next == ' ' || next == '>' || next == '/' || next == '\t' || next == '\r' || next == '\n') {
            size_t e = xml.find('>', p);
            if (e == std::string::npos) return {};
            return xml.substr(p, e - p + 1);
        }
        p = xml.find(open, p + open.size());
    }
    return {};
}

// 直接 CreateProcess 执行并等待结束，返回进程退出码；启动失败返回负值
// 审计修复：等待带超时（超时终止子进程）；silent=true 时输出重定向到 NUL，
// 避免 tar 条目列表刷进用户控制台
static const int kRunTimeoutCode = -100000;

static int runAndWait(const std::wstring& app, const std::wstring& args,
                      DWORD timeoutMs = 120000, bool silent = false) {
    STARTUPINFOW si{};
    si.cb = sizeof(si);
    HANDLE hNul = INVALID_HANDLE_VALUE;
    if (silent) {
        SECURITY_ATTRIBUTES sa{};
        sa.nLength = sizeof(sa);
        sa.bInheritHandle = TRUE;
        hNul = CreateFileW(L"NUL", GENERIC_READ | GENERIC_WRITE,
                           FILE_SHARE_READ | FILE_SHARE_WRITE, &sa,
                           OPEN_EXISTING, FILE_ATTRIBUTE_NORMAL, nullptr);
        if (hNul != INVALID_HANDLE_VALUE) {
            si.dwFlags |= STARTF_USESTDHANDLES;
            si.hStdInput = hNul;
            si.hStdOutput = hNul;
            si.hStdError = hNul;
        }
    }
    PROCESS_INFORMATION pi{};
    std::wstring cmdline = L"\"" + app + L"\" " + args;
    if (!CreateProcessW(app.c_str(), cmdline.data(), nullptr, nullptr,
                        (hNul != INVALID_HANDLE_VALUE) ? TRUE : FALSE,
                        CREATE_NO_WINDOW, nullptr, nullptr, &si, &pi)) {
        DWORD e = GetLastError();
        if (hNul != INVALID_HANDLE_VALUE) CloseHandle(hNul);
        return -(int)e;
    }
    DWORD w = WaitForSingleObject(pi.hProcess, timeoutMs);
    if (w == WAIT_TIMEOUT) {
        TerminateProcess(pi.hProcess, 1);
        WaitForSingleObject(pi.hProcess, 5000);
        CloseHandle(pi.hThread);
        CloseHandle(pi.hProcess);
        if (hNul != INVALID_HANDLE_VALUE) CloseHandle(hNul);
        return kRunTimeoutCode;
    }
    DWORD code = 0;
    bool got = GetExitCodeProcess(pi.hProcess, &code) != 0;
    CloseHandle(pi.hThread);
    CloseHandle(pi.hProcess);
    if (hNul != INVALID_HANDLE_VALUE) CloseHandle(hNul);
    if (w != WAIT_OBJECT_0 || !got) return -1;
    return (int)code;
}

static std::string xmlEscape(const std::string& in) {
    std::string out;
    out.reserve(in.size() + 16);
    for (char c : in) {
        switch (c) {
        case '&': out += "&amp;"; break;
        case '<': out += "&lt;"; break;
        case '>': out += "&gt;"; break;
        case '"': out += "&quot;"; break;
        case '\'': out += "&apos;"; break;
        default:
            // 过滤 XML 1.0 非法控制字符（防生成损坏的表格）
            if ((unsigned char)c < 0x20 && c != '\t' && c != '\n' && c != '\r')
                out += ' ';
            else
                out += c;
            break;
        }
    }
    return out;
}

// 列字母（A=0）→ 列号；非法/越界返回 -1
// 审计修复：限制字母数/结果范围（Excel 上限 XFD=16383），损坏 xlsx 不再溢出
static int colLetterToIndex(const std::string& letters) {
    if (letters.empty() || letters.size() > 3) return -1;
    int idx = 0;
    for (char ch : letters) {
        unsigned char c = (unsigned char)ch;
        if (!std::isalpha(c)) return -1;
        idx = idx * 26 + (std::toupper(c) - 'A' + 1);
    }
    if (idx < 1 || idx > 16384) return -1;
    return idx - 1;
}

// 列号 -> Excel 列名（A..Z, AA..）
static std::string colName(int idx) {
    std::string s;
    ++idx;
    while (idx > 0) {
        int r = (idx - 1) % 26;
        s.insert(s.begin(), (char)('A' + r));
        idx = (idx - 1) / 26;
    }
    return s;
}

// ================= zip stored 打包 =================

static unsigned int crc32of(const std::string& data) {
    static unsigned int table[256];
    static bool init = false;
    if (!init) {
        for (unsigned int i = 0; i < 256; ++i) {
            unsigned int c = i;
            for (int k = 0; k < 8; ++k)
                c = (c & 1) ? (0xEDB88320u ^ (c >> 1)) : (c >> 1);
            table[i] = c;
        }
        init = true;
    }
    unsigned int c = 0xFFFFFFFFu;
    for (unsigned char b : data)
        c = table[(c ^ b) & 0xFF] ^ (c >> 8);
    return c ^ 0xFFFFFFFFu;
}

static void putU16(std::string& out, unsigned short v) { out += (char)(v & 0xFF); out += (char)(v >> 8); }
static void putU32(std::string& out, unsigned int v) { out += (char)(v & 0xFF); out += (char)((v >> 8) & 0xFF); out += (char)((v >> 16) & 0xFF); out += (char)((v >> 24) & 0xFF); }

// 收集目录下所有文件（递归），返回 {相对路径, 内容}
// 审计修复：读取失败不再当作空内容打包（空部件会让 Excel 报修复/丢数据）
static bool collectFiles(const std::wstring& dir, const std::wstring& rel,
                         std::vector<std::pair<std::string, std::string>>& out,
                         std::string& err) {
    WIN32_FIND_DATAW fd{};
    HANDLE h = FindFirstFileW((dir + L"\\*").c_str(), &fd);
    if (h == INVALID_HANDLE_VALUE) {
        err = "读取待打包目录失败: " + wstringToUtf8(dir);
        return false;
    }
    bool ok = true;
    do {
        if (wcscmp(fd.cFileName, L".") == 0 || wcscmp(fd.cFileName, L"..") == 0) continue;
        std::wstring full = dir + L"\\" + fd.cFileName;
        std::string relPath = rel.empty() ? wstringToUtf8(fd.cFileName)
                                          : wstringToUtf8(rel) + "/" + wstringToUtf8(fd.cFileName);
        if (fd.dwFileAttributes & FILE_ATTRIBUTE_DIRECTORY) {
            if (!collectFiles(full, utf8ToWstring(relPath), out, err)) ok = false;
        } else {
            std::string content;
            if (!readFileUtf8(full, content)) {
                err = "读取待打包文件失败（文件被占用或 I/O 错误）: " + relPath;
                ok = false;
            } else {
                out.push_back({ relPath, std::move(content) });
            }
        }
    } while (FindNextFileW(h, &fd));
    FindClose(h);
    return ok;
}

// 把 tmpDir 里所有文件打包成 stored zip 写入 zipPath；成功返回 true
// 审计修复：检查 collectFiles/fwrite/fflush/fclose/落盘大小，失败绝不产出可被替换的包
static bool packZip(const std::wstring& tmpDir, const std::wstring& zipPath, std::string& err) {
    std::vector<std::pair<std::string, std::string>> files;
    if (!collectFiles(tmpDir, L"", files, err)) return false;
    if (files.empty()) {
        err = "待打包内容为空（解包目录没有部件）";
        return false;
    }
    if (files.size() > 65535) { // 无 ZIP64：超限会静默生成损坏包
        err = "表格部件过多（超过 zip 格式上限）";
        return false;
    }
    std::sort(files.begin(), files.end(),
              [](const auto& a, const auto& b) { return a.first < b.first; });

    struct Info { std::string name; unsigned int crc, sz, off; };
    std::vector<Info> infos;
    std::string zip;
    for (auto& f : files) {
        if (f.second.size() > 0xFFFFFFFFull) {
            err = "表格部件超过 4GB，超出 zip 格式上限: " + f.first;
            return false;
        }
        unsigned int crc = crc32of(f.second);
        unsigned int sz = (unsigned int)f.second.size();
        std::string lh;
        putU32(lh, 0x04034b50);
        putU16(lh, 20);             // 需要版本
        putU16(lh, 0x0800);         // flags：UTF-8
        putU16(lh, 0);              // 方法：stored
        putU16(lh, 0); putU16(lh, 0); // 时间/日期
        putU32(lh, crc);
        putU32(lh, sz); putU32(lh, sz);
        putU16(lh, (unsigned short)f.first.size());
        putU16(lh, 0);
        infos.push_back({ f.first, crc, sz, (unsigned int)zip.size() });
        zip += lh;
        zip += f.first;
        zip += f.second;
    }
    std::string central;
    for (auto& i : infos) {
        std::string ce;
        putU32(ce, 0x02014b50);
        putU16(ce, 20); putU16(ce, 20); // 制作/需要版本
        putU16(ce, 0x0800);
        putU16(ce, 0);
        putU16(ce, 0); putU16(ce, 0);   // 时间/日期
        putU32(ce, i.crc);
        putU32(ce, i.sz); putU32(ce, i.sz);
        putU16(ce, (unsigned short)i.name.size());
        putU16(ce, 0); putU16(ce, 0);   // 注释/盘号
        putU16(ce, 0); putU16(ce, 0);   // 内部/外部属性
        putU32(ce, 0);                  // local header 偏移（相对磁盘起点）
        putU32(ce, i.off);
        central += ce;
        central += i.name;
    }
    unsigned int cdOff = (unsigned int)zip.size();
    unsigned int cdSz = (unsigned int)central.size();
    std::string eocd;
    putU32(eocd, 0x06054b50);
    putU16(eocd, 0); putU16(eocd, 0);   // 盘号
    putU16(eocd, (unsigned short)infos.size());
    putU16(eocd, (unsigned short)infos.size());
    putU32(eocd, cdSz);
    putU32(eocd, cdOff);
    putU16(eocd, 0);
    zip += central;
    zip += eocd;
    if (zip.size() > 0xFFFFFFFFull) {
        err = "打包结果超过 4GB，超出 zip 格式上限";
        return false;
    }

    FILE* fp = _wfopen(zipPath.c_str(), L"wb");
    if (!fp) {
        err = "无法创建打包文件（磁盘/权限）: " + wstringToUtf8(zipPath);
        return false;
    }
    bool ok = fwrite(zip.data(), 1, zip.size(), fp) == zip.size();
    ok = (fflush(fp) == 0) && ok;
    ok = (fclose(fp) == 0) && ok;
    if (!ok) {
        err = "写打包文件失败（磁盘空间不足或 I/O 错误）: " + wstringToUtf8(zipPath);
        return false;
    }
    // 审计修复：落盘大小校验 + FlushFileBuffers，半截 zip 不进入替换流程
    if (fileSizeW(zipPath) != (ULONGLONG)zip.size()) {
        err = "打包文件大小校验失败（可能磁盘已满）";
        return false;
    }
    HANDLE h = CreateFileW(zipPath.c_str(), GENERIC_WRITE, FILE_SHARE_READ, nullptr,
                           OPEN_EXISTING, FILE_ATTRIBUTE_NORMAL, nullptr);
    if (h == INVALID_HANDLE_VALUE) {
        err = "打包文件无法重新打开校验";
        return false;
    }
    bool flushed = FlushFileBuffers(h) != 0;
    DWORD flushErr = GetLastError();
    CloseHandle(h);
    if (!flushed) {
        err = "打包文件刷盘失败（" + winErrText(flushErr) + "）";
        return false;
    }
    return true;
}

// ================= sheet 重写（原位更新：保留行属性/单元格样式/多余列） =================

struct OrigRow {
    std::string attrs;                    // <row ...> 开标签（含 ht/customHeight 等样式属性）
    std::map<int, std::string> cells;     // 列号(0基) -> 完整 <c> XML
    std::string full;                     // 完整原行 XML（含 </row>；自闭合行 = 开标签）
};

// 解析原 sheetData 内部的行
static std::map<int, OrigRow> parseSheetData(const std::string& sdInner) {
    std::map<int, OrigRow> out;
    size_t p = 0;
    while (true) {
        size_t ro = sdInner.find("<row", p);
        if (ro == std::string::npos) break;
        size_t roe = sdInner.find('>', ro);
        if (roe == std::string::npos) break;
        std::string openTag = sdInner.substr(ro, roe - ro + 1);
        std::string rs = attrOf(openTag, "r");
        int rnum = 0;
        try { rnum = std::stoi(rs); } catch (...) { p = ro + 1; continue; }
        // 审计修复：行号范围校验（Excel 上限 1048576），损坏行跳过而不是继续用
        if (rnum < 1 || rnum > 1048576) { p = ro + 1; continue; }
        OrigRow row;
        row.attrs = openTag;
        row.full = openTag;
        p = roe + 1;
        if (openTag.size() >= 2 && openTag[openTag.size() - 2] == '/') { // 自闭合空行
            out[rnum] = row;
            continue;
        }
        size_t rclose = sdInner.find("</row>", p);
        if (rclose == std::string::npos) break;
        row.full = sdInner.substr(ro, rclose - ro + 6); // 完整 <row>…</row>
        std::string body = sdInner.substr(p, rclose - p);
        size_t cp = 0;
        while (true) {
            size_t co = body.find("<c", cp);
            if (co == std::string::npos) break;
            size_t coe = body.find('>', co);
            if (coe == std::string::npos) break;
            std::string ctag = body.substr(co, coe - co + 1);
            std::string ref = attrOf(ctag, "r");
            std::string letters;
            for (char ch : ref) {
                if (std::isalpha((unsigned char)ch)) letters += ch;
                else break;
            }
            if (letters.empty()) { cp = coe + 1; continue; }
            int col = colLetterToIndex(letters);
            // 审计修复：列引用越界（>XFD）直接跳过该单元格，避免用 -1/溢出下标写 row.cells
            if (col < 0) { cp = coe + 1; continue; }
            std::string full;
            if (ctag.size() >= 2 && ctag[ctag.size() - 2] == '/') {
                full = ctag;
                cp = coe + 1;
            } else {
                size_t cc = body.find("</c>", coe);
                if (cc == std::string::npos) break;
                full = body.substr(co, cc - co + 4);
                cp = cc + 4;
            }
            row.cells[col] = full;
        }
        out[rnum] = row;
        p = rclose + 6;
    }
    return out;
}

// 取 XML 文本里的常见实体（步骤ID/配置项名匹配用；数值实体原样保留，匹配不到回退下标）
static std::string xmlDecodeText(const std::string& in) {
    std::string out;
    out.reserve(in.size());
    for (size_t i = 0; i < in.size();) {
        if (in[i] != '&') { out += in[i++]; continue; }
        auto semi = in.find(';', i);
        if (semi == std::string::npos || semi - i > 10) { out += in[i++]; continue; }
        std::string ent = in.substr(i + 1, semi - i - 1);
        if (ent == "amp") out += '&';
        else if (ent == "lt") out += '<';
        else if (ent == "gt") out += '>';
        else if (ent == "quot") out += '"';
        else if (ent == "apos") out += '\'';
        else out += in.substr(i, semi - i + 1);
        i = semi + 1;
    }
    return out;
}

// Excel 公式里引用含单引号的表名时，表名内的 ' 写成 ''（如 'a''b'!A1）
static std::string excelQuoteSheetName(const std::string& name) {
    std::string out;
    out.reserve(name.size() + 8);
    for (char c : name) {
        out += c;
        if (c == '\'') out += '\'';
    }
    return out;
}

// 表名/标识符字符（UTF-8 非 ASCII 字节按表名字符处理，避免把「配置表1!」误判成「表1!」）
static bool isSheetNameRefChar(char c) {
    unsigned char u = (unsigned char)c;
    return std::isalnum(u) || c == '_' || c == '.' || u >= 0x80;
}

// 公式/definedName 文本是否引用指定工作表：
//   1) '名字'!（Excel 实际写法；名字内的 ' 双写）；2) "名字"!（需求要求兼容）；
//   3) 未加引号的 名字!（中文表名 Excel 常不写引号）。
// 未加引号时跳过字符串字面量并检查左边界，避免把普通文本/更长表名误判成引用。
static bool formulaReferencesSheet(const std::string& formula, const std::string& sheetName) {
    if (sheetName.empty()) return false;
    if (formula.find("'" + excelQuoteSheetName(sheetName) + "'!") != std::string::npos)
        return true;
    if (formula.find("\"" + sheetName + "\"!") != std::string::npos)
        return true;
    const std::string bare = sheetName + "!";
    bool inStr = false;
    for (size_t i = 0; i + bare.size() <= formula.size(); ++i) {
        char c = formula[i];
        if (c == '"') {
            // Excel 字符串字面量里的 "" 表示一个引号字符
            if (inStr && i + 1 < formula.size() && formula[i + 1] == '"') { ++i; continue; }
            inStr = !inStr;
            continue;
        }
        if (inStr) continue;
        if (formula.compare(i, bare.size(), bare) != 0) continue;
        // 左侧不能是更长表名/标识符的一部分（右边 bare 自带 '!'，无需再判）
        if (i == 0 || !isSheetNameRefChar(formula[i - 1])) return true;
    }
    return false;
}

// 收集 XML 中指定元素的文本（实体解码后），用于扫描公式里的表名引用
static void collectElementTexts(const std::string& xml, const std::string& tagName,
                                std::vector<std::string>& out) {
    const std::string open = "<" + tagName;
    const std::string close = "</" + tagName + ">";
    size_t p = 0;
    while (true) {
        size_t s = xml.find(open, p);
        if (s == std::string::npos) break;
        char nb = (s + open.size() < xml.size()) ? xml[s + open.size()] : '\0';
        if (!(nb == ' ' || nb == '>' || nb == '\t' || nb == '\r' || nb == '\n')) {
            p = s + open.size();
            continue;
        }
        size_t e = xml.find('>', s);
        if (e == std::string::npos) break;
        if (e > s && xml[e - 1] == '/') { p = e + 1; continue; } // 自闭合无文本
        size_t c = xml.find(close, e);
        if (c == std::string::npos) break;
        out.push_back(xmlDecodeText(xml.substr(e + 1, c - e - 1)));
        p = c + close.size();
    }
}

// 收集 workbook.xml 的 definedName 文本；skipLocalSheetId >= 0 时跳过该索引的局部名称
// （删除工作表场景：作用表就是被删表，名称本身也会被删，不算外部引用）
static void collectDefinedNameTexts(const std::string& xml, int skipLocalSheetId,
                                    std::vector<std::string>& out) {
    const std::string close = "</definedName>";
    size_t p = 0;
    while (true) {
        std::string tag = findTag(xml, "definedName", p);
        if (tag.empty()) break;
        size_t s = xml.find(tag, p);
        if (s == std::string::npos) break;
        size_t e = xml.find('>', s);
        if (e == std::string::npos) break;
        size_t next = e + 1;
        std::string text;
        if (!(tag.size() >= 2 && tag[tag.size() - 2] == '/')) {
            size_t c = xml.find(close, e);
            if (c == std::string::npos) break;
            text = xml.substr(e + 1, c - e - 1);
            next = c + close.size();
        }
        bool skip = false;
        std::string sid = attrOf(tag, "localSheetId");
        if (skipLocalSheetId >= 0 && !sid.empty()) {
            try { skip = std::stoi(sid) == skipLocalSheetId; } catch (...) {}
        }
        if (!skip && !text.empty()) out.push_back(xmlDecodeText(text));
        p = next;
    }
}

// 检查 sheetName 是否被 workbook.xml 的 definedName 或任一工作表公式引用；
// 返回错误文本（空 = 未被引用）。refErrText 为命中时的提示（改名/删除各用各的文案）；
// skipLocalSheetId/skipSheetRel 用于删除：跳过被删表自己的局部名称与 sheet 公式
//（完整相对路径，避免不同目录下同名 sheetN.xml 误跳过）。
// 读取失败按错误返回（宁可不改表）。
static std::string checkSheetNameReferenced(const std::wstring& tmpDirW,
                                            const std::string& workbookXml,
                                            const std::string& sheetName,
                                            const std::string& refErrText,
                                            int skipLocalSheetId = -1,
                                            const std::string& skipSheetRel = "") {
    static const char* kRefTags[] = { "f", "formula", "formula1", "formula2",
                                      "calculatedColumnFormula", "totalsRowFormula" };
    std::vector<std::string> texts;
    collectDefinedNameTexts(workbookXml, skipLocalSheetId, texts);
    for (const auto& t : texts)
        if (formulaReferencesSheet(t, sheetName))
            return refErrText;

    WIN32_FIND_DATAW fd{};
    HANDLE h = FindFirstFileW((tmpDirW + L"\\xl\\worksheets\\*.xml").c_str(), &fd);
    if (h == INVALID_HANDLE_VALUE) return "";
    do {
        if (fd.dwFileAttributes & FILE_ATTRIBUTE_DIRECTORY) continue;
        if (!skipSheetRel.empty()
            && "xl\\worksheets\\" + wstringToUtf8(fd.cFileName) == skipSheetRel)
            continue;
        std::string xml;
        if (!readFileUtf8(tmpDirW + L"\\xl\\worksheets\\" + fd.cFileName, xml)) {
            FindClose(h);
            return "读取工作表 XML 失败，已取消操作: " + wstringToUtf8(fd.cFileName);
        }
        texts.clear();
        for (const char* tag : kRefTags) collectElementTexts(xml, tag, texts);
        for (const auto& t : texts) {
            if (formulaReferencesSheet(t, sheetName)) {
                FindClose(h);
                return refErrText;
            }
        }
    } while (FindNextFileW(h, &fd));
    FindClose(h);
    return "";
}

// 读取 xl/sharedStrings.xml（把 A 列共享字符串还原成文本，用于按关键列匹配原行）；失败返回 false
static bool readSharedStrings(const std::wstring& tmpDirW, std::vector<std::string>& shared) {
    shared.clear();
    std::string xml;
    if (!readFileUtf8(tmpDirW + L"\\xl\\sharedStrings.xml", xml)) return false;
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
        if (soe == std::string::npos) break;
        if (soe > so && xml[soe - 1] == '/') { // 自闭合 <si/>
            shared.push_back(std::string());
            p = soe + 1;
            continue;
        }
        size_t sc = xml.find("</si>", soe);
        if (sc == std::string::npos) break;
        std::string si = xml.substr(soe + 1, sc - soe - 1);
        // 注音 <rPh> 内文本不属于正文
        size_t rpp = 0;
        while ((rpp = si.find("<rPh", rpp)) != std::string::npos) {
            size_t rpe = si.find("</rPh>", rpp);
            if (rpe == std::string::npos) {
                size_t e = si.find('>', rpp);
                if (e == std::string::npos) break;
                si.erase(rpp, e - rpp + 1);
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
            text += xmlDecodeText(si.substr(toe + 1, tc - toe - 1));
            tp = tc + 4;
        }
        shared.push_back(text);
        p = sc + 5;
    }
    return true;
}

// 取单元格文本（共享字符串/内联字符串/普通值），用于按 A 列匹配原行
static std::string cellTextOf(const std::string& cellXml, const std::vector<std::string>& shared) {
    std::string type = attrOf(cellXml, "t");
    if (type == "s") {
        auto vp = cellXml.find("<v>");
        if (vp == std::string::npos) return {};
        auto ve = cellXml.find("</v>", vp);
        if (ve == std::string::npos) return {};
        try {
            int idx = std::stoi(cellXml.substr(vp + 3, ve - vp - 3));
            if (idx >= 0 && idx < (int)shared.size()) return trimCopy(shared[idx]);
        } catch (...) {}
        return {};
    }
    if (type == "inlineStr") {
        auto ip = cellXml.find("<is>");
        if (ip == std::string::npos) return {};
        auto tp = cellXml.find("<t", ip);
        if (tp == std::string::npos) return {};
        auto toe = cellXml.find('>', tp);
        if (toe == std::string::npos) return {};
        if (toe > tp && cellXml[toe - 1] == '/') return {};
        auto tc = cellXml.find("</t>", toe);
        if (tc == std::string::npos) return {};
        return trimCopy(xmlDecodeText(cellXml.substr(toe + 1, tc - toe - 1)));
    }
    auto vp = cellXml.find("<v>");
    if (vp == std::string::npos) return {};
    auto ve = cellXml.find("</v>", vp);
    if (ve == std::string::npos) return {};
    return trimCopy(xmlDecodeText(cellXml.substr(vp + 3, ve - vp - 3)));
}

// 审计修复2：字符串是否以指定后缀结尾（块列表夹层行 块名_Start/_End 判断用）
static bool endsWithText(const std::string& s, const std::string& suffix) {
    return s.size() >= suffix.size() &&
           s.compare(s.size() - suffix.size(), suffix.size(), suffix) == 0;
}

// 审计修复2：复制 8 列以外单元格到新行时重写 r 属性的行号（J3 -> J10），
// 否则 <row r="10"> 内会出现 <c r="J3"> 跨行引用，Excel 可能报文件损坏
static std::string rewriteCellRowRef(const std::string& cellXml, int newRow) {
    size_t p = cellXml.find(" r=\"");
    if (p == std::string::npos) return cellXml;
    size_t vs = p + 4; // 跳过 ' r="'
    size_t ve = cellXml.find('"', vs);
    if (ve == std::string::npos) return cellXml;
    size_t letters = vs;
    while (letters < ve && std::isalpha((unsigned char)cellXml[letters])) ++letters;
    if (letters == vs || letters == ve) return cellXml;
    std::string out = cellXml;
    out.replace(letters, ve - letters, std::to_string(newRow));
    return out;
}

// 审计修复2：复制到新行时，把公式里指向源行自身（行相对，如 $C3）的引用改到目标行，
// 与 Excel 复制公式的相对引用规则一致；绝对行（$C$3）、跨表引用、字符串字面量不动
static std::string rewriteFormulaSelfRefs(const std::string& f, int srcRow, int dstRow) {
    if (srcRow == dstRow) return f;
    std::string out;
    out.reserve(f.size() + 8);
    bool inStr = false;
    size_t i = 0;
    while (i < f.size()) {
        if (f.compare(i, 6, "&quot;") == 0) { // XML 转义的双引号 = 公式字符串边界
            inStr = !inStr;
            out += "&quot;";
            i += 6;
            continue;
        }
        if (f[i] == '"') { // <f> 文本里的引号（XML 文本内容无需转义）
            inStr = !inStr;
            out += f[i++];
            continue;
        }
        if (inStr) { out += f[i++]; continue; }
        // 引用形态：[列字母][行号]，列/行可带 '$'；只改「行相对且行号等于源行」的引用
        size_t p = i;
        bool dollarCol = false;
        if (p < f.size() && f[p] == '$') { dollarCol = true; ++p; }
        bool prevOk = (i == 0) || !(std::isalnum((unsigned char)f[i - 1]) ||
                                     f[i - 1] == '_' || f[i - 1] == '.');
        size_t colBegin = p;
        while (p < f.size() && std::isalpha((unsigned char)f[p]) && p - colBegin < 3) ++p;
        if (prevOk && p > colBegin) {
            bool dollarRow = false;
            size_t q = p;
            if (q < f.size() && f[q] == '$') { dollarRow = true; ++q; }
            size_t numBegin = q;
            while (q < f.size() && std::isdigit((unsigned char)f[q]) && q - numBegin < 7) ++q;
            bool nextOk = (q == f.size()) || !(std::isalnum((unsigned char)f[q]) || f[q] == '_');
            // 函数名（LOG10( 等）不是引用；跨表引用（Sheet1!A1）也不改
            bool funcLike = (q < f.size() && f[q] == '(' && !dollarCol && !dollarRow);
            bool crossSheet = (i > 0 && f[i - 1] == '!');
            if (q > numBegin && nextOk && !funcLike && !crossSheet) {
                int row = -1;
                try { row = std::stoi(f.substr(numBegin, q - numBegin)); } catch (...) { row = -1; }
                if (row == srcRow && !dollarRow) {
                    out.append(f, i, numBegin - i); // 前缀（$ + 列字母）
                    out += std::to_string(dstRow);
                } else if (!dollarRow) {
                    // 公式里还有指向别行的相对引用（区域引用等）：保守不改整条公式，
                    // 避免只改一部分行号造成更难发现的引用错误
                    return f;
                } else {
                    out.append(f, i, q - i);
                }
                i = q;
                continue;
            }
        }
        out += f[i++];
    }
    return out;
}

// 审计修复2：改写单元格内公式的自引用行号；返回是否改动了公式
static bool rewriteFormulaInCell(std::string& cellXml, int srcRow, int dstRow) {
    if (srcRow == dstRow) return false;
    // 共享公式组按相对偏移计算，且从属单元格没有公式文本：不改写，避免破坏 si 组
    if (cellXml.find("t=\"shared\"") != std::string::npos) return false;
    size_t fp = cellXml.find("<f");
    if (fp == std::string::npos) return false;
    size_t fe = cellXml.find('>', fp);
    if (fe == std::string::npos) return false;
    if (fe > fp && cellXml[fe - 1] == '/') return false; // <f/>
    size_t fc = cellXml.find("</f>", fe);
    if (fc == std::string::npos) return false;
    std::string formula = cellXml.substr(fe + 1, fc - fe - 1);
    std::string rewritten = rewriteFormulaSelfRefs(formula, srcRow, dstRow);
    if (rewritten == formula) return false;
    cellXml.replace(fe + 1, fc - fe - 1, rewritten);
    return true;
}

// 审计修复2：复制 8 列以外单元格到新行：重写 r 行号；公式本行引用跟着改，旧缓存值去掉等重算
static std::string cloneExtCell(const std::string& cellXml, int srcRow, int dstRow) {
    std::string out = rewriteCellRowRef(cellXml, dstRow);
    if (srcRow == dstRow) return out;
    bool hadFormula = out.find("<f") != std::string::npos;
    bool changed = rewriteFormulaInCell(out, srcRow, dstRow);
    if (hadFormula && changed) {
        size_t vp = out.find("<v>");
        if (vp != std::string::npos) {
            size_t ve = out.find("</v>", vp);
            if (ve != std::string::npos) out.erase(vp, ve - vp + 4);
        }
    }
    return out;
}

// 审计修复2：清理旧数据行时保留 A~H 公式会连旧缓存值一起留下（删除的步骤从缓存值复活），
// 这里去掉 <v> 缓存，由 Excel 打开时重算
static std::string stripCachedValue(const std::string& cellXml) {
    std::string out = cellXml;
    size_t vp = out.find("<v>");
    if (vp == std::string::npos) return out;
    size_t ve = out.find("</v>", vp);
    if (ve == std::string::npos) return out;
    out.erase(vp, ve - vp + 4);
    return out;
}

// 生成新 sheetData：A~H 列写新值（inlineStr，保留原单元格样式 s）；
// 行属性（行高 ht 等）与 8 列以外内容按「A 列关键列」匹配到原行，行顺序变化时不跟错步骤。
// 块列表：块内 ID 跨块重复，按块名划分区间、块内单独匹配（审计修复2）。
// 审计修复：原实现按下标映射物理行，上移/下移/插入/删除后 I 列以后内容与行样式会错位
static std::string buildRows(const std::vector<std::vector<std::string>>& rows,
                             const std::map<int, OrigRow>& orig,
                             const std::vector<std::string>& shared) {
    std::string out;
    // 审计修复2：块列表（夹层格式：块名_Start … 块名_End）里每个块的步骤 ID 都从 S001 起，
    // 全表「ID→行」映射会把第 2+ 块的行全指到第 1 块；改为按块名划分区间、块内单独匹配，
    // 块外（普通任务表）才用全表映射。
    struct OrigBlock {
        int startRow = 0;
        int endRow = 0;
        std::vector<int> dataRows;              // 块内数据行物理行号（升序）
        std::map<std::string, int> ids;         // 块内 ID → 物理行号
    };
    std::map<std::string, OrigBlock> origBlocks; // 块名 → 块
    std::map<std::string, int> boundaryToRow;    // 完整边界文本（块名_Start/_End）→ 行号
    std::map<std::string, int> idToRow;          // 块外行 ID → 物理行号（重名取第一行）
    {
        OrigBlock* cur = nullptr;
        for (const auto& o : orig) {
            auto ac = o.second.cells.find(0);
            if (ac == o.second.cells.end()) continue;
            std::string id = cellTextOf(ac->second, shared);
            if (endsWithText(id, "_Start")) {
                cur = &origBlocks[id.substr(0, id.size() - 6)];
                cur->startRow = o.first;
                boundaryToRow[id] = o.first;
            } else if (endsWithText(id, "_End")) {
                auto it = origBlocks.find(id.substr(0, id.size() - 4));
                if (it != origBlocks.end()) it->second.endRow = o.first;
                boundaryToRow[id] = o.first;
                cur = nullptr;
            } else if (!id.empty()) {
                if (cur) {
                    cur->dataRows.push_back(o.first);
                    cur->ids.emplace(id, o.first);
                } else {
                    idToRow.emplace(id, o.first);
                }
            }
        }
    }
    std::set<int> usedRows;
    std::string curBlockName; // 当前 rows 正处于哪个块（空 = 块外）
    size_t curBlockData = 0;  // 当前块内第几个数据行（0 基，匹配不到 ID 时按块内序号回退）
    for (size_t r = 0; r < rows.size(); ++r) {
        int rnum = (int)r + 1;
        const std::pair<const int, OrigRow>* src = nullptr;
        std::string key = rows[r].empty() ? std::string() : trimCopy(rows[r][0]);
        auto findRow = [&](int rn) -> const std::pair<const int, OrigRow>* {
            auto it = orig.find(rn);
            return it == orig.end() ? nullptr : &*it;
        };
        if (!key.empty()) {
            if (endsWithText(key, "_Start")) {
                curBlockName = key.substr(0, key.size() - 6);
                curBlockData = 0;
                auto b = boundaryToRow.find(key);
                if (b != boundaryToRow.end()) src = findRow(b->second);
                if (!src) {
                    auto ob = origBlocks.find(curBlockName);
                    if (ob != origBlocks.end()) src = findRow(ob->second.startRow);
                }
            } else if (endsWithText(key, "_End")) {
                std::string bname = key.substr(0, key.size() - 4);
                auto b = boundaryToRow.find(key);
                if (b != boundaryToRow.end()) src = findRow(b->second);
                if (!src) {
                    auto ob = origBlocks.find(bname);
                    if (ob != origBlocks.end()) src = findRow(ob->second.endRow);
                }
                curBlockName.clear();
                curBlockData = 0;
            } else if (!curBlockName.empty()) {
                auto ob = origBlocks.find(curBlockName);
                if (ob != origBlocks.end()) {
                    auto m = ob->second.ids.find(key);
                    if (m != ob->second.ids.end()) src = findRow(m->second);
                    // 块内新行/找不到 ID：退回块内同序号数据行，不能退回全表下标（会落到别的块）
                    if (!src && curBlockData < ob->second.dataRows.size())
                        src = findRow(ob->second.dataRows[curBlockData]);
                }
                ++curBlockData;
            } else {
                auto m = idToRow.find(key);
                if (m != idToRow.end()) src = findRow(m->second);
            }
        }
        if (!src) { // 匹配不到（新增行/空 ID）：按现有规则回退到同下标物理行
            src = findRow(rnum);
            if (!src && r == 0) src = findRow(1);
        }
        std::string rowTag;
        std::map<int, std::string> origCells;
        int srcRow = 0;
        if (src) {
            rowTag = src->second.attrs;
            origCells = src->second.cells;
            srcRow = src->first;
            usedRows.insert(src->first);
        }
        // 行标签：保留原属性（ht/customHeight 等），重写 r 与 spans
        auto replAttr = [&](const char* name, const std::string& val) {
            std::string attrKey = std::string(" ") + name + "=\"";
            size_t a = rowTag.find(attrKey);
            if (a != std::string::npos) {
                size_t b = rowTag.find('"', a + attrKey.size());
                if (b != std::string::npos)
                    rowTag.replace(a, b - a + 1, attrKey + val + "\"");
            } else {
                // 注意末尾加空格：防止拼成 <row spans="1:8"r="5"> 非法 XML
                rowTag = "<row " + std::string(name) + "=\"" + val + "\" " + rowTag.substr(5);
            }
        };
        if (rowTag.empty()) {
            rowTag = "<row r=\"" + std::to_string(rnum) + "\" ht=\"20\" customHeight=\"1\">";
        } else {
            // 自闭合空行 → 打开
            if (rowTag.size() >= 2 && rowTag[rowTag.size() - 2] == '/')
                rowTag[rowTag.size() - 2] = ' ';
            replAttr("r", std::to_string(rnum));
            replAttr("spans", "1:" + std::to_string((int)rows[r].size()));
        }
        out += rowTag;
        for (size_t c = 0; c < rows[r].size(); ++c) {
            if (rows[r][c].empty()) continue; // 空单元格省略
            std::string ref = colName((int)c) + std::to_string(rnum);
            std::string sAttr;
            auto oc = origCells.find((int)c);
            if (oc != origCells.end()) {
                auto sp = oc->second.find(" s=\"");
                if (sp != std::string::npos) {
                    auto e = oc->second.find('"', sp + 4);
                    if (e != std::string::npos) sAttr = oc->second.substr(sp, e - sp + 1);
                }
            }
            out += "<c r=\"" + ref + "\"" + sAttr + " t=\"inlineStr\"><is><t xml:space=\"preserve\">"
                 + xmlEscape(rows[r][c]) + "</t></is></c>";
        }
        // 8 列以外的原有单元格复制到新行：重写单元格行号与公式本行引用（不能逐字复制，
        // 否则 <row r="10"> 内出现 <c r="J3">，块列表第 2+ 块必现）
        for (auto& oc : origCells)
            if (oc.first >= (int)rows[r].size())
                out += cloneExtCell(oc.second, srcRow, rnum);
        out += "</row>";
    }
    // 新数据没有覆盖到的原行（行号超出新数据区）：A 列为空 = 说明/公式行，整行保留；
    // A 列有值 = 旧数据行，只清 A~H 的旧值，保留行标签样式、A~H 公式（去缓存值）与 8 列以后内容。
    // 审计修复2：数据行判定只以 A 列（步骤 ID）是否有值为准，不再因 J/K 等扩展列有公式而整行保留，
    // 否则收缩行数（删任意一行）后旧数据行会带着 A~H 旧值复活、最后一步重复执行。
    for (const auto& o : orig) {
        if (usedRows.count(o.first)) continue;
        if (o.first <= (int)rows.size()) continue; // 该物理行已被新数据占用
        bool hasData = false, aEmpty = true;
        for (const auto& c : o.second.cells) {
            const std::string& cx = c.second;
            if (c.first >= 8) continue;
            if (c.first == 0) {
                // A 列为空 = 说明行；但共享字符串表不可用时不能据此判断，
                // 否则旧数据行会被当成说明行保留（删除的步骤复活）
                if (!cellTextOf(cx, shared).empty()) aEmpty = false;
                else if (attrOf(cx, "t") == "s" && shared.empty()) aEmpty = false;
            }
            if (cx.find("<is>") != std::string::npos) { hasData = true; continue; }
            auto vp = cx.find("<v>");
            if (vp != std::string::npos) {
                auto ve = cx.find("</v>", vp);
                // <v/>（公式空缓存）或 <v></v> 不算有值
                if (ve != std::string::npos && ve > vp + 3) hasData = true;
            }
        }
        if (aEmpty || !hasData) {
            out += o.second.full; // 说明行/空模板行原样保留（含 J/K 公式）
            continue;
        }
        // 旧数据行：只清 A~H 的旧值（保留行标签样式、A~H 公式单元格、8 列以后内容）
        std::string rowTag = o.second.attrs;
        if (rowTag.size() >= 2 && rowTag[rowTag.size() - 2] == '/') {
            out += rowTag; // 原自闭合行照抄
            continue;
        }
        out += rowTag;
        for (const auto& c : o.second.cells) {
            if (c.first >= 8)
                out += c.second;
            // A~H 公式保留公式本身，但去掉旧缓存值（否则旧值仍会显示/被读回）
            else if (c.second.find("<f") != std::string::npos)
                out += stripCachedValue(c.second);
        }
        out += "</row>";
    }
    return out;
}

// 在 xlsx 临时解包目录里定位 sheet 文件（空名 = 第一个），返回相对路径（如 xl/worksheets/sheet1.xml）
// 审计修复：删除无人读取的 first 出参
// trimTrailing=true 时表名忽略尾空格（模板查找用；与 Excel 侧 .Trim() 约定一致）
static std::string locateSheet(const std::wstring& tmpDirW, const std::string& sheetName,
                               bool trimTrailing = false) {
    std::string workbook;
    if (!readFileUtf8(tmpDirW + L"\\xl\\workbook.xml", workbook)) return {};
    if (workbook.empty()) return {};
    std::string want = trimTrailing ? trimTrailingSpacesCopy(sheetName) : sheetName;
    std::string rid;
    size_t p = 0;
    while (true) {
        std::string tag = findTag(workbook, "sheet", p);
        if (tag.empty()) break;
        p += tag.size();
        std::string name = xmlDecodeText(attrOf(tag, "name"));
        if (trimTrailing) name = trimTrailingSpacesCopy(name);
        std::string curRid = attrOf(tag, "r:id");
        if (curRid.empty()) curRid = attrOf(tag, "id");
        if (curRid.empty()) continue; // <sheets> 容器等没有 r:id 的标签跳过
        if (sheetName.empty()) {
            rid = curRid;   // 第一个工作表
            break;
        }
        if (name == want) { rid = curRid; break; }
    }
    if (rid.empty()) return {};
    std::string rels;
    if (!readFileUtf8(tmpDirW + L"\\xl\\_rels\\workbook.xml.rels", rels)) return {};
    std::string sheetFile;
    p = 0;
    while (true) {
        std::string tag = findTag(rels, "Relationship", p);
        if (tag.empty()) break;
        p += tag.size();
        if (attrOf(tag, "Id") == rid) {
            sheetFile = attrOf(tag, "Target");
            break;
        }
    }
    if (sheetFile.empty()) return {};
    if (!sheetFile.empty() && sheetFile[0] == '/') sheetFile.erase(0, 1);
    std::string rel = sheetFile;
    std::replace(rel.begin(), rel.end(), '/', '\\');
    if (rel.rfind("xl\\", 0) != 0) rel = "xl\\" + rel;
    return rel;
}

// 删除自闭合元素（如 <drawing r:id="rId1"/>）；不存在则不变
static void eraseSelfClosingElement(std::string& xml, const std::string& tagName) {
    std::string open = "<" + tagName;
    size_t p = 0;
    while ((p = xml.find(open, p)) != std::string::npos) {
        char nb = (p + open.size() < xml.size()) ? xml[p + open.size()] : '\0';
        if (!(nb == ' ' || nb == '\t' || nb == '\r' || nb == '\n' || nb == '/')) {
            p += open.size();
            continue;
        }
        size_t e = xml.find('>', p);
        if (e == std::string::npos) return;
        if (e == p || xml[e - 1] != '/') { p = e + 1; continue; } // 非自闭合，交给 paired 版本
        xml.erase(p, e - p + 1);
    }
}

// 删除整对元素（如 <tableParts>…</tableParts>）；不存在则不变
static void erasePairedElement(std::string& xml, const std::string& tagName) {
    std::string open = "<" + tagName;
    std::string close = "</" + tagName + ">";
    size_t p = 0;
    while ((p = xml.find(open, p)) != std::string::npos) {
        char nb = (p + open.size() < xml.size()) ? xml[p + open.size()] : '\0';
        if (!(nb == ' ' || nb == '>' || nb == '\t' || nb == '\r' || nb == '\n')) {
            p += open.size();
            continue;
        }
        size_t e = xml.find('>', p);
        if (e == std::string::npos) return;
        if (e > p && xml[e - 1] == '/') { xml.erase(p, e - p + 1); continue; } // 自闭合
        size_t c = xml.find(close, e);
        if (c == std::string::npos) return;
        xml.erase(p, c + close.size() - p);
    }
}

// 清除模板 sheetView 的 tabSelected 标记：复制出的新表若与模板表同时处于选中状态，
// Excel 会把两个页签成组，编辑新表会同步写进模板表（静默污染数据）
static void clearTabSelected(std::string& xml) {
    const std::string key = "tabSelected";
    size_t p = 0;
    while ((p = xml.find(key, p)) != std::string::npos) {
        size_t v = p + key.size();
        while (v < xml.size() && std::isspace((unsigned char)xml[v])) ++v;
        if (v >= xml.size() || xml[v] != '=') { p = v; continue; }
        ++v;
        while (v < xml.size() && std::isspace((unsigned char)xml[v])) ++v;
        if (v >= xml.size() || (xml[v] != '"' && xml[v] != '\'')) { p = v; continue; }
        char quote = xml[v];
        size_t vs = v + 1;
        size_t ve = xml.find(quote, vs);
        if (ve == std::string::npos) return;
        if (ve > vs) xml.replace(vs, ve - vs, "0");
        p = vs + 1;
    }
}

// workbook.xml 的 <sheets> 中按表名取序号（0 基）；找不到返回 -1
// trimTrailing=true 时去表名尾空格比较（定位表必须精确比较，否则会把
// 「块列表 」误判成已存在而不注册新表）
static int sheetIndexByName(const std::string& wb, const std::string& name,
                            bool trimTrailing = false) {
    size_t shOpen = wb.find("<sheets");
    size_t shClose = wb.find("</sheets>");
    if (shOpen == std::string::npos || shClose == std::string::npos || shClose < shOpen) return -1;
    std::string body = wb.substr(shOpen, shClose - shOpen);
    int idx = 0;
    size_t p = 0;
    while (true) {
        size_t s = body.find("<sheet", p);
        if (s == std::string::npos) return -1;
        char nb = (s + 6 < body.size()) ? body[s + 6] : '\0';
        if (!(nb == ' ' || nb == '>' || nb == '/' || nb == '\t' || nb == '\r' || nb == '\n')) {
            p = s + 6;
            continue;
        }
        size_t e = body.find('>', s);
        if (e == std::string::npos) return -1;
        std::string nm = xmlDecodeText(attrOf(body.substr(s, e - s + 1), "name"));
        if (trimTrailing)
            while (!nm.empty() && nm.back() == ' ') nm.pop_back();
        if (nm == name) return idx;
        ++idx;
        p = e + 1;
    }
}

// 审计修复：插入/移动工作表后修正 definedName 的 localSheetId，
// 否则局部名称（打印区域/筛选等）会指向另一张表
static void remapLocalSheetIds(std::string& wb, const std::function<int(int)>& mapOld) {
    std::string key = "localSheetId=\"";
    size_t p = 0;
    while ((p = wb.find(key, p)) != std::string::npos) {
        size_t v = p + key.size();
        size_t e = wb.find('"', v);
        if (e == std::string::npos) return;
        try {
            int oldId = std::stoi(wb.substr(v, e - v));
            int newId = mapOld(oldId);
            if (newId != oldId) {
                std::string rep = std::to_string(newId);
                wb.replace(v, e - v, rep);
                p = v + rep.size();
                continue;
            }
        } catch (...) {}
        p = e + 1;
    }
}

// 删除工作表前：移除 localSheetId 指向被删表的 definedName（其作用表已不存在），
// 再把大于被删索引的 localSheetId 减 1，避免局部名称（打印区域/筛选等）指向错表
static void adjustLocalSheetIdsForDelete(std::string& wb, int delIdx) {
    size_t p = 0;
    while (true) {
        std::string tag = findTag(wb, "definedName", p);
        if (tag.empty()) break;
        size_t s = wb.find(tag, p);
        if (s == std::string::npos) break;
        size_t e = wb.find('>', s);
        if (e == std::string::npos) break;
        size_t end = e + 1;
        if (!(tag.size() >= 2 && tag[tag.size() - 2] == '/')) {
            size_t c = wb.find("</definedName>", e);
            if (c == std::string::npos) break;
            end = c + std::string("</definedName>").size();
        }
        bool drop = false;
        std::string sid = attrOf(tag, "localSheetId");
        if (!sid.empty()) {
            try { drop = std::stoi(sid) == delIdx; } catch (...) {}
        }
        if (drop) {
            wb.erase(s, end - s);
            p = s; // 删除后从原位置继续扫，防止跳过紧邻的标签
        } else {
            p = end;
        }
    }
    remapLocalSheetIds(wb, [delIdx](int old) { return old > delIdx ? old - 1 : old; });
}

// 删除工作表后修正 workbookView 的 activeTab / firstSheet：
// 删当前活动表时让 Excel 落到相邻可见表，避免 activeTab 指向隐藏页或越界
static void adjustWorkbookViewAfterDelete(std::string& wb, int delIdx, int newCount) {
    std::vector<int> visible; // 删除后的可见表索引
    {
        size_t p = 0;
        int idx = 0;
        while (true) {
            std::string tag = findTag(wb, "sheet", p);
            if (tag.empty()) break;
            size_t s = wb.find(tag, p);
            if (s == std::string::npos) break;
            p = s + tag.size();
            std::string state = attrOf(tag, "state");
            if (state.empty() || state == "visible") visible.push_back(idx);
            ++idx;
        }
    }
    if (visible.empty()) visible.push_back(0); // 理论不可达（至少留一张表）；兜底防越界

    size_t pos = 0;
    while ((pos = wb.find("<workbookView", pos)) != std::string::npos) {
        size_t end = wb.find('>', pos);
        if (end == std::string::npos) break;
        std::string tag = wb.substr(pos, end - pos + 1);
        std::string newTag = tag;
        auto fixIndex = [&](const char* attrName, bool active) {
            std::string key = std::string(attrName) + "=\"";
            size_t a = newTag.find(key);
            if (a == std::string::npos) return;
            size_t vs = a + key.size();
            size_t ve = newTag.find('"', vs);
            if (ve == std::string::npos) return;
            int old = 0;
            try { old = std::stoi(newTag.substr(vs, ve - vs)); } catch (...) { return; }
            int val = old;
            if (active) {
                if (old > delIdx) {
                    val = old - 1;
                } else if (old == delIdx) {
                    // 原活动表被删：优先取落到原位置的下一张可见表，否则取左侧最近的可见表
                    val = visible.front();
                    for (int v : visible)
                        if (v <= delIdx) val = v;
                    for (int v : visible)
                        if (v >= delIdx) { val = v; break; }
                }
            } else {
                if (old > delIdx) val = old - 1;
                if (val >= newCount) val = newCount - 1;
                if (val < 0) val = 0;
            }
            newTag.replace(vs, ve - vs, std::to_string(val));
        };
        fixIndex("activeTab", true);
        fixIndex("firstSheet", false);
        if (newTag != tag) {
            wb.replace(pos, tag.size(), newTag);
            pos += newTag.size();
        } else {
            pos = end + 1;
        }
    }
}

// 从 workbook.xml.rels 删除 Id=rid 的关系；成功输出 Target；找不到返回 false
static bool removeRelationshipById(std::string& rels, const std::string& rid,
                                   std::string& target, std::string& err) {
    size_t p = 0;
    while (true) {
        std::string tag = findTag(rels, "Relationship", p);
        if (tag.empty()) break;
        size_t s = rels.find(tag, p);
        if (s == std::string::npos) break;
        p = s + tag.size();
        if (attrOf(tag, "Id") != rid) continue;
        target = attrOf(tag, "Target");
        rels.erase(s, tag.size());
        return true;
    }
    err = "workbook.xml.rels 结构异常（找不到工作表关系）";
    return false;
}

// 从 [Content_Types].xml 删除 PartName=partName 的 Override；返回是否真的删除
static bool removeContentTypeOverride(std::string& ct, const std::string& partName) {
    size_t p = 0;
    while (true) {
        std::string tag = findTag(ct, "Override", p);
        if (tag.empty()) return false;
        size_t s = ct.find(tag, p);
        if (s == std::string::npos) return false;
        p = s + tag.size();
        if (attrOf(tag, "PartName") == partName) {
            ct.erase(s, tag.size());
            return true;
        }
    }
}

// 复制 templateName 工作表结构作为 newName 新表模板：
// 重点（用户要求）：保留表头行 1 原样；行 2 及以下的**行保留（模板行/样式/公式结构都在），只清空 A~H 数据内容**
// （保留 J 列参数提示公式等 8 列以外内容）；列宽/样式/验证/下拉一并继承。
// 注册 workbook.xml / rels / contentTypes；insertAfterTemplate=true 时插到模板表标签之后（块列表旧行为），
// false 时追加到 <sheets> 末尾（新增方案表）；返回新 sheet 的反斜杠相对路径；失败返回空串。
static std::string createSheetFromTemplate(const std::wstring& tmpDirW,
                                           const std::string& templateName,
                                           const std::string& newName,
                                           bool insertAfterTemplate) {
    // 表名比较沿用项目约定：忽略尾空格（模板表名常带尾空格）
    std::string templateTrim = trimTrailingSpacesCopy(templateName);
    std::string newTrim = trimTrailingSpacesCopy(newName);
    if (templateTrim.empty() || newTrim.empty()) return "";
    std::string srcRel = locateSheet(tmpDirW, templateTrim, true);
    if (srcRel.empty()) return "";
    std::string xml;
    if (!readFileUtf8(tmpDirW + L"\\" + utf8ToWstring(srcRel), xml)) return "";
    if (xml.empty()) return "";

    // 模板表若当前是选中页签，复制后新表也带 tabSelected="1" → Excel 把两个页签成组，
    // 在新表输入会同步写进模板表（静默污染）：新表的选中标记统一清成 0
    clearTabSelected(xml);

    // 审计修复：模板 sheet 若带有关系部件（drawing/批注/表格/超链接等），
    // 只复制 sheet XML 会留下悬空 r:id，Excel 打开会报修复；
    // 新表不复制 rels，统一剥掉这些依赖关系的元素（表头/样式/数据验证仍保留）
    eraseSelfClosingElement(xml, "drawing");
    eraseSelfClosingElement(xml, "legacyDrawing");
    eraseSelfClosingElement(xml, "legacyDrawingHF");
    eraseSelfClosingElement(xml, "picture");
    erasePairedElement(xml, "tableParts");
    erasePairedElement(xml, "hyperlinks");
    erasePairedElement(xml, "oleObjects");
    erasePairedElement(xml, "controls");

    auto sd = xml.find("<sheetData");
    auto sde = xml.find("</sheetData>");
    if (sd == std::string::npos || sde == std::string::npos) return "";
    auto sde2 = xml.find(">", sd);
    if (sde2 == std::string::npos) return "";
    std::string inner = xml.substr(sde2 + 1, sde - sde2 - 1);

    // 逐行处理：行 1 保留原样；行 2+ 移除 A~H 单元格（清空数据），保留行标签与 8 列以外内容
    std::string newInner;
    {
        size_t p = 0;
        while (true) {
            auto ro = inner.find("<row", p);
            if (ro == std::string::npos) break;
            auto roe = inner.find(">", ro);
            if (roe == std::string::npos) break;
            std::string openTag = inner.substr(ro, roe - ro + 1);
            std::string rowNum = attrOf(openTag, "r");
            // 自闭合行：整行照抄
            if (openTag.size() >= 2 && openTag[openTag.size() - 2] == '/') {
                newInner += openTag;
                p = roe + 1;
                continue;
            }
            auto rc = inner.find("</row>", roe);
            if (rc == std::string::npos) break;
            std::string body = inner.substr(roe + 1, rc - roe - 1);
            newInner += openTag;
            if (rowNum == "1") {
                // 表头行原样保留全部单元格
                newInner += body;
            } else {
                // 行 2+：清空 A~H（只保留 8 列以外的单元格：J 列公式/说明等）
                size_t cp = 0;
                while (true) {
                    auto co = body.find("<c", cp);
                    if (co == std::string::npos) break;
                    auto coe = body.find(">", co);
                    if (coe == std::string::npos) break;
                    std::string ctag = body.substr(co, coe - co + 1);
                    std::string ref = attrOf(ctag, "r");
                    std::string letters;
                    for (char ch : ref) {
                        if (std::isalpha((unsigned char)ch)) letters += ch;
                        else break;
                    }
                    int col = colLetterToIndex(letters);
                    bool selfClose = (ctag.size() >= 2 && ctag[ctag.size() - 2] == '/');
                    // 审计修复：列引用无法识别时保守保留该单元格（宁可留旧值也不丢内容）
                    if (selfClose) {
                        if (col < 0 || col >= 8) newInner += ctag;
                        cp = coe + 1;
                    } else {
                        auto cc = body.find("</c>", coe);
                        if (cc == std::string::npos) break;
                        if (col < 0 || col >= 8) newInner += body.substr(co, cc - co + 4);
                        cp = cc + 4;
                    }
                }
            }
            newInner += "</row>";
            p = rc + 6;
        }
    }

    xml = xml.substr(0, sd) + "<sheetData>" + newInner + "</sheetData>"
        + xml.substr(sde + std::string("</sheetData>").size());

    // 新 sheet 编号：现有 sheetN.xml 最大编号 + 1
    int n = 0;
    {
        WIN32_FIND_DATAW fd;
        HANDLE h = FindFirstFileW((tmpDirW + L"\\xl\\worksheets\\sheet*.xml").c_str(), &fd);
        if (h != INVALID_HANDLE_VALUE) {
            do {
                std::wstring fn = fd.cFileName; // sheetN.xml
                if (fn.rfind(L"sheet", 0) == 0) {
                    int v = 0;
                    bool ok = false;
                    for (size_t i = 5; i < fn.size() && fn[i] >= L'0' && fn[i] <= L'9'; ++i) {
                        v = v * 10 + (fn[i] - L'0');
                        ok = true;
                    }
                    if (ok && v > n) n = v;
                }
            } while (FindNextFileW(h, &fd));
            FindClose(h);
        }
    }
    ++n;
    std::wstring newRel = L"xl\\worksheets\\sheet" + std::to_wstring(n) + L".xml";
    // 审计修复：检查写入结果，写失败不返回新表路径（否则后续会把块数据写进半截表）
    if (!writeFileUtf8(tmpDirW + L"\\" + newRel, xml)) return "";

    // 注册三件套：workbook.xml / rels / contentTypes
    std::string wb, rels;
    if (!readFileUtf8(tmpDirW + L"\\xl\\workbook.xml", wb)) return "";
    if (!readFileUtf8(tmpDirW + L"\\xl\\_rels\\workbook.xml.rels", rels)) return "";
    int maxSid = 0, maxRid = 0;
    {
        size_t p = 0;
        while (true) {
            std::string tag = findTag(wb, "sheet", p);
            if (tag.empty()) break;
            p += tag.size();
            std::string sid = attrOf(tag, "sheetId");
            if (!sid.empty()) {
                try { int v = std::stoi(sid); if (v > maxSid) maxSid = v; } catch (...) {}
            }
        }
        p = 0;
        while (true) {
            std::string tag = findTag(rels, "Relationship", p);
            if (tag.empty()) break;
            p += tag.size();
            std::string id = attrOf(tag, "Id");
            if (id.rfind("rId", 0) == 0) {
                try { int v = std::stoi(id.substr(3)); if (v > maxRid) maxRid = v; } catch (...) {}
            }
        }
    }
    ++maxSid;
    ++maxRid;
    std::string newRid = "rId" + std::to_string(maxRid);
    // 兼容 root 未声明 r 前缀的 workbook.xml（openpyxl 保存的文件会把 xmlns:r 写在每个 <sheet> 上）：
    // 新标签若不声明该前缀，r:id 会让整个 workbook.xml 变成非法 XML
    bool rootHasRPrefix = false;
    {
        size_t wo = wb.find("<workbook");
        size_t we = (wo == std::string::npos) ? std::string::npos : wb.find('>', wo);
        if (wo != std::string::npos && we != std::string::npos)
            rootHasRPrefix = wb.substr(wo, we - wo + 1).find("xmlns:r=") != std::string::npos;
    }
    std::string newTag = "<sheet ";
    if (!rootHasRPrefix)
        newTag += "xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\" ";
    newTag += "name=\"" + xmlEscape(newTrim) + "\" sheetId=\""
        + std::to_string(maxSid) + "\" r:id=\"" + newRid + "\"/>";
    // 审计修复：精确同名表已存在时拒绝新建（尾空格视为不同表名，保留旧「块列表 」自动新建行为；
    // 新增方案接口在调用前已按去尾空格规则查重）
    if (sheetIndexByName(wb, newTrim) >= 0) return "";
    {
        auto shOpen = wb.find("<sheets");
        auto shClose = wb.find("</sheets>");
        if (shOpen == std::string::npos || shClose == std::string::npos || shClose < shOpen)
            return ""; // 结构异常，宁可不写也不产出坏包
        size_t insertPos = std::string::npos;
        if (insertAfterTemplate) {
            // 块列表旧行为：插到模板表标签之后（在 <sheets> 容器内按完整标签匹配，防止插进属性值内部）
            size_t p = shOpen;
            while (true) {
                std::string tag = findTag(wb, "sheet", p);
                if (tag.empty()) break;
                size_t s = wb.find(tag, p);
                if (s == std::string::npos || s >= shClose) break;
                p = s + tag.size();
                if (trimTrailingSpacesCopy(xmlDecodeText(attrOf(tag, "name"))) == templateTrim) {
                    insertPos = p;
                    break;
                }
            }
        }
        if (insertPos == std::string::npos)
            insertPos = shClose; // 追加到末尾（也作为模板标签找不到时的兜底）
        wb.insert(insertPos, newTag);
        // 审计修复：插入新表后修正 definedName 的 localSheetId（原索引 >= 新表位置的整体 +1）
        int insertIdx = sheetIndexByName(wb, newTrim);
        if (insertIdx >= 0)
            remapLocalSheetIds(wb, [insertIdx](int old) {
                return old >= insertIdx ? old + 1 : old;
            });
    }
    {
        auto pos = rels.find("</Relationships>");
        if (pos == std::string::npos) return ""; // 结构异常，宁可不写也不产出坏包
        std::string relNew = "<Relationship Id=\"" + newRid + "\" "
            "Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/worksheet\" "
            "Target=\"worksheets/sheet" + std::to_string(n) + ".xml\"/>";
        rels.replace(pos, std::string("</Relationships>").size(), relNew + "</Relationships>");
    }
    // 审计修复：workbook/rels 写回检查，失败不返回成功
    if (!writeFileUtf8(tmpDirW + L"\\xl\\workbook.xml", wb)) return "";
    if (!writeFileUtf8(tmpDirW + L"\\xl\\_rels\\workbook.xml.rels", rels)) return "";
    std::string ct;
    if (!readFileUtf8(tmpDirW + L"\\[Content_Types].xml", ct)) return "";
    if (ct.find("sheet" + std::to_string(n) + ".xml") == std::string::npos) {
        auto pos = ct.find("</Types>");
        std::string ovNew = "<Override PartName=\"/xl/worksheets/sheet" + std::to_string(n)
            + ".xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.worksheet+xml\"/>";
        if (pos == std::string::npos) return "";
        ct.replace(pos, std::string("</Types>").size(), ovNew + "</Types>");
        if (!writeFileUtf8(tmpDirW + L"\\[Content_Types].xml", ct)) return "";
    }
    return wstringToUtf8(newRel);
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

// 审计修复：每次使用本进程独占的临时目录，避免多实例互删/串读；析构时只清自己的
static std::wstring makeUniqueTempDirPath(const wchar_t* tag) {
    wchar_t buf[MAX_PATH]{};
    DWORD n = GetTempPathW(MAX_PATH, buf);
    if (n == 0 || n >= MAX_PATH) return {};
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
            g_log.warn("保存表格: 临时目录清理失败（可手动删除）: " + wstringToUtf8(path));
    }
};
} // namespace

// 审计修复：同卷原子替换；跨卷先复制到目标同目录临时文件再替换，失败保留原表
static bool replaceFileAtomic(const std::wstring& src, const std::wstring& dst, std::string& err) {
    if (MoveFileExW(src.c_str(), dst.c_str(), MOVEFILE_REPLACE_EXISTING | MOVEFILE_WRITE_THROUGH))
        return true;
    DWORD e = GetLastError();
    if (e != ERROR_NOT_SAME_DEVICE) {
        err = "覆盖表格失败（" + winErrText(e) + "）";
        return false;
    }
    std::wstring sameVol = dirOfPath(dst) + L"\\.AutoX_move_"
        + std::to_wstring(GetCurrentProcessId()) + L"_" + std::to_wstring(GetTickCount64()) + L".tmp";
    if (!CopyFileW(src.c_str(), sameVol.c_str(), FALSE)) {
        err = "跨卷复制临时文件失败（" + winErrText(GetLastError()) + "）";
        return false;
    }
    if (!MoveFileExW(sameVol.c_str(), dst.c_str(), MOVEFILE_REPLACE_EXISTING | MOVEFILE_WRITE_THROUGH)) {
        err = "覆盖表格失败（" + winErrText(GetLastError()) + "）";
        DeleteFileW(sameVol.c_str());
        return false;
    }
    DeleteFileW(src.c_str());
    return true;
}

// 规范化 xlsx 路径并确认文件存在；成功返回空串，失败返回错误文本
static std::string resolveXlsxFile(const std::string& xlsxPath, std::wstring& xlsxFull) {
    xlsxFull = normalizeFullPath(utf8ToWstring(xlsxPath));
    if (xlsxFull.empty()) return "表格路径无法规范化: " + xlsxPath;
    if (GetFileAttributesW(xlsxFull.c_str()) == INVALID_FILE_ATTRIBUTES)
        return "找不到表格文件: " + xlsxPath;
    return "";
}

// 解包 xlsx 到本进程独占的临时目录；成功返回空串，失败返回错误文本
static std::string unpackXlsxToDir(const std::wstring& xlsxFull, const std::wstring& tmpDirW) {
    int rc = runAndWait(L"C:\\Windows\\System32\\tar.exe",
                        L"-xf \"" + xlsxFull + L"\" -C \"" + tmpDirW + L"\"");
    if (rc == kRunTimeoutCode) return "解包超时（表格过大或被安全软件拦截）";
    if (rc != 0) return "解包失败（tar 返回 " + std::to_string(rc) + "）";
    return "";
}

// 把临时目录重打包 stored zip → 原表同目录临时文件（保证同卷）→ 校验 → 原子替换。
// 成功返回空串；失败返回错误文本（原表不动，临时 zip 已清理）。
static std::string packAndReplaceXlsx(const std::wstring& tmpDirW, const std::wstring& xlsxFull) {
    std::wstring zipTmp = dirOfPath(xlsxFull) + L"\\.AutoX_tmp_"
        + std::to_wstring(GetCurrentProcessId()) + L"_" + std::to_wstring(GetTickCount64()) + L".zip";
    std::string packErr;
    if (!packZip(tmpDirW, zipTmp, packErr)) {
        DeleteFileW(zipTmp.c_str());
        return packErr;
    }
    if (fileSizeW(zipTmp) == 0) {
        DeleteFileW(zipTmp.c_str());
        return "打包结果为空，已中止（原表格未改动）";
    }
    // 审计修复：替换前校验生成的 zip 可正常打开，失败绝不碰原表
    int vrc = runAndWait(L"C:\\Windows\\System32\\tar.exe",
                         L"-tf \"" + zipTmp + L"\"", 120000, true);
    if (vrc != 0) {
        DeleteFileW(zipTmp.c_str());
        return vrc == kRunTimeoutCode ? "校验打包结果超时，已中止（原表格未改动）"
                                      : "校验打包结果失败（生成的 xlsx 无法打开），原表格未改动";
    }
    std::string repErr;
    if (!replaceFileAtomic(zipTmp, xlsxFull, repErr)) {
        DeleteFileW(zipTmp.c_str());
        return repErr;
    }
    return "";
}

// 删除 calcChain 部件（文件 + contentTypes Override + rels Relationship）：
// 行/表结构变化后旧计算链与内容不一致，Excel 打开可能报修复；删除后由 Excel 全量重算。
// 用 rfind("<Override") + find("/>") 精确锁定标签，不用 findTag 扫描循环（曾产生错位擦除）
static std::string removeCalcChainPart(const std::wstring& tmpDirW) {
    std::wstring ccPath = tmpDirW + L"\\xl\\calcChain.xml";
    if (GetFileAttributesW(ccPath.c_str()) == INVALID_FILE_ATTRIBUTES) return "";
    // 审计修复：删除/写回失败必须报错（否则 rels 指向缺失部件，Excel 报修复）
    if (!DeleteFileW(ccPath.c_str()))
        return "删除 calcChain.xml 失败（" + winErrText(GetLastError()) + "）";
    std::string ct;
    if (!readFileUtf8(tmpDirW + L"\\[Content_Types].xml", ct))
        return "读取 [Content_Types].xml 失败";
    {
        auto pos = ct.find("calcChain.xml");
        if (pos != std::string::npos) {
            auto s = ct.rfind("<Override", pos);
            auto e = ct.find("/>", pos);
            if (s != std::string::npos && e != std::string::npos)
                ct.erase(s, e - s + 2);
        }
    }
    if (!writeFileUtf8(tmpDirW + L"\\[Content_Types].xml", ct))
        return "写回 [Content_Types].xml 失败";
    std::string rels;
    if (!readFileUtf8(tmpDirW + L"\\xl\\_rels\\workbook.xml.rels", rels))
        return "读取 workbook.xml.rels 失败";
    {
        auto pos = rels.find("calcChain.xml");
        if (pos != std::string::npos) {
            auto s = rels.rfind("<Relationship", pos);
            auto e = rels.find("/>", pos);
            if (s != std::string::npos && e != std::string::npos)
                rels.erase(s, e - s + 2);
        }
    }
    if (!writeFileUtf8(tmpDirW + L"\\xl\\_rels\\workbook.xml.rels", rels))
        return "写回 workbook.xml.rels 失败";
    return "";
}

// 校验新工作表名（Excel 限制）：非空、<=31 个字符、不能含 : \ / ? * [ ] 与控制字符。
// 表名里的 & < > " 由 xmlEscape 转义，不算非法；调用前调用方已去掉尾空格。
static bool validateNewSheetName(const std::string& name, std::string& err) {
    if (name.empty()) {
        err = "工作表名不能为空";
        return false;
    }
    if (utf8ToWstring(name).size() > 31) {
        err = "工作表名超过 31 个字符（Excel 限制）: " + name;
        return false;
    }
    for (char ch : name) {
        unsigned char c = (unsigned char)ch;
        if (c < 0x20) {
            err = "工作表名含非法控制字符";
            return false;
        }
        if (std::string(":\\/?*[]").find(ch) != std::string::npos) {
            err = "工作表名不能包含 : \\ / ? * [ ] 之一: " + name;
            return false;
        }
    }
    return true;
}

// 替换标签里 name="..." 的属性值（value 需已 XML 转义）；标签缺该属性返回 false
static bool replaceAttrValue(std::string& tag, const std::string& name, const std::string& value) {
    std::string key = " " + name + "=\"";
    size_t p = tag.find(key);
    if (p == std::string::npos) return false;
    size_t vs = p + key.size();
    size_t ve = tag.find('"', vs);
    if (ve == std::string::npos) return false;
    tag.replace(vs, ve - vs, value);
    return true;
}

std::string xlsxWriteSheets(const std::string& xlsxPath,
    const std::vector<std::pair<std::string, std::vector<std::vector<std::string>>>>& sheets) {
    // 与读取（XlsxToCsv::convert）互斥：防止并发解包/覆盖把表格搞坏
    std::lock_guard<std::mutex> lock(g_xlsxIoMutex);

    // 审计修复：跨进程互斥，多实例同时写同一表格不会互相覆盖/读到脏部件
    CrossProcLock crossLock;
    if (!crossLock.acquire(120000))
        return "另一个 AutoX 实例正在读写表格（等待超时）";

    std::wstring xlsxFull;
    std::string pathErr = resolveXlsxFile(xlsxPath, xlsxFull);
    if (!pathErr.empty()) return pathErr;

    // 1) 解包到本进程独占的临时目录（析构时只清自己的）
    TempDirGuard tmpDir(makeUniqueTempDirPath(L"AutoX_xlsx_write"));
    if (!tmpDir.ok) return "创建临时目录失败（" + winErrText(GetLastError()) + "）";
    const std::wstring& tmpDirW = tmpDir.path;

    std::string unpackErr = unpackXlsxToDir(xlsxFull, tmpDirW);
    if (!unpackErr.empty()) return unpackErr;

    // 2) 逐个 sheet 重写 sheetData
    // 原行 A 列共享字符串只解析一次（按关键列匹配原行用）；失败用空表，匹配不到回退下标
    std::vector<std::string> shared;
    readSharedStrings(tmpDirW, shared);
    for (auto& sh : sheets) {
        std::string rel = locateSheet(tmpDirW, sh.first);
        // 块列表表不存在 → 复制任务列表结构新建（只留表头，行 2+ 清空）
        if (rel.empty() && sh.first == "块列表") {
            rel = createSheetFromTemplate(tmpDirW, "任务列表", "块列表", true);
            if (rel.empty()) return "新建块列表工作表失败（找不到任务列表模板）";
        }
        if (rel.empty()) return "找不到工作表 \"" + sh.first + "\"";
        std::wstring sheetPathW = tmpDirW + L"\\" + utf8ToWstring(rel);
        std::string xml;
        if (!readFileUtf8(sheetPathW, xml)) return "读取 sheet XML 失败: " + rel;
        if (xml.empty()) return "读取 sheet XML 失败: " + rel;
        auto sd = xml.find("<sheetData");
        auto sde = xml.find("</sheetData>");
        if (sd == std::string::npos || sde == std::string::npos || sde < sd)
            return "sheet XML 结构异常: " + rel;
        auto sdEnd = xml.find('>', sd);
        if (sdEnd == std::string::npos) return "sheet XML 结构异常: " + rel;
        // 原位更新：解析原 sheetData（行属性 + 单元格样式），新值写回时保留
        std::string sdInner = xml.substr(sdEnd + 1, sde - sdEnd - 1);
        std::map<int, OrigRow> orig = parseSheetData(sdInner);
        std::string head = xml.substr(0, sd);
        std::string tail = xml.substr(sde + std::string("</sheetData>").size()); // 从闭合标签之后开始
        std::string newXml = head + "<sheetData>" + buildRows(sh.second, orig, shared)
                           + "</sheetData>" + tail;
        // 写回（UTF-8 无 BOM）；审计修复：检查写入结果，失败不继续打包
        if (!writeFileUtf8(sheetPathW, newXml))
            return "写入 sheet 失败（文件被占用或磁盘已满）: " + rel;
    }

    // 2.8) calcChain 删除：单元格行重排后公式计算链与旧位置不一致，Excel 打开会报修复
    // 直接移除 calcChain（条目 + contentTypes Override + rels Relationship），Excel 打开时全量重算
    std::string ccErr = removeCalcChainPart(tmpDirW);
    if (!ccErr.empty()) return ccErr;

    // 3) 重打包 stored zip → 原表同目录临时文件（保证同卷）→ 校验 → 原子替换
    //    审计修复：不在 %TEMP% 打包（跨卷 MoveFileEx 会退化为复制+删除，中途失败会留下截断表）
    return packAndReplaceXlsx(tmpDirW, xlsxFull);
}

std::string xlsxAddSheetFromTemplate(const std::string& xlsxPath,
                                     const std::string& templateSheet,
                                     const std::string& newName) {
    // 与读取/保存互斥，防止并发解包/覆盖把表格搞坏（多实例用跨进程互斥）
    std::lock_guard<std::mutex> lock(g_xlsxIoMutex);
    CrossProcLock crossLock;
    if (!crossLock.acquire(120000))
        return "另一个 AutoX 实例正在读写表格（等待超时）";

    // 表名比较沿用项目约定：忽略尾空格；新表名写入前去尾空格（避免注册后按名找不到）
    std::string templateTrim = trimTrailingSpacesCopy(templateSheet);
    std::string newTrim = trimTrailingSpacesCopy(newName);
    if (templateTrim.empty()) return "模板工作表名不能为空";
    std::string nameErr;
    if (!validateNewSheetName(newTrim, nameErr)) return nameErr;

    std::wstring xlsxFull;
    std::string pathErr = resolveXlsxFile(xlsxPath, xlsxFull);
    if (!pathErr.empty()) return pathErr;

    TempDirGuard tmpDir(makeUniqueTempDirPath(L"AutoX_xlsx_addsheet"));
    if (!tmpDir.ok) return "创建临时目录失败（" + winErrText(GetLastError()) + "）";
    const std::wstring& tmpDirW = tmpDir.path;

    std::string unpackErr = unpackXlsxToDir(xlsxFull, tmpDirW);
    if (!unpackErr.empty()) return unpackErr;

    // 先区分「模板不存在 / 新名已存在」，避免只得到 createSheetFromTemplate 的笼统失败
    if (locateSheet(tmpDirW, templateTrim, true).empty())
        return "找不到模板工作表 \"" + templateTrim + "\"";
    std::string wb;
    if (!readFileUtf8(tmpDirW + L"\\xl\\workbook.xml", wb)) return "读取 workbook.xml 失败";
    if (sheetIndexByName(wb, newTrim, true) >= 0)
        return "工作表 \"" + newTrim + "\" 已存在";

    std::string rel = createSheetFromTemplate(tmpDirW, templateTrim, newTrim, false);
    if (rel.empty()) return "复制模板工作表结构失败（模板结构异常或写入失败）";

    return packAndReplaceXlsx(tmpDirW, xlsxFull);
}

std::string xlsxRenameSheet(const std::string& xlsxPath, const std::string& oldName,
                            const std::string& newName) {
    // 与读取/保存互斥，防止并发解包/覆盖把表格搞坏（多实例用跨进程互斥）
    std::lock_guard<std::mutex> lock(g_xlsxIoMutex);
    CrossProcLock crossLock;
    if (!crossLock.acquire(120000))
        return "另一个 AutoX 实例正在读写表格（等待超时）";

    // 表名比较沿用项目约定：忽略尾空格；新名写入前去尾空格
    std::string oldTrim = trimTrailingSpacesCopy(oldName);
    std::string newTrim = trimTrailingSpacesCopy(newName);
    if (oldTrim.empty()) return "原工作表名不能为空";
    std::string nameErr;
    if (!validateNewSheetName(newTrim, nameErr)) return nameErr;
    if (oldTrim == newTrim) return "新工作表名与原工作表名相同";

    std::wstring xlsxFull;
    std::string pathErr = resolveXlsxFile(xlsxPath, xlsxFull);
    if (!pathErr.empty()) return pathErr;

    TempDirGuard tmpDir(makeUniqueTempDirPath(L"AutoX_xlsx_rename"));
    if (!tmpDir.ok) return "创建临时目录失败（" + winErrText(GetLastError()) + "）";
    const std::wstring& tmpDirW = tmpDir.path;

    std::string unpackErr = unpackXlsxToDir(xlsxFull, tmpDirW);
    if (!unpackErr.empty()) return unpackErr;

    std::wstring wbPath = tmpDirW + L"\\xl\\workbook.xml";
    std::string wb;
    if (!readFileUtf8(wbPath, wb)) return "读取 workbook.xml 失败";
    auto shOpen = wb.find("<sheets");
    auto shClose = wb.find("</sheets>");
    if (shOpen == std::string::npos || shClose == std::string::npos || shClose < shOpen)
        return "workbook.xml 结构异常（找不到 <sheets>）";

    // 在 <sheets> 容器内按完整 <sheet> 标签查找旧表（表名按去尾空格后的 XML 解码文本比较）
    size_t tagPos = std::string::npos;
    size_t tagLen = 0;
    std::string tag;
    std::string oldActual; // 实际存储名（可能带尾空格；公式引用检查要用原名）
    {
        size_t p = shOpen;
        while (true) {
            std::string t = findTag(wb, "sheet", p);
            if (t.empty()) break;
            size_t s = wb.find(t, p);
            if (s == std::string::npos || s >= shClose) break;
            p = s + t.size();
            std::string nm = xmlDecodeText(attrOf(t, "name"));
            if (trimTrailingSpacesCopy(nm) == oldTrim) {
                tagPos = s;
                tagLen = t.size();
                tag = std::move(t);
                oldActual = std::move(nm);
                break;
            }
        }
    }
    if (tagPos == std::string::npos) return "找不到工作表 \"" + oldTrim + "\"";
    // 新名已存在（Excel 工作表名唯一）→ 报错；「原名 == 新名」已在上面拦下
    if (sheetIndexByName(wb, newTrim, true) >= 0)
        return "工作表 \"" + newTrim + "\" 已存在";

    // 其他表公式/definedName 里的 '旧名'! 引用不会随本次改名更新，会变成 #REF!：
    // 检测到引用就拒绝，让用户在 Excel 里重命名（Excel 会自动同步公式引用）
    std::string refErr = checkSheetNameReferenced(
        tmpDirW, wb, oldActual, "工作表名被公式引用，请在 Excel 里重命名");
    if (!refErr.empty()) return refErr;

    std::string newTag = tag;
    if (!replaceAttrValue(newTag, "name", xmlEscape(newTrim)))
        return "workbook.xml 结构异常（工作表标签缺少 name 属性）";
    wb.replace(tagPos, tagLen, newTag);
    if (!writeFileUtf8(wbPath, wb))
        return "写入 workbook.xml 失败（文件被占用或磁盘已满）";

    return packAndReplaceXlsx(tmpDirW, xlsxFull);
}

std::string xlsxDeleteSheet(const std::string& xlsxPath, const std::string& sheetName) {
    // 与读取/保存互斥，防止并发解包/覆盖把表格搞坏（多实例用跨进程互斥）
    std::lock_guard<std::mutex> lock(g_xlsxIoMutex);
    CrossProcLock crossLock;
    if (!crossLock.acquire(120000))
        return "另一个 AutoX 实例正在读写表格（等待超时）";

    // 表名比较沿用项目约定：忽略尾空格
    std::string want = trimTrailingSpacesCopy(sheetName);
    if (want.empty()) return "工作表名不能为空";

    std::wstring xlsxFull;
    std::string pathErr = resolveXlsxFile(xlsxPath, xlsxFull);
    if (!pathErr.empty()) return pathErr;

    TempDirGuard tmpDir(makeUniqueTempDirPath(L"AutoX_xlsx_delete"));
    if (!tmpDir.ok) return "创建临时目录失败（" + winErrText(GetLastError()) + "）";
    const std::wstring& tmpDirW = tmpDir.path;

    std::string unpackErr = unpackXlsxToDir(xlsxFull, tmpDirW);
    if (!unpackErr.empty()) return unpackErr;

    std::wstring wbPath = tmpDirW + L"\\xl\\workbook.xml";
    std::string wb;
    if (!readFileUtf8(wbPath, wb)) return "读取 workbook.xml 失败";
    auto shOpen = wb.find("<sheets");
    auto shClose = wb.find("</sheets>");
    if (shOpen == std::string::npos || shClose == std::string::npos || shClose < shOpen)
        return "workbook.xml 结构异常（找不到 <sheets>）";

    // 定位待删工作表，同时统计总表数（用于「至少留一张」和 localSheetId 重映射）
    size_t tagPos = std::string::npos;
    size_t tagLen = 0;
    std::string tag;
    std::string actualName;
    int total = 0, delIdx = -1;
    {
        size_t p = shOpen;
        while (true) {
            std::string t = findTag(wb, "sheet", p);
            if (t.empty()) break;
            size_t s = wb.find(t, p);
            if (s == std::string::npos || s >= shClose) break;
            p = s + t.size();
            std::string nm = xmlDecodeText(attrOf(t, "name"));
            if (delIdx < 0 && trimTrailingSpacesCopy(nm) == want) {
                tagPos = s;
                tagLen = t.size();
                tag = t;
                actualName = nm;
                delIdx = total;
            }
            ++total;
        }
    }
    if (delIdx < 0) return "找不到工作表 \"" + want + "\"";
    if (total <= 1) return "工作簿至少要保留一张工作表";

    std::string rid = attrOf(tag, "r:id");
    if (rid.empty()) rid = attrOf(tag, "id");
    if (rid.empty()) return "workbook.xml 结构异常（工作表缺少关系 ID）";

    // 待删 sheet 自己的公式/局部名称会一起删掉，不算外部引用；其他表引用则拒绝
    std::string sheetRel = locateSheet(tmpDirW, actualName, true);
    if (sheetRel.empty()) return "找不到工作表文件: " + actualName;
    std::string refErr = checkSheetNameReferenced(
        tmpDirW, wb, actualName, "工作表名被公式引用，请在 Excel 里删除", delIdx, sheetRel);
    if (!refErr.empty()) return refErr;

    // 从 <sheets> 移除条目（正常是自闭合 <sheet .../>；非自闭合时连闭合标签一起删）
    size_t tagEnd = tagPos + tagLen;
    if (!(tag.size() >= 2 && tag[tag.size() - 2] == '/')) {
        size_t close = wb.find("</sheet>", tagEnd);
        if (close != std::string::npos) tagEnd = close + std::string("</sheet>").size();
    }
    wb.erase(tagPos, tagEnd - tagPos);
    // 作用表 = 被删表的局部名称一并删；更大的 localSheetId 减 1
    adjustLocalSheetIdsForDelete(wb, delIdx);
    // 活动页/首屏页索引跟着收拢，避免指向隐藏页或越界
    adjustWorkbookViewAfterDelete(wb, delIdx, total - 1);

    std::wstring relsPath = tmpDirW + L"\\xl\\_rels\\workbook.xml.rels";
    std::string rels;
    if (!readFileUtf8(relsPath, rels)) return "读取 workbook.xml.rels 失败";
    std::string target, relErr;
    if (!removeRelationshipById(rels, rid, target, relErr)) return relErr;
    if (target.empty()) return "workbook.xml.rels 结构异常（工作表关系缺少 Target）";
    if (target.find("..") != std::string::npos)
        return "工作表关系路径异常: " + target;

    // 关系 Target 可能是相对路径（worksheets/sheetN.xml）或绝对路径（/xl/worksheets/sheetN.xml）
    std::string part = target;
    if (!part.empty() && part[0] == '/') part.erase(0, 1);
    else part = "xl/" + part;
    std::string partName = "/" + part;

    if (!writeFileUtf8(wbPath, wb))
        return "写入 workbook.xml 失败（文件被占用或磁盘已满）";
    if (!writeFileUtf8(relsPath, rels))
        return "写入 workbook.xml.rels 失败（文件被占用或磁盘已满）";

    std::wstring ctPath = tmpDirW + L"\\[Content_Types].xml";
    std::string ct;
    if (!readFileUtf8(ctPath, ct)) return "读取 [Content_Types].xml 失败";
    if (removeContentTypeOverride(ct, partName)) {
        if (!writeFileUtf8(ctPath, ct))
            return "写回 [Content_Types].xml 失败";
    }

    // 删除 sheet XML；它独占的 sheet rels 顺手删掉（失败可忽略：没有它 Excel 也不会引用）
    std::string relPath = part;
    std::replace(relPath.begin(), relPath.end(), '/', '\\');
    std::wstring sheetFileW = tmpDirW + L"\\" + utf8ToWstring(relPath);
    if (GetFileAttributesW(sheetFileW.c_str()) == INVALID_FILE_ATTRIBUTES)
        return "找不到工作表文件: " + part;
    if (!DeleteFileW(sheetFileW.c_str()))
        return "删除工作表文件失败（" + winErrText(GetLastError()) + "）: " + part;
    size_t slash = relPath.find_last_of('\\');
    if (slash != std::string::npos) {
        std::wstring sheetRelsW = tmpDirW + L"\\"
            + utf8ToWstring(relPath.substr(0, slash) + "\\_rels\\"
                            + relPath.substr(slash + 1) + ".rels");
        DeleteFileW(sheetRelsW.c_str());
    }

    // calcChain 里还留着被删 sheetId 的条目：整份移除，让 Excel 打开时全量重算
    // （与 xlsxWriteSheets 的策略一致，避免旧计算链引用不存在的表）
    std::string ccErr = removeCalcChainPart(tmpDirW);
    if (!ccErr.empty()) return ccErr;

    return packAndReplaceXlsx(tmpDirW, xlsxFull);
}

} // namespace ax
