package com.smartdigimkt.v0;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.smartdigimkt.expressad.atsignalcommon.webEnvCheck.WebEnvCheckEntry;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class d {
    private static String a = null;
    private static String b = "";
    private static String c = "";
    private static boolean d;
    private static boolean e;
    private static boolean f;

    public static String a() {
        if (d) {
            return b;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            int i = com.smartdigimkt.n8.c.g() == 2 ? 0 : 1;
            String strF = com.smartdigimkt.n8.c.f();
            jSONObject.put("status", i);
            jSONObject.put("amazonId", strF);
            String string = jSONObject.toString();
            if (!TextUtils.isEmpty(string)) {
                c = string;
                b = com.smartdigimkt.r4.a.c(string);
            }
        } catch (Throwable unused) {
        }
        d = true;
        return b;
    }

    public static void b(Context context) {
    }

    public static void c(Context context) {
        if (context == null) {
            return;
        }
        try {
            WebEnvCheckEntry.class.getMethod("check", Context.class).invoke(WebEnvCheckEntry.class.newInstance(), context);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static String b() {
        if (TextUtils.isEmpty(c) && !d) {
            a();
        }
        return c;
    }

    public static boolean a(Context context) {
        try {
        } catch (Exception unused) {
            e = false;
        }
        if (f) {
            return e;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            e = context.getPackageManager().checkPermission(com.smartdigimkt.r4.a.b("DkP3hrKuHoPMH+zwL+fALkK/WQc5x5zH+TcincKNNVfWNVJcVM=="), context.getPackageName()) == 0;
        } else {
            e = true;
        }
        f = true;
        return e;
    }
}
