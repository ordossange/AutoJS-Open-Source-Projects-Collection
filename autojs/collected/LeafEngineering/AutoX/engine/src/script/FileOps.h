#pragma once
// ============================================================
// FileOps - 系统应用/文件操作 的公共工具（查找/删除/复制/移动）
//   查找文件 FileFind / 文件删除 FileDelete / 文件移动 FileMove 共用
// ============================================================
#include <string>
#include <vector>

namespace ax {

// 路径存在性判定
enum class PathKind { Missing, File, Dir };
PathKind pathKind(const std::wstring& p);

// 规范化：绝对路径、去尾斜杠、转大写；失败返回空串
std::wstring normPath(const std::wstring& p);

// 是否盘符根（C: / C:\）/ UNC 共享根（\\server\share）/ 卷挂载点根
bool isDriveRoot(const std::wstring& norm);

// 按「名称或类型」三规则生成匹配模式（UTF-8 输入，宽字符模式输出）：
//   含 * / ?       -> 原样（通配符匹配）
//   含 . 且无通配  -> 原样（精确文件名）
//   否则            -> *.词（扩展名匹配）
// 含路径分隔符、盘符或 .. 的非法模式返回空串（调用方按无匹配处理）
std::wstring makePattern(const std::string& specUtf8);

// 收集匹配文件（完整路径）。
//   recursive=false 只搜 folder 第一层；true 递归所有子文件夹（跳过重解析点防环）。
//   dirs 非空时收集所有访问过的子目录（含嵌套），供删除后清理空目录使用。
//   非法匹配模式（空/含分隔符/盘符/..）不收集任何文件。
void collectMatches(const std::wstring& folder, const std::wstring& pattern, bool recursive,
                    std::vector<std::wstring>& files, std::vector<std::wstring>* dirs);

// 删除到回收站（文件或目录均可；FOF_ALLOWUNDO，无错误弹窗）
bool recycleDelete(const std::wstring& path);

// 目录状态：Empty=确定为空 / NotEmpty=有内容 / Unknown=无法枚举（权限等，不能当空处理）
enum class DirState { Empty, NotEmpty, Unknown };
DirState dirState(const std::wstring& dir);

// 目录是否为空（不含 . 与 ..）；无法枚举时返回 false（保守：不当作空目录）
bool dirEmpty(const std::wstring& dir);

// 只删除已空的目录（自底向上）：非空目录保留，绝不删除目录内文件。返回删除的目录数。
// 用于「文件移动（移动模式）」收尾——搬运期间其它程序新写入的内容不会被误删。
int removeEmptyDirs(const std::wstring& dir);

// 确保父目录存在（多级创建）；路径本身可能是文件或目录
bool ensureParentDirs(const std::wstring& path);

// 取路径最后一段（文件名/文件夹名）
std::wstring pathLeaf(const std::wstring& p);

// 路径已存在时加 " (n)" 后缀直到不重名（a.txt -> a (1).txt）
std::wstring uniqueSuffix(const std::wstring& path);

// 单文件移动（跨卷由系统 MOVEFILE_COPY_ALLOWED 处理）；覆盖=true 时替换同名目标
bool moveOneFile(const std::wstring& src, const std::wstring& dst, bool overwrite);

// 单文件复制；覆盖=true 时替换同名目标
bool copyOneFile(const std::wstring& src, const std::wstring& dst, bool overwrite);

// 把 src 目录内全部内容移入/复制入 dst（dst 需已创建）：
//   mode 0=复制（源保留）1=移动（逐文件搬走，源树留空壳）
//   子目录同名=合并；文件同名且不覆盖=自动加后缀，覆盖=替换
bool moveDirContentsInto(const std::wstring& src, const std::wstring& dst, int mode, bool overwrite);

// 递归删除目录树（不进回收站，供跨卷移动用）
bool removeDirTree(const std::wstring& dir);

} // namespace ax
