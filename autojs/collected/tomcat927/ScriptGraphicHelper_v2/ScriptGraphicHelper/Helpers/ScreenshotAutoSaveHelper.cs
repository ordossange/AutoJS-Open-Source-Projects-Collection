using Avalonia.Media.Imaging;
using System;
using System.IO;
using ScriptGraphicHelper.Models;

namespace ScriptGraphicHelper.Helpers
{
    public static class ScreenshotAutoSaveHelper
    {
        public static void TrySave(Bitmap bitmap)
        {
            if (!Settings.Instance.AutoSaveScreenshot)
            {
                return;
            }

            var saveDir = GetSaveDirectory();
            Directory.CreateDirectory(saveDir);

            var fileName = $"screen_{DateTime.Now:yyyy-MM-dd_HH-mm-ss-fff}.png";
            var fullPath = Path.Combine(saveDir, fileName);

            using var fs = new FileStream(fullPath, FileMode.Create, FileAccess.Write);
            bitmap.Save(fs);
        }

        private static string GetSaveDirectory()
        {
            var customPath = Settings.Instance.ScreenshotSavePath?.Trim();

            if (!string.IsNullOrWhiteSpace(customPath))
            {
                try
                {
                    Directory.CreateDirectory(customPath);
                    return customPath;
                }
                catch
                {
                }
            }

            var defaultPath = Path.Combine(AppDomain.CurrentDomain.BaseDirectory, "screenshot");
            Directory.CreateDirectory(defaultPath);
            return defaultPath;
        }
    }
}