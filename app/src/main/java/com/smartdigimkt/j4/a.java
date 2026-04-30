package com.smartdigimkt.j4;

import android.util.Pair;
import com.smartdigimkt.w3.e0;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
abstract class a extends com.smartdigimkt.w3.e0 {
    private final int b;
    private final a0 c;
    private final boolean d;

    public abstract int a(int i);

    @Override // com.smartdigimkt.w3.e0
    public int a(int i, int i2, boolean z) {
        if (this.d) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int iB = b(i);
        int iE = e(iB);
        int iA = f(iB).a(i - iE, i2 != 2 ? i2 : 0, z);
        if (iA != -1) {
            return iE + iA;
        }
        int iA2 = a(iB, z);
        while (iA2 != -1 && f(iA2).c()) {
            iA2 = a(iA2, z);
        }
        if (iA2 != -1) {
            return e(iA2) + f(iA2).a(z);
        }
        if (i2 == 2) {
            return a(z);
        }
        return -1;
    }

    public abstract int b(int i);

    @Override // com.smartdigimkt.w3.e0
    public int b(int i, int i2, boolean z) {
        if (this.d) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int iB = b(i);
        int iE = e(iB);
        int iB2 = f(iB).b(i - iE, i2 != 2 ? i2 : 0, z);
        if (iB2 != -1) {
            return iE + iB2;
        }
        int iB3 = b(iB, z);
        while (iB3 != -1 && f(iB3).c()) {
            iB3 = b(iB3, z);
        }
        if (iB3 != -1) {
            return e(iB3) + f(iB3).b(z);
        }
        if (i2 == 2) {
            return b(z);
        }
        return -1;
    }

    public abstract int b(Object obj);

    public abstract Object c(int i);

    public abstract int d(int i);

    public abstract int e(int i);

    public abstract com.smartdigimkt.w3.e0 f(int i);

    public a(boolean z, a0 a0Var) {
        this.d = z;
        this.c = a0Var;
        this.b = a0Var.a();
    }

    @Override // com.smartdigimkt.w3.e0
    public int a(boolean z) {
        if (this.b == 0) {
            return -1;
        }
        if (this.d) {
            z = false;
        }
        int iB = z ? this.c.b() : 0;
        while (f(iB).c()) {
            iB = a(iB, z);
            if (iB == -1) {
                return -1;
            }
        }
        return e(iB) + f(iB).a(z);
    }

    @Override // com.smartdigimkt.w3.e0
    public int b(boolean z) {
        int i = this.b;
        if (i == 0) {
            return -1;
        }
        if (this.d) {
            z = false;
        }
        int iC = z ? this.c.c() : i - 1;
        while (f(iC).c()) {
            iC = b(iC, z);
            if (iC == -1) {
                return -1;
            }
        }
        return e(iC) + f(iC).b(z);
    }

    private int b(int i, boolean z) {
        if (z) {
            return this.c.c(i);
        }
        if (i > 0) {
            return i - 1;
        }
        return -1;
    }

    @Override // com.smartdigimkt.w3.e0
    public final e0.c a(int i, e0.c cVar, boolean z, long j) {
        int iB = b(i);
        int iE = e(iB);
        int iD = d(iB);
        f(iB).a(i - iE, cVar, z, j);
        cVar.f += iD;
        cVar.g += iD;
        return cVar;
    }

    @Override // com.smartdigimkt.w3.e0
    public final e0.b a(int i, e0.b bVar, boolean z) {
        int iA = a(i);
        int iE = e(iA);
        f(iA).a(i - d(iA), bVar, z);
        bVar.c += iE;
        if (z) {
            bVar.b = Pair.create(c(iA), bVar.b);
        }
        return bVar;
    }

    @Override // com.smartdigimkt.w3.e0
    public final int a(Object obj) {
        int iA;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int iB = b(obj2);
        if (iB == -1 || (iA = f(iB).a(obj3)) == -1) {
            return -1;
        }
        return d(iB) + iA;
    }

    private int a(int i, boolean z) {
        if (z) {
            return this.c.a(i);
        }
        if (i < this.b - 1) {
            return i + 1;
        }
        return -1;
    }
}
