#include "script/FileOps.h"
#include "core/Logger.h"
#include <Windows.h>
#include <shellapi.h>

namespace ax {

PathKind pathKind(const std::wstring& p) {
    if (p.empty()) return PathKind::Missing;
    DWORD attr = GetFileAttributesW(p.c_str());
    if (attr == INVALID_FILE_ATTRIBUTES) return PathKind::Missing;
    return (attr & FILE_ATTRIBUTE_DIRECTORY) ? PathKind::Dir : PathKind::File;
}

std::wstring normPath(const std::wstring& p) {
    if (p.empty()) return L"";
    wchar_t full[1024];
    if (!GetFullPathNameW(p.c_str(), 1024, full, nullptr)) return L"";
    std::wstring norm = full;
    // 去尾斜杠（盘符根如 "C:\" 保留）
    while (norm.size() > 3 && norm.back() == L'\\') norm.pop_back();
    CharUpperW(norm.data());
    return norm;
}

bool isDriveRoot(const std::wstring& norm) {
    if (norm.empty()) return false;
    if ((norm.size() == 2 && norm[1] == L':')
        || (norm.size() == 3 && norm[1] == L':' && norm[2] == L'\\'))
        return true;
    // 审计修复：UNC 共享根（\\server\share、\\?\Volume{...}）也是根，文件删除护栏不能绕过
    if (norm.size() >= 2 && norm[0] == L'\\' && norm[1] == L'\\') {
        size_t p1 = norm.find(L'\\', 2);
        if (p1 == std::wstring::npos) return true;      // \\server（非法路径，保守当根）
        size_t p2 = norm.find(L'\\', p1 + 1);
        if (p2 == std::wstring::npos) return true;      // \\server\share
        if (p2 + 1 == norm.size()) return true;         // UNC 共享根（末尾带反斜杠）
    }
    // 审计修复：卷挂载点根（如 D:\Mount）——该函数只对卷根/挂载点成功
    std::wstring withSlash = norm;
    if (!withSlash.empty() && withSlash.back() != L'\\') withSlash += L'\\';
    wchar_t vol[MAX_PATH]{};
    return GetVolumeNameForVolumeMountPointW(withSlash.c_str(), vol, MAX_PATH) != 0;
}

std::wstring makePattern(const std::string& specUtf8) {
    std::wstring spec = utf8ToWstring(specUtf8);
    // 审计修复：匹配模式只允许文件名内的通配符；拒绝路径分隔符/盘符/..，
    // 防止「..\..\*」逃逸目标文件夹去删除其它目录
    if (spec.empty() || spec == L"." || spec == L".."
        || spec.find(L'\\') != std::wstring::npos
        || spec.find(L'/') != std::wstring::npos
        || spec.find(L':') != std::wstring::npos
        || spec.find(L"..") != std::wstring::npos) {
        if (!spec.empty())
            g_log.error("文件匹配: 非法匹配模式（不允许路径分隔符、盘符或 ..）: " + specUtf8);
        return L"";
    }
    bool hasWild = spec.find(L'*') != std::wstring::npos || spec.find(L'?') != std::wstring::npos;
    bool hasDot  = spec.find(L'.') != std::wstring::npos;
    if (hasWild || hasDot) return spec;   // 通配符 / 精确文件名
    return L"*." + spec;                  // 裸词 = 扩展名
}

void collectMatches(const std::wstring& folder, const std::wstring& pattern, bool recursive,
                    std::vector<std::wstring>& files, std::vector<std::wstring>* dirs) {
    // 审计修复：纵深防御——非法模式一律不收集（模式可能不经 makePattern 传入）
    if (pattern.empty()
        || pattern.find(L'\\') != std::wstring::npos
        || pattern.find(L'/') != std::wstring::npos
        || pattern.find(L':') != std::wstring::npos
        || pattern.find(L"..") != std::wstring::npos) {
        if (!pattern.empty())
            g_log.error("文件匹配: 非法匹配模式，已拒绝: " + wstringToUtf8(pattern));
        return;
    }
    std::vector<std::wstring> stack;
    stack.push_back(folder);
    while (!stack.empty()) {
        std::wstring dir = stack.back();
        stack.pop_back();
        // 本层匹配文件
        std::wstring q = dir + L"\\" + pattern;
        WIN32_FIND_DATAW fd{};
        HANDLE h = FindFirstFileW(q.c_str(), &fd);
        if (h != INVALID_HANDLE_VALUE) {
            do {
                if (!(fd.dwFileAttributes & FILE_ATTRIBUTE_DIRECTORY))
                    files.push_back(dir + L"\\" + fd.cFileName);
            } while (FindNextFileW(h, &fd));
            FindClose(h);
        }
        if (!recursive) continue;
        // 子目录入栈（跳过 . / .. 与重解析点，防止符号链接循环）
        q = dir + L"\\*";
        h = FindFirstFileW(q.c_str(), &fd);
        if (h != INVALID_HANDLE_VALUE) {
            do {
                if ((fd.dwFileAttributes & FILE_ATTRIBUTE_DIRECTORY)
                    && wcscmp(fd.cFileName, L".") != 0 && wcscmp(fd.cFileName, L"..") != 0
                    && !(fd.dwFileAttributes & FILE_ATTRIBUTE_REPARSE_POINT)) {
                    std::wstring sub = dir + L"\\" + fd.cFileName;
                    stack.push_back(sub);
                    if (dirs) dirs->push_back(sub);
                }
            } while (FindNextFileW(h, &fd));
            FindClose(h);
        }
    }
}

bool recycleDelete(const std::wstring& path) {
    std::wstring from = path;
    from += L'\0'; // SHFileOperation 要求双空字符结尾
    SHFILEOPSTRUCTW op{};
    op.wFunc = FO_DELETE;
    op.pFrom = from.c_str();
    // 审计修复：加 FOF_NOERRORUI，文件被占用/权限不足时不再弹模态框卡住自动化
    op.fFlags = FOF_ALLOWUNDO | FOF_NOCONFIRMATION | FOF_SILENT | FOF_NOERRORUI;
    int rc = SHFileOperationW(&op);
    if (rc != 0) {
        // 审计修复：失败不再静默（返回码非 0 = 删除失败）
        g_log.error("删除到回收站失败（返回码 " + std::to_string(rc) + "）: " + wstringToUtf8(path));
        return false;
    }
    if (op.fAnyOperationsAborted) {
        g_log.warn("删除到回收站被中止: " + wstringToUtf8(path));
        return false;
    }
    return true;
}

DirState dirState(const std::wstring& dir) {
    if (dir.empty()) return DirState::Unknown; // 空路径不能当"当前盘根目录"枚举
    WIN32_FIND_DATAW fd{};
    HANDLE h = FindFirstFileW((dir + L"\\*").c_str(), &fd);
    if (h == INVALID_HANDLE_VALUE) {
        const DWORD e = GetLastError();
        // 目录不存在/无内容：确定为空；访问被拒绝等：无法判断（不能当空目录删）
        if (e == ERROR_FILE_NOT_FOUND || e == ERROR_PATH_NOT_FOUND) return DirState::Empty;
        g_log.warn("无法枚举目录（错误码 " + std::to_string((int)e) + "），按未知处理: "
                   + wstringToUtf8(dir));
        return DirState::Unknown;
    }
    bool hasEntry = false;
    do {
        if (wcscmp(fd.cFileName, L".") != 0 && wcscmp(fd.cFileName, L"..") != 0) { hasEntry = true; break; }
    } while (FindNextFileW(h, &fd));
    const DWORD err = GetLastError();
    FindClose(h);
    if (!hasEntry && err != ERROR_NO_MORE_FILES) {
        g_log.warn("枚举目录中断（错误码 " + std::to_string((int)err) + "），按未知处理: "
                   + wstringToUtf8(dir));
        return DirState::Unknown;
    }
    return hasEntry ? DirState::NotEmpty : DirState::Empty;
}

bool dirEmpty(const std::wstring& dir) { return dirState(dir) == DirState::Empty; }

bool ensureParentDirs(const std::wstring& path) {
    size_t pos = path.find_last_of(L"\\/");
    if (pos == std::wstring::npos) return true; // 无父目录（当前目录）
    std::wstring parent = path.substr(0, pos);
    if (parent.empty()) return true;
    PathKind k = pathKind(parent);
    if (k == PathKind::Dir) return true;
    if (k == PathKind::File) return false;      // 父级被同名文件挡住
    if (!ensureParentDirs(parent)) return false;
    return CreateDirectoryW(parent.c_str(), nullptr) != 0;
}

std::wstring pathLeaf(const std::wstring& p) {
    size_t pos = p.find_last_of(L"\\/");
    return pos == std::wstring::npos ? p : p.substr(pos + 1);
}

std::wstring uniqueSuffix(const std::wstring& path) {
    if (pathKind(path) == PathKind::Missing) return path;
    size_t dot = path.find_last_of(L'.');
    size_t sep = path.find_last_of(L"\\/");
    std::wstring base, ext;
    if (dot != std::wstring::npos && (sep == std::wstring::npos || dot > sep)) {
        base = path.substr(0, dot);
        ext  = path.substr(dot);
    } else {
        base = path;
    }
    for (int i = 1; i <= 9999; ++i) {
        std::wstring cand = base + L" (" + std::to_wstring(i) + L")" + ext;
        if (pathKind(cand) == PathKind::Missing) return cand;
    }
    return path; // 兜底
}

bool moveOneFile(const std::wstring& src, const std::wstring& dst, bool overwrite) {
    // MOVEFILE_COPY_ALLOWED 已由系统处理跨卷；原来的 ERROR_NOT_SAME_DEVICE 回退分支
    // 不可达且忽略 overwrite，已按审计删除
    return MoveFileExW(src.c_str(), dst.c_str(),
                       MOVEFILE_COPY_ALLOWED | (overwrite ? MOVEFILE_REPLACE_EXISTING : 0)) != 0;
}

bool copyOneFile(const std::wstring& src, const std::wstring& dst, bool overwrite) {
    return CopyFileW(src.c_str(), dst.c_str(), !overwrite) != 0;
}

bool moveDirContentsInto(const std::wstring& src, const std::wstring& dst, int mode, bool overwrite) {
    std::vector<std::pair<std::wstring, std::wstring>> stack;
    stack.emplace_back(src, dst);
    bool ok = true;
    while (!stack.empty()) {
        auto [sd, dd] = stack.back();
        stack.pop_back();
        WIN32_FIND_DATAW fd{};
        HANDLE h = FindFirstFileW((sd + L"\\*").c_str(), &fd);
        if (h == INVALID_HANDLE_VALUE) { ok = false; continue; }
        do {
            if (wcscmp(fd.cFileName, L".") == 0 || wcscmp(fd.cFileName, L"..") == 0) continue;
            std::wstring s = sd + L"\\" + fd.cFileName;
            std::wstring d = dd + L"\\" + fd.cFileName;
            if (fd.dwFileAttributes & FILE_ATTRIBUTE_DIRECTORY) {
                if (fd.dwFileAttributes & FILE_ATTRIBUTE_REPARSE_POINT) continue; // 跳过链接
                if (!CreateDirectoryW(d.c_str(), nullptr) && GetLastError() != ERROR_ALREADY_EXISTS)
                    ok = false;
                else
                    stack.emplace_back(s, d); // 同名子文件夹=合并，继续往里放
            } else {
                // 同名文件且不覆盖 → 加后缀（a.txt -> a (1).txt）
                if (pathKind(d) == PathKind::File && !overwrite) d = uniqueSuffix(d);
                bool one = (mode == 1) ? moveOneFile(s, d, overwrite)
                                       : copyOneFile(s, d, overwrite);
                if (!one) ok = false;
            }
        } while (FindNextFileW(h, &fd));
        FindClose(h);
    }
    return ok;
}

bool removeDirTree(const std::wstring& dir) {
    WIN32_FIND_DATAW fd{};
    HANDLE h = FindFirstFileW((dir + L"\\*").c_str(), &fd);
    if (h == INVALID_HANDLE_VALUE) return RemoveDirectoryW(dir.c_str()) != 0;
    do {
        if (wcscmp(fd.cFileName, L".") == 0 || wcscmp(fd.cFileName, L"..") == 0) continue;
        std::wstring p = dir + L"\\" + fd.cFileName;
        if (fd.dwFileAttributes & FILE_ATTRIBUTE_DIRECTORY) {
            if (!(fd.dwFileAttributes & FILE_ATTRIBUTE_REPARSE_POINT)) removeDirTree(p);
        } else {
            SetFileAttributesW(p.c_str(), FILE_ATTRIBUTE_NORMAL); // 去只读
            DeleteFileW(p.c_str());
        }
    } while (FindNextFileW(h, &fd));
    FindClose(h);
    return RemoveDirectoryW(dir.c_str()) != 0;
}

int removeEmptyDirs(const std::wstring& dir) {
    if (dir.empty()) return 0;
    if (isDriveRoot(normPath(dir))) return 0; // 根目录永不清扫（防御：调用方已拒绝，这里再兜底）
    std::vector<std::wstring> subdirs;
    WIN32_FIND_DATAW fd{};
    HANDLE h = FindFirstFileW((dir + L"\\*").c_str(), &fd);
    if (h != INVALID_HANDLE_VALUE) {
        do {
            if (wcscmp(fd.cFileName, L".") == 0 || wcscmp(fd.cFileName, L"..") == 0) continue;
            if ((fd.dwFileAttributes & FILE_ATTRIBUTE_DIRECTORY)
                && !(fd.dwFileAttributes & FILE_ATTRIBUTE_REPARSE_POINT))
                subdirs.push_back(dir + L"\\" + fd.cFileName);
        } while (FindNextFileW(h, &fd));
        FindClose(h);
    }
    int removed = 0;
    for (const auto& sub : subdirs) removed += removeEmptyDirs(sub);
    // 只删「确定为空」的目录；NotEmpty / Unknown（无法枚举）一律保留，绝不删文件
    if (dirState(dir) == DirState::Empty && RemoveDirectoryW(dir.c_str())) ++removed;
    return removed;
}

} // namespace ax
