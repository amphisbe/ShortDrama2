package com.smartdigimkt.j4;

import androidx.annotation.Nullable;
import com.smartdigimkt.j4.s;
import com.smartdigimkt.w3.e0;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class e extends f<Void> {
    private final s j0;
    private final long k0;
    private final long l0;
    private final boolean m0;
    private final boolean n0;
    private final boolean o0;
    private final ArrayList<d> p0;
    private final e0.c q0;

    @Nullable
    private Object r0;
    private a s0;
    private b t0;
    private long u0;
    private long v0;

    public static final class b extends IOException {
        public static final int b = 0;
        public static final int c = 1;
        public static final int d = 2;
        public final int a;

        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        public b(int i) {
            super("Illegal clipping: " + a(i));
            this.a = i;
        }

        private static String a(int i) {
            return i != 0 ? i != 1 ? i != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count";
        }
    }

    public e(s sVar, long j, long j2) {
        this(sVar, j, j2, true, false, false);
    }

    public static final class a extends p {
        private final long c;
        private final long d;
        private final long e;
        private final boolean f;

        @Override // com.smartdigimkt.j4.p, com.smartdigimkt.w3.e0
        public e0.c a(int i, e0.c cVar, boolean z, long j) {
            this.b.a(0, cVar, z, 0L);
            long j2 = cVar.j;
            long j3 = this.c;
            cVar.j = j2 + j3;
            cVar.i = this.e;
            cVar.e = this.f;
            long j4 = cVar.h;
            if (j4 != -9223372036854775807L) {
                long jMax = Math.max(j4, j3);
                cVar.h = jMax;
                long j5 = this.d;
                if (j5 != -9223372036854775807L) {
                    jMax = Math.min(jMax, j5);
                }
                cVar.h = jMax - this.c;
            }
            long jB = com.smartdigimkt.w3.b.b(this.c);
            long j6 = cVar.b;
            if (j6 != -9223372036854775807L) {
                cVar.b = j6 + jB;
            }
            long j7 = cVar.c;
            if (j7 != -9223372036854775807L) {
                cVar.c = j7 + jB;
            }
            return cVar;
        }

        public a(com.smartdigimkt.w3.e0 e0Var, long j, long j2) throws b {
            long jMax;
            super(e0Var);
            boolean z = false;
            if (e0Var.a() == 1) {
                e0.c cVarA = e0Var.a(0, new e0.c(), false);
                long jMax2 = Math.max(0L, j);
                if (j2 == Long.MIN_VALUE) {
                    jMax = cVarA.i;
                } else {
                    jMax = Math.max(0L, j2);
                }
                long j3 = cVarA.i;
                if (j3 != -9223372036854775807L) {
                    jMax = jMax > j3 ? j3 : jMax;
                    if (jMax2 != 0 && !cVarA.d) {
                        throw new b(1);
                    }
                    if (jMax2 > jMax) {
                        throw new b(2);
                    }
                }
                this.c = jMax2;
                this.d = jMax;
                this.e = jMax != -9223372036854775807L ? jMax - jMax2 : -9223372036854775807L;
                if (cVarA.e && (jMax == -9223372036854775807L || (j3 != -9223372036854775807L && jMax == j3))) {
                    z = true;
                }
                this.f = z;
                return;
            }
            throw new b(0);
        }

        @Override // com.smartdigimkt.j4.p, com.smartdigimkt.w3.e0
        public e0.b a(int i, e0.b bVar, boolean z) {
            this.b.a(0, bVar, z);
            long jF = bVar.f() - this.c;
            long j = this.e;
            return bVar.a(bVar.a, bVar.b, 0, j != -9223372036854775807L ? j - jF : -9223372036854775807L, jF);
        }
    }

    @Deprecated
    public e(s sVar, long j, long j2, boolean z) {
        this(sVar, j, j2, z, false, false);
    }

    @Override // com.smartdigimkt.j4.f, com.smartdigimkt.j4.s
    public void b() throws IOException {
        b bVar = this.t0;
        if (bVar != null) {
            throw bVar;
        }
        super.b();
    }

    public e(s sVar, long j) {
        this(sVar, 0L, j, true, false, true);
    }

    @Override // com.smartdigimkt.j4.f, com.smartdigimkt.j4.c
    public void a(com.smartdigimkt.w3.h hVar, boolean z) {
        super.a(hVar, z);
        a((Object) null, this.j0);
    }

    @Override // com.smartdigimkt.j4.f, com.smartdigimkt.j4.c
    public void g() {
        super.g();
        this.t0 = null;
        this.s0 = null;
    }

    public e(s sVar, long j, long j2, boolean z, boolean z2, boolean z3) {
        com.smartdigimkt.p4.a.a(j >= 0);
        this.j0 = (s) com.smartdigimkt.p4.a.a(sVar);
        this.k0 = j;
        this.l0 = j2;
        this.m0 = z;
        this.n0 = z2;
        this.o0 = z3;
        this.p0 = new ArrayList<>();
        this.q0 = new e0.c();
    }

    @Override // com.smartdigimkt.j4.s
    public r a(s.a aVar, com.smartdigimkt.n4.b bVar) {
        d dVar = new d(this.j0.a(aVar, bVar), this.m0, this.u0, this.v0);
        this.p0.add(dVar);
        return dVar;
    }

    @Override // com.smartdigimkt.j4.s
    public void a(r rVar) {
        com.smartdigimkt.p4.a.b(this.p0.remove(rVar));
        this.j0.a(((d) rVar).X);
        if (!this.p0.isEmpty() || this.n0) {
            return;
        }
        a(this.s0.b);
    }

    @Override // com.smartdigimkt.j4.f
    public void a(Void r1, s sVar, com.smartdigimkt.w3.e0 e0Var, @Nullable Object obj) {
        if (this.t0 != null) {
            return;
        }
        this.r0 = obj;
        a(e0Var);
    }

    private void a(com.smartdigimkt.w3.e0 e0Var) {
        long j;
        long j2;
        e0Var.a(0, this.q0);
        long jF = this.q0.f();
        if (this.s0 != null && !this.p0.isEmpty() && !this.n0) {
            long j3 = this.u0 - jF;
            j2 = this.l0 != Long.MIN_VALUE ? this.v0 - jF : Long.MIN_VALUE;
            j = j3;
        } else {
            long j4 = this.k0;
            long j5 = this.l0;
            if (this.o0) {
                long jB = this.q0.b();
                j4 += jB;
                j5 += jB;
            }
            this.u0 = jF + j4;
            this.v0 = this.l0 != Long.MIN_VALUE ? jF + j5 : Long.MIN_VALUE;
            int size = this.p0.size();
            for (int i = 0; i < size; i++) {
                this.p0.get(i).a(this.u0, this.v0);
            }
            j = j4;
            j2 = j5;
        }
        try {
            a aVar = new a(e0Var, j, j2);
            this.s0 = aVar;
            a(aVar, this.r0);
        } catch (b e) {
            this.t0 = e;
        }
    }

    @Override // com.smartdigimkt.j4.f
    public long a(Void r7, long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long jB = com.smartdigimkt.w3.b.b(this.k0);
        long jMax = Math.max(0L, j - jB);
        long j2 = this.l0;
        return j2 != Long.MIN_VALUE ? Math.min(com.smartdigimkt.w3.b.b(j2) - jB, jMax) : jMax;
    }
}
