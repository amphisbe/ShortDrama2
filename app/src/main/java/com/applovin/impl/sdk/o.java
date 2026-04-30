package com.applovin.impl.sdk;

import android.text.TextUtils;
import com.applovin.impl.s2;
import com.applovin.impl.v4;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class o {
    private static boolean b;
    private final k a;

    public static void c(String str, String str2, Throwable th) {
        if (b) {
            a();
        }
    }

    public static void h(String str, String str2) {
        c(str, str2, null);
    }

    public void a(String str, String str2) {
    }

    public void b(String str, String str2) {
        a(str, str2, null);
    }

    public void d(String str, String str2) {
    }

    public void k(String str, String str2) {
        d(str, str2, null);
    }

    public static void b(String str, String str2, Throwable th) {
        k kVar = k.D0;
        if (kVar == null) {
            return;
        }
        kVar.O();
        if (a()) {
            k.D0.O().a(str, str2, th);
        }
    }

    public static void c(String str, String str2) {
        b(str, str2, null);
    }

    public static void g(String str, String str2) {
        if (b) {
            a();
        }
    }

    public static void i(String str, String str2) {
        if (b) {
            a();
        }
    }

    public static void j(String str, String str2) {
        if (b) {
            a();
        }
    }

    public static void l(String str, String str2) {
        k kVar = k.D0;
        if (kVar == null) {
            return;
        }
        kVar.O();
        if (a()) {
            k.D0.O().k(str, str2);
        }
    }

    public void a(String str, String str2, Throwable th) {
    }

    public void d(String str, String str2, Throwable th) {
    }

    public void f(String str, String str2) {
        int iIntValue;
        if (a(this.a) && !TextUtils.isEmpty(str2) && (iIntValue = ((Integer) this.a.a(v4.r)).intValue()) > 0) {
            int length = str2.length();
            int i = ((length + iIntValue) - 1) / iIntValue;
            for (int i2 = 0; i2 < i; i2++) {
                int i3 = i2 * iIntValue;
                a(str, str2.substring(i3, Math.min(length, i3 + iIntValue)));
            }
        }
    }

    public o(k kVar) {
        this.a = kVar;
        a("SDK Session Begin");
    }

    public static void a(boolean z) {
        b = z;
    }

    public static void e(String str, String str2) {
        g(str, str2);
    }

    private void a(String str) {
        s2 s2Var = new s2();
        s2Var.a().a(str).a();
        g("AppLovinSdk", s2Var.toString());
    }

    public void a(String str, Throwable th) {
        for (Throwable th2 : th.getSuppressed()) {
            b(str, th2.toString());
        }
    }

    public static boolean a() {
        return a(k.D0);
    }

    public static boolean a(k kVar) {
        return kVar != null && kVar.p0().c();
    }
}
