package com.smartdigimkt.k4;

import com.smartdigimkt.j4.p;
import com.smartdigimkt.w3.e0;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
final class d extends p {
    private final a c;

    @Override // com.smartdigimkt.j4.p, com.smartdigimkt.w3.e0
    public e0.b a(int i, e0.b bVar, boolean z) {
        this.b.a(i, bVar, z);
        bVar.a(bVar.a, bVar.b, bVar.c, bVar.d, bVar.f(), this.c);
        return bVar;
    }

    public d(e0 e0Var, a aVar) {
        boolean z;
        super(e0Var);
        if (e0Var.a() == 1) {
            z = true;
        } else {
            z = false;
        }
        com.smartdigimkt.p4.a.b(z);
        com.smartdigimkt.p4.a.b(e0Var.b() == 1);
        this.c = aVar;
    }

    @Override // com.smartdigimkt.j4.p, com.smartdigimkt.w3.e0
    public e0.c a(int i, e0.c cVar, boolean z, long j) {
        e0.c cVarA = super.a(i, cVar, z, j);
        if (cVarA.i == -9223372036854775807L) {
            cVarA.i = this.c.e;
        }
        return cVarA;
    }
}
