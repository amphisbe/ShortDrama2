package com.smartdigimkt.c4;

import com.smartdigimkt.b4.k;
import com.smartdigimkt.c4.a;
import com.smartdigimkt.c4.b;
import com.smartdigimkt.p4.f0;
import com.smartdigimkt.p4.p;
import com.smartdigimkt.p4.s;
import com.smartdigimkt.w3.t;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;
import java.util.ArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class g implements com.smartdigimkt.b4.e, com.smartdigimkt.b4.k {
    private static final int A = 2;
    private static final long C = 262144;
    private static final long D = 10485760;
    public static final int x = 1;
    private static final int y = 0;
    private static final int z = 1;
    private final int d;
    private final s e;
    private final s f;
    private final s g;
    private final ArrayDeque<a.C0719a> h;
    private int i;
    private int j;
    private long k;
    private int l;
    private s m;
    private int n;
    private int o;
    private int p;
    private com.smartdigimkt.b4.g q;
    private c[] r;
    private long[][] s;
    private int t;
    private long u;
    private boolean v;
    public static final com.smartdigimkt.b4.h w = new a();
    private static final int B = f0.d("qt  ");

    public class a implements com.smartdigimkt.b4.h {
        @Override // com.smartdigimkt.b4.h
        public com.smartdigimkt.b4.e[] a() {
            return new com.smartdigimkt.b4.e[]{new g()};
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    public g() {
        this(0);
    }

    private void c() {
        this.i = 0;
        this.l = 0;
    }

    @Override // com.smartdigimkt.b4.k
    public boolean a() {
        return true;
    }

    @Override // com.smartdigimkt.b4.k
    public long b() {
        return this.u;
    }

    @Override // com.smartdigimkt.b4.e
    public void release() {
    }

    public static final class c {
        public final j a;
        public final m b;
        public final com.smartdigimkt.b4.m c;
        public int d;

        public c(j jVar, m mVar, com.smartdigimkt.b4.m mVar2) {
            this.a = jVar;
            this.b = mVar;
            this.c = mVar2;
        }
    }

    public g(int i) {
        this.d = i;
        this.g = new s(16);
        this.h = new ArrayDeque<>();
        this.e = new s(p.b);
        this.f = new s(4);
        this.n = -1;
    }

    private boolean b(com.smartdigimkt.b4.f fVar) throws InterruptedException, IOException {
        if (this.l == 0) {
            if (!fVar.a(this.g.a, 0, 8, true)) {
                return false;
            }
            this.l = 8;
            this.g.e(0);
            this.k = this.g.z();
            this.j = this.g.i();
        }
        long j = this.k;
        if (j == 1) {
            fVar.c(this.g.a, 8, 8);
            this.l += 8;
            this.k = this.g.C();
        } else if (j == 0) {
            long jA = fVar.a();
            if (jA == -1 && !this.h.isEmpty()) {
                jA = this.h.peek().V0;
            }
            if (jA != -1) {
                this.k = (jA - fVar.d()) + ((long) this.l);
            }
        }
        if (this.k < this.l) {
            throw new t("Atom size less than header length (unsupported).");
        }
        if (a(this.j)) {
            long jD = (fVar.d() + this.k) - ((long) this.l);
            this.h.push(new a.C0719a(this.j, jD));
            if (this.k == this.l) {
                c(jD);
            } else {
                c();
            }
        } else if (b(this.j)) {
            com.smartdigimkt.p4.a.b(this.l == 8);
            com.smartdigimkt.p4.a.b(this.k <= 2147483647L);
            s sVar = new s((int) this.k);
            this.m = sVar;
            System.arraycopy(this.g.a, 0, sVar.a, 0, 8);
            this.i = 1;
        } else {
            this.m = null;
            this.i = 1;
        }
        return true;
    }

    private void d(long j) {
        for (c cVar : this.r) {
            m mVar = cVar.b;
            int iA = mVar.a(j);
            if (iA == -1) {
                iA = mVar.b(j);
            }
            cVar.d = iA;
        }
    }

    @Override // com.smartdigimkt.b4.e
    public boolean a(com.smartdigimkt.b4.f fVar) throws InterruptedException, IOException {
        return i.b(fVar);
    }

    private void c(long j) throws t {
        while (!this.h.isEmpty() && this.h.peek().V0 == j) {
            a.C0719a c0719aPop = this.h.pop();
            if (c0719aPop.a == com.smartdigimkt.c4.a.H) {
                a(c0719aPop);
                this.h.clear();
                this.i = 2;
            } else if (!this.h.isEmpty()) {
                this.h.peek().a(c0719aPop);
            }
        }
        if (this.i != 2) {
            c();
        }
    }

    @Override // com.smartdigimkt.b4.e
    public void a(com.smartdigimkt.b4.g gVar) {
        this.q = gVar;
    }

    @Override // com.smartdigimkt.b4.e
    public void a(long j, long j2) {
        this.h.clear();
        this.l = 0;
        this.n = -1;
        this.o = 0;
        this.p = 0;
        if (j == 0) {
            c();
        } else if (this.r != null) {
            d(j2);
        }
    }

    @Override // com.smartdigimkt.b4.e
    public int a(com.smartdigimkt.b4.f fVar, com.smartdigimkt.b4.j jVar) throws InterruptedException, IOException {
        while (true) {
            int i = this.i;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        return c(fVar, jVar);
                    }
                    throw new IllegalStateException();
                }
                if (b(fVar, jVar)) {
                    return 1;
                }
            } else if (!b(fVar)) {
                return -1;
            }
        }
    }

    private int c(com.smartdigimkt.b4.f fVar, com.smartdigimkt.b4.j jVar) throws InterruptedException, IOException {
        long jD = fVar.d();
        if (this.n == -1) {
            int iB = b(jD);
            this.n = iB;
            if (iB == -1) {
                return -1;
            }
        }
        c cVar = this.r[this.n];
        com.smartdigimkt.b4.m mVar = cVar.c;
        int i = cVar.d;
        m mVar2 = cVar.b;
        long j = mVar2.c[i];
        int i2 = mVar2.d[i];
        long j2 = (j - jD) + ((long) this.o);
        if (j2 >= 0 && j2 < 262144) {
            if (cVar.a.g == 1) {
                j2 += 8;
                i2 -= 8;
            }
            fVar.b((int) j2);
            int i3 = cVar.a.j;
            if (i3 == 0) {
                while (true) {
                    int i4 = this.o;
                    if (i4 >= i2) {
                        break;
                    }
                    int iA = mVar.a(fVar, i2 - i4, false);
                    this.o += iA;
                    this.p -= iA;
                }
            } else {
                byte[] bArr = this.f.a;
                bArr[0] = 0;
                bArr[1] = 0;
                bArr[2] = 0;
                int i5 = 4 - i3;
                while (this.o < i2) {
                    int i6 = this.p;
                    if (i6 == 0) {
                        fVar.c(this.f.a, i5, i3);
                        this.f.e(0);
                        this.p = this.f.B();
                        this.e.e(0);
                        mVar.a(this.e, 4);
                        this.o += 4;
                        i2 += i5;
                    } else {
                        int iA2 = mVar.a(fVar, i6, false);
                        this.o += iA2;
                        this.p -= iA2;
                    }
                }
            }
            int i7 = i2;
            m mVar3 = cVar.b;
            mVar.a(mVar3.f[i], mVar3.g[i], i7, 0, null);
            cVar.d++;
            this.n = -1;
            this.o = 0;
            this.p = 0;
            return 0;
        }
        jVar.a = j;
        return 1;
    }

    @Override // com.smartdigimkt.b4.k
    public k.a a(long j) {
        long j2;
        long j3;
        int iB;
        c[] cVarArr = this.r;
        if (cVarArr.length == 0) {
            return new k.a(com.smartdigimkt.b4.l.c);
        }
        int i = this.t;
        long jA = -1;
        if (i != -1) {
            m mVar = cVarArr[i].b;
            int iA = a(mVar, j);
            if (iA == -1) {
                return new k.a(com.smartdigimkt.b4.l.c);
            }
            long j4 = mVar.f[iA];
            j2 = mVar.c[iA];
            if (j4 >= j || iA >= mVar.b - 1 || (iB = mVar.b(j)) == -1 || iB == iA) {
                j3 = -9223372036854775807L;
            } else {
                j3 = mVar.f[iB];
                jA = mVar.c[iB];
            }
            j = j4;
        } else {
            j2 = Long.MAX_VALUE;
            j3 = -9223372036854775807L;
        }
        int i2 = 0;
        while (true) {
            c[] cVarArr2 = this.r;
            if (i2 >= cVarArr2.length) {
                break;
            }
            if (i2 != this.t) {
                m mVar2 = cVarArr2[i2].b;
                long jA2 = a(mVar2, j, j2);
                if (j3 != -9223372036854775807L) {
                    jA = a(mVar2, j3, jA);
                }
                j2 = jA2;
            }
            i2++;
        }
        com.smartdigimkt.b4.l lVar = new com.smartdigimkt.b4.l(j, j2);
        if (j3 == -9223372036854775807L) {
            return new k.a(lVar);
        }
        return new k.a(lVar, new com.smartdigimkt.b4.l(j3, jA));
    }

    private boolean b(com.smartdigimkt.b4.f fVar, com.smartdigimkt.b4.j jVar) throws InterruptedException, IOException {
        boolean z2;
        long j = this.k - ((long) this.l);
        long jD = fVar.d() + j;
        s sVar = this.m;
        if (sVar != null) {
            fVar.c(sVar.a, this.l, (int) j);
            if (this.j == com.smartdigimkt.c4.a.g) {
                this.v = a(this.m);
            } else if (!this.h.isEmpty()) {
                this.h.peek().a(new a.b(this.j, this.m));
            }
        } else if (j < 262144) {
            fVar.b((int) j);
        } else {
            jVar.a = fVar.d() + j;
            z2 = true;
            c(jD);
            return (z2 || this.i == 2) ? false : true;
        }
        z2 = false;
        c(jD);
        if (z2) {
        }
    }

    private void a(a.C0719a c0719a) throws t {
        com.smartdigimkt.e4.a aVarA;
        ArrayList<m> arrayListA;
        ArrayList arrayList = new ArrayList();
        com.smartdigimkt.b4.i iVar = new com.smartdigimkt.b4.i();
        a.b bVarF = c0719a.f(com.smartdigimkt.c4.a.G0);
        if (bVarF != null) {
            aVarA = com.smartdigimkt.c4.b.a(bVarF, this.v);
            if (aVarA != null) {
                iVar.a(aVarA);
            }
        } else {
            aVarA = null;
        }
        int i = 1;
        int i2 = 0;
        try {
            arrayListA = a(c0719a, iVar, (this.d & 1) != 0);
        } catch (b.g unused) {
            iVar = new com.smartdigimkt.b4.i();
            arrayListA = a(c0719a, iVar, true);
        }
        int size = arrayListA.size();
        long jMax = -9223372036854775807L;
        int size2 = -1;
        while (i2 < size) {
            m mVar = arrayListA.get(i2);
            j jVar = mVar.a;
            c cVar = new c(jVar, mVar, this.q.a(i2, jVar.b));
            com.smartdigimkt.w3.m mVarA = jVar.f.a(mVar.e + 30);
            if (jVar.b == i) {
                if (iVar.a()) {
                    mVarA = mVarA.a(iVar.a, iVar.b);
                }
                if (aVarA != null) {
                    mVarA = mVarA.a(aVarA);
                }
            }
            cVar.c.a(mVarA);
            com.smartdigimkt.b4.i iVar2 = iVar;
            com.smartdigimkt.e4.a aVar = aVarA;
            long j = jVar.e;
            if (j == -9223372036854775807L) {
                j = mVar.h;
            }
            jMax = Math.max(jMax, j);
            if (jVar.b == 2 && size2 == -1) {
                size2 = arrayList.size();
            }
            arrayList.add(cVar);
            i2++;
            aVarA = aVar;
            iVar = iVar2;
            i = 1;
        }
        this.t = size2;
        this.u = jMax;
        c[] cVarArr = (c[]) arrayList.toArray(new c[arrayList.size()]);
        this.r = cVarArr;
        this.s = a(cVarArr);
        this.q.a();
        this.q.a(this);
    }

    private int b(long j) {
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        long j2 = Long.MAX_VALUE;
        boolean z2 = true;
        long j3 = Long.MAX_VALUE;
        boolean z3 = true;
        long j4 = Long.MAX_VALUE;
        while (true) {
            c[] cVarArr = this.r;
            if (i3 >= cVarArr.length) {
                break;
            }
            c cVar = cVarArr[i3];
            int i4 = cVar.d;
            m mVar = cVar.b;
            if (i4 != mVar.b) {
                long j5 = mVar.c[i4];
                long j6 = this.s[i3][i4];
                long j7 = j5 - j;
                boolean z4 = j7 < 0 || j7 >= 262144;
                if ((!z4 && z3) || (z4 == z3 && j7 < j4)) {
                    z3 = z4;
                    j3 = j6;
                    i2 = i3;
                    j4 = j7;
                }
                if (j6 < j2) {
                    z2 = z4;
                    j2 = j6;
                    i = i3;
                }
            }
            i3++;
        }
        return (j2 == Long.MAX_VALUE || !z2 || j3 < j2 + D) ? i2 : i;
    }

    private static boolean b(int i) {
        return i == com.smartdigimkt.c4.a.X || i == com.smartdigimkt.c4.a.I || i == com.smartdigimkt.c4.a.Y || i == com.smartdigimkt.c4.a.Z || i == com.smartdigimkt.c4.a.s0 || i == com.smartdigimkt.c4.a.t0 || i == com.smartdigimkt.c4.a.u0 || i == com.smartdigimkt.c4.a.W || i == com.smartdigimkt.c4.a.v0 || i == com.smartdigimkt.c4.a.w0 || i == com.smartdigimkt.c4.a.x0 || i == com.smartdigimkt.c4.a.y0 || i == com.smartdigimkt.c4.a.z0 || i == com.smartdigimkt.c4.a.U || i == com.smartdigimkt.c4.a.g || i == com.smartdigimkt.c4.a.G0;
    }

    private ArrayList<m> a(a.C0719a c0719a, com.smartdigimkt.b4.i iVar, boolean z2) throws t {
        boolean z3;
        ArrayList<m> arrayList = new ArrayList<>();
        int i = 0;
        while (i < c0719a.X0.size()) {
            a.C0719a c0719a2 = c0719a.X0.get(i);
            if (c0719a2.a != com.smartdigimkt.c4.a.J) {
                z3 = z2;
            } else {
                z3 = z2;
                j jVarA = com.smartdigimkt.c4.b.a(c0719a2, c0719a.f(com.smartdigimkt.c4.a.I), -9223372036854775807L, (com.smartdigimkt.a4.e) null, z3, this.v);
                if (jVarA != null) {
                    m mVarA = com.smartdigimkt.c4.b.a(jVarA, c0719a2.e(com.smartdigimkt.c4.a.K).e(com.smartdigimkt.c4.a.L).e(com.smartdigimkt.c4.a.M), iVar);
                    if (mVarA.b != 0) {
                        arrayList.add(mVarA);
                    }
                }
            }
            i++;
            z2 = z3;
        }
        return arrayList;
    }

    private static long[][] a(c[] cVarArr) {
        long[][] jArr = new long[cVarArr.length][];
        int[] iArr = new int[cVarArr.length];
        long[] jArr2 = new long[cVarArr.length];
        boolean[] zArr = new boolean[cVarArr.length];
        for (int i = 0; i < cVarArr.length; i++) {
            jArr[i] = new long[cVarArr[i].b.b];
            jArr2[i] = cVarArr[i].b.f[0];
        }
        long j = 0;
        int i2 = 0;
        while (i2 < cVarArr.length) {
            long j2 = Long.MAX_VALUE;
            int i3 = -1;
            for (int i4 = 0; i4 < cVarArr.length; i4++) {
                if (!zArr[i4]) {
                    long j3 = jArr2[i4];
                    if (j3 <= j2) {
                        i3 = i4;
                        j2 = j3;
                    }
                }
            }
            int i5 = iArr[i3];
            long[] jArr3 = jArr[i3];
            jArr3[i5] = j;
            m mVar = cVarArr[i3].b;
            j += (long) mVar.d[i5];
            int i6 = i5 + 1;
            iArr[i3] = i6;
            if (i6 < jArr3.length) {
                jArr2[i3] = mVar.f[i6];
            } else {
                zArr[i3] = true;
                i2++;
            }
        }
        return jArr;
    }

    private static long a(m mVar, long j, long j2) {
        int iA = a(mVar, j);
        return iA == -1 ? j2 : Math.min(mVar.c[iA], j2);
    }

    private static int a(m mVar, long j) {
        int iA = mVar.a(j);
        return iA == -1 ? mVar.b(j) : iA;
    }

    private static boolean a(s sVar) {
        sVar.e(8);
        if (sVar.i() == B) {
            return true;
        }
        sVar.f(4);
        while (sVar.a() > 0) {
            if (sVar.i() == B) {
                return true;
            }
        }
        return false;
    }

    private static boolean a(int i) {
        return i == com.smartdigimkt.c4.a.H || i == com.smartdigimkt.c4.a.J || i == com.smartdigimkt.c4.a.K || i == com.smartdigimkt.c4.a.L || i == com.smartdigimkt.c4.a.M || i == com.smartdigimkt.c4.a.V;
    }
}
