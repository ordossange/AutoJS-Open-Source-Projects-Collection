# Add project specific ProGuard rules here.
# Keep plugin classes
-keep class org.autojs.plugin.ppocrv5.** { *; }

# Keep JNI methods
-keepclasseswithmembernames class * {
    native <methods>;
}
