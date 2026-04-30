package com.smartdigimkt.n4;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.smartdigimkt.n4.d;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class m implements d, a0<Object> {
    public static final long k = 1000000;
    public static final int l = 2000;
    private static final int m = 2000;
    private static final int n = 524288;

    @Nullable
    private final Handler a;

    @Nullable
    private final d.a b;
    private final com.smartdigimkt.p4.y c;
    private final com.smartdigimkt.p4.c d;
    private int e;
    private long f;
    private long g;
    private long h;
    private long i;
    private long j;

    public class a implements Runnable {
        final /* synthetic */ int X;
        final /* synthetic */ long Y;
        final /* synthetic */ long Z;

        public a(int i, long j, long j2) {
            this.X = i;
            this.Y = j;
            this.Z = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.this.b.b(this.X, this.Y, this.Z);
        }
    }

    public /* synthetic */ m(Handler handler, d.a aVar, long j, int i, com.smartdigimkt.p4.c cVar, a aVar2) {
        this(handler, aVar, j, i, cVar);
    }

    public m() {
        this(null, null, 1000000L, 2000, com.smartdigimkt.p4.c.a);
    }

    @Override // com.smartdigimkt.n4.d
    public synchronized long a() {
        return this.j;
    }

    public static final class b {

        @Nullable
        private Handler a;

        @Nullable
        private d.a b;
        private long c = 1000000;
        private int d = 2000;
        private com.smartdigimkt.p4.c e = com.smartdigimkt.p4.c.a;

        public b a(Handler handler, d.a aVar) {
            com.smartdigimkt.p4.a.a((handler == null || aVar == null) ? false : true);
            this.a = handler;
            this.b = aVar;
            return this;
        }

        public b a(int i) {
            this.d = i;
            return this;
        }

        public b a(long j) {
            this.c = j;
            return this;
        }

        public b a(com.smartdigimkt.p4.c cVar) {
            this.e = cVar;
            return this;
        }

        public m a() {
            return new m(this.a, this.b, this.c, this.d, this.e, null);
        }
    }

    @Deprecated
    public m(Handler handler, d.a aVar) {
        this(handler, aVar, 1000000L, 2000, com.smartdigimkt.p4.c.a);
    }

    @Override // com.smartdigimkt.n4.a0
    public synchronized void a(Object obj, k kVar) {
        try {
            if (this.e == 0) {
                this.f = this.d.b();
            }
            this.e++;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Deprecated
    public m(Handler handler, d.a aVar, int i) {
        this(handler, aVar, 1000000L, i, com.smartdigimkt.p4.c.a);
    }

    private m(@Nullable Handler handler, @Nullable d.a aVar, long j, int i, com.smartdigimkt.p4.c cVar) {
        this.a = handler;
        this.b = aVar;
        this.c = new com.smartdigimkt.p4.y(i);
        this.d = cVar;
        this.j = j;
    }

    @Override // com.smartdigimkt.n4.a0
    public synchronized void a(Object obj, int i) {
        this.g += (long) i;
    }

    @Override // com.smartdigimkt.n4.a0
    public synchronized void a(Object obj) throws Throwable {
        Throwable th;
        try {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            com.smartdigimkt.p4.a.b(this.e > 0);
            long jB = this.d.b();
            int i = (int) (jB - this.f);
            this.h += i;
            long j = this.i;
            long j2 = this.g;
            this.i = j + j2;
            if (i > 0) {
                try {
                    this.c.a((int) Math.sqrt(j2), (8000 * j2) / r7);
                    if (this.h >= 2000 || this.i >= 524288) {
                        this.j = (long) this.c.a(0.5f);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    throw th;
                }
            }
            a(i, this.g, this.j);
            int i2 = this.e - 1;
            this.e = i2;
            if (i2 > 0) {
                this.f = jB;
            }
            this.g = 0L;
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    private void a(int i, long j, long j2) {
        Handler handler = this.a;
        if (handler == null || this.b == null) {
            return;
        }
        handler.post(new a(i, j, j2));
    }
}
