package com.autojs6.plugin.connection

enum class ConnectionMode(val displayName: String, val defaultPort: Int) {
    CLIENT_LAN("Client LAN (PC listens on 6347)", 6347),
    SERVER_LAN("Server LAN (connect to device :7347)", 7347),
    ADB("ADB (localhost:20347)", 20347);
}
