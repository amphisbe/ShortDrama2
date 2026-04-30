package com.smartdigimkt.f1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class g {
    private static com.smartdigimkt.w1.b a;

    public static com.smartdigimkt.w1.b a() {
        if (a == null) {
            synchronized (g.class) {
                try {
                    if (a == null) {
                        a = new com.smartdigimkt.w1.b();
                    }
                } finally {
                }
            }
        }
        return a;
    }

    private g() {
    }
}
