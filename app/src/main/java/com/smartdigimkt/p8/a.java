package com.smartdigimkt.p8;

import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class a {
    private static volatile a d;
    private long b;
    private final String a = a.class.getSimpleName();
    private HashMap<String, Long> c = new HashMap<>();

    public static a a() {
        if (d == null) {
            synchronized (a.class) {
                try {
                    if (d == null) {
                        d = new a();
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public void b() {
        this.b = System.currentTimeMillis();
        this.c.clear();
    }

    public void c(String str) {
        this.c.put(str, Long.valueOf(System.currentTimeMillis()));
        a(str);
    }

    private a() {
    }

    public void b(String str) {
        a(str, "");
    }

    public void a(String str, String str2) {
        Long l = this.c.get(str);
        if (l == null) {
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            a(str, System.currentTimeMillis() - l.longValue());
            return;
        }
        a(str + "---" + str2, System.currentTimeMillis() - l.longValue());
    }

    private void a(String str) {
        System.currentTimeMillis();
    }

    private void a(String str, long j) {
        System.currentTimeMillis();
    }
}
