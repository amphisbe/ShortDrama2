package com.smartdigimkt.o3;

import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class f {
    com.smartdigimkt.w6.f b;
    com.smartdigimkt.v6.a c;
    String d;
    com.smartdigimkt.v3.l e;
    private k g;
    private final int a = 3;
    private List<Boolean> f = new ArrayList();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.smartdigimkt.w6.f fVar;
            boolean zH = com.smartdigimkt.k3.c.d().h();
            f.this.f.add(Boolean.valueOf(zH));
            if (f.this.f.size() == 3 && (fVar = f.this.b) != null && fVar.i() != null && f.this.b.i().G1() == 1 && !zH && f.this.g != null) {
                f.this.g.c();
            }
            if (f.this.f.size() >= 5) {
                f.this.a();
            } else {
                f.this.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        String scheme;
        com.smartdigimkt.v3.a aVar;
        if (TextUtils.isEmpty(this.d)) {
            scheme = "";
        } else {
            try {
                scheme = Uri.parse(this.d).getScheme();
            } catch (Throwable unused) {
                scheme = "";
            }
        }
        String str = scheme;
        com.smartdigimkt.v3.l lVar = this.e;
        com.smartdigimkt.i7.d.a(this.b, this.c, this.d, str, this.f, (lVar == null || (aVar = lVar.i) == null) ? -1 : aVar.n, com.smartdigimkt.k3.c.d().e());
    }

    public void b() {
        com.smartdigimkt.l7.b.a().a((Runnable) new a(), 1000L);
    }

    public f(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, String str, com.smartdigimkt.v3.l lVar, k kVar) {
        this.b = fVar;
        this.c = aVar;
        this.d = str;
        this.e = lVar;
        this.g = kVar;
    }
}
