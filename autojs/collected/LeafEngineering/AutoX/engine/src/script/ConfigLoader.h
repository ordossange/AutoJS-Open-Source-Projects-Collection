#pragma once
// ============================================================
// ConfigLoader - 从 xlsx 的「配置表」工作表读取配置
//   启动时读取，覆盖 Config（g_cfg）里的默认值；
//   没有「配置表」或解析失败不致命，只产生警告信息。
//   配置表格式：A列=配置项，B列=值，C列=说明（说明列不读）
// ============================================================
#include <string>
#include <vector>

namespace ax {

class ConfigLoader {
public:
    // 读取 xlsxPath 中的「配置表」并覆盖 g_cfg。
    // notes : 配置读取明细（调用方按 DEBUG 级输出）
    // warns : 警告信息（未知配置项/值无效等，调用方按 WARN 级输出）
    static std::vector<std::string> load(const std::string& xlsxPath,
                                         std::vector<std::string>& warns);
};

} // namespace ax
