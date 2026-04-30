package com.smartdigimkt.h7;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class e implements a {
    private static volatile e b;
    private final a a = new d();

    private a a() {
        return this.a;
    }

    public static e b() {
        if (b == null) {
            synchronized (e.class) {
                try {
                    if (b == null) {
                        b = new e();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    @Override // com.smartdigimkt.h7.a
    public void a(b bVar, long j) {
        this.a.a(bVar, j);
    }

    private e() {
    }

    public static a c() {
        return b().a();
    }

    @Override // com.smartdigimkt.h7.a
    public void a(b bVar) {
        if (bVar != null) {
            this.a.a(bVar);
        }
    }
}
