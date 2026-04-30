package com.smartdigimkt.f5;

import com.smartdigimkt.q8.p;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class g implements com.smartdigimkt.f5.f, com.smartdigimkt.f5.h {
    com.smartdigimkt.y4.c a;
    com.smartdigimkt.w6.f b;
    com.smartdigimkt.a7.a c;
    private com.smartdigimkt.f5.a g;
    private int f = 0;
    boolean d = false;
    boolean e = false;

    public class a implements Runnable {
        final /* synthetic */ j X;

        public a(j jVar) {
            this.X = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.this.g != null) {
                g.this.g.onAdShow(this.X);
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ j X;

        public b(j jVar) {
            this.X = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.this.g != null) {
                g.this.g.onAdClick(this.X);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.this.g == null || !(g.this.g instanceof com.smartdigimkt.f5.e)) {
                return;
            }
            ((com.smartdigimkt.f5.e) g.this.g).onVideoAdPlayStart();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.this.g == null || !(g.this.g instanceof com.smartdigimkt.f5.e)) {
                return;
            }
            ((com.smartdigimkt.f5.e) g.this.g).onVideoAdPlayEnd();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.this.g == null || !(g.this.g instanceof com.smartdigimkt.f5.e)) {
                return;
            }
            ((com.smartdigimkt.f5.e) g.this.g).onRewarded();
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.this.g != null) {
                g.this.g.onAdClosed();
            }
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.f5.g$g, reason: collision with other inner class name */
    public class RunnableC0750g implements Runnable {
        final /* synthetic */ boolean X;

        public RunnableC0750g(boolean z) {
            this.X = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.this.g != null) {
                g.this.g.onDeeplinkCallback(this.X);
            }
        }
    }

    public class h implements Runnable {
        final /* synthetic */ com.smartdigimkt.v3.h X;

        public h(com.smartdigimkt.v3.h hVar) {
            this.X = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.this.g != null) {
                g.this.g.onShowFailed(this.X);
            }
        }
    }

    public class i implements Runnable {
        final /* synthetic */ int X;

        public i(int i) {
            this.X = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.this.g == null || !(g.this.g instanceof com.smartdigimkt.f5.h)) {
                return;
            }
            ((com.smartdigimkt.f5.h) g.this.g).a(this.X);
        }
    }

    private void a() {
        com.smartdigimkt.w6.f fVar = this.b;
        if (fVar instanceof com.smartdigimkt.w6.d) {
            com.smartdigimkt.w6.d dVar = (com.smartdigimkt.w6.d) fVar;
            if (dVar.X0() != 1 || this.c == null || this.e) {
                return;
            }
            this.e = true;
            com.smartdigimkt.p6.f.c().a(this.c.Y(), dVar);
        }
    }

    private void b() {
        com.smartdigimkt.w6.f fVar = this.b;
        if (fVar instanceof com.smartdigimkt.w6.d) {
            com.smartdigimkt.w6.d dVar = (com.smartdigimkt.w6.d) fVar;
            if (dVar.X0() == 1) {
                com.smartdigimkt.p6.d.b().c(dVar);
                if (this.c == null || this.d) {
                    return;
                }
                this.d = true;
                com.smartdigimkt.p6.f.c().b(this.c.Y(), dVar);
            }
        }
    }

    @Override // com.smartdigimkt.f5.a
    public void onAdClick(j jVar) {
        this.f++;
        a();
        boolean z = this.b.i() != null && this.f <= this.b.i().X();
        if (jVar != null) {
            int i2 = jVar.a;
            int i3 = jVar.b;
            Map<String, Object> mapE = this.a.e();
            if (mapE != null) {
                mapE.put("click_click_type", Integer.valueOf(i2));
                mapE.put("click_click_area", Integer.valueOf(i3));
                mapE.put("imp_native_ad_render_template_id", Integer.valueOf(jVar.e));
                if (z) {
                    mapE.put("click_tk_type", 28);
                } else {
                    mapE.put("click_tk_type", 6);
                }
            }
            this.c.w(i2);
            this.c.v(i3);
            this.c.g(jVar.e);
            if (z) {
                this.c.b(true);
            } else {
                this.c.b(false);
            }
        }
        com.smartdigimkt.i7.c.a(com.smartdigimkt.m6.b.p().k()).a(6, this.c);
        if (!z || this.c.f0()) {
            com.smartdigimkt.l7.b.a().e(new b(jVar));
        }
    }

    @Override // com.smartdigimkt.f5.a
    public void onDeeplinkCallback(boolean z) {
        boolean z2 = this.b.i() != null && this.f <= this.b.i().X();
        if (this.c.f0() || z2) {
            return;
        }
        com.smartdigimkt.l7.b.a().e(new RunnableC0750g(z));
    }

    public g(com.smartdigimkt.y4.c cVar, com.smartdigimkt.f5.a aVar) {
        this.a = cVar;
        this.b = cVar.g();
        this.c = cVar.f();
        this.g = aVar;
    }

    @Override // com.smartdigimkt.f5.a
    public void onAdClosed() {
        com.smartdigimkt.l7.b.a().e(new f());
    }

    @Override // com.smartdigimkt.f5.a
    public void onAdShow(j jVar) {
        b();
        Map<String, Object> mapE = this.a.e();
        if (jVar != null) {
            int iO = this.b.o();
            int i2 = jVar.e;
            if (mapE != null) {
                mapE.put("imp_dp_package_install_state", Integer.valueOf(iO));
                mapE.put("imp_native_ad_render_template_id", Integer.valueOf(jVar.e));
            }
            com.smartdigimkt.a7.a aVar = this.c;
            if (aVar != null) {
                aVar.d(iO);
                this.c.g(i2);
            }
        }
        if (jVar != null) {
            int i3 = this.a.h().b;
            int i4 = 1;
            if (i3 != 1) {
                if (i3 == 3 && mapE != null) {
                    mapE.put("imp_ad_close_button_style", Integer.valueOf(jVar.g));
                    mapE.put("imp_iv_close_button_type", Integer.valueOf(jVar.d));
                    if (jVar.f) {
                        if (jVar.d == 1) {
                            i4 = 3;
                        }
                    } else if (jVar.d == 1) {
                        i4 = 4;
                    } else {
                        i4 = 2;
                    }
                    mapE.put("imp_iv_render_type", Integer.valueOf(i4));
                    this.c.l(jVar.d);
                    this.c.c(jVar.g);
                    this.c.e(i4);
                }
            } else {
                if (mapE != null) {
                    mapE.put("imp_rv_player_render_type", Integer.valueOf(jVar.c));
                    mapE.put("imp_ad_close_button_style", Integer.valueOf(jVar.g));
                }
                this.c.s(jVar.c);
                this.c.c(jVar.g);
            }
        }
        com.smartdigimkt.i7.c.a(com.smartdigimkt.m6.b.p().k()).a(4, this.c);
        com.smartdigimkt.a7.a aVar2 = this.c;
        if (aVar2 != null && !aVar2.f0()) {
            p.a(this.a);
        }
        com.smartdigimkt.l7.b.a().e(new a(jVar));
    }

    @Override // com.smartdigimkt.f5.e
    public void onRewarded() {
        com.smartdigimkt.l7.b.a().e(new e());
    }

    @Override // com.smartdigimkt.f5.a
    public void onShowFailed(com.smartdigimkt.v3.h hVar) {
        com.smartdigimkt.l7.b.a().e(new h(hVar));
    }

    @Override // com.smartdigimkt.f5.e
    public void onVideoAdPlayEnd() {
        com.smartdigimkt.i7.c.a(com.smartdigimkt.m6.b.p().k()).a(9, this.c);
        com.smartdigimkt.l7.b.a().e(new d());
    }

    @Override // com.smartdigimkt.f5.e
    public void onVideoAdPlayStart() {
        com.smartdigimkt.i7.c.a(com.smartdigimkt.m6.b.p().k()).a(8, this.c);
        com.smartdigimkt.l7.b.a().e(new c());
    }

    @Override // com.smartdigimkt.f5.h
    public void a(int i2) {
        com.smartdigimkt.l7.b.a().e(new i(i2));
    }
}
