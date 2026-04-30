package com.smartdigimkt.c3;

import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class a {
    private static volatile a b;
    private final com.smartdigimkt.g7.c a = com.smartdigimkt.g7.c.a();

    public static a a() {
        if (b == null) {
            synchronized (a.class) {
                try {
                    if (b == null) {
                        b = new a();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    private a() {
    }

    public com.smartdigimkt.p6.o b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return com.smartdigimkt.p6.p.c().b(str);
    }

    public String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return com.smartdigimkt.d7.d.c().d(4, com.smartdigimkt.n8.l.b(str));
    }
}
