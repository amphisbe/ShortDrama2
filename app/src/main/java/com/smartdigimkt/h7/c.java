package com.smartdigimkt.h7;

import android.os.SystemClock;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class c {
    long a;
    long b;
    Runnable c;
    boolean d;
    boolean e;
    private final com.smartdigimkt.h7.a f;
    b g;

    public class a implements b {
        @Override // com.smartdigimkt.h7.b
        public boolean a() {
            return false;
        }

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar = c.this;
            cVar.d = false;
            cVar.b = -1L;
            if (cVar.e) {
                com.smartdigimkt.l7.b.a().e(c.this.c);
            } else {
                com.smartdigimkt.l7.b.a().g(c.this.c);
            }
        }
    }

    public c(long j, Runnable runnable) {
        this.d = false;
        this.e = true;
        this.f = e.c();
        this.g = new a();
        this.b = j;
        this.c = runnable;
    }

    public synchronized void a() {
        if (this.d) {
            this.d = false;
            this.b -= SystemClock.elapsedRealtime() - this.a;
            this.f.a(this.g);
        }
    }

    public synchronized void b() {
        if (this.b >= 0 && !this.d) {
            this.d = true;
            this.a = SystemClock.elapsedRealtime();
            this.f.a(this.g, this.b);
        }
    }

    public synchronized void c() {
        this.d = false;
        this.f.a(this.g);
        this.b = -1L;
    }

    public c(long j, Runnable runnable, boolean z) {
        this(j, runnable);
        this.e = z;
    }
}
