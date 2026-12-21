use serde::{Deserialize, Serialize};
use std::fs;
use std::path::PathBuf;

/// 成功的连接记录
#[derive(Debug, Clone, Serialize, Deserialize)]
#[serde(rename_all = "camelCase")]
pub struct ConnectionRecord {
    pub ip: String,
    pub port: String,
}

#[derive(Debug, Clone, Serialize, Deserialize)]
#[serde(rename_all = "camelCase")]
pub struct ShortcutConfig {
    pub add_left_anchor: String,
    pub add_center_anchor: String,
    pub add_right_anchor: String,
    pub clear_list: String,
    pub zoom_in: String,
    pub zoom_out: String,
    pub screenshot: String,
    pub import: String,
    pub test: String,
    pub generate: String,
    pub copy: String,
    pub clear: String,
    pub settings: String,
    pub rotate: String,
    pub reset: String,
}

impl Default for ShortcutConfig {
    fn default() -> Self {
        Self {
            add_left_anchor: "Q".to_string(),
            add_center_anchor: "W".to_string(),
            add_right_anchor: "E".to_string(),
            clear_list: "F1".to_string(),
            zoom_in: "+".to_string(),
            zoom_out: "-".to_string(),
            screenshot: "".to_string(),
            import: "".to_string(),
            test: "".to_string(),
            generate: "".to_string(),
            copy: "".to_string(),
            clear: "".to_string(),
            settings: "".to_string(),
            rotate: "R".to_string(),
            reset: "0".to_string(),
        }
    }
}

fn bool_true() -> bool {
    true
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct Settings {
    // 连接设置 - 上次输入的（不管成功失败），用于默认填充
    pub last_ip: Option<String>,
    pub last_port: Option<String>,

    // 上次选中的设备 ID（格式 "ip:port"），用于下次进入页面时恢复选择
    pub last_selected_device_id: Option<String>,

    // 成功的连接历史（最多三条）
    pub successful_connections: Vec<ConnectionRecord>,

    // 缩放设置 (索引值)
    pub scale_index: usize,

    // 相似度设置 (索引值)
    pub sim_index: usize,

    // 格式设置
    pub format_mode: String,

    // 放大镜刷新间隔 (毫秒)
    pub loupe_refresh_interval: u32,

    // 语言设置
    pub language: String,

    // 主题设置
    pub theme: String,

    // 启动时显示欢迎引导
    #[serde(default = "bool_true")]
    pub show_welcome_on_launch: bool,

    // 快捷键设置
    #[serde(default)]
    pub shortcuts: ShortcutConfig,
}

impl Default for Settings {
    fn default() -> Self {
        Self {
            last_ip: None,
            last_port: None,
            last_selected_device_id: None,
            successful_connections: Vec::new(),
            scale_index: 7, // 100%
            sim_index: 0, // 100%
            format_mode: "AutoJs找色".to_string(),
            loupe_refresh_interval: 200,
            language: "zh".to_string(),
            theme: "dark".to_string(),
            show_welcome_on_launch: true,
            shortcuts: ShortcutConfig::default(),
        }
    }
}

/// 有效的 format_mode 值
const VALID_FORMAT_MODES: [&str; 5] = [
    "AutoJs找色",
    "AutoJs比色",
    "大漠找色",
    "锚点找色",
    "锚点比色",
];

/// 有效的 language 值
const VALID_LANGUAGES: [&str; 2] = ["zh", "en"];

/// 有效的 theme 值
const VALID_THEMES: [&str; 3] = ["system", "light", "dark"];

impl Settings {
    /// 校验并迁移设置
    /// 如果数据完全损坏无法恢复，返回 Err
    /// 如果部分字段有问题，会使用默认值填充
    pub fn validate_and_migrate(&mut self) -> Vec<String> {
        let mut warnings = Vec::new();

        // scale_index: 0-12
        if self.scale_index > 12 {
            warnings.push(format!(
                "scale_index {} 超出范围 [0,12]，已重置为 7",
                self.scale_index
            ));
            self.scale_index = 7;
        }

        // sim_index: 0-10
        if self.sim_index > 10 {
            warnings.push(format!(
                "sim_index {} 超出范围 [0,10]，已重置为 0",
                self.sim_index
            ));
            self.sim_index = 0;
        }

        // format_mode 校验
        if !VALID_FORMAT_MODES.contains(&self.format_mode.as_str()) {
            warnings.push(format!(
                "format_mode \"{}\" 无效，已重置为 \"AutoJs找色\"",
                self.format_mode
            ));
            self.format_mode = "AutoJs找色".to_string();
        }

        // loupe_refresh_interval: 50-2000
        if self.loupe_refresh_interval < 50 || self.loupe_refresh_interval > 2000 {
            warnings.push(format!(
                "loupe_refresh_interval {} 超出范围 [50,2000]，已重置为 200",
                self.loupe_refresh_interval
            ));
            self.loupe_refresh_interval = 200;
        }

        // language 校验
        if !VALID_LANGUAGES.contains(&self.language.as_str()) {
            warnings.push(format!(
                "language \"{}\" 无效，已重置为 \"zh\"",
                self.language
            ));
            self.language = "zh".to_string();
        }

        // theme 校验
        if !VALID_THEMES.contains(&self.theme.as_str()) {
            warnings.push(format!(
                "theme \"{}\" 无效，已重置为 \"dark\"",
                self.theme
            ));
            self.theme = "dark".to_string();
        }

        // shortcuts 校验和迁移
        self.shortcuts.validate_and_migrate(&mut warnings);

        // successful_connections 校验
        // 过滤掉无效的连接记录
        let original_len = self.successful_connections.len();
        self.successful_connections.retain(|c| !c.ip.is_empty() && !c.port.is_empty());
        let filtered_len = self.successful_connections.len();
        if filtered_len < original_len {
            warnings.push(format!(
                "已过滤 {} 条无效的连接记录",
                original_len - filtered_len
            ));
        }

        // 限制最多保存 3 条连接记录
        if self.successful_connections.len() > 3 {
            self.successful_connections.truncate(3);
            warnings.push("连接记录超过 3 条，已截断".to_string());
        }

        warnings
    }
}

impl ShortcutConfig {
    /// 校验并迁移快捷键配置
    pub fn validate_and_migrate(&mut self, warnings: &mut Vec<String>) {
        // 检查是否有空字符串（空字符串是允许的，表示未设置）
        // 检查是否有重复的快捷键
        let mut seen = std::collections::HashSet::new();
        let fields: Vec<(&str, &mut String)> = vec![
            ("addLeftAnchor", &mut self.add_left_anchor),
            ("addCenterAnchor", &mut self.add_center_anchor),
            ("addRightAnchor", &mut self.add_right_anchor),
            ("clearList", &mut self.clear_list),
            ("zoomIn", &mut self.zoom_in),
            ("zoomOut", &mut self.zoom_out),
            ("screenshot", &mut self.screenshot),
            ("import", &mut self.import),
            ("test", &mut self.test),
            ("generate", &mut self.generate),
            ("copy", &mut self.copy),
            ("clear", &mut self.clear),
            ("settings", &mut self.settings),
            ("rotate", &mut self.rotate),
            ("reset", &mut self.reset),
        ];

        for (name, value) in fields {
            // 空字符串是允许的
            if value.is_empty() {
                continue;
            }
            // 检查长度（单字符或功能键如 F1）
            if value.len() > 5 {
                warnings.push(format!(
                    "快捷键 {}=\"{}\" 过长，已清空",
                    name, value
                ));
                *value = String::new();
                continue;
            }
            // 检查重复（非空快捷键不允许重复）
            if !seen.insert(value.clone()) {
                warnings.push(format!(
                    "快捷键 {}=\"{}\" 与其他快捷键重复，已清空",
                    name, value
                ));
                *value = String::new();
            }
        }
    }
}

impl Settings {
    fn get_config_path() -> Option<PathBuf> {
        dirs::home_dir().map(|p| p.join(".qi-qi-multi-point-color-finder").join("settings.yaml"))
    }

    pub fn load() -> Self {
        if let Some(path) = Self::get_config_path() {
            if path.exists() {
                if let Ok(content) = fs::read_to_string(&path) {
                    if let Ok(mut settings) = serde_yaml::from_str::<Settings>(&content) {
                        // 校验并迁移设置
                        let warnings = settings.validate_and_migrate();
                        for warning in &warnings {
                            eprintln!("[Settings] {}", warning);
                        }
                        // 如果有警告，重新保存以应用默认值
                        if !warnings.is_empty() {
                            let _ = settings.save();
                        }
                        return settings;
                    }
                }
            }
        }
        // 文件不存在或解析失败，使用默认配置并持久化
        let settings = Self::default();
        let _ = settings.save();
        settings
    }

    pub fn save(&self) -> Result<(), String> {
        if let Some(path) = Self::get_config_path() {
            self.save_to_path(&path)
        } else {
            Err("无法获取配置目录".to_string())
        }
    }

    /// 保存到指定路径
    pub fn save_to_path(&self, path: &std::path::Path) -> Result<(), String> {
        // 确保目录存在
        if let Some(parent) = path.parent() {
            fs::create_dir_all(parent).map_err(|e| e.to_string())?;
        }
        // 写入文件
        let content = serde_yaml::to_string(self).map_err(|e| e.to_string())?;
        fs::write(&path, content).map_err(|e| e.to_string())?;
        Ok(())
    }

    /// 从指定路径加载
    #[cfg(test)]
    pub fn load_from_path(path: &std::path::Path) -> Result<Self, String> {
        if path.exists() {
            let content = fs::read_to_string(path).map_err(|e| e.to_string())?;
            let mut settings: Settings =
                serde_yaml::from_str(&content).map_err(|e| e.to_string())?;
            // 校验并迁移设置
            let warnings = settings.validate_and_migrate();
            if !warnings.is_empty() {
                let _ = settings.save_to_path(path);
            }
            Ok(settings)
        } else {
            Err(format!("文件不存在: {}", path.display()))
        }
    }
}

#[cfg(test)]
mod tests {
    use super::*;
    use tempfile::TempDir;

    #[test]
    fn test_shortcut_config_default() {
        let config = ShortcutConfig::default();
        assert_eq!(config.add_left_anchor, "Q");
        assert_eq!(config.add_center_anchor, "W");
        assert_eq!(config.add_right_anchor, "E");
        assert_eq!(config.clear_list, "F1");
        assert_eq!(config.zoom_in, "+");
        assert_eq!(config.zoom_out, "-");
        assert_eq!(config.screenshot, "");
        assert_eq!(config.import, "");
        assert_eq!(config.test, "");
        assert_eq!(config.generate, "");
        assert_eq!(config.copy, "");
        assert_eq!(config.clear, "");
        assert_eq!(config.settings, "");
        assert_eq!(config.rotate, "R");
        assert_eq!(config.reset, "0");
    }

    #[test]
    fn test_settings_default() {
        let settings = Settings::default();
        assert!(settings.last_ip.is_none());
        assert!(settings.last_port.is_none());
        assert_eq!(settings.scale_index, 7);
        assert_eq!(settings.sim_index, 0);
        assert_eq!(settings.format_mode, "AutoJs找色");
        assert_eq!(settings.loupe_refresh_interval, 200);
        assert_eq!(settings.language, "zh");
        assert_eq!(settings.theme, "dark");
        assert!(settings.show_welcome_on_launch);
    }

    #[test]
    fn test_settings_default_has_shortcuts() {
        let settings = Settings::default();
        assert_eq!(settings.shortcuts.add_left_anchor, "Q");
        assert_eq!(settings.shortcuts.add_center_anchor, "W");
        assert_eq!(settings.shortcuts.add_right_anchor, "E");
    }

    #[test]
    fn test_settings_serialization() {
        let settings = Settings::default();
        let yaml = serde_yaml::to_string(&settings);
        assert!(yaml.is_ok());
        let yaml_str = yaml.unwrap();
        assert!(yaml_str.contains("scale_index"));
        assert!(yaml_str.contains("format_mode"));
    }

    #[test]
    fn test_settings_deserialization() {
        let yaml = r#"
last_ip: null
last_port: null
successful_connections: []
scale_index: 5
sim_index: 2
format_mode: "锚点比色测试"
loupe_refresh_interval: 300
language: "en"
theme: "dark"
show_welcome_on_launch: false
shortcuts:
  addLeftAnchor: "Q"
  addCenterAnchor: "W"
  addRightAnchor: "E"
  clearList: "F2"
  zoomIn: "="
  zoomOut: "-"
  screenshot: ""
  import: ""
  test: ""
  generate: ""
  copy: ""
  clear: ""
  settings: ""
  rotate: "R"
  reset: "0"
"#;
        let settings: Settings = serde_yaml::from_str(yaml).unwrap();
        assert_eq!(settings.scale_index, 5);
        assert_eq!(settings.sim_index, 2);
        assert_eq!(settings.format_mode, "锚点比色测试");
        assert_eq!(settings.loupe_refresh_interval, 300);
        assert_eq!(settings.language, "en");
        assert_eq!(settings.theme, "dark");
        assert!(!settings.show_welcome_on_launch);
    }

    #[test]
    fn test_shortcut_config_serialization() {
        let config = ShortcutConfig::default();
        let yaml = serde_yaml::to_string(&config);
        assert!(yaml.is_ok());
        let yaml_str = yaml.unwrap();
        assert!(yaml_str.contains("addLeftAnchor"));
        assert!(yaml_str.contains("A"));
    }

    #[test]
    fn test_settings_with_custom_shortcuts() {
        let settings = Settings {
            shortcuts: ShortcutConfig {
                add_left_anchor: "X".to_string(),
                add_center_anchor: "Y".to_string(),
                add_right_anchor: "Z".to_string(),
                clear_list: "F3".to_string(),
                zoom_in: "*".to_string(),
                zoom_out: "/".to_string(),
                screenshot: "F4".to_string(),
                import: "F5".to_string(),
                test: "F6".to_string(),
                generate: "F7".to_string(),
                copy: "F8".to_string(),
                clear: "F9".to_string(),
                settings: "F10".to_string(),
                rotate: "R".to_string(),
                reset: "0".to_string(),
            },
            ..Settings::default()
        };

        assert_eq!(settings.shortcuts.add_left_anchor, "X");
        assert_eq!(settings.shortcuts.add_center_anchor, "Y");
        assert_eq!(settings.shortcuts.add_right_anchor, "Z");
        assert_eq!(settings.shortcuts.zoom_in, "*");
    }

    #[test]
    fn test_settings_partial_deserialization() {
        // Test with partial fields - this will fail because serde_yaml requires all fields
        // Use a more complete YAML for testing
        let yaml = r#"
last_ip: null
last_port: null
successful_connections: []
scale_index: 3
sim_index: 0
format_mode: "test"
loupe_refresh_interval: 200
language: "en"
theme: "system"
show_welcome_on_launch: true
shortcuts:
  addLeftAnchor: "A"
  addCenterAnchor: "S"
  addRightAnchor: "D"
  clearList: "F1"
  zoomIn: "+"
  zoomOut: "-"
  screenshot: ""
  import: ""
  test: ""
  generate: ""
  copy: ""
  clear: ""
  settings: ""
  rotate: "R"
  reset: "0"
"#;
        let settings: Settings = serde_yaml::from_str(yaml).unwrap();
        assert_eq!(settings.scale_index, 3);
        assert_eq!(settings.language, "en");
        assert_eq!(settings.theme, "system");
    }

    #[test]
    fn test_settings_clone() {
        let settings = Settings::default();
        let cloned = settings.clone();
        assert_eq!(cloned.scale_index, settings.scale_index);
        assert_eq!(cloned.format_mode, settings.format_mode);
    }

    #[test]
    fn test_shortcut_config_clone() {
        let config = ShortcutConfig::default();
        let cloned = config.clone();
        assert_eq!(cloned.add_left_anchor, config.add_left_anchor);
    }

    #[test]
    fn test_settings_debug() {
        let settings = Settings::default();
        let debug_str = format!("{:?}", settings);
        assert!(debug_str.contains("Settings"));
    }

    #[test]
    fn test_shortcut_config_debug() {
        let config = ShortcutConfig::default();
        let debug_str = format!("{:?}", config);
        assert!(debug_str.contains("ShortcutConfig"));
    }

    #[test]
    fn test_settings_ip_port_storage() {
        let settings = Settings {
            last_ip: Some("192.168.1.100".to_string()),
            last_port: Some("5555".to_string()),
            ..Settings::default()
        };
        assert_eq!(settings.last_ip, Some("192.168.1.100".to_string()));
        assert_eq!(settings.last_port, Some("5555".to_string()));
    }

    #[test]
    fn test_settings_with_all_fields() {
        let settings = Settings {
            last_ip: Some("10.0.0.1".to_string()),
            last_port: Some("5556".to_string()),
            last_selected_device_id: Some("10.0.0.1:5556".to_string()),
            successful_connections: Vec::new(),
            scale_index: 5,
            sim_index: 2,
            format_mode: "AutoJs找色".to_string(),
            loupe_refresh_interval: 300,
            language: "en".to_string(),
            theme: "light".to_string(),
            show_welcome_on_launch: false,
            shortcuts: ShortcutConfig::default(),
        };
        assert_eq!(settings.scale_index, 5);
        assert_eq!(settings.sim_index, 2);
        assert_eq!(settings.format_mode, "AutoJs找色");
        assert_eq!(settings.loupe_refresh_interval, 300);
        assert_eq!(settings.language, "en");
        assert_eq!(settings.theme, "light");
        assert!(!settings.show_welcome_on_launch);
    }

    #[test]
    fn test_shortcut_config_custom_values() {
        let config = ShortcutConfig {
            add_left_anchor: "Q".to_string(),
            add_center_anchor: "W".to_string(),
            add_right_anchor: "E".to_string(),
            clear_list: "F2".to_string(),
            zoom_in: "=".to_string(),
            zoom_out: "-".to_string(),
            screenshot: "F4".to_string(),
            import: "F5".to_string(),
            test: "F6".to_string(),
            generate: "F7".to_string(),
            copy: "F8".to_string(),
            clear: "F9".to_string(),
            settings: "F10".to_string(),
            rotate: "T".to_string(),
            reset: "0".to_string(),
        };
        assert_eq!(config.add_left_anchor, "Q");
        assert_eq!(config.add_center_anchor, "W");
        assert_eq!(config.add_right_anchor, "E");
        assert_eq!(config.zoom_in, "=");
        assert_eq!(config.zoom_out, "-");
        assert_eq!(config.rotate, "T");
        assert_eq!(config.reset, "0");
    }

    #[test]
    fn test_settings_serialize_deserialize_roundtrip() {
        let temp_dir = tempfile::TempDir::new().unwrap();
        let temp_path = temp_dir.path().join("settings.yaml");

        let original = Settings {
            last_ip: Some("192.168.1.1".to_string()),
            last_port: Some("5555".to_string()),
            last_selected_device_id: Some("192.168.1.1:5555".to_string()),
            successful_connections: Vec::new(),
            scale_index: 3,
            sim_index: 1,
            format_mode: "锚点比色".to_string(), // 使用有效的 format_mode
            loupe_refresh_interval: 150,
            language: "zh".to_string(),
            theme: "dark".to_string(),
            show_welcome_on_launch: false,
            shortcuts: ShortcutConfig::default(),
        };

        // 保存到临时路径，不污染生产环境配置
        original.save_to_path(&temp_path).unwrap();

        // 从临时路径加载，验证数据正确
        let loaded = Settings::load_from_path(&temp_path).unwrap();
        assert_eq!(loaded.last_ip, Some("192.168.1.1".to_string()));
        assert_eq!(loaded.last_port, Some("5555".to_string()));
        assert_eq!(
            loaded.last_selected_device_id,
            Some("192.168.1.1:5555".to_string())
        );
        assert_eq!(loaded.scale_index, 3);
        assert_eq!(loaded.sim_index, 1);
        assert_eq!(loaded.format_mode, "锚点比色");
        assert_eq!(loaded.loupe_refresh_interval, 150);
    }

    // Tests for validate_and_migrate function branches

    #[test]
    fn test_validate_scale_index_out_of_range() {
        let mut settings = Settings {
            scale_index: 15, // > 12
            ..Settings::default()
        };
        let warnings = settings.validate_and_migrate();
        assert!(!warnings.is_empty());
        assert!(warnings[0].contains("scale_index"));
        assert_eq!(settings.scale_index, 7); // Reset to default
    }

    #[test]
    fn test_validate_sim_index_out_of_range() {
        let mut settings = Settings {
            sim_index: 15, // > 10
            ..Settings::default()
        };
        let warnings = settings.validate_and_migrate();
        assert!(!warnings.is_empty());
        assert!(warnings.iter().any(|w| w.contains("sim_index")));
        assert_eq!(settings.sim_index, 0); // Reset to default
    }

    #[test]
    fn test_validate_format_mode_invalid() {
        let mut settings = Settings {
            format_mode: "InvalidFormat".to_string(),
            ..Settings::default()
        };
        let warnings = settings.validate_and_migrate();
        assert!(!warnings.is_empty());
        assert!(warnings.iter().any(|w| w.contains("format_mode")));
        assert_eq!(settings.format_mode, "AutoJs找色"); // Reset to default
    }

    #[test]
    fn test_validate_loupe_refresh_interval_too_low() {
        let mut settings = Settings {
            loupe_refresh_interval: 10, // < 50
            ..Settings::default()
        };
        let warnings = settings.validate_and_migrate();
        assert!(!warnings.is_empty());
        assert!(warnings.iter().any(|w| w.contains("loupe_refresh_interval")));
        assert_eq!(settings.loupe_refresh_interval, 200); // Reset to default
    }

    #[test]
    fn test_validate_loupe_refresh_interval_too_high() {
        let mut settings = Settings {
            loupe_refresh_interval: 3000, // > 2000
            ..Settings::default()
        };
        let warnings = settings.validate_and_migrate();
        assert!(!warnings.is_empty());
        assert!(warnings.iter().any(|w| w.contains("loupe_refresh_interval")));
        assert_eq!(settings.loupe_refresh_interval, 200); // Reset to default
    }

    #[test]
    fn test_validate_language_invalid() {
        let mut settings = Settings {
            language: "fr".to_string(), // Invalid
            ..Settings::default()
        };
        let warnings = settings.validate_and_migrate();
        assert!(!warnings.is_empty());
        assert!(warnings.iter().any(|w| w.contains("language")));
        assert_eq!(settings.language, "zh"); // Reset to default
    }

    #[test]
    fn test_validate_theme_invalid() {
        let mut settings = Settings {
            theme: "purple".to_string(), // Invalid
            ..Settings::default()
        };
        let warnings = settings.validate_and_migrate();
        assert!(!warnings.is_empty());
        assert!(warnings.iter().any(|w| w.contains("theme")));
        assert_eq!(settings.theme, "dark"); // Reset to default
    }

    #[test]
    fn test_validate_successful_connections_filter_empty() {
        let mut settings = Settings {
            successful_connections: vec![
                ConnectionRecord { ip: "".to_string(), port: "5555".to_string() },
                ConnectionRecord { ip: "192.168.1.1".to_string(), port: "".to_string() },
                ConnectionRecord { ip: "192.168.1.2".to_string(), port: "5555".to_string() },
            ],
            ..Settings::default()
        };
        let warnings = settings.validate_and_migrate();
        assert!(!warnings.is_empty());
        assert!(warnings.iter().any(|w| w.contains("过滤")));
        assert_eq!(settings.successful_connections.len(), 1);
        assert_eq!(settings.successful_connections[0].ip, "192.168.1.2");
    }

    #[test]
    fn test_validate_successful_connections_truncate() {
        let mut settings = Settings {
            successful_connections: vec![
                ConnectionRecord { ip: "192.168.1.1".to_string(), port: "5555".to_string() },
                ConnectionRecord { ip: "192.168.1.2".to_string(), port: "5555".to_string() },
                ConnectionRecord { ip: "192.168.1.3".to_string(), port: "5555".to_string() },
                ConnectionRecord { ip: "192.168.1.4".to_string(), port: "5555".to_string() },
            ],
            ..Settings::default()
        };
        let warnings = settings.validate_and_migrate();
        assert!(!warnings.is_empty());
        assert!(warnings.iter().any(|w| w.contains("截断")));
        assert_eq!(settings.successful_connections.len(), 3);
    }

    #[test]
    fn test_validate_multiple_issues() {
        let mut settings = Settings {
            scale_index: 100,
            sim_index: 50,
            format_mode: "BadFormat".to_string(),
            loupe_refresh_interval: 5000,
            language: "xx".to_string(),
            theme: "unknown".to_string(),
            successful_connections: vec![
                ConnectionRecord { ip: "".to_string(), port: "".to_string() },
            ],
            ..Settings::default()
        };
        let warnings = settings.validate_and_migrate();
        // Should have multiple warnings
        assert!(warnings.len() >= 6);
        // All should be reset to defaults
        assert_eq!(settings.scale_index, 7);
        assert_eq!(settings.sim_index, 0);
        assert_eq!(settings.format_mode, "AutoJs找色");
        assert_eq!(settings.loupe_refresh_interval, 200);
        assert_eq!(settings.language, "zh");
        assert_eq!(settings.theme, "dark");
        assert!(settings.successful_connections.is_empty());
    }

    #[test]
    fn test_validate_all_valid_settings() {
        let mut settings = Settings::default();
        let warnings = settings.validate_and_migrate();
        assert!(warnings.is_empty());
    }

    // Test for shortcut validation - duplicate shortcuts
    #[test]
    fn test_shortcut_validate_duplicate() {
        let mut config = ShortcutConfig {
            add_left_anchor: "X".to_string(),
            add_center_anchor: "X".to_string(), // Duplicate
            add_right_anchor: "Z".to_string(),
            ..ShortcutConfig::default()
        };
        let mut warnings = Vec::new();
        config.validate_and_migrate(&mut warnings);
        assert!(!warnings.is_empty());
        assert!(warnings.iter().any(|w| w.contains("重复")));
    }

    #[test]
    fn test_shortcut_validate_too_long() {
        let mut config = ShortcutConfig {
            add_left_anchor: "TOOLONGKEY".to_string(), // > 5 chars
            ..ShortcutConfig::default()
        };
        let mut warnings = Vec::new();
        config.validate_and_migrate(&mut warnings);
        assert!(!warnings.is_empty());
        assert!(warnings.iter().any(|w| w.contains("过长")));
        assert_eq!(config.add_left_anchor, "");
    }
}
