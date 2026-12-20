# AI必看.md

## 项目信息
- 项目名: 开放大学自动刷课
- 目标平台: 国开 (lms.ouchn.cn)
- 主脚本: 自动刷课.user.js (油猴脚本)

## 关键技术发现

### 国开认证机制
- 使用Session Cookie认证，`credentials: 'include'` 依赖浏览器自动携带
- `unsafeWindow.globalData` 包含 user.id, user.orgId, course.id 等关键信息
- 视频播放统计 `postOnlineVideos` 需要 userId, orgId 等字段（来自globalData）
- **结论：每个账号需要独立的浏览器登录态，无法纯Token切换**

### API接口清单
- `GET /api/my-courses` - 获取课程列表
- `GET /api/courses/{id}/modules` - 获取课程模块
- `GET /api/course/{id}/all-activities` - 获取所有活动
- `GET /api/course/{id}/activity-reads-for-user` - 获取已完成活动
- `GET /api/course/{id}/my-completeness` - 获取完成度
- `POST /api/course/activities-read/{id}` - 标记活动已读
- `POST /statistics/api/online-videos` - 提交视频观看统计
- `POST /api/topics` - 发帖
- `POST /api/topics/{id}/replies` - 回帖

### 现有代码结构
- `ApiController` 类：所有API调用的封装，依赖浏览器Cookie
- `AutoCourseHelper` 类：主控制器，UI面板+业务逻辑
- `Storage` 对象：GM_setValue/GM_getValue 封装
- 视频播放：需要 globalData 中的 userId/orgId/courseId
- 形考答题：依赖AI API（DeepSeek/OpenAI），有独立设置

### 踩坑记录
- `:contains()` 是jQuery伪选择器，原生DOM不支持
- 形考任务需独立标志 `_examAutoRunning`，不能污染首页运行状态
- 页面类型检测应优先基于URL hash判断
- `completeness !== 'part'` 才是真正完成的判断条件
- 形考提交后页面自动跳转到分数页(exam_score)，此时progress中currentIdx已指向下一题，但页面仍停留在上一题的分数页。`_resumeExamAuto`检测到exam_score时必须直接导航到当前形考答题页，而非当作"非形考页面"重试后跳过。否则会出现每隔一题失败的规律性bug(10个5个失败)
- CSS选择器中ID以数字开头(如`65507208_0`)是无效的，必须用`document.getElementById()`替代`querySelector('#...')`
- 完形填空/匹配题在答题页使用`<select>`下拉框(ng-model绑定)，在分数页使用radio子题目，需分别处理
- AngularJS的select元素需要通过scope设置`subject.sub_subjects[idx].answeredOption`才能正确更新视图
