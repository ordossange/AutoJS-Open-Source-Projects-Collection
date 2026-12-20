using System;
using Avalonia;
using Avalonia.Controls;
using Avalonia.Input;
using Avalonia.Interactivity;

using ScriptGraphicHelper.Models;
using ScriptGraphicHelper.Tools;
using ScriptGraphicHelper.ViewModels;

namespace ScriptGraphicHelper.Views
{
    public partial class MainWindow : Window
    {
        public IntPtr Handle { get; private set; }

        // 给窗口保留一点边距，避免贴满屏幕
        private const double ScreenMarginRatio = 0.95;

        // 最小窗口尺寸，防止被压得太小
        private const double MinWindowWidth = 1200;
        private const double MinWindowHeight = 750;

        public MainWindow()
        {
            this.InitializeComponent();

            this.PropertyChanged += (s, e) =>
            {
                if (e.Property == WindowStateProperty)
                {
                    Default_btn.IsVisible = this.WindowState == WindowState.Maximized;
                    FullScreen_btn.IsVisible = this.WindowState != WindowState.Maximized;
                    this.CanResize = this.WindowState != WindowState.Maximized;
                }
            };
        }

        /// <summary>
        /// 窗口打开事件
        /// </summary>
        private void Window_Opened(object sender, EventArgs e)
        {
            // 拖放事件 (拖动图片到窗口,可以快速打开图片)
            AddHandler(DragDrop.DropEvent, (this.DataContext as MainWindowViewModel).DropImage_Event);

            this.Handle = this.TryGetPlatformHandle()?.Handle ?? -1;

            ApplyAdaptiveWindowBounds();

            this.defaultWidth = this.Width;
            this.defaultHeight = this.Height;
            this.WindowState = WindowState.Maximized;
        }

        /// <summary>
        /// 根据当前屏幕工作区，自动修正窗口大小和位置
        /// </summary>
        private void ApplyAdaptiveWindowBounds()
        {
            var screen = this.Screens.Primary;
            if (screen == null)
            {
                // 兜底
                this.Width = Settings.Instance.Width;
                this.Height = Settings.Instance.Height;
                return;
            }

            var workingArea = screen.WorkingArea;

            // 当前屏幕可用区域
            var maxWidth = workingArea.Width * ScreenMarginRatio;
            var maxHeight = workingArea.Height * ScreenMarginRatio;

            // 读取配置中的宽高
            var width = Settings.Instance.Width;
            var height = Settings.Instance.Height;

            // 容错：防止配置文件里是异常值
            if (width <= 0) width = 1720;
            if (height <= 0) height = 900;

            // 限制不要超过屏幕
            width = Math.Min(width, maxWidth);
            height = Math.Min(height, maxHeight);

            // 也不要过小
            width = Math.Max(width, Math.Min(MinWindowWidth, maxWidth));
            height = Math.Max(height, Math.Min(MinWindowHeight, maxHeight));

            this.Width = width;
            this.Height = height;

            // 居中显示到工作区
            var x = workingArea.X + (int)((workingArea.Width - this.Width) / 2);
            var y = workingArea.Y + (int)((workingArea.Height - this.Height) / 2);

            this.Position = new PixelPoint(x, y);

            // 同步回配置，避免下次继续拿到超大旧值
            Settings.Instance.Width = this.Width;
            Settings.Instance.Height = this.Height;
        }

        /// <summary>
        /// 窗口关闭事件
        /// </summary>
        private void Window_Closing(object sender, WindowClosingEventArgs e)
        {
            // 保存窗口的宽高
            if (this.WindowState != WindowState.Maximized)
            {
                var screen = this.Screens.Primary;
                if (screen != null)
                {
                    var workingArea = screen.WorkingArea;

                    Settings.Instance.Width = Math.Min(this.Width, workingArea.Width);
                    Settings.Instance.Height = Math.Min(this.Height, workingArea.Height);
                }
                else
                {
                    Settings.Instance.Width = this.Width;
                    Settings.Instance.Height = this.Height;
                }
            }

            SettingsTools.SaveSettings();
        }

        /// <summary>
        /// 方向键 控制鼠标移动 1 像素
        /// </summary>
        private void Window_KeyDown(object sender, KeyEventArgs e)
        {
            var key = e.Key;
            switch (key)
            {
                case Key.Left: NativeApi.Move2Left(); break;
                case Key.Up: NativeApi.Move2Top(); break;
                case Key.Right: NativeApi.Move2Right(); break;
                case Key.Down: NativeApi.Move2Bottom(); break;
                default: return;
            }
            e.Handled = true;
        }

        /// <summary>
        /// 标题栏拖动窗口
        /// </summary>
        private void TitleBar_DragMove(object sender, PointerPressedEventArgs e)
        {
            BeginMoveDrag(e);
        }

        /// <summary>
        /// 最小化窗口
        /// </summary>
        private void Minsize_Tapped(object sender, RoutedEventArgs e)
        {
            if (this.WindowState == WindowState.FullScreen)
            {
                this.WindowState = WindowState.Normal;
                this.Width = this.defaultWidth;
                this.Height = this.defaultHeight;
                Default_btn.IsVisible = false;
                FullScreen_btn.IsVisible = true;
            }
            this.WindowState = WindowState.Minimized;
        }

        /// <summary>
        /// 显示信息窗口
        /// </summary>
        private void Info_Tapped(object sender, RoutedEventArgs e)
        {
            var info = new InfoWindow();
            info.ShowDialog(this);
        }

        private double defaultWidth;
        private double defaultHeight;

        /// <summary>
        /// 最大化/还原窗口
        /// </summary>
        private void WindowStateChange_Tapped(object sender, RoutedEventArgs e)
        {
            var default_btn = Default_btn;
            var fullScreen_btn = FullScreen_btn;

            if (this.WindowState == WindowState.Maximized)
            {
                default_btn.IsVisible = false;
                fullScreen_btn.IsVisible = true;
                this.WindowState = WindowState.Normal;

                this.Width = this.defaultWidth;
                this.Height = this.defaultHeight;

                var screen = this.Screens.Primary;
                if (screen != null)
                {
                    var workingArea = screen.WorkingArea;

                    this.Width = Math.Min(this.Width, workingArea.Width * ScreenMarginRatio);
                    this.Height = Math.Min(this.Height, workingArea.Height * ScreenMarginRatio);

                    this.Position = new PixelPoint(
                        workingArea.X + (int)((workingArea.Width - this.Width) / 2),
                        workingArea.Y + (int)((workingArea.Height - this.Height) / 2)
                    );
                }
            }
            else
            {
                this.defaultWidth = this.Width;
                this.defaultHeight = this.Height;
                default_btn.IsVisible = true;
                fullScreen_btn.IsVisible = false;
                this.WindowState = WindowState.Maximized;
            }

            this.CanResize = this.WindowState != WindowState.Maximized;
        }

        /// <summary>
        /// 关闭窗口
        /// </summary>
        private void Close_Tapped(object sender, RoutedEventArgs e)
        {
            this.Close();
        }
    }
}