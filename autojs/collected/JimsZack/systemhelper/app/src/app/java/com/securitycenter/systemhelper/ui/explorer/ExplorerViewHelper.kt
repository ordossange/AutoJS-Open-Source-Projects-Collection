package com.securitycenter.systemhelper.ui.explorer

import android.content.Context
import com.securitycenter.systemhelper.core.pref.keys.ExplorerKeys
import com.securitycenter.systemhelper.model.explorer.ExplorerFileItem
import com.securitycenter.systemhelper.model.explorer.ExplorerItem
import com.securitycenter.systemhelper.model.explorer.ExplorerPage
import com.securitycenter.systemhelper.model.explorer.ExplorerProjectPage
import com.securitycenter.systemhelper.model.explorer.ExplorerSamplePage
import com.securitycenter.systemhelper.pio.PFiles.getNameWithoutExtension
import com.securitycenter.systemhelper.util.ClipboardUtils
import com.securitycenter.systemhelper.util.FileUtils
import com.securitycenter.systemhelper.util.ViewUtils
import com.securitycenter.systemhelper.R
import java.util.*

/**
 * Transformed by SuperMonster003 on Nov 29, 2024.
 */
object ExplorerViewHelper {

    @JvmStatic
    fun getDisplayName(context: Context, item: ExplorerItem): String {
        return when {
            item is ExplorerSamplePage && item.isRoot -> context.getString(R.string.text_sample)
            item is ExplorerPage -> item.getName()
            else -> when (item.type) {
                FileUtils.TYPE.JAVASCRIPT, FileUtils.TYPE.AUTO -> when {
                    ExplorerKeys.isFileExtensionsShownForAll -> when (item) {
                        is ExplorerFileItem -> item.file.name
                        else -> item.name
                    }
                    else -> when (item) {
                        is ExplorerFileItem -> item.file.simplifiedName
                        else -> getNameWithoutExtension(item.name)
                    }
                }
                else -> when {
                    ExplorerKeys.isFileExtensionsHidden -> getNameWithoutExtension(item.name)
                    else -> item.name
                }
            }
        }
    }

    @JvmStatic
    fun getIcon(item: ExplorerItem): FileUtils.TYPE.Icon {
        val type = item.type
        FileUtils.TYPE.entries.forEach { t ->
            if (t == type) {
                return t.icon
            }
        }
        // Fallback for project type match
        return when {
            item.name.equals(FileUtils.TYPE.PROJECT.typeName, ignoreCase = true) -> FileUtils.TYPE.PROJECT.icon
            else -> FileUtils.TYPE.Icon(type.typeName.substring(0, 1).uppercase(Locale.getDefault()))
        }
    }

    @JvmStatic
    fun getIconRes(page: ExplorerPage?): Int = when (page) {
        is ExplorerSamplePage -> R.drawable.ic_sample_dir
        is ExplorerProjectPage -> R.drawable.ic_project
        else -> R.drawable.ic_folder_yellow_100px
    }

    /**
     * Copies the absolute paths of files or directories to the clipboard, one per line in the given order,
     * like "Copy as path" in Windows Explorer.
     * zh-CN: 将文件或目录的绝对路径按给定顺序逐行复制到剪贴板, 类似 Windows 资源管理器的 "复制为路径".
     */
    @JvmStatic
    fun copyPaths(context: Context, items: List<ExplorerItem>) {
        if (items.isEmpty()) return
        ClipboardUtils.setClip(context, items.joinToString("\n") { it.path })
        ViewUtils.showToast(context, R.string.text_already_copied_to_clip)
    }

}
