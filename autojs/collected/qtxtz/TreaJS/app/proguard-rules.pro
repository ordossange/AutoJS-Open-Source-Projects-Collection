# TreaJs ProGuard 规则
-keepattributes *Annotation*
-keepattributes SourceFile,LineNumberTable
-keepattributes Signature
-keepattributes InnerClasses

# TreaJs 核心类
-keep class com.autotreajs.cxx.core.** { *; }
-keep class com.autotreajs.cxx.service.** { *; }
-keep class com.autotreajs.cxx.floaty.** { *; }
-keep class com.autotreajs.cxx.api.** { *; }
-keep class com.autotreajs.cxx.permission.** { *; }
-keep class com.autotreajs.cxx.util.** { *; }
-keep class com.autotreajs.cxx.ui.** { *; }

# JsBridge接口
-keepclassmembers class com.autotreajs.cxx.core.JsBridge {
    @android.webkit.JavascriptInterface <methods>;
}

# AccessibilityService
-keep public class * extends android.accessibilityservice.AccessibilityService

# Gson
-dontwarn sun.misc.**
-keep class com.google.gson.** { *; }
-keep class * implements com.google.gson.TypeAdapterFactory
-keep class * implements com.google.gson.JsonSerializer
-keep class * implements com.google.gson.JsonDeserializer

# OkHttp
-dontwarn okhttp3.**
-dontwarn okio.**

# Node.js (nodejs-mobile native library)
-keep class com.autotreajs.cxx.core.TreaJsNodeEngine { *; }
-keepclassmembers class com.autotreajs.cxx.core.TreaJsNodeEngine {
    native <methods>;
}

# Kotlin
-keep class kotlin.** { *; }
-keep class kotlin.Metadata { *; }
-dontwarn kotlin.**
-keepclassmembers class **$WhenMappings {
    <fields>;
}
-keepclassmembers class kotlin.Metadata {
    public <methods>;
}

# Coroutines
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}
-keepclassmembers class kotlinx.coroutines.** {
    volatile <fields>;
}

# WebView
-keep class * extends android.webkit.WebViewClient
-keepclassmembers class * extends android.webkit.WebViewClient {
    public void *(android.webkit.WebView, java.lang.String, android.graphics.Bitmap);
    public boolean *(android.webkit.WebView, java.lang.String);
}
