# Tesoro SDK Consumer ProGuard Rules
# These rules are automatically applied to consuming applications

# Keep the public API
-keep class com.tesoroxp.sdk.Tesoro { *; }
-keep class com.tesoroxp.sdk.TesoroMode { *; }
-keep class com.tesoroxp.sdk.TesoroOptions { *; }
-keep class com.tesoroxp.sdk.TesoroOptions$Builder { *; }
