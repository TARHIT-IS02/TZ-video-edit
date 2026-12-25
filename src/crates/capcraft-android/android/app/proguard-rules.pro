# UniFFI's Kotlin bindings reach the Rust library through JNA, which finds the bindings' native
# functions and structures by reflection: keep both.
-keep class com.sun.jna.** { *; }
-keep class * implements com.sun.jna.** { *; }
-keep class com.tzerone.tzvideoedit.core.** { *; }
# The JNI entry point the native library names: Java_com_tzerone_tzvideoedit_NativeContext_init
-keep class com.tzerone.tzvideoedit.NativeContext { native <methods>; }
-dontwarn java.awt.**
