import type { Metadata } from 'next';
import './globals.css';
export const metadata: Metadata={title:'拾讯 · 微信采集实验台',description:'验证安卓微信界面采集的范围、重复和缺失。'};
export default function RootLayout({children}:Readonly<{children:React.ReactNode}>){return <html lang="zh-CN"><body>{children}</body></html>}
