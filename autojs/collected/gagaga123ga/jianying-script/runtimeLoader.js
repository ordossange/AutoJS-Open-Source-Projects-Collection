var runtimeLoader = {};
{
    // 卡密授权已关闭：直接使用本地 runtime 脚本，不再向服务器下载
    runtimeLoader.download = function (scriptName, storage) {
        var runtimePath = engines.myEngine().cwd() + "/runtime/" + scriptName + ".js";
        if (!files.exists(runtimePath)) {
            alert("本地运行脚本不存在: runtime/" + scriptName + ".js");
            return false;
        }
        return runtimePath;
    };
}
module.exports = runtimeLoader;
