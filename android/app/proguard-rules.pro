# LibreCap release rules.
# Gson reads and writes the cached school data, credentials and notes by reflection,
# so the app's own classes (and generic signatures) must survive shrinking and renaming.
-keepattributes Signature, *Annotation*, InnerClasses, EnclosingMethod
-keep class com.filiplopes.librecap.** { *; }

# Gson itself
-keep class com.google.gson.reflect.TypeToken { *; }
-keep class * extends com.google.gson.reflect.TypeToken
-dontwarn sun.misc.**

# OkHttp / Okio / jsoup ship their own consumer rules; silence optional-dependency warnings.
-dontwarn org.conscrypt.**
-dontwarn org.bouncycastle.**
-dontwarn org.openjsse.**
-dontwarn javax.annotation.**

# Optimised builds: drop verbose/debug/info logging entirely.
-assumenosideeffects class android.util.Log {
    public static int v(...);
    public static int d(...);
    public static int i(...);
}
