package com.smartdigimkt.i7;

import com.smartdigimkt.b8.o;
import com.smartdigimkt.d8.c;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.u6.i;
import com.thinkup.core.oo.m0;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class h {
    private static volatile h c;
    private String a = h.class.getSimpleName();
    AtomicInteger b = new AtomicInteger(0);

    public class a implements Runnable {
        final /* synthetic */ int X;
        final /* synthetic */ String Y;
        final /* synthetic */ String Z;
        final /* synthetic */ String e0;
        final /* synthetic */ String f0;

        public a(int i, String str, String str2, String str3, String str4) {
            this.X = i;
            this.Y = str;
            this.Z = str2;
            this.e0 = str3;
            this.f0 = str4;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.smartdigimkt.a7.d dVar = new com.smartdigimkt.a7.d();
            dVar.b = this.X;
            dVar.d = this.Y;
            dVar.c = this.Z;
            dVar.e = this.e0;
            dVar.f = System.currentTimeMillis();
            StringBuilder sb = new StringBuilder();
            sb.append(this.Y);
            sb.append(dVar.f);
            sb.append(this.e0);
            dVar.a = com.smartdigimkt.n8.e.b(sb.toString() != null ? this.e0 : "");
            dVar.g = this.f0;
            String unused = h.this.a;
            dVar.a();
            i.a(com.smartdigimkt.u6.d.a(com.smartdigimkt.m6.b.p().k())).b(dVar);
        }
    }

    public class b implements c.a {
        final /* synthetic */ com.smartdigimkt.a7.d a;

        @Override // com.smartdigimkt.d8.c.a
        public void a(Object obj) {
            String unused = h.this.a;
            this.a.a();
            i.a(com.smartdigimkt.u6.d.a(com.smartdigimkt.m6.b.p().k())).a(this.a);
            h.this.b.decrementAndGet();
        }

        public b(com.smartdigimkt.a7.d dVar) {
            this.a = dVar;
        }

        @Override // com.smartdigimkt.d8.c.a
        public void a(Throwable th) {
            String unused = h.this.a;
            this.a.a();
            th.getMessage();
            h.this.b.decrementAndGet();
        }
    }

    public class c implements com.smartdigimkt.w7.c {
        final /* synthetic */ com.smartdigimkt.a7.d a;

        @Override // com.smartdigimkt.w7.c
        public void a(int i, Object obj) {
            String unused = h.this.a;
            this.a.a();
            i.a(com.smartdigimkt.u6.d.a(com.smartdigimkt.m6.b.p().k())).a(this.a);
            h.this.b.decrementAndGet();
        }

        @Override // com.smartdigimkt.w7.c
        public void b(int i) {
        }

        public c(com.smartdigimkt.a7.d dVar) {
            this.a = dVar;
        }

        @Override // com.smartdigimkt.w7.c
        public void a(int i, String str, AdError adError) {
            String unused = h.this.a;
            this.a.a();
            h.this.b.decrementAndGet();
        }

        @Override // com.smartdigimkt.w7.c
        public void a(int i) {
            h.this.b.decrementAndGet();
        }
    }

    public synchronized void b() {
        List<com.smartdigimkt.a7.d> listA;
        int iOptInt;
        if (this.b.get() <= 0 && (listA = i.a(com.smartdigimkt.u6.d.a(com.smartdigimkt.m6.b.p().k())).a(10)) != null && listA.size() > 0) {
            this.b.set(listA.size());
            this.b.get();
            for (com.smartdigimkt.a7.d dVar : listA) {
                if (System.currentTimeMillis() - dVar.f >= m0.om) {
                    this.b.decrementAndGet();
                    i.a(com.smartdigimkt.u6.d.a(com.smartdigimkt.m6.b.p().k())).a(dVar);
                } else {
                    try {
                        iOptInt = new JSONObject(dVar.g).optInt("business_type");
                    } catch (Throwable unused) {
                        iOptInt = 1000;
                    }
                    if (dVar.b == 3) {
                        new com.smartdigimkt.d8.b(dVar.e, iOptInt).a(new b(dVar));
                    } else {
                        new o(dVar, iOptInt != 1001).a(0, (com.smartdigimkt.w7.c) new c(dVar));
                    }
                }
            }
        }
    }

    public static h a() {
        if (c == null) {
            synchronized (h.class) {
                try {
                    if (c == null) {
                        c = new h();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    private h() {
    }

    public void a(int i, String str, String str2, String str3, String str4) {
        com.smartdigimkt.l7.b.a().b((Runnable) new a(i, str, str2, str3, str4), 16);
    }
}
