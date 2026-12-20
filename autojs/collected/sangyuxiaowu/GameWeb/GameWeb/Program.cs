using System;
using System.Runtime.InteropServices;
using System.Windows.Forms;

namespace GameWeb
{
    internal static class Program
    {
        /// <summary>
        /// 应用程序的主入口点。
        /// </summary>
        [STAThread]
        static void Main(string[] args)
        {
            // Try to set Per-Monitor V2 DPI awareness (Windows 10+). Fallback to legacy DPI awareness if not available.
            try
            {
                // -4 is DPI_AWARENESS_CONTEXT_PER_MONITOR_AWARE_V2
                SetProcessDpiAwarenessContext(new IntPtr(-4));
            }
            catch (EntryPointNotFoundException)
            {
                try { SetProcessDPIAware(); } catch { }
            }
            catch (Exception)
            {
                try { SetProcessDPIAware(); } catch { }
            }

            Application.EnableVisualStyles();
            Application.SetCompatibleTextRenderingDefault(false);
            if (args.Length == 0)
            {
                Application.Run(new Main());
            }
            else
            {
                Application.Run(new Main(args));
            }
        }

        [DllImport("user32.dll")]
        private static extern bool SetProcessDPIAware();

        [DllImport("user32.dll")]
        private static extern bool SetProcessDpiAwarenessContext(IntPtr dpiContext);
    }
}
