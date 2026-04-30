package com.smartdigimkt.j4;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.smartdigimkt.j4.s;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public interface t {

    public static final class a {
        public final int a;

        @Nullable
        public final s.a b;
        private final CopyOnWriteArrayList<j> c;
        private final long d;

        /* JADX INFO: renamed from: com.smartdigimkt.j4.t$a$a, reason: collision with other inner class name */
        public class RunnableC0778a implements Runnable {
            final /* synthetic */ t X;

            public RunnableC0778a(t tVar) {
                this.X = tVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                t tVar = this.X;
                a aVar = a.this;
                tVar.b(aVar.a, aVar.b);
            }
        }

        public class b implements Runnable {
            final /* synthetic */ t X;

            public b(t tVar) {
                this.X = tVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                t tVar = this.X;
                a aVar = a.this;
                tVar.c(aVar.a, aVar.b);
            }
        }

        public class c implements Runnable {
            final /* synthetic */ t X;
            final /* synthetic */ b Y;
            final /* synthetic */ c Z;

            public c(t tVar, b bVar, c cVar) {
                this.X = tVar;
                this.Y = bVar;
                this.Z = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                t tVar = this.X;
                a aVar = a.this;
                tVar.a(aVar.a, aVar.b, this.Y, this.Z);
            }
        }

        public class d implements Runnable {
            final /* synthetic */ t X;
            final /* synthetic */ b Y;
            final /* synthetic */ c Z;

            public d(t tVar, b bVar, c cVar) {
                this.X = tVar;
                this.Y = bVar;
                this.Z = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                t tVar = this.X;
                a aVar = a.this;
                tVar.b(aVar.a, aVar.b, this.Y, this.Z);
            }
        }

        public class e implements Runnable {
            final /* synthetic */ t X;
            final /* synthetic */ b Y;
            final /* synthetic */ c Z;

            public e(t tVar, b bVar, c cVar) {
                this.X = tVar;
                this.Y = bVar;
                this.Z = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                t tVar = this.X;
                a aVar = a.this;
                tVar.c(aVar.a, aVar.b, this.Y, this.Z);
            }
        }

        public class f implements Runnable {
            final /* synthetic */ t X;
            final /* synthetic */ b Y;
            final /* synthetic */ c Z;
            final /* synthetic */ IOException e0;
            final /* synthetic */ boolean f0;

            public f(t tVar, b bVar, c cVar, IOException iOException, boolean z) {
                this.X = tVar;
                this.Y = bVar;
                this.Z = cVar;
                this.e0 = iOException;
                this.f0 = z;
            }

            @Override // java.lang.Runnable
            public void run() {
                t tVar = this.X;
                a aVar = a.this;
                tVar.a(aVar.a, aVar.b, this.Y, this.Z, this.e0, this.f0);
            }
        }

        public class g implements Runnable {
            final /* synthetic */ t X;

            public g(t tVar) {
                this.X = tVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                t tVar = this.X;
                a aVar = a.this;
                tVar.a(aVar.a, aVar.b);
            }
        }

        public class h implements Runnable {
            final /* synthetic */ t X;
            final /* synthetic */ c Y;

            public h(t tVar, c cVar) {
                this.X = tVar;
                this.Y = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                t tVar = this.X;
                a aVar = a.this;
                tVar.a(aVar.a, aVar.b, this.Y);
            }
        }

        public class i implements Runnable {
            final /* synthetic */ t X;
            final /* synthetic */ c Y;

            public i(t tVar, c cVar) {
                this.X = tVar;
                this.Y = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                t tVar = this.X;
                a aVar = a.this;
                tVar.b(aVar.a, aVar.b, this.Y);
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        @CheckResult
        public a a(int i2, @Nullable s.a aVar, long j2) {
            return new a(this.c, i2, aVar, j2);
        }

        public void b() {
            com.smartdigimkt.p4.a.b(this.b != null);
            for (j jVar : this.c) {
                a(jVar.a, new b(jVar.b));
            }
        }

        public void c(b bVar, c cVar) {
            for (j jVar : this.c) {
                a(jVar.a, new c(jVar.b, bVar, cVar));
            }
        }

        public static final class j {
            public final Handler a;
            public final t b;

            public j(Handler handler, t tVar) {
                this.a = handler;
                this.b = tVar;
            }
        }

        private a(CopyOnWriteArrayList<j> copyOnWriteArrayList, int i2, @Nullable s.a aVar, long j2) {
            this.c = copyOnWriteArrayList;
            this.a = i2;
            this.b = aVar;
            this.d = j2;
        }

        public void a(Handler handler, t tVar) {
            com.smartdigimkt.p4.a.a((handler == null || tVar == null) ? false : true);
            this.c.add(new j(handler, tVar));
        }

        public void a(t tVar) {
            for (j jVar : this.c) {
                if (jVar.b == tVar) {
                    this.c.remove(jVar);
                }
            }
        }

        public void c() {
            com.smartdigimkt.p4.a.b(this.b != null);
            for (j jVar : this.c) {
                a(jVar.a, new g(jVar.b));
            }
        }

        public void b(com.smartdigimkt.n4.k kVar, int i2, long j2, long j3, long j4) {
            b(kVar, i2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j2, j3, j4);
        }

        public void b(com.smartdigimkt.n4.k kVar, int i2, int i3, @Nullable com.smartdigimkt.w3.m mVar, int i4, @Nullable Object obj, long j2, long j3, long j4, long j5, long j6) {
            b(new b(kVar, j4, j5, j6), new c(i2, i3, mVar, i4, obj, a(j2), a(j3)));
        }

        public void a() {
            com.smartdigimkt.p4.a.b(this.b != null);
            for (j jVar : this.c) {
                a(jVar.a, new RunnableC0778a(jVar.b));
            }
        }

        public void b(b bVar, c cVar) {
            for (j jVar : this.c) {
                a(jVar.a, new d(jVar.b, bVar, cVar));
            }
        }

        public void a(com.smartdigimkt.n4.k kVar, int i2, long j2) {
            a(kVar, i2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j2);
        }

        public void a(com.smartdigimkt.n4.k kVar, int i2, int i3, @Nullable com.smartdigimkt.w3.m mVar, int i4, @Nullable Object obj, long j2, long j3, long j4) {
            c(new b(kVar, j4, 0L, 0L), new c(i2, i3, mVar, i4, obj, a(j2), a(j3)));
        }

        public void b(c cVar) {
            for (j jVar : this.c) {
                a(jVar.a, new h(jVar.b, cVar));
            }
        }

        public void a(com.smartdigimkt.n4.k kVar, int i2, long j2, long j3, long j4) {
            a(kVar, i2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j2, j3, j4);
        }

        public void a(com.smartdigimkt.n4.k kVar, int i2, int i3, @Nullable com.smartdigimkt.w3.m mVar, int i4, @Nullable Object obj, long j2, long j3, long j4, long j5, long j6) {
            a(new b(kVar, j4, j5, j6), new c(i2, i3, mVar, i4, obj, a(j2), a(j3)));
        }

        public void a(b bVar, c cVar) {
            for (j jVar : this.c) {
                a(jVar.a, new e(jVar.b, bVar, cVar));
            }
        }

        public void a(com.smartdigimkt.n4.k kVar, int i2, long j2, long j3, long j4, IOException iOException, boolean z) {
            a(kVar, i2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j2, j3, j4, iOException, z);
        }

        public void a(com.smartdigimkt.n4.k kVar, int i2, int i3, @Nullable com.smartdigimkt.w3.m mVar, int i4, @Nullable Object obj, long j2, long j3, long j4, long j5, long j6, IOException iOException, boolean z) {
            a(new b(kVar, j4, j5, j6), new c(i2, i3, mVar, i4, obj, a(j2), a(j3)), iOException, z);
        }

        public void a(b bVar, c cVar, IOException iOException, boolean z) {
            for (j jVar : this.c) {
                a(jVar.a, new f(jVar.b, bVar, cVar, iOException, z));
            }
        }

        public void a(int i2, long j2, long j3) {
            b(new c(1, i2, null, 3, null, a(j2), a(j3)));
        }

        public void a(int i2, @Nullable com.smartdigimkt.w3.m mVar, int i3, @Nullable Object obj, long j2) {
            a(new c(1, i2, mVar, i3, obj, a(j2), -9223372036854775807L));
        }

        public void a(c cVar) {
            for (j jVar : this.c) {
                a(jVar.a, new i(jVar.b, cVar));
            }
        }

        private long a(long j2) {
            long jB = com.smartdigimkt.w3.b.b(j2);
            if (jB == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.d + jB;
        }

        private void a(Handler handler, Runnable runnable) {
            if (handler.getLooper() == Looper.myLooper()) {
                runnable.run();
            } else {
                handler.post(runnable);
            }
        }
    }

    void a(int i, s.a aVar);

    void a(int i, @Nullable s.a aVar, b bVar, c cVar);

    void a(int i, @Nullable s.a aVar, b bVar, c cVar, IOException iOException, boolean z);

    void a(int i, s.a aVar, c cVar);

    void b(int i, s.a aVar);

    void b(int i, @Nullable s.a aVar, b bVar, c cVar);

    void b(int i, @Nullable s.a aVar, c cVar);

    void c(int i, s.a aVar);

    void c(int i, @Nullable s.a aVar, b bVar, c cVar);

    public static final class b {
        public final com.smartdigimkt.n4.k a;
        public final long b;
        public final long c;
        public final long d;

        public b(com.smartdigimkt.n4.k kVar, long j, long j2, long j3) {
            this.a = kVar;
            this.b = j;
            this.c = j2;
            this.d = j3;
        }
    }

    public static final class c {
        public final int a;
        public final int b;

        @Nullable
        public final com.smartdigimkt.w3.m c;
        public final int d;

        @Nullable
        public final Object e;
        public final long f;
        public final long g;

        public c(int i, int i2, @Nullable com.smartdigimkt.w3.m mVar, int i3, @Nullable Object obj, long j, long j2) {
            this.a = i;
            this.b = i2;
            this.c = mVar;
            this.d = i3;
            this.e = obj;
            this.f = j;
            this.g = j2;
        }
    }
}
