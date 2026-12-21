package com.securitycenter.systemhelper.ui.edit.editor.service

import android.content.Context
import io.reactivex.Observable
import io.reactivex.schedulers.Schedulers
import com.securitycenter.systemhelper.core.plugin.jvm.JvmSourceR1Policy
import com.securitycenter.systemhelper.pio.PFiles.write
import com.securitycenter.systemhelper.script.JvmSourceKind
import com.securitycenter.systemhelper.storage.file.TmpScriptFiles
import java.io.File

class RunScriptTextProvider(
    private val context: Context,
    private val editorTextProvider: EditorTextProvider,
    private val onTmpFileCreated: (File) -> Unit,
    private val extensionWithDotProvider: () -> String = { ".js" },
) {

    fun saveToTmpFile(): Observable<File> = saveTextToTmpFile().map { it.first }

    /**
     * Like [saveToTmpFile], with the text written (the debug run keeps its lines, 3-Probe Debugger ROADMAP P8.5, E4).
     * zh-CN: 与 [saveToTmpFile] 相同, 另给出写入的文本 (调试运行据此对应行号, 3-Probe Debugger ROADMAP P8.5, E4).
     */
    fun saveTextToTmpFile(): Observable<Pair<File, String>> {
        return editorTextProvider.getTextForSaving()
            .flatMap { latestText ->
                Observable.fromCallable {
                    val extensionWithDot = extensionWithDotProvider()
                    val jvmSourceKind = JvmSourceKind.fromFileName("source$extensionWithDot")
                    val tmpFile = if (jvmSourceKind != null) {
                        TmpScriptFiles.createWithExactName(
                            context,
                            JvmSourceR1Policy.normalizedSourceFileName(jvmSourceKind),
                        )
                    } else {
                        TmpScriptFiles.create(context, extensionWithDot)
                    }
                    write(tmpFile, latestText)
                    onTmpFileCreated(tmpFile)
                    tmpFile to latestText
                }.subscribeOn(Schedulers.io())
            }
    }
}
