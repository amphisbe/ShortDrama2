package com.smartdigimkt.c4;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.smartdigimkt.a4.e;
import com.smartdigimkt.b4.k;
import com.smartdigimkt.b4.m;
import com.smartdigimkt.c4.a;
import com.smartdigimkt.p4.c0;
import com.smartdigimkt.p4.f0;
import com.smartdigimkt.p4.p;
import com.smartdigimkt.p4.s;
import com.smartdigimkt.w3.t;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class e implements com.smartdigimkt.b4.e {
    public static final int L = 1;
    public static final int M = 2;
    public static final int N = 4;
    private static final int O = 8;
    public static final int P = 16;
    private static final String Q = "FragmentedMp4Extractor";
    private static final int U = 0;
    private static final int V = 1;
    private static final int W = 2;
    private static final int X = 3;
    private static final int Y = 4;
    private long A;
    private d B;
    private int C;
    private int D;
    private int E;
    private boolean F;
    private com.smartdigimkt.b4.g G;
    private com.smartdigimkt.b4.m[] H;
    private com.smartdigimkt.b4.m[] I;
    private boolean J;
    private final int d;

    @Nullable
    private final j e;
    private final List<com.smartdigimkt.w3.m> f;

    @Nullable
    private final com.smartdigimkt.a4.e g;
    private final SparseArray<d> h;
    private final s i;
    private final s j;
    private final s k;

    @Nullable
    private final c0 l;
    private final s m;
    private final byte[] n;
    private final ArrayDeque<a.C0719a> o;
    private final ArrayDeque<c> p;

    @Nullable
    private final com.smartdigimkt.b4.m q;
    private int r;
    private int s;
    private long t;
    private int u;
    private s v;
    private long w;
    private int x;
    private long y;
    private long z;
    public static final com.smartdigimkt.b4.h K = new a();
    private static final int R = f0.d("seig");
    private static final byte[] S = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final com.smartdigimkt.w3.m T = com.smartdigimkt.w3.m.a(null, "application/x-emsg", Long.MAX_VALUE);

    public class a implements com.smartdigimkt.b4.h {
        @Override // com.smartdigimkt.b4.h
        public com.smartdigimkt.b4.e[] a() {
            return new com.smartdigimkt.b4.e[]{new e()};
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public static final class d {
        public final com.smartdigimkt.b4.m a;
        public j c;
        public com.smartdigimkt.c4.c d;
        public int e;
        public int f;
        public int g;
        public int h;
        public final l b = new l();
        private final s i = new s(1);
        private final s j = new s();

        /* JADX INFO: Access modifiers changed from: private */
        public void e() {
            l lVar = this.b;
            if (lVar.m) {
                s sVar = lVar.q;
                int i = a().d;
                if (i != 0) {
                    sVar.f(i);
                }
                if (this.b.n[this.e]) {
                    sVar.f(sVar.D() * 6);
                }
            }
        }

        public void a(j jVar, com.smartdigimkt.c4.c cVar) {
            this.c = (j) com.smartdigimkt.p4.a.a(jVar);
            this.d = (com.smartdigimkt.c4.c) com.smartdigimkt.p4.a.a(cVar);
            this.a.a(jVar.f);
            d();
        }

        public boolean b() {
            this.e++;
            int i = this.f + 1;
            this.f = i;
            int[] iArr = this.b.h;
            int i2 = this.g;
            if (i != iArr[i2]) {
                return true;
            }
            this.g = i2 + 1;
            this.f = 0;
            return false;
        }

        public int c() {
            s sVar;
            if (!this.b.m) {
                return 0;
            }
            k kVarA = a();
            int length = kVarA.d;
            if (length != 0) {
                sVar = this.b.q;
            } else {
                byte[] bArr = kVarA.e;
                this.j.a(bArr, bArr.length);
                s sVar2 = this.j;
                length = bArr.length;
                sVar = sVar2;
            }
            boolean z = this.b.n[this.e];
            s sVar3 = this.i;
            sVar3.a[0] = (byte) ((z ? 128 : 0) | length);
            sVar3.e(0);
            this.a.a(this.i, 1);
            this.a.a(sVar, length);
            if (!z) {
                return length + 1;
            }
            s sVar4 = this.b.q;
            int iD = sVar4.D();
            sVar4.f(-2);
            int i = (iD * 6) + 2;
            this.a.a(sVar4, i);
            return length + 1 + i;
        }

        public void d() {
            this.b.a();
            this.e = 0;
            this.g = 0;
            this.f = 0;
            this.h = 0;
        }

        public d(com.smartdigimkt.b4.m mVar) {
            this.a = mVar;
        }

        public void a(com.smartdigimkt.a4.e eVar) {
            k kVarA = this.c.a(this.b.a.a);
            this.a.a(this.c.f.a(eVar.a(kVarA != null ? kVarA.b : null)));
        }

        public void a(long j) {
            long jB = com.smartdigimkt.w3.b.b(j);
            int i = this.e;
            while (true) {
                l lVar = this.b;
                if (i >= lVar.f || lVar.a(i) >= jB) {
                    return;
                }
                if (this.b.l[i]) {
                    this.h = i;
                }
                i++;
            }
        }

        private k a() {
            l lVar = this.b;
            int i = lVar.a.a;
            k kVar = lVar.o;
            return kVar != null ? kVar : this.c.a(i);
        }
    }

    public e() {
        this(0);
    }

    private boolean b(com.smartdigimkt.b4.f fVar) throws InterruptedException, IOException {
        if (this.u == 0) {
            if (!fVar.a(this.m.a, 0, 8, true)) {
                return false;
            }
            this.u = 8;
            this.m.e(0);
            this.t = this.m.z();
            this.s = this.m.i();
        }
        long j = this.t;
        if (j == 1) {
            fVar.c(this.m.a, 8, 8);
            this.u += 8;
            this.t = this.m.C();
        } else if (j == 0) {
            long jA = fVar.a();
            if (jA == -1 && !this.o.isEmpty()) {
                jA = this.o.peek().V0;
            }
            if (jA != -1) {
                this.t = (jA - fVar.d()) + ((long) this.u);
            }
        }
        if (this.t < this.u) {
            throw new t("Atom size less than header length (unsupported).");
        }
        long jD = fVar.d() - ((long) this.u);
        if (this.s == com.smartdigimkt.c4.a.Q) {
            int size = this.h.size();
            for (int i = 0; i < size; i++) {
                l lVar = this.h.valueAt(i).b;
                lVar.b = jD;
                lVar.d = jD;
                lVar.c = jD;
            }
        }
        int i2 = this.s;
        if (i2 == com.smartdigimkt.c4.a.n) {
            this.B = null;
            this.w = this.t + jD;
            if (!this.J) {
                this.G.a(new k.b(this.z, jD));
                this.J = true;
            }
            this.r = 2;
            return true;
        }
        if (a(i2)) {
            long jD2 = (fVar.d() + this.t) - 8;
            this.o.push(new a.C0719a(this.s, jD2));
            if (this.t == this.u) {
                b(jD2);
            } else {
                a();
            }
        } else if (b(this.s)) {
            if (this.u != 8) {
                throw new t("Leaf atom defines extended atom size (unsupported).");
            }
            long j2 = this.t;
            if (j2 > 2147483647L) {
                throw new t("Leaf atom with length > 2147483647 (unsupported).");
            }
            s sVar = new s((int) j2);
            this.v = sVar;
            System.arraycopy(this.m.a, 0, sVar.a, 0, 8);
            this.r = 1;
        } else {
            if (this.t > 2147483647L) {
                throw new t("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.v = null;
            this.r = 1;
        }
        return true;
    }

    private void c(com.smartdigimkt.b4.f fVar) throws InterruptedException, IOException {
        int i = ((int) this.t) - this.u;
        s sVar = this.v;
        if (sVar != null) {
            fVar.c(sVar.a, 8, i);
            a(new a.b(this.s, this.v), fVar.d());
        } else {
            fVar.b(i);
        }
        b(fVar.d());
    }

    private static Pair<Integer, com.smartdigimkt.c4.c> d(s sVar) {
        sVar.e(12);
        return Pair.create(Integer.valueOf(sVar.i()), new com.smartdigimkt.c4.c(sVar.B() - 1, sVar.B(), sVar.B(), sVar.i()));
    }

    @Override // com.smartdigimkt.b4.e
    public boolean a(com.smartdigimkt.b4.f fVar) throws InterruptedException, IOException {
        return i.a(fVar);
    }

    @Override // com.smartdigimkt.b4.e
    public void release() {
    }

    public static final class c {
        public final long a;
        public final int b;

        public c(long j, int i) {
            this.a = j;
            this.b = i;
        }
    }

    public e(int i) {
        this(i, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.smartdigimkt.b4.m] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r4v6, types: [boolean] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private boolean e(com.smartdigimkt.b4.f fVar) throws InterruptedException, IOException {
        ?? r17;
        m.a aVar;
        ?? r1;
        int i;
        int iA;
        int i2 = 4;
        int i3 = 1;
        int i4 = 0;
        if (this.r == 3) {
            if (this.B == null) {
                d dVarA = a(this.h);
                if (dVarA == null) {
                    int iD = (int) (this.w - fVar.d());
                    if (iD < 0) {
                        throw new t("Offset to end of mdat was negative.");
                    }
                    fVar.b(iD);
                    a();
                    return false;
                }
                int iD2 = (int) (dVarA.b.g[dVarA.g] - fVar.d());
                if (iD2 < 0) {
                    iD2 = 0;
                }
                fVar.b(iD2);
                this.B = dVarA;
            }
            d dVar = this.B;
            int[] iArr = dVar.b.i;
            int i5 = dVar.e;
            int i6 = iArr[i5];
            this.C = i6;
            if (i5 < dVar.h) {
                fVar.b(i6);
                this.B.e();
                if (!this.B.b()) {
                    this.B = null;
                }
                this.r = 3;
                return true;
            }
            if (dVar.c.g == 1) {
                this.C = i6 - 8;
                fVar.b(8);
            }
            int iC = this.B.c();
            this.D = iC;
            this.C += iC;
            this.r = 4;
            this.E = 0;
        }
        d dVar2 = this.B;
        l lVar = dVar2.b;
        j jVar = dVar2.c;
        ?? r10 = dVar2.a;
        int i7 = dVar2.e;
        long jA = lVar.a(i7) * 1000;
        c0 c0Var = this.l;
        if (c0Var != null) {
            jA = c0Var.a(jA);
        }
        int i8 = jVar.j;
        if (i8 == 0) {
            r17 = 1;
            while (true) {
                int i9 = this.D;
                int i10 = this.C;
                if (i9 >= i10) {
                    break;
                }
                this.D += r10.a(fVar, i10 - i9, false);
            }
        } else {
            byte[] bArr = this.j.a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i11 = i8 + 1;
            int i12 = 4 - i8;
            while (this.D < this.C) {
                int i13 = this.E;
                if (i13 == 0) {
                    fVar.c(bArr, i12, i11);
                    this.j.e(i4);
                    this.E = this.j.B() - i3;
                    this.i.e(i4);
                    r10.a(this.i, i2);
                    r10.a(this.j, i3);
                    this.F = (this.I.length <= 0 || !p.a(jVar.f.f, bArr[i2])) ? i4 : i3;
                    this.D += 5;
                    this.C += i12;
                } else {
                    if (this.F) {
                        this.k.c(i13);
                        fVar.c(this.k.a, i4, this.E);
                        r10.a(this.k, this.E);
                        iA = this.E;
                        s sVar = this.k;
                        int iC2 = p.c(sVar.a, sVar.d());
                        i = i3;
                        this.k.e("video/hevc".equals(jVar.f.f) ? 1 : 0);
                        this.k.d(iC2);
                    } else {
                        i = i3;
                        iA = r10.a(fVar, i13, i4);
                    }
                    this.D += iA;
                    this.E -= iA;
                    i3 = i;
                    i2 = 4;
                    i4 = 0;
                }
            }
            r17 = i3;
        }
        boolean z = lVar.l[i7];
        if (lVar.m) {
            int i14 = (z ? 1 : 0) | 1073741824;
            k kVarA = lVar.o;
            if (kVarA == null) {
                kVarA = jVar.a(lVar.a.a);
            }
            aVar = kVarA.c;
            r1 = i14;
        } else {
            aVar = null;
            r1 = z;
        }
        r10.a(jA, r1 == true ? 1 : 0, this.C, 0, aVar);
        a(jA);
        if (!this.B.b()) {
            this.B = null;
        }
        this.r = 3;
        return r17;
    }

    @Override // com.smartdigimkt.b4.e
    public void a(com.smartdigimkt.b4.g gVar) {
        this.G = gVar;
        j jVar = this.e;
        if (jVar != null) {
            d dVar = new d(gVar.a(0, jVar.b));
            dVar.a(this.e, new com.smartdigimkt.c4.c(0, 0, 0, 0));
            this.h.put(0, dVar);
            b();
            this.G.a();
        }
    }

    public e(int i, @Nullable c0 c0Var) {
        this(i, c0Var, null, null);
    }

    public e(int i, @Nullable c0 c0Var, @Nullable j jVar, @Nullable com.smartdigimkt.a4.e eVar) {
        this(i, c0Var, jVar, eVar, Collections.EMPTY_LIST);
    }

    public e(int i, @Nullable c0 c0Var, @Nullable j jVar, @Nullable com.smartdigimkt.a4.e eVar, List<com.smartdigimkt.w3.m> list) {
        this(i, c0Var, jVar, eVar, list, null);
    }

    public e(int i, @Nullable c0 c0Var, @Nullable j jVar, @Nullable com.smartdigimkt.a4.e eVar, List<com.smartdigimkt.w3.m> list, @Nullable com.smartdigimkt.b4.m mVar) {
        this.d = i | (jVar != null ? 8 : 0);
        this.l = c0Var;
        this.e = jVar;
        this.g = eVar;
        this.f = Collections.unmodifiableList(list);
        this.q = mVar;
        this.m = new s(16);
        this.i = new s(p.b);
        this.j = new s(5);
        this.k = new s();
        this.n = new byte[16];
        this.o = new ArrayDeque<>();
        this.p = new ArrayDeque<>();
        this.h = new SparseArray<>();
        this.z = -9223372036854775807L;
        this.y = -9223372036854775807L;
        this.A = -9223372036854775807L;
        a();
    }

    private void c(a.C0719a c0719a) throws t {
        int i = 0;
        com.smartdigimkt.p4.a.b(this.e == null, "Unexpected moov box.");
        com.smartdigimkt.a4.e eVarA = this.g;
        if (eVarA == null) {
            eVarA = a(c0719a.W0);
        }
        com.smartdigimkt.a4.e eVar = eVarA;
        a.C0719a c0719aE = c0719a.e(com.smartdigimkt.c4.a.S);
        SparseArray<com.smartdigimkt.c4.c> sparseArray = new SparseArray<>();
        int size = c0719aE.W0.size();
        long jB = -9223372036854775807L;
        for (int i2 = 0; i2 < size; i2++) {
            a.b bVar = c0719aE.W0.get(i2);
            int i3 = bVar.a;
            if (i3 == com.smartdigimkt.c4.a.E) {
                Pair<Integer, com.smartdigimkt.c4.c> pairD = d(bVar.V0);
                sparseArray.put(((Integer) pairD.first).intValue(), (com.smartdigimkt.c4.c) pairD.second);
            } else if (i3 == com.smartdigimkt.c4.a.T) {
                jB = b(bVar.V0);
            }
        }
        SparseArray sparseArray2 = new SparseArray();
        int size2 = c0719a.X0.size();
        for (int i4 = 0; i4 < size2; i4++) {
            a.C0719a c0719a2 = c0719a.X0.get(i4);
            if (c0719a2.a == com.smartdigimkt.c4.a.J) {
                j jVarA = com.smartdigimkt.c4.b.a(c0719a2, c0719a.f(com.smartdigimkt.c4.a.I), jB, eVar, (this.d & 16) != 0, false);
                if (jVarA != null) {
                    sparseArray2.put(jVarA.a, jVarA);
                }
            }
        }
        int size3 = sparseArray2.size();
        if (this.h.size() == 0) {
            while (i < size3) {
                j jVar = (j) sparseArray2.valueAt(i);
                d dVar = new d(this.G.a(i, jVar.b));
                dVar.a(jVar, a(sparseArray, jVar.a));
                this.h.put(jVar.a, dVar);
                this.z = Math.max(this.z, jVar.e);
                i++;
            }
            b();
            this.G.a();
            return;
        }
        com.smartdigimkt.p4.a.b(this.h.size() == size3);
        while (i < size3) {
            j jVar2 = (j) sparseArray2.valueAt(i);
            this.h.get(jVar2.a).a(jVar2, a(sparseArray, jVar2.a));
            i++;
        }
    }

    private void d(com.smartdigimkt.b4.f fVar) throws InterruptedException, IOException {
        int size = this.h.size();
        d dVarValueAt = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            l lVar = this.h.valueAt(i).b;
            if (lVar.r) {
                long j2 = lVar.d;
                if (j2 < j) {
                    dVarValueAt = this.h.valueAt(i);
                    j = j2;
                }
            }
        }
        if (dVarValueAt == null) {
            this.r = 3;
            return;
        }
        int iD = (int) (j - fVar.d());
        if (iD >= 0) {
            fVar.b(iD);
            dVarValueAt.b.a(fVar);
            return;
        }
        throw new t("Offset to encryption data was negative.");
    }

    @Override // com.smartdigimkt.b4.e
    public void a(long j, long j2) {
        int size = this.h.size();
        for (int i = 0; i < size; i++) {
            this.h.valueAt(i).d();
        }
        this.p.clear();
        this.x = 0;
        this.y = j2;
        this.o.clear();
        a();
    }

    @Override // com.smartdigimkt.b4.e
    public int a(com.smartdigimkt.b4.f fVar, com.smartdigimkt.b4.j jVar) throws InterruptedException, IOException {
        while (true) {
            int i = this.r;
            if (i != 0) {
                if (i == 1) {
                    c(fVar);
                } else if (i != 2) {
                    if (e(fVar)) {
                        return 0;
                    }
                } else {
                    d(fVar);
                }
            } else if (!b(fVar)) {
                return -1;
            }
        }
    }

    private void a() {
        this.r = 0;
        this.u = 0;
    }

    private void a(a.b bVar, long j) throws t {
        if (!this.o.isEmpty()) {
            this.o.peek().a(bVar);
            return;
        }
        int i = bVar.a;
        if (i == com.smartdigimkt.c4.a.G) {
            Pair<Long, com.smartdigimkt.b4.a> pairA = a(bVar.V0, j);
            this.A = ((Long) pairA.first).longValue();
            this.G.a((com.smartdigimkt.b4.k) pairA.second);
            this.J = true;
            return;
        }
        if (i == com.smartdigimkt.c4.a.M0) {
            a(bVar.V0);
        }
    }

    private void a(a.C0719a c0719a) throws t {
        int i = c0719a.a;
        if (i == com.smartdigimkt.c4.a.H) {
            c(c0719a);
        } else if (i == com.smartdigimkt.c4.a.Q) {
            b(c0719a);
        } else {
            if (this.o.isEmpty()) {
                return;
            }
            this.o.peek().a(c0719a);
        }
    }

    private com.smartdigimkt.c4.c a(SparseArray<com.smartdigimkt.c4.c> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return (com.smartdigimkt.c4.c) com.smartdigimkt.p4.a.a(sparseArray.get(i));
    }

    private static long c(s sVar) {
        sVar.e(8);
        return com.smartdigimkt.c4.a.c(sVar.i()) == 1 ? sVar.C() : sVar.z();
    }

    private void a(s sVar) {
        com.smartdigimkt.b4.m[] mVarArr = this.H;
        if (mVarArr == null || mVarArr.length == 0) {
            return;
        }
        sVar.e(12);
        int iA = sVar.a();
        sVar.u();
        sVar.u();
        long jC = f0.c(sVar.z(), 1000000L, sVar.z());
        for (com.smartdigimkt.b4.m mVar : this.H) {
            sVar.e(12);
            mVar.a(sVar, iA);
        }
        long j = this.A;
        if (j != -9223372036854775807L) {
            long jA = j + jC;
            c0 c0Var = this.l;
            if (c0Var != null) {
                jA = c0Var.a(jA);
            }
            long j2 = jA;
            for (com.smartdigimkt.b4.m mVar2 : this.H) {
                mVar2.a(j2, 1, iA, 0, null);
            }
            return;
        }
        this.p.addLast(new c(jC, iA));
        this.x += iA;
    }

    private void b(long j) throws t {
        while (!this.o.isEmpty() && this.o.peek().V0 == j) {
            a(this.o.pop());
        }
        a();
    }

    private void b(a.C0719a c0719a) throws t {
        a(c0719a, this.h, this.d, this.n);
        com.smartdigimkt.a4.e eVarA = this.g != null ? null : a(c0719a.W0);
        if (eVarA != null) {
            int size = this.h.size();
            for (int i = 0; i < size; i++) {
                this.h.valueAt(i).a(eVarA);
            }
        }
        if (this.y != -9223372036854775807L) {
            int size2 = this.h.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.h.valueAt(i2).a(this.y);
            }
            this.y = -9223372036854775807L;
        }
    }

    private static void a(a.C0719a c0719a, SparseArray<d> sparseArray, int i, byte[] bArr) throws t {
        int size = c0719a.X0.size();
        for (int i2 = 0; i2 < size; i2++) {
            a.C0719a c0719a2 = c0719a.X0.get(i2);
            if (c0719a2.a == com.smartdigimkt.c4.a.R) {
                b(c0719a2, sparseArray, i, bArr);
            }
        }
    }

    private void b() {
        int i;
        if (this.H == null) {
            com.smartdigimkt.b4.m[] mVarArr = new com.smartdigimkt.b4.m[2];
            this.H = mVarArr;
            com.smartdigimkt.b4.m mVar = this.q;
            if (mVar != null) {
                mVarArr[0] = mVar;
                i = 1;
            } else {
                i = 0;
            }
            if ((this.d & 4) != 0) {
                mVarArr[i] = this.G.a(this.h.size(), 4);
                i++;
            }
            com.smartdigimkt.b4.m[] mVarArr2 = (com.smartdigimkt.b4.m[]) Arrays.copyOf(this.H, i);
            this.H = mVarArr2;
            for (com.smartdigimkt.b4.m mVar2 : mVarArr2) {
                mVar2.a(T);
            }
        }
        if (this.I == null) {
            this.I = new com.smartdigimkt.b4.m[this.f.size()];
            for (int i2 = 0; i2 < this.I.length; i2++) {
                com.smartdigimkt.b4.m mVarA = this.G.a(this.h.size() + 1 + i2, 3);
                mVarA.a(this.f.get(i2));
                this.I[i2] = mVarA;
            }
        }
    }

    private static void a(a.C0719a c0719a, d dVar, long j, int i) {
        d dVar2;
        long j2;
        int i2;
        List<a.b> list = c0719a.W0;
        int size = list.size();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            a.b bVar = list.get(i6);
            if (bVar.a == com.smartdigimkt.c4.a.F) {
                s sVar = bVar.V0;
                sVar.e(12);
                int iB = sVar.B();
                if (iB > 0) {
                    i5 += iB;
                    i4++;
                }
            }
        }
        dVar.g = 0;
        dVar.f = 0;
        dVar.e = 0;
        dVar.b.a(i4, i5);
        int i7 = 0;
        int iA = 0;
        while (i3 < size) {
            a.b bVar2 = list.get(i3);
            if (bVar2.a == com.smartdigimkt.c4.a.F) {
                s sVar2 = bVar2.V0;
                dVar2 = dVar;
                j2 = j;
                i2 = i;
                iA = a(dVar2, i7, j2, i2, sVar2, iA);
                i7++;
            } else {
                dVar2 = dVar;
                j2 = j;
                i2 = i;
            }
            i3++;
            dVar = dVar2;
            j = j2;
            i = i2;
        }
    }

    private static void a(k kVar, s sVar, l lVar) throws t {
        int i;
        int i2 = kVar.d;
        sVar.e(8);
        if ((com.smartdigimkt.c4.a.b(sVar.i()) & 1) == 1) {
            sVar.f(8);
        }
        int iX = sVar.x();
        int iB = sVar.B();
        if (iB == lVar.f) {
            if (iX == 0) {
                boolean[] zArr = lVar.n;
                i = 0;
                for (int i3 = 0; i3 < iB; i3++) {
                    int iX2 = sVar.x();
                    i += iX2;
                    zArr[i3] = iX2 > i2;
                }
            } else {
                i = iX * iB;
                Arrays.fill(lVar.n, 0, iB, iX > i2);
            }
            lVar.b(i);
            return;
        }
        throw new t("Length mismatch: " + iB + ", " + lVar.f);
    }

    private static long b(s sVar) {
        sVar.e(8);
        return com.smartdigimkt.c4.a.c(sVar.i()) == 0 ? sVar.z() : sVar.C();
    }

    private static void b(a.C0719a c0719a, SparseArray<d> sparseArray, int i, byte[] bArr) throws t {
        d dVarA = a(c0719a.f(com.smartdigimkt.c4.a.D).V0, sparseArray);
        if (dVarA == null) {
            return;
        }
        l lVar = dVarA.b;
        long jC = lVar.s;
        dVarA.d();
        int i2 = com.smartdigimkt.c4.a.C;
        if (c0719a.f(i2) != null && (i & 2) == 0) {
            jC = c(c0719a.f(i2).V0);
        }
        a(c0719a, dVarA, jC, i);
        k kVarA = dVarA.c.a(lVar.a.a);
        a.b bVarF = c0719a.f(com.smartdigimkt.c4.a.i0);
        if (bVarF != null) {
            a(kVarA, bVarF.V0, lVar);
        }
        a.b bVarF2 = c0719a.f(com.smartdigimkt.c4.a.j0);
        if (bVarF2 != null) {
            a(bVarF2.V0, lVar);
        }
        a.b bVarF3 = c0719a.f(com.smartdigimkt.c4.a.n0);
        if (bVarF3 != null) {
            b(bVarF3.V0, lVar);
        }
        a.b bVarF4 = c0719a.f(com.smartdigimkt.c4.a.k0);
        a.b bVarF5 = c0719a.f(com.smartdigimkt.c4.a.l0);
        if (bVarF4 != null && bVarF5 != null) {
            a(bVarF4.V0, bVarF5.V0, kVarA != null ? kVarA.b : null, lVar);
        }
        int size = c0719a.W0.size();
        for (int i3 = 0; i3 < size; i3++) {
            a.b bVar = c0719a.W0.get(i3);
            if (bVar.a == com.smartdigimkt.c4.a.m0) {
                a(bVar.V0, lVar, bArr);
            }
        }
    }

    private static void a(s sVar, l lVar) throws t {
        sVar.e(8);
        int i = sVar.i();
        if ((com.smartdigimkt.c4.a.b(i) & 1) == 1) {
            sVar.f(8);
        }
        int iB = sVar.B();
        if (iB == 1) {
            lVar.d += com.smartdigimkt.c4.a.c(i) == 0 ? sVar.z() : sVar.C();
        } else {
            throw new t("Unexpected saio entry count: " + iB);
        }
    }

    private static d a(s sVar, SparseArray<d> sparseArray) {
        sVar.e(8);
        int iB = com.smartdigimkt.c4.a.b(sVar.i());
        d dVarB = b(sparseArray, sVar.i());
        if (dVarB == null) {
            return null;
        }
        if ((iB & 1) != 0) {
            long jC = sVar.C();
            l lVar = dVarB.b;
            lVar.c = jC;
            lVar.d = jC;
        }
        com.smartdigimkt.c4.c cVar = dVarB.d;
        dVarB.b.a = new com.smartdigimkt.c4.c((iB & 2) != 0 ? sVar.B() - 1 : cVar.a, (iB & 8) != 0 ? sVar.B() : cVar.b, (iB & 16) != 0 ? sVar.B() : cVar.c, (iB & 32) != 0 ? sVar.B() : cVar.d);
        return dVarB;
    }

    @Nullable
    private static d b(SparseArray<d> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return sparseArray.get(i);
    }

    private static void b(s sVar, l lVar) throws t {
        a(sVar, 0, lVar);
    }

    private static boolean b(int i) {
        return i == com.smartdigimkt.c4.a.Y || i == com.smartdigimkt.c4.a.X || i == com.smartdigimkt.c4.a.I || i == com.smartdigimkt.c4.a.G || i == com.smartdigimkt.c4.a.Z || i == com.smartdigimkt.c4.a.C || i == com.smartdigimkt.c4.a.D || i == com.smartdigimkt.c4.a.U || i == com.smartdigimkt.c4.a.E || i == com.smartdigimkt.c4.a.F || i == com.smartdigimkt.c4.a.a0 || i == com.smartdigimkt.c4.a.i0 || i == com.smartdigimkt.c4.a.j0 || i == com.smartdigimkt.c4.a.n0 || i == com.smartdigimkt.c4.a.m0 || i == com.smartdigimkt.c4.a.k0 || i == com.smartdigimkt.c4.a.l0 || i == com.smartdigimkt.c4.a.W || i == com.smartdigimkt.c4.a.T || i == com.smartdigimkt.c4.a.M0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int a(d dVar, int i, long j, int i2, s sVar, int i3) {
        int i4;
        int i5;
        long j2;
        int i6;
        int iB;
        int i7;
        int i8;
        int i9;
        int i10;
        sVar.e(8);
        int iB2 = com.smartdigimkt.c4.a.b(sVar.i());
        j jVar = dVar.c;
        l lVar = dVar.b;
        com.smartdigimkt.c4.c cVar = lVar.a;
        lVar.h[i] = sVar.B();
        long[] jArr = lVar.g;
        long j3 = lVar.c;
        jArr[i] = j3;
        if ((iB2 & 1) != 0) {
            jArr[i] = j3 + ((long) sVar.i());
        }
        boolean z = (iB2 & 4) != 0;
        int iB3 = cVar.d;
        if (z) {
            iB3 = sVar.B();
        }
        boolean z2 = (iB2 & 256) != 0;
        boolean z3 = (iB2 & 512) != 0;
        boolean z4 = (iB2 & 1024) != 0;
        boolean z5 = (iB2 & 2048) != 0;
        long[] jArr2 = jVar.h;
        long jC = 0;
        if (jArr2 != null && jArr2.length == 1 && jArr2[0] == 0) {
            i4 = 0;
            i5 = 1;
            jC = f0.c(jVar.i[0], 1000L, jVar.c);
        } else {
            i4 = 0;
            i5 = 1;
        }
        int[] iArr = lVar.i;
        int[] iArr2 = lVar.j;
        long[] jArr3 = lVar.k;
        int i11 = i5;
        boolean[] zArr = lVar.l;
        boolean z6 = z5;
        int i12 = (jVar.b != 2 || (i2 & 1) == 0) ? i4 : i11;
        int i13 = i3 + lVar.h[i];
        boolean z7 = z;
        long j4 = jVar.c;
        if (i > 0) {
            i6 = i3;
            j2 = lVar.s;
        } else {
            j2 = j;
            i6 = i3;
        }
        while (i6 < i13) {
            if (z2) {
                iB = sVar.B();
            } else {
                iB = cVar.b;
            }
            int iB4 = z3 ? sVar.B() : cVar.c;
            if (i6 == 0 && z7) {
                i7 = i12;
                i8 = iB3;
            } else if (z4) {
                i7 = i12;
                i8 = sVar.i();
            } else {
                i7 = i12;
                i8 = cVar.d;
            }
            if (z6) {
                i9 = i8;
                i10 = i13;
                iArr2[i6] = (int) ((((long) sVar.i()) * 1000) / j4);
            } else {
                i9 = i8;
                i10 = i13;
                iArr2[i6] = i4;
            }
            long j5 = j2;
            jArr3[i6] = f0.c(j2, 1000L, j4) - jC;
            iArr[i6] = iB4;
            zArr[i6] = (((i9 >> 16) & 1) == 0 && (i7 == 0 || i6 == 0)) ? i11 : i4;
            j2 = j5 + ((long) iB);
            i6++;
            i12 = i7;
            i13 = i10;
        }
        int i14 = i13;
        lVar.s = j2;
        return i14;
    }

    private static void a(s sVar, l lVar, byte[] bArr) throws t {
        sVar.e(8);
        sVar.a(bArr, 0, 16);
        if (Arrays.equals(bArr, S)) {
            a(sVar, 16, lVar);
        }
    }

    private static void a(s sVar, int i, l lVar) throws t {
        sVar.e(i + 8);
        int iB = com.smartdigimkt.c4.a.b(sVar.i());
        if ((iB & 1) == 0) {
            boolean z = (iB & 2) != 0;
            int iB2 = sVar.B();
            if (iB2 == lVar.f) {
                Arrays.fill(lVar.n, 0, iB2, z);
                lVar.b(sVar.a());
                lVar.a(sVar);
                return;
            } else {
                throw new t("Length mismatch: " + iB2 + ", " + lVar.f);
            }
        }
        throw new t("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    private static void a(s sVar, s sVar2, String str, l lVar) throws t {
        byte[] bArr;
        sVar.e(8);
        int i = sVar.i();
        int i2 = sVar.i();
        int i3 = R;
        if (i2 != i3) {
            return;
        }
        if (com.smartdigimkt.c4.a.c(i) == 1) {
            sVar.f(4);
        }
        if (sVar.i() == 1) {
            sVar2.e(8);
            int i4 = sVar2.i();
            if (sVar2.i() != i3) {
                return;
            }
            int iC = com.smartdigimkt.c4.a.c(i4);
            if (iC == 1) {
                if (sVar2.z() == 0) {
                    throw new t("Variable length description in sgpd found (unsupported)");
                }
            } else if (iC >= 2) {
                sVar2.f(4);
            }
            if (sVar2.z() == 1) {
                sVar2.f(1);
                int iX = sVar2.x();
                int i5 = (iX & 240) >> 4;
                int i6 = iX & 15;
                boolean z = sVar2.x() == 1;
                if (z) {
                    int iX2 = sVar2.x();
                    byte[] bArr2 = new byte[16];
                    sVar2.a(bArr2, 0, 16);
                    if (z && iX2 == 0) {
                        int iX3 = sVar2.x();
                        bArr = new byte[iX3];
                        sVar2.a(bArr, 0, iX3);
                    } else {
                        bArr = null;
                    }
                    byte[] bArr3 = bArr;
                    lVar.m = true;
                    lVar.o = new k(z, str, iX2, bArr2, i5, i6, bArr3);
                    return;
                }
                return;
            }
            throw new t("Entry count in sgpd != 1 (unsupported).");
        }
        throw new t("Entry count in sbgp != 1 (unsupported).");
    }

    private static Pair<Long, com.smartdigimkt.b4.a> a(s sVar, long j) throws t {
        long jC;
        long jC2;
        sVar.e(8);
        int iC = com.smartdigimkt.c4.a.c(sVar.i());
        sVar.f(4);
        long jZ = sVar.z();
        if (iC == 0) {
            jC = sVar.z();
            jC2 = sVar.z();
        } else {
            jC = sVar.C();
            jC2 = sVar.C();
        }
        long j2 = j + jC2;
        long jC3 = f0.c(jC, 1000000L, jZ);
        sVar.f(2);
        int iD = sVar.D();
        int[] iArr = new int[iD];
        long[] jArr = new long[iD];
        long[] jArr2 = new long[iD];
        long[] jArr3 = new long[iD];
        long j3 = j2;
        long jC4 = jC3;
        int i = 0;
        while (i < iD) {
            int i2 = sVar.i();
            if ((Integer.MIN_VALUE & i2) == 0) {
                long jZ2 = sVar.z();
                iArr[i] = i2 & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = jC4;
                jC += jZ2;
                long[] jArr4 = jArr3;
                jC4 = f0.c(jC, 1000000L, jZ);
                jArr2[i] = jC4 - jArr4[i];
                sVar.f(4);
                j3 += (long) iArr[i];
                i++;
                jArr3 = jArr4;
            } else {
                throw new t("Unhandled indirect reference");
            }
        }
        return Pair.create(Long.valueOf(jC3), new com.smartdigimkt.b4.a(iArr, jArr, jArr2, jArr3));
    }

    private void a(long j) {
        while (!this.p.isEmpty()) {
            c cVarRemoveFirst = this.p.removeFirst();
            this.x -= cVarRemoveFirst.b;
            long jA = cVarRemoveFirst.a + j;
            c0 c0Var = this.l;
            if (c0Var != null) {
                jA = c0Var.a(jA);
            }
            long j2 = jA;
            for (com.smartdigimkt.b4.m mVar : this.H) {
                mVar.a(j2, 1, cVarRemoveFirst.b, this.x, null);
            }
        }
    }

    private static d a(SparseArray<d> sparseArray) {
        int size = sparseArray.size();
        d dVar = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            d dVarValueAt = sparseArray.valueAt(i);
            int i2 = dVarValueAt.g;
            l lVar = dVarValueAt.b;
            if (i2 != lVar.e) {
                long j2 = lVar.g[i2];
                if (j2 < j) {
                    dVar = dVarValueAt;
                    j = j2;
                }
            }
        }
        return dVar;
    }

    private static com.smartdigimkt.a4.e a(List<a.b> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            a.b bVar = list.get(i);
            if (bVar.a == com.smartdigimkt.c4.a.a0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = bVar.V0.a;
                UUID uuidB = h.b(bArr);
                if (uuidB != null) {
                    arrayList.add(new e.b(uuidB, "video/mp4", bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new com.smartdigimkt.a4.e(arrayList);
    }

    private static boolean a(int i) {
        return i == com.smartdigimkt.c4.a.H || i == com.smartdigimkt.c4.a.J || i == com.smartdigimkt.c4.a.K || i == com.smartdigimkt.c4.a.L || i == com.smartdigimkt.c4.a.M || i == com.smartdigimkt.c4.a.Q || i == com.smartdigimkt.c4.a.R || i == com.smartdigimkt.c4.a.S || i == com.smartdigimkt.c4.a.V;
    }
}
