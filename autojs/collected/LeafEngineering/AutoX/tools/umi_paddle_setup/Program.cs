using System;
using System.Collections.Generic;
using System.Diagnostics;
using System.IO;
using System.Net;
using System.Net.Http;
using System.Security.Cryptography;
using System.Threading;

// Umi-OCR_Paddle 安装器（AutoX 配套）：
//   - 下载 Umi-OCR Paddle 版（GitHub 发布的自解压包）并解压到 exe 所在目录下的 Umi-OCR_Paddle\
//   - 运行前先检测现有安装：完整则跳过；缺文件则提示缺什么并重新安装（旧目录改名备份）
//   - 显示下载内容与实时进度
// 用法：
//   UmiPaddleSetup.exe                安装到 exe 同目录（默认）
//   UmiPaddleSetup.exe --force        强制重新安装
//   UmiPaddleSetup.exe --url <URL>    自定义下载地址
//   UmiPaddleSetup.exe --out <目录>   自定义安装根目录
//   UmiPaddleSetup.exe --no-verify    跳过 SHA256 校验
internal static class Program
{
    // GitHub 官方发布 v2.1.5；按顺序尝试：官方 SourceForge 镜像 → GitHub 加速镜像 → GitHub 原址
    private static readonly string[] DefaultUrls = new string[]
    {
        "https://master.dl.sourceforge.net/project/umi-ocr/v2.1.5/Umi-OCR_Paddle_v2.1.5.7z.exe",
        "https://gh-proxy.com/https://github.com/hiroi-sora/Umi-OCR/releases/download/v2.1.5/Umi-OCR_Paddle_v2.1.5.7z.exe",
        "https://github.com/hiroi-sora/Umi-OCR/releases/download/v2.1.5/Umi-OCR_Paddle_v2.1.5.7z.exe"
    };
    private const string DefaultSha256 =
        "ABE00248D6E68DDA75029739751AD7258F0ECC14D720B19240A844F5341859B2";
    private const string SfxName = "Umi-OCR_Paddle_v2.1.5.7z.exe";
    private const string TargetDirName = "Umi-OCR_Paddle";

    private static int Main(string[] args)
    {
        try { Console.OutputEncoding = System.Text.Encoding.UTF8; } catch { }
        try
        {
            // .NET Framework 默认只启用 SSL3/TLS1.0；现代站点（SourceForge/GitHub）必须 TLS 1.2+，
            // 否则报「发送请求时出错 / 未能创建 SSL/TLS 安全通道」（本机已复现并验证）
            ServicePointManager.SecurityProtocol = (SecurityProtocolType)3072; // Tls12
        }
        catch { }

        string url = null;
        string rootDir = null;
        string sha = DefaultSha256;
        bool verify = true;
        bool force = false;

        for (int i = 0; i < args.Length; i++)
        {
            string a = args[i];
            if (a == "--url" && i + 1 < args.Length) url = args[++i];
            else if (a == "--out" && i + 1 < args.Length) rootDir = args[++i];
            else if (a == "--sha256" && i + 1 < args.Length) sha = args[++i].ToUpperInvariant();
            else if (a == "--no-verify") verify = false;
            else if (a == "--force") force = true;
            else if (a == "-h" || a == "--help") { PrintHelp(); return 0; }
        }

        if (string.IsNullOrEmpty(rootDir))
            rootDir = Path.GetDirectoryName(System.Reflection.Assembly.GetExecutingAssembly().Location);
        if (string.IsNullOrEmpty(rootDir) || !Directory.Exists(rootDir))
        {
            Console.WriteLine("[错误] 安装根目录不存在：" + rootDir);
            return 2;
        }

        string target = Path.Combine(rootDir, TargetDirName);
        string sfxPath = Path.Combine(rootDir, SfxName);

        Console.WriteLine("=== Umi-OCR Paddle 安装器 ===");
        Console.WriteLine("下载内容: Umi-OCR Paddle v2.1.5（GitHub 官方发布，自解压包，约 128 MB）");
        if (url != null) Console.WriteLine("下载来源: " + url);
        else Console.WriteLine("下载来源: 官方 SourceForge 镜像（GitHub 直连慢时自动使用；--url 可指定 GitHub 原址）");
        Console.WriteLine("保存位置: " + sfxPath);
        Console.WriteLine("安装目录: " + target);
        Console.WriteLine();

        // 1) 检测现有安装
        if (Directory.Exists(target) && !force)
        {
            List<string> missing = ValidateInstall(target);
            if (missing.Count == 0)
            {
                Console.WriteLine("[已存在] " + target);
                Console.WriteLine("检测结果：安装完整，无需重新下载。");
                Console.WriteLine("（如需强制重装，加 --force）");
                return 0;
            }
            Console.WriteLine("[检测] 已存在安装目录，但缺少以下文件/目录：");
            foreach (string m in missing) Console.WriteLine("   - " + m);
            Console.WriteLine("将重新安装（旧目录会改名备份为 " + TargetDirName + ".old-时间）。");
        }
        else if (!Directory.Exists(target))
        {
            Console.WriteLine("[检测] 未发现 " + TargetDirName + "，开始安装。");
        }
        else
        {
            Console.WriteLine("[检测] --force 强制重新安装。");
        }
        Console.WriteLine();

        // 2) 复用已下载的安装包
        bool haveSfx = File.Exists(sfxPath);
        if (haveSfx && verify && sha.Length > 0)
        {
            string existSha = Sha256File(sfxPath);
            if (!string.Equals(existSha, sha, StringComparison.OrdinalIgnoreCase))
            {
                Console.WriteLine("[下载] 已有安装包校验不一致，重新下载。");
                TryDelete(sfxPath);
                haveSfx = false;
            }
            else
            {
                Console.WriteLine("[下载] 已有安装包且 SHA256 一致，跳过下载。");
            }
        }

        if (!haveSfx)
        {
            Console.WriteLine("[下载] 开始下载...");
            bool okDownload = false;
            if (url != null)
            {
                okDownload = DownloadWithRetry(url, sfxPath, 2);
            }
            else
            {
                foreach (string candidate in DefaultUrls)
                {
                    Console.WriteLine("[下载] 尝试源: " + candidate);
                    if (!DownloadWithRetry(candidate, sfxPath, 1)) continue;
                    // P2-19：每个源下载完立即校验 SHA256，不匹配换下一个源（原来所有源失败后才校验一次）
                    if (verify && sha.Length > 0)
                    {
                        Console.Write("校验 SHA256 ... ");
                        string got = Sha256File(sfxPath);
                        if (!string.Equals(got, sha, StringComparison.OrdinalIgnoreCase))
                        {
                            Console.WriteLine("失败（该源文件不匹配，换下一个源）");
                            TryDelete(sfxPath);
                            continue;
                        }
                        Console.WriteLine("通过");
                    }
                    Console.WriteLine("[下载] 源可用: " + candidate);
                    okDownload = true;
                    break;
                }
            }
            if (!okDownload)
            {
                Console.WriteLine();
                Console.WriteLine("[失败] 下载未完成。请检查网络后重试（可加 --url 换下载源）。");
                return 3;
            }
            if (url != null && verify && sha.Length > 0)
            {
                Console.Write("校验 SHA256 ... ");
                string got = Sha256File(sfxPath);
                if (!string.Equals(got, sha, StringComparison.OrdinalIgnoreCase))
                {
                    Console.WriteLine("失败");
                    Console.WriteLine("[错误] SHA256 不匹配（文件可能不完整），已删除。");
                    TryDelete(sfxPath);
                    return 4;
                }
                Console.WriteLine("通过");
            }
        }
        Console.WriteLine();

        // 3) 解压到临时目录，校验结构后移动到目标目录
        string tmp = Path.Combine(rootDir, "_umi_extract_tmp");
        TryDeleteDir(tmp);
        Console.WriteLine("[解压] 正在解压安装包...");
        if (!ExtractSfx(sfxPath, tmp))
        {
            Console.WriteLine("[失败] 自动解压不可用。");
            Console.WriteLine("请手动双击 " + sfxPath + " 解压到本目录，再把解压出的文件夹改名为 " + TargetDirName);
            TryDeleteDir(tmp);
            return 5;
        }

        string srcDir = tmp;
        string[] dirs = Directory.GetDirectories(tmp);
        string[] files = Directory.GetFiles(tmp);
        if (dirs.Length == 1 && files.Length == 0) srcDir = dirs[0];

        // P2-19：移动前先验证解压结果（避免「先换掉可用旧版、最后才发现新包不可用」）
        if (!File.Exists(Path.Combine(srcDir, "Umi-OCR.exe")))
        {
            Console.WriteLine("[错误] 解压结果缺少 Umi-OCR.exe，安装包可能不完整；现有安装未改动。");
            TryDeleteDir(tmp);
            return 5;
        }

        string backup = null;
        if (Directory.Exists(target))
        {
            backup = target + ".old-" + DateTime.Now.ToString("yyyyMMdd-HHmmss");
            try { Directory.Move(target, backup); Console.WriteLine("[备份] 旧目录已改名为 " + Path.GetFileName(backup)); }
            catch (Exception e) { Console.WriteLine("[错误] 无法备份旧目录：" + e.Message); TryDeleteDir(tmp); return 6; }
        }

        try
        {
            Directory.Move(srcDir, target);
            Console.WriteLine("[安装] 已放置到 " + target);
        }
        catch (Exception e)
        {
            Console.WriteLine("[错误] 移动文件失败：" + e.Message);
            if (backup != null && Directory.Exists(backup)) { try { Directory.Move(backup, target); } catch { } }
            TryDeleteDir(tmp);
            return 6;
        }
        TryDeleteDir(tmp);

        // 4) 安装后校验：不完整时恢复旧版（若备份存在）并返回非零
        List<string> miss2 = ValidateInstall(target);
        if (miss2.Count > 0)
        {
            Console.WriteLine("[错误] 安装目录不完整，缺少：");
            foreach (string m in miss2) Console.WriteLine("   - " + m);
            if (backup != null && Directory.Exists(backup))
            {
                TryDeleteDir(target);
                try { Directory.Move(backup, target); Console.WriteLine("[恢复] 已还原旧版 " + TargetDirName); }
                catch { Console.WriteLine("[警告] 旧版备份在 " + backup + "，请手动恢复"); }
            }
            else
            {
                TryDeleteDir(target);
            }
            return 7;
        }
        Console.WriteLine("[完成] Umi-OCR Paddle 安装成功，AutoX 可直接使用（引擎会自动发现同目录的 " + TargetDirName + "）。");
        return 0;
    }

    private static void PrintHelp()
    {
        Console.WriteLine("Umi-OCR Paddle 安装器（AutoX 配套）");
        Console.WriteLine("用法: UmiPaddleSetup.exe [选项]");
        Console.WriteLine("  默认：下载并解压到 exe 所在目录的 Umi-OCR_Paddle\\；已有完整安装则跳过；缺文件则重装");
        Console.WriteLine("  --force          强制重新安装（旧目录改名备份）");
        Console.WriteLine("  --url <URL>      自定义下载地址");
        Console.WriteLine("  --out <目录>     自定义安装根目录（默认 exe 所在目录）");
        Console.WriteLine("  --sha256 <值>    期望的 SHA256");
        Console.WriteLine("  --no-verify      跳过 SHA256 校验");
        Console.WriteLine("  -h, --help       显示本帮助");
    }

    // 检查安装是否完整；返回缺失项列表（空=完整）
    private static List<string> ValidateInstall(string dir)
    {
        var missing = new List<string>();
        string exe = Path.Combine(dir, "Umi-OCR.exe");
        if (!File.Exists(exe)) missing.Add("Umi-OCR.exe");
        string data = Path.Combine(dir, "UmiOCR-data");
        if (!Directory.Exists(data))
        {
            missing.Add("UmiOCR-data\\");
        }
        else
        {
            int n = 0;
            try { n = Directory.GetFiles(data, "*", SearchOption.AllDirectories).Length; } catch { }
            if (n < 10) missing.Add("UmiOCR-data\\（内容不完整，文件数 " + n + "）");
        }
        return missing;
    }

    private static string Find7z()
    {
        string[] cands = new string[]
        {
            @"C:\Program Files\7-Zip\7z.exe",
            @"C:\Program Files (x86)\7-Zip\7z.exe",
            @"C:\Program Files\7-Zip\7za.exe",
            @"C:\Program Files (x86)\7-Zip\7za.exe",
            Path.Combine(Path.GetDirectoryName(System.Reflection.Assembly.GetExecutingAssembly().Location) ?? "", "7z.exe"),
            Path.Combine(Path.GetDirectoryName(System.Reflection.Assembly.GetExecutingAssembly().Location) ?? "", "7za.exe")
        };
        foreach (string c in cands)
            if (File.Exists(c)) return c;
        return null;
    }

    private static bool ExtractSfx(string sfx, string outDir)
    {
        Directory.CreateDirectory(outDir);
        // 1) 系统 7-Zip / 同目录 7z.exe
        string sevenZ = Find7z();
        if (sevenZ != null && TryExtract(sevenZ, sfx, outDir)) return true;
        // 2) 内嵌的 7zr.exe（随本 exe 打包，无需安装 7-Zip；实测可解压该 SFX）
        string sevenZr = ExtractEmbedded7zr();
        if (sevenZr != null && TryExtract(sevenZr, sfx, outDir)) return true;
        // 3) 7z SFX 静默参数（-y 覆盖，-o 输出目录）
        try
        {
            ProcessStartInfo psi = new ProcessStartInfo();
            psi.FileName = sfx;
            psi.Arguments = "-y -o\"" + outDir + "\"";
            psi.UseShellExecute = false;
            psi.CreateNoWindow = true;
            using (Process p = Process.Start(psi))
            {
                if (p != null && p.WaitForExit(600000))
                {
                    if (Directory.GetFileSystemEntries(outDir).Length > 0) return true;
                }
                else if (p != null)
                {
                    try { p.Kill(); } catch { }
                }
            }
        }
        catch { }
        return false;
    }

    private static bool TryExtract(string sevenZipExe, string sfx, string outDir)
    {
        if (RunAndWait(sevenZipExe, "x \"" + sfx + "\" -o\"" + outDir + "\" -y", 600000))
            return Directory.GetFileSystemEntries(outDir).Length > 0;
        return false;
    }

    private static string ExtractEmbedded7zr()
    {
        try
        {
            var asm = System.Reflection.Assembly.GetExecutingAssembly();
            using (Stream s = asm.GetManifestResourceStream("7zr.exe"))
            {
                if (s == null) return null;
                string path = Path.Combine(Path.GetTempPath(), "umi_setup_7zr.exe");
                using (FileStream fs = new FileStream(path, FileMode.Create, FileAccess.Write))
                    s.CopyTo(fs);
                return path;
            }
        }
        catch { return null; }
    }

    private static bool RunAndWait(string exe, string args, int timeoutMs)
    {
        try
        {
            ProcessStartInfo psi = new ProcessStartInfo();
            psi.FileName = exe;
            psi.Arguments = args;
            psi.UseShellExecute = false;
            psi.CreateNoWindow = true;
            // P2-19：不重定向输出（7z/7zr 的输出无需展示），避免「不读管道导致子进程写满阻塞」；
            // 若需诊断再改异步排空。超时后 Kill 并确认退出，再让调用方尝试下一种解压方式。
            using (Process p = Process.Start(psi))
            {
                if (p == null) return false;
                if (!p.WaitForExit(timeoutMs))
                {
                    try { p.Kill(); } catch { }
                    try { p.WaitForExit(2000); } catch { }
                    return false;
                }
                return p.ExitCode == 0;
            }
        }
        catch { return false; }
    }

    private static bool DownloadWithRetry(string url, string outPath, int maxTry)
    {
        for (int attempt = 1; attempt <= maxTry; attempt++)
        {
            try
            {
                if (attempt > 1) Console.WriteLine("[重试] 第 " + attempt + " 次...");
                DownloadOne(url, outPath);
                return true;
            }
            catch (Exception e)
            {
                Console.WriteLine();
                Console.WriteLine("[错误] " + e.Message);
                if (e.InnerException != null) Console.WriteLine("   详情: " + e.InnerException.Message);
                TryDelete(outPath);
                if (attempt < maxTry)
                {
                    Console.WriteLine("[等待] 2 秒后重试...");
                    Thread.Sleep(2000);
                }
            }
        }
        return false;
    }

    private static void DownloadOne(string url, string outPath)
    {
        var handler = new HttpClientHandler();
        handler.AllowAutoRedirect = true;
        handler.AutomaticDecompression = DecompressionMethods.None;
        using (var http = new HttpClient(handler))
        {
            http.Timeout = TimeSpan.FromMinutes(60);
            using (var resp = http.GetAsync(url, HttpCompletionOption.ResponseHeadersRead).GetAwaiter().GetResult())
            {
                resp.EnsureSuccessStatusCode();
                long total = -1;
                if (resp.Content.Headers.ContentLength.HasValue)
                    total = resp.Content.Headers.ContentLength.Value;

                using (var src = resp.Content.ReadAsStreamAsync().GetAwaiter().GetResult())
                using (var fs = new FileStream(outPath, FileMode.Create, FileAccess.Write, FileShare.None))
                using (var cts = new CancellationTokenSource(TimeSpan.FromMinutes(30)))
                {
                    byte[] buf = new byte[81920];
                    long done = 0;
                    long lastMs = 0;
                    var sw = Stopwatch.StartNew();
                    while (true)
                    {
                        // P2-19：用可取消的异步读取 + 30 分钟总截止（同步 Read 阻塞时计时无法打断）
                        int n;
                        try { n = src.ReadAsync(buf, 0, buf.Length, cts.Token).GetAwaiter().GetResult(); }
                        catch (OperationCanceledException) { throw new TimeoutException("下载超时（30 分钟未完成）"); }
                        if (n <= 0) break;
                        fs.Write(buf, 0, n);
                        done += n;
                        long now = sw.ElapsedMilliseconds;
                        if (now - lastMs >= 1000 || (total > 0 && done == total))
                        {
                            lastMs = now;
                            int pct = total > 0 ? (int)(done * 100 / total) : -1;
                            double mb = done / 1048576.0;
                            if (total > 0)
                            {
                                double speed = now > 0 ? mb / (now / 1000.0) : 0.0;
                                // 每 1 秒实时刷新一次百分比（不只在百分比变化时），避免慢速时看起来卡住
                                Console.Write("\r下载中: " + pct + "%  " + mb.ToString("0.0") + " / "
                                              + (total / 1048576.0).ToString("0.0") + " MB  "
                                              + speed.ToString("0.0") + " MB/s   ");
                            }
                            else Console.Write("\r下载中: " + mb.ToString("0.0") + " MB   ");
                        }
                    }
                    fs.Flush();
                    Console.WriteLine();
                }
            }
        }
    }

    private static string Sha256File(string path)
    {
        using (var fs = new FileStream(path, FileMode.Open, FileAccess.Read, FileShare.Read))
        using (var sha = SHA256.Create())
        {
            byte[] hash = sha.ComputeHash(fs);
            var sb = new System.Text.StringBuilder(hash.Length * 2);
            foreach (byte b in hash) sb.Append(b.ToString("X2"));
            return sb.ToString();
        }
    }

    private static void TryDelete(string path)
    {
        try { if (File.Exists(path)) File.Delete(path); } catch { }
    }

    private static void TryDeleteDir(string path)
    {
        try { if (Directory.Exists(path)) Directory.Delete(path, true); } catch { }
    }
}
