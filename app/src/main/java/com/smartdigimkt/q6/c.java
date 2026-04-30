package com.smartdigimkt.q6;

import android.content.Context;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class c extends a {
    private static volatile c g;

    @Override // com.smartdigimkt.q6.a
    public int a() {
        return 1;
    }

    public static c a(Context context) {
        if (g == null) {
            synchronized (c.class) {
                try {
                    if (g == null) {
                        g = new c(context);
                    }
                } finally {
                }
            }
        }
        return g;
    }

    private c(Context context) {
        super(context);
    }
}
