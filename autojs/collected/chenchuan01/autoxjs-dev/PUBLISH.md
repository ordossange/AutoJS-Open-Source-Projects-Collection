# AutoX.js Dev Skill 发布指南

## 方法一：通过 GitHub 发布（推荐）

### 1. 创建 GitHub 仓库

```bash
cd /usr/software/repository/autoxjs/autoxjs-dev
git init
git add .
git commit -m "Initial commit: AutoX.js v6 Dev Skill"
```

### 2. 推送到 GitHub

```bash
# 创建远程仓库后
git remote add origin https://github.com/你的用户名/autoxjs-dev-skill.git
git branch -M main
git push -u origin main
```

### 3. 其他终端安装

在其他终端的 Claude Code 中运行：

```bash
# 方式 1: 直接从 GitHub 安装
git clone https://github.com/你的用户名/autoxjs-dev-skill.git ~/.claude/skills/autoxjs-dev

# 方式 2: 使用符号链接（如果有共享目录）
ln -s /path/to/autoxjs-dev ~/.claude/skills/autoxjs-dev
```

## 方法二：打包分发

### 1. 创建发布包

```bash
cd /usr/software/repository/autoxjs
tar -czf autoxjs-dev-skill-v1.0.0.tar.gz autoxjs-dev/
```

### 2. 分发安装包

将 `autoxjs-dev-skill-v1.0.0.tar.gz` 复制到其他终端，然后：

```bash
# 解压到 skills 目录
cd ~/.claude/skills
tar -xzf /path/to/autoxjs-dev-skill-v1.0.0.tar.gz
```

## 方法三：通过共享目录

如果多个终端共享同一个文件系统（如 NFS、云盘）：

```bash
# 在每个终端创建符号链接
ln -s /共享路径/autoxjs-dev ~/.claude/skills/autoxjs-dev
```

## 方法四：发布到 Claude Skills 市场（官方）

目前 Claude Code Skills 市场尚未完全开放，但你可以：

1. 关注 Anthropic 官方公告
2. 准备好符合规范的 Skill 文件
3. 等待官方发布渠道开放

## 验证安装

安装后，在 Claude Code 中运行：

```bash
# 查看已安装的 skills
ls ~/.claude/skills/

# 测试 skill
# 直接询问 AutoX.js 相关问题即可自动触发
```

## 文件结构要求

确保 Skill 目录包含以下文件：

```
autoxjs-dev/
├── SKILL.md          # Skill 主文档（必需）
├── metadata.json     # 元数据（必需）
├── _meta.json        # 发布信息（可选）
└── PUBLISH.md        # 本文档（可选）
```

## 更新 Skill

### 本地更新

```bash
cd ~/.claude/skills/autoxjs-dev
git pull origin main
```

### 手动更新

1. 下载新版本的压缩包
2. 备份旧版本：`mv ~/.claude/skills/autoxjs-dev ~/.claude/skills/autoxjs-dev.bak`
3. 解压新版本到 `~/.claude/skills/autoxjs-dev`

## 注意事项

1. **路径一致性**：确保所有终端的 Skill 安装路径为 `~/.claude/skills/autoxjs-dev`
2. **权限问题**：确保文件具有读取权限 `chmod -R 755 ~/.claude/skills/autoxjs-dev`
3. **重启 Claude Code**：安装或更新后，重启 Claude Code 以加载新的 Skill
4. **API 数据路径**：如果使用绝对路径，需要在每个终端调整 `metadata.json` 中的 `api_data_path`

## 推荐方案

**对于个人多终端使用**：
- 使用 GitHub 私有仓库 + git clone

**对于团队共享**：
- 使用 GitHub 公开仓库或企业内部 Git 服务器

**对于离线环境**：
- 使用 tar.gz 打包分发
