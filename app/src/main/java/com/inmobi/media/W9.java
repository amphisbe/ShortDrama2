package com.inmobi.media;

import com.inmobi.media.W9;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class W9 extends Fa {
    public final Object g;
    public ScheduledFuture h;

    public final void a() {
        synchronized (this.g) {
            ScheduledFuture scheduledFuture = this.h;
            if (scheduledFuture != null) {
                Intrinsics.checkNotNull(scheduledFuture);
                if (!scheduledFuture.isDone()) {
                    return;
                }
            }
            long normal = this.f.getInterval().getNormal();
            if (normal <= 0) {
                return;
            }
            this.h = ((ScheduledThreadPoolExecutor) AbstractC2512z4.b.getValue()).scheduleWithFixedDelay(new Runnable() { // from class: i丨l.IIllLll1
                @Override // java.lang.Runnable
                public final void run() {
                    W9.a(this.f16143ill);
                }
            }, 0L, normal, TimeUnit.SECONDS);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W9(Pa dao, E3 listener, Ka networkHandler) {
        super(dao, listener, networkHandler);
        Intrinsics.checkNotNullParameter(dao, "dao");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(networkHandler, "networkHandler");
        this.g = new Object();
    }

    public final void b() {
        synchronized (this.g) {
            try {
                ScheduledFuture scheduledFuture = this.h;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                }
                this.h = null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void a(W9 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.d != Ca.a) {
            int normal = this$0.f.getMaxBatchSize().getNormal();
            this$0.a.a("time_created < ?", new String[]{String.valueOf(System.currentTimeMillis() - (((long) this$0.f.getExpiry().getNormal()) * 1000))});
            Pa pa = this$0.a;
            Integer numValueOf = Integer.valueOf(normal);
            Intrinsics.checkNotNullParameter("normal", "priority");
            List listFilterNotNull = CollectionsKt.filterNotNull(T1.a(pa, "priority = ? AND retryAfter <= ?", new String[]{"normal", String.valueOf(System.currentTimeMillis())}, null, null, "time_created ASC", numValueOf, 12));
            if (listFilterNotNull.isEmpty()) {
                Pa pa2 = this$0.a;
                Intrinsics.checkNotNullParameter("normal", "priority");
                if (T1.a(pa2, "priority = ?", new String[]{"normal"}, 12) == 0) {
                    Ca ca = Ca.b;
                    if (this$0.a(ca)) {
                        this$0.d = ca;
                    }
                    synchronized (this$0.g) {
                        try {
                            ScheduledFuture scheduledFuture = this$0.h;
                            if (scheduledFuture != null) {
                                scheduledFuture.cancel(false);
                            }
                            this$0.h = null;
                            Unit unit = Unit.INSTANCE;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                }
            }
            Iterator it = listFilterNotNull.iterator();
            while (it.hasNext()) {
                this$0.a((C2518za) it.next(), (ScheduledThreadPoolExecutor) AbstractC2512z4.b.getValue(), new V9(this$0));
            }
        }
    }
}
