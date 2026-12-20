#!/bin/bash
# GitHub仓库快速设置脚本
# 创建仓库并推送现有内容

echo "======================================"
echo "🚀 GitHub仓库快速设置"
echo "======================================"
echo ""

# 检查GitHub Token
if [ -z "$GITHUB_TOKEN" ]; then
    echo "⚠️  需要GitHub Token"
    echo ""
    echo "获取方法："
    echo "1. 访问 https://github.com/settings/tokens"
    echo "2. 点击 'Generate new token (classic)'"
    echo "3. 勾选以下权限："
    echo "   ✅ repo (完整仓库访问)"
    echo "4. 点击 Generate token"
    echo "5. 复制生成的token"
    echo ""
    echo "然后运行："
    echo "   export GITHUB_TOKEN='你的token'"
    echo "   ./setup-github-repo.sh"
    echo ""
    exit 1
fi

cd ~/.openclaw/workspace/openclaw-real-estate

echo "📦 准备推送文件..."
echo ""

# 配置git
git config user.email "bot@openclaw.ai"
git config user.name "OpenClaw Bot"

# 添加所有文件
git add -A

# 提交
git commit -m "Initial commit: 房产内容采集系统 $(date '+%Y-%m-%d')" 2>/dev/null || echo "已是最新"

# 检查远程仓库
if ! git remote | grep -q "origin"; then
    echo "🔧 设置GitHub仓库..."
    
    # 尝试创建仓库（如果用户是zheng）
    curl -s -H "Authorization: token $GITHUB_TOKEN" \
        -H "Accept: application/vnd.github.v3+json" \
        -X POST \
        -d '{
            "name": "openclaw-real-estate",
            "description": "房产内容自动采集 - AI生成日报",
            "private": false,
            "auto_init": false
        }' \
        https://api.github.com/user/repos
    
    # 获取用户名
    USERNAME=$(curl -s -H "Authorization: token $GITHUB_TOKEN" \
        https://api.github.com/user | grep -o '"login": "[^"]*"' | cut -d'"' -f4)
    
    # 添加远程仓库
    git remote add origin "https://$GITHUB_TOKEN@github.com/$USERNAME/openclaw-real-estate.git"
    echo "✅ 远程仓库已设置"
fi

# 推送
echo "☁️  推送到GitHub..."
git push -u origin master 2>/dev/null || git push -u origin main 2>/dev/null

if [ $? -eq 0 ]; then
    echo ""
    echo "======================================"
    echo "✅ 设置完成！"
    echo "======================================"
    echo ""
    USERNAME=$(curl -s -H "Authorization: token $GITHUB_TOKEN" \
        https://api.github.com/user | grep -o '"login": "[^"]*"' | cut -d'"' -f4)
    echo "📁 仓库地址："
    echo "   https://github.com/$USERNAME/openclaw-real-estate"
    echo ""
    echo "📱 手机查看："
    echo "   下载GitHub App 或 浏览器访问"
    echo ""
else
    echo "❌ 推送失败，请检查："
    echo "   1. GITHUB_TOKEN是否正确"
    echo "   2. 网络连接"
    echo "   3. 仓库是否已存在"
fi
