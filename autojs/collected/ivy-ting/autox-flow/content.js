let isRecording = false;

// 1. 监听 Popup 发来的状态切换
try {
  if (typeof chrome !== 'undefined' && chrome.runtime && chrome.runtime.onMessage) {
    chrome.runtime.onMessage.addListener((request, sender, sendResponse) => {
      console.log('[Content Script] 收到消息:', request.type, request);
      
      if (request.type === 'TOGGLE_RECORDING') {
        isRecording = request.status;
        console.log(`[Content Script] 录制状态已更新: ${isRecording}`);
        
        // 添加视觉反馈
        if (isRecording) {
          showRecordingIndicator(true);
          console.log('[Content Script] 开始录制！请在页面上进行点击或输入操作。');
          console.log('[Content Script] 当前页面 URL:', window.location.href);
          console.log('[Content Script] 当前页面名称:', document.title);
          
          // 打印录制的网页信息
          console.log('='.repeat(50));
          console.log('🎥 开始录制');
          console.log('📍 网页名称:', document.title);
          console.log('🔗 网页 URL:', window.location.href);
          console.log('='.repeat(50));
          
          // 通知 recording-helper 开始录制
          window.postMessage({ type: 'RPA_START_RECORDING' }, '*');
        } else {
          showRecordingIndicator(false);
          console.log('[Content Script] 录制停止。');
          
          // 通知 recording-helper 停止录制
          window.postMessage({ type: 'RPA_STOP_RECORDING' }, '*');
        }
        sendResponse({ success: true, status: isRecording });
      }

      if (request.type === 'START_PLAYBACK') {
        startPlayback();
        sendResponse({ status: 'started' });
      }

      if (request.type === 'EXECUTE_STEP') {
        handleExecuteStep(request.step);
        sendResponse({ success: true });
      }
    });
  } else {
    console.warn('[Content Script] chrome.runtime API 不可用，消息监听器未注册');
  }
} catch (error) {
  console.error('[Content Script] 注册消息监听器时出错:', error);
}

// 显示录制指示器
function showRecordingIndicator(show) {
  let indicator = document.getElementById('rpa-recording-indicator');
  
  if (show) {
    if (!indicator) {
      indicator = document.createElement('div');
      indicator.id = 'rpa-recording-indicator';
      indicator.style.cssText = `
        position: fixed;
        top: 10px;
        right: 10px;
        background: rgba(255, 0, 0, 0.9);
        color: white;
        padding: 10px 15px;
        border-radius: 5px;
        z-index: 999999;
        font-family: Arial, sans-serif;
        font-size: 14px;
        font-weight: bold;
        box-shadow: 0 2px 10px rgba(0,0,0,0.3);
        animation: pulse 2s infinite;
      `;
      indicator.textContent = '🔴 正在录制...';
      
      // 添加脉冲动画
      const style = document.createElement('style');
      style.textContent = `
        @keyframes pulse {
          0%, 100% { opacity: 1; }
          50% { opacity: 0.7; }
        }
      `;
      document.head.appendChild(style);
      document.body.appendChild(indicator);
    }
    indicator.style.display = 'block';
  } else {
    if (indicator) {
      indicator.style.display = 'none';
    }
  }
}

// 2. 录制逻辑：监听点击和输入
document.addEventListener('click', (e) => {
  if (!isRecording) {
    console.log('[Content Script] 点击事件被忽略，录制未开启');
    return;
  }
  
  console.log('[Content Script] 捕获到点击事件:', e.target);

  // 获取元素特征
  const selector = generateSelector(e.target);
  console.log('[Content Script] 生成的选择器:', selector);

  const action = {
    type: 'click',
    selector: selector,
    tagName: e.target.tagName,
    timestamp: Date.now()
  };

  console.log('[Content Script] 保存点击动作:', action);
  saveAction(action);
  highlightElement(e.target); // 视觉反馈
}, true); // 使用捕获阶段，确保能捕获所有点击

document.addEventListener('input', (e) => {
  if (!isRecording) {
    console.log('[Content Script] 输入事件被忽略，录制未开启');
    return;
  }
  
  if (e.target.tagName !== 'INPUT' && e.target.tagName !== 'TEXTAREA') return;
  
  console.log('[Content Script] 捕获到输入事件:', e.target, e.target.value);

  const selector = generateSelector(e.target);
  const action = {
    type: 'type',
    selector: selector,
    value: e.target.value,
    tagName: e.target.tagName,
    timestamp: Date.now()
  };

  console.log('[Content Script] 保存输入动作:', action);
  // 使用防抖避免频繁保存
  debouncedSaveAction(action);
}, true); // 使用捕获阶段

// 辅助：保存动作到 Background
function saveAction(action) {
  try {
    if (typeof chrome !== 'undefined' && chrome.runtime && chrome.runtime.sendMessage) {
      chrome.runtime.sendMessage({ type: 'SAVE_ACTION', action: action });
    } else {
      console.warn('chrome.runtime API 不可用，无法保存动作:', action);
    }
  } catch (error) {
    console.error('保存动作时出错:', error);
  }
}

// 防抖函数
let saveTimeout = null;
function debouncedSaveAction(action) {
  if (saveTimeout) {
    clearTimeout(saveTimeout);
  }
  saveTimeout = setTimeout(() => {
    saveAction(action);
    saveTimeout = null;
  }, 500); // 500ms 防抖延迟
}

// 判断选择器类型并查找元素
function findElement(selector) {
  console.log('[Content Script] 查找元素，选择器:', selector);
  
  // 检测是否是 XPath 选择器
  if (selector.startsWith('//') || selector.startsWith('/')) {
    console.log('[Content Script] 检测到 XPath 选择器，使用 document.evaluate');
    try {
      const result = document.evaluate(
        selector,
        document,
        null,
        XPathResult.FIRST_ORDERED_NODE_TYPE,
        null
      );
      const element = result.singleNodeValue;
      if (element) {
        console.log('[Content Script] XPath 查找成功:', element);
        return element;
      } else {
        console.warn('[Content Script] XPath 未找到元素:', selector);
        return null;
      }
    } catch (error) {
      console.error('[Content Script] XPath 查找失败:', error);
      return null;
    }
  } else {
    // 使用 CSS 选择器
    console.log('[Content Script] 使用 CSS 选择器');
    try {
      const element = document.querySelector(selector);
      if (element) {
        console.log('[Content Script] CSS 选择器查找成功:', element);
        return element;
      } else {
        console.warn('[Content Script] CSS 选择器未找到元素:', selector);
        return null;
      }
    } catch (error) {
      console.error('[Content Script] CSS 选择器查找失败:', error);
      return null;
    }
  }
}

// 执行单个步骤（用于跨域任务调度）
// 执行步骤
async function handleExecuteStep(step) {
  console.log('[Content Script] 执行步骤:', step);
  
  try {
    if (step.type === 'wait') {
      await new Promise(resolve => setTimeout(resolve, step.duration || 1000));
    } else if (step.type === 'navigate') {
      // navigate 操作由 background 处理，这里不需要做任何操作
      console.log('[Content Script] navigate 操作由 background 处理');
    } else if (step.type === 'switchTab') {
      // switchTab 操作由 background 处理，这里不需要做任何操作
      console.log('[Content Script] switchTab 操作由 background 处理');
    } else if (step.type === 'click') {
      const element = findElement(step.selector);
      if (element) {
        element.scrollIntoView({ behavior: 'smooth', block: 'center' });
        element.click();
      } else {
        throw new Error(`未找到元素: ${step.selector}`);
      }
    } else if (step.type === 'type') {
      const element = findElement(step.selector);
      if (element) {
        element.scrollIntoView({ behavior: 'smooth', block: 'center' });
        element.value = step.value;
        element.dispatchEvent(new Event('input', { bubbles: true }));
        element.dispatchEvent(new Event('change', { bubbles: true }));
      } else {
        throw new Error(`未找到元素: ${step.selector}`);
      }
    }
    
    // 通知 background 步骤完成
    chrome.runtime.sendMessage({ type: 'STEP_COMPLETED' });
  } catch (error) {
    console.error('[Content Script] 执行步骤时出错:', error);
    chrome.runtime.sendMessage({ 
      type: 'STEP_FAILED',
      payload: { stepIndex: step.index || 0, error: error.message }
    });
  }
}

// 检测属性值是否包含动态特征（随机字符）
function isDynamicValue(value) {
  if (!value || typeof value !== 'string') return false;
  
  // 检测常见的动态特征
  const dynamicPatterns = [
    // 包含 UUID 格式
    /[a-f0-9]{8}-[a-f0-9]{4}-[a-f0-9]{4}-[a-f0-9]{4}-[a-f0-9]{12}/i,
    // 包含时间戳（10位或13位数字）
    /^\d{10,13}$/,
    // 包含随机哈希（32位十六进制）
    /^[a-f0-9]{32}$/i,
    // 包含大量连续数字和字母混合的随机字符串（至少30个字符）
    /[a-zA-Z0-9]{30,}/,
    // 包含明显的随机字符串模式
    /^[a-zA-Z0-9_-]{16,}$/
  ];
  
  return dynamicPatterns.some(pattern => pattern.test(value));
}

// 获取元素的文本内容（用于辅助定位）
function getElementText(el) {
  if (!el) return '';
  
  // 获取直接文本内容（不包括子元素）
  let text = '';
  for (const node of el.childNodes) {
    if (node.nodeType === Node.TEXT_NODE) {
      text += node.textContent.trim();
    }
  }
  
  // 如果没有直接文本，获取所有文本
  if (!text) {
    text = el.textContent?.trim() || '';
  }
  
  // 限制长度
  return text.substring(0, 50);
}

// 获取元素的隐式 ARIA role
function getImplicitRole(el) {
  const tagName = el.tagName.toLowerCase();
  const roleMap = {
    'button': 'button',
    'a': 'link',
    'input': el.type === 'button' || el.type === 'submit' ? 'button' : 'textbox',
    'textarea': 'textbox',
    'select': 'combobox',
    'img': 'img',
    'nav': 'navigation',
    'main': 'main',
    'header': 'banner',
    'footer': 'contentinfo',
    'aside': 'complementary',
    'section': 'region',
    'article': 'article',
    'form': 'form',
    'table': 'table',
    'ul': 'list',
    'ol': 'list',
    'li': 'listitem',
    'h1': 'heading',
    'h2': 'heading',
    'h3': 'heading',
    'h4': 'heading',
    'h5': 'heading',
    'h6': 'heading'
  };
  
  return roleMap[tagName] || null;
}

// 获取元素的可访问名称（Accessible Name）
function getAccessibleName(el) {
  // 1. aria-label
  const ariaLabel = el.getAttribute('aria-label');
  if (ariaLabel) return ariaLabel;
  
  // 2. aria-labelledby
  const ariaLabelledby = el.getAttribute('aria-labelledby');
  if (ariaLabelledby) {
    const labelElement = document.getElementById(ariaLabelledby);
    if (labelElement) return labelElement.textContent?.trim();
  }
  
  // 3. label 元素（针对表单控件）
  if (['input', 'textarea', 'select'].includes(el.tagName.toLowerCase())) {
    const labelText = getLabelText(el);
    if (labelText) return labelText;
  }
  
  // 4. alt 属性（针对图片）
  if (el.tagName.toLowerCase() === 'img') {
    const alt = el.getAttribute('alt');
    if (alt) return alt;
  }
  
  // 5. title 属性
  const title = el.getAttribute('title');
  if (title) return title;
  
  // 6. 文本内容（针对按钮、链接等）
  if (['button', 'a'].includes(el.tagName.toLowerCase())) {
    return getElementText(el);
  }
  
  return null;
}

// 获取表单元素关联的 label 文本
function getLabelText(el) {
  // 方法1: 通过 id 关联
  if (el.id) {
    const label = document.querySelector(`label[for="${el.id}"]`);
    if (label) return label.textContent?.trim();
  }
  
  // 方法2: label 包裹元素
  let parent = el.parentElement;
  while (parent) {
    if (parent.tagName.toLowerCase() === 'label') {
      return parent.textContent?.trim();
    }
    parent = parent.parentElement;
  }
  
  return null;
}

// 生成相对位置的 CSS 选择器
function generateRelativeCSSSelector(el) {
  // 尝试使用父元素的稳定属性 + 子元素的标签和位置
  const parent = el.parentElement;
  if (!parent) return null;
  
  // 获取父元素的稳定标识
  let parentSelector = '';
  
  // 父元素的 ID
  if (parent.id && !isDynamicValue(parent.id)) {
    parentSelector = `#${parent.id}`;
  }
  // 父元素的稳定 class
  else {
    const parentClasses = getStableClasses(parent);
    if (parentClasses.length > 0) {
      parentSelector = `.${parentClasses[0]}`;
    }
  }
  
  if (!parentSelector) return null;
  
  // 获取元素在同类型兄弟中的位置
  const siblings = Array.from(parent.children).filter(child => 
    child.tagName === el.tagName
  );
  const index = siblings.indexOf(el);
  
  if (index === -1) return null;
  
  const tagName = el.tagName.toLowerCase();
  
  // 如果是唯一的同类型元素
  if (siblings.length === 1) {
    return `${parentSelector} > ${tagName}`;
  }
  
  // 使用 nth-of-type
  return `${parentSelector} > ${tagName}:nth-of-type(${index + 1})`;
}

// 生成增强的 XPath（包含更多上下文）
function getEnhancedXPath(el) {
  if (!el) return '';
  
  // 如果有稳定的 ID，直接返回
  if (el.id && !isDynamicValue(el.id)) {
    return `//*[@id="${el.id}"]`;
  }
  
  // 如果是 body，返回
  if (el === document.body) {
    return '/html/body';
  }
  
  const tagName = el.tagName.toLowerCase();
  
  // 尝试使用属性组合
  const attributes = [];
  
  // 添加稳定的 class
  const stableClasses = getStableClasses(el);
  if (stableClasses.length > 0) {
    attributes.push(`contains(@class, "${stableClasses[0]}")`);
  }
  
  // 添加文本内容（针对有文本的元素）
  const text = getElementText(el);
  if (text && text.length > 0 && text.length < 30) {
    attributes.push(`contains(text(), "${text}")`);
  }
  
  // 如果有足够的属性，使用属性组合
  if (attributes.length >= 2) {
    return `//${tagName}[${attributes.join(' and ')}]`;
  }
  
  // 否则使用位置索引
  const parent = el.parentElement;
  if (!parent) return `/${tagName}`;
  
  const siblings = Array.from(parent.children).filter(child => 
    child.tagName === el.tagName
  );
  const index = siblings.indexOf(el);
  
  return `${getEnhancedXPath(parent)}/${tagName}[${index + 1}]`;
}

// 获取稳定的选择器
function getStableAttribute(el) {
  // 已知的稳定属性列表（按优先级排序）
  const stableAttributes = [
    // 最稳定的测试属性
    'data-testid', 'data-test', 'data-cy', 'data-qa', 'data-automation-id',
    // 语义化属性
    'id', 'name', 
    // ARIA 属性
    'aria-label', 'aria-labelledby', 'role',
    // 表单相关
    'type', 'placeholder', 
    // 链接和媒体
    'href', 'src', 'alt', 'title',
    // 其他自定义属性
    'data-id', 'data-name', 'data-key'
  ];
  
  for (const attrName of stableAttributes) {
    const attr = el.getAttribute(attrName);
    if (attr && !isDynamicValue(attr)) {
      return { name: attrName, value: attr };
    }
  }
  
  return null;
}

// 获取稳定的 class 名称
function getStableClasses(el) {
  if (!el.className || typeof el.className !== 'string') return [];
  
  const classes = el.className.trim().split(/\s+/);
  
  // 过滤掉动态 class
  const stableClasses = classes.filter(cls => {
    if (!cls) return false;
    
    // 排除明显的动态 class
    const dynamicClassPatterns = [
      /^css-[a-z0-9]+$/i,  // CSS-in-JS 生成的 class
      /^_[a-z0-9]+$/i,      // 某些框架生成的 class
      /^[a-z]+-[0-9]+$/i,   // 带数字后缀的 class
      /^[a-z0-9]{8,}$/i     // 过长的随机 class
    ];
    
    return !dynamicClassPatterns.some(pattern => pattern.test(cls)) && !isDynamicValue(cls);
  });
  
  return stableClasses;
}

// 辅助：生成选择器（优化版，验证可靠性）
function generateSelector(el) {
  console.log('[Content Script] 生成选择器，元素:', el.tagName, el);
  
  const tagName = el.tagName.toLowerCase();
  
  // 生成候选选择器列表
  const candidates = [];
  
  // 1. 测试属性（最稳定）
  const testAttrs = ['data-testid', 'data-test', 'data-cy', 'data-qa', 'data-automation-id'];
  for (const attr of testAttrs) {
    const value = el.getAttribute(attr);
    if (value && !isDynamicValue(value)) {
      candidates.push(`[${attr}="${value}"]`);
    }
  }
  
  // 2. 稳定的 ID
  if (el.id && typeof el.id === 'string' && el.id.trim() !== '') {
    const id = el.id.trim();
    if (!isDynamicValue(id)) {
      candidates.push(`#${id}`);
    }
  }
  
  // 3. 针对图片，优先使用 alt 属性（比 aria-label 更稳定）
  if (tagName === 'img') {
    const alt = el.getAttribute('alt');
    if (alt && !isDynamicValue(alt)) {
      candidates.push(`img[alt="${alt}"]`);
    }
  }
  
  // 4. 针对表单元素，使用 name 属性
  if (el.name && typeof el.name === 'string' && el.name.trim() !== '') {
    const name = el.name.trim();
    if (!isDynamicValue(name)) {
      candidates.push(`${tagName}[name="${name}"]`);
    }
  }
  
  // 5. 针对表单元素，使用 placeholder
  if (['input', 'textarea'].includes(tagName)) {
    const placeholder = el.getAttribute('placeholder');
    if (placeholder && !isDynamicValue(placeholder)) {
      candidates.push(`${tagName}[placeholder="${placeholder}"]`);
    }
  }
  
  // 6. 使用 title 属性
  const title = el.getAttribute('title');
  if (title && !isDynamicValue(title)) {
    candidates.push(`${tagName}[title="${title}"]`);
  }
  
  // 7. 针对按钮、链接，使用精确文本内容
  const text = getElementText(el);
  if (text && text.length > 0 && text.length < 50) {
    if (['button', 'a'].includes(tagName)) {
      candidates.push(`//${tagName}[normalize-space(text())="${text}"]`);
    }
  }
  
  // 8. 针对表单元素，使用 Label 关联
  if (['input', 'textarea', 'select'].includes(tagName)) {
    const labelText = getLabelText(el);
    if (labelText && !isDynamicValue(labelText)) {
      candidates.push(`//label[contains(text(), "${labelText}")]/following::${tagName}[1]`);
    }
  }
  
  // 9. 使用稳定的 class 组合（至少2个）
  const stableClasses = getStableClasses(el);
  if (stableClasses.length >= 2) {
    const classSelector = stableClasses.slice(0, 2).join('.');
    candidates.push(`${tagName}.${classSelector}`);
  }
  
  // 10. 使用相对位置的 CSS 选择器
  const cssSelector = generateRelativeCSSSelector(el);
  if (cssSelector) {
    candidates.push(cssSelector);
  }
  
  // 11. 使用增强的 XPath（包含更多上下文）
  candidates.push(getEnhancedXPath(el));
  
  // 验证候选选择器，选择第一个能找到元素的
  for (const selector of candidates) {
    try {
      const found = findElement(selector);
      if (found === el) {
        console.log('[Content Script] 验证通过，使用选择器:', selector);
        return selector;
      }
    } catch (e) {
      // 选择器无效，继续尝试下一个
      console.warn('[Content Script] 选择器验证失败:', selector, e);
    }
  }
  
  // 如果所有候选都失败，使用最后一个（增强 XPath）
  const fallbackSelector = candidates[candidates.length - 1];
  console.log('[Content Script] 使用后备选择器:', fallbackSelector);
  return fallbackSelector;
}

// 改进的 XPath 生成函数
function getXPath(el) {
  if (!el) return '';
  
  // 如果有 ID，直接返回
  if (el.id && typeof el.id === 'string' && el.id.trim() !== '') {
    return `//*[@id="${el.id}"]`;
  }
  
  // 如果是 body，返回
  if (el === document.body) {
    return '/html/body';
  }
  
  // 递归生成 XPath
  const ix = Array.from(el.parentNode.children)
    .filter(child => child.tagName === el.tagName)
    .indexOf(el);
  
  return `${getXPath(el.parentNode)}/${el.tagName.toLowerCase()}[${ix + 1}]`;
}

// 辅助：高亮元素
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

// 3. 回放逻辑
async function startPlayback() {
  // 从 background 获取动作列表
  const actions = await new Promise(resolve => {
    try {
      if (typeof chrome !== 'undefined' && chrome.runtime && chrome.runtime.sendMessage) {
        chrome.runtime.sendMessage({ type: 'GET_ACTIONS' }, resolve);
      } else {
        console.warn('chrome.runtime API 不可用，无法获取动作列表');
        resolve([]);
      }
    } catch (error) {
      console.error('获取动作列表时出错:', error);
      resolve([]);
    }
  });

  if (!actions || actions.length === 0) {
    alert('没有可回放的动作！请先录制。');
    return;
  }

  console.log('开始回放，共', actions.length, '步');

  for (let i = 0; i < actions.length; i++) {
    const action = actions[i];
    console.log(`执行步骤 ${i+1}:`, action);

    try {
      const element = document.querySelector(action.selector);
      if (element) {
        // 高亮当前执行元素
        element.scrollIntoView({ behavior: 'smooth', block: 'center' });
        element.style.outline = '3px solid #3498db';

        if (action.type === 'click') {
          element.click();
        } else if (action.type === 'type') {
          element.value = action.value;
          element.dispatchEvent(new Event('input', { bubbles: true }));
          element.dispatchEvent(new Event('change', { bubbles: true }));
        }

        // 等待一下再移除高亮
        await sleep(800);
        element.style.outline = '';
      } else {
        console.warn(`未找到元素: ${action.selector}`);
        // 可以选择在这里停止或继续
      }
    } catch (err) {
      console.error('回放出错:', err);
    }

    // 步骤间延迟
    await sleep(1000);
  }

  alert('回放完成！');
}

// 简单的 sleep 函数
function sleep(ms) {
  return new Promise(resolve => setTimeout(resolve, ms));
}