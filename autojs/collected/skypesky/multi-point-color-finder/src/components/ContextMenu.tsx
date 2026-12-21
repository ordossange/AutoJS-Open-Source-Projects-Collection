import React from 'react';
import { Dropdown } from 'antd';
import type { MenuProps } from 'antd';
import { useImageContext } from '../contexts/ImageContext';

interface ContextMenuProps {
  items: MenuProps['items'] | undefined;
  onOpenChange: (open: boolean) => void;
}

const ContextMenu: React.FC<ContextMenuProps> = ({ items, onOpenChange }) => {
  const { contextMenu } = useImageContext();

  if (!contextMenu || !items || items.length === 0) {
    return null;
  }

  return (
    <Dropdown menu={{ items }} trigger={['contextMenu']} open onOpenChange={onOpenChange}>
      <div
        style={{
          position: 'fixed',
          left: contextMenu.x,
          top: contextMenu.y,
          width: 1,
          height: 1,
        }}
      />
    </Dropdown>
  );
};

export default ContextMenu;
