#pragma once
// ============================================================
// XlsxWriter.h - C++ 直接重写 xlsx 内若干 sheet 的 sheetData
//   （stored zip 重打包，保留 x14 数据验证等其它部件；毫秒级，
//    替代 PowerShell/Excel COM 的慢保存；失败时调用方回退 COM）
// ============================================================
#include <string>
#include <utility>
#include <vector>

namespace ax {

// 重写指定 sheet（按名；空名 = 第一个工作表）的 sheetData。
// 每个 sheet = 表头行 + 数据行（8 列以内任意列数，全部以文本写入）。
// 返回错误信息（空 = 成功）。目标不是 xlsx / 文件被占用 / 找不到 sheet 名时失败。
std::string xlsxWriteSheets(const std::string& xlsxPath,
    const std::vector<std::pair<std::string, std::vector<std::vector<std::string>>>>& sheets);

// 在 xlsxPath 末尾追加一张名为 newName 的工作表：结构复制 templateSheet（表头/样式/列宽继承，数据行清空）。
// newName 已存在、templateSheet 不存在、文件被占用等返回错误文本；成功返回 ""。
std::string xlsxAddSheetFromTemplate(const std::string& xlsxPath,
                                     const std::string& templateSheet,
                                     const std::string& newName);

// 重命名工作簿里的工作表 oldName → newName（内容/页签顺序不变）。
// 旧名不存在、新名已存在、非法名（Excel 限制：不能含 : \ / ? * [ ]、长度<=31）返回错误文本。
std::string xlsxRenameSheet(const std::string& xlsxPath, const std::string& oldName,
                            const std::string& newName);

// 删除工作簿里的工作表 sheetName（其余页签顺序/内容不变）。
// 表不存在、只删最后一张（工作簿至少要留一张表）、文件被占用等返回错误文本；成功返回 ""。
std::string xlsxDeleteSheet(const std::string& xlsxPath, const std::string& sheetName);

} // namespace ax
