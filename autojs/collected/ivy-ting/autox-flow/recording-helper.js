// Recording Helper - 运行在 MAIN world
// 负责监听页面事件并捕获用户操作

console.log('[Recording Helper] Recording helper loaded in MAIN world');

let isRecording = true;
let currentUrl = window.location.href; // 记录当前 URL
let clickListener = null;
let inputListener = null;
let statusCheckListener = null;
let stopListener = null;

// 检测属性值是否包含动态特征（随机字符）
function isDynamicValue(value) {
  if (!value || typeof value !== 'string') return false;
  
  // 检测常见的动态特征
  const dynamicPatterns = [
    // 包含大量数字和字母混合的随机字符串
    /[a-zA-Z0-9]{20,}/,
    // 包含 UUID 格式
    /[a-f0-9]{8}-[a-f0-9]{4}-[a-f0-9]{4}-[a-f0-9]{4}-[a-f0-9]{12}/i,
    // 包含时间戳
    /\d{10,13}/,
    // 包含随机哈希
    /[a-f0-9]{32}/i
  ];
  
  return dynamicPatterns.some(pattern => pattern.test(value));
}

// 获取稳定的选择器
function getStableAttribute(el) {
  // 已知的稳定属性列表
  const stableAttributes = [
    'id', 'name', 'type', 'value', 'placeholder', 
    'href', 'src', 'alt', 'title', 'aria-label',
    'role', 'data-testid', 'data-cy', 'data-qa'
  ];
  
  for (const attrName of stableAttributes) {
    const attr = el.getAttribute(attrName);
    if (attr && !isDynamicValue(attr)) {
      return { name: attrName, value: attr };
    }
  }
  
  return null;
}

// 生成选择器
function generateSelector(el) {
  console.log('[Recording Helper] 生成选择器，元素:', el.tagName, el);
  
  // 1. 优先使用 ID（最稳定）
  if (el.id && typeof el.id === 'string' && el.id.trim() !== '') {
    const id = el.id.trim();
    if (!isDynamicValue(id)) {
      console.log('[Recording Helper] 使用 ID 选择器:', id);
      return `#${id}`;
    }
  }
  
  // 2. 使用稳定的属性
  const stableAttr = getStableAttribute(el);
  if (stableAttr) {
    const selector = `[${stableAttr.name}="${stableAttr.value}"]`;
    console.log('[Recording Helper] 使用稳定属性选择器:', selector);
    return selector;
  }
  
  // 3. 使用 class + tag（通常比较稳定）
  if (el.className && typeof el.className === 'string' && el.className.trim() !== '') {
    const classes = el.className.trim().split(/\s+/).filter(c => c && !isDynamicValue(c));
    if (classes.length > 0) {
      const selector = `${el.tagName.toLowerCase()}.${classes[0]}`;
      console.log('[Recording Helper] 使用 class 选择器:', selector);
      return selector;
    }
  }
  
  // 4. 使用 name 属性（针对表单元素）
  if (el.name && typeof el.name === 'string' && el.name.trim() !== '') {
    const name = el.name.trim();
    if (!isDynamicValue(name)) {
      const selector = `${el.tagName.toLowerCase()}[name="${name}"]`;
      console.log('[Recording Helper] 使用 name 选择器:', selector);
      return selector;
    }
  }
  
  // 5. 使用 type 属性
  if (el.type && typeof el.type === 'string') {
    const selector = `${el.tagName.toLowerCase()}[type="${el.type}"]`;
    console.log('[Recording Helper] 使用 type 选择器:', selector);
    return selector;
  }
  
  // 6. 最后使用 XPath（作为后备方案）
  console.log('[Recording Helper] 使用 XPath 选择器');
  return getXPath(el);
}

function getXPath(el) {
  if (!el) return '';
  
  if (el.id && typeof el.id === 'string' && el.id.trim() !== '') {
    return `//*[@id="${el.id}"]`;
  }
  
  if (el === document.body) {
    return '/html/body';
  }
  
  const ix = Array.from(el.parentNode.children)
    .filter(child => child.tagName === el.tagName)
    .indexOf(el);
  
  return `${getXPath(el.parentNode)}/${el.tagName.toLowerCase()}[${ix + 1}]`;
}

// 高亮元素
function highlightElement(el) {
  const originalBg = el.style.backgroundColor;
  const originalBorder = el.style.border;
  el.style.backgroundColor = '#ffff00';
  el.style.border = '2px solid red';
  setTimeout(() => {
    el.style.backgroundColor = originalBg;
    el.style.border = originalBorder;
  }, 500);
}

// 检查 URL 变化并添加激活 Tab 页步骤
function checkUrlChange() {
  const newUrl = window.location.href;
  
  if (newUrl !== currentUrl) {
    console.log('[Recording Helper] URL 变化:', currentUrl, '->', newUrl);
    
    // 添加激活 Tab 页步骤
    const switchTabAction = {
      type: 'switchTab',
      url: newUrl,
      timestamp: Date.now()
    };
    
    console.log('[Recording Helper] 发送激活 Tab 页动作:', switchTabAction);
    window.postMessage({ type: 'RPA_SAVE_ACTION', data: switchTabAction }, '*');
    
    // 更新当前 URL
    currentUrl = newUrl;
  }
}

// 监听 Tab 激活事件（用于处理用户切换 Tab）
function handleTabActivation() {
  if (!isRecording) return;
  
  const currentUrl = window.location.href;
  console.log('[Recording Helper] Tab 被激活，当前 URL:', currentUrl);
  
  // 添加激活 Tab 页步骤
  const switchTabAction = {
    type: 'switchTab',
    url: currentUrl,
    timestamp: Date.now()
  };
  
  console.log('[Recording Helper] 发送 Tab 激活动作:', switchTabAction);
  window.postMessage({ type: 'RPA_SAVE_ACTION', data: switchTabAction }, '*');
}

// 处理点击事件
function handleClick(e) {
  if (!isRecording) return;
  
  console.log('[Recording Helper] 捕获到点击事件:', e.target);
  
  // 检查 URL 变化
  checkUrlChange();
  
  const selector = generateSelector(e.target);
  const action = {
    type: 'click',
    url: window.location.href, // 添加当前页面 URL
    selector: selector,
    tagName: e.target.tagName,
    timestamp: Date.now()
  };
  
  console.log('[Recording Helper] 发送点击动作:', action);
  window.postMessage({ type: 'RPA_SAVE_ACTION', data: action }, '*');
  highlightElement(e.target);
}

// 处理输入事件
let inputTimeout = null;
function handleInput(e) {
  if (!isRecording) return;
  
  if (e.target.tagName !== 'INPUT' && e.target.tagName !== 'TEXTAREA') return;
  
  console.log('[Recording Helper] 捕获到输入事件:', e.target, e.target.value);
  
  // 检查 URL 变化
  checkUrlChange();
  
  // 防抖处理
  if (inputTimeout) {
    clearTimeout(inputTimeout);
  }
  
  inputTimeout = setTimeout(() => {
    const selector = generateSelector(e.target);
    const action = {
      type: 'type',
      url: window.location.href, // 添加当前页面 URL
      selector: selector,
      value: e.target.value,
      tagName: e.target.tagName,
      timestamp: Date.now()
    };
    
    console.log('[Recording Helper] 发送输入动作:', action);
    window.postMessage({ type: 'RPA_SAVE_ACTION', data: action }, '*');
    inputTimeout = null;
  }, 500);
}

// 注册事件监听器
function registerEventListeners() {
  console.log('[Recording Helper] 注册事件监听器');
  
  clickListener = handleClick;
  inputListener = handleInput;
  
  document.addEventListener('click', clickListener, true);
  document.addEventListener('input', inputListener, true);
  
  console.log('[Recording Helper] 事件监听器已注册');
}

// 移除事件监听器
function removeEventListeners() {
  console.log('[Recording Helper] 移除事件监听器');
  
  if (clickListener) {
    document.removeEventListener('click', clickListener, true);
    clickListener = null;
  }
  
  if (inputListener) {
    document.removeEventListener('input', inputListener, true);
    inputListener = null;
  }
  
  if (inputTimeout) {
    clearTimeout(inputTimeout);
    inputTimeout = null;
  }
  
  console.log('[Recording Helper] 事件监听器已移除');
}

// 监听来自 Content Script 的消息
function handleContentMessage(event) {
  if (event.source !== window) return;
  
  const { type, data } = event.data;
  
  if (type === 'RPA_STOP_RECORDING') {
    console.log('[Recording Helper] 收到停止录制消息');
    isRecording = false;
    removeEventListeners();
    window.postMessage({ type: 'RPA_STATUS_UPDATE', data: { recording: false } }, '*');
  }
  
  if (type === 'RPA_CHECK_STATUS') {
    window.postMessage({ type: 'RPA_STATUS_UPDATE', data: { recording: isRecording } }, '*');
  }
  
  if (type === 'RPA_START_RECORDING') {
    console.log('[Recording Helper] 收到开始录制消息');
    isRecording = true;
    registerEventListeners();
    // 初始化当前 URL
    currentUrl = window.location.href;
    console.log('[Recording Helper] 初始化 URL:', currentUrl);
    window.postMessage({ type: 'RPA_STATUS_UPDATE', data: { recording: true } }, '*');
  }
}

statusCheckListener = handleContentMessage;
stopListener = handleContentMessage;
startListener = handleContentMessage;
window.addEventListener('message', statusCheckListener);

// 立即注册事件监听器
registerEventListeners();

// 监听 URL 变化（用于处理单页应用内的导航）
let lastUrl = window.location.href;
const urlCheckInterval = setInterval(() => {
  if (window.location.href !== lastUrl) {
    console.log('[Recording Helper] 检测到 URL 变化:', lastUrl, '->', window.location.href);
    checkUrlChange();
    lastUrl = window.location.href;
  }
}, 500);

// 监听页面可见性变化（用于检测 Tab 切换）
document.addEventListener('visibilitychange', () => {
  if (!document.hidden && isRecording) {
    console.log('[Recording Helper] 页面变为可见（Tab 被激活）');
    handleTabActivation();
  }
});

console.log('[Recording Helper] Recording helper initialized');
