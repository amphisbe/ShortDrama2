package com.smartdigimkt.m3;

import android.content.Context;
import com.smartdigimkt.k7.f;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class n {
    private static volatile n d;
    private Context a;
    private com.smartdigimkt.k7.c b;
    private f.c c;

    public static n b() {
        if (d == null) {
            synchronized (l.class) {
                try {
                    if (d == null) {
                        d = new n();
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public com.smartdigimkt.k7.c a() {
        return this.b;
    }

    public f.c c() {
        return this.c;
    }

    private n() {
        Context contextK = com.smartdigimkt.m6.b.p().k();
        this.a = contextK;
        this.b = new com.smartdigimkt.k7.c(1, contextK, 50);
        this.c = new f.c(1);
    }
}
