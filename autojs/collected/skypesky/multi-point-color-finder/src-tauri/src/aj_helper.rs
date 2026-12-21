use serde::{Deserialize, Serialize};
use std::io::{Read, Write};
use std::net::TcpStream;
use std::sync::{Arc, Mutex};
use std::thread;
use std::time::Duration;

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct AJDeviceInfo {
    pub device_name: String,
    pub client_version: i32,
}

#[derive(Debug)]
pub struct AJConnection {
    pub connected: Arc<Mutex<bool>>,
    pub device_info: Arc<Mutex<Option<AJDeviceInfo>>>,
    pub local_ip: Arc<Mutex<String>>,
    pub remote_ip: Arc<Mutex<String>>,
}

impl AJConnection {
    pub fn new() -> Self {
        Self {
            connected: Arc::new(Mutex::new(false)),
            device_info: Arc::new(Mutex::new(None)),
            local_ip: Arc::new(Mutex::new(String::new())),
            remote_ip: Arc::new(Mutex::new(String::new())),
        }
    }

    pub fn connect(&self, local_ip: String, remote_ip: String) -> Result<String, String> {
        *self.local_ip.lock().unwrap() = local_ip.clone();
        *self.remote_ip.lock().unwrap() = remote_ip.clone();

        let remote = remote_ip.clone();
        let connected = self.connected.clone();
        let device_info = self.device_info.clone();

        thread::spawn(move || {
            let remote_addr = match remote.parse() {
                Ok(addr) => addr,
                Err(e) => {
                    println!("Invalid IP: {}", e);
                    return;
                }
            };
            
            match TcpStream::connect_timeout(&remote_addr, Duration::from_secs(5)) {
                Ok(mut stream) => {
                    stream
                        .set_read_timeout(Some(Duration::from_secs(5)))
                        .ok();

                    let mut buf = [0u8; 256];
                    match stream.read(&mut buf) {
                        Ok(len) => {
                            if len > 8 {
                                let info = String::from_utf8_lossy(&buf[8..len]).to_string();
                                if let Ok(obj) = serde_json::from_str::<serde_json::Value>(&info) {
                                    if let Some(data) = obj.get("data") {
                                        let device_name = data
                                            .get("device_name")
                                            .and_then(|v| v.as_str())
                                            .unwrap_or("Unknown")
                                            .to_string();
                                        let client_version = data
                                            .get("client_version")
                                            .and_then(|v| v.as_i64())
                                            .unwrap_or(0) as i32;

                                        *device_info.lock().unwrap() = Some(AJDeviceInfo {
                                            device_name,
                                            client_version,
                                        });
                                    }
                                }
                            }
                        }
                        Err(e) => {
                            println!("Read error: {}", e);
                        }
                    }

                    let hello = [
                        0x00, 0x00, 0x00, 0x33, 0x00, 0x00, 0x00, 0x01, 0x7B, 0x22, 0x69, 0x64,
                        0x22, 0x3A, 0x31, 0x2C, 0x22, 0x74, 0x79, 0x70, 0x65, 0x22, 0x3A,
                        0x22, 0x68, 0x65, 0x6C, 0x6C, 0x6F, 0x22, 0x2C, 0x22, 0x64, 0x61,
                        0x74, 0x61, 0x22, 0x3A, 0x7B, 0x22, 0x63, 0x6C, 0x69, 0x65, 0x6E,
                        0x74, 0x5F, 0x76, 0x65, 0x72, 0x73, 0x69, 0x6F, 0x6E, 0x22, 0x3A,
                        0x32, 0x7D, 0x7D,
                    ];
                    stream.write_all(&hello).ok();

                    *connected.lock().unwrap() = true;
                    println!("Connected to AJ device");
                }
                Err(e) => {
                    println!("Connection failed: {}", e);
                }
            }
        });

        Ok("正在连接...".to_string())
    }

    pub fn is_connected(&self) -> bool {
        *self.connected.lock().unwrap()
    }

    pub fn get_device_name(&self) -> String {
        self.device_info
            .lock()
            .unwrap()
            .as_ref()
            .map(|d| d.device_name.clone())
            .unwrap_or_else(|| "未连接".to_string())
    }

    pub fn disconnect(&self) {
        *self.connected.lock().unwrap() = false;
        *self.device_info.lock().unwrap() = None;
    }
}

impl Default for AJConnection {
    fn default() -> Self {
        Self::new()
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn test_aj_device_info_creation() {
        let info = AJDeviceInfo {
            device_name: "Test Device".to_string(),
            client_version: 2,
        };
        assert_eq!(info.device_name, "Test Device");
        assert_eq!(info.client_version, 2);
    }

    #[test]
    fn test_aj_device_info_zero_version() {
        let info = AJDeviceInfo {
            device_name: "No Version".to_string(),
            client_version: 0,
        };
        assert_eq!(info.client_version, 0);
    }

    #[test]
    fn test_aj_connection_new() {
        let conn = AJConnection::new();
        assert!(!conn.is_connected());
        assert_eq!(conn.get_device_name(), "未连接");
    }

    #[test]
    fn test_aj_connection_default() {
        let conn = AJConnection::default();
        assert!(!conn.is_connected());
    }

    #[test]
    fn test_aj_connection_disconnect() {
        let conn = AJConnection::new();
        conn.disconnect();
        assert!(!conn.is_connected());
    }

    #[test]
    fn test_aj_connection_get_device_name_when_disconnected() {
        let conn = AJConnection::new();
        assert_eq!(conn.get_device_name(), "未连接");
    }

    #[test]
    fn test_aj_device_info_debug() {
        let info = AJDeviceInfo {
            device_name: "debug_device".to_string(),
            client_version: 1,
        };
        let debug_str = format!("{:?}", info);
        assert!(debug_str.contains("AJDeviceInfo"));
        assert!(debug_str.contains("debug_device"));
    }

    #[test]
    fn test_aj_connection_debug() {
        let conn = AJConnection::new();
        let debug_str = format!("{:?}", conn);
        assert!(debug_str.contains("AJConnection"));
    }

    #[test]
    fn test_aj_device_info_serialize() {
        let info = AJDeviceInfo {
            device_name: "JSON Device".to_string(),
            client_version: 3,
        };
        let json = serde_json::to_string(&info).unwrap();
        assert!(json.contains("\"device_name\":\"JSON Device\""));
        assert!(json.contains("\"client_version\":3"));
    }

    #[test]
    fn test_aj_device_info_deserialize() {
        let json = r#"{"device_name": "Test", "client_version": 5}"#;
        let info: AJDeviceInfo = serde_json::from_str(json).unwrap();
        assert_eq!(info.device_name, "Test");
        assert_eq!(info.client_version, 5);
    }

    #[test]
    fn test_aj_connection_arc_mutex_connected() {
        let conn = AJConnection::new();
        // Check that connected is wrapped in Arc<Mutex<bool>>
        let connected = conn.connected.lock().unwrap();
        assert!(!*connected);
    }

    #[test]
    fn test_aj_connection_arc_mutex_device_info() {
        let conn = AJConnection::new();
        let device_info = conn.device_info.lock().unwrap();
        assert!(device_info.is_none());
    }

    #[test]
    fn test_aj_connection_arc_mutex_local_ip() {
        let conn = AJConnection::new();
        let local_ip = conn.local_ip.lock().unwrap();
        assert_eq!(*local_ip, "");
    }

    #[test]
    fn test_aj_connection_arc_mutex_remote_ip() {
        let conn = AJConnection::new();
        let remote_ip = conn.remote_ip.lock().unwrap();
        assert_eq!(*remote_ip, "");
    }
}
