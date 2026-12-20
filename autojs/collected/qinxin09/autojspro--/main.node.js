"ui";
require("rhino").install();
const Color = android.graphics.Color;
const Build = android.os.Build;

const ui = require('ui');
const path = require('path');
const server = require("./server.notebook.node.js")
server.init(path.join(__dirname, "dist"), true)
const config = require("./config.js")
const serverPort = config.serverPort
server.start(serverPort);
const engines = require('engines')
async function main() {
    const UtilDexPath = path.join(__dirname, "classes_merge_1.dex");
    await $java.loadDex(UtilDexPath);
    const webviewUtil = require("./webview-util.js");
    await webviewUtil.loadModule(config.useX5Core);
    class WebActivity extends ui.Activity {
        get initialStatusBar() {
            return {
                color: '#000000',
                light: false
            };
        }

        get layoutXml() {
            return `
            <vertical>
                <FrameLayout
                android:id="@+id/fullscreen_container"
                android:layout_width="match_parent">
                {/* <linear><text>text</text></linear> */}
                </FrameLayout>
                <vertical id="container" w="*" h="*">
                    
                </vertical>
            </vertical>
        `
        }

        onContentViewSet(contentView) {
            const init = async () => {
                const fullscreenContainer = contentView.findView("fullscreen_container");
                this.webview = await webviewUtil.init(this, contentView.findView("container"), fullscreenContainer,{
                     url:`http://localhost:${serverPort}`
                   // url:`http://192.168.3.46:${5173}`
                }).catch(console.error);
            }
            init()
        }
        onResume() {
            super.onResume()
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                this.getWindow().setNavigationBarColor(Color.BLACK);
            }
        }

        // 监听Activity的返回事件
        onBackPressed() {
            if (this.webview.canGoBack()) {
                this.webview.goBack();
                return;
            } else {
                confirmDialog(
                    "确认退出吗？", {
                        negative: '取消',
                        postive: '确认'
                    },
                    this,
                    "点击确认退出",
                    () => {
                        super.onBackPressed();
                        server.stop();
                        this.finish();
                        engines.stopAll()
                        process.exit(0)
                        engines.myEngine().forceStop()

                        throw new Error("结束运行")
                    },
                    () => {}
                )

            }

        }
        onDestroy() {
            if (this.webview != null) {
                this.webview.destroy();
                this.webview = null;
            }
            super.onDestroy();
        }
    }
    ui.setMainActivity(WebActivity);

    function confirmDialog(title, btn, activity, msg, confirm, cancel) {
        const MaterialAlertDialogBuilder = com.google.android.material.dialog.MaterialAlertDialogBuilder
        const dialog = new MaterialAlertDialogBuilder(activity).setTitle(title).setMessage(msg).setNegativeButton(btn.negative, cancel).setPositiveButton(btn.postive, confirm)
        const colors = require('color')

        function getBackgroundDrawable(color) {
            const GradientDrawable = android.graphics.drawable.GradientDrawable
            let gradientDrawable = new GradientDrawable()
            gradientDrawable.setShape(GradientDrawable.RECTANGLE)
            gradientDrawable.setColor(colors.toColorInt(color))
            gradientDrawable.setCornerRadius(60)
            //gradientDrawable.setSize(50, 50);
            return gradientDrawable
        }
        dialog.setBackground(getBackgroundDrawable(0xFFFFFFFF))
        dialog.show()
    }
}
main().catch(console.error)