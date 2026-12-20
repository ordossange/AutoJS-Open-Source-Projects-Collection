use serde::{Deserialize, Serialize};

/// 单个选项。`label` 为 A/B/C/D/E，`content` 为去掉前缀字母的选项文本。
#[derive(Debug, Clone, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct QuizOption {
    pub label: String,
    pub content: String,
}

/// 解析信息。
#[derive(Debug, Clone, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Analysis {
    #[serde(default)]
    pub point: String,
    #[serde(default)]
    pub discuss: String,
    #[serde(default)]
    pub links: Vec<String>,
}

/// 单选题（A1/A2/A3/B/C）数据体。
#[derive(Debug, Clone, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct SingleChoice {
    pub id: i64,
    pub subject: String,
    pub unit: String,
    pub stem: String,
    pub options: Vec<QuizOption>,
    pub answer: String,
    pub analysis: Analysis,
    pub source: Option<String>,
    pub extracted_year: Option<i64>,
}

/// 多选题（X）数据体。
#[derive(Debug, Clone, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MultiChoice {
    pub id: i64,
    pub subject: String,
    pub unit: String,
    pub stem: String,
    pub options: Vec<QuizOption>,
    pub answer: Vec<String>,
    pub analysis: Analysis,
    pub source: Option<String>,
    pub extracted_year: Option<i64>,
}

/// 判别联合。序列化为 `{ "type": "A1" | "A2" | "A3" | "B" | "C" | "X", ... }`，
/// 与前端 TypeScript 联合类型一一对应。
#[derive(Debug, Clone, Serialize)]
#[serde(tag = "type")]
pub enum Question {
    #[serde(rename = "A1")]
    A1(SingleChoice),
    #[serde(rename = "A2")]
    A2(SingleChoice),
    #[serde(rename = "A3")]
    A3(SingleChoice),
    #[serde(rename = "B")]
    B(SingleChoice),
    #[serde(rename = "C")]
    C(SingleChoice),
    #[serde(rename = "X")]
    X(MultiChoice),
}

// ===== 查询返回的轻量结构 =====

#[derive(Debug, Clone, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Subject {
    pub id: i64,
    pub name: String,
    pub question_count: i64,
}

#[derive(Debug, Clone, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Unit {
    pub id: i64,
    pub subject_id: i64,
    pub name: String,
    pub question_count: i64,
}

#[derive(Debug, Clone, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct SearchHit {
    pub id: i64,
    #[serde(rename = "type")]
    pub type_: String,
    pub subject: String,
    pub stem: String,
    pub source: Option<String>,
    pub extracted_year: Option<i64>,
}

#[derive(Debug, Clone, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Stats {
    pub total_questions: i64,
    pub total_subjects: i64,
    pub total_units: i64,
    pub type_breakdown: Vec<(String, i64)>,
    pub subject_breakdown: Vec<Subject>,
}

/// 开始刷题的配置。
#[derive(Debug, Clone, Deserialize)]
#[serde(rename_all = "camelCase")]
pub struct QuizConfig {
    /// 指定章节（优先于 subject_id）
    pub unit_id: Option<i64>,
    pub subject_id: Option<i64>,
    /// 限定题型，空表示全部
    #[serde(default)]
    pub types: Vec<String>,
    /// 抽取题数
    pub count: u32,
    /// 是否随机打乱
    pub randomize: Option<bool>,
}
