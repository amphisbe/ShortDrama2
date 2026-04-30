package com.smartdigimkt.x3;

import android.net.NetworkInfo;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.smartdigimkt.e4.f;
import com.smartdigimkt.j4.f0;
import com.smartdigimkt.j4.s;
import com.smartdigimkt.j4.t;
import com.smartdigimkt.n4.d;
import com.smartdigimkt.q4.h;
import com.smartdigimkt.w3.e0;
import com.smartdigimkt.w3.m;
import com.smartdigimkt.w3.v;
import com.smartdigimkt.w3.w;
import com.smartdigimkt.x3.b;
import com.smartdigimkt.y3.g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class a implements w.c, f, g, h, t, d.a, com.smartdigimkt.a4.c {
    private final com.smartdigimkt.p4.c b;

    @Nullable
    private w e;
    private final CopyOnWriteArraySet<com.smartdigimkt.x3.b> a = new CopyOnWriteArraySet<>();
    private final b d = new b();
    private final e0.c c = new e0.c();

    /* JADX INFO: renamed from: com.smartdigimkt.x3.a$a, reason: collision with other inner class name */
    public static class C0906a {
        public a a(@Nullable w wVar, com.smartdigimkt.p4.c cVar) {
            return new a(wVar, cVar);
        }
    }

    public static final class b {
        private c c;
        private c d;
        private boolean f;
        private final ArrayList<c> a = new ArrayList<>();
        private final e0.b b = new e0.b();
        private e0 e = e0.a;

        @Nullable
        public c b() {
            if (this.a.isEmpty()) {
                return null;
            }
            return this.a.get(r0.size() - 1);
        }

        @Nullable
        public c c() {
            if (this.a.isEmpty() || this.e.c() || this.f) {
                return null;
            }
            return this.a.get(0);
        }

        public void f() {
            this.f = false;
            h();
        }

        public void g() {
            this.f = true;
        }

        private void h() {
            if (this.a.isEmpty()) {
                return;
            }
            this.c = this.a.get(0);
        }

        @Nullable
        public c a() {
            return this.c;
        }

        @Nullable
        public c d() {
            return this.d;
        }

        public boolean e() {
            return this.f;
        }

        public void a(int i) {
            h();
        }

        @Nullable
        public s.a b(int i) {
            e0 e0Var = this.e;
            if (e0Var == null) {
                return null;
            }
            int iA = e0Var.a();
            s.a aVar = null;
            for (int i2 = 0; i2 < this.a.size(); i2++) {
                c cVar = this.a.get(i2);
                int i3 = cVar.b.a;
                if (i3 < iA && this.e.a(i3, this.b).c == i) {
                    if (aVar != null) {
                        return null;
                    }
                    aVar = cVar.b;
                }
            }
            return aVar;
        }

        public void c(int i, s.a aVar) {
            this.d = new c(i, aVar);
        }

        public void a(e0 e0Var) {
            for (int i = 0; i < this.a.size(); i++) {
                ArrayList<c> arrayList = this.a;
                arrayList.set(i, a(arrayList.get(i), e0Var));
            }
            c cVar = this.d;
            if (cVar != null) {
                this.d = a(cVar, e0Var);
            }
            this.e = e0Var;
            h();
        }

        public void b(int i, s.a aVar) {
            c cVar = new c(i, aVar);
            this.a.remove(cVar);
            if (cVar.equals(this.d)) {
                this.d = this.a.isEmpty() ? null : this.a.get(0);
            }
        }

        public void a(int i, s.a aVar) {
            this.a.add(new c(i, aVar));
            if (this.a.size() != 1 || this.e.c()) {
                return;
            }
            h();
        }

        private c a(c cVar, e0 e0Var) {
            int iA;
            return (e0Var.c() || this.e.c() || (iA = e0Var.a(this.e.a(cVar.b.a, this.b, true).b)) == -1) ? cVar : new c(e0Var.a(iA, this.b).c, cVar.b.a(iA));
        }
    }

    public static final class c {
        public final int a;
        public final s.a b;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && c.class == obj.getClass()) {
                c cVar = (c) obj;
                if (this.a == cVar.a && this.b.equals(cVar.b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.a * 31) + this.b.hashCode();
        }

        public c(int i, s.a aVar) {
            this.a = i;
            this.b = aVar;
        }
    }

    public void a(com.smartdigimkt.x3.b bVar) {
        this.a.add(bVar);
    }

    public void b(com.smartdigimkt.x3.b bVar) {
        this.a.remove(bVar);
    }

    @Override // com.smartdigimkt.q4.h
    public final void c(com.smartdigimkt.z3.d dVar) {
        b.a aVarD = d();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVarD, 2, dVar);
        }
    }

    @Override // com.smartdigimkt.q4.h
    public final void d(com.smartdigimkt.z3.d dVar) {
        b.a aVarF = f();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().b(aVarF, 2, dVar);
        }
    }

    private b.a e() {
        return a(this.d.b());
    }

    private b.a f() {
        return a(this.d.c());
    }

    private b.a g() {
        return a(this.d.d());
    }

    public void a(w wVar) {
        com.smartdigimkt.p4.a.b(this.e == null);
        this.e = (w) com.smartdigimkt.p4.a.a(wVar);
    }

    @Override // com.smartdigimkt.y3.g
    public final void b(com.smartdigimkt.z3.d dVar) {
        b.a aVarF = f();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().b(aVarF, 1, dVar);
        }
    }

    public Set<com.smartdigimkt.x3.b> h() {
        return Collections.unmodifiableSet(this.a);
    }

    public final void i() {
        if (this.d.e()) {
            return;
        }
        b.a aVarF = f();
        this.d.g();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().b(aVarF);
        }
    }

    public final void j() {
        for (c cVar : new ArrayList(this.d.a)) {
            c(cVar.a, cVar.b);
        }
    }

    @Override // com.smartdigimkt.w3.w.c
    public final void onPositionDiscontinuity(int i) {
        this.d.a(i);
        b.a aVarF = f();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVarF, i);
        }
    }

    @Override // com.smartdigimkt.w3.w.c
    public final void onSeekProcessed() {
        if (this.d.e()) {
            this.d.f();
            b.a aVarF = f();
            Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().c(aVarF);
            }
        }
    }

    @Override // com.smartdigimkt.w3.w.c
    public final void onTimelineChanged(e0 e0Var, @Nullable Object obj, int i) {
        this.d.a(e0Var);
        b.a aVarF = f();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().b(aVarF, i);
        }
    }

    public a(@Nullable w wVar, com.smartdigimkt.p4.c cVar) {
        this.e = wVar;
        this.b = (com.smartdigimkt.p4.c) com.smartdigimkt.p4.a.a(cVar);
    }

    @Override // com.smartdigimkt.w3.w.c
    public final void onLoadingChanged(boolean z) {
        b.a aVarF = f();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVarF, z);
        }
    }

    @Override // com.smartdigimkt.w3.w.c
    public final void onPlaybackParametersChanged(v vVar) {
        b.a aVarF = f();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVarF, vVar);
        }
    }

    @Override // com.smartdigimkt.w3.w.c
    public final void onPlayerError(com.smartdigimkt.w3.g gVar) {
        b.a aVarF = f();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVarF, gVar);
        }
    }

    @Override // com.smartdigimkt.w3.w.c
    public final void onPlayerStateChanged(boolean z, int i) {
        b.a aVarF = f();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVarF, z, i);
        }
    }

    @Override // com.smartdigimkt.w3.w.c
    public final void onRepeatModeChanged(int i) {
        b.a aVarF = f();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().c(aVarF, i);
        }
    }

    @Override // com.smartdigimkt.w3.w.c
    public final void onShuffleModeEnabledChanged(boolean z) {
        b.a aVarF = f();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().b(aVarF, z);
        }
    }

    @Override // com.smartdigimkt.w3.w.c
    public final void onTracksChanged(f0 f0Var, com.smartdigimkt.m4.g gVar) {
        b.a aVarF = f();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVarF, f0Var, gVar);
        }
    }

    public final void a(int i, int i2) {
        b.a aVarF = f();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVarF, i, i2);
        }
    }

    @Override // com.smartdigimkt.j4.t
    public final void c(int i, s.a aVar) {
        this.d.b(i, aVar);
        b.a aVarD = d(i, aVar);
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().h(aVarD);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.smartdigimkt.x3.b.a d(int r14, @androidx.annotation.Nullable com.smartdigimkt.j4.s.a r15) {
        /*
            r13 = this;
            com.smartdigimkt.w3.w r0 = r13.e
            com.smartdigimkt.p4.a.a(r0)
            com.smartdigimkt.p4.c r0 = r13.b
            long r2 = r0.b()
            com.smartdigimkt.w3.w r0 = r13.e
            com.smartdigimkt.w3.e0 r4 = r0.z()
            com.smartdigimkt.w3.w r0 = r13.e
            int r0 = r0.D()
            if (r14 != r0) goto L44
            if (r15 == 0) goto L3d
            boolean r0 = r15.a()
            if (r0 == 0) goto L3d
            com.smartdigimkt.w3.w r0 = r13.e
            int r0 = r0.r()
            int r1 = r15.b
            if (r0 != r1) goto L5e
            com.smartdigimkt.w3.w r0 = r13.e
            int r0 = r0.t()
            int r1 = r15.c
            if (r0 != r1) goto L5e
            com.smartdigimkt.w3.w r0 = r13.e
            long r0 = r0.F()
        L3b:
            r7 = r0
            goto L61
        L3d:
            com.smartdigimkt.w3.w r0 = r13.e
            long r0 = r0.e()
            goto L3b
        L44:
            int r0 = r4.b()
            if (r14 >= r0) goto L5e
            if (r15 == 0) goto L53
            boolean r0 = r15.a()
            if (r0 == 0) goto L53
            goto L5e
        L53:
            com.smartdigimkt.w3.e0$c r0 = r13.c
            com.smartdigimkt.w3.e0$c r0 = r4.a(r14, r0)
            long r0 = r0.a()
            goto L3b
        L5e:
            r0 = 0
            goto L3b
        L61:
            com.smartdigimkt.w3.w r0 = r13.e
            long r0 = r0.h()
            com.smartdigimkt.w3.w r5 = r13.e
            long r5 = r5.e()
            long r11 = r0 - r5
            com.smartdigimkt.x3.b$a r1 = new com.smartdigimkt.x3.b$a
            com.smartdigimkt.w3.w r0 = r13.e
            long r9 = r0.F()
            r5 = r14
            r6 = r15
            r1.<init>(r2, r4, r5, r6, r7, r9, r11)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.x3.a.d(int, com.smartdigimkt.j4.s$a):com.smartdigimkt.x3.b$a");
    }

    @Override // com.smartdigimkt.y3.g
    public final void b(String str, long j, long j2) {
        b.a aVarG = g();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVarG, 1, str, j2);
        }
    }

    public final void a(@Nullable NetworkInfo networkInfo) {
        b.a aVarF = f();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVarF, networkInfo);
        }
    }

    @Override // com.smartdigimkt.q4.h
    public final void b(m mVar) {
        b.a aVarG = g();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVarG, 2, mVar);
        }
    }

    @Override // com.smartdigimkt.j4.t
    public final void c(int i, @Nullable s.a aVar, t.b bVar, t.c cVar) {
        b.a aVarD = d(i, aVar);
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVarD, bVar, cVar);
        }
    }

    @Override // com.smartdigimkt.e4.f
    public final void a(com.smartdigimkt.e4.a aVar) {
        b.a aVarF = f();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVarF, aVar);
        }
    }

    @Override // com.smartdigimkt.j4.t
    public final void b(int i, s.a aVar) {
        this.d.a(i, aVar);
        b.a aVarD = d(i, aVar);
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().e(aVarD);
        }
    }

    @Override // com.smartdigimkt.a4.c
    public final void c() {
        b.a aVarG = g();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().g(aVarG);
        }
    }

    @Override // com.smartdigimkt.y3.g
    public final void a(int i) {
        b.a aVarG = g();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().d(aVarG, i);
        }
    }

    @Override // com.smartdigimkt.j4.t
    public final void b(int i, @Nullable s.a aVar, t.b bVar, t.c cVar) {
        b.a aVarD = d(i, aVar);
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().b(aVarD, bVar, cVar);
        }
    }

    @Override // com.smartdigimkt.y3.g
    public final void a(m mVar) {
        b.a aVarG = g();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVarG, 1, mVar);
        }
    }

    @Override // com.smartdigimkt.j4.t
    public final void b(int i, @Nullable s.a aVar, t.c cVar) {
        b.a aVarD = d(i, aVar);
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().b(aVarD, cVar);
        }
    }

    @Override // com.smartdigimkt.y3.g
    public final void a(int i, long j, long j2) {
        b.a aVarG = g();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVarG, i, j, j2);
        }
    }

    private b.a d() {
        return a(this.d.a());
    }

    @Override // com.smartdigimkt.n4.d.a
    public final void b(int i, long j, long j2) {
        b.a aVarE = e();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().b(aVarE, i, j, j2);
        }
    }

    @Override // com.smartdigimkt.y3.g
    public final void a(com.smartdigimkt.z3.d dVar) {
        b.a aVarD = d();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVarD, 1, dVar);
        }
    }

    @Override // com.smartdigimkt.a4.c
    public final void b() {
        b.a aVarG = g();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVarG);
        }
    }

    @Override // com.smartdigimkt.q4.h
    public final void a(String str, long j, long j2) {
        b.a aVarG = g();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVarG, 2, str, j2);
        }
    }

    @Override // com.smartdigimkt.q4.h
    public final void a(int i, long j) {
        b.a aVarD = d();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVarD, i, j);
        }
    }

    @Override // com.smartdigimkt.q4.h
    public final void a(int i, int i2, int i3, float f) {
        b.a aVarG = g();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVarG, i, i2, i3, f);
        }
    }

    @Override // com.smartdigimkt.q4.h
    public final void a(Surface surface) {
        b.a aVarG = g();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVarG, surface);
        }
    }

    @Override // com.smartdigimkt.j4.t
    public final void a(int i, @Nullable s.a aVar, t.b bVar, t.c cVar) {
        b.a aVarD = d(i, aVar);
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().c(aVarD, bVar, cVar);
        }
    }

    @Override // com.smartdigimkt.j4.t
    public final void a(int i, @Nullable s.a aVar, t.b bVar, t.c cVar, IOException iOException, boolean z) {
        b.a aVarD = d(i, aVar);
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVarD, bVar, cVar, iOException, z);
        }
    }

    @Override // com.smartdigimkt.j4.t
    public final void a(int i, s.a aVar) {
        this.d.c(i, aVar);
        b.a aVarD = d(i, aVar);
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().f(aVarD);
        }
    }

    @Override // com.smartdigimkt.j4.t
    public final void a(int i, @Nullable s.a aVar, t.c cVar) {
        b.a aVarD = d(i, aVar);
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVarD, cVar);
        }
    }

    @Override // com.smartdigimkt.a4.c
    public final void a(Exception exc) {
        b.a aVarG = g();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(aVarG, exc);
        }
    }

    @Override // com.smartdigimkt.a4.c
    public final void a() {
        b.a aVarG = g();
        Iterator<com.smartdigimkt.x3.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().d(aVarG);
        }
    }

    private b.a a(@Nullable c cVar) {
        if (cVar == null) {
            int iD = ((w) com.smartdigimkt.p4.a.a(this.e)).D();
            return d(iD, this.d.b(iD));
        }
        return d(cVar.a, cVar.b);
    }
}
