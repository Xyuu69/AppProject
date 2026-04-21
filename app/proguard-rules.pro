# Proguard rules for Hadez Academy
-keep class com.hadezacademy.models.** { *; }
-keep class com.hadezacademy.utils.** { *; }
-keep class com.google.gson.** { *; }

# Preserve line numbers for debugging
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# Keep all public and protected classes
-keep public class * {
    public protected *;
}

# Keep Fragment classes
-keep class androidx.fragment.app.Fragment { *; }
