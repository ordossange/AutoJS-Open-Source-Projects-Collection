#!/bin/bash
# GitHub推送脚本 - 需要填入token后运行

# 填入你的GitHub Token（把下面的xxxx换成你的token）
GITHUB_TOKEN='ghp_paste_your_token_here'

# 验证token
if [ "$GITHUB_TOKEN" = "ghp_paste_your_token_here" ]; then
    echo "❌ 请先编辑此文件，填入你的GitHub Token"
    echo "   文件位置：~/.openclaw/workspace/openclaw-real-estate/push-to-github.sh"
    exit 1
fi

export GITHUB_TOKEN

cd ~/.openclaw/workspace/openclaw-real-estate

# 配置git
git config user.email "bot@openclaw.ai"
git config user.name "OpenClaw Bot"

# 添加所有文件
git add -A

# 提交
git commit -m "Initial commit: 房产采集系统 $(date '+%Y-%m-%d %H:%M')" 2>/dev/null || echo "已是最新"

# 检查远程仓库
if ! git remote | grep -q "origin"; then
    echo "🔗 连接到GitHub..."
    
    # 尝试创建仓库
    curl -s -H "Authorization: token $GITHUB_TOKEN" \
        -H "Accept: application/vnd.github.v3+json" \
        -X POST \
        -d '{"name":"openclaw-real-estate","description":"房产内容自动采集 - AI生成日报","private":false}' \
        https://api.github.com/user/repos > /dev/null
    
    # 获取用户名
    USERNAME=$(curl -s -H "Authorization: token $GITHUB_TOKEN" \
        https://api.github.com/user | grep -o '"login": "[^"]*"' | cut -d'"' -f4)
    
    # 添加远程仓库
    git remote add origin "https://$GITHUB_TOKEN@github.com/$USERNAME/openclaw-real-estate.git"
fi

# 推送
echo "☁️  推送到GitHub..."
git push -u origin main 2>&1

if [ $? -eq 0 ]; then
    echo ""
    echo "======================================"
    echo "✅ 推送成功！"
    echo "======================================"
    USERNAME=$(curl -s -H "Authorization: token $GITHUB_TOKEN" \
        https://api.github.com/user | grep -o '"login": "[^"]*"' | cut -d'"' -f4)
    echo "📁 仓库地址：https://github.com/$USERNAME/openclaw-real-estate"
    echo ""
    echo "📱 手机查看：下载GitHub App"
    echo "💻 电脑查看：浏览器访问上述链接"
else
    echo "❌ 推送失败，检查token是否正确"
fi
