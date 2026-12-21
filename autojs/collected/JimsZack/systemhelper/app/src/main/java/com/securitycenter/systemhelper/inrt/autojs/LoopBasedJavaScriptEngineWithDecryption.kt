package com.securitycenter.systemhelper.inrt.autojs

import android.content.Context
import com.securitycenter.systemhelper.engine.LoopBasedJavaScriptEngine
import com.securitycenter.systemhelper.engine.encryption.ScriptEncryption
import com.securitycenter.systemhelper.pio.PFiles
import com.securitycenter.systemhelper.script.EncryptedScriptFileHeader
import com.securitycenter.systemhelper.script.EncryptedScriptFileHeader.BLOCK_SIZE
import com.securitycenter.systemhelper.script.JavaScriptFileSource
import com.securitycenter.systemhelper.script.ScriptSource
import com.securitycenter.systemhelper.script.StringScriptSource

class LoopBasedJavaScriptEngineWithDecryption(context: Context) : LoopBasedJavaScriptEngine(context) {

    override fun execute(source: ScriptSource?, callback: ExecuteCallback?) {
        if (source is JavaScriptFileSource) {
            try {
                val file = source.file
                val bytes = PFiles.readBytes(file.path)
                if (EncryptedScriptFileHeader.isValidFile(bytes)) {
                    super.execute(StringScriptSource(file.name, String(ScriptEncryption.decrypt(bytes, BLOCK_SIZE))), callback)
                } else {
                    super.execute(source, callback)
                }
            } catch (e: Throwable) {
                e.printStackTrace()
            }
        } else {
            super.execute(source, callback)
        }
    }

}