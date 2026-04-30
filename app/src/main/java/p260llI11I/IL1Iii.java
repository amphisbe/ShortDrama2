package p260llI11I;

import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class IL1Iii {
    public static String IL1Iii(String str, String str2) {
        String str3 = str + str2;
        return str3.length() > 23 ? str3.substring(0, 23) : str3;
    }

    public static String Ilil(String str) {
        if (Build.VERSION.SDK_INT < 26) {
            return IL1Iii("TRuntime.", str);
        }
        return "TRuntime." + str;
    }

    public static void I1I(String str, String str2, Object... objArr) {
        if (Log.isLoggable(Ilil(str), 3)) {
            String.format(str2, objArr);
        }
    }

    public static void ILil(String str, String str2, Object obj) {
        if (Log.isLoggable(Ilil(str), 3)) {
            String.format(str2, obj);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m16945IL(String str, String str2, Throwable th) {
        Log.isLoggable(Ilil(str), 6);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m16946iILLL1(String str, String str2, Object obj) {
        if (Log.isLoggable(Ilil(str), 5)) {
            String.format(str2, obj);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m16947lLi1LL(String str, String str2, Object obj) {
        if (Log.isLoggable(Ilil(str), 4)) {
            String.format(str2, obj);
        }
    }
}
