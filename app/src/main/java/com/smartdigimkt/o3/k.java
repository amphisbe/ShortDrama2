package com.smartdigimkt.o3;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class k {
    private com.smartdigimkt.w6.f b;
    private com.smartdigimkt.v6.a c;
    private com.smartdigimkt.v3.l d;
    private boolean e;
    private final String a = k.class.getSimpleName();
    private boolean f = false;
    private boolean g = false;

    public void a(com.smartdigimkt.v3.l lVar) {
        this.d = lVar;
    }

    public synchronized void b() {
        if (this.d == null) {
            return;
        }
        if (this.e || !this.f) {
            this.f = true;
            com.smartdigimkt.w6.f fVar = this.b;
            if (fVar == null || !(fVar instanceof com.smartdigimkt.w6.l) || !((com.smartdigimkt.w6.l) fVar).U0() || this.b.i() == null || this.b.i().A() == 2) {
                com.smartdigimkt.m3.f.a(9, this.b, this.d);
            }
        }
    }

    public synchronized void c() {
        if (this.e || !this.g) {
            this.g = true;
            com.smartdigimkt.w6.f fVar = this.b;
            if (fVar == null || !(fVar instanceof com.smartdigimkt.w6.l) || !((com.smartdigimkt.w6.l) fVar).U0() || this.b.i() == null || this.b.i().A() == 2) {
                com.smartdigimkt.m3.f.a(24, this.b, this.d);
            }
        }
    }

    public com.smartdigimkt.v3.l a() {
        return this.d;
    }

    public k(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar) {
        com.smartdigimkt.w6.g gVar;
        this.b = fVar;
        this.c = aVar;
        this.e = false;
        if (aVar != null && (gVar = aVar.t) != null) {
            this.e = gVar.C() != 2;
        }
    }
}
