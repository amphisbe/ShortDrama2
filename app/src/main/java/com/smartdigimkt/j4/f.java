package com.smartdigimkt.j4;

import android.os.Handler;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.smartdigimkt.j4.s;
import com.smartdigimkt.j4.t;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class f<T> extends com.smartdigimkt.j4.c {
    private final HashMap<T, c> g0 = new HashMap<>();
    private com.smartdigimkt.w3.h h0;
    private Handler i0;

    public class a implements s.b {
        final /* synthetic */ Object X;

        public a(Object obj) {
            this.X = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.smartdigimkt.j4.s.b
        public void a(s sVar, com.smartdigimkt.w3.e0 e0Var, @Nullable Object obj) {
            f.this.a(this.X, sVar, e0Var, obj);
        }
    }

    public final class b implements t {

        @Nullable
        private final T a;
        private t.a b;

        @Override // com.smartdigimkt.j4.t
        public void a(int i, @Nullable s.a aVar, t.b bVar, t.c cVar) {
            if (d(i, aVar)) {
                this.b.c(bVar, a(cVar));
            }
        }

        @Override // com.smartdigimkt.j4.t
        public void b(int i, s.a aVar) {
            if (d(i, aVar)) {
                this.b.a();
            }
        }

        @Override // com.smartdigimkt.j4.t
        public void c(int i, s.a aVar) {
            if (d(i, aVar)) {
                this.b.b();
            }
        }

        public b(T t) {
            this.b = f.this.a((s.a) null);
            this.a = t;
        }

        private boolean d(int i, @Nullable s.a aVar) {
            s.a aVarA;
            if (aVar != null) {
                aVarA = f.this.a(this.a, aVar);
                if (aVarA == null) {
                    return false;
                }
            } else {
                aVarA = null;
            }
            int iA = f.this.a((Object) this.a, i);
            t.a aVar2 = this.b;
            if (aVar2.a == iA && com.smartdigimkt.p4.f0.a(aVar2.b, aVarA)) {
                return true;
            }
            this.b = f.this.a(iA, aVarA, 0L);
            return true;
        }

        @Override // com.smartdigimkt.j4.t
        public void a(int i, @Nullable s.a aVar, t.b bVar, t.c cVar, IOException iOException, boolean z) {
            if (d(i, aVar)) {
                this.b.a(bVar, a(cVar), iOException, z);
            }
        }

        @Override // com.smartdigimkt.j4.t
        public void b(int i, @Nullable s.a aVar, t.b bVar, t.c cVar) {
            if (d(i, aVar)) {
                this.b.b(bVar, a(cVar));
            }
        }

        @Override // com.smartdigimkt.j4.t
        public void c(int i, @Nullable s.a aVar, t.b bVar, t.c cVar) {
            if (d(i, aVar)) {
                this.b.a(bVar, a(cVar));
            }
        }

        @Override // com.smartdigimkt.j4.t
        public void b(int i, @Nullable s.a aVar, t.c cVar) {
            if (d(i, aVar)) {
                this.b.a(a(cVar));
            }
        }

        @Override // com.smartdigimkt.j4.t
        public void a(int i, s.a aVar) {
            if (d(i, aVar)) {
                this.b.c();
            }
        }

        @Override // com.smartdigimkt.j4.t
        public void a(int i, @Nullable s.a aVar, t.c cVar) {
            if (d(i, aVar)) {
                this.b.b(a(cVar));
            }
        }

        private t.c a(t.c cVar) {
            long jA = f.this.a(this.a, cVar.f);
            long jA2 = f.this.a(this.a, cVar.g);
            return (jA == cVar.f && jA2 == cVar.g) ? cVar : new t.c(cVar.a, cVar.b, cVar.c, cVar.d, cVar.e, jA, jA2);
        }
    }

    public int a(@Nullable T t, int i) {
        return i;
    }

    public abstract void a(@Nullable T t, s sVar, com.smartdigimkt.w3.e0 e0Var, @Nullable Object obj);

    public static final class c {
        public final s a;
        public final s.b b;
        public final t c;

        public c(s sVar, s.b bVar, t tVar) {
            this.a = sVar;
            this.b = bVar;
            this.c = tVar;
        }
    }

    public long a(@Nullable T t, long j) {
        return j;
    }

    @Override // com.smartdigimkt.j4.s
    @CallSuper
    public void b() throws IOException {
        Iterator<c> it = this.g0.values().iterator();
        while (it.hasNext()) {
            it.next().a.b();
        }
    }

    @Override // com.smartdigimkt.j4.c
    @CallSuper
    public void g() {
        for (c cVar : this.g0.values()) {
            cVar.a.a(cVar.b);
            cVar.a.a(cVar.c);
        }
        this.g0.clear();
        this.h0 = null;
    }

    @Nullable
    public s.a a(@Nullable T t, s.a aVar) {
        return aVar;
    }

    @Override // com.smartdigimkt.j4.c
    @CallSuper
    public void a(com.smartdigimkt.w3.h hVar, boolean z) {
        this.h0 = hVar;
        this.i0 = new Handler();
    }

    public final void a(@Nullable T t, s sVar) {
        com.smartdigimkt.p4.a.a(!this.g0.containsKey(t));
        a aVar = new a(t);
        b bVar = new b(t);
        this.g0.put(t, new c(sVar, aVar, bVar));
        sVar.a(this.i0, bVar);
        sVar.a(this.h0, false, aVar);
    }

    public final void a(@Nullable T t) {
        c cVarRemove = this.g0.remove(t);
        cVarRemove.a.a(cVarRemove.b);
        cVarRemove.a.a(cVarRemove.c);
    }
}
