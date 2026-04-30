package com.smartdigimkt.r3;

import android.text.TextUtils;
import com.smartdigimkt.g7.a;
import com.smartdigimkt.v3.i;
import com.smartdigimkt.v3.l;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class g {
    private String b;
    private String c;
    private String d;
    private int e;
    private com.smartdigimkt.w6.f f;
    private com.smartdigimkt.w6.g g;
    private com.smartdigimkt.v6.a h;
    private com.smartdigimkt.g7.a i;
    long j;
    String k;
    a.C0762a l;
    final String a = g.class.getSimpleName();
    private long m = 0;

    public class a extends a.b {
        final /* synthetic */ com.smartdigimkt.w6.f a;
        final /* synthetic */ com.smartdigimkt.v6.a b;

        @Override // com.smartdigimkt.g7.a.b
        public boolean a(int i, long j, long j2) {
            if (i < g.this.g.F0()) {
                return false;
            }
            if (g.this.l != null) {
                com.smartdigimkt.i7.d.a(this.a, this.b, true, "", j2, j, System.currentTimeMillis() - g.this.m, g.this.l.d(), g.this.l.a(), g.this.l.b());
            } else {
                com.smartdigimkt.i7.d.a(this.a, this.b, j2, j, System.currentTimeMillis() - g.this.m);
            }
            e.a().a(g.this.b, i);
            return true;
        }

        public a(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar) {
            this.a = fVar;
            this.b = aVar;
        }

        @Override // com.smartdigimkt.g7.a.b
        public void a(String str, String str2) {
            com.smartdigimkt.i7.d.a(this.a, this.b, str2);
        }

        @Override // com.smartdigimkt.g7.a.b
        public void a(a.C0762a c0762a) {
            if (c0762a != null) {
                g gVar = g.this;
                gVar.l = c0762a;
                long j = gVar.j;
                if (j <= 0 || j != c0762a.c()) {
                    return;
                }
                String str = g.this.a;
                String unused = g.this.d;
                String unused2 = g.this.b;
                c0762a.d();
                c0762a.b();
                g.this.g.k0(g.this.l.b());
            }
        }
    }

    public class b extends a.c {
        final /* synthetic */ com.smartdigimkt.w6.f a;

        @Override // com.smartdigimkt.g7.a.c
        public void a(long j, long j2, long j3, long j4, long j5) {
            com.smartdigimkt.m3.f.a(30, this.a, new l("", "", ""));
        }

        public b(com.smartdigimkt.w6.f fVar) {
            this.a = fVar;
        }

        @Override // com.smartdigimkt.g7.a.c
        public void a(String str, String str2, long j, long j2, long j3, long j4) {
            e.a().a(g.this.b, i.a(str, str2));
        }
    }

    public void a() {
        this.m = System.currentTimeMillis();
        this.i.n();
    }

    public g(String str, com.smartdigimkt.w6.f fVar, com.smartdigimkt.w6.g gVar, com.smartdigimkt.v6.a aVar) {
        this.k = "";
        this.b = fVar.k0();
        this.f = fVar;
        this.g = gVar;
        this.h = aVar;
        this.c = str;
        this.d = fVar.L();
        this.e = fVar.O();
        if (fVar instanceof com.smartdigimkt.w6.l) {
            this.k = ((com.smartdigimkt.w6.l) fVar).I0();
        }
        this.i = com.smartdigimkt.g7.c.a().a(this.b);
        this.j = 0L;
        if (TextUtils.equals(String.valueOf(gVar.Z()), "4") && gVar.E1() != 1 && gVar.F0() > 0) {
            this.j = gVar.z1();
        }
        this.i.a(new com.smartdigimkt.g7.b(this.g.F0(), this.g.K1(), this.j));
        this.i.a(new a(fVar, aVar));
        this.i.a(new b(fVar));
    }
}
