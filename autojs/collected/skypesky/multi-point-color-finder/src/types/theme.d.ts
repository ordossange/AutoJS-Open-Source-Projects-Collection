import 'antd';

declare module 'antd' {
  export interface ThemeConfig {
    windowBgColor?: [number, number, number, number];
  }
}
