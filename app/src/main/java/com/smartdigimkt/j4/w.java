package com.smartdigimkt.j4;

import com.smartdigimkt.b4.m;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
final class w {
    private static final int s = 1000;
    private int i;
    private int j;
    private int k;
    private int l;
    private com.smartdigimkt.w3.m q;
    private int r;
    private int a = 1000;
    private int[] b = new int[1000];
    private long[] c = new long[1000];
    private long[] f = new long[1000];
    private int[] e = new int[1000];
    private int[] d = new int[1000];
    private m.a[] g = new m.a[1000];
    private com.smartdigimkt.w3.m[] h = new com.smartdigimkt.w3.m[1000];
    private long m = Long.MIN_VALUE;
    private long n = Long.MIN_VALUE;
    private boolean p = true;
    private boolean o = true;

    public static final class a {
        public int a;
        public long b;
        public m.a c;
    }

    public void a(boolean z) {
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.o = true;
        this.m = Long.MIN_VALUE;
        this.n = Long.MIN_VALUE;
        if (z) {
            this.q = null;
            this.p = true;
        }
    }

    public long b(int i) {
        int i2 = i() - i;
        com.smartdigimkt.p4.a.a(i2 >= 0 && i2 <= this.i - this.l);
        int i3 = this.i - i2;
        this.i = i3;
        this.n = Math.max(this.m, c(i3));
        int i4 = this.i;
        if (i4 == 0) {
            return 0L;
        }
        int iD = d(i4 - 1);
        return this.c[iD] + ((long) this.d[iD]);
    }

    public synchronized long c() {
        int i = this.l;
        if (i == 0) {
            return -1L;
        }
        return a(i);
    }

    public int d() {
        return this.j;
    }

    public synchronized long e() {
        return this.i == 0 ? Long.MIN_VALUE : this.f[this.k];
    }

    public void f(int i) {
        this.r = i;
    }

    public synchronized com.smartdigimkt.w3.m h() {
        return this.p ? null : this.q;
    }

    public synchronized boolean j() {
        return this.l != this.i;
    }

    public synchronized void l() {
        this.l = 0;
    }

    private int d(int i) {
        int i2 = this.k + i;
        int i3 = this.a;
        return i2 < i3 ? i2 : i2 - i3;
    }

    public synchronized boolean e(int i) {
        int i2 = this.j;
        if (i2 > i || i > this.i + i2) {
            return false;
        }
        this.l = i - i2;
        return true;
    }

    public synchronized long f() {
        return this.n;
    }

    public int g() {
        return this.j + this.l;
    }

    public int i() {
        return this.j + this.i;
    }

    public int k() {
        return j() ? this.b[d(this.l)] : this.r;
    }

    private long c(int i) {
        long jMax = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int iD = d(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            jMax = Math.max(jMax, this.f[iD]);
            if ((this.e[iD] & 1) != 0) {
                return jMax;
            }
            iD--;
            if (iD == -1) {
                iD = this.a - 1;
            }
        }
        return jMax;
    }

    public synchronized long b(long j, boolean z, boolean z2) throws Throwable {
        Throwable th;
        try {
            try {
                int i = this.i;
                if (i != 0) {
                    long[] jArr = this.f;
                    int i2 = this.k;
                    if (j >= jArr[i2]) {
                        if (z2) {
                            try {
                                int i3 = this.l;
                                if (i3 != i) {
                                    i = i3 + 1;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        }
                        int iA = a(i2, i, j, z);
                        if (iA == -1) {
                            return -1L;
                        }
                        return a(iA);
                    }
                }
                return -1L;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    public synchronized int a(com.smartdigimkt.w3.n nVar, com.smartdigimkt.z3.e eVar, boolean z, boolean z2, com.smartdigimkt.w3.m mVar, a aVar) {
        if (!j()) {
            if (z2) {
                eVar.d(4);
                return -4;
            }
            com.smartdigimkt.w3.m mVar2 = this.q;
            if (mVar2 == null || (!z && mVar2 == mVar)) {
                return -3;
            }
            nVar.a = mVar2;
            return -5;
        }
        int iD = d(this.l);
        if (!z && this.h[iD] == mVar) {
            if (eVar.g()) {
                return -3;
            }
            eVar.d = this.f[iD];
            eVar.d(this.e[iD]);
            aVar.a = this.d[iD];
            aVar.b = this.c[iD];
            aVar.c = this.g[iD];
            this.l++;
            return -4;
        }
        nVar.a = this.h[iD];
        return -5;
    }

    public synchronized long b() {
        int i = this.i;
        if (i == 0) {
            return -1L;
        }
        return a(i);
    }

    public synchronized void b(long j) {
        this.n = Math.max(this.n, j);
    }

    public synchronized int a(long j, boolean z, boolean z2) throws Throwable {
        try {
            try {
                int iD = d(this.l);
                if (!j() || j < this.f[iD] || (j > this.n && !z2)) {
                    return -1;
                }
                int iA = a(iD, this.i - this.l, j, z);
                if (iA == -1) {
                    return -1;
                }
                this.l += iA;
                return iA;
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        throw th;
    }

    public synchronized int a() {
        int i;
        int i2 = this.i;
        i = i2 - this.l;
        this.l = i2;
        return i;
    }

    public synchronized boolean a(com.smartdigimkt.w3.m mVar) {
        if (mVar == null) {
            this.p = true;
            return false;
        }
        this.p = false;
        if (com.smartdigimkt.p4.f0.a(mVar, this.q)) {
            return false;
        }
        this.q = mVar;
        return true;
    }

    public synchronized void a(long j, int i, long j2, int i2, m.a aVar) {
        try {
            if (this.o) {
                if ((i & 1) == 0) {
                    return;
                } else {
                    this.o = false;
                }
            }
            com.smartdigimkt.p4.a.b(!this.p);
            b(j);
            int iD = d(this.i);
            this.f[iD] = j;
            long[] jArr = this.c;
            jArr[iD] = j2;
            this.d[iD] = i2;
            this.e[iD] = i;
            this.g[iD] = aVar;
            this.h[iD] = this.q;
            this.b[iD] = this.r;
            int i3 = this.i + 1;
            this.i = i3;
            int i4 = this.a;
            if (i3 == i4) {
                int i5 = i4 + 1000;
                int[] iArr = new int[i5];
                long[] jArr2 = new long[i5];
                long[] jArr3 = new long[i5];
                int[] iArr2 = new int[i5];
                int[] iArr3 = new int[i5];
                m.a[] aVarArr = new m.a[i5];
                com.smartdigimkt.w3.m[] mVarArr = new com.smartdigimkt.w3.m[i5];
                int i6 = this.k;
                int i7 = i4 - i6;
                System.arraycopy(jArr, i6, jArr2, 0, i7);
                System.arraycopy(this.f, this.k, jArr3, 0, i7);
                System.arraycopy(this.e, this.k, iArr2, 0, i7);
                System.arraycopy(this.d, this.k, iArr3, 0, i7);
                System.arraycopy(this.g, this.k, aVarArr, 0, i7);
                System.arraycopy(this.h, this.k, mVarArr, 0, i7);
                System.arraycopy(this.b, this.k, iArr, 0, i7);
                int i8 = this.k;
                System.arraycopy(this.c, 0, jArr2, i7, i8);
                System.arraycopy(this.f, 0, jArr3, i7, i8);
                System.arraycopy(this.e, 0, iArr2, i7, i8);
                System.arraycopy(this.d, 0, iArr3, i7, i8);
                System.arraycopy(this.g, 0, aVarArr, i7, i8);
                System.arraycopy(this.h, 0, mVarArr, i7, i8);
                System.arraycopy(this.b, 0, iArr, i7, i8);
                this.c = jArr2;
                this.f = jArr3;
                this.e = iArr2;
                this.d = iArr3;
                this.g = aVarArr;
                this.h = mVarArr;
                this.b = iArr;
                this.k = 0;
                this.i = this.a;
                this.a = i5;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean a(long j) {
        if (this.i == 0) {
            return j > this.m;
        }
        if (Math.max(this.m, c(this.l)) >= j) {
            return false;
        }
        int i = this.i;
        int iD = d(i - 1);
        while (i > this.l && this.f[iD] >= j) {
            i--;
            iD--;
            if (iD == -1) {
                iD = this.a - 1;
            }
        }
        b(this.j + i);
        return true;
    }

    private int a(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2 && this.f[i] <= j; i4++) {
            if (!z || (this.e[i] & 1) != 0) {
                i3 = i4;
            }
            i++;
            if (i == this.a) {
                i = 0;
            }
        }
        return i3;
    }

    private long a(int i) {
        this.m = Math.max(this.m, c(i));
        int i2 = this.i - i;
        this.i = i2;
        this.j += i;
        int i3 = this.k + i;
        this.k = i3;
        int i4 = this.a;
        if (i3 >= i4) {
            this.k = i3 - i4;
        }
        int i5 = this.l - i;
        this.l = i5;
        if (i5 < 0) {
            this.l = 0;
        }
        if (i2 == 0) {
            int i6 = this.k;
            if (i6 != 0) {
                i4 = i6;
            }
            int i7 = i4 - 1;
            return this.c[i7] + ((long) this.d[i7]);
        }
        return this.c[this.k];
    }
}
