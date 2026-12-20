import React, { useEffect, useRef, useState } from 'react';
import { Button, Input, Spin } from 'antd';
import { SendOutlined } from '@ant-design/icons';
import TaskCard, { TaskCardData } from './TaskCard';

export type ChatMessage =
  | { role: 'user'; content: string }
  | { role: 'ai'; type: 'text'; content: string }
  | { role: 'ai'; type: 'task'; taskId?: number; task: TaskCardData };

interface Props {
  messages: ChatMessage[];
  onSend?: (text: string) => void;
  thinking?: boolean;
  placeholder?: string;
}

/** 对话面板：消息流 + 输入框 + 等待动效 */
export default function ChatPanel({ messages, onSend, thinking, placeholder = '输入目标，如：打开高德地图 / 导航到公司' }: Props) {
  const [input, setInput] = useState('');
  const listRef = useRef<HTMLDivElement>(null);

  useEffect(() => {
    if (listRef.current) {
      listRef.current.scrollTop = listRef.current.scrollHeight;
    }
  }, [messages, thinking]);

  const handleSend = () => {
    const t = input.trim();
    if (!t || thinking) return;
    setInput('');
    onSend?.(t);
  };

  return (
    <div style={{ display: 'flex', flexDirection: 'column', height: '100%' }}>
      {/* 消息流 */}
      <div
        ref={listRef}
        style={{ flex: 1, overflowY: 'auto', padding: '12px 8px', display: 'flex', flexDirection: 'column', gap: 12, background: '#f2f3f5' }}
      >
        {messages.map((m, i) => {
          if (m.role === 'user') {
            return (
              <div key={i} style={{ display: 'flex', justifyContent: 'flex-end' }}>
                <div
                  style={{
                    maxWidth: '80%',
                    background: '#1677ff',
                    color: '#fff',
                    padding: '8px 14px',
                    borderRadius: '12px 12px 2px 12px',
                    fontSize: 14,
                    whiteSpace: 'pre-wrap',
                    wordBreak: 'break-word',
                  }}
                >
                  {m.content}
                </div>
              </div>
            );
          }
          if (m.type === 'task') {
            return (
              <div key={i} style={{ display: 'flex', justifyContent: 'flex-start', maxWidth: '65%' }}>
                <div style={{ width: '100%' }}>
                  <TaskCard data={m.task} />
                </div>
              </div>
            );
          }
          return (
            <div key={i} style={{ display: 'flex', justifyContent: 'flex-start' }}>
              <div
                style={{
                  maxWidth: '85%',
                  background: '#fff',
                  border: '1px solid #e6e6e6',
                  color: '#262626',
                  padding: '8px 14px',
                  borderRadius: '12px 12px 12px 2px',
                  fontSize: 14,
                  whiteSpace: 'pre-wrap',
                  wordBreak: 'break-word',
                  boxShadow: '0 1px 2px rgba(0,0,0,.04)',
                }}
              >
                {m.content}
              </div>
            </div>
          );
        })}

        {/* 等待动效 */}
        {thinking && (
          <div style={{ display: 'flex', justifyContent: 'flex-start' }}>
            <div
              style={{
                background: '#fff',
                border: '1px solid #e6e6e6',
                padding: '10px 14px',
                borderRadius: '12px 12px 12px 2px',
                display: 'flex',
                alignItems: 'center',
                gap: 8,
              }}
            >
              <Spin size="small" />
              <span style={{ color: '#8c8c8c', fontSize: 13 }}>思考中...</span>
            </div>
          </div>
        )}
      </div>

      {/* 输入区 */}
      <div style={{ display: 'flex', gap: 8, padding: '12px 8px 4px', background: '#fff', borderTop: '1px solid #e6e6e6' }}>
        <Input
          value={input}
          onChange={(e) => setInput(e.target.value)}
          onPressEnter={handleSend}
          placeholder={placeholder}
          disabled={thinking}
        />
        <Button type="primary" icon={<SendOutlined />} onClick={handleSend} disabled={!input.trim() || thinking} loading={thinking}>
          发送
        </Button>
      </div>
    </div>
  );
}
