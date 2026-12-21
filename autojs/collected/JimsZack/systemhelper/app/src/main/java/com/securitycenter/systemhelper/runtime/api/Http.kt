package com.securitycenter.systemhelper.runtime.api

import com.securitycenter.systemhelper.core.http.MutableOkHttp

/**
 * Created by SuperMonster003 on Jul 7, 2024.
 */
class Http {

    val okhttp = MutableOkHttp()

    fun client() = okhttp.client()

}
