package com.smartdigimkt.l7;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class b {
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    public static final int h = 6;
    public static final int i = 7;
    public static final int j = 8;
    public static final int k = 9;
    public static final int l = 10;
    public static final int m = 11;
    public static final int n = 12;
    public static final int o = 13;
    public static final int p = 14;
    public static final int q = 15;
    public static final int r = 16;
    public static final int s = 17;
    public static final int t = 18;
    private static volatile b u;
    private final com.smartdigimkt.l7.a a = new com.smartdigimkt.l7.a();
    private Handler b = new Handler(Looper.getMainLooper());

    public class a extends d {
        final /* synthetic */ long j0;
        final /* synthetic */ Runnable k0;

        public a(long j, Runnable runnable) {
            this.j0 = j;
            this.k0 = runnable;
        }

        @Override // com.smartdigimkt.l7.d
        public void d() {
            long j = this.j0;
            if (j > 0) {
                try {
                    Thread.sleep(j);
                } catch (InterruptedException unused) {
                }
            }
            b();
            this.k0.run();
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.l7.b$b, reason: collision with other inner class name */
    public class C0801b extends d {
        final /* synthetic */ Runnable j0;

        public C0801b(Runnable runnable) {
            this.j0 = runnable;
        }

        @Override // com.smartdigimkt.l7.d
        public void d() {
            this.j0.run();
        }
    }

    public static b a() {
        if (u == null) {
            synchronized (b.class) {
                try {
                    if (u == null) {
                        u = new b();
                    }
                } finally {
                }
            }
        }
        return u;
    }

    public void b(Runnable runnable, int i2) {
        a(runnable, i2, true);
    }

    public void c(Runnable runnable, long j2) {
        a(runnable, j2, 2);
    }

    public void d(Runnable runnable) {
        if (TextUtils.equals(Thread.currentThread().getName(), this.a.b(6))) {
            runnable.run();
        } else if (runnable != null) {
            C0801b c0801b = new C0801b(runnable);
            c0801b.a(Long.valueOf(System.currentTimeMillis() / 1000).intValue());
            a((d) c0801b, 6);
        }
    }

    public void e(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            this.b.post(runnable);
        }
    }

    public void f(Runnable runnable) {
        a(runnable, 13);
    }

    public void g() {
    }

    public void b(Runnable runnable) {
        a(runnable, 2, true);
    }

    public void c(Runnable runnable) {
        a(runnable, 2, true);
    }

    public boolean f() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public void g(Runnable runnable) {
        b(runnable, 2);
    }

    private b() {
    }

    public Executor b() {
        com.smartdigimkt.l7.a aVar = this.a;
        if (aVar != null) {
            return aVar.a();
        }
        return null;
    }

    public Executor c() {
        com.smartdigimkt.l7.a aVar = this.a;
        if (aVar != null) {
            return aVar.b();
        }
        return null;
    }

    public void b(Runnable runnable, long j2) {
        if (j2 <= 0 && Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            this.b.postDelayed(runnable, j2);
        }
    }

    public ScheduledExecutorService e() {
        com.smartdigimkt.l7.a aVar = this.a;
        if (aVar != null) {
            return aVar.d();
        }
        return null;
    }

    public void a(d dVar, int i2) {
        try {
            this.a.a(dVar, i2);
        } catch (Throwable unused) {
        }
    }

    public ExecutorService d() {
        com.smartdigimkt.l7.a aVar = this.a;
        if (aVar != null) {
            return aVar.c();
        }
        return null;
    }

    public void a(Runnable runnable, int i2, boolean z) {
        if (z) {
            a(runnable, 0L, i2);
        } else if (f()) {
            a(runnable, 0L, i2);
        } else {
            runnable.run();
        }
    }

    public void a(Runnable runnable, int i2) {
        if (f()) {
            b(runnable, i2);
        } else {
            runnable.run();
        }
    }

    public void a(Runnable runnable, long j2, int i2) {
        if (runnable != null) {
            a aVar = new a(j2, runnable);
            aVar.a(Long.valueOf(System.currentTimeMillis() / 1000).intValue());
            a((d) aVar, i2);
        }
    }

    public void a(Runnable runnable, long j2) {
        a(runnable, j2, 2);
    }

    public Handler a(int i2) {
        return this.a.a(i2);
    }

    public void a(Runnable runnable) {
        this.b.removeCallbacks(runnable);
    }
}
