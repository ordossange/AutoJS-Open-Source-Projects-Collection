# AutoJS 开源项目合集

本仓库收集 GitHub 上各作者的 AutoJS 相关开源项目，全部放在 [`autojs/`](./autojs/) 文件夹中。

> **实际规模：3578 个 GitHub 仓库**（31 个精选项目 + 3547 个全量收集仓库），外加 3 套离线文档镜像（不计入仓库统计）。仓库简介中「31 个 AutoJS 开源项目」仅指单独整理在 `engines/`、`tools/`、`scripts/` 的精选项目，并非本合集的全部数量。

## 项目范围与分类

| 分类 | 数量 | 目录 | 说明 |
|---|---:|---|---|
| 精选项目 | 31 | [`autojs/engines/`](./autojs/engines/)、[`autojs/tools/`](./autojs/tools/)、[`autojs/scripts/`](./autojs/scripts/) | 核心引擎 / IDE / 客户端（8）、工具 / 框架 / 文档 / 扩展（4）、脚本与脚本合集（19）；完整表格见 [autojs/README.md](./autojs/README.md) |
| 全量收集 | 3547 | [`autojs/collected/`](./autojs/collected/) | 按 `collected/<原作者>/<仓库名>/` 保存源码快照；完整索引（原作者、仓库地址、Stars、语言、协议、简介）见 [autojs/collected/README.md](./autojs/collected/README.md) |
| 离线文档镜像 | 3 套 | 见下方「文档离线镜像」 | Auto.js 4、Auto.js Pro、AutoJs6 三套不同文档分别存放；非 GitHub 仓库快照，不计入 3578 |
| **仓库合计** | **3578** | [`autojs/`](./autojs/) | 累计约 6.8 万 Stars |

每个项目均为对应仓库默认分支最新提交当天的源码快照（不含 `.git` 历史）；所有版权与开源协议归原作者所有，请遵循各项目自带的 LICENSE 与说明使用。含真实密钥 / 凭据的文件在推送前已脱敏或替换为占位说明。

## 核心项目核对清单（14 项）

下表按「最近活跃时间」降序排列，**数据更新于 2026 年 10 月 9 日**；表中日期为预估值，实际时间可能存在出入。未找到的信息统一写「未找到」，未补充推测内容。**Auto.js Pro 7/8/9 为付费版本，其余为免费开源版本。**

| 项目名称 | 仓库地址 | README 中是否出现 | 相关说明 | 最近活跃时间 | 版本/授权状态 |
|---|---|---|---|---|---|
| AutoJs6（AutoJs6 / SuperMonster003） | https://github.com/SuperMonster003/AutoJs6 | 是（`autojs/README.md` 精选索引） | 收录于 `autojs/engines/SuperMonster003/AutoJs6/`；MPL-2.0；简介注明「已停止维护，最终版本 6.8.1」 | 2026/12/05 | 免费开源版本（MPL-2.0；最终版 6.8.1，已停止维护） |
| AutoX（Autox.js v7 / aiselp） | https://github.com/aiselp/AutoX | 否 | 地址经 GitHub 核验，根目录 README 标题为 `# Autox.js v7`；本合集未收录 | 2026/10/09 | 免费开源版本 |
| Autoxjs_v6_ozobi（Autox.js v6_ozobi / ozobiozobi） | https://github.com/ozobiozobi/Autoxjs_v6_ozobi | 是（`autojs/README.md` 精选索引） | 收录于 `autojs/engines/ozobiozobi/Autoxjs_v6_ozobi/`；协议 NOASSERTION；README 标注「基于 AutoX v6.5.8 魔改」 | 2026/04/16 | 免费开源版本（协议 NOASSERTION） |
| AutoJs4（AutoJs4 / SuperMonster003） | https://github.com/SuperMonster003/AutoJs4 | 是（`autojs/collected/README.md` 全量索引） | 收录于 `autojs/collected/SuperMonster003/AutoJs4/`；Auto.js 4.1.1 alpha2 复刻，已停止维护、GitHub 显示已归档 | 2026/03/15 | 免费开源版本（协议：其他/未声明；已停止维护） |
| AutoX（Autox.js v6 / autox-community） | https://github.com/autox-community/AutoX | 是（`autojs/README.md` 精选索引） | 收录于 `autojs/engines/autox-community/AutoX/`；协议 NOASSERTION；README 说明为原版备份 | 2025/11/29 | 免费开源版本（协议 NOASSERTION） |
| Auto.js（Auto.js M / TonyJiangWJ） | https://github.com/TonyJiangWJ/Auto.js | 是（`autojs/README.md` 精选索引） | 收录于 `autojs/engines/TonyJiangWJ/Auto.js/`；协议 NOASSERTION | 2025/08/22 | 免费开源版本（协议 NOASSERTION） |
| AutoX（Autox.js / kkevsekk1） | https://github.com/kkevsekk1/AutoX（见 `autojs/collected/wilinz/AutoX.js/README.md` 引用；当前 GitHub 返回 404） | 否（仅作为其他项目 README 的引用链接出现） | 本合集未收录该仓库源码；具体协议未找到 | 2024/11/14 | 免费开源版本（具体协议：未找到） |
| AutoX（Autox.js v6 / wilinz / aiselp） | https://github.com/wilinz/AutoX.js | 是（`autojs/collected/README.md` 全量索引） | 收录于 `autojs/collected/wilinz/AutoX.js/`；协议「其他/未声明」；清单所列 `wilinz / aiselp` 与该仓库的对应关系未找到明确记录 | 2024/06/27 | 免费开源版本（协议：其他/未声明） |
| autojs4（Auto.js / blackcd318） | https://github.com/blackcd318/autojs4 | 是（`autojs/collected/README.md` 全量索引） | 收录于 `autojs/collected/blackcd318/autojs4/`；协议未声明；基于 autojs4.1.1alpha2 修改 | 2023/07/31 | 免费开源版本（协议未声明） |
| openautojs（OpenAuto.js / openautojs） | https://github.com/openautojs/openautojs | 是（`autojs/README.md` 精选索引） | 收录于 `autojs/engines/openautojs/openautojs/`；GPL-3.0 | 2023/04/16 | 免费开源版本（GPL-3.0） |
| Auto.js Pro 9（AutoJsPro / hyb1996） | 未找到 | 否 | 未找到对应公开仓库地址；本合集未收录 | 2023/02/09 | 付费版本 |
| Auto.js Pro 8（AutoJsPro / hyb1996） | 未找到 | 否 | 未找到对应公开仓库地址；本合集未收录 | 2021/07/24 | 付费版本 |
| Auto.js（Auto.js / hyb1996） | https://github.com/clearw5/Auto.js（原 `https://github.com/hyb1996/Auto.js`，当前 GitHub 返回 404） | 是（`autojs/README.md` 精选索引，记录为 `clearw5/Auto.js`） | 收录于 `autojs/engines/clearw5/Auto.js/`（已归档，仅保留 README 说明）；README 写明「本仓库为 Auto.js 4.1 的开源代码，从 Auto.js Pro 开始不再开源，现删除本仓库所有源代码」 | 2020/03/13 | 免费开源版本（MPL-2.0 附加非商业性使用条款；源码已删除） |
| Auto.js Pro 7（Auto.js / hyb1996） | 未找到 | 否 | 未找到对应公开仓库地址；本合集未收录 | 2019/07/08 | 付费版本 |

> 「README 中是否出现」按更新前的索引 README（根目录 `README.md`、`autojs/README.md`、`autojs/collected/README.md`）核对：共 9 项已收录在索引中（精选 6 项、全量 3 项），5 项未收录；本次更新后根目录 `README.md` 已补入上表。完整逐项核对说明见工作区报告 `Auto.js项目清单核对表.md`。

## 文档离线镜像

Auto.js 4、Auto.js Pro、AutoJs6 是三套不同的文档，内容互不相同，分别存放在各自对应位置；均为原站完整镜像，保留原排版与目录顺序，不依赖原站：

- **Auto.js 4 文档**（docsify 原站）：`autojs/collected/SuperMonster003/AutoJs4-Documentation/api/`（46 个文件）
- **Auto.js Pro 文档**（<http://autojs.cc/> 全站镜像，VuePress 2，213 个页面）：[`autojs/tools/Auto.js-Pro-Documentation/`](./autojs/tools/Auto.js-Pro-Documentation/)
- **AutoJs6 文档**（docsify 原站，209 篇，与 <https://supermonster003.github.io/AutoJs6-Documentation/> 逐字节一致）：`autojs/tools/SuperMonster003/AutoJs6-Documentation/api/`

本地阅读：进入对应目录执行 `python -m http.server 8000`，浏览器打开 <http://localhost:8000> 即可。文档镜像不计入 3578 个仓库统计。

## 检索与筛选说明

在 GitHub 上共检索到 5200 个关键词相关的仓库，按「名称、简介或 README 确实提及 AutoJS 相关」的标准，最终收录 3578 个。其余没有收录的原因：

- 空仓库 / 无任何文件：349 个
- 单个仓库超过 10MB（合计约 60.5GB）：774 个已逐个核查源码，其中 356 个确认含 AutoJS / JS 脚本代码的已补录，剩余 418 个仅 README 提及而无代码证据或无关，未收录
- 10MB 以内但与 AutoJS 无关的误命中：855 个

详见 [autojs/README.md](./autojs/README.md)。
