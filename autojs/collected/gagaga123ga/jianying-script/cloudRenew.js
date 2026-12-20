var cloudRenew = {};
{
    // 卡密授权已关闭：禁用云端更新，防止远程脚本重新写入授权逻辑
    cloudRenew.cloudRenew = function () {
        return;
    };
}
module.exports = cloudRenew;
