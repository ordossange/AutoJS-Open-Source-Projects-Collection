#pragma once
// ============================================================
// Schema.h - 动作定义表（数据驱动表单）
//   动作 → 参数 → 枚举 → 默认值 → 提示语，全部是数据；
//   新增动作 = 注册一条定义，UI 零改动（对应设计文档 §5.1）
// ============================================================
#include <string>
#include <vector>
#include <map>
#include "ui/UiApp.h"

namespace axui {

enum class ParamType {
    Enum,    // 下拉框（引用 EnumDef）
    Bool,    // 复选框
    XY,      // X/Y 两个数字框（参数串 X960Y1650）
    Rect,    // X/Y/W/H 四个数字框
    Int,     // 整数
    Float,   // 浮点
    String,  // 单行文本
    Text,    // 多行文本
    Key,     // 按键名（当前文本输入，后续改按键捕捉）
    KeySeq,  // 按键序列（按键组合动作）
    Modifier,// 修饰符（如 ctrl+shift）
    Path,    // 路径（编译时含下划线自动加英文双引号）
    File,    // 文件名/类型（三规则：通配/带点精确/裸词=扩展名）
    Image,   // 图片名（当前文本输入，后续加缩略图选择）
    Expr,    // 表达式参数
};

struct EnumOption { std::string value; std::string label; bool isDefault = false; };
struct EnumDef    { std::string name; std::vector<EnumOption> options; };

// 一个参数的定义（顺序 = 参数串段位顺序）
struct ParamDef {
    std::string key;       // 表单键
    std::string label;     // 表单 label
    std::string group;     // 分组（>6 个参数的动作折叠分组；空=默认组）
    ParamType   type;
    std::string enumName;  // Enum 用
    bool        required = false;
    std::string def;       // 默认值（留空 = 空段，运行时取引擎默认）
    std::string hint;      // placeholder 提示
};

// 一个动作的定义
struct ActionDef {
    std::string name;      // 动作中文名（= Excel 动作类型）
    std::string category;  // 动作库分类
    std::string summary;   // 摘要模板（{key} 插值，空值省略）
    std::string returns;   // 返回值说明（表单底部灰条）
    std::string doc;       // 使用提示（动作库悬停 tooltip + 右栏头部说明）
    std::string example;   // 参数检查器示例（灰字，可选；目前查找文件使用）
    bool isCtrl   = false; // if/else/end/loop/loopend 控制行
    bool noParam  = false; // 无参数动作（右栏显示说明卡片）
    bool feedbackOnly = false; // 反馈提取类：仅供参数/表达式引用（动作库点击只弹说明、不插入步骤）
    std::vector<ParamDef> params;
    // 搜索别名（旧名/常用口语词，如 按键组合→快捷键、文本识别→OCR）：
    // 只参与动作库搜索匹配，不改动作名/分类/注册顺序（旧名精确兼容仍由 findAction 单独处理）
    std::vector<std::string> searchAliases;
};

const std::vector<ActionDef>& allActions();
const ActionDef* findAction(const std::string& name);
// 动作库搜索匹配：动作名 / 搜索别名 / 分类三者做大小写不敏感的子串匹配（query 为空 = 全部命中）。
// 与 findAction 的旧名兼容分开：搜索可命中分类和口语别名，查找仍只按动作名/旧名精确映射。
bool actionMatchesSearch(const ActionDef& a, const std::string& query);
const std::vector<EnumDef>& allEnums();
const EnumDef* findEnum(const std::string& name);

// ---- 参数合法性校验（加载后 / 编辑后实时 / 保存前 / 运行前提示用）----
// 校验单行：必填参数缺失 / XY·Rect·浮点等格式非法；返回错误描述（空 = 合法）
std::string validateRow(const UiStep& s);
// 校验全部（主流程 + 每个块）；返回汇总描述（空 = 全部合法）
std::string validateAll(const UiApp& app);

// 表单值 → 参数串（含分隔符/空格的字段自动加英文双引号；留空段保持空、尾空段省略；
// 引擎端空段自动取默认值；与引擎 ParamParser::split 规则兼容）。
// 审计修复：引擎 split 不支持引号转义，值内英文双引号会被剥离（无法无损表达），
// 但保证分段结构不被破坏；历史参数串引号不成对时 validateRow 报错。
std::string compileParam(const ActionDef& a, const std::map<std::string, std::string>& form);
// 参数串 → 表单值（复用引擎 ParamParser::split 的引号/分段规则）
std::map<std::string, std::string> decompileParam(const ActionDef& a, const std::string& raw);

// XY / Rect 组合串解析（控件用）
bool parseXY(const std::string& s, int& x, int& y);
bool parseRect(const std::string& s, int& x, int& y, int& w, int& h);

// 摘要渲染：{key} 有值才替换
std::string renderSummary(const ActionDef& a, const std::map<std::string, std::string>& form);

// 自检（--test-schema）：编译/反编译往返测试结果文本
std::string schemaSelfTest();

} // namespace axui
