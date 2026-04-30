package com.smartdigimkt.w3;

import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class x {
    private final b a;
    private final a b;
    private final e0 c;
    private int d;
    private Object e;
    private Handler f;
    private int g;
    private long h = -9223372036854775807L;
    private boolean i = true;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;

    public interface a {
        void a(x xVar);
    }

    public interface b {
        void a(int i, Object obj) throws g;
    }

    public x a(int i) {
        com.smartdigimkt.p4.a.b(!this.j);
        this.d = i;
        return this;
    }

    public x b(boolean z) {
        com.smartdigimkt.p4.a.b(!this.j);
        this.i = z;
        return this;
    }

    public synchronized boolean k() {
        return this.m;
    }

    public boolean c() {
        return this.i;
    }

    public Handler d() {
        return this.f;
    }

    public Object e() {
        return this.e;
    }

    public long f() {
        return this.h;
    }

    public b g() {
        return this.a;
    }

    public e0 h() {
        return this.c;
    }

    public int i() {
        return this.d;
    }

    public int j() {
        return this.g;
    }

    public x l() {
        com.smartdigimkt.p4.a.b(!this.j);
        if (this.h == -9223372036854775807L) {
            com.smartdigimkt.p4.a.a(this.i);
        }
        this.j = true;
        this.b.a(this);
        return this;
    }

    public x(a aVar, b bVar, e0 e0Var, int i, Handler handler) {
        this.b = aVar;
        this.a = bVar;
        this.c = e0Var;
        this.f = handler;
        this.g = i;
    }

    public x a(@Nullable Object obj) {
        com.smartdigimkt.p4.a.b(!this.j);
        this.e = obj;
        return this;
    }

    public synchronized x b() {
        com.smartdigimkt.p4.a.b(this.j);
        this.m = true;
        a(false);
        return this;
    }

    public x a(Handler handler) {
        com.smartdigimkt.p4.a.b(!this.j);
        this.f = handler;
        return this;
    }

    public x a(long j) {
        com.smartdigimkt.p4.a.b(!this.j);
        this.h = j;
        return this;
    }

    public x a(int i, long j) {
        com.smartdigimkt.p4.a.b(!this.j);
        com.smartdigimkt.p4.a.a(j != -9223372036854775807L);
        if (i >= 0 && (this.c.c() || i < this.c.b())) {
            this.g = i;
            this.h = j;
            return this;
        }
        throw new o(this.c, i, j);
    }

    public synchronized boolean a() throws InterruptedException, TimeoutException {
        boolean z;
        try {
            com.smartdigimkt.p4.a.b(this.j);
            com.smartdigimkt.p4.a.b(this.f.getLooper().getThread() != Thread.currentThread());
            long jElapsedRealtime = 500;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() + 500;
            while (true) {
                z = this.l;
                if (z || jElapsedRealtime <= 0) {
                    break;
                }
                wait(jElapsedRealtime);
                jElapsedRealtime = jElapsedRealtime2 - SystemClock.elapsedRealtime();
            }
            if (!z) {
                throw new TimeoutException("Message delivery time out");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.k;
    }

    public synchronized void a(boolean z) {
        this.k = z | this.k;
        this.l = true;
        notifyAll();
    }
}
