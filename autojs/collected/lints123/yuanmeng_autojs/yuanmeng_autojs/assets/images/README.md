# 截图模板说明

此目录用于存放图像识别所需的截图模板。

## 截图要求

- **分辨率**: 必须与手机屏幕分辨率一致
- **格式**: PNG 格式（推荐）或 JPG
- **内容**: 只截取按钮/图标本身，不要包含过多背景

## 目录结构

```
images/
├── main_lobby/          # 主大厅相关
│   └── lobby_flag.png   # 主大厅特征图（必需）
│
├── buttons/             # 按钮截图
│   ├── mail_btn.png     # 邮件按钮
│   ├── task_btn.png     # 任务按钮
│   ├── sign_btn.png     # 签到入口
│   ├── claim_btn.png    # 领取按钮
│   ├── claim_all_btn.png # 一键领取
│   ├── close_btn.png    # 关闭按钮
│   ├── confirm_btn.png  # 确认按钮
│   └── back_btn.png     # 返回按钮
│
├── icons/               # 图标截图
│   ├── game_icon.png    # 桌面图标
│   ├── red_dot.png      # 红点提示
│   ├── gold_coin.png    # 金币
│   ├── diamond.png      # 钻石
│   └── star.png         # 星星
│
├── popups/              # 弹窗截图
│   ├── update_popup.png # 更新提示
│   ├── network_error.png # 网络错误
│   ├── reward_popup.png # 奖励弹窗
│   ├── activity_popup.png # 活动弹窗
│   └── announcement.png # 公告弹窗
│
└── tasks/               # 任务相关
    ├── daily_task.png   # 每日任务标签
    ├── weekly_task.png  # 每周任务标签
    ├── achievement.png  # 成就标签
    ├── task_completed.png # 已完成标识
    └── task_claimable.png # 可领取标识
```

## 截图步骤

1. 进入游戏
2. 使用手机截图功能截取整个屏幕
3. 使用图片编辑工具裁剪出按钮/图标部分
4. 保存为对应文件名
5. 复制到此目录

## 注意事项

- 游戏更新后可能需要重新截图
- 不同分辨率手机需要不同的截图模板
- 截图时避免截取动态效果（如闪烁、动画）
