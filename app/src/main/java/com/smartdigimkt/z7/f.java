package com.smartdigimkt.z7;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class f {
    private static final long k = 30000;
    private static final long l = 30000;
    private static final long m = 30000;
    private static final TimeUnit n = TimeUnit.MILLISECONDS;
    public long a;
    public TimeUnit b;
    public long c;
    public TimeUnit d;
    public long e;
    public TimeUnit f;
    public ExecutorService g;
    public final List<e> h;
    public d i;
    public int j;

    public static class b {
        private ExecutorService g;
        private d i;
        private int j;
        private long a = 30000;
        private TimeUnit b = f.n;
        private long c = 30000;
        private TimeUnit d = f.n;
        private long e = 30000;
        private TimeUnit f = f.n;
        final List<e> h = new ArrayList();

        public b a(ExecutorService executorService) {
            this.g = executorService;
            return this;
        }

        public b a(long j, TimeUnit timeUnit) {
            this.e = j;
            this.f = timeUnit;
            return this;
        }

        public b b(long j, TimeUnit timeUnit) {
            this.a = j;
            this.b = timeUnit;
            return this;
        }

        public b c(long j, TimeUnit timeUnit) {
            this.c = j;
            this.d = timeUnit;
            return this;
        }

        public b a(d dVar) {
            this.i = dVar;
            return this;
        }

        public b a(int i) {
            this.j = i;
            return this;
        }

        public f a() {
            f fVar = new f();
            fVar.e = this.e;
            fVar.f = this.f;
            fVar.c = this.c;
            fVar.d = this.d;
            fVar.a = this.a;
            fVar.b = this.b;
            fVar.g = this.g;
            fVar.i = this.i;
            fVar.j = this.j;
            if (!this.h.isEmpty()) {
                fVar.h.addAll(new ArrayList(this.h));
            }
            return fVar;
        }
    }

    private f() {
        this.h = new ArrayList();
    }
}
