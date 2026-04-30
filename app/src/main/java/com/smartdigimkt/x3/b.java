package com.smartdigimkt.x3;

import android.net.NetworkInfo;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.smartdigimkt.j4.f0;
import com.smartdigimkt.j4.s;
import com.smartdigimkt.j4.t;
import com.smartdigimkt.m4.g;
import com.smartdigimkt.w3.e0;
import com.smartdigimkt.w3.m;
import com.smartdigimkt.w3.v;
import com.smartdigimkt.z3.d;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public interface b {
    void a(a aVar);

    void a(a aVar, int i);

    void a(a aVar, int i, int i2);

    void a(a aVar, int i, int i2, int i3, float f);

    void a(a aVar, int i, long j);

    void a(a aVar, int i, long j, long j2);

    void a(a aVar, int i, m mVar);

    void a(a aVar, int i, d dVar);

    void a(a aVar, int i, String str, long j);

    void a(a aVar, @Nullable NetworkInfo networkInfo);

    void a(a aVar, Surface surface);

    void a(a aVar, com.smartdigimkt.e4.a aVar2);

    void a(a aVar, f0 f0Var, g gVar);

    void a(a aVar, t.b bVar, t.c cVar);

    void a(a aVar, t.b bVar, t.c cVar, IOException iOException, boolean z);

    void a(a aVar, t.c cVar);

    void a(a aVar, com.smartdigimkt.w3.g gVar);

    void a(a aVar, v vVar);

    void a(a aVar, Exception exc);

    void a(a aVar, boolean z);

    void a(a aVar, boolean z, int i);

    void b(a aVar);

    void b(a aVar, int i);

    void b(a aVar, int i, long j, long j2);

    void b(a aVar, int i, d dVar);

    void b(a aVar, t.b bVar, t.c cVar);

    void b(a aVar, t.c cVar);

    void b(a aVar, boolean z);

    void c(a aVar);

    void c(a aVar, int i);

    void c(a aVar, t.b bVar, t.c cVar);

    void d(a aVar);

    void d(a aVar, int i);

    void e(a aVar);

    void f(a aVar);

    void g(a aVar);

    void h(a aVar);

    public static final class a {
        public final long a;
        public final e0 b;
        public final int c;

        @Nullable
        public final s.a d;
        public final long e;
        public final long f;
        public final long g;

        public a(long j, e0 e0Var, int i, @Nullable s.a aVar, long j2, long j3, long j4) {
            this.a = j;
            this.b = e0Var;
            this.c = i;
            this.d = aVar;
            this.e = j2;
            this.f = j3;
            this.g = j4;
        }
    }
}
