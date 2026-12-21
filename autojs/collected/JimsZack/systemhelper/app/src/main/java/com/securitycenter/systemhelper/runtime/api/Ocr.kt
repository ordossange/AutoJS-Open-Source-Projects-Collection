package com.securitycenter.systemhelper.runtime.api

import com.securitycenter.systemhelper.runtime.api.modules.ocr.Ocr

class Ocr {

    @JvmField
    @Volatile
    var mode = Ocr.Companion.OcrMode.AUTO

}
