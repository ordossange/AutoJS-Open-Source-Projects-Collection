var activation = {};
{
    activation.activation = function (card, privateCode, deviceStorage) {
        if (deviceStorage === undefined && privateCode && typeof privateCode.put === "function") {
            deviceStorage = privateCode;
            privateCode = "";
        }
        privateCode = privateCode == null ? "" : String(privateCode);
        let deviceCode = device.getAndroidId();
        let response = http.postJson("http://101.35.55.136/mxnew/TXmx2pro/activation.php", {
            activation: card + ".txt",
            mima: privateCode,
            deviceCode: deviceCode
        }).body.string();
        if (response == "激活成功" && deviceStorage) {
            deviceStorage.put("shebeima", deviceCode);
        }
        alert(response);
    };
}
module.exports = activation;
