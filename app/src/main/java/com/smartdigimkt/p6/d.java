package com.smartdigimkt.p6;

import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class d {
    private static volatile d d;
    final String a = d.class.getName();
    private com.smartdigimkt.u6.h b;
    private com.smartdigimkt.u6.g c;

    public class a implements Runnable {
        final /* synthetic */ com.smartdigimkt.w6.d X;

        public a(com.smartdigimkt.w6.d dVar) {
            this.X = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            l lVar = new l();
            lVar.a(this.X.I0());
            lVar.b(this.X.K0());
            lVar.b(this.X.L0());
            lVar.a(0);
            d.this.b.a(lVar);
        }
    }

    public class b implements Runnable {
        final /* synthetic */ com.smartdigimkt.w6.d X;

        public b(com.smartdigimkt.w6.d dVar) {
            this.X = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            l lVar = new l();
            lVar.a(this.X.I0());
            lVar.b(this.X.K0());
            lVar.b(this.X.L0());
            lVar.a(1);
            d.this.b.b(lVar);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.b.c();
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.p6.d$d, reason: collision with other inner class name */
    public class RunnableC0836d implements Runnable {
        final /* synthetic */ com.smartdigimkt.w6.d X;

        public RunnableC0836d(com.smartdigimkt.w6.d dVar) {
            this.X = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = d.this.a;
            this.X.K0();
            k kVar = new k();
            kVar.a(this.X.I0());
            kVar.b(this.X.K0());
            kVar.c(this.X.X());
            d.this.c.a(kVar);
        }
    }

    public static d b() {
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

    public void a() {
        com.smartdigimkt.l7.b.a().g(new c());
    }

    private d() {
        if (com.smartdigimkt.m6.b.p().k() != null) {
            this.b = com.smartdigimkt.u6.h.a(com.smartdigimkt.u6.d.a(com.smartdigimkt.m6.b.p().k()));
            this.c = com.smartdigimkt.u6.g.a(com.smartdigimkt.u6.d.a(com.smartdigimkt.m6.b.p().k()));
        }
    }

    public void a(com.smartdigimkt.w6.d dVar) {
        if (dVar.J0() == 1) {
            if (dVar.j() != 1 && dVar.j() != 4) {
                dVar.j();
                return;
            } else {
                com.smartdigimkt.l7.b.a().g(new RunnableC0836d(dVar));
                return;
            }
        }
        dVar.J0();
    }

    public void c(com.smartdigimkt.w6.d dVar) {
        dVar.K0();
        com.smartdigimkt.l7.b.a().g(new b(dVar));
    }

    public List<j> a(int i) {
        return this.c.a(i);
    }

    public void b(com.smartdigimkt.w6.d dVar) {
        dVar.K0();
        com.smartdigimkt.l7.b.a().g(new a(dVar));
    }

    public List<j> b(int i) {
        return this.b.a(i);
    }
}
