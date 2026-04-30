package com.smartdigimkt.w3;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.smartdigimkt.k4.a;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class e0 {
    public static final e0 a = new a();

    public class a extends e0 {
        @Override // com.smartdigimkt.w3.e0
        public int a() {
            return 0;
        }

        @Override // com.smartdigimkt.w3.e0
        public int b() {
            return 0;
        }

        @Override // com.smartdigimkt.w3.e0
        public int a(Object obj) {
            return -1;
        }

        @Override // com.smartdigimkt.w3.e0
        public c a(int i, c cVar, boolean z, long j) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.smartdigimkt.w3.e0
        public b a(int i, b bVar, boolean z) {
            throw new IndexOutOfBoundsException();
        }
    }

    public static final class b {
        public Object a;
        public Object b;
        public int c;
        public long d;
        private long e;
        private com.smartdigimkt.k4.a f;

        public b a(Object obj, Object obj2, int i, long j, long j2) {
            return a(obj, obj2, i, j, j2, com.smartdigimkt.k4.a.k);
        }

        public long b(int i) {
            return this.f.b[i];
        }

        public long c() {
            return com.smartdigimkt.w3.b.b(this.d);
        }

        public long d() {
            return this.d;
        }

        public b a(Object obj, Object obj2, int i, long j, long j2, com.smartdigimkt.k4.a aVar) {
            this.a = obj;
            this.b = obj2;
            this.c = i;
            this.d = j;
            this.e = j2;
            this.f = aVar;
            return this;
        }

        public int b(int i, int i2) {
            return this.f.c[i].a(i2);
        }

        public int c(int i) {
            return this.f.c[i].a();
        }

        public boolean d(int i) {
            return !this.f.c[i].b();
        }

        public long e() {
            return com.smartdigimkt.w3.b.b(this.e);
        }

        public long f() {
            return this.e;
        }

        public int b(long j) {
            return this.f.b(j);
        }

        public boolean c(int i, int i2) {
            a.C0786a c0786a = this.f.c[i];
            return (c0786a.a == -1 || c0786a.c[i2] == 0) ? false : true;
        }

        public long b() {
            return this.f.d;
        }

        public int a() {
            return this.f.a;
        }

        public int a(long j) {
            return this.f.a(j);
        }

        public int a(int i) {
            return this.f.c[i].a;
        }

        public long a(int i, int i2) {
            a.C0786a c0786a = this.f.c[i];
            if (c0786a.a != -1) {
                return c0786a.d[i2];
            }
            return -9223372036854775807L;
        }
    }

    public static final class c {

        @Nullable
        public Object a;
        public long b;
        public long c;
        public boolean d;
        public boolean e;
        public int f;
        public int g;
        public long h;
        public long i;
        public long j;

        public c a(@Nullable Object obj, long j, long j2, boolean z, boolean z2, long j3, long j4, int i, int i2, long j5) {
            this.a = obj;
            this.b = j;
            this.c = j2;
            this.d = z;
            this.e = z2;
            this.h = j3;
            this.i = j4;
            this.f = i;
            this.g = i2;
            this.j = j5;
            return this;
        }

        public long b() {
            return this.h;
        }

        public long c() {
            return com.smartdigimkt.w3.b.b(this.i);
        }

        public long d() {
            return this.i;
        }

        public long e() {
            return com.smartdigimkt.w3.b.b(this.j);
        }

        public long f() {
            return this.j;
        }

        public long a() {
            return com.smartdigimkt.w3.b.b(this.h);
        }
    }

    public abstract int a();

    public int a(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == b(z)) {
                return -1;
            }
            return i + 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == b(z) ? a(z) : i + 1;
        }
        throw new IllegalStateException();
    }

    public abstract int a(Object obj);

    public abstract b a(int i, b bVar, boolean z);

    public abstract c a(int i, c cVar, boolean z, long j);

    public abstract int b();

    public int b(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == a(z)) {
                return -1;
            }
            return i - 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == a(z) ? b(z) : i - 1;
        }
        throw new IllegalStateException();
    }

    public final boolean c() {
        if (b() == 0) {
            return true;
        }
        return false;
    }

    public int a(boolean z) {
        return c() ? -1 : 0;
    }

    public int b(boolean z) {
        if (c()) {
            return -1;
        }
        return b() - 1;
    }

    public final c a(int i, c cVar) {
        return a(i, cVar, false);
    }

    public final boolean b(int i, b bVar, c cVar, int i2, boolean z) {
        return a(i, bVar, cVar, i2, z) == -1;
    }

    public final c a(int i, c cVar, boolean z) {
        return a(i, cVar, z, 0L);
    }

    public final int a(int i, b bVar, c cVar, int i2, boolean z) {
        int i3 = a(i, bVar).c;
        if (a(i3, cVar).g != i) {
            return i + 1;
        }
        int iA = a(i3, i2, z);
        if (iA == -1) {
            return -1;
        }
        return a(iA, cVar).f;
    }

    public final Pair<Integer, Long> a(c cVar, b bVar, int i, long j) {
        return a(cVar, bVar, i, j, 0L);
    }

    public final Pair<Integer, Long> a(c cVar, b bVar, int i, long j, long j2) {
        com.smartdigimkt.p4.a.a(i, 0, b());
        a(i, cVar, false, j2);
        if (j == -9223372036854775807L) {
            j = cVar.b();
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = cVar.f;
        long jF = cVar.f() + j;
        long jD = a(i2, bVar).d();
        while (jD != -9223372036854775807L && jF >= jD && i2 < cVar.g) {
            jF -= jD;
            i2++;
            jD = a(i2, bVar).d();
        }
        return Pair.create(Integer.valueOf(i2), Long.valueOf(jF));
    }

    public final b a(int i, b bVar) {
        return a(i, bVar, false);
    }
}
