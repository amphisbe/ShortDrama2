package com.smartdigimkt.p6;

import android.text.TextUtils;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class f {
    private static volatile f f;
    private com.smartdigimkt.u6.a b;
    private Map<String, h> c;
    final String a = f.class.getName();
    long d = 0;
    Object e = new Object();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (f.this.e) {
                try {
                    f.this.b();
                    List<g> listE = f.this.b.e();
                    if (listE != null) {
                        for (int i = 0; i < listE.size(); i++) {
                            g gVar = listE.get(i);
                            String strD = gVar.d();
                            if (!TextUtils.isEmpty(strD)) {
                                h hVar = (h) f.this.c.get(strD);
                                if (hVar == null) {
                                    hVar = new h();
                                    f.this.c.put(strD, hVar);
                                }
                                hVar.a(gVar);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ String X;
        final /* synthetic */ com.smartdigimkt.w6.f Y;

        public b(String str, com.smartdigimkt.w6.f fVar) {
            this.X = str;
            this.Y = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = f.this.a;
            synchronized (f.this.e) {
                try {
                    f.this.a();
                    h hVar = (h) f.this.c.get(this.X);
                    if (hVar == null) {
                        hVar = new h();
                        f.this.c.put(this.X, hVar);
                    }
                    hVar.b(((com.smartdigimkt.w6.d) this.Y).I0());
                } catch (Throwable th) {
                    throw th;
                }
            }
            f.this.a(4, this.X, this.Y);
        }
    }

    public class c implements Runnable {
        final /* synthetic */ String X;
        final /* synthetic */ com.smartdigimkt.w6.f Y;

        public c(String str, com.smartdigimkt.w6.f fVar) {
            this.X = str;
            this.Y = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (f.this.e) {
                try {
                    String str = f.this.a;
                    f.this.a();
                    h hVar = (h) f.this.c.get(this.X);
                    if (hVar == null) {
                        hVar = new h();
                        f.this.c.put(this.X, hVar);
                    }
                    com.smartdigimkt.w6.f fVar = this.Y;
                    if (fVar instanceof com.smartdigimkt.w6.d) {
                        hVar.a(((com.smartdigimkt.w6.d) fVar).I0());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            f.this.a(6, this.X, this.Y);
        }
    }

    public void e() {
    }

    public static f c() {
        if (f == null) {
            synchronized (f.class) {
                try {
                    if (f == null) {
                        f = new f();
                    }
                } finally {
                }
            }
        }
        return f;
    }

    public void b(String str, com.smartdigimkt.w6.f fVar) {
        com.smartdigimkt.l7.b.a().g(new b(str, fVar));
    }

    private f() {
        if (com.smartdigimkt.m6.b.p().k() != null) {
            this.b = com.smartdigimkt.u6.a.a(com.smartdigimkt.u6.d.a(com.smartdigimkt.m6.b.p().k()));
            this.c = new ConcurrentHashMap();
            f();
        }
    }

    private long d() {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            return calendar.getTimeInMillis();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    private void f() {
        this.d = d();
        com.smartdigimkt.l7.b.a().g(new a());
    }

    public void a(String str, com.smartdigimkt.w6.f fVar) {
        com.smartdigimkt.l7.b.a().g(new c(str, fVar));
    }

    public void b() {
        this.b.c();
    }

    public void a(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        synchronized (this.e) {
            try {
                a();
                h hVar = this.c.get(str);
                if (hVar != null) {
                    hVar.a(jSONObject);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, String str, com.smartdigimkt.w6.f fVar) {
        if (TextUtils.isEmpty(str) || !(fVar instanceof com.smartdigimkt.w6.d)) {
            return;
        }
        g gVar = new g();
        gVar.d(str);
        gVar.a(((com.smartdigimkt.w6.d) fVar).I0());
        gVar.c(fVar.L());
        gVar.a(i);
        gVar.b("");
        this.b.a(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        long jD = d();
        if (this.d != jD) {
            this.c.clear();
            this.d = jD;
        }
    }
}
