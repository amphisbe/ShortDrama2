package com.smartdigimkt.j4;

import com.smartdigimkt.j4.r;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class d implements r, r.a {
    public final r X;
    private r.a Y;
    private a[] Z = new a[0];
    private long e0;
    long f0;
    long g0;

    public final class a implements y {
        public final y X;
        private boolean Y;

        @Override // com.smartdigimkt.j4.y
        public void a() throws IOException {
            this.X.a();
        }

        public void b() {
            this.Y = false;
        }

        public a(y yVar) {
            this.X = yVar;
        }

        @Override // com.smartdigimkt.j4.y
        public int a(com.smartdigimkt.w3.n nVar, com.smartdigimkt.z3.e eVar, boolean z) {
            if (d.this.a()) {
                return -3;
            }
            if (this.Y) {
                eVar.d(4);
                return -4;
            }
            int iA = this.X.a(nVar, eVar, z);
            if (iA == -5) {
                com.smartdigimkt.w3.m mVar = nVar.a;
                int i = mVar.v;
                if (i != 0 || mVar.w != 0) {
                    d dVar = d.this;
                    if (dVar.f0 != 0) {
                        i = 0;
                    }
                    nVar.a = mVar.a(i, dVar.g0 == Long.MIN_VALUE ? mVar.w : 0);
                }
                return -5;
            }
            d dVar2 = d.this;
            long j = dVar2.g0;
            if (j == Long.MIN_VALUE || ((iA != -4 || eVar.d < j) && !(iA == -3 && dVar2.c() == Long.MIN_VALUE))) {
                return iA;
            }
            eVar.a();
            eVar.d(4);
            this.Y = true;
            return -4;
        }

        @Override // com.smartdigimkt.j4.y
        public int d(long j) {
            if (d.this.a()) {
                return -3;
            }
            return this.X.d(j);
        }

        @Override // com.smartdigimkt.j4.y
        public boolean isReady() {
            return !d.this.a() && this.X.isReady();
        }
    }

    @Override // com.smartdigimkt.j4.r, com.smartdigimkt.j4.z
    public void b(long j) {
        this.X.b(j);
    }

    @Override // com.smartdigimkt.j4.r, com.smartdigimkt.j4.z
    public long c() {
        long jC = this.X.c();
        if (jC != Long.MIN_VALUE) {
            long j = this.g0;
            if (j == Long.MIN_VALUE || jC < j) {
                return jC;
            }
        }
        return Long.MIN_VALUE;
    }

    public void a(long j, long j2) {
        this.f0 = j;
        this.g0 = j2;
    }

    @Override // com.smartdigimkt.j4.r, com.smartdigimkt.j4.z
    public long b() {
        long jB = this.X.b();
        if (jB != Long.MIN_VALUE) {
            long j = this.g0;
            if (j == Long.MIN_VALUE || jB < j) {
                return jB;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.smartdigimkt.j4.r
    public f0 f() {
        return this.X.f();
    }

    @Override // com.smartdigimkt.j4.r
    public void g() throws IOException {
        this.X.g();
    }

    public d(r rVar, boolean z, long j, long j2) {
        long j3;
        this.X = rVar;
        if (z) {
            j3 = j;
        } else {
            j3 = -9223372036854775807L;
        }
        this.e0 = j3;
        this.f0 = j;
        this.g0 = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    @Override // com.smartdigimkt.j4.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long c(long r6) {
        /*
            r5 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.e0 = r0
            com.smartdigimkt.j4.d$a[] r0 = r5.Z
            int r1 = r0.length
            r2 = 0
            r3 = r2
        Lc:
            if (r3 >= r1) goto L18
            r4 = r0[r3]
            if (r4 == 0) goto L15
            r4.b()
        L15:
            int r3 = r3 + 1
            goto Lc
        L18:
            com.smartdigimkt.j4.r r0 = r5.X
            long r0 = r0.c(r6)
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 == 0) goto L34
            long r6 = r5.f0
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 < 0) goto L35
            long r6 = r5.g0
            r3 = -9223372036854775808
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 == 0) goto L34
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 > 0) goto L35
        L34:
            r2 = 1
        L35:
            com.smartdigimkt.p4.a.b(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.j4.d.c(long):long");
    }

    @Override // com.smartdigimkt.j4.r
    public long e() {
        boolean z;
        if (a()) {
            long j = this.e0;
            this.e0 = -9223372036854775807L;
            long jE = e();
            if (jE != -9223372036854775807L) {
                return jE;
            }
            return j;
        }
        long jE2 = this.X.e();
        if (jE2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        boolean z2 = false;
        if (jE2 >= this.f0) {
            z = true;
        } else {
            z = false;
        }
        com.smartdigimkt.p4.a.b(z);
        long j2 = this.g0;
        if (j2 == Long.MIN_VALUE || jE2 <= j2) {
            z2 = true;
        }
        com.smartdigimkt.p4.a.b(z2);
        return jE2;
    }

    @Override // com.smartdigimkt.j4.r
    public void a(r.a aVar, long j) {
        this.Y = aVar;
        this.X.a(this, j);
    }

    @Override // com.smartdigimkt.j4.z.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(r rVar) {
        this.Y.a(this);
    }

    private com.smartdigimkt.w3.c0 b(long j, com.smartdigimkt.w3.c0 c0Var) {
        long jB = com.smartdigimkt.p4.f0.b(c0Var.a, 0L, j - this.f0);
        long j2 = c0Var.b;
        long j3 = this.g0;
        long jB2 = com.smartdigimkt.p4.f0.b(j2, 0L, j3 == Long.MIN_VALUE ? Long.MAX_VALUE : j3 - j);
        return (jB == c0Var.a && jB2 == c0Var.b) ? c0Var : new com.smartdigimkt.w3.c0(jB, jB2);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    @Override // com.smartdigimkt.j4.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long a(com.smartdigimkt.m4.f[] r10, boolean[] r11, com.smartdigimkt.j4.y[] r12, boolean[] r13, long r14) {
        /*
            r9 = this;
            int r0 = r12.length
            com.smartdigimkt.j4.d$a[] r0 = new com.smartdigimkt.j4.d.a[r0]
            r9.Z = r0
            int r0 = r12.length
            com.smartdigimkt.j4.y[] r4 = new com.smartdigimkt.j4.y[r0]
            r0 = 0
            r1 = r0
        La:
            int r2 = r12.length
            r8 = 0
            if (r1 >= r2) goto L1f
            com.smartdigimkt.j4.d$a[] r2 = r9.Z
            r3 = r12[r1]
            com.smartdigimkt.j4.d$a r3 = (com.smartdigimkt.j4.d.a) r3
            r2[r1] = r3
            if (r3 == 0) goto L1a
            com.smartdigimkt.j4.y r8 = r3.X
        L1a:
            r4[r1] = r8
            int r1 = r1 + 1
            goto La
        L1f:
            com.smartdigimkt.j4.r r1 = r9.X
            r2 = r10
            r3 = r11
            r5 = r13
            r6 = r14
            long r10 = r1.a(r2, r3, r4, r5, r6)
            boolean r13 = r9.a()
            if (r13 == 0) goto L3d
            long r13 = r9.f0
            int r15 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            if (r15 != 0) goto L3d
            boolean r13 = a(r13, r2)
            if (r13 == 0) goto L3d
            r13 = r10
            goto L42
        L3d:
            r13 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L42:
            r9.e0 = r13
            int r13 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r13 == 0) goto L5d
            long r13 = r9.f0
            int r13 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r13 < 0) goto L5b
            long r13 = r9.g0
            r1 = -9223372036854775808
            int r15 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            if (r15 == 0) goto L5d
            int r13 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r13 > 0) goto L5b
            goto L5d
        L5b:
            r13 = r0
            goto L5e
        L5d:
            r13 = 1
        L5e:
            com.smartdigimkt.p4.a.b(r13)
        L61:
            int r13 = r12.length
            if (r0 >= r13) goto L8b
            r13 = r4[r0]
            if (r13 != 0) goto L6d
            com.smartdigimkt.j4.d$a[] r13 = r9.Z
            r13[r0] = r8
            goto L82
        L6d:
            r14 = r12[r0]
            if (r14 == 0) goto L79
            com.smartdigimkt.j4.d$a[] r14 = r9.Z
            r14 = r14[r0]
            com.smartdigimkt.j4.y r14 = r14.X
            if (r14 == r13) goto L82
        L79:
            com.smartdigimkt.j4.d$a[] r14 = r9.Z
            com.smartdigimkt.j4.d$a r15 = new com.smartdigimkt.j4.d$a
            r15.<init>(r13)
            r14[r0] = r15
        L82:
            com.smartdigimkt.j4.d$a[] r13 = r9.Z
            r13 = r13[r0]
            r12[r0] = r13
            int r0 = r0 + 1
            goto L61
        L8b:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.j4.d.a(com.smartdigimkt.m4.f[], boolean[], com.smartdigimkt.j4.y[], boolean[], long):long");
    }

    @Override // com.smartdigimkt.j4.r
    public void a(long j, boolean z) {
        this.X.a(j, z);
    }

    @Override // com.smartdigimkt.j4.r
    public long a(long j, com.smartdigimkt.w3.c0 c0Var) {
        long j2 = this.f0;
        if (j == j2) {
            return j2;
        }
        return this.X.a(j, b(j, c0Var));
    }

    @Override // com.smartdigimkt.j4.r, com.smartdigimkt.j4.z
    public boolean a(long j) {
        return this.X.a(j);
    }

    @Override // com.smartdigimkt.j4.r.a
    public void a(r rVar) {
        this.Y.a((r) this);
    }

    public boolean a() {
        return this.e0 != -9223372036854775807L;
    }

    private static boolean a(long j, com.smartdigimkt.m4.f[] fVarArr) {
        if (j != 0) {
            for (com.smartdigimkt.m4.f fVar : fVarArr) {
                if (fVar != null && !com.smartdigimkt.p4.o.k(fVar.g().f)) {
                    return true;
                }
            }
        }
        return false;
    }
}
