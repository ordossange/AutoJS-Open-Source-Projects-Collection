import type { ThemeConfig } from 'antd';

// Ant Design 5.x 主题配置 - Solarized Light
// windowBgColor: macOS 窗口标题栏背景色 (r, g, b, a 0-1范围)
// Solarized Light: #ded6c1 -> RGB(222, 214, 193) / 255
export const lightTheme: ThemeConfig = {
  windowBgColor: [222 / 255, 214 / 255, 193 / 255, 1] as [number, number, number, number],
  token: {
    // 基础颜色
    colorPrimary: '#268bd2',
    colorSuccess: '#859900',
    colorError: '#dc322f',
    colorWarning: '#b58900',
    colorInfo: '#268bd2',

    // 背景和文本
    colorBgBase: '#ded6c1',
    colorTextBase: '#073642',

    // 边框
    colorBorder: '#93a1a1',
    colorBorderSecondary: '#657b83',

    // 圆角
    borderRadius: 6,

    // 字体
    fontSize: 14,
    fontFamily:
      "-apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, 'Helvetica Neue', Arial, sans-serif",
  },
  components: {
    Layout: {
      // headerBg is controlled by CSS to support theme switching
      headerColor: '#073642',
      bodyBg: '#ded6c1',
      siderBg: '#ded6c1',
    },
    Button: {
      primaryColor: '#ffffff',
      colorPrimary: '#268bd2',
      defaultBg: '#ded6c1',
      defaultBorderColor: '#93a1a1',
      defaultColor: '#073642',
    },
    Input: {
      activeBg: '#ded6c1',
      activeBorderColor: '#268bd2',
      hoverBg: '#ded6c1',
      hoverBorderColor: '#268bd2',
      colorBgContainer: '#ded6c1',
      colorBorder: '#93a1a1',
      colorText: '#073642',
      colorTextPlaceholder: '#586e75',
    },
    Select: {
      optionSelectedBg: '#c8dce8',
      colorBgContainer: '#ded6c1',
      colorBorder: '#93a1a1',
      colorText: '#073642',
      colorTextPlaceholder: '#586e75',
    },
    Table: {
      headerBg: '#ded6c1',
      headerColor: '#073642',
      rowHoverBg: '#d5d0c0',
      colorBgContainer: '#ded6c1',
      colorBorder: '#93a1a1',
    },
    Card: {
      colorBgContainer: '#ded6c1',
      colorBorder: '#93a1a1',
      colorText: '#073642',
    },
    Modal: {
      contentBg: '#ded6c1',
      headerBg: '#ded6c1',
      colorText: '#073642',
    },
    Tabs: {
      inkBarColor: '#268bd2',
      itemActiveColor: '#268bd2',
      itemHoverColor: '#268bd2',
      itemSelectedColor: '#268bd2',
      colorBgContainer: '#ded6c1',
    },
    Menu: {
      darkItemBg: '#003947',
      darkSubMenuItemBg: '#003947',
      darkItemColor: '#b0c4cc',
      darkItemSelectedBg: '#004d61',
    },
    Dropdown: {
      colorBgElevated: '#ded6c1',
    },
    Tooltip: {
      colorBgSpotlight: '#073642',
      colorTextLightSolid: '#ffffff',
    },
  },
};

// Ant Design 5.x 主题配置 - Solarized Dark
// windowBgColor: macOS 窗口标题栏背景色 (r, g, b, a 0-1范围)
// Solarized Dark: #003947 -> RGB(0, 57, 71) / 255
export const darkTheme: ThemeConfig = {
  windowBgColor: [0 / 255, 57 / 255, 71 / 255, 1] as [number, number, number, number],
  token: {
    // 基础颜色
    colorPrimary: '#268bd2',
    colorSuccess: '#859900',
    colorError: '#dc322f',
    colorWarning: '#b58900',
    colorInfo: '#268bd2',

    // 背景和文本
    colorBgBase: '#003947',
    colorTextBase: '#ffffff',

    // 边框
    colorBorder: '#004d61',
    colorBorderSecondary: '#004d61',

    // 圆角
    borderRadius: 6,

    // 字体
    fontSize: 14,
    fontFamily:
      "-apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, 'Helvetica Neue', Arial, sans-serif",
  },
  components: {
    Layout: {
      // headerBg is controlled by CSS to support theme switching
      headerColor: '#ffffff',
      bodyBg: '#003947',
      siderBg: '#003947',
    },
    Button: {
      primaryColor: '#ffffff',
      colorPrimary: '#268bd2',
      defaultBg: '#003947',
      defaultBorderColor: '#004d61',
      defaultColor: '#ffffff',
    },
    Input: {
      activeBg: '#003947',
      activeBorderColor: '#268bd2',
      hoverBg: '#003947',
      hoverBorderColor: '#268bd2',
      colorBgContainer: '#003947',
      colorBorder: '#004d61',
      colorText: '#ffffff',
      colorTextPlaceholder: '#b0c4cc',
    },
    Select: {
      optionSelectedBg: '#004d61',
      colorBgContainer: '#003947',
      colorBorder: '#004d61',
      colorText: '#ffffff',
      colorTextPlaceholder: '#b0c4cc',
    },
    Table: {
      headerBg: '#003947',
      headerColor: '#ffffff',
      rowHoverBg: '#004d61',
      colorBgContainer: '#003947',
      colorBorder: '#004d61',
    },
    Card: {
      colorBgContainer: '#003947',
      colorBorder: '#004d61',
      colorText: '#ffffff',
    },
    Modal: {
      contentBg: '#003947',
      headerBg: '#003947',
      colorText: '#ffffff',
    },
    Tabs: {
      inkBarColor: '#268bd2',
      itemActiveColor: '#268bd2',
      itemHoverColor: '#268bd2',
      itemSelectedColor: '#268bd2',
      colorBgContainer: '#003947',
    },
    Menu: {
      darkItemBg: '#003947',
      darkSubMenuItemBg: '#003947',
      darkItemColor: '#b0c4cc',
      darkItemSelectedBg: '#004d61',
    },
    Dropdown: {
      colorBgElevated: '#003947',
    },
    Tooltip: {
      colorBgSpotlight: '#073642',
      colorTextLightSolid: '#ffffff',
    },
    Alert: {
      colorWarningBg: '#7a5d1a',
      colorWarning: '#ffffff',
      colorSuccessBg: '#3d5a00',
      colorSuccess: '#ffffff',
      colorErrorBg: '#8b2020',
      colorError: '#ffffff',
      colorInfoBg: '#1a5a7a',
      colorInfo: '#ffffff',
    },
  },
};
