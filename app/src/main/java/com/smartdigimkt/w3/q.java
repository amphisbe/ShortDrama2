package com.smartdigimkt.w3;

import com.smartdigimkt.j4.f0;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class q {
    private static final String p = "MediaPeriodHolder";
    public final com.smartdigimkt.j4.r a;
    public final Object b;
    public final com.smartdigimkt.j4.y[] c;
    public final boolean[] d;
    public long e;
    public boolean f;
    public boolean g;
    public r h;
    public q i;
    public f0 j;
    public com.smartdigimkt.m4.i k;
    private final z[] l;
    private final com.smartdigimkt.m4.h m;
    private final com.smartdigimkt.j4.s n;
    private com.smartdigimkt.m4.i o;

    public long a() {
        return this.h.e;
    }

    public long b() {
        if (this.f) {
            return this.a.b();
        }
        return 0L;
    }

    public long c(long j) {
        return j - c();
    }

    public long d(long j) {
        return j + c();
    }

    public void e() {
        c((com.smartdigimkt.m4.i) null);
        try {
            if (this.h.c != Long.MIN_VALUE) {
                this.n.a(((com.smartdigimkt.j4.d) this.a).X);
            } else {
                this.n.a(this.a);
            }
        } catch (RuntimeException unused) {
        }
    }

    public long a(boolean z) {
        if (!this.f) {
            return this.h.b;
        }
        long jC = this.a.c();
        return (jC == Long.MIN_VALUE && z) ? this.h.e : jC;
    }

    public void b(long j) {
        if (this.f) {
            this.a.b(c(j));
        }
    }

    public long c() {
        return this.e;
    }

    public boolean d() {
        if (this.f) {
            return !this.g || this.a.c() == Long.MIN_VALUE;
        }
        return false;
    }

    public q(z[] zVarArr, long j, com.smartdigimkt.m4.h hVar, com.smartdigimkt.n4.b bVar, com.smartdigimkt.j4.s sVar, Object obj, r rVar) {
        this.l = zVarArr;
        this.e = j - rVar.b;
        this.m = hVar;
        this.n = sVar;
        this.b = com.smartdigimkt.p4.a.a(obj);
        this.h = rVar;
        this.c = new com.smartdigimkt.j4.y[zVarArr.length];
        this.d = new boolean[zVarArr.length];
        com.smartdigimkt.j4.r rVarA = sVar.a(rVar.a, bVar);
        long j2 = rVar.c;
        this.a = j2 != Long.MIN_VALUE ? new com.smartdigimkt.j4.d(rVarA, true, 0L, j2) : rVarA;
    }

    private void c(com.smartdigimkt.m4.i iVar) {
        com.smartdigimkt.m4.i iVar2 = this.o;
        if (iVar2 != null) {
            a(iVar2);
        }
        this.o = iVar;
        if (iVar != null) {
            b(iVar);
        }
    }

    public boolean b(float f) throws g {
        com.smartdigimkt.m4.i iVarA = this.m.a(this.l, this.j);
        if (iVarA.a(this.o)) {
            return false;
        }
        this.k = iVarA;
        for (com.smartdigimkt.m4.f fVar : iVarA.c.a()) {
            if (fVar != null) {
                fVar.a(f);
            }
        }
        return true;
    }

    public void a(float f) throws g {
        this.f = true;
        this.j = this.a.f();
        b(f);
        long jA = a(this.h.b, false);
        long j = this.e;
        r rVar = this.h;
        this.e = j + (rVar.b - jA);
        this.h = rVar.a(jA);
    }

    private void b(com.smartdigimkt.m4.i iVar) {
        for (int i = 0; i < iVar.a; i++) {
            boolean zA = iVar.a(i);
            com.smartdigimkt.m4.f fVarA = iVar.c.a(i);
            if (zA && fVarA != null) {
                fVarA.d();
            }
        }
    }

    public void a(long j) {
        this.a.a(c(j));
    }

    private void b(com.smartdigimkt.j4.y[] yVarArr) {
        int i = 0;
        while (true) {
            z[] zVarArr = this.l;
            if (i >= zVarArr.length) {
                return;
            }
            if (zVarArr[i].e() == 5) {
                yVarArr[i] = null;
            }
            i++;
        }
    }

    public long a(long j, boolean z) {
        return a(j, z, new boolean[this.l.length]);
    }

    public long a(long j, boolean z, boolean[] zArr) {
        int i = 0;
        while (true) {
            com.smartdigimkt.m4.i iVar = this.k;
            boolean z2 = true;
            if (i >= iVar.a) {
                break;
            }
            boolean[] zArr2 = this.d;
            if (z || !iVar.a(this.o, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        b(this.c);
        c(this.k);
        com.smartdigimkt.m4.g gVar = this.k.c;
        long jA = this.a.a(gVar.a(), this.d, this.c, zArr, j);
        a(this.c);
        this.g = false;
        int i2 = 0;
        while (true) {
            com.smartdigimkt.j4.y[] yVarArr = this.c;
            if (i2 >= yVarArr.length) {
                return jA;
            }
            if (yVarArr[i2] != null) {
                com.smartdigimkt.p4.a.b(this.k.a(i2));
                if (this.l[i2].e() != 5) {
                    this.g = true;
                }
            } else {
                com.smartdigimkt.p4.a.b(gVar.a(i2) == null);
            }
            i2++;
        }
    }

    private void a(com.smartdigimkt.m4.i iVar) {
        for (int i = 0; i < iVar.a; i++) {
            boolean zA = iVar.a(i);
            com.smartdigimkt.m4.f fVarA = iVar.c.a(i);
            if (zA && fVarA != null) {
                fVarA.c();
            }
        }
    }

    private void a(com.smartdigimkt.j4.y[] yVarArr) {
        int i = 0;
        while (true) {
            z[] zVarArr = this.l;
            if (i >= zVarArr.length) {
                return;
            }
            if (zVarArr[i].e() == 5 && this.k.a(i)) {
                yVarArr[i] = new com.smartdigimkt.j4.m();
            }
            i++;
        }
    }
}
