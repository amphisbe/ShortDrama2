package com.smartdigimkt.h0;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class k {
    private static final String g = "k";
    private Context a;
    private com.smartdigimkt.m0.a f;
    private Set<j> c = new HashSet();
    private ExecutorService d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue());
    private AtomicInteger e = new AtomicInteger();
    private com.smartdigimkt.h0.c b = new d(new Handler(Looper.getMainLooper()));

    public class a implements c {
        final /* synthetic */ Object a;

        public a(Object obj) {
            this.a = obj;
        }

        @Override // com.smartdigimkt.h0.k.c
        public boolean a(j<?> jVar) {
            if (jVar.m() == this.a) {
                return true;
            }
            return false;
        }
    }

    public class b implements Runnable {
        final /* synthetic */ j X;

        public b(j jVar) {
            this.X = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (k.this.f == null) {
                new i(k.this.a, null, k.this.b).b(this.X);
            } else {
                new i(k.this.a, null, k.this.b, k.this.f).b(this.X);
            }
        }
    }

    public interface c {
        boolean a(j<?> jVar);
    }

    public k(Context context) {
        this.a = context.getApplicationContext();
    }

    public int a() {
        return this.e.incrementAndGet();
    }

    public void b(j jVar) {
        synchronized (this) {
            this.c.remove(jVar);
        }
    }

    public void a(c cVar) {
        synchronized (this) {
            try {
                for (j jVar : this.c) {
                    if (cVar.a(jVar)) {
                        jVar.a();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public k(Context context, com.smartdigimkt.m0.a aVar) {
        this.f = aVar;
        this.a = context.getApplicationContext();
    }

    public void a(Object obj) {
        if (obj != null) {
            a((c) new a(obj));
            return;
        }
        throw new IllegalArgumentException("Cannot cancelAll with a null tag");
    }

    public void a(j jVar) {
        jVar.a(this);
        synchronized (this) {
            this.c.add(jVar);
        }
        jVar.a(a());
        this.d.execute(new b(jVar));
    }
}
