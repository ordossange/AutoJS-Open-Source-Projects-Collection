package io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui

import android.app.Activity
import android.app.UiAutomation
import android.graphics.Bitmap
import android.os.Build
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.isRoot
import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.text.TextLayoutResult
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.appearance.AppearancePreferences
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.appearance.HostAppearance
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.appearance.ProbePalette
import org.junit.Assert.assertTrue
import org.junit.rules.ExternalResource
import org.junit.rules.TestRule
import java.io.File

/**
 * Shared checks of the plugin's screens (roadmap P4.1 - P4.3): no text is cut in either theme or orientation; with
 * `-e orientation landscape` the screen classes run with the display frozen at 90 degrees ([orientation], a class rule;
 * tests that start the real activities call [settleOrientation]) and [assertNoTextCut] fails on a portrait layout; with
 * `-e evidence true` (API 26+) a capture of the visible window goes to the
 * app's external files (`evidence/`), named `<screen>-<light|dark>-<portrait|landscape>.png` after the captured size;
 * `tools/e2e/run_p4_ui_tests.py` pulls them into `docs/images/evidence/`.
 * zh-CN: 插件界面的共用检查 (路线图 P4.1 - P4.3): 两种主题与两种方向下都没有被截断的文字; 带 `-e orientation landscape` 时界面测试类在
 * 显示固定为 90 度的状态下运行 ([orientation] 为类规则; 启动真实 Activity 的测试调用 [settleOrientation]), [assertNoTextCut] 遇到竖屏布局即失败;
 * 带 `-e evidence true` (API 26+) 时把可见窗口截图写入
 * 应用外部文件目录 (`evidence/`), 按截图尺寸命名 `<界面>-<light|dark>-<portrait|landscape>.png`; `tools/e2e/run_p4_ui_tests.py` 把它们取回到
 * `docs/images/evidence/`.
 */
internal object ScreenChecks {

    val evidence: Boolean
        get() = InstrumentationRegistry.getArguments().getString("evidence") == "true" && Build.VERSION.SDK_INT >= Build.VERSION_CODES.O

    private val landscape: Boolean
        get() = InstrumentationRegistry.getArguments().getString("orientation") == "landscape"

    /** Freezes the display at 90 degrees for the class with `-e orientation landscape`. zh-CN: 带 `-e orientation landscape` 时在整个类期间把显示固定为 90 度. */
    fun orientation(): TestRule = object : ExternalResource() {
        override fun before() {
            if (!landscape) return
            InstrumentationRegistry.getInstrumentation().uiAutomation.setRotation(UiAutomation.ROTATION_FREEZE_90)
            InstrumentationRegistry.getInstrumentation().waitForIdleSync()
        }

        override fun after() {
            if (landscape) InstrumentationRegistry.getInstrumentation().uiAutomation.setRotation(UiAutomation.ROTATION_UNFREEZE)
        }
    }

    /**
     * Turns the display back to 90 degrees after an activity started and waits until the window of [activity] (looked up
     * again on each poll, a rotation may recreate it) is wider than tall, asking again every second; call it before
     * setting content. The launcher (portrait only) comes to the front between two activity launches and can leave the
     * display at 0 degrees for the next activity although the rotation stays frozen at 90, and a late rotation would
     * recreate the activity mid-test. The window size is checked because `HomeActivity` handles rotation itself and its
     * wrapped resources keep the configuration of its creation.
     * zh-CN: Activity 启动后把显示转回 90 度, 并等到 [activity] (每次轮询重新获取, 旋转可能重建它) 的窗口宽大于高, 每秒重新要求一次; 在设置内容
     * 之前调用. 两次 Activity 启动之间会切到 (只支持竖屏的) 启动器, 即使旋转仍固定在 90 度, 下一个 Activity 也可能停在 0 度, 迟到的旋转会在测试
     * 中途重建 Activity. 检查窗口尺寸, 因为 `HomeActivity` 自己处理旋转, 其包装后的资源保留创建时的配置.
     */
    fun settleOrientation(compose: ComposeTestRule, activity: () -> Activity) {
        if (!landscape) return
        val instrumentation = InstrumentationRegistry.getInstrumentation()
        val wide = {
            val current = activity()
            var result = false
            instrumentation.runOnMainSync { current.window.decorView.let { result = it.width > it.height } }
            result
        }
        repeat(ROTATION_ATTEMPTS) {
            instrumentation.uiAutomation.setRotation(UiAutomation.ROTATION_FREEZE_90)
            if (runCatching { compose.waitUntil(ROTATION_ATTEMPT_MILLIS) { wide() } }.isSuccess) {
                instrumentation.waitForIdleSync()
                return
            }
        }
        throw AssertionError("the display did not turn to landscape")
    }

    fun palette(dark: Boolean): ProbePalette = ProbePalette.resolve(
        HostAppearance("en", dark, AppearancePreferences.DEFAULT_COLOR, AppearancePreferences.DEFAULT_COLOR),
    )

    /**
     * Every text of the composition keeps all its lines, none is ellipsized, a text that cannot wrap fits its box, and
     * every text node lies within the window horizontally (vertical overflow is left to scrolling).
     * zh-CN: 组合中的每段文字都保留全部行, 没有被省略, 不能换行的文字不超出其区域, 每个文字节点在水平方向上都在窗口之内 (纵向由滚动处理).
     */
    fun assertNoTextCut(compose: ComposeTestRule, screen: String) {
        compose.waitForIdle()
        val nodes = compose.onAllNodes(SemanticsMatcher.keyIsDefined(SemanticsActions.GetTextLayoutResult), useUnmergedTree = true).fetchSemanticsNodes()
        assertTrue("$screen has text", nodes.isNotEmpty())
        val size = compose.onAllNodes(isRoot()).onFirst().fetchSemanticsNode().size
        // A landscape run checks the landscape layout or fails. zh-CN: 横屏运行只检查横屏布局, 否则失败.
        if (landscape) assertTrue("$screen is in landscape (${size.width} x ${size.height})", size.width > size.height)
        val root = size.width
        val cut = compose.runOnIdle {
            nodes.flatMap { node ->
                val results = mutableListOf<TextLayoutResult>()
                node.config[SemanticsActions.GetTextLayoutResult].action?.invoke(results)
                val outside = node.boundsInRoot.left < -1f || node.boundsInRoot.right > root + 1f
                // `didOverflowWidth` of this semantics path compares the text's own size with the paragraph laid out at the
                // full width, so a text wider than its box is found through its intrinsic width when it cannot wrap.
                // zh-CN: 此语义路径的 `didOverflowWidth` 拿文字自身尺寸与按最大宽度排版的段落比较, 因此改用不能换行时的固有宽度判断是否宽于其区域.
                results.filter { result ->
                    val tooWide = !result.layoutInput.softWrap &&
                        result.multiParagraph.intrinsics.maxIntrinsicWidth > result.layoutInput.constraints.maxWidth + 1f
                    outside || tooWide || result.multiParagraph.didExceedMaxLines || (0 until result.lineCount).any { result.isLineEllipsized(it) }
                }.map { it.layoutInput.text.text.take(40) }
            }
        }
        assertTrue("$screen cuts $cut", cut.isEmpty())
    }

    fun capture(compose: ComposeTestRule, screen: String, dark: Boolean) {
        if (!evidence) return
        compose.waitForIdle()
        val bitmap = compose.onAllNodes(isRoot()).onFirst().captureToImage().asAndroidBitmap()
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val orientation = if (bitmap.width > bitmap.height) "landscape" else "portrait"
        val directory = File(context.getExternalFilesDir(null), "evidence").apply { mkdirs() }
        File(directory, "$screen-${if (dark) "dark" else "light"}-$orientation.png").outputStream().use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
    }

    private const val ROTATION_ATTEMPTS = 10

    private const val ROTATION_ATTEMPT_MILLIS = 1_000L

}
