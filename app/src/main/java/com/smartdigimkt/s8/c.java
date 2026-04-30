package com.smartdigimkt.s8;

import com.smartdigimkt.h7.e;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class c {
    private static final long d = 300000;
    protected final String a = "sdm_handler";
    private c b;
    private a c;

    public class a implements com.smartdigimkt.h7.b {
        private final b X;
        private final c Y;

        @Override // com.smartdigimkt.h7.b
        public boolean a() {
            return false;
        }

        public a(b bVar, c cVar) {
            this.X = bVar;
            this.Y = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.X.n();
            this.X.r();
            if (this.X.r()) {
                return;
            }
            c cVar = this.Y;
            if (cVar != null) {
                cVar.c(this.X);
            } else {
                this.X.a(com.smartdigimkt.v7.b.a("30001", "load ad timeout."));
                c.this.d(this.X);
            }
        }
    }

    public c a(c cVar) {
        this.b = cVar;
        return cVar;
    }

    public abstract boolean b(b bVar);

    public final void a(b bVar) {
        if (this.c != null) {
            e.b().a(this.c);
        }
        c cVar = this.b;
        if (cVar != null) {
            cVar.c(bVar);
        }
    }

    public final void c(b bVar) {
        try {
            if (bVar.h() != null) {
                d(bVar);
                return;
            }
            boolean zB = b(bVar);
            if (bVar.h() != null) {
                d(bVar);
                return;
            }
            if (!zB) {
                if (this.c != null) {
                    e.b().a(this.c);
                }
                this.c = new a(bVar, this.b);
                e.b().a(this.c, 300000L);
                return;
            }
            a(bVar);
        } catch (Throwable th) {
            bVar.a(com.smartdigimkt.v7.b.a("30001", "load ad with an error." + th));
            d(bVar);
        }
    }

    public void d(b bVar) {
        if (bVar.r()) {
            return;
        }
        bVar.a(true);
        if (this.c != null) {
            e.b().a(this.c);
        }
        e.b().a(bVar.b());
        bVar.c(System.currentTimeMillis());
        if (bVar.j() != null) {
            bVar.j().onAdLoadFail(bVar.h());
        }
        com.smartdigimkt.i7.d.a(bVar.d(), bVar.h());
    }

    public void e(b bVar) {
        if (!bVar.r()) {
            bVar.a(true);
            if (this.c != null) {
                e.b().a(this.c);
            }
            e.b().a(bVar.b());
            bVar.c(System.currentTimeMillis());
            d dVarA = bVar.a();
            if (bVar.j() != null) {
                bVar.j().onAdLoaded(dVarA.a());
            }
        }
    }
}
