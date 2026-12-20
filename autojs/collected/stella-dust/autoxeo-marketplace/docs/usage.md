# AutoXEO Marketplace 使用说明

Updated: 2026-05-08

AutoXEO Marketplace 是 AutoXEO 自主品牌的开源插件市场。

项目路径：

```text
marketplace
```

## 商业路径

```text
用户通过 AutoXEO 自有 GEO 看见品牌
-> 试用 autoxeo-creator 或 Marketplace 插件
-> 产生咨询、培训或运营需求
-> AutoXEO 收取服务费
```

## 本地校验

```sh
cd marketplace
npm run check
```

## 公开入口

- `autoxeo-creator`：AutoXEO 元技能，用于按用户诉求生成自定义 GEO/AEO skill、plugin、pack 和 marketplace repo。
- `autoxeo-audit-suite`：综合 GEO 审计套件。
- `autoxeo-visibility-suite`：AI 可见度复测、监控和报告套件。

## Marketplace Source 策略

`.claude-plugin/marketplace.json` 使用 marketplace 根目录内的相对 source。发布态由 `@autoxeo/marketplace` CLI 生成自包含包。

不要在 Marketplace manifest 中使用 `../` 指向 marketplace 根目录之外的相对路径。Claude 插件市场的相对路径应保留在 marketplace 根目录内。
