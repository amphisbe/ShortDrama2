package com.smartdigimkt.w3;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class a implements y, z {
    private final int X;
    private a0 Y;
    private int Z;
    private int e0;
    private com.smartdigimkt.j4.y f0;
    private m[] g0;
    private long h0;
    private boolean i0 = true;
    private boolean j0;

    @Override // com.smartdigimkt.w3.x.b
    public void a(int i, Object obj) throws g {
    }

    public int g() throws g {
        return 0;
    }

    @Override // com.smartdigimkt.w3.y
    public final void i() {
        this.j0 = true;
    }

    @Override // com.smartdigimkt.w3.y
    public com.smartdigimkt.p4.n l() {
        return null;
    }

    @Override // com.smartdigimkt.w3.y
    public final z m() {
        return this;
    }

    public void s() {
    }

    public void t() throws g {
    }

    public void u() throws g {
    }

    public void a(long j, boolean z) throws g {
    }

    public int b(long j) {
        return this.f0.d(j - this.h0);
    }

    @Override // com.smartdigimkt.w3.y
    public final void c() {
        com.smartdigimkt.p4.a.b(this.e0 == 1);
        this.e0 = 0;
        this.f0 = null;
        this.g0 = null;
        this.j0 = false;
        s();
    }

    @Override // com.smartdigimkt.w3.y
    public final int d() {
        return this.e0;
    }

    @Override // com.smartdigimkt.w3.y, com.smartdigimkt.w3.z
    public final int e() {
        return this.X;
    }

    @Override // com.smartdigimkt.w3.y
    public final boolean f() {
        return this.i0;
    }

    @Override // com.smartdigimkt.w3.y
    public final com.smartdigimkt.j4.y h() {
        return this.f0;
    }

    @Override // com.smartdigimkt.w3.y
    public final void j() throws IOException {
        this.f0.a();
    }

    @Override // com.smartdigimkt.w3.y
    public final boolean k() {
        return this.j0;
    }

    public final a0 o() {
        return this.Y;
    }

    public final int p() {
        return this.Z;
    }

    public final m[] q() {
        return this.g0;
    }

    public final boolean r() {
        return this.i0 ? this.j0 : this.f0.isReady();
    }

    @Override // com.smartdigimkt.w3.y
    public final void start() throws g {
        com.smartdigimkt.p4.a.b(this.e0 == 1);
        this.e0 = 2;
        t();
    }

    @Override // com.smartdigimkt.w3.y
    public final void stop() throws g {
        com.smartdigimkt.p4.a.b(this.e0 == 2);
        this.e0 = 1;
        u();
    }

    public a(int i) {
        this.X = i;
    }

    public void a(boolean z) throws g {
    }

    public void a(m[] mVarArr, long j) throws g {
    }

    @Override // com.smartdigimkt.w3.y
    public final void a(int i) {
        this.Z = i;
    }

    @Override // com.smartdigimkt.w3.y
    public final void a(a0 a0Var, m[] mVarArr, com.smartdigimkt.j4.y yVar, long j, boolean z, long j2) throws g {
        com.smartdigimkt.p4.a.b(this.e0 == 0);
        this.Y = a0Var;
        this.e0 = 1;
        a(z);
        a(mVarArr, yVar, j2);
        a(j, z);
    }

    @Override // com.smartdigimkt.w3.y
    public final void a(m[] mVarArr, com.smartdigimkt.j4.y yVar, long j) throws g {
        com.smartdigimkt.p4.a.b(!this.j0);
        this.f0 = yVar;
        this.i0 = false;
        this.g0 = mVarArr;
        this.h0 = j;
        a(mVarArr, j);
    }

    @Override // com.smartdigimkt.w3.y
    public final void a(long j) throws g {
        this.j0 = false;
        this.i0 = false;
        a(j, false);
    }

    public final int a(n nVar, com.smartdigimkt.z3.e eVar, boolean z) {
        int iA = this.f0.a(nVar, eVar, z);
        if (iA == -4) {
            if (eVar.c()) {
                this.i0 = true;
                return this.j0 ? -4 : -3;
            }
            eVar.d += this.h0;
            return iA;
        }
        if (iA == -5) {
            m mVar = nVar.a;
            long j = mVar.j;
            if (j != Long.MAX_VALUE) {
                nVar.a = mVar.a(j + this.h0);
            }
        }
        return iA;
    }

    public static boolean a(@Nullable com.smartdigimkt.a4.g<?> gVar, @Nullable com.smartdigimkt.a4.e eVar) {
        if (eVar == null) {
            return true;
        }
        if (gVar == null) {
            return false;
        }
        return gVar.a(eVar);
    }
}
