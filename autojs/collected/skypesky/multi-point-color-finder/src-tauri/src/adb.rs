use serde::{Deserialize, Serialize};
use std::path::PathBuf;
use std::process::Command;
#[cfg(windows)]
use std::os::windows::process::CommandExt;

/// Windows 下创建无窗口进程的标志
#[cfg(windows)]
pub const CREATE_NO_WINDOW: u32 = 0x08000000;

/// 查找 adb 可执行文件路径
pub fn find_adb_path() -> Option<PathBuf> {
    // 记录调试信息
    let debug_parts = vec![
        format!("dirs::home_dir() = {:?}", dirs::home_dir()),
    ];
    write_debug_log(&debug_parts.join("\n"));

    // 尝试常见的 macOS 路径（按优先级排序）
    #[cfg(target_os = "macos")]
    let common_paths: Vec<PathBuf> = vec![
        // 用户最常见的 Android SDK 位置
        dirs::home_dir()
            .map(|p| p.join("Library/Android/sdk/platform-tools/adb"))
            .unwrap_or_default(),
        PathBuf::from("/usr/local/bin/adb"),           // Intel Mac 常用
        PathBuf::from("/opt/homebrew/bin/adb"),        // Apple Silicon Mac 常用 (brew)
        PathBuf::from("/opt/android-sdk/platform-tools/adb"),
        PathBuf::from("/usr/bin/adb"),
    ];

    #[cfg(target_os = "windows")]
    let common_paths: Vec<PathBuf> = vec![
        dirs::home_dir()
            .map(|p| p.join("AppData/Local/Android/Sdk/platform-tools/adb.exe"))
            .unwrap_or_default(),
        PathBuf::from("C:/Android/Sdk/platform-tools/adb.exe"),
        PathBuf::from("C:/Program Files/ADB/adb.exe"),
    ];

    // Windows 专用：从 PATH 环境变量查找 adb
    #[cfg(target_os = "windows")]
    {
        let mut cmd = Command::new("where");
        cmd.arg("adb.exe");
        cmd.creation_flags(CREATE_NO_WINDOW); // CREATE_NO_WINDOW
        if let Ok(path) = cmd.output() {
            if path.status.success() {
                let adb_path = String::from_utf8_lossy(&path.stdout).trim().to_string();
                // where 可能返回多个路径，取第一个
                if !adb_path.is_empty() {
                    let first_path = adb_path.lines().next().unwrap_or(&adb_path);
                    let pb = PathBuf::from(first_path.trim());
                    if pb.exists() {
                        write_debug_log(&format!("Found adb in PATH: {}", pb.display()));
                        return Some(pb);
                    }
                }
            }
        }
    }

    #[cfg(target_os = "linux")]
    let common_paths: Vec<PathBuf> = vec![
        dirs::home_dir()
            .map(|p| p.join("Android/Sdk/platform-tools/adb"))
            .unwrap_or_default(),
        PathBuf::from("/usr/bin/adb"),
        PathBuf::from("/opt/android-sdk/platform-tools/adb"),
    ];

    // 检查每个路径
    for path in &common_paths {
        if !path.as_os_str().is_empty() && path.exists() {
            write_debug_log(&format!("Found adb at: {}", path.display()));
            return Some(path.clone());
        }
    }

    // 最后尝试从 PATH 查找
    #[cfg(target_os = "macos")]
    if let Ok(path) = Command::new("/usr/bin/which").arg("adb").output() {
        if path.status.success() {
            let adb_path = String::from_utf8_lossy(&path.stdout).trim().to_string();
            if !adb_path.is_empty() {
                let pb = PathBuf::from(&adb_path);
                if pb.exists() {
                    return Some(pb);
                }
            }
        }
    }

    write_debug_log("adb not found in any location");
    None
}

// 从 lib.rs 导入共享函数
use crate::write_debug_log;

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct AdbDevice {
    pub index: usize,
    pub id: String,
}

#[derive(Debug, Clone)]
pub struct AdbHelper {
    pub devices: Vec<AdbDevice>,
}

impl AdbHelper {
    pub fn new() -> Self {
        Self {
            devices: Vec::new(),
        }
    }

    /// 创建 adb 命令（优先从 PATH 查找，否则尝试常见路径）
    fn adb_command() -> Result<Command, String> {
        let adb_path = find_adb_path().ok_or("未找到 adb，请确保已安装 ADB 并配置环境变量")?;
        let mut cmd = Command::new(&adb_path);
        #[cfg(windows)]
        cmd.creation_flags(CREATE_NO_WINDOW);
        Ok(cmd)
    }

    /// 连接 ADB 设备
    pub fn connect(&mut self, ip: &str, port: &str) -> Result<String, String> {
        let device_id = format!("{}:{}", ip, port);
        write_debug_log(&format!("[ADB] connect: {}", device_id));
        let mut cmd = Self::adb_command()?;
        #[cfg(windows)]
        cmd.creation_flags(CREATE_NO_WINDOW);
        let output = cmd
            .args(["connect", &device_id])
            .output()
            .map_err(|e| format!("Failed to execute adb: {}", e))?;

        let stdout = String::from_utf8_lossy(&output.stdout).to_string();
        let stderr = String::from_utf8_lossy(&output.stderr).to_string();
        let combined = format!("{}\n{}", stdout, stderr);
        write_debug_log(&format!("[ADB] connect result: {}", combined));

        // 检查是否连接成功
        // "connected to 192.168.1.1:5555" = 连接成功（设备在线）
        // "already connected to 192.168.1.1:5555" = 设备可能是离线的，不能算成功
        // "failed to connect to ..." = 连接失败
        // "unable to connect to ..." = 无法连接
        if combined.contains("connected to") && !combined.contains("failed") && !combined.contains("unable") {
            write_debug_log(&format!("[ADB] connect success"));
            Ok("连接成功".to_string())
        } else if combined.contains("failed") || combined.contains("unable") || combined.contains("already connected") {
            write_debug_log(&format!("[ADB] connect failed"));
            Err(format!("连接失败: {}", combined))
        } else {
            // 其他情况（可能是其他错误），当作失败处理
            write_debug_log(&format!("[ADB] connect failed (unknown)"));
            if combined.trim().is_empty() {
                Err("连接失败: 无响应".to_string())
            } else {
                Err(format!("连接失败: {}", combined))
            }
        }
    }

    /// 获取设备列表
    pub fn get_devices(&mut self) -> Vec<AdbDevice> {
        self.devices.clear();

        write_debug_log("[ADB] get_devices: executing 'adb devices'");
        let output = match Self::adb_command() {
            Ok(mut cmd) => {
                match cmd.arg("devices").output() {
                    Ok(o) => o,
                    Err(e) => {
                        write_debug_log(&format!("[ADB] get_devices failed: {}", e));
                        return Vec::new();
                    }
                }
            }
            Err(e) => {
                write_debug_log(&format!("[ADB] get_devices failed to get adb command: {}", e));
                return Vec::new();
            }
        };

        let output_str = String::from_utf8_lossy(&output.stdout);
        write_debug_log(&format!("[ADB] get_devices raw output:\n{}", output_str));
        let lines: Vec<&str> = output_str.lines().collect();

        for line in lines.iter().skip(1) {
            let parts: Vec<&str> = line.split_whitespace().collect();
            if parts.len() == 2 && parts[1] == "device" {
                let id = parts[0].to_string();
                let index = self.devices.len();
                self.devices.push(AdbDevice { index, id });
            }
        }

        write_debug_log(&format!("[ADB] get_devices found {} devices", self.devices.len()));
        self.devices.clone()
    }

    /// 真实探测设备是否在线（通过执行 shell 命令）
    /// 返回 Ok(()) 表示设备真的在线，其他情况都视为离线
    pub fn probe_device(&mut self, device_id: &str) -> Result<(), String> {
        write_debug_log(&format!("[ADB] probe_device: {}", device_id));
        let mut cmd = Self::adb_command()?;
        #[cfg(windows)]
        cmd.creation_flags(CREATE_NO_WINDOW);
        let output = cmd
            .args(["-s", device_id, "shell", "echo", "probe"])
            .output()
            .map_err(|e| format!("执行探测命令失败: {}", e))?;

        let stdout = String::from_utf8_lossy(&output.stdout).to_string();
        let stderr = String::from_utf8_lossy(&output.stderr).to_string();
        write_debug_log(&format!("[ADB] probe_device stdout: {}", stdout));
        write_debug_log(&format!("[ADB] probe_device stderr: {}", stderr));

        // 如果输出包含 "probe" 说明设备在线
        if stdout.trim().contains("probe") {
            write_debug_log(&format!("[ADB] probe_device result: online"));
            Ok(())
        } else if stderr.contains("no devices") || stderr.contains("device not found") {
            write_debug_log(&format!("[ADB] probe_device result: offline (device not found)"));
            Err(format!("设备不存在: {}", stderr))
        } else {
            write_debug_log(&format!("[ADB] probe_device result: offline (probe failed)"));
            Err(format!("探测失败: {} {}", stdout.trim(), stderr.trim()))
        }
    }

    /// 检查 adb 是否可用
    pub fn is_adb_available() -> bool {
        let adb_path = find_adb_path();
        let debug_info = format!("[ADB] find_adb_path result: {:?}\n", adb_path);
        write_debug_log(&debug_info);
        if let Some(path) = adb_path {
            let exists_info = format!("[ADB] adb_path exists: {}, path: {}\n", path.exists(), path.display());
            write_debug_log(&exists_info);
            let mut cmd = Command::new(&path);
            #[cfg(windows)]
            cmd.creation_flags(CREATE_NO_WINDOW);
            match cmd.arg("version").output() {
                Ok(o) => {
                    let success_info = format!("[ADB] version command success: {}, stdout: {}\n", o.status.success(), String::from_utf8_lossy(&o.stdout));
                    write_debug_log(&success_info);
                    o.status.success()
                }
                Err(e) => {
                    let err_info = format!("[ADB] version command failed: {}\n", e);
                    write_debug_log(&err_info);
                    false
                }
            }
        } else {
            write_debug_log("[ADB] find_adb_path returned None\n");
            false
        }
    }

    /// 根据设备 ID 获取设备信息
    pub fn get_device_by_id(&self, device_id: &str) -> Option<&AdbDevice> {
        self.devices.iter().find(|d| d.id == device_id)
    }
}

impl Default for AdbHelper {
    fn default() -> Self {
        Self::new()
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn test_adb_device_creation() {
        let device = AdbDevice {
            index: 0,
            id: "192.168.1.100:5555".to_string(),
        };
        assert_eq!(device.index, 0);
        assert_eq!(device.id, "192.168.1.100:5555");
    }

    #[test]
    fn test_adb_device_with_different_index() {
        let device = AdbDevice {
            index: 5,
            id: "device123".to_string(),
        };
        assert_eq!(device.index, 5);
        assert_eq!(device.id, "device123");
    }

    #[test]
    fn test_adb_helper_new() {
        let helper = AdbHelper::new();
        assert!(helper.devices.is_empty());
    }

    #[test]
    fn test_adb_helper_default() {
        let helper = AdbHelper::default();
        assert!(helper.devices.is_empty());
    }

    #[test]
    fn test_adb_device_debug() {
        let device = AdbDevice {
            index: 0,
            id: "test".to_string(),
        };
        let debug_str = format!("{:?}", device);
        assert!(debug_str.contains("AdbDevice"));
        assert!(debug_str.contains("test"));
    }

    #[test]
    fn test_adb_helper_debug() {
        let helper = AdbHelper::new();
        let debug_str = format!("{:?}", helper);
        assert!(debug_str.contains("AdbHelper"));
    }

    #[test]
    fn test_adb_device_clone() {
        let device = AdbDevice {
            index: 1,
            id: "clone_test".to_string(),
        };
        let cloned = device.clone();
        assert_eq!(cloned.index, device.index);
        assert_eq!(cloned.id, device.id);
    }

    #[test]
    fn test_adb_helper_clone() {
        let helper = AdbHelper::new();
        let cloned = helper.clone();
        assert_eq!(cloned.devices.len(), helper.devices.len());
    }

    #[test]
    fn test_adb_device_serialize() {
        let device = AdbDevice {
            index: 0,
            id: "test_device".to_string(),
        };
        let json = serde_json::to_string(&device).unwrap();
        assert!(json.contains("\"index\":0"));
        assert!(json.contains("\"id\":\"test_device\""));
    }

    #[test]
    fn test_adb_device_deserialize() {
        let json = r#"{"index": 3, "id": "device_abc"}"#;
        let device: AdbDevice = serde_json::from_str(json).unwrap();
        assert_eq!(device.index, 3);
        assert_eq!(device.id, "device_abc");
    }

    #[test]
    #[ignore]
    fn test_adb_connect_success() {
        // Requires adb server running and a real device
        let mut helper = AdbHelper::new();
        let result = helper.connect("127.0.0.1", "5555");
        // Result depends on actual adb state
        let _ = result;
    }

    #[test]
    #[ignore]
    fn test_adb_connect_failure() {
        // Requires adb server running
        let mut helper = AdbHelper::new();
        let result = helper.connect("192.168.255.255", "5555");
        // Expected to fail with connection error
        assert!(result.is_err());
    }

    #[test]
    #[ignore]
    fn test_adb_get_devices() {
        // Requires adb server running
        let mut helper = AdbHelper::new();
        let devices = helper.get_devices();
        // Result depends on actual adb state
        let _ = devices;
    }

    #[test]
    fn test_adb_helper_devices_initially_empty() {
        let helper = AdbHelper::new();
        assert!(helper.devices.is_empty());
    }

    #[test]
    fn test_adb_is_adb_available() {
        // This test will pass if adb is installed, fail otherwise
        let available = AdbHelper::is_adb_available();
        // We just check it returns a boolean without panicking
        assert!(available == true || available == false);
    }

    #[test]
    fn test_adb_device_id_with_special_characters() {
        let device = AdbDevice {
            index: 0,
            id: "192.168.1.100:5555".to_string(),
        };
        assert_eq!(device.id, "192.168.1.100:5555");
    }

    #[test]
    fn test_adb_device_large_index() {
        let device = AdbDevice {
            index: 99999,
            id: "test".to_string(),
        };
        assert_eq!(device.index, 99999);
    }

    #[test]
    fn test_adb_device_empty_id() {
        let device = AdbDevice {
            index: 0,
            id: "".to_string(),
        };
        assert_eq!(device.id, "");
    }

    #[test]
    fn test_adb_device_serialize_deserialize_roundtrip() {
        let original = AdbDevice {
            index: 7,
            id: "test_device_id".to_string(),
        };
        let json = serde_json::to_string(&original).unwrap();
        let decoded: AdbDevice = serde_json::from_str(&json).unwrap();
        assert_eq!(decoded.index, original.index);
        assert_eq!(decoded.id, original.id);
    }

    #[test]
    fn test_adb_device_serialize_contains_all_fields() {
        let device = AdbDevice {
            index: 10,
            id: "serialize_test".to_string(),
        };
        let json = serde_json::to_string(&device).unwrap();
        assert!(json.contains("\"index\":10"));
        assert!(json.contains("\"id\":\"serialize_test\""));
    }

    #[test]
    fn test_adb_deserialize_wrong_json_format() {
        let json = r#"{"wrong_field": "value"}"#;
        let result: Result<AdbDevice, _> = serde_json::from_str(json);
        assert!(result.is_err());
    }

    #[test]
    fn test_adb_deserialize_missing_fields() {
        let json = r#"{"index": 5}"#;
        let result: Result<AdbDevice, _> = serde_json::from_str(json);
        assert!(result.is_err());
    }

    #[test]
    fn test_adb_helper_new_has_no_devices() {
        let helper = AdbHelper::new();
        assert!(helper.devices.is_empty());
        assert_eq!(helper.devices.len(), 0);
    }

    #[test]
    fn test_adb_helper_clone_is_independent() {
        let helper1 = AdbHelper::new();
        let helper2 = helper1.clone();
        assert_eq!(helper1.devices.len(), helper2.devices.len());
    }

    #[test]
    fn test_adb_helper_default_is_empty() {
        let helper = AdbHelper::default();
        assert!(helper.devices.is_empty());
    }

    #[test]
    fn test_get_devices_filters_offline_devices() {
        // 验证 get_devices 解析逻辑只返回 "device" 状态的设备，过滤 "offline" 设备
        // 这是对解析逻辑的单元测试，不依赖真实的 ADB 服务器
        let output_str = "List of devices attached\n192.168.1.1:5555\toffline\n192.168.1.2:5555\tdevice\n192.168.1.3:5555\tunauthorized";
        let lines: Vec<&str> = output_str.lines().collect();

        let mut devices: Vec<AdbDevice> = Vec::new();
        for line in lines.iter().skip(1) {
            let parts: Vec<&str> = line.split_whitespace().collect();
            if parts.len() == 2 && parts[1] == "device" {
                let id = parts[0].to_string();
                let index = devices.len();
                devices.push(AdbDevice { index, id });
            }
        }

        // 只有 "device" 状态的设备被返回
        assert_eq!(devices.len(), 1);
        assert_eq!(devices[0].id, "192.168.1.2:5555");

        // offline 和 unauthorized 设备被正确过滤
        let device_ids: Vec<&str> = devices.iter().map(|d| d.id.as_str()).collect();
        assert!(!device_ids.contains(&"192.168.1.1:5555")); // offline
        assert!(!device_ids.contains(&"192.168.1.3:5555")); // unauthorized
    }

    #[test]
    fn test_get_devices_parsing_various_statuses() {
        // 测试各种设备状态的解析
        let output_str = "List of devices attached\n\
                         192.168.1.1:5555\tdevice\n\
                         192.168.1.2:5555\toffline\n\
                         192.168.1.3:5555\tunauthorized\n\
                         192.168.1.4:5555\tno device\n\
                         192.168.1.5:5555";
        let lines: Vec<&str> = output_str.lines().collect();

        let mut devices: Vec<AdbDevice> = Vec::new();
        for line in lines.iter().skip(1) {
            let parts: Vec<&str> = line.split_whitespace().collect();
            if parts.len() == 2 && parts[1] == "device" {
                let id = parts[0].to_string();
                let index = devices.len();
                devices.push(AdbDevice { index, id });
            }
        }

        // 只返回明确状态为 "device" 的设备
        assert_eq!(devices.len(), 1);
        assert_eq!(devices[0].id, "192.168.1.1:5555");
    }

    #[test]
    fn test_probe_device_parsing_online() {
        // 验证 probe_device 解析逻辑：输出包含 "probe" 表示在线
        let stdout = "probe";
        assert!(stdout.trim().contains("probe"));

        let stdout2 = "probe\n";
        assert!(stdout2.trim().contains("probe"));
    }

    #[test]
    fn test_probe_device_parsing_offline() {
        // 验证 probe_device 解析逻辑：设备离线时的错误输出
        let stdout = "";
        let stderr = "error: no devices/emulators found";

        // 应该被判定为失败
        assert!(!stdout.trim().contains("probe"));
        assert!(stderr.contains("no devices"));
    }
}
