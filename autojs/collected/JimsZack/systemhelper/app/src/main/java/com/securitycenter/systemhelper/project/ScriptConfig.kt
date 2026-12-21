package com.securitycenter.systemhelper.project

import com.google.gson.annotations.SerializedName
import com.securitycenter.systemhelper.annotation.SerializedNameCompatible
import com.securitycenter.systemhelper.annotation.SerializedNameCompatible.With

data class ScriptConfig @JvmOverloads constructor(
    @SerializedName("useFeatures")
    @field:SerializedNameCompatible(
        With(value = "useFeature"),
        With(value = "useFeatureList"),
        With(value = "features"),
        With(value = "feature"),
        With(value = "featureList"),
    )
    var features: List<String> = emptyList(),
) {

    fun hasFeature(feature: String) = features.contains(feature)

    companion object {
        const val FEATURE_CONTINUATION = "continuation"
    }

}