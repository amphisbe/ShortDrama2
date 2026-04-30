package com.smartdigimkt.y4;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.m3.i;
import com.smartdigimkt.sdk.api.SDMAdConst;
import com.smartdigimkt.sdk.api.business.express.IExpressComponent;
import com.smartdigimkt.w6.l;
import com.smartdigimkt.z4.a;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class c {
    private g b;
    protected Context c;
    protected com.smartdigimkt.v6.a d;
    protected com.smartdigimkt.y4.d e;
    protected l f;
    protected com.smartdigimkt.f5.a g;
    private Map<String, Object> i;
    protected IExpressComponent j;
    protected com.smartdigimkt.a5.c k;
    private com.smartdigimkt.l8.f l;
    private com.smartdigimkt.y6.b m;
    private com.smartdigimkt.a7.a n;
    private final String a = "OwnBaseAd";
    private boolean h = false;
    private final AtomicBoolean o = new AtomicBoolean(false);

    public class a implements com.smartdigimkt.f5.c {
        final /* synthetic */ com.smartdigimkt.f5.c a;

        @Override // com.smartdigimkt.f5.c
        public void a() {
            c.this.d();
            com.smartdigimkt.f5.c cVar = this.a;
            if (cVar != null) {
                cVar.a();
            }
        }

        public a(com.smartdigimkt.f5.c cVar) {
            this.a = cVar;
        }

        @Override // com.smartdigimkt.f5.c
        public void b() {
            com.smartdigimkt.f5.c cVar = this.a;
            if (cVar != null) {
                cVar.b();
            }
        }

        @Override // com.smartdigimkt.f5.c
        public void a(com.smartdigimkt.v3.h hVar) {
            com.smartdigimkt.f5.c cVar = this.a;
            if (cVar != null) {
                cVar.a(hVar);
            }
        }
    }

    public class b implements f {
        final /* synthetic */ com.smartdigimkt.f5.c a;

        @Override // com.smartdigimkt.y4.c.f
        public void a() {
            this.a.a();
        }

        public b(com.smartdigimkt.f5.c cVar) {
            this.a = cVar;
        }

        @Override // com.smartdigimkt.y4.c.f
        public void a(com.smartdigimkt.v3.h hVar) {
            this.a.a(hVar);
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.y4.c$c, reason: collision with other inner class name */
    public class C0914c implements a.g {
        final /* synthetic */ f a;

        @Override // com.smartdigimkt.z4.a.g
        public void a(com.smartdigimkt.w6.d dVar) {
        }

        public C0914c(f fVar) {
            this.a = fVar;
        }

        @Override // com.smartdigimkt.z4.a.g
        public void a(com.smartdigimkt.a5.d dVar) {
            c.this.a(dVar);
        }

        @Override // com.smartdigimkt.z4.a.g
        public void a(com.smartdigimkt.w6.d dVar, com.smartdigimkt.a5.d dVar2) {
            f fVar = this.a;
            if (fVar != null) {
                fVar.a();
            }
        }

        @Override // com.smartdigimkt.z4.a.g
        public void a(com.smartdigimkt.w6.d dVar, com.smartdigimkt.v3.h hVar) {
            f fVar = this.a;
            if (fVar != null) {
                fVar.a(hVar);
            }
        }
    }

    public class d implements a.g {
        final /* synthetic */ String a;
        final /* synthetic */ com.smartdigimkt.f5.c b;

        @Override // com.smartdigimkt.z4.a.g
        public void a(com.smartdigimkt.a5.d dVar) {
        }

        public d(String str, com.smartdigimkt.f5.c cVar) {
            this.a = str;
            this.b = cVar;
        }

        @Override // com.smartdigimkt.z4.a.g
        public void a(com.smartdigimkt.w6.d dVar) {
            com.smartdigimkt.i7.b.b().a(this.a, System.currentTimeMillis());
            c.this.a(dVar);
            com.smartdigimkt.f5.c cVar = this.b;
            if (cVar != null) {
                cVar.b();
            }
            if (!TextUtils.isEmpty(dVar.H())) {
                com.smartdigimkt.j5.b.a().a(com.smartdigimkt.m6.b.p().k(), dVar.H());
            }
            if (TextUtils.isEmpty(dVar.C())) {
                return;
            }
            com.smartdigimkt.t3.a.a().a(com.smartdigimkt.m6.b.p().k(), dVar.C());
        }

        @Override // com.smartdigimkt.z4.a.g
        public void a(com.smartdigimkt.w6.d dVar, com.smartdigimkt.a5.d dVar2) {
            String str;
            c cVar = c.this;
            cVar.f = dVar;
            cVar.a(dVar2);
            c cVar2 = c.this;
            cVar2.k = cVar2.a(dVar, cVar2.d, dVar2);
            String str2 = "";
            com.smartdigimkt.m3.f.a(33, dVar, new com.smartdigimkt.v3.l(c.this.d, ""));
            com.smartdigimkt.i7.b.b().f(this.a, System.currentTimeMillis());
            if (!TextUtils.equals(String.valueOf(c.this.d.b), "0")) {
                str = str2;
            } else if (c.this.d.w || dVar2 != null) {
                str2 = "1";
                str = str2;
            } else {
                str = "0";
            }
            com.smartdigimkt.i7.d.a(dVar, c.this.d, str, com.smartdigimkt.i7.b.b().a(this.a), true, i.a(dVar, c.this.d));
            com.smartdigimkt.i7.b.b().b(this.a);
            c.this.h = true;
            com.smartdigimkt.f5.c cVar3 = this.b;
            if (cVar3 != null) {
                cVar3.a();
            }
        }

        @Override // com.smartdigimkt.z4.a.g
        public void a(com.smartdigimkt.w6.d dVar, com.smartdigimkt.v3.h hVar) {
            com.smartdigimkt.i7.b.b().f(this.a, System.currentTimeMillis());
            String str = "0";
            if (TextUtils.equals(String.valueOf(c.this.d.b), "0")) {
                if (c.this.d.w) {
                    str = "1";
                }
            } else {
                str = "";
            }
            com.smartdigimkt.i7.d.a(dVar, c.this.d, str, com.smartdigimkt.i7.b.b().a(this.a), false, i.a(dVar, c.this.d));
            com.smartdigimkt.i7.b.b().b(this.a);
            c.this.a((com.smartdigimkt.w6.f) dVar, hVar, this.b, true);
        }
    }

    public interface f {
        void a();

        void a(com.smartdigimkt.v3.h hVar);
    }

    public enum g {
        ADX_OFFER_REQUEST_TYPE
    }

    public class h {
        public static final int b = 1;
        public static final int c = 2;
        public static final int d = 3;
        public static final int e = 4;
        public static final int f = 5;
        public static final int g = 6;

        public h() {
        }
    }

    private void b(com.smartdigimkt.f5.c cVar) {
        try {
            com.smartdigimkt.v6.a aVar = this.d;
            if (aVar != null && !TextUtils.isEmpty(aVar.a) && !TextUtils.isEmpty(this.d.i)) {
                String strA = com.smartdigimkt.i7.b.b().a(this.d);
                com.smartdigimkt.i7.b.b().g(strA, System.currentTimeMillis());
                com.smartdigimkt.z4.a.a(this.c).a(this.d, this.m, this.e, new d(strA, cVar));
                return;
            }
            if (cVar != null) {
                cVar.a(com.smartdigimkt.v3.i.a("30001", "bidid、placementid can not be null!"));
            }
        } catch (Throwable th) {
            th.printStackTrace();
            if (cVar != null) {
                cVar.a(com.smartdigimkt.v3.i.a("-9999", th.getMessage()));
            }
        }
    }

    public boolean a(int i) {
        return i == -1;
    }

    public static /* synthetic */ class e {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[g.values().length];
            a = iArr;
            try {
                iArr[g.ADX_OFFER_REQUEST_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        Map<String, Object> map = this.i;
        if (map != null) {
            map.put("cached_ad_material_type", Integer.valueOf(j()));
            if (this.f == null || f() == null || !f().f0()) {
                return;
            }
            this.i.put("sdm_ad_title", this.f.g0());
            this.i.put("sdm_ad_desc", this.f.r());
            this.i.put("sdm_ad_image_url", this.f.N0());
            this.i.put("sdm_ad_video_url", this.f.k0());
            this.i.put("sdm_ad_click_url", this.f.k());
            this.i.put("sdm_ad_package_name", this.f.X());
        }
    }

    public void c() {
        com.smartdigimkt.a5.c cVar = this.k;
        if (cVar != null) {
            cVar.destroy();
        }
    }

    public Map<String, Object> e() {
        return this.i;
    }

    public com.smartdigimkt.a7.a f() {
        return this.n;
    }

    public com.smartdigimkt.w6.f g() {
        return this.f;
    }

    public com.smartdigimkt.v6.a h() {
        return this.d;
    }

    public com.smartdigimkt.y6.b i() {
        return this.m;
    }

    public int j() {
        return i.a(this.f, this.d);
    }

    public int k() {
        if (e.a[this.b.ordinal()] != 1) {
            return 3;
        }
        if (this.f == null) {
            this.f = com.smartdigimkt.z4.a.a(this.c).a(this.d);
        }
        l lVar = this.f;
        if (lVar == null) {
            return 0;
        }
        if (lVar.U0()) {
            return 1;
        }
        if (this.k == null) {
            this.k = a(this.f, this.d, null);
        }
        if (this.o.get()) {
            return 2;
        }
        if (this.h) {
            return -1;
        }
        com.smartdigimkt.a5.c cVar = this.k;
        if (cVar == null || !cVar.isAdReady()) {
            return 3;
        }
        this.h = true;
        return -1;
    }

    public com.smartdigimkt.l8.f l() {
        return this.l;
    }

    public boolean n() {
        l lVar = this.f;
        return lVar != null ? lVar.U0() : System.currentTimeMillis() >= this.d.p;
    }

    public void o() {
        com.smartdigimkt.y6.b bVar;
        if (!this.o.compareAndSet(false, true) || (bVar = this.m) == null || TextUtils.isEmpty(bVar.e)) {
            return;
        }
        com.smartdigimkt.p6.b.b().c(com.smartdigimkt.m6.b.p().k(), this.m.e);
    }

    public c(Context context, g gVar, com.smartdigimkt.v6.a aVar, com.smartdigimkt.l8.f fVar) {
        this.c = context.getApplicationContext();
        this.b = gVar;
        this.d = aVar;
        this.l = fVar;
        if (fVar != null) {
            this.m = fVar.D();
        }
    }

    public boolean m() {
        return a(k());
    }

    public void a(com.smartdigimkt.y4.d dVar) {
        this.e = dVar;
    }

    public void a(com.smartdigimkt.f5.a aVar) {
        com.smartdigimkt.f5.g gVar = new com.smartdigimkt.f5.g(this, aVar);
        this.g = gVar;
        com.smartdigimkt.a5.c cVar = this.k;
        if (cVar != null) {
            cVar.a(gVar);
        }
    }

    public boolean b() {
        com.smartdigimkt.w6.g gVar;
        com.smartdigimkt.v6.a aVar = this.d;
        return aVar == null || (gVar = aVar.t) == null || gVar.X() <= 0;
    }

    public void a(com.smartdigimkt.a7.a aVar) {
        this.n = aVar;
    }

    public void a(com.smartdigimkt.f5.c cVar) {
        a aVar = new a(cVar);
        Map<String, Object> map = this.i;
        int iA = 0;
        if (map != null && !map.isEmpty()) {
            iA = com.smartdigimkt.n8.h.a(this.i, SDMAdConst.EXTRA_PARAMS.E_L_PARAMS, 0);
        }
        if (iA != 1) {
            b(aVar);
        } else {
            a(new b(aVar));
        }
    }

    public void a() {
        a((f) null);
    }

    public void a(f fVar) {
        boolean zM = m();
        com.smartdigimkt.e5.a.a(this.d, this.f, this.e);
        if (zM) {
            if (fVar != null) {
                fVar.a();
            }
        } else if (this.d != null) {
            com.smartdigimkt.z4.a.a(this.c).a(this.f, this.d, this.e, new C0914c(fVar));
        }
    }

    public String a(l lVar) {
        return this.d.a + this.d.e + this.d.j + lVar.L() + System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.smartdigimkt.a5.d dVar) {
        if (dVar == null || !(dVar instanceof com.smartdigimkt.c5.b)) {
            return;
        }
        this.j = com.smartdigimkt.c5.a.b() ? com.smartdigimkt.c5.a.a().createExpressComponent(this.c, this.d, this.f, (com.smartdigimkt.c5.b) dVar) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v3.h hVar, com.smartdigimkt.f5.c cVar, boolean z) {
        if (fVar != null) {
            com.smartdigimkt.m3.f.a(34, fVar, new com.smartdigimkt.v3.l(this.d, ""));
        }
        if (z) {
            try {
                com.smartdigimkt.p6.b.b().c(com.smartdigimkt.m6.b.p().k(), this.d.i);
            } catch (Throwable unused) {
            }
        }
        if (cVar != null) {
            cVar.a(hVar);
        }
    }

    public void a(com.smartdigimkt.w6.d dVar) {
        if (dVar.X0() == 1) {
            com.smartdigimkt.p6.d.b().a();
            if (com.smartdigimkt.n8.h.b(this.c, dVar.X())) {
                dVar.K0();
                dVar.X();
                com.smartdigimkt.p6.d.b().a(dVar);
            } else {
                dVar.K0();
                dVar.X();
                com.smartdigimkt.p6.d.b().b(dVar);
            }
        }
    }

    public void a(Map<String, Object> map) {
        this.i = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.smartdigimkt.a5.c a(l lVar, com.smartdigimkt.v6.a aVar, com.smartdigimkt.a5.d dVar) {
        if (!TextUtils.isEmpty(((com.smartdigimkt.w6.d) this.f).W0())) {
            IExpressComponent iExpressComponent = this.j;
            if (iExpressComponent != null) {
                return new com.smartdigimkt.a5.b(iExpressComponent);
            }
            return null;
        }
        return new com.smartdigimkt.a5.a(lVar, aVar);
    }
}
