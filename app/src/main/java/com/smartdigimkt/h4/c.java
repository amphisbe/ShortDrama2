package com.smartdigimkt.h4;

import com.smartdigimkt.e4.a;
import com.smartdigimkt.p4.c0;
import com.smartdigimkt.p4.r;
import com.smartdigimkt.p4.s;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class c implements com.smartdigimkt.e4.b {
    private static final int d = 0;
    private static final int e = 4;
    private static final int f = 5;
    private static final int g = 6;
    private static final int h = 255;
    private final s a = new s();
    private final r b = new r();
    private c0 c;

    @Override // com.smartdigimkt.e4.b
    public com.smartdigimkt.e4.a a(com.smartdigimkt.e4.e eVar) throws com.smartdigimkt.e4.c {
        c0 c0Var = this.c;
        if (c0Var == null || eVar.i != c0Var.c()) {
            c0 c0Var2 = new c0(eVar.d);
            this.c = c0Var2;
            c0Var2.a(eVar.d - eVar.i);
        }
        ByteBuffer byteBuffer = eVar.c;
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.a.a(bArrArray, iLimit);
        this.b.a(bArrArray, iLimit);
        this.b.c(39);
        long jA = (((long) this.b.a(1)) << 32) | ((long) this.b.a(32));
        this.b.c(20);
        int iA = this.b.a(12);
        int iA2 = this.b.a(8);
        this.a.f(14);
        a.b bVarA = iA2 != 0 ? iA2 != 255 ? iA2 != 4 ? iA2 != 5 ? iA2 != 6 ? null : g.a(this.a, jA, this.c) : d.a(this.a, jA, this.c) : f.a(this.a) : a.a(this.a, iA, jA) : new e();
        return bVarA == null ? new com.smartdigimkt.e4.a(new a.b[0]) : new com.smartdigimkt.e4.a(bVarA);
    }
}
