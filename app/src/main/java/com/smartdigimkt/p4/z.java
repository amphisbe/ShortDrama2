package com.smartdigimkt.p4;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class z implements n {
    private final c X;
    private boolean Y;
    private long Z;
    private long e0;
    private com.smartdigimkt.w3.v f0 = com.smartdigimkt.w3.v.e;

    public void a() {
        if (this.Y) {
            return;
        }
        this.e0 = this.X.b();
        this.Y = true;
    }

    @Override // com.smartdigimkt.p4.n
    public com.smartdigimkt.w3.v b() {
        return this.f0;
    }

    public void c() {
        if (this.Y) {
            a(n());
            this.Y = false;
        }
    }

    @Override // com.smartdigimkt.p4.n
    public long n() {
        long j = this.Z;
        if (!this.Y) {
            return j;
        }
        long jB = this.X.b() - this.e0;
        com.smartdigimkt.w3.v vVar = this.f0;
        return j + (vVar.a == 1.0f ? com.smartdigimkt.w3.b.a(jB) : vVar.a(jB));
    }

    public z(c cVar) {
        this.X = cVar;
    }

    public void a(long j) {
        this.Z = j;
        if (this.Y) {
            this.e0 = this.X.b();
        }
    }

    @Override // com.smartdigimkt.p4.n
    public com.smartdigimkt.w3.v a(com.smartdigimkt.w3.v vVar) {
        if (this.Y) {
            a(n());
        }
        this.f0 = vVar;
        return vVar;
    }
}
