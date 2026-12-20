using IWshRuntimeLibrary;
using Microsoft.Web.WebView2.Core;
using System;
using System.Diagnostics;
using System.IO;
using System.Linq;
using System.Windows.Forms;

namespace GameWeb
{
    public partial class Main : Form
    {
        public Main()
        {
            InitializeComponent();
        }

        /// <summary>
        /// 用户数据目录路径，默认为 null
        /// </summary>
        private string userDataDir = null;

        public Main(string[] args)
        {
            userDataDir = args.Length > 0 ? args[0] : null;
            InitializeComponent();
            Text = $"GameWeb - {(string.IsNullOrWhiteSpace(userDataDir) ? "默认标识" : userDataDir)}";
        }

        private void btnDebug_Click(object sender, EventArgs e)
        {
            webMain.CoreWebView2.OpenDevToolsWindow();
        }

        private async void Main_Load(object sender, EventArgs e)
        {
            var webEnvironment = (!string.IsNullOrWhiteSpace(userDataDir)) ? await CoreWebView2Environment.CreateAsync(userDataFolder: Path.Combine("cache", userDataDir)) : null;
            await webMain.EnsureCoreWebView2Async(webEnvironment);
            webMain.CoreWebView2.NewWindowRequested += CoreWebView2_NewWindowRequested;
            webMain.CoreWebView2.WebMessageReceived += CoreWebView2_WebMessageReceived;
            // 加载网页完毕
            webMain.CoreWebView2.NavigationCompleted += (s, args) =>
            {
                txtUrl.Text = webMain.Source.ToString();

                // 如果 auto.js 存在，则读取并执行
                // 用于自动化脚本，用户可以在 auto.js 中编写需要在每次导航完成后执行的脚本，例如自动点击、自动登录等
                if (System.IO.File.Exists("auto.js"))
                {
                    try
                    {
                        string script = System.IO.File.ReadAllText("auto.js");
                        webMain.CoreWebView2.ExecuteScriptAsync(script);
                    }
                    catch
                    {

                    }
                }

            };


            webMain.Dock = DockStyle.Fill;

            // 检查url.txt是否存在，如果存在则读取第一行作为初始URL
            if (System.IO.File.Exists("url.txt"))
            {
                txtUrl.Text = System.IO.File.ReadLines("url.txt").FirstOrDefault() ?? "";
                btnGo_Click(sender, e);
            }

            Main_Shown();

        }
        // 扫描用户数据目录下的所有子目录，生成对应的子菜单
        private void Main_Shown()
        {
            var cacheDir = Path.Combine(Application.StartupPath, "cache");
            if (Directory.Exists(cacheDir))
            {
                var subDirs = Directory.GetDirectories(cacheDir);
                foreach (var dir in subDirs)
                {
                    var dirName = Path.GetFileName(dir);
                    var menuItem = new ToolStripMenuItem(dirName);
                    menuItem.Click += (s, args) =>
                    {
                        Process.Start(new ProcessStartInfo
                        {
                            FileName = Application.ExecutablePath,
                            Arguments = "\"" + dirName + "\"",
                            WorkingDirectory = Application.StartupPath,
                            UseShellExecute = true
                        });
                    };
                    打开标识ToolStripMenuItem.DropDownItems.Add(menuItem);
                }
            }
        }


        /// <summary>
        /// 新窗口请求事件处理程序，当网页尝试打开新窗口时触发，重定向到当前 WebView2 控件并阻止默认行为
        /// </summary>
        /// <param name="sender"></param>
        /// <param name="e"></param>
        private void CoreWebView2_NewWindowRequested(object sender, CoreWebView2NewWindowRequestedEventArgs e)
        {
            webMain.Source = new Uri(e.Uri);
            e.Handled = true;
        }

        private async void btnExt_Click(object sender, EventArgs e)
        {
            // 先检查 vconsole.min.js 是否存在，如果存在则读取并注入到当前页面，如果不存在则从 CDN 加载并注入

            string script = "";

            if (System.IO.File.Exists("vconsole.min.js"))
            {
                script = System.IO.File.ReadAllText("vconsole.min.js");
                await webMain.CoreWebView2.ExecuteScriptAsync(script);
                await webMain.CoreWebView2.ExecuteScriptAsync("new VConsole();");
                return;
            }

            script = @"
; (function () {
var script = document.createElement('script');
script.type = 'text/javascript';
script.src = 'https://unpkg.com/vconsole@latest/dist/vconsole.min.js';
script.onload = function() {
    new VConsole();
};
document.head.appendChild(script);
}());
";
            await webMain.CoreWebView2.ExecuteScriptAsync(script);
        }

        private async void btnAddJS_Click(object sender, EventArgs e)
        {
            // 检查 script.js 是否存在，读取并执行
            if (System.IO.File.Exists("script.js"))
            {
                string script = System.IO.File.ReadAllText("script.js");
                await webMain.CoreWebView2.ExecuteScriptAsync(script);
            }
            else
            {
                MessageBox.Show("script.js 不存在");
            }
        }


        /// <summary>
        /// 导航到输入的 URL，支持 http:// 和 https:// 协议
        /// </summary>
        /// <param name="sender"></param>
        /// <param name="e"></param>
        private void btnGo_Click(object sender, EventArgs e)
        {
            try
            {
                var urlstart = "";
                if (txtUrl.Text.StartsWith("http://", StringComparison.OrdinalIgnoreCase) ||
                    txtUrl.Text.StartsWith("https://", StringComparison.OrdinalIgnoreCase))
                {
                    urlstart = "";
                }
                else
                {
                    urlstart = "http://";
                }

                webMain.Source = new Uri(urlstart + txtUrl.Text);

            }
            catch (UriFormatException)
            {
                MessageBox.Show("请输入有效的 URL");
                return;
            }
        }

        /// <summary>
        /// 输入 URL 后按回车键触发导航事件
        /// </summary>
        /// <param name="sender"></param>
        /// <param name="e"></param>
        private void txtUrl_KeyDown(object sender, KeyEventArgs e)
        {
            if ((e.KeyCode == Keys.Enter) && !string.IsNullOrWhiteSpace(txtUrl.Text))
            {
                btnGo_Click(sender, e);
                e.Handled = true;
                e.SuppressKeyPress = true;
            }
        }

        /// <summary>
        /// 接收来自网页的消息并显示在文本框中，支持网页通过 window.chrome.webview.postMessage() 发送消息到 WinForms 应用
        /// </summary>
        /// <param name="sender"></param>
        /// <param name="e"></param>
        private void CoreWebView2_WebMessageReceived(object sender, CoreWebView2WebMessageReceivedEventArgs e)
        {
            string message = e.TryGetWebMessageAsString();
            txtRes.Text = message;
            txtPanel.Visible = true;
        }
        private void btnHide_Click(object sender, EventArgs e)
        {
            txtPanel.Visible = false;
        }

        private void 新建标识ToolStripMenuItem_Click(object sender, EventArgs e)
        {
            using (var input = new Input("新建标识", "请输入新的标识名称："))
            {
                if (input.ShowDialog(this) != DialogResult.OK)
                {
                    return;
                }

                Directory.CreateDirectory(Path.Combine(Application.StartupPath, "cache", input.InputValue));
                Process.Start(new ProcessStartInfo
                {
                    FileName = Application.ExecutablePath,
                    Arguments = "\"" + input.InputValue + "\"",
                    WorkingDirectory = Application.StartupPath,
                    UseShellExecute = true
                });
                // 新建快捷方式
                string shortcutPath = Path.Combine(Application.StartupPath, "GameWeb_" + input.InputValue + ".lnk");
                string exePath = Application.ExecutablePath;
                string arguments = "\"" + input.InputValue + "\"";
                if (!System.IO.File.Exists(shortcutPath))
                {
                    WshShell shell = new WshShell();
                    IWshShortcut shortcut = (IWshShortcut)shell.CreateShortcut(shortcutPath);
                    shortcut.TargetPath = exePath;
                    shortcut.Arguments = arguments;
                    shortcut.WorkingDirectory = Application.StartupPath;
                    shortcut.IconLocation = exePath;
                    shortcut.Description = $"启动 GameWeb，使用 {arguments} 用户数据标识";
                    shortcut.Save();
                }
            }
        }
    }
}
