import { Space } from 'antd';

interface SettingRowProps {
  label: React.ReactNode;
  children: React.ReactNode;
}

export function SettingRow({ label, children }: SettingRowProps) {
  return (
    <Space style={{ justifyContent: 'space-between', width: '100%' }} size="middle">
      <span>{label}</span>
      {children}
    </Space>
  );
}
