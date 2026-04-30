package com.smartdigimkt.l4;

import com.smartdigimkt.n4.k;
import com.smartdigimkt.p4.f0;
import com.smartdigimkt.w3.m;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class h extends a {
    private final int m;
    private final long n;
    private final d o;
    private volatile int p;
    private volatile boolean q;
    private volatile boolean r;

    @Override // com.smartdigimkt.n4.t.c
    public final void b() {
        this.q = true;
    }

    @Override // com.smartdigimkt.n4.t.c
    public final void a() throws InterruptedException, IOException {
        k kVarA = this.a.a(this.p);
        try {
            com.smartdigimkt.n4.h hVar = this.h;
            com.smartdigimkt.b4.b bVar = new com.smartdigimkt.b4.b(hVar, kVarA.c, hVar.a(kVarA));
            if (this.p == 0) {
                b bVarG = g();
                bVarG.a(this.n);
                d dVar = this.o;
                long j = this.j;
                dVar.a(bVarG, j == -9223372036854775807L ? 0L : j - this.n);
            }
            try {
                com.smartdigimkt.b4.e eVar = this.o.X;
                int iA = 0;
                while (iA == 0 && !this.q) {
                    iA = eVar.a(bVar, (com.smartdigimkt.b4.j) null);
                }
                com.smartdigimkt.p4.a.b(iA != 1);
                this.p = (int) (bVar.d() - this.a.c);
                f0.a(this.h);
                this.r = true;
            } catch (Throwable th) {
                this.p = (int) (bVar.d() - this.a.c);
                throw th;
            }
        } catch (Throwable th2) {
            f0.a(this.h);
            throw th2;
        }
    }

    @Override // com.smartdigimkt.l4.c
    public final long c() {
        return this.p;
    }

    @Override // com.smartdigimkt.l4.i
    public long e() {
        return this.i + ((long) this.m);
    }

    @Override // com.smartdigimkt.l4.i
    public boolean f() {
        return this.r;
    }

    public h(com.smartdigimkt.n4.h hVar, k kVar, m mVar, int i, Object obj, long j, long j2, long j3, long j4, int i2, long j5, d dVar) {
        super(hVar, kVar, mVar, i, obj, j, j2, j3, j4);
        this.m = i2;
        this.n = j5;
        this.o = dVar;
    }
}
