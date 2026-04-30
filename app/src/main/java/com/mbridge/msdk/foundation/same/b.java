package com.mbridge.msdk.foundation.same;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class b {
    private static volatile b b;
    private Boolean a = null;

    public static b b() {
        if (b == null) {
            synchronized (b.class) {
                try {
                    if (b == null) {
                        b = new b();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public Boolean a() {
        return this.a;
    }

    private b() {
    }
}
