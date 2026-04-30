package com.inmobi.media;

import com.inmobi.media.O4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class O4 extends Fa {
    public final Object g;
    public ScheduledExecutorService h;
    public ScheduledFuture i;
    public ExecutorService j;

    public static final void a(O4 this$0, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullExpressionValue("O4", "TAG");
        int high = this$0.f.getMaxBatchSize().getHigh();
        Pa pa = this$0.a;
        Integer numValueOf = Integer.valueOf(high);
        Intrinsics.checkNotNullParameter("high", "priority");
        List listFilterNotNull = CollectionsKt.filterNotNull(T1.a(pa, "priority = ? AND retry_count = 0 AND time_created < ?", new String[]{"high", String.valueOf(j)}, null, null, "time_created ASC", numValueOf, 12));
        while (!listFilterNotNull.isEmpty() && this$0.d != Ca.a) {
            Intrinsics.checkNotNullExpressionValue("O4", "TAG");
            listFilterNotNull.size();
            Iterator it = listFilterNotNull.iterator();
            while (it.hasNext()) {
                this$0.a((C2518za) it.next(), this$0.j, new N4(this$0));
            }
            Pa pa2 = this$0.a;
            Intrinsics.checkNotNullParameter("high", "priority");
            List listFilterNotNull2 = CollectionsKt.filterNotNull(T1.a(pa2, "priority = ? AND retry_count = 0 AND time_created < ?", new String[]{"high", String.valueOf(j)}, null, null, "time_created ASC", null, 12));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listFilterNotNull2) {
                if (!this$0.e.containsKey(((C2518za) obj).b)) {
                    arrayList.add(obj);
                }
            }
            listFilterNotNull = CollectionsKt.take(arrayList, high);
        }
    }

    public static final Thread b(Runnable runnable) {
        Thread thread = new Thread(runnable, "TIM-HighPriorityParallelPing");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O4(Pa dao, C2110a5 listener, Ka networkHandler) {
        super(dao, listener, networkHandler);
        Intrinsics.checkNotNullParameter(dao, "dao");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(networkHandler, "networkHandler");
        this.g = new Object();
    }

    public final void b() {
        Intrinsics.checkNotNullExpressionValue("O4", "TAG");
        Ca ca = Ca.b;
        if (a(ca)) {
            this.d = ca;
        }
        synchronized (this.g) {
            try {
                ScheduledFuture scheduledFuture = this.i;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.i = null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (this.g) {
            ScheduledFuture scheduledFuture = this.i;
            if (scheduledFuture != null) {
                Intrinsics.checkNotNull(scheduledFuture);
                if (!scheduledFuture.isDone()) {
                    return;
                }
            }
            long high = this.f.getInterval().getHigh();
            if (high <= 0) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue("O4", "TAG");
            ScheduledExecutorService scheduledExecutorService = this.h;
            this.i = scheduledExecutorService != null ? scheduledExecutorService.scheduleWithFixedDelay(new Runnable() { // from class: i丨l.丨丨I11
                @Override // java.lang.Runnable
                public final void run() {
                    O4.a(this.f16537ill);
                }
            }, 0L, high, TimeUnit.SECONDS) : null;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void e() {
        synchronized (this.g) {
            try {
                ScheduledFuture scheduledFuture = this.i;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                }
                this.i = null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        ExecutorService executorService = this.j;
        if (executorService != null) {
            executorService.shutdownNow();
        }
    }

    public final void c() {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ExecutorService executorService = this.j;
        if (executorService != null) {
            executorService.execute(new Runnable() { // from class: i丨l.丨丨1
                @Override // java.lang.Runnable
                public final void run() {
                    O4.a(this.f16534ill, jCurrentTimeMillis);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:4:0x0003, B:6:0x0007, B:12:0x001e, B:14:0x0022, B:17:0x0036, B:16:0x002b, B:11:0x0013), top: B:22:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            r2 = this;
            java.lang.Object r0 = r2.g
            monitor-enter(r0)
            java.util.concurrent.ScheduledExecutorService r1 = r2.h     // Catch: java.lang.Throwable -> L11
            if (r1 == 0) goto L13
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L11
            boolean r1 = r1.isShutdown()     // Catch: java.lang.Throwable -> L11
            if (r1 == 0) goto L1e
            goto L13
        L11:
            r1 = move-exception
            goto L3a
        L13:
            i丨l.丨L1l r1 = new i丨l.丨L1l     // Catch: java.lang.Throwable -> L11
            r1.<init>()     // Catch: java.lang.Throwable -> L11
            java.util.concurrent.ScheduledExecutorService r1 = java.util.concurrent.Executors.newSingleThreadScheduledExecutor(r1)     // Catch: java.lang.Throwable -> L11
            r2.h = r1     // Catch: java.lang.Throwable -> L11
        L1e:
            java.util.concurrent.ExecutorService r1 = r2.j     // Catch: java.lang.Throwable -> L11
            if (r1 == 0) goto L2b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L11
            boolean r1 = r1.isShutdown()     // Catch: java.lang.Throwable -> L11
            if (r1 == 0) goto L36
        L2b:
            i丨l.ii1 r1 = new i丨l.ii1     // Catch: java.lang.Throwable -> L11
            r1.<init>()     // Catch: java.lang.Throwable -> L11
            java.util.concurrent.ExecutorService r1 = java.util.concurrent.Executors.newCachedThreadPool(r1)     // Catch: java.lang.Throwable -> L11
            r2.j = r1     // Catch: java.lang.Throwable -> L11
        L36:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L11
            monitor-exit(r0)
            return
        L3a:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.O4.a():void");
    }

    public static final Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable, "TIM-HighPriorityPollingPing");
        thread.setDaemon(true);
        return thread;
    }

    public static final void a(O4 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getClass();
        try {
            Intrinsics.checkNotNullExpressionValue("O4", "TAG");
            if (this$0.d != Ca.a) {
                int high = this$0.f.getMaxBatchSize().getHigh();
                this$0.a.a("time_created < ?", new String[]{String.valueOf(System.currentTimeMillis() - (((long) this$0.f.getExpiry().getHigh()) * 1000))});
                List listFilterNotNull = CollectionsKt.filterNotNull(this$0.a.a(Integer.valueOf(high)));
                if (listFilterNotNull.isEmpty()) {
                    Pa pa = this$0.a;
                    Intrinsics.checkNotNullParameter("high", "priority");
                    if (T1.a(pa, "priority = ?", new String[]{"high"}, 12) == 0) {
                        this$0.b();
                        return;
                    }
                }
                Intrinsics.checkNotNullExpressionValue("O4", "TAG");
                listFilterNotNull.size();
                Iterator it = listFilterNotNull.iterator();
                while (it.hasNext()) {
                    this$0.a((C2518za) it.next(), this$0.j, new M4(this$0));
                }
            }
        } catch (Error unused) {
            Intrinsics.checkNotNullExpressionValue("O4", "TAG");
        } catch (Exception unused2) {
            Intrinsics.checkNotNullExpressionValue("O4", "TAG");
        }
    }
}
