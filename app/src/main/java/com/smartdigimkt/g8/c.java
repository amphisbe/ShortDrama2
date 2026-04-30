package com.smartdigimkt.g8;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.g8.d;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class c {
    public static final int b = 1;
    public static final int c = 1;
    private static volatile c d;
    private final Map<String, a> a = new ConcurrentHashMap();

    public static c a() {
        if (d == null) {
            synchronized (c.class) {
                try {
                    if (d == null) {
                        d = new c();
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public a b(Context context, String str, int i, int i2) {
        if (context == null || TextUtils.isEmpty(str)) {
            return new com.smartdigimkt.j8.a();
        }
        if (context instanceof Activity) {
            context = context.getApplicationContext();
        }
        a aVar = this.a.get(str);
        if (aVar != null) {
            return aVar;
        }
        a aVarA = a(context, str, i, i2);
        this.a.put(str, aVarA);
        return aVarA;
    }

    private c() {
    }

    public a a(Context context, String str) {
        return a(context, str, 1);
    }

    public a a(Context context, String str, int i) {
        return b(context, str, i, 1);
    }

    public boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.endsWith("PL_SY_COLD_START") || str.endsWith("PL_SY");
    }

    private a a(Context context, String str, int i, int i2) {
        return com.smartdigimkt.j8.c.b(new d.b().a(context).a(str).b(i).a(i2).a());
    }

    public boolean a(String str) {
        return !b(str);
    }
}
