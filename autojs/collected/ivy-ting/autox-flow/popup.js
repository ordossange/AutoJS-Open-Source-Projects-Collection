// 确保 DOM 加载完成后再执行
document.addEventListener('DOMContentLoaded', () => {
  console.log('[Popup] DOM 已加载，初始化...');
  
  // 页面元素
  const flowManagementPage = document.getElementById('flow-management-page');
  const flowOperationPage = document.getElementById('flow-operation-page');
  
  // 流程管理页面元素
  const btnCreateFlowHome = document.getElementById('btn-create-flow-home');
  const flowListHome = document.getElementById('flow-list-home');
  
  // 流程操作页面元素
  const btnBackToHome = document.getElementById('btn-back-to-home');
  const currentFlowName = document.getElementById('current-flow-name');
  const currentFlowSchedule = document.getElementById('current-flow-schedule');
  const btnStart = document.getElementById('btn-start');
  const btnStop = document.getElementById('btn-stop');
  const btnRecord = document.getElementById('btn-record');
  const btnViewFlow = document.getElementById('btn-view-flow');
  const statusBadge = document.getElementById('status-badge');
  const progressFill = document.getElementById('progress-fill');
  const progressText = document.getElementById('progress-text');
  const logContainer = document.getElementById('log-container');

  // 模态框元素
  const flowModal = document.getElementById('flow-modal');
  const btnCloseModal = document.getElementById('btn-close-modal');
  const btnAddStep = document.getElementById('btn-add-step');
  const btnClearFlow = document.getElementById('btn-clear-flow');
  const btnSaveFlow = document.getElementById('btn-save-flow');
  const btnBackToFlowList = document.getElementById('btn-back-to-flow-list');
  const flowSteps = document.getElementById('flow-steps');
  const flowNameInput = document.getElementById('flow-name-input');
  const flowScheduleSelect = document.getElementById('flow-schedule-select');
  const flowEditorTitle = document.getElementById('flow-editor-title');

  let isRecording = false;
  let currentFlow = [];
  let currentFlowId = null;
  let flows = [];

  // 初始化：加载流程列表
  loadFlows();
  
  // 监听调度时间选择变化，显示/隐藏自定义 Cron 输入框
  const customCronContainer = document.getElementById('custom-cron-container');
  const customCronInput = document.getElementById('custom-cron-input');
  
  if (flowScheduleSelect && customCronContainer) {
    flowScheduleSelect.addEventListener('change', (e) => {
      if (e.target.value === 'custom') {
        customCronContainer.style.display = 'block';
        customCronInput.focus();
      } else {
        customCronContainer.style.display = 'none';
        customCronInput.value = '';
      }
    });
  }

  // 停止任务按钮点击事件
  btnStop.addEventListener('click', async () => {
    try {
      await chrome.runtime.sendMessage({ type: 'STOP_TASK' });
      addLog('任务已停止', 'error');
    } catch (error) {
      console.error('停止任务失败:', error);
      addLog(`错误: ${error.message}`, 'error');
    }
  });

  // 录制按钮点击事件
  btnRecord.addEventListener('click', async () => {
    try {
      console.log('[Popup] 切换录制状态...');
      const response = await chrome.runtime.sendMessage({ type: 'TOGGLE_RECORDING' });
      isRecording = response.status;
      
      console.log('[Popup] 录制状态响应:', response);
      
      if (isRecording) {
        btnRecord.textContent = '停止录制';
        btnRecord.style.background = 'rgba(255, 100, 100, 0.3)';
        addLog('开始录制操作...');
        console.log('[Popup] 开始录制，Background 会自动通知所有 Tab');
        addLog('现在可以在任何 Tab 页进行操作录制');
      } else {
        btnRecord.textContent = '录制操作';
        btnRecord.style.background = '';
        addLog('录制停止');
        console.log('[Popup] 停止录制，Background 会自动通知所有 Tab');
        
        // 获取录制的动作数量
        const actions = await chrome.runtime.sendMessage({ type: 'GET_ACTIONS' });
        addLog(`已录制 ${actions.length} 个操作`);
        console.log(`[Popup] 总共录制了 ${actions.length} 个操作`);
      }
    } catch (error) {
      console.error('[Popup] 切换录制状态失败:', error);
      addLog(`错误: ${error.message}`, 'error');
    }
  });

  // 辅助：添加日志
  function addLog(message, type = 'info') {
    const logItem = document.createElement('div');
    logItem.className = `log-item ${type}`;
    logItem.textContent = `[${new Date().toLocaleTimeString()}] ${message}`;
    logContainer.appendChild(logItem);
    logContainer.scrollTop = logContainer.scrollHeight;
  }

  // 轮询任务状态和录制动作 (每 1 秒)
  setInterval(async () => {
    try {
      const response = await chrome.runtime.sendMessage({ type: 'GET_TASK_STATUS' });
      updateUI(response);
      
      // 如果正在录制，显示录制的动作数量
      if (isRecording) {
        const actions = await chrome.runtime.sendMessage({ type: 'GET_ACTIONS' });
        progressText.textContent = `已录制 ${actions.length} 个操作`;
      }
    } catch (error) {
      console.error('获取任务状态失败:', error);
    }
  }, 1000);

  async function updateUI(task) {
    if (!task || task.status === 'idle') {
      statusBadge.textContent = '空闲';
      statusBadge.className = 'status-badge idle';
      progressFill.style.width = '0%';
      progressText.textContent = '等待开始...';
      btnStart.disabled = false;
      btnStart.textContent = '开始任务';
      return;
    }

    // 更新状态徽章
    statusBadge.textContent = task.status.toUpperCase();
    statusBadge.className = `status-badge ${task.status}`;

    // 更新进度条
    const progress = task.steps.length > 0 
      ? (task.currentIndex / task.steps.length) * 100 
      : 0;
    progressFill.style.width = `${progress}%`;
    progressText.textContent = `进度：${task.currentIndex}/${task.steps.length} (步骤编号从1开始)`;

    if (task.status === 'running') {
      btnStart.disabled = true;
      btnStart.style.display = 'none';
      btnStop.style.display = 'block';
      btnStop.disabled = false;
    } else if (task.status === 'completed') {
      btnStart.disabled = false;
      btnStart.style.display = 'block';
      btnStop.style.display = 'none';
      btnStart.textContent = '重新开始';
      addLog('任务执行完成！', 'success');
    } else if (task.status === 'failed') {
      btnStart.disabled = false;
      btnStart.style.display = 'block';
      btnStop.style.display = 'none';
      btnStart.textContent = '重试';
      addLog('任务执行失败！', 'error');
    } else if (task.status === 'paused') {
      btnStart.disabled = false;
      btnStart.style.display = 'block';
      btnStop.style.display = 'none';
      btnStart.textContent = '继续任务';
    }

    // 获取日志
    const storage = await chrome.storage.local.get(['taskLog']);
    if (storage.taskLog && storage.taskLog.length > 0) {
      logContainer.innerHTML = storage.taskLog.map(l => {
        const isError = l.includes('出错') || l.includes('失败');
        const isSuccess = l.includes('成功') || l.includes('完成');
        const className = isError ? 'error' : (isSuccess ? 'success' : '');
        return `<div class="log-item ${className}">${l}</div>`;
      }).join('');
      logContainer.scrollTop = logContainer.scrollHeight;
    }
  }

  // 启动录制的任务
  btnStart.addEventListener('click', async () => {
    try {
      // 获取录制的动作
      const actions = await chrome.runtime.sendMessage({ type: 'GET_ACTIONS' });
      
      if (actions.length === 0) {
        addLog('没有录制的操作，请先录制操作', 'error');
        return;
      }
      
      console.log('[Popup] 开始执行录制的任务，共', actions.length, '个步骤');
      addLog(`开始执行录制的任务，共 ${actions.length} 个步骤`);
      
      // 将录制的动作转换为执行步骤
      const steps = actions.map((action, index) => ({
        ...action,
        index: index
      }));
      
      await chrome.runtime.sendMessage({ type: 'START_TASK', payload: { steps: steps } });
    } catch (error) {
      console.error('[Popup] 启动任务失败:', error);
      addLog(`错误: ${error.message}`, 'error');
    }
  });

  // 加载流程列表
  async function loadFlows() {
    try {
      const response = await chrome.runtime.sendMessage({ type: 'GET_FLOWS' });
      flows = response || [];
      renderFlowListHome();
    } catch (error) {
      console.error('[Popup] 加载流程失败:', error);
    }
  }

  // 渲染首页流程列表
  function renderFlowListHome() {
    flowListHome.innerHTML = '';
    
    if (flows.length === 0) {
      flowListHome.innerHTML = '<div style="text-align: center; color: #999; padding: 40px 20px;">暂无流程<br><small style="font-size: 11px;">点击右上角"新建"创建第一个流程</small></div>';
      return;
    }
    
    flows.forEach(flow => {
      const flowCard = document.createElement('div');
      flowCard.className = 'flow-card';
      
      const createdAt = new Date(flow.createdAt).toLocaleString();
      const stepCount = flow.steps ? flow.steps.length : 0;
      const scheduleText = flow.schedule ? getScheduleText(flow.schedule) : '手动执行';
      
      flowCard.innerHTML = `
        <div class="flow-card-header">
          <span class="flow-card-name">${flow.name}</span>
          <span class="flow-card-schedule">⏰ ${scheduleText}</span>
        </div>
        <div class="flow-card-info">
          <span>总步骤数：${stepCount}</span>
          <span>创建时间：${createdAt}</span>
        </div>
        <div class="flow-card-actions">
          <button class="flow-card-btn run" data-id="${flow.id}">▶ 执行</button>
          <button class="flow-card-btn delete" data-id="${flow.id}">🗑️ 删除</button>
        </div>
      `;
      
      // 点击卡片进入操作页面
      flowCard.addEventListener('click', (e) => {
        if (!e.target.classList.contains('flow-card-btn')) {
          enterFlowOperationPage(flow.id);
        }
      });
      
      // 执行按钮
      const runBtn = flowCard.querySelector('.run');
      runBtn.addEventListener('click', (e) => {
        e.stopPropagation();
        runFlow(flow.id);
      });
      
      // 删除按钮
      const deleteBtn = flowCard.querySelector('.delete');
      deleteBtn.addEventListener('click', (e) => {
        e.stopPropagation();
        deleteFlowFromHome(flow.id);
      });
      
      flowListHome.appendChild(flowCard);
    });
  }

  // 新建流程（首页）
  btnCreateFlowHome.addEventListener('click', async () => {
    try {
      const flowName = prompt('请输入流程名称:', `流程 ${flows.length + 1}`);
      if (!flowName) return;
      
      const response = await chrome.runtime.sendMessage({ type: 'CREATE_FLOW', payload: { name: flowName } });
      flows.push(response.flow);
      
      // 进入操作页面
      enterFlowOperationPage(response.flow.id);
    } catch (error) {
      console.error('[Popup] 创建流程失败:', error);
      alert(`创建失败: ${error.message}`);
    }
  });

  // 进入流程操作页面
  async function enterFlowOperationPage(flowId) {
    try {
      const flow = flows.find(f => f.id === flowId);
      if (!flow) return;
      
      // 选择流程
      const response = await chrome.runtime.sendMessage({ type: 'SELECT_FLOW', payload: { flowId: flowId } });
      currentFlowId = flowId;
      currentFlow = [...(response.flow.steps || [])];
      
      // 更新页面信息
      currentFlowName.textContent = flow.name;
      const scheduleText = flow.schedule ? getScheduleText(flow.schedule) : '手动执行';
      currentFlowSchedule.textContent = `⏰ ${scheduleText}`;
      
      // 切换页面
      flowManagementPage.style.display = 'none';
      flowOperationPage.style.display = 'block';
      
      console.log('[Popup] 进入流程操作页面:', flow.name);
    } catch (error) {
      console.error('[Popup] 进入操作页面失败:', error);
      alert(`错误: ${error.message}`);
    }
  }

  // 返回首页
  btnBackToHome.addEventListener('click', () => {
    flowOperationPage.style.display = 'none';
    flowManagementPage.style.display = 'block';
    loadFlows();
  });



  // 从首页删除流程
  async function deleteFlowFromHome(flowId) {
    try {
      const flow = flows.find(f => f.id === flowId);
      if (!flow) return;
      
      if (confirm(`确定要删除流程 "${flow.name}" 吗？`)) {
        await chrome.runtime.sendMessage({ type: 'DELETE_FLOW', payload: { flowId: flowId } });
        flows = flows.filter(f => f.id !== flowId);
        renderFlowListHome();
      }
    } catch (error) {
      console.error('[Popup] 删除流程失败:', error);
      alert(`删除失败: ${error.message}`);
    }
  }

  // 查看流程按钮点击事件
  btnViewFlow.addEventListener('click', async () => {
    try {
      // 获取当前流程的步骤
      const response = await chrome.runtime.sendMessage({ type: 'SELECT_FLOW', payload: { flowId: currentFlowId } });
      currentFlow = [...(response.flow.steps || [])];
      
      // 显示流程编辑器
      const flow = flows.find(f => f.id === currentFlowId);
      flowEditorTitle.textContent = `流程编辑器 - ${flow.name}`;
      flowNameInput.value = flow.name;
      
      // 处理调度时间显示
      const schedule = flow.schedule || '';
      const predefinedSchedules = [
        '', '0 0 * * *', '0 9 * * *', '0 18 * * *',
        '0 9 * * 1', '0 9 * * 2', '0 9 * * 3', '0 9 * * 4', '0 9 * * 5',
        '0 */6 * * *', '0 */12 * * *'
      ];
      
      if (predefinedSchedules.includes(schedule)) {
        // 预定义的调度时间
        flowScheduleSelect.value = schedule;
        customCronContainer.style.display = 'none';
        customCronInput.value = '';
      } else if (schedule) {
        // 自定义 Cron 表达式
        flowScheduleSelect.value = 'custom';
        customCronContainer.style.display = 'block';
        customCronInput.value = schedule;
      } else {
        // 无调度
        flowScheduleSelect.value = '';
        customCronContainer.style.display = 'none';
        customCronInput.value = '';
      }
      
      renderFlowSteps();
      flowModal.style.display = 'flex';
    } catch (error) {
      console.error('[Popup] 查看流程失败:', error);
      addLog(`错误: ${error.message}`, 'error');
    }
  });

  // 关闭流程编辑模态框
  btnCloseModal.addEventListener('click', () => {
    flowModal.style.display = 'none';
  });

  // 点击流程编辑模态框外部关闭
  flowModal.addEventListener('click', (e) => {
    if (e.target === flowModal) {
      flowModal.style.display = 'none';
    }
  });

  // 返回流程列表（从编辑器返回操作页面）
  btnBackToFlowList.addEventListener('click', () => {
    flowModal.style.display = 'none';
  });



  // 添加步骤
  btnAddStep.addEventListener('click', () => {
    // 显示添加步骤的模态框
    showAddStepModal();
  });
  
  // 显示添加步骤模态框
  function showAddStepModal() {
    const modal = document.createElement('div');
    modal.className = 'modal';
    modal.style.display = 'flex';
    modal.innerHTML = `
      <div class="modal-content" style="max-width: 90%;">
        <div class="modal-header" style="padding: 6px 20px;">
          <h2 style="font-size: 14px; font-weight: 600;">添加步骤</h2>
          <button class="modal-close" id="close-add-step-modal">&times;</button>
        </div>
        <div class="modal-body">
          <div class="form-group">
            <label class="form-label">步骤类型：</label>
            <select id="add-step-type" class="form-input">
              <option value="click">点击元素</option>
              <option value="type">输入文本</option>
              <option value="navigate">打开网页</option>
              <option value="wait">等待</option>
            </select>
          </div>
          
          <div id="add-url-group" class="form-group" style="display: none;">
            <label class="form-label">网页 URL：</label>
            <input type="text" id="add-step-url" class="form-input" placeholder="https://example.com">
            <small style="color: #999; display: block; margin-top: 4px;">输入要打开的网页地址</small>
          </div>
          
          <div id="add-selector-group" class="form-group" style="display: none;">
            <label class="form-label">元素选择器：</label>
            <input type="text" id="add-step-selector" class="form-input" placeholder="#button-id 或 .button-class">
            <small style="color: #999; display: block; margin-top: 4px;">CSS 选择器或 XPath，用于定位页面元素</small>
          </div>
          
          <div id="add-value-group" class="form-group" style="display: none;">
            <label class="form-label">输入内容：</label>
            <input type="text" id="add-step-value" class="form-input" placeholder="要输入的文本内容">
            <small style="color: #999; display: block; margin-top: 4px;">在选中的输入框中输入的文本</small>
          </div>
          
          <div id="add-duration-group" class="form-group" style="display: none;">
            <label class="form-label">等待时长（毫秒）：</label>
            <input type="number" id="add-step-duration" class="form-input" placeholder="1000" min="0" value="1000">
            <small style="color: #999; display: block; margin-top: 4px;">暂停执行的时间，1000毫秒 = 1秒</small>
          </div>
          
          <div class="form-group" style="background: #f0f4ff; padding: 12px; border-radius: 8px; border-left: 3px solid #667eea;">
            <label class="form-label" style="color: #667eea;">执行前等待（毫秒）：</label>
            <input type="number" id="add-step-wait-before" class="form-input" placeholder="0" min="0" value="0">
            <small style="color: #999; display: block; margin-top: 4px;">在执行此步骤前等待指定的毫秒数（可选）</small>
          </div>
          
          <div class="form-actions">
            <button type="button" class="btn btn-secondary" id="cancel-add-step">取消</button>
            <button type="button" class="btn btn-primary" id="confirm-add-step">确认添加</button>
          </div>
        </div>
      </div>
    `;
    
    document.body.appendChild(modal);
    
    // 监听步骤类型变化
    const typeSelect = modal.querySelector('#add-step-type');
    const urlGroup = modal.querySelector('#add-url-group');
    const selectorGroup = modal.querySelector('#add-selector-group');
    const valueGroup = modal.querySelector('#add-value-group');
    const durationGroup = modal.querySelector('#add-duration-group');
    
    typeSelect.addEventListener('change', (e) => {
      const type = e.target.value;
      urlGroup.style.display = type === 'navigate' ? 'block' : 'none';
      selectorGroup.style.display = (type === 'click' || type === 'type') ? 'block' : 'none';
      valueGroup.style.display = type === 'type' ? 'block' : 'none';
      durationGroup.style.display = type === 'wait' ? 'block' : 'none';
    });
    
    // 触发初始显示
    typeSelect.dispatchEvent(new Event('change'));
    
    // 关闭按钮
    modal.querySelector('#close-add-step-modal').addEventListener('click', () => {
      modal.remove();
    });
    
    // 取消按钮
    modal.querySelector('#cancel-add-step').addEventListener('click', () => {
      modal.remove();
    });
    
    // 确认添加按钮
    modal.querySelector('#confirm-add-step').addEventListener('click', () => {
      const type = modal.querySelector('#add-step-type').value;
      
      const newStep = {
        type: type,
        timestamp: Date.now(),
        waitBefore: parseInt(modal.querySelector('#add-step-wait-before').value) || 0
      };
      
      if (type === 'navigate') {
        const url = modal.querySelector('#add-step-url').value.trim();
        if (!url) {
          alert('请输入网页 URL');
          return;
        }
        newStep.url = url;
        newStep.title = url;
      } else if (type === 'click') {
        const selector = modal.querySelector('#add-step-selector').value.trim();
        if (!selector) {
          alert('请输入元素选择器');
          return;
        }
        newStep.selector = selector;
        newStep.tagName = 'BUTTON';
      } else if (type === 'type') {
        const selector = modal.querySelector('#add-step-selector').value.trim();
        const value = modal.querySelector('#add-step-value').value;
        if (!selector) {
          alert('请输入元素选择器');
          return;
        }
        if (!value) {
          alert('请输入要输入的内容');
          return;
        }
        newStep.selector = selector;
        newStep.value = value;
        newStep.tagName = 'INPUT';
      } else if (type === 'wait') {
        const duration = parseInt(modal.querySelector('#add-step-duration').value);
        if (!duration || duration < 0) {
          alert('请输入有效的等待时长');
          return;
        }
        newStep.duration = duration;
      }
      
      currentFlow.push(newStep);
      renderFlowSteps();
      modal.remove();
      
      console.log('[Popup] 添加步骤成功:', newStep);
      addLog(`添加步骤: ${getStepTypeText(type)}`);
    });
    
    // 点击模态框外部关闭
    modal.addEventListener('click', (e) => {
      if (e.target === modal) {
        modal.remove();
      }
    });
  }

  // 清空流程
  btnClearFlow.addEventListener('click', async () => {
    if (confirm('确定要清空当前流程的所有步骤吗？')) {
      currentFlow = [];
      await chrome.runtime.sendMessage({ type: 'CLEAR_ACTIONS' });
      
      // 更新当前流程的步骤
      if (currentFlowId) {
        await chrome.runtime.sendMessage({ 
          type: 'UPDATE_FLOW', 
          payload: { flowId: currentFlowId, updates: { steps: [] } } 
        });
      }
      
      renderFlowSteps();
      addLog('流程已清空');
    }
  });

  // 保存流程（只保存不执行）
  btnSaveFlow.addEventListener('click', async () => {
    try {
      // 获取流程名称和调度设置
      const flowName = flowNameInput.value.trim() || '未命名流程';
      let schedule = flowScheduleSelect.value || null;
      
      // 如果选择了自定义 Cron，使用自定义输入的值
      if (schedule === 'custom') {
        const customCron = customCronInput.value.trim();
        if (!customCron) {
          alert('请输入自定义 Cron 表达式');
          return;
        }
        // 简单验证 Cron 表达式格式（5个字段，用空格分隔）
        const cronParts = customCron.split(/\s+/);
        if (cronParts.length !== 5) {
          alert('Cron 表达式格式错误，应为 5 个字段：分 时 日 月 周\n例如: 0 */2 * * *');
          return;
        }
        schedule = customCron;
      }
      
      // 更新当前流程信息
      if (currentFlowId) {
        await chrome.runtime.sendMessage({ 
          type: 'UPDATE_FLOW', 
          payload: { 
            flowId: currentFlowId, 
            updates: { 
              name: flowName, 
              steps: currentFlow,
              schedule: schedule
            } 
          } 
        });
        
        // 更新本地 flows 数组中的数据
        const flow = flows.find(f => f.id === currentFlowId);
        if (flow) {
          flow.name = flowName;
          flow.schedule = schedule;
          flow.steps = [...currentFlow];
        }
        
        // 更新操作页面显示的流程名称和调度时间
        currentFlowName.textContent = flowName;
        const scheduleText = schedule ? getScheduleText(schedule) : '手动执行';
        currentFlowSchedule.textContent = `⏰ ${scheduleText}`;
      }
      
      // 保存流程到 storage
      await chrome.storage.local.set({ recordedActions: currentFlow });
      
      // 关闭模态框
      flowModal.style.display = 'none';
      
      // 只保存不执行
      console.log('[Popup] 流程已保存，共', currentFlow.length, '个步骤');
      addLog(`流程 "${flowName}" 已保存，共 ${currentFlow.length} 个步骤`);
    } catch (error) {
      console.error('[Popup] 保存流程失败:', error);
      addLog(`错误: ${error.message}`, 'error');
    }
  });



  // 获取调度时间文本
  function getScheduleText(cron) {
    const scheduleMap = {
      '0 0 * * *': '每天 00:00',
      '0 9 * * *': '每天 09:00',
      '0 9 * * 1': '每周一 09:00',
      '0 18 * * 5': '每周五 09:00',
      '0 */2 * * *': '每 2 小时'
    };
    return scheduleMap[cron] || `自定义: ${cron}`;
  }

  // 执行流程
  async function runFlow(flowId) {
    try {
      const flow = flows.find(f => f.id === flowId);
      if (!flow || !flow.steps || flow.steps.length === 0) {
        alert('流程为空，无法执行');
        return;
      }
      
      // 选择流程
      await chrome.runtime.sendMessage({ type: 'SELECT_FLOW', payload: { flowId: flowId } });
      
      console.log('[Popup] 开始执行流程，共', flow.steps.length, '个步骤');
      
      const steps = flow.steps.map((action, index) => ({
        ...action,
        index: index
      }));
      
      await chrome.runtime.sendMessage({ type: 'START_TASK', payload: { steps: steps } });
      
      // 如果在首页，进入操作页面查看执行状态
      if (flowManagementPage.style.display !== 'none') {
        enterFlowOperationPage(flowId);
      }
    } catch (error) {
      console.error('[Popup] 执行流程失败:', error);
      alert(`执行失败: ${error.message}`);
    }
  }

  // 渲染流程步骤
  function renderFlowSteps() {
    flowSteps.innerHTML = '';
    
    if (currentFlow.length === 0) {
      flowSteps.innerHTML = '<div style="text-align: center; color: #999; padding: 20px;">暂无步骤，请录制或添加步骤</div>';
      return;
    }
    
    currentFlow.forEach((step, index) => {
      const stepElement = document.createElement('div');
      stepElement.className = 'flow-step draggable';
      stepElement.setAttribute('draggable', 'true');
      stepElement.setAttribute('data-index', index);
      
      stepElement.innerHTML = `
        <div class="step-header">
          <div style="display: flex; align-items: center; flex: 1;">
            <span class="drag-handle">⋮⋮</span>
            <span class="step-number">${index + 1}</span>
            <span class="step-type">${getStepTypeText(step.type)}</span>
            ${step.waitBefore ? `<span style="background: #fff3cd; color: #856404; padding: 2px 6px; border-radius: 3px; font-size: 10px; margin-left: 8px;">等待 ${step.waitBefore}ms</span>` : ''}
          </div>
          <div class="step-actions">
            <button class="step-action-btn edit" data-index="${index}">✎ 编辑</button>
            <button class="step-action-btn delete" data-index="${index}">✕ 删除</button>
          </div>
        </div>
        <div class="step-detail">
          <label>URL:</label> ${step.url || '未设置'}<br>
          <label>选择器:</label> ${step.selector || '未设置'}<br>
          ${step.value ? `<label>值:</label> ${step.value}<br>` : ''}
          ${step.duration ? `<label>等待时长:</label> ${step.duration}ms<br>` : ''}
          ${step.waitBefore ? `<label style="color: #667eea; font-weight: 600;">执行前等待:</label> ${step.waitBefore}ms<br>` : ''}
        </div>
      `;
      
      // 添加拖拽事件监听
      stepElement.addEventListener('dragstart', handleDragStart);
      stepElement.addEventListener('dragend', handleDragEnd);
      stepElement.addEventListener('dragover', handleDragOver);
      stepElement.addEventListener('dragenter', handleDragEnter);
      stepElement.addEventListener('dragleave', handleDragLeave);
      stepElement.addEventListener('drop', handleDrop);
      
      // 添加编辑和删除按钮事件监听
      const editBtn = stepElement.querySelector('.edit');
      const deleteBtn = stepElement.querySelector('.delete');
      
      editBtn.addEventListener('click', (e) => {
        e.stopPropagation();
        editStep(index);
      });
      
      deleteBtn.addEventListener('click', (e) => {
        e.stopPropagation();
        deleteStep(index);
      });
      
      flowSteps.appendChild(stepElement);
    });
  }

  // 拖拽相关变量
  let draggedIndex = null;

  // 处理拖拽开始
  function handleDragStart(e) {
    draggedIndex = parseInt(e.target.getAttribute('data-index'));
    e.target.classList.add('dragging');
    e.dataTransfer.effectAllowed = 'move';
    e.dataTransfer.setData('text/html', e.target.innerHTML);
  }

  // 处理拖拽结束
  function handleDragEnd(e) {
    e.target.classList.remove('dragging');
    
    // 移除所有 drag-over 样式
    const steps = document.querySelectorAll('.flow-step');
    steps.forEach(step => {
      step.classList.remove('drag-over');
    });
  }

  // 处理拖拽经过
  function handleDragOver(e) {
    e.preventDefault();
    e.dataTransfer.dropEffect = 'move';
  }

  // 处理拖拽进入
  function handleDragEnter(e) {
    e.preventDefault();
    const targetStep = e.target.closest('.flow-step');
    if (targetStep && targetStep !== e.target) {
      const targetIndex = parseInt(targetStep.getAttribute('data-index'));
      if (targetIndex !== draggedIndex) {
        targetStep.classList.add('drag-over');
      }
    }
  }

  // 处理拖拽离开
  function handleDragLeave(e) {
    const targetStep = e.target.closest('.flow-step');
    if (targetStep) {
      targetStep.classList.remove('drag-over');
    }
  }

  // 处理放下
  function handleDrop(e) {
    e.preventDefault();
    e.stopPropagation();
    
    const targetStep = e.target.closest('.flow-step');
    if (!targetStep) return;
    
    const targetIndex = parseInt(targetStep.getAttribute('data-index'));
    
    if (draggedIndex === null || draggedIndex === targetIndex) return;
    
    // 移动步骤
    const [movedStep] = currentFlow.splice(draggedIndex, 1);
    currentFlow.splice(targetIndex, 0, movedStep);
    
    // 重新渲染
    renderFlowSteps();
    
    draggedIndex = null;
  }

  // 获取步骤类型文本
  function getStepTypeText(type) {
    const typeMap = {
      'click': '点击',
      'type': '输入',
      'navigate': '打开网页',
      'switchTab': '切换 Tab',
      'wait': '等待'
    };
    return typeMap[type] || type;
  }

  // 编辑步骤
  function editStep(index) {
    const step = currentFlow[index];
    console.log('[Popup] 编辑步骤:', index, step);
    
    // 填充表单数据
    document.getElementById('edit-step-type').value = step.type;
    document.getElementById('edit-step-url').value = step.url || '';
    document.getElementById('edit-step-selector').value = step.selector || '';
    document.getElementById('edit-step-value').value = step.value || '';
    document.getElementById('edit-step-duration').value = step.duration || '';
    document.getElementById('edit-step-wait-before').value = step.waitBefore || '0';
    
    // 根据步骤类型显示/隐藏字段
    const urlGroup = document.getElementById('edit-url-group');
    const selectorGroup = document.getElementById('edit-selector-group');
    const valueGroup = document.getElementById('edit-value-group');
    const durationGroup = document.getElementById('edit-duration-group');
    
    urlGroup.style.display = (step.type === 'navigate' || step.type === 'switchTab') ? 'block' : 'none';
    selectorGroup.style.display = (step.type === 'click' || step.type === 'type') ? 'block' : 'none';
    valueGroup.style.display = step.type === 'type' ? 'block' : 'none';
    durationGroup.style.display = step.type === 'wait' ? 'block' : 'none';
    
    // 保存当前编辑的步骤索引
    document.getElementById('edit-step-form').dataset.index = index;
    
    // 显示编辑弹窗
    document.getElementById('edit-step-modal').style.display = 'flex';
  }

  // 保存编辑的步骤
  document.getElementById('edit-step-form').addEventListener('submit', (e) => {
    e.preventDefault();
    
    const index = parseInt(e.target.dataset.index);
    const step = currentFlow[index];
    
    // 更新步骤数据
    step.url = document.getElementById('edit-step-url').value;
    step.selector = document.getElementById('edit-step-selector').value;
    step.value = document.getElementById('edit-step-value').value;
    step.duration = parseInt(document.getElementById('edit-step-duration').value) || 0;
    step.waitBefore = parseInt(document.getElementById('edit-step-wait-before').value) || 0;
    
    // 重新渲染步骤列表
    renderFlowSteps();
    
    // 关闭编辑弹窗
    document.getElementById('edit-step-modal').style.display = 'none';
    
    console.log('[Popup] 步骤已更新:', step);
  });

  // 取消编辑
  document.getElementById('btn-cancel-edit').addEventListener('click', () => {
    document.getElementById('edit-step-modal').style.display = 'none';
  });

  // 关闭编辑弹窗
  document.getElementById('btn-close-edit-modal').addEventListener('click', () => {
    document.getElementById('edit-step-modal').style.display = 'none';
  });

  // 删除步骤
  function deleteStep(index) {
    console.log('[Popup] 删除步骤:', index);
    if (confirm(`确定要删除第 ${index + 1} 步吗？`)) {
      currentFlow.splice(index, 1);
      renderFlowSteps();
    }
  }

  // 将函数暴露给全局作用域
  window.editStep = editStep;
  window.deleteStep = deleteStep;

}); // DOMContentLoaded 结束