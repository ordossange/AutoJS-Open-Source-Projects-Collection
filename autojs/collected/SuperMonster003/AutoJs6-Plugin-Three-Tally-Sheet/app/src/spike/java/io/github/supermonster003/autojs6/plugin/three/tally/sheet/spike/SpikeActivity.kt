package io.github.supermonster003.autojs6.plugin.three.tally.sheet.spike

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

/**
 * Screen of the POI spike (roadmap P0.1): runs [PoiSpike] on a worker thread, logs one `TALLY_SPIKE|...` line per item
 * and shows the summary when done. The string extra `only` (comma-separated item names) limits the run to those items.
 * zh-CN: POI spike 的界面 (路线图 P0.1): 在工作线程运行 [PoiSpike], 每项输出一行 `TALLY_SPIKE|...` 日志, 结束后显示汇总. 字符串
 * extra `only` (逗号分隔的条目名) 把运行限定为这些条目.
 */
class SpikeActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val view = TextView(this).apply {
            text = "3-Tally Sheet POI spike running..."
            setPadding(48, 96, 48, 48)
        }
        setContentView(view)
        if (savedInstanceState == null) {
            val only = intent.getStringExtra("only")?.split(',')?.map { it.trim() }?.filter { it.isNotEmpty() }?.toSet()
            Thread({
                val summary = PoiSpike(applicationContext, only).runAll()
                runOnUiThread { view.text = summary }
            }, "tally-spike").start()
        }
    }

}
