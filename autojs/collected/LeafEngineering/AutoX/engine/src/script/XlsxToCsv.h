#pragma once
// ============================================================
// XlsxToCsv - 把 Excel 的某个工作表另存为 CSV（UTF-8）
// 实现：xlsx 本质是 zip，调用 Windows 10+ 自带的 tar.exe 解包，
//       再解析 workbook / sharedStrings / sheet XML。
// 不依赖 Office 安装。
// ============================================================
#include <string>

namespace ax {

class XlsxToCsv {
public:
    // 转换 xlsx 的工作表 -> csvPath（UTF-8，覆盖已有文件）
    // sheetName 为空 = 第一个工作表；指定名称则按表名查找（如「配置表」）
    // 注意：sheetName 用 Excel 显示名（workbook.xml 里的 XML 实体已解码，如 a&b），
    //       不是 XML 原文（a&amp;b）。
    // quiet = true 时不写日志（配置表内部转换用，失败由调用方提示）
    // 失败返回 false 并通过日志给出原因（调用方按约定 ERROR 并退出）
    // errOut 非空时返回失败原因（中文，可直接展示）：以「找不到工作表」开头的
    // 表示工作表不存在，其余为解析/IO/配置错误（配置表据此区分提示）。
    static bool convert(const std::string& xlsxPath, const std::string& csvPath,
                        const std::string& sheetName = {}, bool quiet = false,
                        std::string* errOut = nullptr);
};

} // namespace ax
