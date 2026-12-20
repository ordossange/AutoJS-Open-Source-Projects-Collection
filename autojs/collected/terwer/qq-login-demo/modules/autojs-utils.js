module.exports = {
    greetingPrefix: 'Hello',
    test() {

        if (!requestScreenCapture()) {
            toastLog("请求截图权限失败");
            return;
        }
        sleep(500);

        // 打开QQ
        app.launchPackage("com.tencent.mobileqq");
        sleep(500);


        // 注意：路径按项目工作目录解析

        // 方法1
        const matchReferenceTemplate = require("./autojs6-image-match-helper.js")
        const screen = captureScreen()
        var result = matchReferenceTemplate(screen, "./assets/test.png", {
        orientation: "portrait",
        regionRef: [140, 1094, 96, 86],
        matchThreshold: 0.25,
        acceptThreshold: 0.84,
        useTransparentMask: false
        })
        if (result && result.found) {
        click(result.clickX, result.clickY)
        }


        // 方法2
        // const screen = captureScreen()
        // const template = images.read("./assets/test.png")
        // var point = images.findImage(screen, template, {
        // region: [140, 1094, 96, 86],
        // threshold: 0.84
        // })
        // if (point) {
        // click(
        //     Math.round(point.x + template.getWidth() / 2),
        //     Math.round(point.y + template.getHeight() / 2)
        // )
        // }
       

        // 方法3
        //  const screen = captureScreen()
        // const template = images.read("./assets/test.png")
        // var frame = images.matchFeatures(
        // images.detectAndComputeFeatures(screen, { region: [140, 1094, 96, 86] }),
        // images.detectAndComputeFeatures(template)
        // )
        // if (frame) {
        // click(Math.round(frame.centerX), Math.round(frame.centerY))
        // }

        /* e.g. "Hello, AutoJs6 6.4.1" */
        toastLog(`${this.greetingPrefix}, ${context.getString(R.strings.app_name)} ${app.autojs.versionName}`);
    },
};