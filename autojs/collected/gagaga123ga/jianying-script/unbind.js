var unbind = {};
{
    unbind.unbind = function (card, privateCode) {
        let deviceCode = device.getAndroidId();
        let response = http.postJson("http://101.35.55.136/mxnew/TXmx2pro/unbind.php", {
            unbind: card,
            mima: privateCode,
            deviceCode: deviceCode
        }).body.string();
        alert(response);
    };
}
module.exports = unbind;
