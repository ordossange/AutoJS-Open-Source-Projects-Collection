import React from 'react';
import { Tabs } from 'antd';
import { useImageContext } from '../contexts/ImageContext';

interface ImageTabsProps {
  onTabChange: (index: number) => void;
  onTabClose: (index: number) => void;
}

const ImageTabs: React.FC<ImageTabsProps> = ({ onTabChange, onTabClose }) => {
  const { tabs, activeTabIndex } = useImageContext();

  return (
    <Tabs
      activeKey={activeTabIndex >= 0 ? String(activeTabIndex) : undefined}
      onChange={(key) => onTabChange(Number(key))}
      type="editable-card"
      onEdit={(targetKey, action) => {
        if (action === 'remove') {
          onTabClose(Number(targetKey));
        }
      }}
      hideAdd
      className="image-tabs"
      items={tabs.map((tab, index) => ({
        key: String(index),
        label: tab.header,
      }))}
    />
  );
};

export default ImageTabs;
