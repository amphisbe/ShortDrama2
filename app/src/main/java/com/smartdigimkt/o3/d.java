package com.smartdigimkt.o3;

import android.text.TextUtils;
import android.view.View;
import com.smartdigimkt.o3.a;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class d extends com.smartdigimkt.o3.a {
    private com.smartdigimkt.k7.c h;
    private long i;
    WeakReference<View> j;
    private final long k;
    private c l;

    public class a implements com.smartdigimkt.n3.b {
        public a() {
        }

        @Override // com.smartdigimkt.n3.b
        public void a(long j) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            d dVar = d.this;
            com.smartdigimkt.v6.a aVar = dVar.d;
            com.smartdigimkt.i7.d.a(aVar, aVar.b, dVar.c, j, jCurrentTimeMillis);
        }
    }

    public class b implements com.smartdigimkt.n3.c {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;

        public class a extends com.smartdigimkt.k7.a {
            @Override // com.smartdigimkt.k7.a, com.smartdigimkt.k7.b
            public int getImpressionMinPercentageViewed() {
                return 50;
            }

            public a() {
            }

            @Override // com.smartdigimkt.k7.a, com.smartdigimkt.k7.b
            public void recordImpression(View view) throws Throwable {
                if (!TextUtils.isEmpty(b.this.a)) {
                    b bVar = b.this;
                    if (!bVar.b.equals(bVar.a)) {
                        b bVar2 = b.this;
                        int i = bVar2.c;
                        if (i != 2 && i != 3) {
                            String str = d.this.a;
                            b bVar3 = b.this;
                            int i2 = bVar3.c;
                            d dVar = d.this;
                            com.smartdigimkt.i7.d.a(dVar.d, dVar.c, bVar3.b, bVar3.a, 2);
                            return;
                        }
                        if (System.currentTimeMillis() - d.this.i > 5000) {
                            String str2 = d.this.a;
                            return;
                        }
                        b bVar4 = b.this;
                        d dVar2 = d.this;
                        com.smartdigimkt.i7.d.a(dVar2.d, dVar2.c, bVar4.b, bVar4.a, 0);
                        if (d.this.d.t.O() != 1) {
                            String str3 = d.this.a;
                            return;
                        } else {
                            if (d.this.l != null) {
                                d.this.l.a(d.this.l.c(), e.HANDLE_DEEPLINK_REFUSE);
                                return;
                            }
                            return;
                        }
                    }
                }
                b bVar5 = b.this;
                d dVar3 = d.this;
                String str4 = dVar3.a;
                com.smartdigimkt.i7.d.a(dVar3.d, dVar3.c, bVar5.b, bVar5.a, 1);
            }
        }

        public b(String str, String str2, int i) {
            this.a = str;
            this.b = str2;
            this.c = i;
        }

        @Override // com.smartdigimkt.n3.c
        public void a(boolean z) {
            String str = d.this.a;
            if (!z) {
                d dVar = d.this;
                com.smartdigimkt.i7.d.a(dVar.d, dVar.c, this.b, this.a, 3);
                return;
            }
            WeakReference<View> weakReference = d.this.j;
            View view = weakReference != null ? weakReference.get() : null;
            if (view == null) {
                String str2 = d.this.a;
                return;
            }
            if (d.this.h != null) {
                d.this.h.b();
                d.this.h = null;
            }
            a aVar = new a();
            com.smartdigimkt.w6.f fVar = d.this.c;
            d.this.h = new com.smartdigimkt.k7.c((fVar == null || fVar.i() == null) ? 1 : d.this.c.i().M1(), view.getContext(), 0);
            d.this.h.a(view, aVar);
        }
    }

    public d(a.C0825a c0825a) {
        super(c0825a);
        this.i = 0L;
        this.k = 5000L;
    }

    public void a(WeakReference<View> weakReference) {
        this.j = weakReference;
    }

    @Override // com.smartdigimkt.o3.a, com.smartdigimkt.o3.m
    public void destroy() {
        super.destroy();
        com.smartdigimkt.k7.c cVar = this.h;
        if (cVar != null) {
            cVar.b();
            this.h = null;
        }
    }

    public void a(c cVar) {
        this.l = cVar;
    }

    @Override // com.smartdigimkt.o3.a, com.smartdigimkt.o3.m
    public n a() {
        k kVar;
        n nVarA;
        k kVar2 = this.e;
        if (kVar2 == null) {
            return n.a(false, "DeeplinkClickAction empty mOfferClickReportNotify");
        }
        com.smartdigimkt.v3.l lVarA = kVar2.a();
        if (lVarA == null) {
            return n.a(false, "DeeplinkClickAction empty mOfferClickReportNotify");
        }
        lVarA.k = new com.smartdigimkt.v3.b();
        com.smartdigimkt.v3.g gVarB = b();
        lVarA.k.a = gVarB != null ? gVarB.c : "";
        com.smartdigimkt.m3.f.a(23, this.c, lVarA);
        if (!TextUtils.isEmpty(this.c.X()) && this.c.j() == 1 && (nVarA = a(lVarA)) != null) {
            return nVarA;
        }
        if (!TextUtils.isEmpty(this.c.q())) {
            String strQ = this.c.q();
            String str = this.d.f;
            String strReplaceAll = strQ.replaceAll("\\{req_id\\}", str != null ? str : "");
            com.smartdigimkt.o6.a.b().a(this.c);
            com.smartdigimkt.m3.e eVarA = com.smartdigimkt.q3.d.a(this.b, strReplaceAll, this.c, this.d);
            int iA = eVarA.a();
            if (iA == 0) {
                lVarA.k.b = 1;
            } else if (iA != 1) {
                lVarA.k.b = 3;
            } else {
                lVarA.k.b = 2;
            }
            if (eVarA.a() == 0) {
                if (this.c.j() == 1) {
                    com.smartdigimkt.m3.f.a(this.b, this.c);
                }
                boolean z = this.c.i() == null || this.c.i().G1() != 1;
                k kVar3 = this.e;
                if (kVar3 != null) {
                    kVar3.b();
                }
                new f(this.c, this.d, strReplaceAll, lVarA, this.e).b();
                com.smartdigimkt.i7.d.a(this.d, this.c, strReplaceAll, "1", 0, 0, eVarA.b());
                com.smartdigimkt.o3.b bVar = this.f;
                if (bVar != null) {
                    bVar.clickStartUI();
                    this.f.clickCallback();
                    this.f.deeplinkCallback(true);
                    this.f.clickEndUI();
                }
                com.smartdigimkt.k3.c.d().a(new a());
                if (z && (kVar = this.e) != null) {
                    kVar.c();
                }
                if (com.smartdigimkt.m3.i.h(this.c, this.d) != 1) {
                    a(lVarA, strReplaceAll);
                }
                return n.a(true, "DeeplinkClickAction execute success");
            }
            com.smartdigimkt.o6.a.b().b(this.c);
            if (eVarA.a() == 1) {
                com.smartdigimkt.m3.f.a(29, this.c, lVarA);
            } else {
                com.smartdigimkt.m3.f.a(28, this.c, lVarA);
            }
            com.smartdigimkt.i7.d.a(this.d, this.c, strReplaceAll, "0", 0, eVarA.a(), eVarA.b());
        }
        return n.a(false, "DeeplinkClickAction execute fail");
    }

    private void a(com.smartdigimkt.v3.l lVar, String str) {
        String strK = this.c.k();
        int iJ = this.c.j();
        this.i = System.currentTimeMillis();
        com.smartdigimkt.k3.c.d().a(new b(strK, str, iJ));
    }
}
