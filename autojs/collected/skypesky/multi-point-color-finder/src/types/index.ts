/**
 * 连接记录接口
 * 存储成功连接过的设备信息，用于下次快速连接
 *
 * @property ip - 设备 IP 地址
 * @property port - ADB 连接端口
 */
export interface ConnectionRecord {
  /** 设备 IP 地址 */
  ip: string;
  /** ADB 连接端口 */
  port: string;
}

/**
 * 标签页项目接口
 * 用于管理多个图像标签页的状态
 *
 * @property id - 标签页唯一标识符，用于区分不同的标签页
 * @property header - 标签页显示的标题文字
 * @property image - 标签页中的图像数据，可以是 URL 字符串或 OffscreenCanvas（用于渲染）
 * @property width - 图像宽度（像素）
 * @property height - 图像高度（像素）
 * @property colorInfos - 该标签页关联的颜色信息列表，包含所有标记的颜色点
 * @property selectRect - 用户在图像上选择的目标区域，用于生成代码时的范围限制
 * @property rectText - 区域范围的文本描述，格式如 "x,y,w,h"
 * @property generatedCode - 根据 colorInfos 生成的自动化脚本代码
 */
export interface TabItem {
  /** 标签页唯一标识符 */
  id: number;
  /** 标签页显示的标题 */
  header: string;
  /** 标签页中的图像数据，字符串为URL，OffscreenCanvas用于渲染，null表示已释放 */
  image: string | OffscreenCanvas | null;
  /** 图像宽度 */
  width: number;
  /** 图像高度 */
  height: number;
  /** 该标签页关联的颜色信息列表 */
  colorInfos: ColorInfo[];
  /** 用户选择的矩形区域 */
  selectRect: {
    /** 区域左上角 X 坐标 */
    x: number;
    /** 区域左上角 Y 坐标 */
    y: number;
    /** 区域宽度 */
    w: number;
    /** 区域高度 */
    h: number;
  } | null;
  /** 区域文本描述，格式 "x,y,w,h" */
  rectText: string;
  /** 生成的代码字符串 */
  generatedCode: string;
}

/**
 * 已连接的 ADB 设备信息
 * 用于设备列表的显示和状态管理
 *
 * @property id - 设备唯一标识，格式为 "ip:port"（如 "192.168.0.24:5555"）
 * @property ip - 设备 IP 地址
 * @property port - ADB 连接端口，默认 5555
 * @property label - 显示标签，通常与 id 相同
 * @property connected - 设备是否处于连接状态（绿点=已连接，灰点=未连接）
 *
 * @example
 * const device: ConnectedDevice = {
 *   id: "192.168.0.24:5555",
 *   ip: "192.168.0.24",
 *   port: "5555",
 *   label: "192.168.0.24:5555",
 *   connected: true
 * };
 */
export interface ConnectedDevice {
  /** 设备唯一标识，格式为 "ip:port" */
  id: string;
  /** 设备 IP 地址 */
  ip: string;
  /** ADB 连接端口，默认 5555 */
  port: string;
  /** 显示标签，通常与 id 相同 */
  label: string;
  /** 设备是否已连接（绿点=已连接，灰点=未连接） */
  connected: boolean;
}

/**
 * 快捷键配置接口
 * 定义应用中所有快捷键的绑定
 *
 * @property addAnchor - 添加锚点快捷键
 * @property clearList - 清空列表快捷键
 * @property zoomIn - 放大快捷键
 * @property zoomOut - 缩小快捷键
 * @property screenshot - 截图快捷键
 * @property import - 导入快捷键
 * @property test - 测试快捷键
 * @property generate - 生成代码快捷键
 * @property copy - 复制快捷键
 * @property clear - 清除快捷键
 * @property rotate - 旋转快捷键
 * @property reset - 重置快捷键
 *
 * @see DEFAULT_SHORTCUTS 查看默认快捷键配置
 */
export interface ShortcutConfig {
  /** 添加左锚点 */
  addLeftAnchor: string;
  /** 添加中心锚点 */
  addCenterAnchor: string;
  /** 添加右锚点 */
  addRightAnchor: string;
  /** 清空颜色列表 */
  clearList: string;
  /** 放大镜放大 */
  zoomIn: string;
  /** 放大镜缩小 */
  zoomOut: string;
  /** 截取设备屏幕 */
  screenshot: string;
  /** 导入图像 */
  import: string;
  /** 测试生成的代码 */
  test: string;
  /** 生成代码 */
  generate: string;
  /** 复制代码到剪贴板 */
  copy: string;
  /** 清除所有标记 */
  clear: string;
  /** 旋转图像 */
  rotate: string;
  /** 重置标记状态 */
  reset: string;
  /** 设置相关（预留） */
  settings: string;
}

/**
 * 放大镜像素点接口
 * 放大镜显示的单个像素点颜色
 *
 * @property color - 像素点的颜色值，十六进制格式（如 "#FF5733"）
 */
export interface LoupePixel {
  /** 像素颜色，十六进制格式 */
  color: string;
}

/**
 * 颜色信息接口（锚点/颜色点）
 * 定义在图像上标记的单个颜色点的信息
 *
 * @property index - 颜色点的序号，用于排序和标识
 * @property anchor - 锚点类型：'Left'（左锚点）、'Center'（中心锚点）、'Right'（右锚点）、'None'（普通颜色点）
 * @property x - 颜色点在图像上的 X 坐标（像素）
 * @property y - 颜色点在图像上的 Y 坐标（像素）
 * @property color - 颜色值，十六进制格式（如 "#FF5733"）
 * @property isChecked - 是否被选中用于生成代码，未选中的点不会生成到代码中
 *
 * @example
 * const colorInfo: ColorInfo = {
 *   index: 0,
 *   anchor: 'Center',
 *   x: 100,
 *   y: 200,
 *   color: '#FF5733',
 *   isChecked: true
 * };
 */
export interface ColorInfo {
  /** 颜色点序号 */
  index: number;
  /** 锚点类型：'Left' | 'Center' | 'Right' | 'None' */
  anchor: string;
  /** X 坐标（像素） */
  x: number;
  /** Y 坐标（像素） */
  y: number;
  /** 颜色值，十六进制格式 */
  color: string;
  /** 是否选中用于生成代码 */
  isChecked: boolean;
}

/**
 * 应用设置接口
 * 存储用户的所有偏好设置，用于持久化
 *
 * @property last_ip - 上次连接的 IP 地址（不管成功失败，用于默认填充）
 * @property last_port - 上次连接的端口（不管成功失败，用于默认填充）
 * @property scale_index - 图像缩放比例索引，对应百分比数组 [30,40,50,60,70,80,90,100,120,140,160,180,200]
 * @property sim_index - 相似度/精度索引，对应百分比数组 [100, 95, 90, 85, 80, 75, 70, 65, 60, 55, 50]
 * @property format_mode - 代码生成格式：'AutoJs找色' | 'AutoJs比色' | '大漠找色' | '锚点找色' | '锚点比色'
 * @property loupe_refresh_interval - 放大镜刷新间隔（毫秒）
 * @property language - 界面语言：'zh'（中文）或 'en'（英文）
 * @property theme - 主题模式：'system'（跟随系统）、'light'（浅色）、'dark'（深色）
 * @property shortcuts - 快捷键配置
 * @property show_welcome_on_launch - 启动时是否显示欢迎引导
 * @property successful_connections - 成功连接过的设备历史列表
 *
 * @see DEFAULT_SETTINGS 查看默认设置
 * @see ShortcutConfig 快捷键配置详情
 */
export interface AppSettings {
  /** 上次连接的 IP（用于默认填充） */
  last_ip: string | null;
  /** 上次连接的端口（用于默认填充） */
  last_port: string | null;
  /** 上次选中的设备 ID（格式 "ip:port"），用于下次进入页面时恢复选择 */
  last_selected_device_id: string | null;
  /** 缩放比例索引（默认 7 = 100%）*/
  scale_index: number;
  /** 相似度索引（默认 0 = 100%）*/
  sim_index: number;
  /** 代码生成格式 */
  format_mode: string;
  /** 放大镜刷新间隔（毫秒） */
  loupe_refresh_interval: number;
  /** 界面语言：'zh' | 'en' */
  language: string;
  /** 主题模式：'system' | 'light' | 'dark' */
  theme: 'system' | 'light' | 'dark';
  /** 快捷键配置 */
  shortcuts: ShortcutConfig;
  /** 启动时显示欢迎引导 */
  show_welcome_on_launch: boolean;
  /** 成功连接过的设备列表（用于下拉选择） */
  successful_connections: ConnectionRecord[];
}

/**
 * 默认快捷键配置
 * 新用户或未配置时使用此默认配置
 */
export const DEFAULT_SHORTCUTS: ShortcutConfig = {
  addLeftAnchor: 'Q', // 添加左锚点
  addCenterAnchor: 'W', // 添加中心锚点
  addRightAnchor: 'E', // 添加右锚点
  clearList: 'F1', // 清空列表
  zoomIn: '+', // 放大
  zoomOut: '-', // 缩小
  screenshot: 'S', // 截图
  import: 'I', // 导入
  test: 'T', // 测试
  generate: 'G', // 生成
  copy: 'C', // 复制
  clear: 'D', // 清除
  settings: '', // 设置相关
  rotate: 'R', // 旋转
  reset: '0', // 重置
};

/**
 * 默认应用设置
 * 用于新用户或重置设置时
 */
export const DEFAULT_SETTINGS: AppSettings = {
  last_ip: null,
  last_port: null,
  last_selected_device_id: null,
  scale_index: 7, // 100%
  sim_index: 0, // 100%
  format_mode: 'AutoJs找色',
  loupe_refresh_interval: 200, // 200ms
  language: 'zh',
  theme: 'dark',
  shortcuts: DEFAULT_SHORTCUTS,
  show_welcome_on_launch: true,
  successful_connections: [],
};
