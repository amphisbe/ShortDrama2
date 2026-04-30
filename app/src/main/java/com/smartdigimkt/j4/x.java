package com.smartdigimkt.j4;

import androidx.annotation.Nullable;
import com.smartdigimkt.b4.m;
import com.smartdigimkt.j4.w;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class x implements com.smartdigimkt.b4.m {
    public static final int p = -1;
    private static final int q = 32;
    private final com.smartdigimkt.n4.b a;
    private final int b;
    private final w c;
    private final w.a d;
    private final com.smartdigimkt.p4.s e;
    private a f;
    private a g;
    private a h;
    private com.smartdigimkt.w3.m i;
    private boolean j;
    private com.smartdigimkt.w3.m k;
    private long l;
    private long m;
    private boolean n;
    private b o;

    public interface b {
        void a(com.smartdigimkt.w3.m mVar);
    }

    public void a(boolean z) {
        this.c.a(z);
        a(this.f);
        a aVar = new a(0L, this.b);
        this.f = aVar;
        this.g = aVar;
        this.h = aVar;
        this.m = 0L;
        this.a.a();
    }

    public void b(long j, boolean z, boolean z2) {
        b(this.c.b(j, z, z2));
    }

    public void c() {
        b(this.c.c());
    }

    public int d() {
        return this.c.d();
    }

    public void e(int i) {
        this.c.f(i);
    }

    public void l() {
        a(false);
    }

    public void n() {
        this.n = true;
    }

    public static final class a {
        public final long a;
        public final long b;
        public boolean c;

        @Nullable
        public com.smartdigimkt.n4.a d;

        @Nullable
        public a e;

        public void a(com.smartdigimkt.n4.a aVar, a aVar2) {
            this.d = aVar;
            this.e = aVar2;
            this.c = true;
        }

        public a(long j, int i) {
            this.a = j;
            this.b = j + ((long) i);
        }

        public int a(long j) {
            return ((int) (j - this.a)) + this.d.b;
        }

        public a a() {
            this.d = null;
            a aVar = this.e;
            this.e = null;
            return aVar;
        }
    }

    public void b() {
        b(this.c.b());
    }

    public void c(long j) {
        if (this.l != j) {
            this.l = j;
            this.j = true;
        }
    }

    public boolean d(int i) {
        return this.c.e(i);
    }

    public long e() {
        return this.c.e();
    }

    public long f() {
        return this.c.f();
    }

    public int g() {
        return this.c.g();
    }

    public com.smartdigimkt.w3.m h() {
        return this.c.h();
    }

    public int i() {
        return this.c.i();
    }

    public boolean j() {
        return this.c.j();
    }

    public int k() {
        return this.c.k();
    }

    public void m() {
        this.c.l();
        this.g = this.f;
    }

    public x(com.smartdigimkt.n4.b bVar) {
        this.a = bVar;
        int iD = bVar.d();
        this.b = iD;
        this.c = new w();
        this.d = new w.a();
        this.e = new com.smartdigimkt.p4.s(32);
        a aVar = new a(0L, iD);
        this.f = aVar;
        this.g = aVar;
        this.h = aVar;
    }

    private void b(long j) {
        a aVar;
        if (j == -1) {
            return;
        }
        while (true) {
            aVar = this.f;
            if (j < aVar.b) {
                break;
            }
            this.a.a(aVar.d);
            this.f = this.f.a();
        }
        if (this.g.a < aVar.a) {
            this.g = aVar;
        }
    }

    private int c(int i) {
        a aVar = this.h;
        if (!aVar.c) {
            aVar.a(this.a.c(), new a(this.h.b, this.b));
        }
        return Math.min(i, (int) (this.h.b - this.m));
    }

    private void b(int i) {
        long j = this.m + ((long) i);
        this.m = j;
        a aVar = this.h;
        if (j == aVar.b) {
            this.h = aVar.e;
        }
    }

    public void a(int i) {
        long jB = this.c.b(i);
        this.m = jB;
        if (jB != 0) {
            a aVar = this.f;
            if (jB != aVar.a) {
                while (this.m > aVar.b) {
                    aVar = aVar.e;
                }
                a aVar2 = aVar.e;
                a(aVar2);
                a aVar3 = new a(aVar.b, this.b);
                aVar.e = aVar3;
                if (this.m == aVar.b) {
                    aVar = aVar3;
                }
                this.h = aVar;
                if (this.g == aVar2) {
                    this.g = aVar3;
                    return;
                }
                return;
            }
        }
        a(this.f);
        a aVar4 = new a(this.m, this.b);
        this.f = aVar4;
        this.g = aVar4;
        this.h = aVar4;
    }

    public int a() {
        return this.c.a();
    }

    public int a(long j, boolean z, boolean z2) {
        return this.c.a(j, z, z2);
    }

    public int a(com.smartdigimkt.w3.n nVar, com.smartdigimkt.z3.e eVar, boolean z, boolean z2, long j) {
        int iA = this.c.a(nVar, eVar, z, z2, this.i, this.d);
        if (iA == -5) {
            this.i = nVar.a;
            return -5;
        }
        if (iA != -4) {
            if (iA == -3) {
                return -3;
            }
            throw new IllegalStateException();
        }
        if (!eVar.c()) {
            if (eVar.d < j) {
                eVar.a(Integer.MIN_VALUE);
            }
            if (eVar.f()) {
                a(eVar, this.d);
            }
            eVar.f(this.d.a);
            w.a aVar = this.d;
            a(aVar.b, eVar.c, aVar.a);
        }
        return -4;
    }

    private void a(com.smartdigimkt.z3.e eVar, w.a aVar) {
        long j = aVar.b;
        int iD = 1;
        this.e.c(1);
        a(j, this.e.a, 1);
        long j2 = j + 1;
        byte b2 = this.e.a[0];
        boolean z = (b2 & 128) != 0;
        int i = b2 & 127;
        com.smartdigimkt.z3.b bVar = eVar.b;
        if (bVar.a == null) {
            bVar.a = new byte[16];
        }
        a(j2, bVar.a, i);
        long j3 = j2 + ((long) i);
        if (z) {
            this.e.c(2);
            a(j3, this.e.a, 2);
            j3 += 2;
            iD = this.e.D();
        }
        int i2 = iD;
        com.smartdigimkt.z3.b bVar2 = eVar.b;
        int[] iArr = bVar2.d;
        if (iArr == null || iArr.length < i2) {
            iArr = new int[i2];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = bVar2.e;
        if (iArr3 == null || iArr3.length < i2) {
            iArr3 = new int[i2];
        }
        int[] iArr4 = iArr3;
        if (z) {
            int i3 = i2 * 6;
            this.e.c(i3);
            a(j3, this.e.a, i3);
            j3 += (long) i3;
            this.e.e(0);
            for (int i4 = 0; i4 < i2; i4++) {
                iArr2[i4] = this.e.D();
                iArr4[i4] = this.e.B();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = aVar.a - ((int) (j3 - aVar.b));
        }
        m.a aVar2 = aVar.c;
        com.smartdigimkt.z3.b bVar3 = eVar.b;
        bVar3.a(i2, iArr2, iArr4, aVar2.b, bVar3.a, aVar2.a, aVar2.c, aVar2.d);
        long j4 = aVar.b;
        int i5 = (int) (j3 - j4);
        aVar.b = j4 + ((long) i5);
        aVar.a -= i5;
    }

    private void a(long j, ByteBuffer byteBuffer, int i) {
        a(j);
        while (i > 0) {
            int iMin = Math.min(i, (int) (this.g.b - j));
            a aVar = this.g;
            byteBuffer.put(aVar.d.a, aVar.a(j), iMin);
            i -= iMin;
            j += (long) iMin;
            a aVar2 = this.g;
            if (j == aVar2.b) {
                this.g = aVar2.e;
            }
        }
    }

    private void a(long j, byte[] bArr, int i) {
        a(j);
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (this.g.b - j));
            a aVar = this.g;
            System.arraycopy(aVar.d.a, aVar.a(j), bArr, i - i2, iMin);
            i2 -= iMin;
            j += (long) iMin;
            a aVar2 = this.g;
            if (j == aVar2.b) {
                this.g = aVar2.e;
            }
        }
    }

    private void a(long j) {
        while (true) {
            a aVar = this.g;
            if (j < aVar.b) {
                return;
            } else {
                this.g = aVar.e;
            }
        }
    }

    public void a(b bVar) {
        this.o = bVar;
    }

    @Override // com.smartdigimkt.b4.m
    public void a(com.smartdigimkt.w3.m mVar) {
        com.smartdigimkt.w3.m mVarA = a(mVar, this.l);
        boolean zA = this.c.a(mVarA);
        this.k = mVar;
        this.j = false;
        b bVar = this.o;
        if (bVar == null || !zA) {
            return;
        }
        bVar.a(mVarA);
    }

    @Override // com.smartdigimkt.b4.m
    public int a(com.smartdigimkt.b4.f fVar, int i, boolean z) throws InterruptedException, IOException {
        int iC = c(i);
        a aVar = this.h;
        int iA = fVar.a(aVar.d.a, aVar.a(this.m), iC);
        if (iA != -1) {
            b(iA);
            return iA;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.smartdigimkt.b4.m
    public void a(com.smartdigimkt.p4.s sVar, int i) {
        while (i > 0) {
            int iC = c(i);
            a aVar = this.h;
            sVar.a(aVar.d.a, aVar.a(this.m), iC);
            i -= iC;
            b(iC);
        }
    }

    @Override // com.smartdigimkt.b4.m
    public void a(long j, int i, int i2, int i3, m.a aVar) {
        if (this.j) {
            a(this.k);
        }
        if (this.n) {
            if ((i & 1) == 0 || !this.c.a(j)) {
                return;
            } else {
                this.n = false;
            }
        }
        this.c.a(j + this.l, i, (this.m - ((long) i2)) - ((long) i3), i2, aVar);
    }

    private void a(a aVar) {
        if (aVar.c) {
            a aVar2 = this.h;
            boolean z = aVar2.c;
            int i = (z ? 1 : 0) + (((int) (aVar2.a - aVar.a)) / this.b);
            com.smartdigimkt.n4.a[] aVarArr = new com.smartdigimkt.n4.a[i];
            for (int i2 = 0; i2 < i; i2++) {
                aVarArr[i2] = aVar.d;
                aVar = aVar.a();
            }
            this.a.a(aVarArr);
        }
    }

    private static com.smartdigimkt.w3.m a(com.smartdigimkt.w3.m mVar, long j) {
        if (mVar == null) {
            return null;
        }
        if (j == 0) {
            return mVar;
        }
        long j2 = mVar.j;
        return j2 != Long.MAX_VALUE ? mVar.a(j2 + j) : mVar;
    }
}
