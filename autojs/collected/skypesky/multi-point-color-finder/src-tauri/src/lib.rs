use base64::{engine::general_purpose::STANDARD as BASE64, Engine as _};
use image::{DynamicImage, GenericImageView};
use once_cell::sync::Lazy;
use serde::{Deserialize, Serialize};
use std::fs;
use std::path::PathBuf;
use std::sync::{Mutex, RwLock};
#[cfg(windows)]
use std::os::windows::process::CommandExt;
use tauri::{Manager, TitleBarStyle, WebviewUrl, WebviewWindowBuilder};
use tokio::task;
use tokio::time::{Duration, timeout};
use tracing_subscriber::{fmt, prelude::*, EnvFilter};

/// 日志文件规则：
/// - 日志目录：`~/.qi-qi-multi-point-color-finder/logs/`
/// - 文件名格式：`YYYY-MM-DD.log`（每天一个文件）
/// - 所有日志统一通过 tracing 系统输出（不再使用独立的 write_debug_log 文件）
/// - 开发模式同时输出到控制台和文件
pub fn get_log_dir() -> Option<PathBuf> {
    dirs::home_dir().map(|p| p.join(".qi-qi-multi-point-color-finder").join("logs"))
}

/// 打开日志目录
#[tauri::command]
fn open_log_dir() -> Result<(), String> {
    if let Some(log_dir) = get_log_dir() {
        #[cfg(target_os = "macos")]
        {
            std::process::Command::new("open")
                .arg(&log_dir)
                .spawn()
                .map_err(|e| format!("打开日志目录失败: {}", e))?;
        }
        #[cfg(target_os = "windows")]
        {
            std::process::Command::new("explorer")
                .arg(&log_dir)
                .spawn()
                .map_err(|e| format!("打开日志目录失败: {}", e))?;
        }
        #[cfg(not(any(target_os = "macos", target_os = "windows")))]
        {
            return Err("不支持的平台".to_string());
        }
        Ok(())
    } else {
        Err("无法获取日志目录".to_string())
    }
}

/// 写入调试日志（通过 tracing 系统输出到统一的日志文件）
/// 注意：日志统一输出到 ~/.qi-qi-multi-point-color-finder/logs/YYYY-MM-DD.log
pub fn write_debug_log(content: &str) {
    tracing::info!("{}", content);
}

/// 获取本地日期字符串 (YYYY-MM-DD)
pub fn chrono_local_date_string() -> String {
    let now = chrono::Local::now();
    now.format("%Y-%m-%d").to_string()
}

mod adb;
mod aj_helper;
mod color;
mod commands;
mod image_utils;
mod screenshot;
mod settings;

pub use screenshot::*;
use settings::{Settings, ConnectionRecord};

#[tauri::command]
fn greet(name: &str) -> String {
    format!("Hello, {}! 七七多点找色助手 is ready!", name)
}

static SCREEN_IMAGE: Lazy<Mutex<Option<DynamicImage>>> = Lazy::new(|| Mutex::new(None));
static AJ_CONNECTION: Lazy<aj_helper::AJConnection> = Lazy::new(aj_helper::AJConnection::new);
static ADB_HELPER: Lazy<Mutex<adb::AdbHelper>> = Lazy::new(|| Mutex::new(adb::AdbHelper::new()));
static SETTINGS: Lazy<RwLock<settings::Settings>> = Lazy::new(|| RwLock::new(settings::Settings::load()));

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct Point {
    pub x: i32,
    pub y: i32,
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct ColorInfo {
    pub x: i32,
    pub y: i32,
    pub color: String,
    pub anchor: Option<String>,
    #[serde(rename = "isChecked")]
    pub is_checked: Option<bool>,
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct Range {
    pub left: i32,
    pub top: i32,
    pub right: i32,
    pub bottom: i32,
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct CompareResult {
    pub result: bool,
    pub error_message: Option<String>,
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct FindResult {
    pub x: i32,
    pub y: i32,
    pub found: bool,
}

fn get_pixel_internal(img: &DynamicImage, x: i32, y: i32) -> Option<[u8; 3]> {
    let (width, height) = img.dimensions();
    if x < 0 || y < 0 || x >= width as i32 || y >= height as i32 {
        return None;
    }
    let pixel = img.get_pixel(x as u32, y as u32);
    Some([pixel[0], pixel[1], pixel[2]])
}

#[tauri::command]
fn set_screen_image(image_data: Vec<u8>) -> Result<bool, String> {
    let img = image::load_from_memory(&image_data).map_err(|e| e.to_string())?;
    let mut screen = SCREEN_IMAGE.lock().map_err(|e| e.to_string())?;
    *screen = Some(img);
    Ok(true)
}

#[tauri::command]
fn get_screen_size() -> Result<(u32, u32), String> {
    let screen = SCREEN_IMAGE.lock().map_err(|e| e.to_string())?;
    match &*screen {
        Some(img) => {
            let (w, h) = img.dimensions();
            Ok((w, h))
        }
        None => Err("No screen image loaded".to_string()),
    }
}

#[tauri::command]
fn get_pixel(x: i32, y: i32) -> Result<String, String> {
    let screen = SCREEN_IMAGE.lock().map_err(|e| e.to_string())?;
    match &*screen {
        Some(img) => {
            if let Some([r, g, b]) = get_pixel_internal(img, x, y) {
                Ok(format!("#{:02X}{:02X}{:02X}", r, g, b))
            } else {
                Err("Coordinates out of bounds".to_string())
            }
        }
        None => Err("No screen image loaded".to_string()),
    }
}

#[tauri::command]
fn get_rect_data(x1: i32, y1: i32, x2: i32, y2: i32) -> Result<String, String> {
    let screen = SCREEN_IMAGE.lock().map_err(|e| e.to_string())?;
    match &*screen {
        Some(img) => {
            let mut data: Vec<u8> = Vec::new();
            let mut width: u32 = 0;
            for y in y1..=y2 {
                let mut row_width: u32 = 0;
                for x in x1..=x2 {
                    if let Some([r, g, b]) = get_pixel_internal(img, x, y) {
                        data.push(r);
                        data.push(g);
                        data.push(b);
                        data.push(255);
                        row_width += 1;
                    }
                }
                if width == 0 && row_width > 0 {
                    width = row_width;
                }
            }
            let height = if width > 0 { (data.len() / 4) as u32 / width } else { 0 };

            // Return as JSON: { data: [r,g,b,a,...], width, height }
            let result = serde_json::json!({
                "data": data,
                "width": width,
                "height": height
            });
            Ok(result.to_string())
        }
        None => Err("No screen image loaded".to_string()),
    }
}

#[tauri::command]
fn compare_color(color_infos: Vec<ColorInfo>, sim: i32) -> Result<CompareResult, String> {
    let screen = SCREEN_IMAGE.lock().map_err(|e| e.to_string())?;
    match &*screen {
        Some(img) => Ok(color::compare_color(img, color_infos, sim)),
        None => Err("No screen image loaded".to_string()),
    }
}

#[tauri::command]
fn find_multi_color(
    first_color: String,
    color_infos: Vec<ColorInfo>,
    rect: Option<Range>,
    sim: i32,
) -> Result<FindResult, String> {
    let screen = SCREEN_IMAGE.lock().map_err(|e| e.to_string())?;
    match &*screen {
        Some(img) => Ok(color::find_multi_color_wrapper(img, first_color, color_infos, rect, sim)),
        None => Err("No screen image loaded".to_string()),
    }
}

#[tauri::command]
fn create_autojs_find_code(color_infos: Vec<ColorInfo>, rect: Option<Range>) -> String {
    color::create_autojs_find_code(color_infos, rect)
}

#[tauri::command]
fn create_autojs_cmp_code(color_infos: Vec<ColorInfo>) -> String {
    color::create_autojs_cmp_code(color_infos)
}

#[tauri::command]
fn create_diy_code(color_infos: Vec<ColorInfo>, rect: Option<Range>) -> String {
    color::create_diy_find_code(color_infos, rect)
}

#[tauri::command]
fn create_anchors_cmp_code(color_infos: Vec<ColorInfo>, screen_width: i32, screen_height: i32) -> String {
    color::create_anchors_cmp_code(color_infos, screen_width, screen_height)
}

#[tauri::command]
fn create_anchors_find_code(color_infos: Vec<ColorInfo>, rect: Option<Range>, screen_width: i32, screen_height: i32) -> String {
    color::create_anchors_find_code(color_infos, rect, screen_width, screen_height)
}

#[tauri::command]
fn create_code(mode: String, color_infos: Vec<ColorInfo>, rect: Option<Range>, screen_width: i32, screen_height: i32) -> String {
    color::create_code(&mode, color_infos, rect, screen_width, screen_height)
}

#[tauri::command]
fn anchors_compare_color(screen_width: i32, screen_height: i32, color_string: String, sim: i32) -> Result<CompareResult, String> {
    let screen = SCREEN_IMAGE.lock().map_err(|e| e.to_string())?;
    match &*screen {
        Some(img) => Ok(color::anchors_compare_color(img, screen_width, screen_height, &color_string, sim)),
        None => Err("No screen image loaded".to_string()),
    }
}

#[tauri::command]
fn anchors_find_color(rect: Option<Range>, screen_width: i32, screen_height: i32, color_string: String, sim: i32) -> Result<FindResult, String> {
    let screen = SCREEN_IMAGE.lock().map_err(|e| e.to_string())?;
    match &*screen {
        Some(img) => Ok(color::anchors_find_color(img, rect, screen_width, screen_height, &color_string, sim)),
        None => Err("No screen image loaded".to_string()),
    }
}

#[tauri::command]
fn import_color_infos(text: String) -> Vec<ColorInfo> {
    color::import_color_infos(&text)
}

/// RGBA 图像结果（用于二进制传输）
#[derive(Debug, Serialize)]
struct RgbaImageResult {
    rgba: Vec<u8>,
    width: u32,
    height: u32,
}

#[derive(Debug, Serialize)]
struct RotatedImage {
    base64: String,
    width: u32,
    height: u32,
}

#[tauri::command]
fn rotate_image(base64_data: String) -> Result<RotatedImage, String> {
    let data = BASE64.decode(&base64_data).map_err(|e| e.to_string())?;
    let img = image::load_from_memory(&data).map_err(|e| e.to_string())?;
    let rotated = img.rotate90();

    // 更新全局屏幕图像
    let mut screen = SCREEN_IMAGE.lock().map_err(|e| e.to_string())?;
    *screen = Some(rotated.clone());

    // 返回旋转后的图片和尺寸
    let (width, height) = rotated.dimensions();
    let mut buf = Vec::new();
    rotated
        .write_to(&mut std::io::Cursor::new(&mut buf), image::ImageFormat::Png)
        .map_err(|e| e.to_string())?;

    Ok(RotatedImage {
        base64: BASE64.encode(&buf),
        width,
        height,
    })
}

#[tauri::command]
fn load_image_file(path: String) -> Result<RgbaImageResult, String> {
    let img = image::open(&path).map_err(|e| e.to_string())?;
    let mut screen = SCREEN_IMAGE.lock().map_err(|e| e.to_string())?;
    *screen = Some(img.clone());
    let (width, height) = img.dimensions();
    // 转换为 RGBA 并返回原始字节
    let rgba = img.to_rgba8();
    Ok(RgbaImageResult {
        rgba: rgba.into_raw(),
        width,
        height,
    })
}

#[tauri::command]
fn load_image_from_bytes(bytes: Vec<u8>) -> Result<RgbaImageResult, String> {
    let img = image::load_from_memory(&bytes).map_err(|e| e.to_string())?;
    let mut screen = SCREEN_IMAGE.lock().map_err(|e| e.to_string())?;
    *screen = Some(img.clone());
    let (width, height) = img.dimensions();
    let rgba = img.to_rgba8();
    Ok(RgbaImageResult {
        rgba: rgba.into_raw(),
        width,
        height,
    })
}

#[tauri::command]
fn save_image_file(path: String, image_data: Vec<u8>) -> Result<bool, String> {
    // 直接保存二进制图片数据
    let img = image::load_from_memory(&image_data).map_err(|e| e.to_string())?;
    img.save(&path).map_err(|e| e.to_string())?;
    Ok(true)
}

#[tauri::command]
fn connect_aj(local_ip: String, remote_ip: String) -> Result<String, String> {
    let result = AJ_CONNECTION.connect(local_ip, remote_ip)?;
    Ok(result)
}

#[tauri::command]
fn get_aj_status() -> Result<String, String> {
    if AJ_CONNECTION.is_connected() {
        Ok(AJ_CONNECTION.get_device_name())
    } else {
        Ok("未连接".to_string())
    }
}

#[tauri::command]
fn disconnect_aj() -> Result<bool, String> {
    AJ_CONNECTION.disconnect();
    Ok(true)
}

#[tauri::command]
async fn get_local_ips() -> Vec<String> {
    // 将阻塞操作移到专用线程池，避免阻塞 UI 线程
    let ips = task::spawn_blocking(|| {
        let mut ips = Vec::new();

        // Use local-ip-address crate to enumerate all network interfaces
        if let Ok(interfaces) = local_ip_address::list_afinet_netifas() {
            for (_name, ip) in interfaces {
                if let std::net::IpAddr::V4(ipv4) = ip {
                    let addr = ipv4.to_string();
                    // Skip loopback (127.x.x.x) and link-local (169.254.x.x)
                    if !addr.starts_with("127.") && !addr.starts_with("169.254.") {
                        // Check if it's a private IP address
                        if is_private_ip(&addr) {
                            ips.push(addr);
                        }
                    }
                }
            }
        }

        // Fallback to 127.0.0.1 if no local IPs found
        if ips.is_empty() {
            ips.push("127.0.0.1".to_string());
        }
        ips
    }).await.unwrap_or_else(|_| vec!["127.0.0.1".to_string()]);
    ips
}


/// Check if IP is in private IP range (192.168.x.x, 10.x.x.x, 172.16-31.x.x)
fn is_private_ip(ip: &str) -> bool {
    let parts: Vec<u8> = ip
        .split('.')
        .filter_map(|s| s.parse().ok())
        .collect();

    if parts.len() != 4 {
        return false;
    }

    // 10.0.0.0/8
    if parts[0] == 10 {
        return true;
    }

    // 172.16.0.0/12 (172.16.x.x - 172.31.x.x)
    if parts[0] == 172 && (16..=31).contains(&parts[1]) {
        return true;
    }

    // 192.168.0.0/16
    if parts[0] == 192 && parts[1] == 168 {
        return true;
    }

    false
}

#[tauri::command]
fn capture_screen() -> Result<String, String> {
    let screen = SCREEN_IMAGE.lock().map_err(|e| e.to_string())?;
    match &*screen {
        Some(img) => {
            let mut buf = Vec::new();
            img.write_to(&mut std::io::Cursor::new(&mut buf), image::ImageFormat::Png)
                .map_err(|e| e.to_string())?;
            Ok(BASE64.encode(&buf))
        }
        None => Err("No screen image loaded".to_string()),
    }
}

/// 放大镜图片结果（二进制 PNG）
#[derive(Debug, Serialize)]
struct LoupeImageResult {
    png: Vec<u8>,
    width: u32,
    height: u32,
}

#[tauri::command]
fn get_loupe_data(x: i32, y: i32, size: i32) -> Result<LoupeImageResult, String> {
    let screen = SCREEN_IMAGE.lock().map_err(|e| e.to_string())?;
    match &*screen {
        Some(img) => {
            let (width, height) = img.dimensions();
            let half_size = size / 2;
            let start_x = (x - half_size).max(0) as u32;
            let start_y = (y - half_size).max(0) as u32;
            let end_x = (x + half_size).min(width as i32 - 1) as u32;
            let end_y = (y + half_size).min(height as i32 - 1) as u32;

            let loupe = img.crop_imm(start_x, start_y, end_x - start_x + 1, end_y - start_y + 1);
            let resized = loupe.resize_exact(120, 120, image::imageops::FilterType::Nearest);

            let mut buf = Vec::new();
            resized
                .write_to(&mut std::io::Cursor::new(&mut buf), image::ImageFormat::Png)
                .map_err(|e| e.to_string())?;
            Ok(LoupeImageResult {
                png: buf,
                width: 120,
                height: 120,
            })
        }
        None => Err("No screen image loaded".to_string()),
    }
}

#[tauri::command]
async fn adb_connect(ip: String, port: String) -> Result<String, String> {
    // 将阻塞的 ADB 操作移到专用线程池，避免阻塞主线程
    let ip_clone = ip.clone();
    let port_clone = port.clone();
    timeout(
        Duration::from_secs(5),
        task::spawn_blocking(move || {
            let mut adb = ADB_HELPER.lock().map_err(|e| e.to_string())?;
            adb.connect(&ip_clone, &port_clone)
        })
    ).await.map_err(|e| e.to_string())?
    .map_err(|e| e.to_string())?
}

/// 批量连接 ADB 设备（异步并行）
#[tauri::command]
async fn adb_connect_batch(
    connections: Vec<ConnectionRecord>,
) -> Result<Vec<String>, String> {
    // 总超时时间 5 秒
    const TOTAL_TIMEOUT_SECS: u64 = 5;
    // 每个连接的超时时间 5 秒
    const CONNECT_TIMEOUT_SECS: u64 = 5;

    let connections = connections
        .into_iter()
        .map(|c| (c.ip, c.port))
        .collect::<Vec<_>>();

    let handles: Vec<_> = connections
        .into_iter()
        .map(|(ip, port)| {
            let ip_clone = ip.clone();
            let port_clone = port.clone();
            tokio::spawn(async move {
                let id = format!("{}:{}", ip_clone, port_clone);
                let result = timeout(
                    Duration::from_secs(CONNECT_TIMEOUT_SECS),
                    async {
                        task::spawn_blocking(move || {
                            let mut adb = ADB_HELPER.lock().map_err(|e| e.to_string())?;
                            adb.connect(&ip_clone, &port_clone)
                        })
                        .await
                        .map_err(|e| e.to_string())?
                    },
                )
                .await
                .map_err(|_| format!("连接超时 ({}秒)", CONNECT_TIMEOUT_SECS))
                .and_then(|r| r);
                (id, result)
            })
        })
        .collect();

    let mut connected_ids = Vec::new();
    let mut failed_ids = Vec::new();

    // 等待所有任务完成，总超时 10 秒
    let result = timeout(
        Duration::from_secs(TOTAL_TIMEOUT_SECS),
        async {
            for handle in handles {
                match handle.await {
                    Ok((id, result)) => {
                        match result {
                            Ok(_) => {
                                connected_ids.push(id);
                            }
                            Err(e) => {
                                failed_ids.push(format!("{}:{}", id, e));
                            }
                        }
                    }
                    Err(e) => {
                        eprintln!("批量连接任务执行失败: {:?}", e);
                    }
                }
            }
        }
    ).await;

    match result {
        Ok(()) => {
            // 记录批量连接结果
            if !failed_ids.is_empty() {
                eprintln!("批量连接探测失败: {:?}", failed_ids);
            }
            Ok(connected_ids)
        }
        Err(_) => {
            // 总超时
            Err(format!("批量连接总超时 ({}秒)", TOTAL_TIMEOUT_SECS))
        }
    }
}

#[tauri::command]
async fn adb_get_devices() -> Result<Vec<adb::AdbDevice>, String> {
    task::spawn_blocking(|| {
        let mut adb = ADB_HELPER.lock().map_err(|e| e.to_string())?;
        Ok(adb.get_devices())
    }).await.map_err(|e| e.to_string())?
}

/// 真实探测设备是否在线（通过执行 adb shell echo）
#[tauri::command]
async fn adb_probe_device(device_id: String) -> Result<bool, String> {
    let device_id_clone = device_id.clone();
    task::spawn_blocking(move || {
        let mut adb = ADB_HELPER.lock().map_err(|e| e.to_string())?;
        adb.probe_device(&device_id_clone).map(|_| true).or_else(|_| Ok(false))
    })
    .await
    .map_err(|e| e.to_string())?
}

/// 尝试连接设备，如果设备不在列表中则自动连接
async fn try_connect_device(device_id: &str) -> Result<(), String> {
    // 先检查设备是否已存在
    let need_connect = {
        let adb = ADB_HELPER.lock().map_err(|e| e.to_string())?;
        adb.get_device_by_id(device_id).is_none()
    };

    if !need_connect {
        return Ok(()); // 设备已存在，无需连接
    }

    // 设备不存在，从 device_id 解析 ip 和 port (格式: "ip:port")
    let parts: Vec<&str> = device_id.split(':').collect();
    if parts.len() != 2 {
        return Err("设备 ID 格式无效，期望 ip:port".to_string());
    }
    let (ip, port) = (parts[0].to_string(), parts[1].to_string());

    // 尝试连接（在 spawn_blocking 中执行）
    task::spawn_blocking(move || {
        let mut adb = ADB_HELPER.lock().map_err(|e| e.to_string())?;
        adb.connect(&ip, &port)?;
        Ok(())
    }).await.map_err(|e| e.to_string())?
}

#[tauri::command]
async fn adb_screenshot(device_id: String) -> Result<String, String> {
    // 尝试连接设备（如果设备不在列表中会自动连接）
    try_connect_device(&device_id).await?;

    // 使用 spawn_blocking 将阻塞操作移到专用线程池，避免阻塞 UI 线程
    let png_data = task::spawn_blocking(move || {
        // 使用阻塞方式截图
        let adb_path = adb::find_adb_path().ok_or("未找到 adb，请确保已安装 ADB 并配置环境变量")?;
        let mut cmd = std::process::Command::new(&adb_path);
        cmd.args(["-s", &device_id, "exec-out", "screencap", "-p"]);
        #[cfg(windows)]
        cmd.creation_flags(adb::CREATE_NO_WINDOW); // CREATE_NO_WINDOW
        let output = cmd.output()
            .map_err(|e| format!("截图失败: {}", e))?;

        if !output.status.success() {
            let stderr = String::from_utf8_lossy(&output.stderr);
            return Err(format!("截图命令失败: {}", stderr));
        }

        Ok(output.stdout)
    }).await.map_err(|e| format!("截图任务执行失败: {}", e))??;

    // 解码图片并更新全局状态（在主线程执行，快速操作）
    let img = image::load_from_memory(&png_data).map_err(|e| {
        let info = format!(
            "截图解码失败: {}\nPNG数据长度: {} bytes\n前32字节(hex): {}",
            e,
            png_data.len(),
            hex::encode(&png_data[..png_data.len().min(32)])
        );
        write_debug_log(&info);
        e.to_string()
    })?;
    let mut screen = SCREEN_IMAGE.lock().map_err(|e| e.to_string())?;
    *screen = Some(img);

    // 返回 base64
    Ok(BASE64.encode(&png_data))
}

/// 返回文件路径的截图结果（避免通过 IPC 传输大数据）
#[derive(serde::Serialize)]
struct ScreenshotResult {
    path: String,
    width: u32,
    height: u32,
}

#[tauri::command]
async fn adb_screenshot_raw(device_id: String) -> Result<ScreenshotResult, String> {
    // 尝试连接设备（如果设备不在列表中会自动连接）
    try_connect_device(&device_id).await?;

    // 使用 spawn_blocking 将阻塞操作移到专用线程池，避免阻塞 UI 线程
    let screenshot_result = task::spawn_blocking(move || -> Result<(DynamicImage, u32, u32, String), String> {
        // 使用阻塞方式截图
        let adb_path = adb::find_adb_path().ok_or("未找到 adb，请确保已安装 ADB 并配置环境变量")?;
        let mut cmd = std::process::Command::new(&adb_path);
        cmd.args(["-s", &device_id, "exec-out", "screencap", "-p"]);
        #[cfg(windows)]
        cmd.creation_flags(adb::CREATE_NO_WINDOW); // CREATE_NO_WINDOW
        let output = cmd.output()
            .map_err(|e| format!("截图失败: {}", e))?;

        if !output.status.success() {
            let stderr = String::from_utf8_lossy(&output.stderr);
            return Err(format!("截图命令失败: {}", stderr));
        }

        let png_data = output.stdout;

        // 创建临时目录
        let temp_dir = std::env::temp_dir().join("multi-point-color-finder");
        fs::create_dir_all(&temp_dir).map_err(|e| e.to_string())?;

        // 使用固定文件名，方便前端通过 asset:// 协议访问
        let temp_file = temp_dir.join("current_screenshot.png");

        // 写入 PNG 文件
        fs::write(&temp_file, &png_data).map_err(|e| format!("保存截图失败: {}", e))?;

        // 解码 PNG（用于获取尺寸和存储到 SCREEN_IMAGE）
        let img = image::load_from_memory(&png_data).map_err(|e| {
            let err_msg = e.to_string();
            // 检查是否是无法识别图片格式的错误（常见于图案解锁等黑屏页面）
            if err_msg.contains("The image format could not be determined") {
                let info = format!(
                    "当前页面无法截图: {}\nPNG数据长度: {} bytes\n前32字节(hex): {}",
                    err_msg,
                    png_data.len(),
                    hex::encode(&png_data[..png_data.len().min(32)])
                );
                write_debug_log(&info);
                return "当前页面无法截图，请尝试切换到其他页面".to_string();
            }
            let info = format!(
                "截图解码失败: {}\nPNG数据长度: {} bytes\n前32字节(hex): {}",
                err_msg,
                png_data.len(),
                hex::encode(&png_data[..png_data.len().min(32)])
            );
            write_debug_log(&info);
            err_msg
        })?;
        let (width, height) = img.dimensions();

        // 返回文件路径（而不是 RGBA 数据）
        Ok((img, width, height, temp_file.to_string_lossy().to_string()))
    }).await.map_err(|e| format!("截图任务执行失败: {}", e))??;

    let (img, width, height, path) = screenshot_result;

    // 更新全局屏幕图像（用于颜色选取等操作）
    {
        let mut screen = SCREEN_IMAGE.lock().map_err(|e| e.to_string())?;
        *screen = Some(img);
    }

    Ok(ScreenshotResult {
        path,
        width,
        height,
    })
}

/// 旋转 SCREEN_IMAGE 并返回旋转后的 RGBA 数据（二进制）
#[derive(serde::Serialize)]
struct RotatedScreenResult {
    rgba: Vec<u8>,
    width: u32,
    height: u32,
}

#[tauri::command]
fn rotate_screen_image() -> Result<RotatedScreenResult, String> {
    let mut screen = SCREEN_IMAGE.lock().map_err(|e| e.to_string())?;
    match &mut *screen {
        Some(img) => {
            let rotated = img.rotate90();
            let (width, height) = rotated.dimensions();
            *img = rotated.clone();
            // 转换为 RGBA 并返回原始字节
            let rgba = rotated.to_rgba8();
            Ok(RotatedScreenResult {
                rgba: rgba.into_raw(),
                width,
                height,
            })
        }
        None => Err("No screen image loaded".to_string()),
    }
}

#[tauri::command]
async fn adb_is_available() -> bool {
    // 将阻塞操作移到专用线程池
    task::spawn_blocking(|| {
        adb::AdbHelper::is_adb_available()
    }).await.unwrap_or(false)
}

#[tauri::command]
async fn load_settings() -> settings::Settings {
    task::spawn_blocking(|| SETTINGS.read().unwrap().clone()).await.unwrap()
}

#[tauri::command]
async fn save_settings(new_settings: settings::Settings) -> Result<(), String> {
    write_debug_log(&format!("[save_settings] incoming last_ip: {:?}, last_port: {:?}", new_settings.last_ip, new_settings.last_port));
    // 先获取写入锁并更新内存中的设置
    {
        let mut settings = SETTINGS.write().map_err(|e| e.to_string())?;
        *settings = new_settings.clone();
        write_debug_log(&format!("[save_settings] after write, last_ip: {:?}, last_port: {:?}", settings.last_ip, settings.last_port));
    }
    // 使用 spawn_blocking 执行文件 I/O 操作，避免阻塞主线程
    let settings_clone = new_settings.clone();
    let save_result = task::spawn_blocking(move || {
        write_debug_log(&format!("[save_settings] spawn_blocking saving to file, last_ip: {:?}, last_port: {:?}", settings_clone.last_ip, settings_clone.last_port));
        settings_clone.save()
    }).await.map_err(|e| e.to_string())?;
    save_result
}

#[tauri::command]
async fn update_last_connection(ip: String, port: String) -> Result<(), String> {
    write_debug_log(&format!("[update_last_connection] called with ip={}, port={}", ip, port));
    // 先更新内存
    {
        let mut settings = SETTINGS.write().map_err(|e| e.to_string())?;
        settings.last_ip = Some(ip.clone());
        settings.last_port = Some(port.clone());
        write_debug_log(&format!("[update_last_connection] after update: last_ip={:?}, last_port={:?}", settings.last_ip, settings.last_port));
    }
    // 文件 I/O 使用 spawn_blocking
    let settings_clone = SETTINGS.read().map_err(|e| e.to_string())?.clone();
    write_debug_log(&format!("[update_last_connection] cloned settings, last_ip={:?}, last_port={:?}", settings_clone.last_ip, settings_clone.last_port));
    let save_result = task::spawn_blocking(move || {
        write_debug_log(&format!("[update_last_connection] saving to file, last_ip={:?}, last_port={:?}", settings_clone.last_ip, settings_clone.last_port));
        settings_clone.save()
    }).await.map_err(|e| e.to_string())?;
    write_debug_log(&format!("[update_last_connection] save completed"));
    save_result
}

#[tauri::command]
fn get_last_connection() -> Result<(Option<String>, Option<String>), String> {
    let settings = SETTINGS.read().map_err(|e| e.to_string())?;
    Ok((settings.last_ip.clone(), settings.last_port.clone()))
}

/// 添加成功的连接记录（最多保存三条）
#[tauri::command]
async fn add_successful_connection(ip: String, port: String) -> Result<(), String> {
    write_debug_log(&format!("[add_successful_connection] called with ip={}, port={}", ip, port));
    // 先更新内存
    {
        let mut settings = SETTINGS.write().map_err(|e| e.to_string())?;
        write_debug_log(&format!("[add_successful_connection] before change: {:?}", settings.successful_connections));

        // 检查是否已存在
        let device_id = format!("{}:{}", ip, port);
        settings.successful_connections.retain(|c| format!("{}:{}", c.ip, c.port) != device_id);

        // 添加到列表开头
        settings.successful_connections.insert(0, ConnectionRecord { ip, port });
        write_debug_log(&format!("[add_successful_connection] after change: {:?}", settings.successful_connections));
    }
    // 文件 I/O 使用 spawn_blocking
    let settings_clone = SETTINGS.read().map_err(|e| e.to_string())?.clone();
    let save_result = task::spawn_blocking(move || {
        write_debug_log(&format!("[add_successful_connection] spawning save, data: {:?}", settings_clone.successful_connections));
        settings_clone.save()
    }).await.map_err(|e| e.to_string())?;
    save_result
}

/// 获取成功的连接历史
#[tauri::command]
fn get_successful_connections() -> Result<Vec<ConnectionRecord>, String> {
    let settings = SETTINGS.read().map_err(|e| e.to_string())?;
    Ok(settings.successful_connections.clone())
}

/// 删除成功的连接历史记录
#[tauri::command]
async fn remove_successful_connection(ip: String, port: String) -> Result<(), String> {
    let device_id = format!("{}:{}", ip, port);
    // 先更新内存
    {
        let mut settings = SETTINGS.write().map_err(|e| e.to_string())?;
        settings.successful_connections.retain(|c| format!("{}:{}", c.ip, c.port) != device_id);
    }
    // 文件 I/O 使用 spawn_blocking
    let settings_clone = SETTINGS.read().map_err(|e| e.to_string())?.clone();
    let save_result = task::spawn_blocking(move || {
        settings_clone.save()
    }).await.map_err(|e| e.to_string())?;
    save_result
}

#[tauri::command]
async fn update_scale_index(index: usize) -> Result<(), String> {
    // 先更新内存
    {
        let mut settings = SETTINGS.write().map_err(|e| e.to_string())?;
        settings.scale_index = index;
    }
    // 文件 I/O 使用 spawn_blocking
    let settings_clone = SETTINGS.read().map_err(|e| e.to_string())?.clone();
    let save_result = task::spawn_blocking(move || {
        settings_clone.save()
    }).await.map_err(|e| e.to_string())?;
    save_result
}

#[tauri::command]
fn export_settings(path: String) -> Result<(), String> {
    let settings = SETTINGS.read().map_err(|e| e.to_string())?;
    let json = serde_json::to_string_pretty(&*settings).map_err(|e| e.to_string())?;
    std::fs::write(&path, json).map_err(|e| e.to_string())?;
    Ok(())
}

#[tauri::command]
async fn import_settings(path: String) -> Result<Settings, String> {
    let json = std::fs::read_to_string(&path).map_err(|e| e.to_string())?;
    let mut imported: Settings = serde_json::from_str(&json).map_err(|e| e.to_string())?;

    // 校验并迁移设置
    let warnings = imported.validate_and_migrate();
    for warning in &warnings {
        eprintln!("[Settings] 导入时: {}", warning);
    }

    // 更新全局设置
    {
        let mut settings = SETTINGS.write().map_err(|e| e.to_string())?;
        *settings = imported.clone();
    }
    // 文件 I/O 使用 spawn_blocking
    let settings_clone = imported.clone();
    let save_result = task::spawn_blocking(move || {
        settings_clone.save()
    }).await.map_err(|e| e.to_string())?;
    save_result?;

    Ok(imported)
}

// ==================== License Commands (Removed) ====================

// License verification has been removed - always return licensed status

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct DeviceIdResponse {
    pub device_id: String,
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct LicenseStatus {
    pub is_licensed: bool,
    pub device_id: String,
    pub error_message: Option<String>,
    pub expiry_time: Option<u64>,
    pub remaining_time: Option<u64>,
    pub create_time: Option<u64>,
}

#[tauri::command]
fn get_device_id() -> Result<DeviceIdResponse, String> {
    Ok(DeviceIdResponse {
        device_id: "0000000000000000000000000000000000000000000000000000000000000000".to_string(),
    })
}

#[tauri::command]
fn get_license_status() -> LicenseStatus {
    LicenseStatus {
        is_licensed: true,
        device_id: "0000000000000000000000000000000000000000000000000000000000000000".to_string(),
        error_message: None,
        expiry_time: None,
        remaining_time: None,
        create_time: None,
    }
}

#[tauri::command]
fn save_license(_license: String) -> Result<(), String> {
    Ok(())
}

#[tauri::command]
fn exit_app() {
    cleanup_temp_screenshots();
    std::process::exit(0);
}

#[cfg_attr(mobile, tauri::mobile_entry_point)]
/// 清理临时目录下的截图文件
fn cleanup_temp_screenshots() {
    let temp_path = std::env::temp_dir().join("multi-point-color-finder");
    if temp_path.exists() {
        if let Ok(entries) = std::fs::read_dir(&temp_path) {
            for entry in entries.flatten() {
                let path = entry.path();
                if let Some(name) = path.file_name().and_then(|n| n.to_str()) {
                    if name.starts_with("screenshot_") && name.ends_with(".png") {
                        let _ = std::fs::remove_file(&path);
                    }
                }
            }
        }
    }
}

/// 存储 tracing-appender 的 guard 和 writer
/// 使用 Box::leak 保持它们在程序运行期间不被 drop
///
/// 日志规则（必须遵循）：
/// - 目录：~/.qi-qi-multi-point-color-finder/logs/
/// - 文件名：YYYY-MM-DD.log（每天一个文件）
/// - 不做自动清理，所有日志永久保留
/// - 启动时打印日志文件路径
static TRACING_STATE: Lazy<(Option<tracing_appender::non_blocking::NonBlocking>, ())> =
    Lazy::new(|| {
        let log_dir = match get_log_dir() {
            Some(dir) => dir,
            None => return (None, ()),
        };
        if fs::create_dir_all(&log_dir).is_err() {
            return (None, ());
        }
        // 使用固定文件名（不带日期后缀），每天一个文件
        let date = chrono_local_date_string();
        let log_file = log_dir.join(format!("{}.log", date));
        let (non_blocking, guard) = tracing_appender::non_blocking(
            tracing_appender::rolling::never(&log_dir, format!("{}.log", date))
        );
        // 使用 Box::leak 泄漏 guard，确保它在程序结束前不会被 drop
        Box::leak(Box::new(guard));
        // 保存日志文件路径到控制台
        println!("日志文件路径: {}", log_file.display());
        (Some(non_blocking), ())
    });

pub fn run() {
    // 初始化 tracing 日志（同时输出到控制台和文件）
    let log_dir = get_log_dir();

    // 创建基础 subscriber，包含控制台输出
    let subscriber = tracing_subscriber::registry()
        .with(EnvFilter::new("info"))
        .with(
            fmt::layer()
                .with_target(true)
                .with_thread_ids(true)
                .with_file(true)
                .with_line_number(true),
        );

    if let Some(ref writer) = TRACING_STATE.0 {
        // 开发模式：同时输出到控制台和文件
        let file_layer = fmt::layer()
            .with_target(true)
            .with_ansi(false)
            .with_writer(move || writer.clone());
        tracing::subscriber::set_global_default(subscriber.with(file_layer))
            .expect("failed to set global tracing subscriber");
    } else if let Some(ref dir) = log_dir {
        // 无法获取日志目录，仅输出到控制台
        let _ = fs::create_dir_all(dir);
        tracing::subscriber::set_global_default(subscriber)
            .expect("failed to set global tracing subscriber");
    } else {
        tracing::subscriber::set_global_default(subscriber)
            .expect("failed to set global tracing subscriber");
    }

    // 启动时清理上次的截图文件
    cleanup_temp_screenshots();

    tauri::Builder::default()
        .plugin(tauri_plugin_opener::init())
        .plugin(tauri_plugin_dialog::init())
        .plugin(tauri_plugin_clipboard_manager::init())
        .plugin(tauri_remote_ui::init())
        .invoke_handler(tauri::generate_handler![
            greet,
            set_screen_image,
            get_screen_size,
            get_pixel,
            get_rect_data,
            compare_color,
            find_multi_color,
            create_autojs_find_code,
            create_autojs_cmp_code,
            create_diy_code,
            create_anchors_cmp_code,
            create_anchors_find_code,
            create_code,
            anchors_compare_color,
            anchors_find_color,
            import_color_infos,
            rotate_image,
            rotate_screen_image,
            load_image_file,
            load_image_from_bytes,
            save_image_file,
            connect_aj,
            get_aj_status,
            disconnect_aj,
            capture_screen,
            get_loupe_data,
            get_local_ips,
            adb_connect,
            adb_connect_batch,
            adb_get_devices,
            adb_probe_device,
            adb_screenshot,
            adb_screenshot_raw,
            adb_is_available,
            load_settings,
            save_settings,
            update_last_connection,
            get_last_connection,
            add_successful_connection,
            get_successful_connections,
            remove_successful_connection,
            update_scale_index,
            export_settings,
            import_settings,
            get_device_id,
            get_license_status,
            save_license,
            exit_app,
            open_log_dir,
            commands::window::set_window_bg_color,
        ])
        .setup(|app| {
            // Create main window with transparent titlebar and custom background color on macOS
            #[cfg(target_os = "macos")]
            {
                let win_builder = WebviewWindowBuilder::new(app, "main", WebviewUrl::default())
                    .title("")
                    .inner_size(1200.0, 800.0)
                    .min_inner_size(800.0, 600.0)
                    .resizable(true)
                    .center()
                    .title_bar_style(TitleBarStyle::Transparent);

                let _window = win_builder.build().expect("failed to create main window");

                // Set NSWindow background color to initial theme color (light)
                #[allow(deprecated)]
                unsafe {
                    use cocoa::appkit::{NSColor, NSWindow};
                    use cocoa::base::{id, nil};
                    let ns_window = app.get_webview_window("main").unwrap();
                    let ns_win: id = ns_window.ns_window().unwrap() as id;
                    // Solarized Light: #ded6c1 -> RGB(222, 214, 193) -> normalized
                    let bg = NSColor::colorWithRed_green_blue_alpha_(nil, 222.0/255.0, 214.0/255.0, 193.0/255.0, 1.0);
                    ns_win.setBackgroundColor_(bg);
                }
            }
            Ok(())
        })
        .run(tauri::generate_context!())
        .expect("error while running tauri application");
}

#[cfg(test)]
mod tests {
    use super::*;

    // Test Point struct
    #[test]
    fn test_point_creation() {
        let point = Point { x: 10, y: 20 };
        assert_eq!(point.x, 10);
        assert_eq!(point.y, 20);
    }

    #[test]
    fn test_point_zero() {
        let point = Point { x: 0, y: 0 };
        assert_eq!(point.x, 0);
        assert_eq!(point.y, 0);
    }

    #[test]
    fn test_point_negative() {
        let point = Point { x: -100, y: -200 };
        assert_eq!(point.x, -100);
        assert_eq!(point.y, -200);
    }

    #[test]
    fn test_point_debug() {
        let point = Point { x: 1, y: 2 };
        let debug_str = format!("{:?}", point);
        assert!(debug_str.contains("Point"));
        assert!(debug_str.contains("1"));
        assert!(debug_str.contains("2"));
    }

    #[test]
    fn test_point_clone() {
        let point = Point { x: 100, y: 200 };
        let cloned = point.clone();
        assert_eq!(cloned.x, point.x);
        assert_eq!(cloned.y, point.y);
    }

    #[test]
    fn test_point_serialize() {
        let point = Point { x: 5, y: 10 };
        let json = serde_json::to_string(&point).unwrap();
        assert!(json.contains("\"x\":5"));
        assert!(json.contains("\"y\":10"));
    }

    #[test]
    fn test_point_deserialize() {
        let json = r#"{"x": 15, "y": 25}"#;
        let point: Point = serde_json::from_str(json).unwrap();
        assert_eq!(point.x, 15);
        assert_eq!(point.y, 25);
    }

    // Test ColorInfo struct
    #[test]
    fn test_color_info_creation() {
        let color_info = ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: Some("center".to_string()),
            is_checked: Some(true),
        };
        assert_eq!(color_info.x, 100);
        assert_eq!(color_info.y, 200);
        assert_eq!(color_info.color, "#FF0000");
        assert_eq!(color_info.anchor, Some("center".to_string()));
        assert_eq!(color_info.is_checked, Some(true));
    }

    #[test]
    fn test_color_info_without_optional() {
        let color_info = ColorInfo {
            x: 0,
            y: 0,
            color: "#000000".to_string(),
            anchor: None,
            is_checked: None,
        };
        assert!(color_info.anchor.is_none());
        assert!(color_info.is_checked.is_none());
    }

    #[test]
    fn test_color_info_debug() {
        let color_info = ColorInfo {
            x: 1, y: 2, color: "#ABC".to_string(), anchor: None, is_checked: None,
        };
        let debug_str = format!("{:?}", color_info);
        assert!(debug_str.contains("ColorInfo"));
    }

    #[test]
    fn test_color_info_serialize() {
        let color_info = ColorInfo {
            x: 50, y: 60, color: "#AABBCC".to_string(), anchor: None, is_checked: None,
        };
        let json = serde_json::to_string(&color_info).unwrap();
        assert!(json.contains("\"x\":50"));
        assert!(json.contains("\"color\":\"#AABBCC\""));
    }

    // Test Range struct
    #[test]
    fn test_range_creation() {
        let range = Range { left: 10, top: 20, right: 100, bottom: 200 };
        assert_eq!(range.left, 10);
        assert_eq!(range.top, 20);
        assert_eq!(range.right, 100);
        assert_eq!(range.bottom, 200);
    }

    #[test]
    fn test_range_zero() {
        let range = Range { left: 0, top: 0, right: 0, bottom: 0 };
        assert_eq!(range.left, 0);
    }

    #[test]
    fn test_range_debug() {
        let range = Range { left: 1, top: 2, right: 3, bottom: 4 };
        let debug_str = format!("{:?}", range);
        assert!(debug_str.contains("Range"));
    }

    #[test]
    fn test_range_serialize() {
        let range = Range { left: 10, top: 20, right: 30, bottom: 40 };
        let json = serde_json::to_string(&range).unwrap();
        assert!(json.contains("\"left\":10"));
        assert!(json.contains("\"bottom\":40"));
    }

    // Test CompareResult struct
    #[test]
    fn test_compare_result_success() {
        let result = CompareResult { result: true, error_message: None };
        assert!(result.result);
        assert!(result.error_message.is_none());
    }

    #[test]
    fn test_compare_result_failure() {
        let result = CompareResult {
            result: false,
            error_message: Some("Color mismatch".to_string()),
        };
        assert!(!result.result);
        assert!(result.error_message.is_some());
        assert_eq!(result.error_message, Some("Color mismatch".to_string()));
    }

    #[test]
    fn test_compare_result_debug() {
        let result = CompareResult { result: true, error_message: None };
        let debug_str = format!("{:?}", result);
        assert!(debug_str.contains("CompareResult"));
    }

    #[test]
    fn test_compare_result_serialize() {
        let result = CompareResult { result: true, error_message: None };
        let json = serde_json::to_string(&result).unwrap();
        assert!(json.contains("\"result\":true"));
    }

    // Test FindResult struct
    #[test]
    fn test_find_result_found() {
        let result = FindResult { x: 100, y: 200, found: true };
        assert_eq!(result.x, 100);
        assert_eq!(result.y, 200);
        assert!(result.found);
    }

    #[test]
    fn test_find_result_not_found() {
        let result = FindResult { x: -1, y: -1, found: false };
        assert_eq!(result.x, -1);
        assert_eq!(result.y, -1);
        assert!(!result.found);
    }

    #[test]
    fn test_find_result_debug() {
        let result = FindResult { x: 0, y: 0, found: false };
        let debug_str = format!("{:?}", result);
        assert!(debug_str.contains("FindResult"));
    }

    #[test]
    fn test_find_result_serialize() {
        let result = FindResult { x: 50, y: 60, found: true };
        let json = serde_json::to_string(&result).unwrap();
        assert!(json.contains("\"x\":50"));
        assert!(json.contains("\"found\":true"));
    }

    // Test RotatedImage struct
    #[test]
    fn test_rotated_image_creation() {
        let rotated = RotatedImage {
            base64: "abc123".to_string(),
            width: 100,
            height: 200,
        };
        assert_eq!(rotated.base64, "abc123");
        assert_eq!(rotated.width, 100);
        assert_eq!(rotated.height, 200);
    }

    #[test]
    fn test_rotated_image_debug() {
        let rotated = RotatedImage {
            base64: "test".to_string(),
            width: 10,
            height: 20,
        };
        let debug_str = format!("{:?}", rotated);
        assert!(debug_str.contains("RotatedImage"));
    }

    // Test get_pixel_internal function
    #[test]
    fn test_get_pixel_internal_valid() {
        let img = image::ImageBuffer::from_fn(100, 100, |_x, _y| {
            image::Rgba([128, 64, 32, 255])
        });
        let dynamic_img = DynamicImage::ImageRgba8(img);
        let result = get_pixel_internal(&dynamic_img, 50, 50);
        assert_eq!(result, Some([128, 64, 32]));
    }

    #[test]
    fn test_get_pixel_internal_out_of_bounds_negative() {
        let img = image::ImageBuffer::from_fn(100, 100, |_x, _y| {
            image::Rgba([128, 64, 32, 255])
        });
        let dynamic_img = DynamicImage::ImageRgba8(img);
        assert_eq!(get_pixel_internal(&dynamic_img, -1, 50), None);
        assert_eq!(get_pixel_internal(&dynamic_img, 50, -1), None);
    }

    #[test]
    fn test_get_pixel_internal_out_of_bounds_too_large() {
        let img = image::ImageBuffer::from_fn(100, 100, |_x, _y| {
            image::Rgba([128, 64, 32, 255])
        });
        let dynamic_img = DynamicImage::ImageRgba8(img);
        assert_eq!(get_pixel_internal(&dynamic_img, 100, 50), None);
        assert_eq!(get_pixel_internal(&dynamic_img, 50, 100), None);
    }

    #[test]
    fn test_get_pixel_internal_at_origin() {
        let img = image::ImageBuffer::from_fn(100, 100, |_x, _y| {
            image::Rgba([255, 255, 255, 255])
        });
        let dynamic_img = DynamicImage::ImageRgba8(img);
        assert_eq!(get_pixel_internal(&dynamic_img, 0, 0), Some([255, 255, 255]));
    }

    // Test greet function
    #[test]
    fn test_greet() {
        let result = greet("World");
        assert!(result.contains("World"));
        assert!(result.contains("七七多点找色助手"));
    }

    #[test]
    fn test_greet_empty_name() {
        let result = greet("");
        assert!(result.contains("Hello"));
    }

    // Test ScreenshotResult struct
    #[test]
    fn test_screenshot_result_creation() {
        let result = ScreenshotResult {
            path: "/tmp/screenshot.png".to_string(),
            width: 100,
            height: 200,
        };
        assert_eq!(result.width, 100);
        assert_eq!(result.height, 200);
        assert_eq!(result.path, "/tmp/screenshot.png");
    }

    #[test]
    fn test_screenshot_result_serialize() {
        let result = ScreenshotResult {
            path: "/tmp/screenshot.png".to_string(),
            width: 640,
            height: 480,
        };
        let json = serde_json::to_string(&result).unwrap();
        assert!(json.contains("\"width\":640"));
        assert!(json.contains("\"height\":480"));
        assert!(json.contains("\"/tmp/screenshot.png\""));
    }

    // Test RotatedScreenResult struct
    #[test]
    fn test_rotated_screen_result_creation() {
        let result = RotatedScreenResult {
            rgba: vec![255, 0, 0, 255],
            width: 200,
            height: 100,
        };
        assert_eq!(result.width, 200);
        assert_eq!(result.height, 100);
        assert_eq!(result.rgba.len(), 4);
    }

    #[test]
    fn test_rotated_screen_result_serialize() {
        let result = RotatedScreenResult {
            rgba: vec![0, 255, 0, 255],
            width: 480,
            height: 640,
        };
        let json = serde_json::to_string(&result).unwrap();
        assert!(json.contains("\"width\":480"));
        assert!(json.contains("\"height\":640"));
        assert!(json.contains("\"rgba\":[0,255,0,255]"));
    }

    // Test image rotate90 dimensions swap
    #[test]
    fn test_image_rotate90_swaps_dimensions() {
        use image::DynamicImage;
        use image::GenericImageView;

        // Create a 100x200 image
        let img = image::ImageBuffer::from_fn(100, 200, |_x, _y| {
            image::Rgba([255, 0, 0, 255])
        });
        let original = DynamicImage::ImageRgba8(img);

        assert_eq!(original.dimensions(), (100, 200));

        // Rotate 90 degrees
        let rotated = original.rotate90();
        let (w, h) = rotated.dimensions();

        // After 90 degree rotation, width and height should be swapped
        assert_eq!(w, 200);  // Original height
        assert_eq!(h, 100);  // Original width
    }

    // Test image rotate90 preserves pixel colors
    #[test]
    fn test_image_rotate90_preserves_colors() {
        use image::DynamicImage;
        use image::GenericImageView;

        // Create a 3x2 image with all red pixels
        let img = image::ImageBuffer::from_fn(3, 2, |_x, _y| {
            image::Rgba([255, 0, 0, 255])  // Red
        });

        let original = DynamicImage::ImageRgba8(img);
        let rotated = original.rotate90();

        // After rotation, dimensions should swap: 3x2 -> 2x3
        let (w, h) = rotated.dimensions();
        assert_eq!(w, 2);
        assert_eq!(h, 3);

        // All pixels in rotated image should still be red
        for y in 0..h {
            for x in 0..w {
                let pixel = rotated.get_pixel(x, y);
                assert_eq!(pixel[0], 255, "R channel should be 255 at ({}, {})", x, y);
                assert_eq!(pixel[1], 0, "G channel should be 0 at ({}, {})", x, y);
                assert_eq!(pixel[2], 0, "B channel should be 0 at ({}, {})", x, y);
            }
        }
    }

    // Test multiple 90 degree rotations restore original
    #[test]
    fn test_four_rotations_restore_original() {
        use image::DynamicImage;
        use image::GenericImageView;

        // Create a 100x200 image
        let img = image::ImageBuffer::from_fn(100, 200, |_x, _y| {
            image::Rgba([128, 64, 32, 255])
        });
        let original = DynamicImage::ImageRgba8(img);

        // Rotate 4 times (360 degrees)
        let rotated4 = original.rotate90().rotate90().rotate90().rotate90();
        let (w, h) = rotated4.dimensions();

        // Should be back to original dimensions
        assert_eq!(w, 100);
        assert_eq!(h, 200);
    }

    // Test is_private_ip function
    #[test]
    fn test_is_private_ip_10_range() {
        assert!(is_private_ip("10.0.0.0"));
        assert!(is_private_ip("10.255.255.255"));
        assert!(is_private_ip("10.1.2.3"));
    }

    #[test]
    fn test_is_private_ip_172_range() {
        assert!(is_private_ip("172.16.0.0"));
        assert!(is_private_ip("172.31.255.255"));
        assert!(is_private_ip("172.20.1.1"));
        assert!(is_private_ip("172.25.100.50"));
    }

    #[test]
    fn test_is_private_ip_172_invalid_range() {
        // 172.15.x.x and 172.32.x.x are NOT in private range
        assert!(!is_private_ip("172.15.0.0"));
        assert!(!is_private_ip("172.32.0.0"));
    }

    #[test]
    fn test_is_private_ip_192_168_range() {
        assert!(is_private_ip("192.168.0.0"));
        assert!(is_private_ip("192.168.255.255"));
        assert!(is_private_ip("192.168.1.100"));
    }

    #[test]
    fn test_is_private_ip_public_ips() {
        // Public IPs should return false
        assert!(!is_private_ip("8.8.8.8"));
        assert!(!is_private_ip("1.1.1.1"));
        assert!(!is_private_ip("172.217.14.206")); // Google
        assert!(!is_private_ip("151.101.1.140")); // Reddit
    }

    #[test]
    fn test_is_private_ip_loopback() {
        assert!(!is_private_ip("127.0.0.1"));
        assert!(!is_private_ip("127.0.0.2"));
        assert!(!is_private_ip("127.1.2.3"));
    }

    #[test]
    fn test_is_private_ip_link_local() {
        assert!(!is_private_ip("169.254.0.0"));
        assert!(!is_private_ip("169.254.255.255"));
        assert!(!is_private_ip("169.254.1.1"));
    }

    #[test]
    fn test_is_private_ip_invalid_inputs() {
        assert!(!is_private_ip(""));
        assert!(!is_private_ip("not.an.ip"));
        assert!(!is_private_ip("192.168.1")); // only 3 parts
        assert!(!is_private_ip("192.168.1.2.3")); // 5 parts
        assert!(!is_private_ip("abc.def.ghi.jkl"));
        assert!(!is_private_ip("256.256.256.256"));
        assert!(!is_private_ip("-1.0.0.1"));
    }

    #[test]
    fn test_is_private_ip_boundary_values() {
        // Boundary values for 172.16-31 range
        assert!(is_private_ip("172.16.0.0"));
        assert!(is_private_ip("172.31.255.255"));
        assert!(!is_private_ip("172.15.255.255"));
        assert!(!is_private_ip("172.32.0.0"));
    }

    // Test chrono_local_date_string function
    #[test]
    fn test_chrono_local_date_string_format() {
        let date_str = chrono_local_date_string();
        // Should be YYYY-MM-DD format
        assert!(date_str.len() == 10);
        assert!(date_str.chars().nth(4) == Some('-'));
        assert!(date_str.chars().nth(7) == Some('-'));
    }

    // Test write_debug_log doesn't panic
    #[test]
    fn test_write_debug_log_empty_string() {
        write_debug_log("");
        write_debug_log("test log message");
    }

    // Test ConnectionRecord struct
    #[test]
    fn test_connection_record_creation() {
        let record = ConnectionRecord {
            ip: "192.168.1.100".to_string(),
            port: "5555".to_string(),
        };
        assert_eq!(record.ip, "192.168.1.100");
        assert_eq!(record.port, "5555");
    }

    #[test]
    fn test_connection_record_serialize() {
        let record = ConnectionRecord {
            ip: "10.0.0.1".to_string(),
            port: "5556".to_string(),
        };
        let json = serde_json::to_string(&record).unwrap();
        assert!(json.contains("\"ip\":\"10.0.0.1\""));
        assert!(json.contains("\"port\":\"5556\""));
    }

    #[test]
    fn test_connection_record_deserialize() {
        let json = r#"{"ip": "192.168.1.1", "port": "5555"}"#;
        let record: ConnectionRecord = serde_json::from_str(json).unwrap();
        assert_eq!(record.ip, "192.168.1.1");
        assert_eq!(record.port, "5555");
    }

    #[test]
    fn test_connection_record_debug() {
        let record = ConnectionRecord {
            ip: "127.0.0.1".to_string(),
            port: "5555".to_string(),
        };
        let debug_str = format!("{:?}", record);
        assert!(debug_str.contains("ConnectionRecord"));
    }

    // Test LicenseStatus struct
    #[test]
    fn test_license_status_creation() {
        let status = LicenseStatus {
            is_licensed: true,
            device_id: "test_device".to_string(),
            error_message: None,
            expiry_time: Some(1234567890),
            remaining_time: Some(86400),
            create_time: Some(1234500000),
        };
        assert!(status.is_licensed);
        assert_eq!(status.device_id, "test_device");
        assert!(status.error_message.is_none());
        assert!(status.expiry_time.is_some());
    }

    #[test]
    fn test_license_status_not_licensed() {
        let status = LicenseStatus {
            is_licensed: false,
            device_id: "test_device".to_string(),
            error_message: Some("Invalid license".to_string()),
            expiry_time: None,
            remaining_time: None,
            create_time: None,
        };
        assert!(!status.is_licensed);
        assert!(status.error_message.is_some());
    }

    #[test]
    fn test_license_status_serialize() {
        let status = LicenseStatus {
            is_licensed: true,
            device_id: "device123".to_string(),
            error_message: None,
            expiry_time: None,
            remaining_time: None,
            create_time: None,
        };
        let json = serde_json::to_string(&status).unwrap();
        assert!(json.contains("\"is_licensed\":true"));
        assert!(json.contains("\"device_id\":\"device123\""));
    }

    #[test]
    fn test_license_status_debug() {
        let status = LicenseStatus {
            is_licensed: false,
            device_id: "test".to_string(),
            error_message: None,
            expiry_time: None,
            remaining_time: None,
            create_time: None,
        };
        let debug_str = format!("{:?}", status);
        assert!(debug_str.contains("LicenseStatus"));
    }

    // Test DeviceIdResponse struct
    #[test]
    fn test_device_id_response_creation() {
        let response = DeviceIdResponse {
            device_id: "abc123".to_string(),
        };
        assert_eq!(response.device_id, "abc123");
    }

    #[test]
    fn test_device_id_response_serialize() {
        let response = DeviceIdResponse {
            device_id: "test_id_123".to_string(),
        };
        let json = serde_json::to_string(&response).unwrap();
        assert!(json.contains("\"device_id\":\"test_id_123\""));
    }

    // Test get_device_id command
    #[test]
    fn test_get_device_id_command() {
        let result = get_device_id();
        assert!(result.is_ok());
        let response = result.unwrap();
        // Should return a 64-character hex string (zeros since license removed)
        assert_eq!(response.device_id.len(), 64);
    }

    // Test get_license_status command
    #[test]
    fn test_get_license_status_command() {
        let status = get_license_status();
        assert!(status.is_licensed);
        assert_eq!(status.device_id.len(), 64);
        assert!(status.error_message.is_none());
    }

    // Test save_license command
    #[test]
    fn test_save_license_command() {
        let result = save_license("any_license_string".to_string());
        assert!(result.is_ok());
    }
}
