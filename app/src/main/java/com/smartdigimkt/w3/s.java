package com.smartdigimkt.w3;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.smartdigimkt.j4.s;
import com.smartdigimkt.w3.e0;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class s {
    private static final int m = 100;
    private final e0.b a = new e0.b();
    private final e0.c b = new e0.c();
    private long c;
    private e0 d;
    private int e;
    private boolean f;
    private q g;
    private q h;
    private q i;
    private int j;
    private Object k;
    private long l;

    public void a(e0 e0Var) {
        this.d = e0Var;
    }

    public boolean b(int i) {
        this.e = i;
        return i();
    }

    public boolean a(com.smartdigimkt.j4.r rVar) {
        q qVar = this.i;
        return qVar != null && qVar.a == rVar;
    }

    public q d() {
        return this.i;
    }

    public q e() {
        return this.g;
    }

    public q f() {
        return this.h;
    }

    public boolean g() {
        return this.g != null;
    }

    public boolean h() {
        q qVar = this.i;
        if (qVar != null) {
            return !qVar.h.g && qVar.d() && this.i.h.e != -9223372036854775807L && this.j < 100;
        }
        return true;
    }

    private boolean i() {
        q qVar;
        q qVarC = c();
        if (qVarC == null) {
            return true;
        }
        while (true) {
            int iA = this.d.a(qVarC.h.a.a, this.a, this.b, this.e, this.f);
            while (true) {
                qVar = qVarC.i;
                if (qVar == null || qVarC.h.f) {
                    break;
                }
                qVarC = qVar;
            }
            if (iA == -1 || qVar == null || qVar.h.a.a != iA) {
                break;
            }
            qVarC = qVar;
        }
        boolean zA = a(qVarC);
        r rVar = qVarC.h;
        qVarC.h = a(rVar, rVar.a);
        if (!zA || !g()) {
            return true;
        }
        return false;
    }

    public void a(long j) {
        q qVar = this.i;
        if (qVar != null) {
            qVar.b(j);
        }
    }

    public boolean b(boolean z) {
        this.f = z;
        return i();
    }

    public q c() {
        if (g()) {
            return this.g;
        }
        return this.i;
    }

    @Nullable
    public r a(long j, u uVar) {
        q qVar = this.i;
        if (qVar == null) {
            return a(uVar);
        }
        return a(qVar, j);
    }

    public q b() {
        q qVar = this.h;
        com.smartdigimkt.p4.a.b((qVar == null || qVar.i == null) ? false : true);
        q qVar2 = this.h.i;
        this.h = qVar2;
        return qVar2;
    }

    public boolean b(s.a aVar, long j) {
        boolean zA;
        int i = aVar.a;
        q qVar = null;
        int iA = i;
        for (q qVarC = c(); qVarC != null; qVarC = qVarC.i) {
            if (qVar == null) {
                qVarC.h = a(qVarC.h, iA);
            } else {
                if (iA != -1 && qVarC.b.equals(this.d.a(iA, this.a, true).b)) {
                    r rVarA = a(qVar, j);
                    if (rVarA == null) {
                        zA = a(qVar);
                    } else {
                        qVarC.h = a(qVarC.h, iA);
                        if (!a(qVarC, rVarA)) {
                            zA = a(qVar);
                        }
                    }
                    return true ^ zA;
                }
                zA = a(qVar);
                return true ^ zA;
            }
            if (qVarC.h.f) {
                iA = this.d.a(iA, this.a, this.b, this.e, this.f);
            }
            qVar = qVarC;
        }
        return true;
    }

    public com.smartdigimkt.j4.r a(z[] zVarArr, com.smartdigimkt.m4.h hVar, com.smartdigimkt.n4.b bVar, com.smartdigimkt.j4.s sVar, Object obj, r rVar) {
        r rVar2;
        long jC;
        q qVar = this.i;
        if (qVar == null) {
            rVar2 = rVar;
            jC = rVar2.b;
        } else {
            rVar2 = rVar;
            jC = qVar.c() + this.i.h.e;
        }
        q qVar2 = new q(zVarArr, jC, hVar, bVar, sVar, obj, rVar2);
        if (this.i != null) {
            com.smartdigimkt.p4.a.b(g());
            this.i.i = qVar2;
        }
        this.k = null;
        this.i = qVar2;
        this.j++;
        return qVar2.a;
    }

    public q a() {
        q qVar = this.g;
        if (qVar != null) {
            if (qVar == this.h) {
                this.h = qVar.i;
            }
            qVar.e();
            int i = this.j - 1;
            this.j = i;
            if (i == 0) {
                this.i = null;
                q qVar2 = this.g;
                this.k = qVar2.b;
                this.l = qVar2.h.a.d;
            }
            this.g = this.g.i;
        } else {
            q qVar3 = this.i;
            this.g = qVar3;
            this.h = qVar3;
        }
        return this.g;
    }

    private s.a b(int i, long j, long j2) {
        this.d.a(i, this.a);
        int iB = this.a.b(j);
        if (iB == -1) {
            return new s.a(i, j2);
        }
        return new s.a(i, iB, this.a.c(iB), j2);
    }

    public boolean a(q qVar) {
        boolean z = false;
        com.smartdigimkt.p4.a.b(qVar != null);
        this.i = qVar;
        while (true) {
            qVar = qVar.i;
            if (qVar != null) {
                if (qVar == this.h) {
                    this.h = this.g;
                    z = true;
                }
                qVar.e();
                this.j--;
            } else {
                this.i.i = null;
                return z;
            }
        }
    }

    public void a(boolean z) {
        q qVarC = c();
        if (qVarC != null) {
            this.k = z ? qVarC.b : null;
            this.l = qVarC.h.a.d;
            qVarC.e();
            a(qVarC);
        } else if (!z) {
            this.k = null;
        }
        this.g = null;
        this.i = null;
        this.h = null;
        this.j = 0;
    }

    public r a(r rVar, int i) {
        return a(rVar, rVar.a.a(i));
    }

    public s.a a(int i, long j) {
        return b(i, j, a(i));
    }

    private long a(int i) {
        int iA;
        Object obj = this.d.a(i, this.a, true).b;
        int i2 = this.a.c;
        Object obj2 = this.k;
        if (obj2 != null && (iA = this.d.a(obj2)) != -1 && this.d.a(iA, this.a).c == i2) {
            return this.l;
        }
        for (q qVarC = c(); qVarC != null; qVarC = qVarC.i) {
            if (qVarC.b.equals(obj)) {
                return qVarC.h.a.d;
            }
        }
        for (q qVarC2 = c(); qVarC2 != null; qVarC2 = qVarC2.i) {
            int iA2 = this.d.a(qVarC2.b);
            if (iA2 != -1 && this.d.a(iA2, this.a).c == i2) {
                return qVarC2.h.a.d;
            }
        }
        long j = this.c;
        this.c = 1 + j;
        return j;
    }

    private boolean a(q qVar, r rVar) {
        r rVar2 = qVar.h;
        return rVar2.b == rVar.b && rVar2.c == rVar.c && rVar2.a.equals(rVar.a);
    }

    private r a(u uVar) {
        return a(uVar.c, uVar.e, uVar.d);
    }

    @Nullable
    private r a(q qVar, long j) {
        r rVar = qVar.h;
        if (rVar.f) {
            int iA = this.d.a(rVar.a.a, this.a, this.b, this.e, this.f);
            if (iA == -1) {
                return null;
            }
            int i = this.d.a(iA, this.a, true).c;
            Object obj = this.a.b;
            long j2 = rVar.a.d;
            long jLongValue = 0;
            if (this.d.a(i, this.b).f == iA) {
                Pair<Integer, Long> pairA = this.d.a(this.b, this.a, i, -9223372036854775807L, Math.max(0L, (qVar.c() + rVar.e) - j));
                if (pairA == null) {
                    return null;
                }
                iA = ((Integer) pairA.first).intValue();
                jLongValue = ((Long) pairA.second).longValue();
                q qVar2 = qVar.i;
                if (qVar2 != null && qVar2.b.equals(obj)) {
                    j2 = qVar.i.h.a.d;
                } else {
                    j2 = this.c;
                    this.c = 1 + j2;
                }
            }
            long j3 = jLongValue;
            return a(b(iA, j3, j2), j3, j3);
        }
        s.a aVar = rVar.a;
        this.d.a(aVar.a, this.a);
        if (aVar.a()) {
            int i2 = aVar.b;
            int iA2 = this.a.a(i2);
            if (iA2 == -1) {
                return null;
            }
            int iB = this.a.b(i2, aVar.c);
            if (iB < iA2) {
                if (this.a.c(i2, iB)) {
                    return a(aVar.a, i2, iB, rVar.d, aVar.d);
                }
                return null;
            }
            return a(aVar.a, rVar.d, aVar.d);
        }
        long j4 = rVar.c;
        if (j4 != Long.MIN_VALUE) {
            int iB2 = this.a.b(j4);
            if (iB2 == -1) {
                return a(aVar.a, rVar.c, aVar.d);
            }
            int iC = this.a.c(iB2);
            if (this.a.c(iB2, iC)) {
                return a(aVar.a, iB2, iC, rVar.c, aVar.d);
            }
            return null;
        }
        int iA3 = this.a.a();
        if (iA3 == 0) {
            return null;
        }
        int i3 = iA3 - 1;
        if (this.a.b(i3) != Long.MIN_VALUE || this.a.d(i3)) {
            return null;
        }
        int iC2 = this.a.c(i3);
        if (!this.a.c(i3, iC2)) {
            return null;
        }
        return a(aVar.a, i3, iC2, this.a.d(), aVar.d);
    }

    private r a(r rVar, s.a aVar) {
        long j;
        long jD;
        long j2 = rVar.b;
        long j3 = rVar.c;
        boolean zA = a(aVar, j3);
        boolean zA2 = a(aVar, zA);
        this.d.a(aVar.a, this.a);
        if (aVar.a()) {
            jD = this.a.a(aVar.b, aVar.c);
        } else if (j3 == Long.MIN_VALUE) {
            jD = this.a.d();
        } else {
            j = j3;
            return new r(aVar, j2, j3, rVar.d, j, zA, zA2);
        }
        j = jD;
        return new r(aVar, j2, j3, rVar.d, j, zA, zA2);
    }

    private r a(s.a aVar, long j, long j2) {
        this.d.a(aVar.a, this.a);
        if (aVar.a()) {
            if (this.a.c(aVar.b, aVar.c)) {
                return a(aVar.a, aVar.b, aVar.c, j, aVar.d);
            }
            return null;
        }
        return a(aVar.a, j2, aVar.d);
    }

    private r a(int i, int i2, int i3, long j, long j2) {
        s.a aVar = new s.a(i, i2, i3, j2);
        boolean zA = a(aVar, Long.MIN_VALUE);
        boolean zA2 = a(aVar, zA);
        return new r(aVar, i3 == this.a.c(i2) ? this.a.b() : 0L, Long.MIN_VALUE, j, this.d.a(aVar.a, this.a).a(aVar.b, aVar.c), zA, zA2);
    }

    private r a(int i, long j, long j2) {
        s.a aVar = new s.a(i, j2);
        this.d.a(aVar.a, this.a);
        int iA = this.a.a(j);
        long jB = iA == -1 ? Long.MIN_VALUE : this.a.b(iA);
        boolean zA = a(aVar, jB);
        return new r(aVar, j, jB, -9223372036854775807L, jB == Long.MIN_VALUE ? this.a.d() : jB, zA, a(aVar, zA));
    }

    private boolean a(s.a aVar, long j) {
        int iA = this.d.a(aVar.a, this.a).a();
        if (iA == 0) {
            return true;
        }
        int i = iA - 1;
        boolean zA = aVar.a();
        if (this.a.b(i) != Long.MIN_VALUE) {
            return !zA && j == Long.MIN_VALUE;
        }
        int iA2 = this.a.a(i);
        if (iA2 == -1) {
            return false;
        }
        return (zA && aVar.b == i && aVar.c == iA2 + (-1)) || (!zA && this.a.c(i) == iA2);
    }

    private boolean a(s.a aVar, boolean z) {
        return !this.d.a(this.d.a(aVar.a, this.a).c, this.b).e && this.d.b(aVar.a, this.a, this.b, this.e, this.f) && z;
    }
}
