package com.smartdigimkt.p6;

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class p {
    private static volatile p g;
    private long e;
    final String a = p.class.getSimpleName();
    private volatile boolean d = false;
    private long f = 0;
    private com.smartdigimkt.u6.n b = com.smartdigimkt.u6.n.a(com.smartdigimkt.u6.d.a(com.smartdigimkt.m6.b.p().k()));
    private Map<String, Integer> c = new HashMap();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                p.this.d = true;
                new ArrayList();
                p pVar = p.this;
                pVar.f = pVar.b.c();
                String str = p.this.a;
                long unused = p.this.f;
                long unused2 = p.this.e;
                long unused3 = p.this.f;
                long unused4 = p.this.e;
                if (p.this.f > p.this.e) {
                    List<o> listD = p.this.b.d();
                    String str2 = p.this.a;
                    listD.size();
                    for (o oVar : listD) {
                        try {
                            File file = new File(oVar.e());
                            if (file.exists()) {
                                file.delete();
                            }
                        } catch (Throwable unused5) {
                        }
                        try {
                            if (!TextUtils.isEmpty(oVar.f())) {
                                String strF = oVar.f();
                                p.this.c.remove(strF);
                                com.smartdigimkt.g7.c.a().c(strF);
                            }
                        } catch (Throwable unused6) {
                        }
                    }
                    String str3 = p.this.a;
                }
            } catch (Throwable unused7) {
            }
            p.this.d = false;
        }
    }

    public class b implements Runnable {
        final /* synthetic */ o X;

        public b(o oVar) {
            this.X = oVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                File file = new File(this.X.e());
                if (file.exists()) {
                    file.delete();
                }
            } catch (Throwable unused) {
            }
            p.this.b.d(this.X.f());
        }
    }

    public class c implements Runnable {
        final /* synthetic */ String X;
        final /* synthetic */ String Y;
        final /* synthetic */ long Z;
        final /* synthetic */ long e0;
        final /* synthetic */ int f0;

        public c(String str, String str2, long j, long j2, int i) {
            this.X = str;
            this.Y = str2;
            this.Z = j;
            this.e0 = j2;
            this.f0 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            p.this.b.a(this.X, this.Y, this.Z, this.e0, this.f0);
        }
    }

    public static p c() {
        if (g == null) {
            synchronized (p.class) {
                try {
                    if (g == null) {
                        g = new p();
                    }
                } finally {
                }
            }
        }
        return g;
    }

    public o b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.b.a(str);
    }

    public long d() {
        return this.e;
    }

    private p() {
        this.e = 209715200L;
        this.e = com.smartdigimkt.d7.d.c().a(4);
    }

    public void e() {
        this.e = com.smartdigimkt.d7.d.c().a(4);
    }

    public void a() {
        if (this.d) {
            return;
        }
        com.smartdigimkt.l7.b.a().a((Runnable) new a(), 13, true);
    }

    public long b() {
        return this.f;
    }

    private void a(o oVar) {
        if (oVar == null) {
            return;
        }
        com.smartdigimkt.l7.b.a().a((Runnable) new b(oVar), 2, true);
    }

    public void a(String str, String str2, long j, long j2, int i, boolean z) {
        this.c.put(str, Integer.valueOf(i));
        if (z) {
            a(str, str2, j, j2, i);
        }
    }

    public void a(String str, String str2, long j, long j2, int i) {
        com.smartdigimkt.l7.b.a().b((Runnable) new c(str, str2, j, j2, i), 13);
    }

    public synchronized boolean a(String str, int i) {
        return a(str) >= i;
    }

    public synchronized int a(String str) {
        if (this.c.containsKey(str) && this.c.get(str) != null) {
            return this.c.get(str).intValue();
        }
        o oVarA = this.b.a(str);
        if (oVarA == null || oVarA.c() <= 0) {
            return 0;
        }
        File file = new File(oVarA.e());
        if (file.exists() && file.length() >= oVarA.a()) {
            this.c.put(str, Integer.valueOf(oVarA.c()));
            this.b.e(str);
            return oVarA.c();
        }
        a(oVarA);
        return 0;
    }
}
