package com.autojs6.plugin.protocol

enum class Command(val value: String) {
    RUN("run"),
    STOP("stop"),
    STOP_ALL("stopAll"),
    RERUN("rerun"),
    SAVE("save"),
    SAVE_TO_DEVICE("saveToDevice"),
    RUN_PROJECT("runProject"),
    SAVE_PROJECT("saveProject");
}
