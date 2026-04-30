package com.smartdigimkt.f1;

import android.net.Uri;
import android.text.TextUtils;
import com.smartdigimkt.m6.a;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class l implements com.smartdigimkt.w1.a {
    public static final int b = 6;
    public static final int c = 7;
    public static final int d = 8;
    private static String e = "CustomInfoManager";
    private static volatile l f;
    private ConcurrentHashMap<String, String> a = new ConcurrentHashMap<>();

    public static l a() {
        if (f == null) {
            synchronized (l.class) {
                try {
                    if (f == null) {
                        f = new l();
                    }
                } finally {
                }
            }
        }
        return f;
    }

    private l() {
    }

    public void a(String str, int i, String str2) {
        if (TextUtils.isEmpty(str) || str2 == null) {
            return;
        }
        String strC = com.smartdigimkt.r4.a.c(str2);
        if (i == 6) {
            this.a.put(str + "_bid", strC);
            return;
        }
        if (i != 7) {
            if (i != 8) {
                return;
            }
            this.a.put(str, strC);
        } else {
            this.a.put(str + "_bidload", strC);
        }
    }

    private String a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (i == 6) {
            return this.a.get(str + "_bid");
        }
        if (i != 7) {
            return i != 8 ? "" : this.a.get(str);
        }
        return this.a.get(str + "_bidload");
    }

    public String a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        try {
            Uri uri = Uri.parse(str2);
            if (uri != null) {
                String host = uri.getHost();
                String path = uri.getPath();
                if (!TextUtils.isEmpty(host) && host.contains("hb") && !TextUtils.isEmpty(path) && path.contains("bid")) {
                    return a(str, 6);
                }
                if (!TextUtils.isEmpty(host) && host.contains("hb") && !TextUtils.isEmpty(path) && path.contains(a.r.v)) {
                    return a(str, 7);
                }
                if (!TextUtils.isEmpty(path) && path.contains(com.smartdigimkt.b0.a.k)) {
                    return a(str, 8);
                }
            }
        } catch (Throwable unused) {
        }
        return "";
    }
}
