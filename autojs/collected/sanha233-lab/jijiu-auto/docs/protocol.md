# 接口说明

平台前端为 ASP.NET MVC，所有接口位于 `https://jijiu.jshvc.edu.cn`。
以下内容由分析 `/Home/testOnline` 页面内联脚本与 `/Content/js/base.js` 得出，
并经实际请求验证。

## 登录

```
POST /ApiTheory/UserCheckLogin
Content-Type: application/x-www-form-urlencoded

UserName=<urlencode(base64)>&UserPwd=<urlencode(base64)>
```

注意 Base64 结果还要做 URL 编码：`+` `/` `=` 在表单里会被解析坏。

两个字段均使用 **AES-128-ECB / PKCS7** 加密后再 Base64：

| 项 | 值 |
|---|---|
| 密钥 | `B5B40C6EF9B9187D`（16 字节，ASCII） |
| 模式 | ECB |
| 填充 | PKCS7 |
| 输出 | Base64 |

密钥硬编码在 `base.js` 的 `AES_SECRET_KEY` 中，客户端可读，**不构成任何保密性**。

成功返回：

```json
{ "code": 200, "data": { "SchoolName": "...", "RealName": "..." } }
```

## 取题

```
GET /ApiTheory/getTheoryPractice
```

返回 45 道题，`otherdata` 是本次试卷编号：

```json
{
  "code": 200,
  "data": [
    {
      "Id": 459,
      "TypeId": 1,
      "Question": "误服强酸后，以下处理方法中，不正确的是（ ）。",
      "Answer": "选项A&选项B&选项C&选项D&选项E",
      "TrueAnswer": "D"
    }
  ],
  "otherdata": 12345
}
```

**关键点**：`TrueAnswer` 就是正确答案，后端原样下发给前端。
页面渲染时只用了 `Answer`（按 `&` 拆分成选项），从未使用 `TrueAnswer`。

- `TypeId` 1 = 单选，2 = 多选
- 多选答案形如 `"AB"`，单选形如 `"D"`

## 交卷

```
POST /ApiTheory/TheoryPracticeSubmit
Content-Type: application/json;charset=UTF-8

{
  "Id": <试卷编号>,
  "submitPaper": [
    { "Id": 459, "index": 1, "Answer": "D" }
  ]
}
```

返回：

```json
{ "code": 1, "data": { "Score": 100, "ErrorCount": 0, "Theory_TestId": 84368 } }
```

注意 `code` 的实际类型并不统一：登录可能返回数字 `200`，交卷返回数字 `1`，其它接口有时是字符串 `"200"`。客户端一律转成字符串再比较，否则判断会失效。

## 其它接口

| 用途 | 方法与路径 |
|---|---|
| 今日剩余次数 | `GET /ApiTheory/VerifyDailyAnswerNumber` → `data: "yes" / "no"` |
| 错题答案 | `GET /ApiTheory/getTheoryPracticeErrorQuestions?Id=<Theory_TestId>` |
| 错题榜 | `GET /ApiTheory/getWrongQuestionRankingPageList?page=&limit=` |
| 我的错题集 | `GET /ApiTheory/getErrorQuestionSetPageList?page=&limit=` |
| 自测记录 | `GET /ApiTheory/getZsTheory_TestPageList?page=&limit=` |

错题榜接口同样返回 `TrueAnswer` 与 `ErrorRate`（错误率），
可用来反向构建整份题库的答案表。

## 计分

每次 45 题，单选 40 道 × 2 分，多选 5 道 × 4 分，满分 100。
达到 85 分的容错条件是 `单选错数 + 2 × 多选错数 ≤ 7`。
