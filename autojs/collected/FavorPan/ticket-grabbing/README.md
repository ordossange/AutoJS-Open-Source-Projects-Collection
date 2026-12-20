# TicketGrabbing
- 猫眼
- 纷玩岛（可购演唱会和猫眼有一定互补性，很多猫眼没有大麦有的在纷玩岛也能买，**已支持**）
  - 纷玩岛抢票周期长，不会秒空，比拼的是耐性，**更能发挥脚本自动化的优势**，今日实测五月天晚了十分钟去依然**成功抢到**655*2
- 大麦（**卡点抢票已支持**，限非选座演出；余票监控+邮件通知见 ticket-notice/，欢迎反馈调通情况）

## 声明
本项目脚本仅模拟人工操作，解放双手，最大化减少购票繁杂流程所耗时间，提升购票几率，请支持官方，抵制黄牛囤票！

## 环境
基于AutoX.js(安卓平台上的JavaScript自动化工具)

源码地址：https://github.com/autox-community/AutoX （原 kkevsekk1/AutoX 已失效，项目现由社区维护）

官方文档：https://autox-community.github.io/AutoX_Docs/

开发调试版本包：https://github.com/autox-community/AutoX/releases/tag/v6.6.8

## APK 国内下载

AutoX.js v6.6.8 三种架构的 APK 已搬运至本仓库 [Release](https://github.com/FavorPan/ticket-grabbing/releases/tag/AutoX-v6.6.8)，也可直接下载：

- [arm64-v8a 版（现代手机选这个，73MB）](https://github.com/FavorPan/ticket-grabbing/releases/download/AutoX-v6.6.8/Autox-v6-arm64-v8a-release-v6.6.8.apk)
- [armeabi-v7a 版（老式 32 位手机，69MB）](https://github.com/FavorPan/ticket-grabbing/releases/download/AutoX-v6.6.8/Autox-v6-armeabi-v7a-release-v6.6.8.apk)
- [universal 版（通用，89MB）](https://github.com/FavorPan/ticket-grabbing/releases/download/AutoX-v6.6.8/Autox-v6-universal-release-v6.6.8.apk)


## 更新进度
当前可用脚本：
- MaoYanGoNew.js 卡点抢票 提前停留在详情页启动，开票瞬间自动点击进入抢票（需提前预约并预填信息）
- MaoYanMonitor.js 余票监控 设定目标最高票价，发现更低的票直接进入抢票（已支持观演人自动选择、**刷新自动点击**、成功**webhook通知**和**响铃通知**；无需配置绝对坐标，更加通用化）
- FenWanDaoGo.js 卡点抢票，余票不断重试
- DaMaiGo.js 大麦卡点抢票（限非选座演出）：自动购票、选票档和数量、提交订单，调试模式停在订单页前。大麦风控较严，脚本仅模拟人工点击，注意使用频率

## 常见问题
建议在正式使用之前调试走完全流程

### 余票监控程序启动了之后没反应？
#### 情况一：autoxjs票档区域未解析
由于 AutoX.js 的原因，少数情况下中间票档区域刷新出来后没有触发界面元素分析，程序找不到中间的票档
**异常情况**：这种时候启动之后左上方控制台会有一行日志“请主动点击中间票档区域缺票登记刷新dom！！！”，点一个缺货登记，再关闭那个弹窗就 OK了，程序会自动继续跑

![image](https://github.com/Pactum7/ticket-grabbing/assets/45119228/3a7e536b-6f82-41e2-bf47-b2c599599978)

这才是**正常情况：**

![image](https://github.com/Pactum7/ticket-grabbing/assets/45119228/16ce51c3-27b1-4d21-a79e-f240d79ca7f8)


#### 情况二：autoxjs不同品牌系统页面解析结果有细微差异
分析日志和代码执行流程，根据实际情况微调即可

