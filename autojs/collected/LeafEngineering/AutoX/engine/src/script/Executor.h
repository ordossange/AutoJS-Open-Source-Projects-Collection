#pragma once
// ============================================================
// Executor - 统一控制栈 + 单行调度（思维导图伪代码落地）
//   配平检查: 载入后、运行前执行一次，失败 ERROR 并指出行号，拒绝运行
//   控制栈帧: IfFrame / LoopFrame（std::variant）
//   激活判定: 栈里所有 if 层都放行，当前行才能执行
//   goto:     直接弹出所有分支与循环，前往目标步骤ID
//   stop:     直接结束该程序；另有全局热键（默认 ESC，配置表「停止热键」可改）强行停止
// ============================================================
#include <string>
#include <vector>
#include <variant>
#include <map>
#include <atomic>
#include "script/CsvLoader.h"

namespace ax {

// 运行行钩子（UI 运行模式用）：执行主表每个物理行前回调（参数=行号 0 起；块内行不回调）
extern void (*g_rowHook)(int rowIndex);

// 调试控制（UI 调试模式：单步/断点；普通运行不受影响）
extern std::atomic<bool> g_dbgPause; // 暂停：主表行执行前等待放行
extern std::atomic<bool> g_dbgStep;  // 单步：执行当前行后于下一行前暂停

// 完善：去掉源码中的里程碑编号，仅保留功能描述
// 表达式试算器：求值内联表达式文本，返回结果文本。
//   输入 "1+2*3"（裸算术）或 "{1:...}/{2:...}"（带操作号）均可；
//   结果同时写入 text_feedback.expr_text / expr_number（供 UI 显示）。
std::string evalExprPublic(const std::string& inlineExpr);

// 内联表达式语法检查（UI 参数校验用）：与 resolveInline 同一套规则，只查语法、
// 不执行动作、不写反馈（substituteFeedRefs 只读）。返回错误描述，空 = 全部合法。
// 检查项：{ } 配对、不允许嵌套、表达式数量 ≤16、{0:正则} 可编译、{1:算术} 可解析、
// {3:下限~上限} 合法；{2:拼接} 任意文本合法。
// 审计修复：非表达式的花括号（如正则量词 \d{2,3}、字面文本）按字面保留、视为合法。
std::string checkInlineExprPublic(const std::string& s);

// 反馈关键字代入（UI 试算器模拟值用）：与 {2:拼接} 相同的文本代入规则
// （反馈关键字替换 + 类型字面量 1:x/2:x 去前缀），不包裹引号、不写反馈。
std::string substituteRefsPublic(const std::string& s);

// ---------- 控制栈帧 ----------
struct IfFrame {
    bool condition;   // if 判断的结果
    bool inElse;      // 是否已翻面进入 else 分支
    bool skipElse = false; // else 行被禁用：else 体跳过（条件假时也不执行）
};

struct LoopFrame {
    int startRow;     // 循环体第一行的物理行号
    int remaining;    // 剩余轮数（>= 1）；-1 = 无限循环（loop 参数填 TRUE）
    bool skipContents = false; // loop 行被禁用：整个循环段跳过（段内行不执行）
};

using Frame = std::variant<IfFrame, LoopFrame>;

class Executor {
public:
    // 运行主表 + 宏块表（「调用宏块」动作：进入块执行，结束返回调用点；块不能嵌套——块内不允许调用宏块）
    // 注意：本入口不做配平检查，调用方须先用 checkBalance 检查（见 App::runApp）
    bool run(const std::vector<Row>& rows, const std::map<std::string, std::vector<Row>>& blocks);

    // 配平检查（-check 只检查模式用）；失败原因写入 err
    bool checkBalance(const std::vector<Row>& rows, std::string& err);

    // 单行试运行（UI 调试用，F5）：只执行一行一次，跳过前/后延迟与循环次数。
    // if 行评估条件、loop 行解析次数、其余控制行无动作；返回结果文本（UI 展示）。
    std::string runSingle(const Row& row);

    // P0-3：本次运行期间是否出现过输入注入失败（SendInput 失败）；整表结果据此判失败
    bool hadInputFailure() const { return m_inputFailed; }
    // P0-3：收尾释放输入是否全部成功（单动作结果文件的 released_input 用）
    bool releaseOk() const { return m_releaseOk; }

private:
    std::vector<Frame> m_stack;
    std::string        m_gotoTarget; // goto 请求的目标步骤ID（空 = 无请求）
    std::string        m_callTarget; // 调用宏块 请求的块名（空 = 无请求）
    int                m_breakTo = -1; // break 请求：跳转到配对 loopend 的数据行索引（-1 = 无请求）
    // loop 行索引 → 配对 loopend 行索引（break 用；每张表各一张，run 开头预扫）
    std::map<const std::vector<Row>*, std::map<int,int>> m_loopPairs;
    const std::vector<Row>* m_curTable = nullptr; // 当前正在执行的表（dispatch 内 break 查配对用）
    bool m_inputFailed = false; // P0-3：输入注入失败（SendInput 失败）累计标记
    bool m_releaseOk = true;    // P0-3：收尾释放输入是否全部成功

    // 激活判定：栈里所有 if 层都放行
    bool isActive() const;

    // 单行调度；pc 为当前物理行号
    void processRow(const Row& row, int& pc);

    // if 行的条件判定：① 行动作是 图片识别/文本识别 → 以实际识别结果作条件；
    // ② 参数布尔 1/0；③ 反馈布尔别名 FEED/图片反馈布尔/文本反馈布尔/文件反馈布尔（中英文皆可）
    bool doJudge(const Row& row);

    // 普通动作行执行
    void runAction(const Row& row);

    // 执行前/后延迟；返回 false = 期间收到停止信号（调用方不得再派发动作）
    bool doDelay(const std::string& delayStr);

    // 循环次数规整：空或 <=0 -> 1（无无限循环）
    static int normalizeCount(const std::string& s);

    // 动作分发
    void dispatch(const std::string& action, const std::string& param);
};

} // namespace ax
