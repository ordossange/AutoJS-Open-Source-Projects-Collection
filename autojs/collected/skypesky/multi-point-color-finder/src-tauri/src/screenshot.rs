use serde::{Deserialize, Serialize};
use std::net::TcpStream;
use std::io::{Read, Write};
use std::time::Duration;
use anyhow::Result;

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct RunData {
    pub id: String,
    pub name: String,
    #[serde(rename = "command")]
    pub cmd: String,
    pub script: String,
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct RunCommand {
    pub id: u32,
    #[serde(rename = "type")]
    pub cmd_type: String,
    pub data: Option<RunData>,
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct AJConfig {
    pub local_ip: String,
    pub remote_ip: String,
}

#[derive(Debug)]
pub struct AJHelper {
    client: Option<TcpStream>,
    local_ip: String,
    remote_ip: String,
    device_name: String,
    run_step: u32,
}

impl AJHelper {
    pub fn new() -> Self {
        Self {
            client: None,
            local_ip: String::new(),
            remote_ip: String::new(),
            device_name: String::new(),
            run_step: 0,
        }
    }

    pub fn connect(&mut self, remote_ip: &str, local_ip: &str) -> Result<String> {
        self.remote_ip = remote_ip.to_string();
        self.local_ip = local_ip.to_string();

        let mut client = TcpStream::connect(format!("{}:9317", remote_ip))?;
        client.set_read_timeout(Some(Duration::from_secs(5)))?;

        let hello_data = [
            0x00, 0x00, 0x00, 0x33, 0x00, 0x00, 0x00, 0x01,
            0x7B, 0x22, 0x69, 0x64, 0x22, 0x3A, 0x31, 0x2C,
            0x22, 0x74, 0x79, 0x70, 0x65, 0x22, 0x3A, 0x22,
            0x68, 0x65, 0x6C, 0x6C, 0x6F, 0x22, 0x2C, 0x22,
            0x64, 0x61, 0x74, 0x61, 0x22, 0x3A, 0x7B, 0x22,
            0x63, 0x6C, 0x69, 0x65, 0x6E, 0x74, 0x5F, 0x76,
            0x65, 0x72, 0x73, 0x69, 0x6F, 0x6E, 0x22, 0x3A,
            0x32, 0x7D, 0x7D
        ];

        client.write_all(&hello_data)?;

        let mut buf = [0u8; 256];
        let len = client.read(&mut buf)?;
        if len > 8 {
            let info = String::from_utf8_lossy(&buf[8..len]);
            if let Ok(obj) = serde_json::from_str::<serde_json::Value>(&info) {
                if let Some(data) = obj.get("data") {
                    if let Some(name) = data.get("device_name").and_then(|v| v.as_str()) {
                        self.device_name = name.to_string();
                    }
                }
            }
        }

        self.client = Some(client);
        Ok(self.device_name.clone())
    }

    pub fn send_script(&mut self, script: &str) -> Result<()> {
        if let Some(ref mut client) = self.client {
            let command = RunCommand {
                id: self.run_step,
                cmd_type: "command".to_string(),
                data: Some(RunData {
                    id: "script".to_string(),
                    name: "script".to_string(),
                    cmd: "run".to_string(),
                    script: script.to_string(),
                }),
            };
            self.run_step += 1;

            let data = serde_json::to_string(&command)?;
            let data_bytes = data.as_bytes();
            let mut packet = vec![0u8; 8 + data_bytes.len()];

            let len_bytes = (data_bytes.len() as u32).to_be_bytes();
            packet[0..4].copy_from_slice(&len_bytes);
            packet[7] = 1;
            packet[8..].copy_from_slice(data_bytes);

            client.write_all(&packet)?;
        }
        Ok(())
    }

    pub fn get_device_name(&self) -> &str {
        &self.device_name
    }

    pub fn close(&mut self) {
        self.client = None;
    }
}

pub fn get_local_ip() -> String {
    "127.0.0.1".to_string()
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn test_run_data_creation() {
        let data = RunData {
            id: "test_id".to_string(),
            name: "test_name".to_string(),
            cmd: "run".to_string(),
            script: "console.log('hello')".to_string(),
        };
        assert_eq!(data.id, "test_id");
        assert_eq!(data.name, "test_name");
        assert_eq!(data.cmd, "run");
        assert_eq!(data.script, "console.log('hello')");
    }

    #[test]
    fn test_run_command_creation() {
        let data = RunData {
            id: "test_id".to_string(),
            name: "test_name".to_string(),
            cmd: "run".to_string(),
            script: "test".to_string(),
        };
        let command = RunCommand {
            id: 1,
            cmd_type: "command".to_string(),
            data: Some(data),
        };
        assert_eq!(command.id, 1);
        assert_eq!(command.cmd_type, "command");
        assert!(command.data.is_some());
    }

    #[test]
    fn test_run_command_without_data() {
        let command = RunCommand {
            id: 0,
            cmd_type: "ping".to_string(),
            data: None,
        };
        assert_eq!(command.id, 0);
        assert_eq!(command.cmd_type, "ping");
        assert!(command.data.is_none());
    }

    #[test]
    fn test_aj_config_creation() {
        let config = AJConfig {
            local_ip: "192.168.1.100".to_string(),
            remote_ip: "192.168.1.200".to_string(),
        };
        assert_eq!(config.local_ip, "192.168.1.100");
        assert_eq!(config.remote_ip, "192.168.1.200");
    }

    #[test]
    fn test_aj_helper_new() {
        let helper = AJHelper::new();
        assert!(helper.get_device_name().is_empty());
    }

    #[test]
    fn test_get_local_ip() {
        let ip = get_local_ip();
        assert_eq!(ip, "127.0.0.1");
    }

    #[test]
    fn test_run_data_serialize() {
        let data = RunData {
            id: "id1".to_string(),
            name: "name1".to_string(),
            cmd: "cmd1".to_string(),
            script: "script1".to_string(),
        };
        let json = serde_json::to_string(&data).unwrap();
        assert!(json.contains("\"id\":\"id1\""));
        assert!(json.contains("\"name\":\"name1\""));
        assert!(json.contains("\"command\":\"cmd1\""));
        assert!(json.contains("\"script\":\"script1\""));
    }

    #[test]
    fn test_run_command_serialize() {
        let command = RunCommand {
            id: 42,
            cmd_type: "test_type".to_string(),
            data: None,
        };
        let json = serde_json::to_string(&command).unwrap();
        assert!(json.contains("\"id\":42"));
        assert!(json.contains("\"type\":\"test_type\""));
    }

    #[test]
    fn test_aj_config_serialize() {
        let config = AJConfig {
            local_ip: "10.0.0.1".to_string(),
            remote_ip: "10.0.0.2".to_string(),
        };
        let json = serde_json::to_string(&config).unwrap();
        assert!(json.contains("\"local_ip\":\"10.0.0.1\""));
        assert!(json.contains("\"remote_ip\":\"10.0.0.2\""));
    }

    #[test]
    fn test_aj_helper_close() {
        let mut helper = AJHelper::new();
        helper.close();
        // After close, client should be None
        // We can't directly check client field since it's private,
        // but we can verify get_device_name still works
        assert_eq!(helper.get_device_name(), "");
    }

    #[test]
    fn test_run_data_debug() {
        let data = RunData {
            id: "debug".to_string(),
            name: "debug_name".to_string(),
            cmd: "debug_cmd".to_string(),
            script: "debug_script".to_string(),
        };
        let debug_str = format!("{:?}", data);
        assert!(debug_str.contains("RunData"));
    }

    #[test]
    fn test_run_command_debug() {
        let command = RunCommand {
            id: 99,
            cmd_type: "debug_type".to_string(),
            data: None,
        };
        let debug_str = format!("{:?}", command);
        assert!(debug_str.contains("RunCommand"));
    }

    #[test]
    fn test_aj_config_debug() {
        let config = AJConfig {
            local_ip: "local".to_string(),
            remote_ip: "remote".to_string(),
        };
        let debug_str = format!("{:?}", config);
        assert!(debug_str.contains("AJConfig"));
    }

    #[test]
    fn test_aj_helper_debug() {
        let helper = AJHelper::new();
        let debug_str = format!("{:?}", helper);
        assert!(debug_str.contains("AJHelper"));
    }

    #[test]
    #[ignore]
    fn test_aj_helper_connect_invalid_ip() {
        // Requires network, may fail with invalid IP
        let mut helper = AJHelper::new();
        let result = helper.connect("invalid_ip", "192.168.1.1");
        // Expected to fail
        let _ = result;
    }

    #[test]
    fn test_aj_helper_get_device_name_empty() {
        let helper = AJHelper::new();
        assert_eq!(helper.get_device_name(), "");
    }

    #[test]
    fn test_aj_helper_send_script_without_connection() {
        // send_script without connection should not panic
        let mut helper = AJHelper::new();
        let result = helper.send_script("test script");
        // Should succeed (no-op) since client is None
        assert!(result.is_ok());
    }
}
