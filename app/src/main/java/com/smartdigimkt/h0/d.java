package com.smartdigimkt.h0;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class d implements com.smartdigimkt.h0.c {
    private final String a = d.class.getSimpleName();
    private final Executor b;

    public class a implements Executor {
        final /* synthetic */ Handler a;

        public a(Handler handler) {
            this.a = handler;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.a.post(runnable);
        }
    }

    public class b implements Runnable {
        final /* synthetic */ j X;

        public b(j jVar) {
            this.X = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.X.c();
        }
    }

    public class c implements Runnable {
        final /* synthetic */ j X;

        public c(j jVar) {
            this.X = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.X.b();
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.h0.d$d, reason: collision with other inner class name */
    public class RunnableC0765d implements Runnable {
        final /* synthetic */ j X;

        public RunnableC0765d(j jVar) {
            this.X = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.X.e();
        }
    }

    public class e implements Runnable {
        final /* synthetic */ j X;

        public e(j jVar) {
            this.X = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.X.d();
        }
    }

    public class f implements Runnable {
        final /* synthetic */ j X;

        public f(j jVar) {
            this.X = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.X.f();
        }
    }

    public class g implements Runnable {
        final /* synthetic */ j X;
        final /* synthetic */ long Y;
        final /* synthetic */ long Z;

        public g(j jVar, long j, long j2) {
            this.X = jVar;
            this.Y = j;
            this.Z = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.X.a(this.Y, this.Z);
        }
    }

    public class h implements Runnable {
        private final j X;
        private final l Y;

        public h(j jVar, l lVar) {
            this.X = jVar;
            this.Y = lVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.X.p()) {
                this.X.a("canceled-at-delivery");
                this.X.b();
                return;
            }
            if (this.Y.a()) {
                this.X.a(this.Y);
            } else {
                this.X.a(this.Y.b);
            }
            this.X.a("done");
            this.X.c();
        }
    }

    @Override // com.smartdigimkt.h0.c
    public void a(j<?> jVar, l<?> lVar) {
        Executor executor = this.b;
        if (executor != null) {
            executor.execute(new h(jVar, lVar));
        }
    }

    @Override // com.smartdigimkt.h0.c
    public void b(j<?> jVar) {
        Executor executor = this.b;
        if (executor != null) {
            executor.execute(new c(jVar));
        }
    }

    @Override // com.smartdigimkt.h0.c
    public void c(j<?> jVar) {
        Executor executor = this.b;
        if (executor != null) {
            executor.execute(new RunnableC0765d(jVar));
        }
    }

    @Override // com.smartdigimkt.h0.c
    public void d(j<?> jVar) {
        Executor executor = this.b;
        if (executor != null) {
            executor.execute(new e(jVar));
        }
    }

    @Override // com.smartdigimkt.h0.c
    public void e(j<?> jVar) {
        Executor executor = this.b;
        if (executor != null) {
            executor.execute(new f(jVar));
        }
    }

    public d(Handler handler) {
        this.b = new a(handler);
    }

    @Override // com.smartdigimkt.h0.c
    public void a(j<?> jVar, com.smartdigimkt.i0.a aVar) {
        if (this.b != null) {
            this.b.execute(new h(jVar, l.a(aVar)));
        }
    }

    @Override // com.smartdigimkt.h0.c
    public void a(j<?> jVar) {
        Executor executor = this.b;
        if (executor != null) {
            executor.execute(new b(jVar));
        }
    }

    @Override // com.smartdigimkt.h0.c
    public void a(j<?> jVar, long j, long j2) {
        Executor executor = this.b;
        if (executor != null) {
            executor.execute(new g(jVar, j, j2));
        }
    }
}
