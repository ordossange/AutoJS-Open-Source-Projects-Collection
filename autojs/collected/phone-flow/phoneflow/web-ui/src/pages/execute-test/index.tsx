import React, { useRef, useState } from 'react';
import { Button } from 'antd';
import { ReloadOutlined } from '@ant-design/icons';
import TopStatusBar from '@/components/TopStatusBar';
import ChatPanel, { ChatMessage } from '@/components/ChatPanel';
import DeviceViewDemo from '@/components/DeviceViewDemo';
import { useHeaderActions } from '@/layouts';

/** 初始写死消息流（覆盖核心场景：打招呼/任务执行中/多任务/完成/无法规划） */
const INITIAL_MESSAGES: ChatMessage[] = [
  { role: 'ai', type: 'text', content: '你好，我是 PhoneFlow 助手。\n告诉我你想在手机上完成什么目标，例如：\n· 打开高德地图\n· 导航到公司\n· 在哔哩哔哩搜索视频' },
  { role: 'user', content: '打开高德地图' },
  { role: 'ai', type: 'text', content: '✅ 已理解目标，规划 2 步，开始执行...' },
  {
    role: 'ai',
    type: 'task',
    task: {
      goal: '打开高德地图',
      status: 'running',
      milestones: [
        { index: 1, name: '打开高德地图', status: 'done', cost: '3s' },
        { index: 2, name: '进入首页', status: 'running' },
        { index: 3, name: '验证终态页', status: 'wait' },
      ],
    },
  },
  { role: 'user', content: '导航到公司' },
  {
    role: 'ai',
    type: 'task',
    task: {
      goal: '导航到公司',
      status: 'done',
      milestones: [
        { index: 1, name: '打开高德地图', status: 'done', cost: '3s' },
        { index: 2, name: '进入首页', status: 'done', cost: '2s' },
        { index: 3, name: '输入目的地"公司"', status: 'done', cost: '5s' },
        { index: 4, name: '选择搜索结果', status: 'done', cost: '4s' },
        { index: 5, name: '开始导航', status: 'done', cost: '6s' },
      ],
      finalPage: 'amap_navigation',
      summary: '已进入导航模式，全程 5 个里程碑完成',
    },
  },
  { role: 'user', content: '帮我卸载系统应用' },
  { role: 'ai', type: 'text', content: '抱歉，这个目标无法规划。卸载系统应用需要 root 权限，当前设备不支持。' },
  { role: 'user', content: '你好' },
  { role: 'ai', type: 'text', content: '你好！需要我帮你操作手机吗？' },
];

/** 模拟发送后的回复池（按关键字匹配，写死） */
function mockReply(text: string): ChatMessage | null {
  if (text.includes('导航')) {
    return {
      role: 'ai',
      type: 'task',
      task: {
        goal: text,
        status: 'running',
        milestones: [
          { index: 1, name: '打开高德地图', status: 'done', cost: '3s' },
          { index: 2, name: '进入首页', status: 'running' },
          { index: 3, name: '输入目的地', status: 'wait' },
        ],
      },
    };
  }
  if (text.includes('打开')) {
    return {
      role: 'ai',
      type: 'task',
      task: {
        goal: text,
        status: 'running',
        milestones: [
          { index: 1, name: '打开应用', status: 'done', cost: '3s' },
          { index: 2, name: '进入首页', status: 'running' },
          { index: 3, name: '验证终态', status: 'wait' },
        ],
      },
    };
  }
  if (text.includes('卸载') || text.includes('删除') || text.includes('root')) {
    return { role: 'ai', type: 'text', content: '抱歉，这个目标无法规划。该操作需要更高权限，当前设备不支持。' };
  }
  if (text.includes('你好') || text.includes('在吗') || text.includes('hi')) {
    return { role: 'ai', type: 'text', content: '你好！需要我帮你操作手机吗？' };
  }
  return {
    role: 'ai',
    type: 'text',
    content: `收到：「${text}」\n（演示模式，仅展示 UI 交互效果，暂未接入真实执行）`,
  };
}

/** 执行模式测试页（数据写死，聚焦 UI 效果） */
export default function ExecuteTestPage() {
  const [messages, setMessages] = useState<ChatMessage[]>(INITIAL_MESSAGES);
  const [thinking, setThinking] = useState(false);
  const timerRef = useRef<ReturnType<typeof setTimeout> | null>(null);

  useHeaderActions(
    <div style={{ display: 'flex', alignItems: 'center' }}>
      <TopStatusBar />
      <div style={{ flex: 1 }} />
      <Button size="small" icon={<ReloadOutlined />} style={{ marginRight: 151 }}>
        刷新
      </Button>
    </div>
  );

  const handleSend = (text: string) => {
    // 追加用户消息
    setMessages((prev) => [...prev, { role: 'user', content: text }]);
    setThinking(true);
    // 模拟思考延时 → 追加 AI 回复
    timerRef.current = setTimeout(() => {
      const reply = mockReply(text);
      if (reply) setMessages((prev) => [...prev, reply]);
      setThinking(false);
    }, 800);
  };

  return (
    <div style={{ height: 'calc(100vh - 120px)', display: 'flex', flexDirection: 'column', gap: 12 }}>
      <div style={{ flex: 1, display: 'flex', gap: 12, minHeight: 0 }}>
        {/* 左侧对话区（占满剩余） */}
        <div style={{ flex: 1, minWidth: 0, background: '#fff', borderRadius: 8, border: '1px solid #e0e0e0', boxShadow: '0 1px 2px rgba(0,0,0,.03)', overflow: 'hidden' }}>
          <ChatPanel messages={messages} onSend={handleSend} thinking={thinking} />
        </div>
        {/* 右侧手机画面（自适应窄宽） */}
        <div style={{ width: 320, flexShrink: 0, background: '#fff', borderRadius: 8, border: '1px solid #e0e0e0', boxShadow: '0 1px 2px rgba(0,0,0,.03)' }}>
          <DeviceViewDemo />
        </div>
      </div>
    </div>
  );
}
