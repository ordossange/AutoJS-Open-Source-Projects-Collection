package io.github.supermonster003.autojs6.plugin.three.tally.sheet

import android.app.Application
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.HeapBudget
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.CsvDefaults
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.TaskNotifications
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.PoiRuntime

/**
 * The application. Apache POI is configured before any service or screen touches a workbook (roadmap P0.1): the log4j
 * provider that forwards warnings to logcat, the relocated StAX factories and the temporary file directory in the
 * plugin cache. Roadmap P2.1 adds the task runner and the progress notification channel; Q60 bounds full loads by the
 * free Java heap. Roadmap P4.1 creates the channel of the toolbox tasks and makes a csv whose encoding detection gives
 * no answer fall back to the encoding of the settings (appendix D Q42 (b)).
 * zh-CN: 应用类. 在任何服务或界面接触工作簿之前配置 Apache POI (路线图 P0.1): 把警告转发到 logcat 的 log4j provider, 重定位后的
 * StAX 工厂, 以及插件缓存中的临时文件目录. 路线图 P2.1 加入任务执行器与进度通知渠道; Q60 让整载受空闲 Java 堆约束. 路线图 P4.1 创建工具箱任务的通知渠道, 并让编码探测没有结论的 csv
 * 回落为设置中的编码 (附录 D Q42 (b)).
 */
class ThreeTallySheetApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        PoiRuntime.install(this)
        HeapBudget.enabled = true
        CsvDefaults.install(this)
        TaskNotifications.createChannel(this)
    }

}
