#pragma once
// ============================================================
// ExcelSync.h - Excel 双向同步
//   读：引擎 XlsxToCsv（tar+XML 解包，无需 Excel）+ CsvLoader
//   写：快路径 xlsxWriteSheets 直接重写目标 sheet 的 sheetData（毫秒级）；
//       失败（文件被 Excel 占用等）回退 PowerShell + Excel COM。
//   审计修复：保存前备份失败、任务表无法确定、块表格式无法解析时中止/跳过对应写入，
//            不覆盖原表（Excel 是用户数据唯一真源）。
// ============================================================
#include <string>
#include <vector>
#include "ui/UiApp.h"

namespace axui {

// ---- 任务表（显式表名优先；否则取第一张工作表；默认方案在设置窗口配置）----
// 审计修复：加载 / 保存快路径 / COM 回退 / 运行临时表统一用该函数判定目标工作表。
// preferred 非空 = 用户/命令行显式指定：按名称精确匹配（trim），找不到返回 false + err（不回退）。
// 成功返回 true；sheetName 空串 = 第一个工作表（与 xlsxWriteSheets / XlsxToCsv 约定一致）；
// 失败返回 false 并写 err（调用方必须中止写入，不得退化成"写第一张表"）。
bool resolveTaskSheet(const std::string& xlsxPath, std::string& sheetName, std::string& err,
                      const std::string& preferred = "");

// sheetName 非空 = 指定任务表；空 = 默认规则。成功后 app.currentSheet 为实际表名。
std::string excelLoad(UiApp& app, const std::string& xlsxPath, const std::string& sheetName = "");
// 最近一次加载的「块列表」是否无法完整还原（残缺/重名 → 保存跳过块表写入）。
// 运行前据此拒绝启动：否则 run_save=True 会读磁盘上的旧块表，可能执行 UI 里看不到的危险行。
bool blockSheetBroken();
// 任务表+宏块一并写回；sheetName 非空 = 只写这张表（页签顺序不变）；
// 返回 ""=成功，"WARN:" 前缀=成功但有警告（如块表已跳过），其余=失败
std::string excelSave(const UiApp& app, const std::string& xlsxPath, const std::string& sheetName = "");

// ---- 配置表 ----
struct CfgEntry {                 // 配置表一行
    int row = 0;                  // Excel 行号（1 起）
    std::string name, value, desc;// A/B/C 列
};
struct CfgGroup {
    std::string name;             // 分组行文字
    std::vector<CfgEntry> items;
};
std::vector<CfgGroup> excelReadConfig(const std::string& xlsxPath, std::string& err);
// changes: 配置项名→新值（空串=清空/恢复默认）；runSheet 非空=保存时把该表移到第一位
// 写 B 列按 A 列「配置项名」匹配（不依赖行号：Excel 里增删过行会导致行号漂移）
std::string excelSaveConfig(const std::string& xlsxPath,
                            const std::vector<std::pair<std::string, std::string>>& changes,
                            const std::string& runSheet = "");

// ---- 工作表清单（任务表选择用）----
std::vector<std::string> excelSheetNames(const std::string& xlsxPath, std::string& err);

// ---- 文件修改时间（外部修改检测）----
long long fileMtime(const std::string& path);

} // namespace axui
