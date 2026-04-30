package com.smartdigimkt.g5;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class f extends com.smartdigimkt.v4.a {
    private static f a;

    @Override // com.smartdigimkt.v4.b
    public void a(Object obj, String str) {
    }

    @Override // com.smartdigimkt.v4.b
    public void b(Object obj, String str) {
    }

    @Override // com.smartdigimkt.v4.b
    public void a(Object obj, String str, String str2) {
    }

    private f() {
    }

    public static f a() {
        if (a == null) {
            synchronized (f.class) {
                try {
                    if (a == null) {
                        a = new f();
                    }
                } finally {
                }
            }
        }
        return a;
    }
}
