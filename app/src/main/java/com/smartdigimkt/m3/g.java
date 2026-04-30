package com.smartdigimkt.m3;

import android.content.Context;
import android.view.View;
import android.widget.Toast;
import com.smartdigimkt.o3.a;
import com.smartdigimkt.o3.o;
import com.smartdigimkt.sdk.api.IOfferClickHandler;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class g {
    public static final int s = 1;
    public static final int t = 2;
    public static final int u = 3;
    public static final int v = 4;
    public static final int w = 6;
    public static final int x = 7;
    public static final int y = 0;
    public static final int z = 1;
    com.smartdigimkt.w6.f c;
    Context e;
    com.smartdigimkt.v6.a f;
    IOfferClickHandler g;
    private com.smartdigimkt.o3.k h;
    private com.smartdigimkt.o3.b i;
    private a.C0825a j;
    private com.smartdigimkt.o3.h k;
    private com.smartdigimkt.o3.d l;
    private com.smartdigimkt.o3.c m;
    private com.smartdigimkt.o3.i n;
    private o o;
    private com.smartdigimkt.o3.g p;
    boolean q;
    com.smartdigimkt.s6.c r;
    private final String a = getClass().getSimpleName();
    private final int b = 10;
    boolean d = false;

    public class a implements Runnable {
        final /* synthetic */ com.smartdigimkt.v3.l X;

        /* JADX INFO: renamed from: com.smartdigimkt.m3.g$a$a, reason: collision with other inner class name */
        public class C0805a implements com.smartdigimkt.c7.a {

            /* JADX INFO: renamed from: com.smartdigimkt.m3.g$a$a$a, reason: collision with other inner class name */
            public class RunnableC0806a implements Runnable {
                public RunnableC0806a() {
                }

                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    a aVar = a.this;
                    g.this.b(aVar.X);
                }
            }

            public C0805a() {
            }

            @Override // com.smartdigimkt.c7.a
            public void a(boolean z) {
                if (z) {
                    com.smartdigimkt.l7.b.a().g(new RunnableC0806a());
                } else if (g.this.i != null) {
                    g.this.i.clickEndUI();
                }
            }
        }

        public a(com.smartdigimkt.v3.l lVar) {
            this.X = lVar;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            if (g.this.k.a().a()) {
                return;
            }
            g gVar = g.this;
            int iH = i.h(gVar.c, gVar.f);
            if (iH == 1) {
                g.this.m.a(g.this.m.c(), com.smartdigimkt.o3.e.HANDLE_SUCCESS_WITH_WEB_CLICK);
                com.smartdigimkt.o3.n nVarA = g.this.l.a();
                g gVar2 = g.this;
                com.smartdigimkt.i7.d.a(gVar2.c, gVar2.f, 1, nVarA.a() ? 1 : 2);
                return;
            }
            if (iH > 1) {
                g gVar3 = g.this;
                com.smartdigimkt.i7.d.a(gVar3.c, gVar3.f, iH, 0);
            }
            com.smartdigimkt.v3.l lVar = this.X;
            if (!lVar.m) {
                g gVar4 = g.this;
                if (gVar4.q && i.a(gVar4.c, gVar4.f.t, lVar, 1)) {
                    g gVar5 = g.this;
                    gVar5.r.openDataConfirmDialog(gVar5.e, gVar5.c, gVar5.f, new C0805a());
                    return;
                }
            }
            g.this.b(this.X);
        }
    }

    public class b implements com.smartdigimkt.c7.a {
        final /* synthetic */ com.smartdigimkt.o3.e a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                b bVar = b.this;
                g.this.a(bVar.a);
            }
        }

        public b(com.smartdigimkt.o3.e eVar) {
            this.a = eVar;
        }

        @Override // com.smartdigimkt.c7.a
        public void a(boolean z) {
            if (z) {
                com.smartdigimkt.l7.b.a().g(new a());
            } else if (g.this.i != null) {
                g.this.i.clickEndUI();
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Context contextK = com.smartdigimkt.m6.b.p().k();
            if (contextK != null) {
                Context applicationContext = contextK.getApplicationContext();
                try {
                    Toast.makeText(applicationContext.getApplicationContext(), com.smartdigimkt.n8.h.a(applicationContext, "myoffer_click_no_response", "string"), 0).show();
                } catch (Throwable unused) {
                }
            }
        }
    }

    public interface d {
        void clickCallback();

        void clickEndUI();

        void clickStartUI();

        void deeplinkCallback(boolean z);

        boolean openInternalWebView(String str, IOfferClickHandler iOfferClickHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(com.smartdigimkt.v3.l lVar) throws Throwable {
        com.smartdigimkt.o3.e eVar = com.smartdigimkt.o3.e.NO_HANDLE;
        if (this.f.t.R() != 2) {
            eVar = this.l.a().a() ? com.smartdigimkt.o3.e.HANDLE_SUCCESS : com.smartdigimkt.o3.e.HANDLE_FAIL;
        }
        com.smartdigimkt.o3.e eVar2 = com.smartdigimkt.o3.e.HANDLE_SUCCESS;
        if (eVar == eVar2 && this.f.t.R() == 1) {
            return;
        }
        if (lVar.m || !this.q || eVar == eVar2 || !i.a(this.c, this.f.t, lVar, 4)) {
            a(eVar);
        } else {
            this.r.openDataConfirmDialog(this.e, this.c, this.f, new b(eVar));
        }
    }

    public com.smartdigimkt.v6.a c() {
        return this.f;
    }

    public boolean d() {
        com.smartdigimkt.o3.b bVar = this.i;
        if (bVar != null) {
            return bVar.b();
        }
        return false;
    }

    public g(Context context, com.smartdigimkt.v6.a aVar, com.smartdigimkt.w6.f fVar, View view) {
        boolean z2 = false;
        this.q = false;
        this.c = fVar;
        this.f = aVar;
        this.e = context.getApplicationContext();
        this.c.N(aVar.f);
        this.g = new com.smartdigimkt.x4.e();
        this.h = new com.smartdigimkt.o3.k(fVar, aVar);
        this.i = new com.smartdigimkt.o3.b();
        a.C0825a c0825a = new a.C0825a();
        this.j = c0825a;
        c0825a.a = this.e;
        c0825a.b = this.c;
        c0825a.c = this.f;
        c0825a.d = this.h;
        c0825a.e = this.i;
        c0825a.f = this.g;
        this.k = new com.smartdigimkt.o3.h(c0825a);
        this.l = new com.smartdigimkt.o3.d(this.j);
        this.m = new com.smartdigimkt.o3.c(this.j);
        this.n = new com.smartdigimkt.o3.i(this.j);
        this.o = new o(this.j);
        this.p = new com.smartdigimkt.o3.g(this.j);
        if (view != null) {
            this.l.a(new WeakReference<>(view));
        }
        this.l.a(this.m);
        this.m.a(this.l);
        com.smartdigimkt.s6.c cVarB = com.smartdigimkt.m6.b.p().b();
        this.r = cVarB;
        if (cVarB != null && cVarB.a()) {
            z2 = true;
        }
        this.q = z2;
    }

    public void a(d dVar) {
        com.smartdigimkt.o3.b bVar = this.i;
        if (bVar != null) {
            bVar.a(dVar);
        }
    }

    public void a(com.smartdigimkt.v3.l lVar) {
        if (this.d || d()) {
            return;
        }
        com.smartdigimkt.o3.k kVar = this.h;
        if (kVar != null) {
            kVar.a(lVar);
        }
        com.smartdigimkt.o3.b bVar = this.i;
        if (bVar != null) {
            bVar.d();
        }
        if (lVar != null && lVar.i != null) {
            com.smartdigimkt.v3.a aVar = lVar.i;
            int i = aVar.n;
            int i2 = aVar.o;
        }
        com.smartdigimkt.l7.b.a().g(new a(lVar));
    }

    public com.smartdigimkt.w6.f b() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003a A[PHI: r3
  0x003a: PHI (r3v3 com.smartdigimkt.o3.n) = (r3v1 com.smartdigimkt.o3.n), (r3v4 com.smartdigimkt.o3.n), (r3v6 com.smartdigimkt.o3.n), (r3v8 com.smartdigimkt.o3.n) binds: [B:45:0x0093, B:36:0x006c, B:29:0x0053, B:20:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.smartdigimkt.o3.e r5) throws java.lang.Throwable {
        /*
            r4 = this;
            com.smartdigimkt.w6.f r0 = r4.c
            int r0 = r0.j()
            com.smartdigimkt.o3.c r1 = r4.m
            java.lang.String r1 = r1.c()
            r2 = 1
            r3 = 0
            if (r0 == r2) goto L83
            r2 = 2
            if (r0 == r2) goto L7c
            r2 = 3
            if (r0 == r2) goto L75
            r2 = 4
            if (r0 == r2) goto L5c
            r2 = 6
            if (r0 == r2) goto L43
            r2 = 7
            if (r0 == r2) goto L27
            com.smartdigimkt.o3.c r0 = r4.m
            com.smartdigimkt.o3.n r5 = r0.a(r1, r5)
            goto L9b
        L27:
            com.smartdigimkt.o3.e r0 = com.smartdigimkt.o3.e.HANDLE_SUCCESS
            if (r5 == r0) goto L31
            com.smartdigimkt.o3.g r0 = r4.p
            com.smartdigimkt.o3.n r3 = r0.a()
        L31:
            if (r3 == 0) goto L3c
            boolean r0 = r3.a()
            if (r0 != 0) goto L3a
            goto L3c
        L3a:
            r5 = r3
            goto L9b
        L3c:
            com.smartdigimkt.o3.c r0 = r4.m
            com.smartdigimkt.o3.n r5 = r0.a(r1, r5)
            goto L9b
        L43:
            com.smartdigimkt.o3.e r0 = com.smartdigimkt.o3.e.HANDLE_SUCCESS
            if (r5 == r0) goto L4d
            com.smartdigimkt.o3.o r0 = r4.o
            com.smartdigimkt.o3.n r3 = r0.a()
        L4d:
            if (r3 == 0) goto L55
            boolean r0 = r3.a()
            if (r0 != 0) goto L3a
        L55:
            com.smartdigimkt.o3.c r0 = r4.m
            com.smartdigimkt.o3.n r5 = r0.a(r1, r5)
            goto L9b
        L5c:
            com.smartdigimkt.o3.e r0 = com.smartdigimkt.o3.e.HANDLE_SUCCESS
            if (r5 == r0) goto L66
            com.smartdigimkt.o3.i r0 = r4.n
            com.smartdigimkt.o3.n r3 = r0.a()
        L66:
            if (r3 == 0) goto L6e
            boolean r0 = r3.a()
            if (r0 != 0) goto L3a
        L6e:
            com.smartdigimkt.o3.c r0 = r4.m
            com.smartdigimkt.o3.n r5 = r0.a(r1, r5)
            goto L9b
        L75:
            com.smartdigimkt.o3.c r0 = r4.m
            com.smartdigimkt.o3.n r5 = r0.a(r1, r5)
            goto L9b
        L7c:
            com.smartdigimkt.o3.c r0 = r4.m
            com.smartdigimkt.o3.n r5 = r0.a(r1, r5)
            goto L9b
        L83:
            com.smartdigimkt.o3.e r0 = com.smartdigimkt.o3.e.HANDLE_SUCCESS
            if (r5 == r0) goto L8d
            com.smartdigimkt.o3.i r0 = r4.n
            com.smartdigimkt.o3.n r3 = r0.a()
        L8d:
            if (r3 == 0) goto L95
            boolean r0 = r3.a()
            if (r0 != 0) goto L3a
        L95:
            com.smartdigimkt.o3.c r0 = r4.m
            com.smartdigimkt.o3.n r5 = r0.a(r1, r5)
        L9b:
            com.smartdigimkt.o3.b r0 = r4.i
            if (r0 == 0) goto La2
            r0.clickEndUI()
        La2:
            if (r5 == 0) goto Lb6
            boolean r5 = r5.a()
            if (r5 != 0) goto Lb6
            com.smartdigimkt.l7.b r5 = com.smartdigimkt.l7.b.a()
            com.smartdigimkt.m3.g$c r0 = new com.smartdigimkt.m3.g$c
            r0.<init>()
            r5.e(r0)
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.m3.g.a(com.smartdigimkt.o3.e):void");
    }

    public void a() {
        this.d = true;
        com.smartdigimkt.o3.b bVar = this.i;
        if (bVar != null) {
            bVar.a();
            this.i = null;
        }
        com.smartdigimkt.o3.d dVar = this.l;
        if (dVar != null) {
            dVar.destroy();
        }
    }
}
