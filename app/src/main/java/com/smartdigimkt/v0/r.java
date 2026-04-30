package com.smartdigimkt.v0;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class r {
    private static final String a = "sdm_";
    public static boolean b = true;
    public static boolean c = true;
    public static boolean d = true;
    public static boolean e = true;
    public static boolean f = true;
    public static boolean g = false;
    public static boolean h = true;
    public static boolean i;

    public static void a(String str, String str2) {
        if (!c || TextUtils.isEmpty(str2)) {
            return;
        }
        a(str);
    }

    public static void b(String str, String str2) {
        if (!f || str2 == null) {
            return;
        }
        a(str);
    }

    public static void c(String str, String str2) {
        if (!d || TextUtils.isEmpty(str2)) {
            return;
        }
        a(str);
    }

    public static void d(String str, String str2) {
        if (!b || TextUtils.isEmpty(str2)) {
            return;
        }
        a(str);
    }

    public static void e(String str, String str2) {
        if (!e || TextUtils.isEmpty(str2)) {
            return;
        }
        a(str);
    }

    static {
        if (com.smartdigimkt.b.b.a) {
            return;
        }
        b = false;
        c = false;
        d = false;
        e = false;
        f = false;
        g = false;
        h = false;
        i = false;
    }

    private r() {
    }

    public static void b(String str, String str2, Throwable th) {
        if (!f || str2 == null || th == null) {
            return;
        }
        a(str);
    }

    public static void a(String str, String str2, Throwable th) {
        if (!c || TextUtils.isEmpty(str2)) {
            return;
        }
        a(str);
    }

    public static void c(String str, String str2, Throwable th) {
        if (!d || TextUtils.isEmpty(str2)) {
            return;
        }
        a(str);
    }

    public static void d(String str, String str2, Throwable th) {
        if (!b || TextUtils.isEmpty(str2)) {
            return;
        }
        a(str);
    }

    public static void e(String str, String str2, Throwable th) {
        if (!e || TextUtils.isEmpty(str2)) {
            return;
        }
        a(str);
    }

    public static void a(String str, Throwable th) {
        if (!e || th == null) {
            return;
        }
        a(str);
    }

    public static void a(Context context, String str) {
        if (g) {
            Toast.makeText(context, str, 1).show();
        }
    }

    private static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return a + str;
    }
}
