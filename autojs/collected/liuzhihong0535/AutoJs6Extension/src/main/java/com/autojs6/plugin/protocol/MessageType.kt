package com.autojs6.plugin.protocol

enum class MessageType(val value: String) {
    HELLO("hello"),
    COMMAND("command"),
    LOG("log"),
    BYTES_COMMAND("bytes_command");

    companion object {
        fun fromValue(value: String): MessageType =
            entries.find { it.value == value } ?: COMMAND
    }
}
