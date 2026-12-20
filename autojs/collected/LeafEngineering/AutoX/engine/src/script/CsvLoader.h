#pragma once
// ============================================================
// CsvLoader - 读取 CSV（程序实际读取的介质）
//   表格列：步骤ID / 流程控制 / 动作类型 / 执行前延迟 /
//           参数 / 执行后延迟 / 循环次数 / 用法备注
//   初始化时记录各列在列中的位置（兼容中英文表头）
// ============================================================
#include <string>
#include <vector>
#include <map>

namespace ax {

// 整段 CSV 状态机解析（引号内允许逗号与 CR/LF，"" 转义）。
// 任务表、配置表、UI 配置读写共用同一规则，避免"任务表支持引号换行、配置表不支持"。
std::vector<std::vector<std::string>> parseCsvRecords(const std::string& content);

// 一个物理行（Excel 数据行，表头不入列）
struct Row {
    int         excelRow  = 0;   // Excel 中的原始行号（表头=1，数据从 2 起，仅用于日志）
    std::string stepID;          // 步骤ID：S001 起唯一编号，仅标识与日志定位
    std::string ctrl;            // 流程控制：if/else/end/loop/loopend（已转小写），空=普通动作行
    std::string action;          // 动作类型：鼠标移动/图片识别...，空或"无执行"=占位行跳过
    std::string preDelay;        // 执行前延迟（秒，浮点，空=0）
    std::string param;           // 参数：下划线分隔多参数，空段=取默认值
    std::string postDelay;       // 执行后延迟（秒，浮点，空=0）
    std::string loopCount;       // 循环本行次数（空/<=0 = 1 次）
    std::string remark;          // 用法备注：纯注释，程序不读
};

class CsvLoader {
public:
    // 载入 CSV 并定位表头列。成功返回 true。
    bool load(const std::string& csvPath);

    const std::vector<Row>& rows() const { return m_rows; }

    // 从已载入的主表行提取夹层块（步骤ID 为「块名_Start/块名_End」的夹层行，
    // 夹层其余 7 列必须为空；两夹层之间 = 块步骤）。
    // 夹层行与块区间行会从主行集合移除（主流程顺序执行时自然跳过）。
    // 步骤 ID 全表唯一（继续主表序号），块内不重编。
    bool extractBlocks();
    const std::map<std::string, std::vector<Row>>& blocks() const { return m_blocks; }

    // 提取异常记录（保存保护用）：未配对的夹层标记行 / 重名块。
    // 非空表示块列表不能完整还原，调用方（UI 保存）应保留原块表而不是重写。
    const std::vector<std::string>& unpairedMarks() const { return m_unpaired; }
    const std::vector<std::string>& duplicateBlocks() const { return m_duplicates; }

private:
    std::vector<Row> m_rows;
    std::map<std::string, std::vector<Row>> m_blocks;
    std::vector<std::string> m_unpaired;
    std::vector<std::string> m_duplicates;
};

} // namespace ax
