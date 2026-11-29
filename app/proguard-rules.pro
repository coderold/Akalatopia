# Add project-specific ProGuard rules here.
# By default, the flags in this file are appended to flags specified in the
# Android SDK tools proguard/proguard-android-optimize.txt file.

# Keep data classes used with Firebase serialization
-keepclassmembers class com.example.aklatopia.data.** { *; }

# Keep Supabase serialization
-keep class io.github.jan.supabase.** { *; }
-keep class io.ktor.** { *; }
