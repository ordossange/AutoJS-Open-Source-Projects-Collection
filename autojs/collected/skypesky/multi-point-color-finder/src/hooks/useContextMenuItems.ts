interface UseContextMenuItemsProps {
  state: {
    contextMenu: { x: number; y: number; colorIndex: number } | null;
  };
  t: (key: string) => string;
  copyRect: () => void;
  clearRect: () => void;
  resetColorAtPoint: (index: number) => void;
  clearColors: () => void;
  deleteSelectedColor: () => void;
  copyPoint: () => void;
  copyColorValue: () => void;
}

export function useContextMenuItems({
  state,
  t,
  copyRect,
  clearRect,
  resetColorAtPoint,
  clearColors,
  deleteSelectedColor,
  copyPoint,
  copyColorValue,
}: UseContextMenuItemsProps) {
  const contextMenuItems =
    state.contextMenu && state.contextMenu.colorIndex === -2
      ? [
          { key: 'copy', label: t('copy'), onClick: copyRect },
          { key: 'clear', label: t('clear'), onClick: clearRect },
        ]
      : state.contextMenu && state.contextMenu.colorIndex >= 0
        ? [
            {
              key: 'reset',
              label: t('resetColor'),
              onClick: () => resetColorAtPoint(state.contextMenu!.colorIndex),
            },
            { key: 'clearAll', label: t('clearList'), onClick: clearColors },
            {
              key: 'delete',
              label: t('deleteSelected'),
              onClick: deleteSelectedColor,
            },
            { key: 'copyPoint', label: t('copyPoint'), onClick: copyPoint },
            {
              key: 'copyColor',
              label: t('copyColorValue'),
              onClick: copyColorValue,
            },
          ]
        : [];

  const handleContextMenuOpenChange = (open: boolean) => {
    if (!open) state.contextMenu = null;
  };

  return {
    contextMenuItems,
    handleContextMenuOpenChange,
  };
}
