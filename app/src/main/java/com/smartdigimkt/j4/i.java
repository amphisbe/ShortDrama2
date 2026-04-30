package com.smartdigimkt.j4;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.smartdigimkt.j4.a0;
import com.smartdigimkt.j4.s;
import com.smartdigimkt.w3.e0;
import com.smartdigimkt.w3.x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class i extends com.smartdigimkt.j4.f<f> implements x.b {
    private static final int A0 = 5;
    private static final int B0 = 6;
    private static final int v0 = 0;
    private static final int w0 = 1;
    private static final int x0 = 2;
    private static final int y0 = 3;
    private static final int z0 = 4;
    private final List<f> j0;
    private final List<f> k0;
    private final f l0;
    private final Map<r, f> m0;
    private final List<e> n0;
    private final boolean o0;
    private final e0.c p0;
    private com.smartdigimkt.w3.h q0;
    private boolean r0;
    private a0 s0;
    private int t0;
    private int u0;

    public static final class b extends com.smartdigimkt.j4.a {
        private final int e;
        private final int f;
        private final int[] g;
        private final int[] h;
        private final com.smartdigimkt.w3.e0[] i;
        private final Object[] j;
        private final HashMap<Object, Integer> k;

        @Override // com.smartdigimkt.j4.a
        public int a(int i) {
            return com.smartdigimkt.p4.f0.a(this.g, i + 1, false, false);
        }

        @Override // com.smartdigimkt.j4.a
        public int b(int i) {
            return com.smartdigimkt.p4.f0.a(this.h, i + 1, false, false);
        }

        @Override // com.smartdigimkt.w3.e0
        public int a() {
            return this.f;
        }

        @Override // com.smartdigimkt.j4.a
        public int b(Object obj) {
            Integer num = this.k.get(obj);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        @Override // com.smartdigimkt.j4.a
        public Object c(int i) {
            return this.j[i];
        }

        @Override // com.smartdigimkt.j4.a
        public int d(int i) {
            return this.g[i];
        }

        @Override // com.smartdigimkt.j4.a
        public int e(int i) {
            return this.h[i];
        }

        @Override // com.smartdigimkt.j4.a
        public com.smartdigimkt.w3.e0 f(int i) {
            return this.i[i];
        }

        public b(Collection<f> collection, int i, int i2, a0 a0Var, boolean z) {
            super(z, a0Var);
            this.e = i;
            this.f = i2;
            int size = collection.size();
            this.g = new int[size];
            this.h = new int[size];
            this.i = new com.smartdigimkt.w3.e0[size];
            this.j = new Object[size];
            this.k = new HashMap<>();
            int i3 = 0;
            for (f fVar : collection) {
                this.i[i3] = fVar.c;
                this.g[i3] = fVar.f;
                this.h[i3] = fVar.e;
                Object[] objArr = this.j;
                Object obj = fVar.b;
                objArr[i3] = obj;
                this.k.put(obj, Integer.valueOf(i3));
                i3++;
            }
        }

        @Override // com.smartdigimkt.w3.e0
        public int b() {
            return this.e;
        }
    }

    public static final class c extends p {
        private static final Object d = new Object();
        private static final e0.b e = new e0.b();
        private static final d f = new d();
        private final Object c;

        public c() {
            this(f, null);
        }

        public c a(com.smartdigimkt.w3.e0 e0Var) {
            return new c(e0Var, (this.c != null || e0Var.a() <= 0) ? this.c : e0Var.a(0, e, true).b);
        }

        private c(com.smartdigimkt.w3.e0 e0Var, Object obj) {
            super(e0Var);
            this.c = obj;
        }

        public com.smartdigimkt.w3.e0 d() {
            return this.b;
        }

        @Override // com.smartdigimkt.j4.p, com.smartdigimkt.w3.e0
        public e0.b a(int i, e0.b bVar, boolean z) {
            this.b.a(i, bVar, z);
            if (com.smartdigimkt.p4.f0.a(bVar.b, this.c)) {
                bVar.b = d;
            }
            return bVar;
        }

        @Override // com.smartdigimkt.j4.p, com.smartdigimkt.w3.e0
        public int a(Object obj) {
            com.smartdigimkt.w3.e0 e0Var = this.b;
            if (d.equals(obj)) {
                obj = this.c;
            }
            return e0Var.a(obj);
        }
    }

    public static final class d extends com.smartdigimkt.w3.e0 {
        private d() {
        }

        @Override // com.smartdigimkt.w3.e0
        public int a() {
            return 1;
        }

        @Override // com.smartdigimkt.w3.e0
        public int b() {
            return 1;
        }

        @Override // com.smartdigimkt.w3.e0
        public int a(Object obj) {
            return obj == null ? 0 : -1;
        }

        @Override // com.smartdigimkt.w3.e0
        public e0.c a(int i, e0.c cVar, boolean z, long j) {
            return cVar.a(null, -9223372036854775807L, -9223372036854775807L, false, true, j > 0 ? -9223372036854775807L : 0L, -9223372036854775807L, 0, 0, 0L);
        }

        @Override // com.smartdigimkt.w3.e0
        public e0.b a(int i, e0.b bVar, boolean z) {
            return bVar.a(null, null, 0, -9223372036854775807L, 0L);
        }
    }

    public static final class e {
        public final Handler a;
        public final Runnable b;

        public void a() {
            this.a.post(this.b);
        }

        public e(Runnable runnable) {
            Looper mainLooper;
            this.b = runnable;
            if (Looper.myLooper() != null) {
                mainLooper = Looper.myLooper();
            } else {
                mainLooper = Looper.getMainLooper();
            }
            this.a = new Handler(mainLooper);
        }
    }

    public i() {
        this(false, (a0) new a0.a(0));
    }

    private void b(int i, Collection<f> collection) {
        Iterator<f> it = collection.iterator();
        while (it.hasNext()) {
            a(i, it.next());
            i++;
        }
    }

    private void q() {
        this.r0 = false;
        List arrayList = this.n0.isEmpty() ? Collections.EMPTY_LIST : new ArrayList(this.n0);
        this.n0.clear();
        a(new b(this.k0, this.t0, this.u0, this.s0, this.o0), (Object) null);
        if (arrayList.isEmpty()) {
            return;
        }
        this.q0.a((x.b) this).a(6).a(arrayList).l();
    }

    public final synchronized s c(int i) {
        return this.j0.get(i).a;
    }

    public final synchronized void d(int i) {
        a(i, (Runnable) null);
    }

    public final synchronized void n() {
        a((Runnable) null);
    }

    public final synchronized int p() {
        return this.j0.size();
    }

    public static final class f implements Comparable<f> {
        public final s a;
        public int d;
        public int e;
        public int f;
        public boolean g;
        public boolean h;
        public c c = new c();
        public List<l> i = new ArrayList();
        public final Object b = new Object();

        public void a(int i, int i2, int i3) {
            this.d = i;
            this.e = i2;
            this.f = i3;
            this.g = false;
            this.h = false;
            this.i.clear();
        }

        public f(s sVar) {
            this.a = sVar;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(@NonNull f fVar) {
            return this.f - fVar.f;
        }
    }

    public static final class g<T> {
        public final int a;
        public final T b;

        @Nullable
        public final e c;

        public g(int i, T t, @Nullable Runnable runnable) {
            e eVar;
            this.a = i;
            if (runnable != null) {
                eVar = new e(runnable);
            } else {
                eVar = null;
            }
            this.c = eVar;
            this.b = t;
        }
    }

    public i(boolean z) {
        this(z, new a0.a(0));
    }

    private void e(int i) {
        f fVarRemove = this.k0.remove(i);
        c cVar = fVarRemove.c;
        a(i, -1, -cVar.b(), -cVar.a());
        fVarRemove.h = true;
        if (fVarRemove.i.isEmpty()) {
            a(fVarRemove);
        }
    }

    private void o() {
        for (int size = this.k0.size() - 1; size >= 0; size--) {
            e(size);
        }
    }

    public i(boolean z, a0 a0Var) {
        this(z, a0Var, new s[0]);
    }

    private void b(int i, int i2) {
        int iMin = Math.min(i, i2);
        int iMax = Math.max(i, i2);
        int iB = this.k0.get(iMin).e;
        int iA = this.k0.get(iMin).f;
        List<f> list = this.k0;
        list.add(i2, list.remove(i));
        while (iMin <= iMax) {
            f fVar = this.k0.get(iMin);
            fVar.e = iB;
            fVar.f = iA;
            iB += fVar.c.b();
            iA += fVar.c.a();
            iMin++;
        }
    }

    @Override // com.smartdigimkt.j4.f, com.smartdigimkt.j4.c
    public final void g() {
        super.g();
        this.k0.clear();
        this.q0 = null;
        this.s0 = this.s0.d();
        this.t0 = 0;
        this.u0 = 0;
    }

    public i(s... sVarArr) {
        this(false, sVarArr);
    }

    public final synchronized void a(s sVar) {
        a(this.j0.size(), sVar, (Runnable) null);
    }

    public i(boolean z, s... sVarArr) {
        this(z, new a0.a(0), sVarArr);
    }

    public final synchronized void a(s sVar, @Nullable Runnable runnable) {
        a(this.j0.size(), sVar, runnable);
    }

    public i(boolean z, a0 a0Var, s... sVarArr) {
        for (s sVar : sVarArr) {
            com.smartdigimkt.p4.a.a(sVar);
        }
        this.s0 = a0Var.a() > 0 ? a0Var.d() : a0Var;
        this.m0 = new IdentityHashMap();
        this.j0 = new ArrayList();
        this.k0 = new ArrayList();
        this.n0 = new ArrayList();
        this.l0 = new f(null);
        this.o0 = z;
        this.p0 = new e0.c();
        a((Collection<s>) Arrays.asList(sVarArr));
    }

    public final synchronized void a(int i, s sVar) {
        a(i, sVar, (Runnable) null);
    }

    public final synchronized void a(int i, s sVar, @Nullable Runnable runnable) {
        try {
            com.smartdigimkt.p4.a.a(sVar);
            f fVar = new f(sVar);
            this.j0.add(i, fVar);
            com.smartdigimkt.w3.h hVar = this.q0;
            if (hVar != null) {
                hVar.a((x.b) this).a(0).a(new g(i, fVar, runnable)).l();
            } else if (runnable != null) {
                runnable.run();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private int b(int i) {
        f fVar = this.l0;
        fVar.f = i;
        int iBinarySearch = Collections.binarySearch(this.k0, fVar);
        if (iBinarySearch < 0) {
            return (-iBinarySearch) - 2;
        }
        while (iBinarySearch < this.k0.size() - 1) {
            int i2 = iBinarySearch + 1;
            if (this.k0.get(i2).f != i) {
                break;
            }
            iBinarySearch = i2;
        }
        return iBinarySearch;
    }

    public final synchronized void a(Collection<s> collection) {
        a(this.j0.size(), collection, (Runnable) null);
    }

    public final synchronized void a(Collection<s> collection, @Nullable Runnable runnable) {
        a(this.j0.size(), collection, runnable);
    }

    public final synchronized void a(int i, Collection<s> collection) {
        a(i, collection, (Runnable) null);
    }

    public final synchronized void a(int i, Collection<s> collection, @Nullable Runnable runnable) {
        try {
            Iterator<s> it = collection.iterator();
            while (it.hasNext()) {
                com.smartdigimkt.p4.a.a(it.next());
            }
            ArrayList arrayList = new ArrayList(collection.size());
            Iterator<s> it2 = collection.iterator();
            while (it2.hasNext()) {
                arrayList.add(new f(it2.next()));
            }
            this.j0.addAll(i, arrayList);
            if (this.q0 != null && !collection.isEmpty()) {
                this.q0.a((x.b) this).a(1).a(new g(i, arrayList, runnable)).l();
            } else if (runnable != null) {
                runnable.run();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void a(int i, @Nullable Runnable runnable) {
        try {
            this.j0.remove(i);
            com.smartdigimkt.w3.h hVar = this.q0;
            if (hVar != null) {
                hVar.a((x.b) this).a(2).a(new g(i, null, runnable)).l();
            } else if (runnable != null) {
                runnable.run();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void a(int i, int i2) {
        a(i, i2, (Runnable) null);
    }

    public final synchronized void a(int i, int i2, @Nullable Runnable runnable) {
        if (i == i2) {
            return;
        }
        try {
            List<f> list = this.j0;
            list.add(i2, list.remove(i));
            com.smartdigimkt.w3.h hVar = this.q0;
            if (hVar != null) {
                hVar.a((x.b) this).a(3).a(new g(i, Integer.valueOf(i2), runnable)).l();
            } else if (runnable != null) {
                runnable.run();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void a(@Nullable Runnable runnable) {
        try {
            this.j0.clear();
            com.smartdigimkt.w3.h hVar = this.q0;
            if (hVar != null) {
                hVar.a((x.b) this).a(4).a(runnable != null ? new e(runnable) : null).l();
            } else if (runnable != null) {
                runnable.run();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.smartdigimkt.j4.f, com.smartdigimkt.j4.c
    public final synchronized void a(com.smartdigimkt.w3.h hVar, boolean z) {
        try {
            super.a(hVar, z);
            this.q0 = hVar;
            if (this.j0.isEmpty()) {
                q();
            } else {
                this.s0 = this.s0.a(0, this.j0.size());
                b(0, this.j0);
                a((e) null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.smartdigimkt.j4.s
    public final r a(s.a aVar, com.smartdigimkt.n4.b bVar) {
        f fVar = this.k0.get(b(aVar.a));
        l lVar = new l(fVar.a, aVar.a(aVar.a - fVar.f), bVar);
        this.m0.put(lVar, fVar);
        fVar.i.add(lVar);
        if (fVar.g) {
            lVar.a();
        }
        return lVar;
    }

    @Override // com.smartdigimkt.j4.s
    public final void a(r rVar) {
        f fVarRemove = this.m0.remove(rVar);
        ((l) rVar).d();
        fVarRemove.i.remove(rVar);
        if (fVarRemove.i.isEmpty() && fVarRemove.h) {
            a(fVarRemove);
        }
    }

    @Override // com.smartdigimkt.j4.f
    public final void a(f fVar, s sVar, com.smartdigimkt.w3.e0 e0Var, @Nullable Object obj) {
        a(fVar, e0Var);
    }

    @Override // com.smartdigimkt.j4.f
    @Nullable
    public s.a a(f fVar, s.a aVar) {
        for (int i = 0; i < fVar.i.size(); i++) {
            if (fVar.i.get(i).Y.d == aVar.d) {
                return aVar.a(aVar.a + fVar.f);
            }
        }
        return null;
    }

    @Override // com.smartdigimkt.j4.f
    public int a(f fVar, int i) {
        return i + fVar.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.smartdigimkt.w3.x.b
    public final void a(int i, Object obj) throws com.smartdigimkt.w3.g {
        switch (i) {
            case 0:
                g gVar = (g) obj;
                this.s0 = this.s0.a(gVar.a, 1);
                a(gVar.a, (f) gVar.b);
                a(gVar.c);
                return;
            case 1:
                g gVar2 = (g) obj;
                this.s0 = this.s0.a(gVar2.a, ((Collection) gVar2.b).size());
                b(gVar2.a, (Collection<f>) gVar2.b);
                a(gVar2.c);
                return;
            case 2:
                g gVar3 = (g) obj;
                this.s0 = this.s0.b(gVar3.a);
                e(gVar3.a);
                a(gVar3.c);
                return;
            case 3:
                g gVar4 = (g) obj;
                a0 a0VarB = this.s0.b(gVar4.a);
                this.s0 = a0VarB;
                this.s0 = a0VarB.a(((Integer) gVar4.b).intValue(), 1);
                b(gVar4.a, ((Integer) gVar4.b).intValue());
                a(gVar4.c);
                return;
            case 4:
                o();
                a((e) obj);
                return;
            case 5:
                q();
                return;
            case 6:
                List list = (List) obj;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    ((e) list.get(i2)).a();
                }
                return;
            default:
                throw new IllegalStateException();
        }
    }

    private void a(@Nullable e eVar) {
        if (!this.r0) {
            this.q0.a((x.b) this).a(5).l();
            this.r0 = true;
        }
        if (eVar != null) {
            this.n0.add(eVar);
        }
    }

    private void a(int i, f fVar) {
        if (i > 0) {
            f fVar2 = this.k0.get(i - 1);
            fVar.a(i, fVar2.e + fVar2.c.b(), fVar2.f + fVar2.c.a());
        } else {
            fVar.a(i, 0, 0);
        }
        a(i, 1, fVar.c.b(), fVar.c.a());
        this.k0.add(i, fVar);
        a(fVar, fVar.a);
    }

    private void a(f fVar, com.smartdigimkt.w3.e0 e0Var) {
        if (fVar != null) {
            c cVar = fVar.c;
            if (cVar.d() == e0Var) {
                return;
            }
            int iB = e0Var.b() - cVar.b();
            int iA = e0Var.a() - cVar.a();
            if (iB != 0 || iA != 0) {
                a(fVar.d + 1, 0, iB, iA);
            }
            fVar.c = cVar.a(e0Var);
            if (!fVar.g && !e0Var.c()) {
                e0Var.a(0, this.p0);
                long jF = this.p0.f() + this.p0.b();
                for (int i = 0; i < fVar.i.size(); i++) {
                    l lVar = fVar.i.get(i);
                    lVar.d(jF);
                    lVar.a();
                }
                fVar.g = true;
            }
            a((e) null);
            return;
        }
        throw new IllegalArgumentException();
    }

    private void a(int i, int i2, int i3, int i4) {
        this.t0 += i3;
        this.u0 += i4;
        while (i < this.k0.size()) {
            this.k0.get(i).d += i2;
            this.k0.get(i).e += i3;
            this.k0.get(i).f += i4;
            i++;
        }
    }
}
