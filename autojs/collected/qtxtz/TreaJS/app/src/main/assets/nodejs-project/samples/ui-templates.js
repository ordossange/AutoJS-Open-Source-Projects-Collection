// TreaJs · UI 模板示例
// 演示如何通过 ui.showTemplate 启动 Element Plus 桌面控制台 / FrozenUI 移动 UI
// 注意: 模板启动后会打开新 Activity; 关闭 Activity 即关闭模板

console.log('可用的 UI 模板:', ui.listTemplates());

// 1. 启动 Element Plus 桌面控制台
//   - 适合: 平板 / 桌面 / 横屏设备
//   - 提供: 概览、任务、日志、模型、设置 等完整后台
ui.showTemplate('elementplus', JSON.stringify({
  initialTab: 'dashboard',
  title: '我的控制台',
  device: { brand: '示例设备', model: 'X1' }
}));

// 关闭上面那个模板后再启动移动端
// scripts.runtime 异步, 实际使用可加 sleep 或回调
setTimeout(function () {
  ui.showTemplate('frozenui', JSON.stringify({
    user: { name: '小明' },
    initialTab: 'home'
  }));
}, 2000);

// 2. 启动 Vue3 通用编辑器
// ui.showTemplate('vue3', '{}');

console.log('UI 模板已启动, 关闭 Activity 即可退出');
