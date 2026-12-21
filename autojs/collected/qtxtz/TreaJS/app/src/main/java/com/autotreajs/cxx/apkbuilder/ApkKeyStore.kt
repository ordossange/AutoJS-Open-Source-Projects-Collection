package com.autotreajs.cxx.apkbuilder

import java.io.Serializable

data class ApkKeyStore(
    var path: String? = null,
    var name: String? = null,
    var keyStorePassword: String? = null,
    var alias: String? = null,
    var password: String? = null,
    var isVerified: Boolean = false,
) : Serializable
