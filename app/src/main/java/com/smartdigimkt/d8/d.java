package com.smartdigimkt.d8;

import com.smartdigimkt.d8.c;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class d {
    private static d d;
    private static final Object e = new Object();
    private final String a = getClass().getSimpleName();
    private volatile com.smartdigimkt.e8.c b;
    private volatile com.smartdigimkt.e8.c c;

    public static d a() {
        if (d == null) {
            synchronized (d.class) {
                try {
                    if (d == null) {
                        d = new d();
                    }
                } finally {
                }
            }
        }
        return d;
    }

    private d() {
    }

    public void a(c cVar, c.a aVar) {
        com.smartdigimkt.e8.c cVar2;
        if (cVar == null) {
            return;
        }
        int iA = cVar.a();
        synchronized (e) {
            try {
                if (iA == 6) {
                    if (this.c == null) {
                        this.c = new com.smartdigimkt.e8.b();
                    }
                    cVar2 = this.c;
                } else {
                    if (this.b == null) {
                        this.b = new com.smartdigimkt.e8.a();
                    }
                    cVar2 = this.b;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (cVar2 != null) {
            cVar2.b(cVar, aVar);
        } else if (aVar != null) {
            aVar.a((Throwable) new Exception("socketUploadData is null."));
        }
    }
}
