var jiasuo = {};
{
    jiasuo.jiasuo = function (card, privateCode) {
        if (privateCode.trim().length < 6) {
            alert("请输入至少6位数密码");
            return;
        }
        let deviceCode = device.getAndroidId();
        let response = http.postJson("http://101.35.55.136/mxnew/TXmx2pro/jiasuo.php", {
            kami: card + ".txt",
            mima: privateCode,
            deviceCode: deviceCode
        }).body.string();
        alert(response);
    };
}
module.exports = jiasuo;
