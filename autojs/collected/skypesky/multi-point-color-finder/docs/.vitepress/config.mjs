import { defineConfig } from 'vitepress'

export default defineConfig({
  title: 'Multi-Point Color Finder',
  description: 'ADB-based Android screenshot analysis tool',
  base: '/multi-point-color-finder/',

  locales: {
    en: {
      label: 'English',
      link: '/en/',
    },
    'zh-cn': {
      label: '简体中文',
      link: '/zh-cn/',
    },
  },

  themeConfig: {
    logo: '/images/icon.png',
    nav: [
      { text: 'Quick Start', link: '/en/quick-start' },
      { text: 'Install', link: '/en/install/windows' },
      { text: 'Guide', link: '/en/guide/screenshot' },
    ],
    sidebar: {
      en: [
        {
          text: 'Getting Started',
          items: [
            { text: 'Quick Start', link: '/en/quick-start' },
            { text: 'Installation', link: '/en/install/windows' },
          ],
        },
        {
          text: 'Guide',
          items: [
            { text: 'Screenshot', link: '/en/guide/screenshot' },
            { text: 'Connect Device', link: '/en/guide/connect' },
            { text: 'Color Points', link: '/en/guide/color-points' },
          ],
        },
      ],
      'zh-cn': [
        {
          text: '入门',
          items: [
            { text: '快速开始', link: '/zh-cn/quick-start' },
            { text: '安装', link: '/zh-cn/install/windows' },
          ],
        },
        {
          text: '指南',
          items: [
            { text: '截图', link: '/zh-cn/guide/screenshot' },
            { text: '连接设备', link: '/zh-cn/guide/connect' },
            { text: '多点找色', link: '/zh-cn/guide/color-points' },
            { text: '找色', link: '/zh-cn/guide/find-color' },
            { text: '区域', link: '/zh-cn/guide/region' },
            { text: '代码生成', link: '/zh-cn/guide/code-gen' },
          ],
        },
        {
          text: '更多',
          items: [
            { text: '设置', link: '/zh-cn/settings' },
            { text: '快捷键', link: '/zh-cn/shortcuts' },
            { text: '界面介绍', link: '/zh-cn/interface' },
            { text: 'FAQ', link: '/zh-cn/faq' },
          ],
        },
      ],
    },
    footer: {
      message: 'Released under MIT License.',
    },
  },
})
