# Proguard / R8 security & obfuscation rules for Baby Tution
-keepattributes *Annotation*
-keepattributes Signature
-dontwarn androidx.**
-dontwarn kotlin.**
-dontwarn kotlinx.**

# Keep MainActivity entry point
-keep public class com.smartkids.funlearn.MainActivity { *; }
-keepclassmembers class * extends androidx.activity.ComponentActivity {
    public void onCreate(android.os.Bundle);
}
