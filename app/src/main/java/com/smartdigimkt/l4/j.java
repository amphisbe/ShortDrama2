package com.smartdigimkt.l4;

import com.smartdigimkt.n4.k;
import com.smartdigimkt.p4.f0;
import com.smartdigimkt.w3.m;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class j extends a {
    private final int m;
    private final m n;
    private volatile int o;
    private volatile boolean p;

    @Override // com.smartdigimkt.n4.t.c
    public void b() {
    }

    @Override // com.smartdigimkt.n4.t.c
    public void a() throws InterruptedException, IOException {
        try {
            long jA = this.h.a(this.a.a(this.o));
            if (jA != -1) {
                jA += (long) this.o;
            }
            com.smartdigimkt.b4.b bVar = new com.smartdigimkt.b4.b(this.h, this.o, jA);
            b bVarG = g();
            bVarG.a(0L);
            com.smartdigimkt.b4.m mVarA = bVarG.a(0, this.m);
            mVarA.a(this.n);
            for (int iA = 0; iA != -1; iA = mVarA.a(bVar, Integer.MAX_VALUE, true)) {
                this.o += iA;
            }
            mVarA.a(this.f, 1, this.o, 0, null);
            f0.a(this.h);
            this.p = true;
        } catch (Throwable th) {
            f0.a(this.h);
            throw th;
        }
    }

    @Override // com.smartdigimkt.l4.c
    public long c() {
        return this.o;
    }

    @Override // com.smartdigimkt.l4.i
    public boolean f() {
        return this.p;
    }

    public j(com.smartdigimkt.n4.h hVar, k kVar, m mVar, int i, Object obj, long j, long j2, long j3, int i2, m mVar2) {
        super(hVar, kVar, mVar, i, obj, j, j2, -9223372036854775807L, j3);
        this.m = i2;
        this.n = mVar2;
    }
}
