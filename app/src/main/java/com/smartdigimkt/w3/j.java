package com.smartdigimkt.w3;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.smartdigimkt.j4.f0;
import com.smartdigimkt.j4.s;
import com.smartdigimkt.w3.e0;
import com.smartdigimkt.w3.h;
import com.smartdigimkt.w3.w;
import com.smartdigimkt.w3.x;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
final class j implements h {
    private static final String S = "ExoPlayerImpl";
    private final k A;
    private final Handler B;
    private final CopyOnWriteArraySet<w.c> C;
    private final e0.c D;
    private final e0.b E;
    private final ArrayDeque<b> F;
    private boolean G;
    private int H;
    private boolean I;
    private int J;
    private boolean K;
    private boolean L;
    private v M;

    @Nullable
    private g N;
    private u O;
    private int P;
    private int Q;
    private long R;
    private final y[] w;
    private final com.smartdigimkt.m4.h x;
    private final com.smartdigimkt.m4.i y;
    private final Handler z;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            j.this.a(message);
        }
    }

    public static final class b {
        private final u a;
        private final Set<w.c> b;
        private final com.smartdigimkt.m4.h c;
        private final boolean d;
        private final int e;
        private final int f;
        private final boolean g;
        private final boolean h;
        private final boolean i;
        private final boolean j;
        private final boolean k;
        private final boolean l;

        public void a() {
            if (this.j || this.f == 0) {
                for (w.c cVar : this.b) {
                    u uVar = this.a;
                    cVar.onTimelineChanged(uVar.a, uVar.b, this.f);
                }
            }
            if (this.d) {
                Iterator<w.c> it = this.b.iterator();
                while (it.hasNext()) {
                    it.next().onPositionDiscontinuity(this.e);
                }
            }
            if (this.l) {
                this.c.a(this.a.i.d);
                for (w.c cVar2 : this.b) {
                    u uVar2 = this.a;
                    cVar2.onTracksChanged(uVar2.h, uVar2.i.c);
                }
            }
            if (this.k) {
                Iterator<w.c> it2 = this.b.iterator();
                while (it2.hasNext()) {
                    it2.next().onLoadingChanged(this.a.g);
                }
            }
            if (this.i) {
                Iterator<w.c> it3 = this.b.iterator();
                while (it3.hasNext()) {
                    it3.next().onPlayerStateChanged(this.h, this.a.f);
                }
            }
            if (this.g) {
                Iterator<w.c> it4 = this.b.iterator();
                while (it4.hasNext()) {
                    it4.next().onSeekProcessed();
                }
            }
        }

        public b(u uVar, u uVar2, Set<w.c> set, com.smartdigimkt.m4.h hVar, boolean z, int i, int i2, boolean z2, boolean z3, boolean z4) {
            boolean z5;
            boolean z6;
            boolean z7;
            this.a = uVar;
            this.b = set;
            this.c = hVar;
            this.d = z;
            this.e = i;
            this.f = i2;
            this.g = z2;
            this.h = z3;
            if (!z4 && uVar2.f == uVar.f) {
                z5 = false;
            } else {
                z5 = true;
            }
            this.i = z5;
            if (uVar2.a == uVar.a && uVar2.b == uVar.b) {
                z6 = false;
            } else {
                z6 = true;
            }
            this.j = z6;
            if (uVar2.g != uVar.g) {
                z7 = true;
            } else {
                z7 = false;
            }
            this.k = z7;
            this.l = uVar2.i != uVar.i;
        }
    }

    @Override // com.smartdigimkt.w3.w
    public w.e G() {
        return null;
    }

    @Override // com.smartdigimkt.w3.w
    public w.g a() {
        return null;
    }

    @Override // com.smartdigimkt.w3.w
    public void b(w.c cVar) {
        this.C.remove(cVar);
    }

    @Override // com.smartdigimkt.w3.w
    public void c(int i) {
        if (this.H != i) {
            this.H = i;
            this.A.a(i);
            Iterator<w.c> it = this.C.iterator();
            while (it.hasNext()) {
                it.next().onRepeatModeChanged(i);
            }
        }
    }

    @Override // com.smartdigimkt.w3.w
    public boolean d() {
        return this.O.g;
    }

    @Override // com.smartdigimkt.w3.w
    public void stop() {
        c(false);
    }

    private boolean A() {
        return this.O.a.c() || this.J > 0;
    }

    @Override // com.smartdigimkt.w3.w
    public boolean B() {
        return this.I;
    }

    @Override // com.smartdigimkt.w3.w
    public com.smartdigimkt.m4.g E() {
        return this.O.i.c;
    }

    @Override // com.smartdigimkt.w3.w
    public void a(w.c cVar) {
        this.C.add(cVar);
    }

    @Override // com.smartdigimkt.w3.w
    public void b(boolean z) {
        if (this.I != z) {
            this.I = z;
            this.A.e(z);
            Iterator<w.c> it = this.C.iterator();
            while (it.hasNext()) {
                it.next().onShuffleModeEnabledChanged(z);
            }
        }
    }

    @Override // com.smartdigimkt.w3.w
    public int d(int i) {
        return this.w[i].e();
    }

    @Override // com.smartdigimkt.w3.w
    public int f() {
        e0 e0Var = this.O.a;
        if (e0Var.c()) {
            return -1;
        }
        return e0Var.b(D(), this.H, this.I);
    }

    @Override // com.smartdigimkt.w3.w
    public Object g() {
        return this.O.b;
    }

    @Override // com.smartdigimkt.w3.w
    public boolean i() {
        return this.G;
    }

    @Override // com.smartdigimkt.w3.w
    public int j() {
        return this.O.f;
    }

    @Override // com.smartdigimkt.w3.w
    public int l() {
        return this.w.length;
    }

    @Override // com.smartdigimkt.w3.w
    @Nullable
    public g m() {
        return this.N;
    }

    @Override // com.smartdigimkt.w3.h
    public Looper n() {
        return this.A.d();
    }

    @Override // com.smartdigimkt.w3.w
    public boolean p() {
        e0 e0Var = this.O.a;
        return !e0Var.c() && e0Var.a(D(), this.D).d;
    }

    @Override // com.smartdigimkt.w3.w
    public int s() {
        e0 e0Var = this.O.a;
        if (e0Var.c()) {
            return -1;
        }
        return e0Var.a(D(), this.H, this.I);
    }

    @Override // com.smartdigimkt.w3.w
    public boolean u() {
        e0 e0Var = this.O.a;
        return !e0Var.c() && e0Var.a(D(), this.D).e;
    }

    @Override // com.smartdigimkt.w3.w
    public f0 v() {
        return this.O.h;
    }

    @Override // com.smartdigimkt.w3.w
    public int w() {
        return this.H;
    }

    @Override // com.smartdigimkt.w3.w
    public long x() {
        e0 e0Var = this.O.a;
        if (e0Var.c()) {
            return -9223372036854775807L;
        }
        if (!c()) {
            return e0Var.a(D(), this.D).c();
        }
        s.a aVar = this.O.c;
        e0Var.a(aVar.a, this.E);
        return com.smartdigimkt.w3.b.b(this.E.a(aVar.b, aVar.c));
    }

    @Override // com.smartdigimkt.w3.w
    public e0 z() {
        return this.O.a;
    }

    public j(y[] yVarArr, com.smartdigimkt.m4.h hVar, p pVar, com.smartdigimkt.p4.c cVar) {
        boolean z;
        Looper mainLooper;
        Integer.toHexString(System.identityHashCode(this));
        int i = com.smartdigimkt.p4.f0.a;
        if (yVarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        com.smartdigimkt.p4.a.b(z);
        this.w = (y[]) com.smartdigimkt.p4.a.a(yVarArr);
        this.x = (com.smartdigimkt.m4.h) com.smartdigimkt.p4.a.a(hVar);
        this.G = false;
        this.H = 0;
        this.I = false;
        this.C = new CopyOnWriteArraySet<>();
        com.smartdigimkt.m4.i iVar = new com.smartdigimkt.m4.i(new a0[yVarArr.length], new com.smartdigimkt.m4.f[yVarArr.length], null);
        this.y = iVar;
        this.D = new e0.c();
        this.E = new e0.b();
        this.M = v.e;
        if (Looper.myLooper() != null) {
            mainLooper = Looper.myLooper();
        } else {
            mainLooper = Looper.getMainLooper();
        }
        a aVar = new a(mainLooper);
        this.z = aVar;
        this.O = new u(e0.a, 0L, f0.d, iVar);
        this.F = new ArrayDeque<>();
        k kVar = new k(yVarArr, hVar, iVar, pVar, this.G, this.H, this.I, aVar, this, cVar);
        this.A = kVar;
        this.B = new Handler(kVar.d());
    }

    @Override // com.smartdigimkt.w3.w
    public int D() {
        if (A()) {
            return this.P;
        }
        u uVar = this.O;
        return uVar.a.a(uVar.c.a, this.E).c;
    }

    @Override // com.smartdigimkt.w3.w
    public long F() {
        if (A()) {
            return this.R;
        }
        return b(this.O.j);
    }

    @Override // com.smartdigimkt.w3.h
    public void a(com.smartdigimkt.j4.s sVar) {
        a(sVar, true, true);
    }

    @Override // com.smartdigimkt.w3.w
    public long e() {
        if (c()) {
            u uVar = this.O;
            uVar.a.a(uVar.c.a, this.E);
            return this.E.e() + com.smartdigimkt.w3.b.b(this.O.e);
        }
        return F();
    }

    @Override // com.smartdigimkt.w3.w
    public long h() {
        if (A()) {
            return this.R;
        }
        return b(this.O.k);
    }

    @Override // com.smartdigimkt.w3.w
    public int k() {
        long jH = h();
        long jX = x();
        if (jH == -9223372036854775807L || jX == -9223372036854775807L) {
            return 0;
        }
        if (jX == 0) {
            return 100;
        }
        return com.smartdigimkt.p4.f0.a((int) ((jH * 100) / jX), 0, 100);
    }

    @Override // com.smartdigimkt.w3.w
    public int o() {
        if (A()) {
            return this.Q;
        }
        return this.O.c.a;
    }

    @Override // com.smartdigimkt.w3.w
    public void q() {
        a(D());
    }

    @Override // com.smartdigimkt.w3.w
    public int r() {
        if (c()) {
            return this.O.c.b;
        }
        return -1;
    }

    @Override // com.smartdigimkt.w3.w
    public void release() {
        Integer.toHexString(System.identityHashCode(this));
        int i = com.smartdigimkt.p4.f0.a;
        l.a();
        this.A.k();
        this.z.removeCallbacksAndMessages(null);
    }

    @Override // com.smartdigimkt.w3.w
    public int t() {
        if (c()) {
            return this.O.c.c;
        }
        return -1;
    }

    @Override // com.smartdigimkt.w3.w
    @Nullable
    public Object y() {
        int iD = D();
        if (iD > this.O.a.b()) {
            return null;
        }
        return this.O.a.a(iD, this.D, true).a;
    }

    @Override // com.smartdigimkt.w3.h
    public void a(com.smartdigimkt.j4.s sVar, boolean z, boolean z2) {
        this.N = null;
        u uVarA = a(z, z2, 2);
        this.K = true;
        this.J++;
        this.A.a(sVar, z, z2);
        a(uVarA, false, 4, 1, false, false);
    }

    @Override // com.smartdigimkt.w3.w
    public void c(boolean z) {
        if (z) {
            this.N = null;
        }
        u uVarA = a(z, z, 1);
        this.J++;
        this.A.h(z);
        a(uVarA, false, 4, 1, false, false);
    }

    @Override // com.smartdigimkt.w3.w
    public v b() {
        return this.M;
    }

    @Override // com.smartdigimkt.w3.h
    public void b(h.c... cVarArr) {
        for (h.c cVar : cVarArr) {
            a(cVar.a).a(cVar.b).a(cVar.c).l();
        }
    }

    private long b(long j) {
        long jB = com.smartdigimkt.w3.b.b(j);
        if (this.O.c.a()) {
            return jB;
        }
        u uVar = this.O;
        uVar.a.a(uVar.c.a, this.E);
        return jB + this.E.e();
    }

    @Override // com.smartdigimkt.w3.w
    public void a(boolean z) {
        if (this.G != z) {
            this.G = z;
            this.A.c(z);
            a(this.O, false, 4, 1, false, true);
        }
    }

    @Override // com.smartdigimkt.w3.w
    public boolean c() {
        return !A() && this.O.c.a();
    }

    @Override // com.smartdigimkt.w3.w
    public void a(int i) {
        a(i, -9223372036854775807L);
    }

    @Override // com.smartdigimkt.w3.w
    public void a(long j) {
        a(D(), j);
    }

    @Override // com.smartdigimkt.w3.w
    public void a(int i, long j) {
        int i2;
        e0 e0Var = this.O.a;
        if (i >= 0 && (e0Var.c() || i < e0Var.b())) {
            this.L = true;
            this.J++;
            if (c()) {
                this.z.obtainMessage(0, 1, -1, this.O).sendToTarget();
                return;
            }
            this.P = i;
            if (e0Var.c()) {
                this.R = j == -9223372036854775807L ? 0L : j;
                this.Q = 0;
                i2 = i;
            } else {
                long jB = j == -9223372036854775807L ? e0Var.a(i, this.D).b() : com.smartdigimkt.w3.b.a(j);
                i2 = i;
                Pair<Integer, Long> pairA = e0Var.a(this.D, this.E, i2, jB);
                this.R = com.smartdigimkt.w3.b.b(jB);
                this.Q = ((Integer) pairA.first).intValue();
            }
            this.A.b(e0Var, i2, com.smartdigimkt.w3.b.a(j));
            Iterator<w.c> it = this.C.iterator();
            while (it.hasNext()) {
                it.next().onPositionDiscontinuity(1);
            }
            return;
        }
        throw new o(e0Var, i, j);
    }

    @Override // com.smartdigimkt.w3.w
    public void a(@Nullable v vVar) {
        if (vVar == null) {
            vVar = v.e;
        }
        this.A.a(vVar);
    }

    @Override // com.smartdigimkt.w3.h
    public void a(@Nullable c0 c0Var) {
        if (c0Var == null) {
            c0Var = c0.g;
        }
        this.A.a(c0Var);
    }

    @Override // com.smartdigimkt.w3.h
    public x a(x.b bVar) {
        return new x(this.A, bVar, this.O.a, D(), this.B);
    }

    @Override // com.smartdigimkt.w3.h
    public void a(h.c... cVarArr) {
        ArrayList<x> arrayList = new ArrayList();
        for (h.c cVar : cVarArr) {
            arrayList.add(a(cVar.a).a(cVar.b).a(cVar.c).l());
        }
        boolean z = false;
        for (x xVar : arrayList) {
            boolean z2 = true;
            while (z2) {
                try {
                    xVar.a();
                    z2 = false;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (TimeoutException e) {
                    e.getMessage();
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public void a(Message message) {
        int i = message.what;
        if (i == 0) {
            u uVar = (u) message.obj;
            int i2 = message.arg1;
            int i3 = message.arg2;
            a(uVar, i2, i3 != -1, i3);
            return;
        }
        if (i != 1) {
            if (i == 2) {
                g gVar = (g) message.obj;
                this.N = gVar;
                Iterator<w.c> it = this.C.iterator();
                while (it.hasNext()) {
                    it.next().onPlayerError(gVar);
                }
                return;
            }
            throw new IllegalStateException();
        }
        v vVar = (v) message.obj;
        if (this.M.equals(vVar)) {
            return;
        }
        this.M = vVar;
        Iterator<w.c> it2 = this.C.iterator();
        while (it2.hasNext()) {
            it2.next().onPlaybackParametersChanged(vVar);
        }
    }

    private void a(u uVar, int i, boolean z, int i2) {
        int i3 = this.J - i;
        this.J = i3;
        if (i3 == 0) {
            u uVarA = uVar.d == -9223372036854775807L ? uVar.a(uVar.c, 0L, uVar.e) : uVar;
            if ((!this.O.a.c() || this.K) && uVarA.a.c()) {
                this.Q = 0;
                this.P = 0;
                this.R = 0L;
            }
            int i4 = this.K ? 0 : 2;
            boolean z2 = this.L;
            this.K = false;
            this.L = false;
            a(uVarA, z, i2, i4, z2, false);
        }
    }

    private u a(boolean z, boolean z2, int i) {
        if (z) {
            this.P = 0;
            this.Q = 0;
            this.R = 0L;
        } else {
            this.P = D();
            this.Q = o();
            this.R = F();
        }
        e0 e0Var = z2 ? e0.a : this.O.a;
        Object obj = z2 ? null : this.O.b;
        u uVar = this.O;
        return new u(e0Var, obj, uVar.c, uVar.d, uVar.e, i, false, z2 ? f0.d : uVar.h, z2 ? this.y : uVar.i);
    }

    private void a(u uVar, boolean z, int i, int i2, boolean z2, boolean z3) {
        boolean zIsEmpty = this.F.isEmpty();
        this.F.addLast(new b(uVar, this.O, this.C, this.x, z, i, i2, z2, this.G, z3));
        this.O = uVar;
        if (zIsEmpty) {
            while (!this.F.isEmpty()) {
                this.F.peekFirst().a();
                this.F.removeFirst();
            }
        }
    }
}
