package com.inmobi.media;

import com.inmobi.media.Oe;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class Oe {
    public static final int d;
    public static final int e;
    public static final Ne f;
    public static final LinkedBlockingQueue g;
    public static ThreadPoolExecutor h;
    public final CountDownLatch a;
    public final N9 b;
    public final WeakReference c;

    public final void a() {
        ThreadPoolExecutor threadPoolExecutor = h;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.execute(new Runnable() { // from class: i丨l.LI丨I1
                @Override // java.lang.Runnable
                public final void run() {
                    Oe.a(this.f16219ill);
                }
            });
        }
    }

    public Oe(Me vastMediaFile, int i, CountDownLatch countDownLatch) {
        Intrinsics.checkNotNullParameter(vastMediaFile, "vastMediaFile");
        N9 n9 = new N9(vastMediaFile.a, null);
        this.b = n9;
        n9.t = false;
        n9.u = false;
        n9.x = false;
        n9.p = i;
        n9.s = true;
        this.c = new WeakReference(vastMediaFile);
        this.a = countDownLatch;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(d, e, 30L, TimeUnit.SECONDS, g, f);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        h = threadPoolExecutor;
    }

    public static final void a(Oe this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            P9 p9B = this$0.b.b();
            if (!p9B.b()) {
                this$0.a(p9B);
                return;
            }
            CountDownLatch countDownLatch = this$0.a;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        } catch (Exception unused) {
            Intrinsics.checkNotNullExpressionValue("Oe", "TAG");
            EnumC2337o4 errorCode = EnumC2337o4.e;
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            this$0.getClass();
            CountDownLatch countDownLatch2 = this$0.a;
            if (countDownLatch2 != null) {
                countDownLatch2.countDown();
            }
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        d = Math.max(2, Math.min(iAvailableProcessors - 1, 4));
        e = (iAvailableProcessors * 2) + 1;
        f = new Ne();
        g = new LinkedBlockingQueue(128);
    }

    public final void a(P9 p9) {
        CountDownLatch countDownLatch;
        try {
            try {
                Me me = (Me) this.c.get();
                if (me != null) {
                    me.c = (((double) p9.e) * 1.0d) / ((double) 1048576);
                }
                countDownLatch = this.a;
                if (countDownLatch == null) {
                    return;
                }
            } catch (Exception e2) {
                S5 s5 = S5.a;
                C2191f2 event = new C2191f2(e2);
                Intrinsics.checkNotNullParameter(event, "event");
                S5.d.a(event);
                countDownLatch = this.a;
                if (countDownLatch == null) {
                    return;
                }
            }
            countDownLatch.countDown();
        } catch (Throwable th) {
            CountDownLatch countDownLatch2 = this.a;
            if (countDownLatch2 != null) {
                countDownLatch2.countDown();
            }
            throw th;
        }
    }
}
