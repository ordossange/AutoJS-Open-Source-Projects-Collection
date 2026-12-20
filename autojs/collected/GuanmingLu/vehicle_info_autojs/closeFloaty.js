// 该脚本一般不需要运行，仅当需要停止脚本时手动运行一次
// 强行停止脚本无法关闭悬浮窗，必须使用该脚本正常退出
for (let eg of engines.all()) {
    eg.emit("closeFloaty");
}
