#include "script/CsvLoader.h"
#include "core/Logger.h"
#include <fstream>
#include <sstream>
#include <algorithm>
#include <cstring>

namespace ax {

// 整段 CSV 状态机解析（引号内允许 CR/LF 与逗号，"" 转义），不按物理行切分——
// Excel 单元格 Alt+Enter 的多行备注/参数不会被拆成幽灵记录；
// 字段里的字面 \n（反斜杠+n）原样保留，不影响 UI 已转义的参数串。
// 公开给 ConfigLoader / UI 配置读写复用（原来那两处按物理行切分会把配置拆成两条）。
std::vector<std::vector<std::string>> parseCsvRecords(const std::string& content) {
    std::vector<std::vector<std::string>> records;
    std::vector<std::string> fields;
    std::string cur;
    bool inQuote = false;
    auto endRecord = [&]() {
        fields.push_back(cur);
        cur.clear();
        records.push_back(fields);
        fields.clear();
    };
    for (size_t i = 0; i < content.size(); ++i) {
        char c = content[i];
        if (inQuote) {
            if (c == '"') {
                if (i + 1 < content.size() && content[i + 1] == '"') { cur += '"'; ++i; }
                else inQuote = false;
            } else {
                cur += c; // 引号内 CR/LF 保留为字段内容
            }
        } else if (c == '"') {
            inQuote = true;
        } else if (c == ',') {
            fields.push_back(cur);
            cur.clear();
        } else if (c == '\r') {
            if (i + 1 < content.size() && content[i + 1] == '\n') ++i; // CRLF 规范化为一次断行
            endRecord();
        } else if (c == '\n') {
            endRecord();
        } else {
            cur += c;
        }
    }
    if (!cur.empty() || !fields.empty()) endRecord(); // 末尾无换行的最后一条记录
    return records;
}

static std::string trim(const std::string& s) {
    size_t a = s.find_first_not_of(" \t\r\n");
    if (a == std::string::npos) return {};
    size_t b = s.find_last_not_of(" \t\r\n");
    return s.substr(a, b - a + 1);
}

static std::string lower(std::string s) {
    std::transform(s.begin(), s.end(), s.begin(), ::tolower);
    return s;
}

// 表头别名 -> 列索引（私有类型，匿名命名空间防 ODR 冲突）
namespace {
struct ColMap {
    int stepID = -1, ctrl = -1, action = -1, preDelay = -1,
        param = -1, postDelay = -1, loopCount = -1, remark = -1;
};
} // namespace

static bool mapHeaders(const std::vector<std::string>& header, ColMap& cm) {
    auto match = [](const std::string& h, std::initializer_list<const char*> names) {
        std::string l = lower(trim(h));
        for (const char* n : names)
            if (l == lower(n)) return true;
        return false;
    };
    for (int i = 0; i < (int)header.size(); ++i) {
        const std::string& h = header[i];
        if (match(h, {"步骤id", "stepid", "excel_stepid", "步骤ID"})) cm.stepID = i;
        else if (match(h, {"流程控制", "process control"})) cm.ctrl = i;
        else if (match(h, {"动作类型", "action"})) cm.action = i;
        else if (match(h, {"执行前延迟", "pre-execution delay"})) cm.preDelay = i;
        else if (match(h, {"参数", "parameter"})) cm.param = i;
        else if (match(h, {"执行后延迟", "post-execution delay"})) cm.postDelay = i;
        else if (match(h, {"循环次数", "循环本行次数", "number of iterations"})) cm.loopCount = i;
        else if (match(h, {"用法备注", "remark"})) cm.remark = i;
    }
    // 关键列必须找到
    return cm.stepID >= 0 && cm.ctrl >= 0 && cm.action >= 0 && cm.param >= 0;
}

bool CsvLoader::load(const std::string& csvPath) {
    std::ifstream f(utf8ToWstring(csvPath), std::ios::binary);
    if (!f.is_open()) {
        g_log.error("CSV 读取失败: " + csvPath);
        return false;
    }
    std::ostringstream ss;
    ss << f.rdbuf();
    std::string content = ss.str();
    if (content.size() >= 3 && (unsigned char)content[0] == 0xEF) content.erase(0, 3);

    // 审计修复：按 CSV 语义拆分记录（引号内换行属于同一记录）
    m_unpaired.clear();
    m_duplicates.clear(); // 重新载入时清掉上一次 extractBlocks 的异常记录
    std::vector<std::vector<std::string>> lines;
    for (auto& rec : parseCsvRecords(content)) {
        bool allEmpty = std::all_of(rec.begin(), rec.end(),
                                    [](const std::string& f) { return trim(f).empty(); });
        if (!allEmpty) lines.push_back(std::move(rec));
    }
    if (lines.empty()) {
        g_log.error("CSV 内容为空: " + csvPath);
        return false;
    }

    ColMap cm;
    if (!mapHeaders(lines[0], cm)) {
        g_log.error("CSV 表头无法识别（需要：步骤ID/流程控制/动作类型/参数 等列）");
        return false;
    }

    auto get = [](const std::vector<std::string>& line, int idx) -> std::string {
        return (idx >= 0 && idx < (int)line.size()) ? trim(line[idx]) : std::string{};
    };

    m_rows.clear();
    for (size_t i = 1; i < lines.size(); ++i) {
        Row r;
        r.excelRow  = (int)i + 1; // 原始行号：表头是第 1 行
        r.stepID    = get(lines[i], cm.stepID);
        r.ctrl      = lower(get(lines[i], cm.ctrl)); // 流程控制列统一转小写
        r.action    = get(lines[i], cm.action);
        r.preDelay  = get(lines[i], cm.preDelay);
        r.param     = get(lines[i], cm.param);
        r.postDelay = get(lines[i], cm.postDelay);
        r.loopCount = get(lines[i], cm.loopCount);
        r.remark    = get(lines[i], cm.remark);

        // 整行全空的噪声行（如模板里公式拖到很远产生的空行）直接跳过；
        // 有步骤ID但没动作的行仍保留（占位行，方便后续填写）
        if (r.stepID.empty() && r.ctrl.empty() && r.action.empty() &&
            r.param.empty() && r.preDelay.empty() && r.postDelay.empty() &&
            r.loopCount.empty())
            continue;

        m_rows.push_back(r);
    }

    g_log.info("CSV 载入完成: " + std::to_string(m_rows.size()) + " 个数据行");
    return true;
}

bool CsvLoader::extractBlocks() {
    m_blocks.clear();
    m_unpaired.clear();
    m_duplicates.clear();    struct Mark { std::string name; int idx; bool isEnd; };
    std::vector<Mark> marks;
    auto endsWith = [](const std::string& s, const char* suf) {
        size_t n = strlen(suf);
        return s.size() > n && s.compare(s.size() - n, n, suf) == 0;
    };
    for (int i = 0; i < (int)m_rows.size(); ++i) {
        const Row& r = m_rows[i];
        if (r.stepID.empty()) continue;
        // 夹层行：其余 7 列必须为空；非空按普通行处理并警告
        bool restEmpty = r.ctrl.empty() && r.action.empty() && r.param.empty()
            && r.preDelay.empty() && r.postDelay.empty() && r.loopCount.empty()
            && r.remark.empty();
        if (endsWith(r.stepID, "_Start") || endsWith(r.stepID, "_End")) {
            if (!restEmpty)
                g_log.warn("块列表: 夹层行 \"" + r.stepID + "\" 其余列非空（规范要求为空），按普通行处理");
            else if (endsWith(r.stepID, "_Start"))
                marks.push_back({ r.stepID.substr(0, r.stepID.size() - 6), i, false });
            else
                marks.push_back({ r.stepID.substr(0, r.stepID.size() - 4), i, true });
        }
    }

    std::vector<bool> removed(m_rows.size(), false);
    // 顺序配对：Start 后紧跟同名 End（块不能嵌套）
    for (size_t k = 0; k + 1 < marks.size(); ++k) {
        if (marks[k].isEnd || !marks[k + 1].isEnd) continue;
        if (marks[k].name != marks[k + 1].name) continue;
        std::vector<Row> steps;
        for (int i = marks[k].idx + 1; i < marks[k + 1].idx; ++i) {
            steps.push_back(m_rows[i]);
            removed[i] = true;
        }
        removed[marks[k].idx] = true;
        removed[marks[k + 1].idx] = true;
        // 块内步骤 ID 全表唯一（继续主表序号，导图规范）：保留表格里的原 ID，不重编
        if (m_blocks.count(marks[k].name)) {
            g_log.warn("块列表: 块 \"" + marks[k].name + "\" 重名，后面的块会覆盖前面的（请改名避免数据丢失）");
            if (std::find(m_duplicates.begin(), m_duplicates.end(), marks[k].name) == m_duplicates.end())
                m_duplicates.push_back(marks[k].name); // 同名出现 N 次只记一条
        }
        m_blocks[marks[k].name] = steps;
        g_log.info("块列表: 提取块 \"" + marks[k].name + "\"（" + std::to_string(steps.size()) + " 步）");
        ++k; // 跳过 End
    }
    // 未配对的夹层行：留在主表按占位行跳过，给警告；同时记录（保存保护用，避免残缺块被静默丢弃）。
    // 只有「标记后面确实还有内容」才算结构错误；纯占位行（ID 像标记、动作/参数全空）只警告，
    // 避免把正常的占位行误判成残缺块而拒绝整表运行。
    for (size_t mi = 0; mi < marks.size(); ++mi) {
        const auto& mk = marks[mi];
        if (removed[mk.idx]) continue;
        const int end = (mi + 1 < marks.size()) ? marks[mi + 1].idx : (int)m_rows.size();
        bool hasContent = false;
        for (int j = mk.idx + 1; j < end; ++j) {
            const Row& rr = m_rows[j];
            if (!rr.stepID.empty() || !rr.ctrl.empty() || !rr.action.empty()
                || !rr.param.empty() || !rr.preDelay.empty() || !rr.postDelay.empty()
                || !rr.loopCount.empty() || !rr.remark.empty()) {
                hasContent = true;
                break;
            }
        }
        const std::string id = mk.name + (mk.isEnd ? "_End" : "_Start");
        if (hasContent) {
            g_log.warn("块列表: 夹层行 \"" + id + "\" 没有配对，其后的步骤会被当作主流程（结构错误）");
            m_unpaired.push_back(id);
        } else {
            g_log.warn("块列表: 夹层行 \"" + id + "\" 没有配对（占位行，已跳过）");
        }
    }

    std::vector<Row> kept;
    for (int i = 0; i < (int)m_rows.size(); ++i)
        if (!removed[i]) kept.push_back(m_rows[i]);
    m_rows = std::move(kept);
    // 未配对标记 = 结构错误：调用方（引擎运行入口）必须拒绝执行，
    // 否则本该只在「调用宏块」里执行的块体行会被当作主流程直接执行
    return m_unpaired.empty();
}

} // namespace ax
