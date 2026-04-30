package com.smartdigimkt.d1;

import android.text.TextUtils;
import android.view.View;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.smartdigimkt.b1.c;
import com.smartdigimkt.expressad.out.TemplateBannerView;
import com.smartdigimkt.f1.h;
import com.smartdigimkt.f1.i;
import com.smartdigimkt.v0.a0;
import com.smartdigimkt.v0.l;
import com.smartdigimkt.x.d;
import com.smartdigimkt.x.e;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class a {
    private static String v = "BannerController";
    private String a;
    private String b;
    private boolean c;
    private int d;
    private TemplateBannerView e;
    private int f;
    private int g;
    private int h;
    private h j;
    private e k;
    private c l;
    private com.smartdigimkt.n1.c m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;
    private boolean r;
    i u;
    private int i = -1;
    private com.smartdigimkt.a1.c s = new C0723a();
    private com.smartdigimkt.a1.b t = new b();

    /* JADX INFO: renamed from: com.smartdigimkt.d1.a$a, reason: collision with other inner class name */
    public class C0723a implements com.smartdigimkt.a1.c {
        @Override // com.smartdigimkt.a1.c
        public void a(List<d> list) {
            if (a.this.j != null) {
                a.this.j.onLoadSuccessed();
            }
            String unused = a.v;
        }

        public C0723a() {
        }

        @Override // com.smartdigimkt.a1.c
        public void closeFullScreen() {
            if (a.this.j != null) {
                a.this.j.closeFullScreen();
                a.this.r = false;
                com.smartdigimkt.b1.a.a().a(3, a.this.b, a.this.a, new com.smartdigimkt.z0.d(a.this.g + "x" + a.this.f, a.this.h * 1000), a.this.t);
            }
        }

        @Override // com.smartdigimkt.a1.c
        public void onClick(d dVar) {
            if (a.this.j != null) {
                a.this.j.onClick(dVar);
            }
        }

        @Override // com.smartdigimkt.a1.c
        public void onCloseBanner() {
            if (a.this.j != null) {
                a.this.j.onCloseBanner();
            }
        }

        @Override // com.smartdigimkt.a1.c
        public void onLeaveApp() {
            if (a.this.j != null) {
                a.this.j.onLeaveApp();
            }
        }

        @Override // com.smartdigimkt.a1.c
        public void onShowFailed(String str) {
            a.this.a(str);
        }

        @Override // com.smartdigimkt.a1.c
        public void showFullScreen() {
            if (a.this.j != null) {
                a.this.j.showFullScreen();
                a.this.r = true;
                com.smartdigimkt.b1.a.a().a(2, a.this.b, a.this.a, null, null);
            }
        }

        @Override // com.smartdigimkt.a1.c
        public void a(d dVar, boolean z) {
            a.this.c();
            if (a.this.j == null || z) {
                return;
            }
            a.this.j.onLogImpression();
        }

        @Override // com.smartdigimkt.a1.c
        public void a(boolean z) {
            if (z) {
                com.smartdigimkt.b1.a.a().a(2, a.this.b, a.this.a, null, null);
                return;
            }
            com.smartdigimkt.b1.a.a().a(3, a.this.b, a.this.a, new com.smartdigimkt.z0.d(a.this.g + "x" + a.this.f, a.this.h * 1000), a.this.t);
        }
    }

    public class b implements com.smartdigimkt.a1.b {
        @Override // com.smartdigimkt.a1.b
        public void a(String str, e eVar, boolean z) {
            a.this.k = eVar;
        }

        public b() {
        }

        @Override // com.smartdigimkt.a1.b
        public void a(com.smartdigimkt.y.c cVar) {
            String str;
            str = "";
            if (cVar != null) {
                String strJ = cVar.j();
                str = TextUtils.isEmpty(strJ) ? "" : strJ;
                cVar.b();
                cVar.s();
            }
            if (a.this.j != null) {
                a.this.j.onLoadFailed(str);
            }
            a.this.c();
        }

        @Override // com.smartdigimkt.a1.b
        public void b(com.smartdigimkt.y.c cVar) {
            if (a.this.j != null) {
                a.this.j.onLoadFailed(com.smartdigimkt.x0.a.c);
            }
            a.this.c();
        }

        @Override // com.smartdigimkt.a1.b
        public void a(String str, boolean z) {
            e unused = a.this.k;
            if (a.this.e != null) {
                try {
                    a.this.q = true;
                    a.this.j();
                } catch (Throwable th) {
                    a.this.q = false;
                    if (a.this.j != null) {
                        a.this.j.onLoadFailed("startShowBanner fail:" + th.getMessage());
                    }
                    String unused2 = a.v;
                    th.getMessage();
                }
            }
        }
    }

    private int a(int i) {
        if (i > 0) {
            if (i < 10) {
                return 10;
            }
            if (i > 180) {
                return SubsamplingScaleImageView.ORIENTATION_180;
            }
        }
        return i;
    }

    public void c() {
    }

    private boolean a(View view) {
        return true;
    }

    private void f() {
        l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        if (this.p || !this.q) {
            return;
        }
        if (!a(this.e)) {
            a(com.smartdigimkt.x0.a.g);
        } else if (this.k != null) {
            if (this.l == null) {
                this.l = new c(this.e, this.s, this.b, this.a, this.c, this.m);
            }
            this.l.a(this.u);
            this.l.b(this.n);
            this.l.d(this.o);
            this.l.a(this.c, this.d);
            this.l.b(this.k);
        } else {
            a(com.smartdigimkt.x0.a.h);
        }
        this.q = false;
    }

    private void k() {
        TemplateBannerView templateBannerView = this.e;
        if (templateBannerView != null) {
            if (!this.n || !this.o || this.r || a0.a(templateBannerView, 1)) {
                com.smartdigimkt.b1.a.a().a(2, this.b, this.a, null, null);
            } else {
                com.smartdigimkt.b1.a.a().a(3, this.b, this.a, new com.smartdigimkt.z0.d(this.g + "x" + this.f, this.h * 1000), this.t);
            }
            if (this.n) {
                return;
            }
            com.smartdigimkt.b1.a.a().a(4, this.b, this.a, null, null);
            com.smartdigimkt.b1.a.a().b(this.a);
        }
    }

    public String d() {
        e eVar = this.k;
        return eVar != null ? l.a(eVar.f()) : "";
    }

    public String e() {
        e eVar = this.k;
        return (eVar == null || eVar.y() == null) ? "" : this.k.y();
    }

    public void g() {
        com.smartdigimkt.b1.a.a().a(4, this.b, this.a, new com.smartdigimkt.z0.d(this.g + "x" + this.f, this.h * 1000), this.t);
    }

    public void h() {
        com.smartdigimkt.b1.a.a().a(3, this.b, this.a, new com.smartdigimkt.z0.d(this.g + "x" + this.f, this.h * 1000), this.t);
    }

    public void i() {
        this.p = true;
        if (this.j != null) {
            this.j = null;
        }
        if (this.t != null) {
            this.t = null;
        }
        if (this.s != null) {
            this.s = null;
        }
        if (this.e != null) {
            this.e = null;
        }
        com.smartdigimkt.b1.a.a().a(4, this.b, this.a, null, null);
        com.smartdigimkt.b1.a.a().b(this.a);
        com.smartdigimkt.b1.a.a().b();
        c cVar = this.l;
        if (cVar != null) {
            cVar.h();
        }
    }

    public a(TemplateBannerView templateBannerView, i iVar, String str, String str2) {
        this.e = templateBannerView;
        if (iVar != null) {
            this.f = iVar.a();
            this.g = iVar.b();
        }
        this.u = iVar;
        this.a = str2;
        this.b = TextUtils.isEmpty(str) ? "" : str;
        f();
    }

    private void l() {
        com.smartdigimkt.n1.c cVarE = com.smartdigimkt.n1.b.b().e(com.smartdigimkt.u.a.f().a(), this.a);
        this.m = cVarE;
        if (cVarE == null) {
            this.m = com.smartdigimkt.n1.c.a(this.a);
        }
        if (this.i == -1) {
            this.h = a(this.m.F());
        }
        if (this.d == 0) {
            boolean z = true;
            if (this.m.f() != 1) {
                z = false;
            }
            this.c = z;
            c cVar = this.l;
            if (cVar != null) {
                cVar.c(z);
            }
        }
    }

    public void b(boolean z) {
        this.n = z;
        b();
        j();
    }

    public void c(boolean z) {
        this.o = z;
        b();
    }

    public void b() {
        k();
        c cVar = this.l;
        if (cVar != null) {
            cVar.b(this.n);
            this.l.d(this.o);
        }
    }

    public void a(i iVar) {
        if (iVar != null) {
            this.f = iVar.a();
            this.g = iVar.b();
        }
    }

    public void a(boolean z) {
        this.c = z;
        this.d = z ? 1 : 2;
    }

    public void a(e eVar) {
        this.k = eVar;
        com.smartdigimkt.b1.a.a().a(this.b, this.a, eVar, this.t);
    }

    public void a(h hVar) {
        this.j = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        h hVar = this.j;
        if (hVar != null) {
            hVar.onLoadFailed(str);
        }
        c();
    }

    public void a(int i, int i2, int i3, int i4) {
        c cVar = this.l;
        if (cVar != null) {
            cVar.a(i, i2, i3, i4);
        }
    }
}
