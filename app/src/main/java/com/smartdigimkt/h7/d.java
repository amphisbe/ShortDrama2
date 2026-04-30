package com.smartdigimkt.h7;

import android.os.Handler;
import android.os.Looper;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class d implements a {
    private static final String d = "TimeOutHandlerImpl";
    private final ScheduledExecutorService b = com.smartdigimkt.l7.b.a().e();
    private final Map<b, Future<?>> c = new ConcurrentHashMap();
    private final Handler a = new Handler(Looper.getMainLooper());

    @Override // com.smartdigimkt.h7.a
    public void a(b bVar, long j) {
        if (bVar == null) {
            return;
        }
        if (bVar.a()) {
            this.a.postDelayed(bVar, j);
            return;
        }
        try {
            this.c.put(bVar, this.b.schedule(bVar, j, TimeUnit.MILLISECONDS));
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.h7.a
    public void a(b bVar) {
        Future<?> futureRemove;
        try {
            if (this.a != null && bVar != null && bVar.a()) {
                this.a.removeCallbacks(bVar);
            }
            if (bVar == null || bVar.a() || (futureRemove = this.c.remove(bVar)) == null) {
                return;
            }
            futureRemove.cancel(true);
        } catch (Throwable unused) {
        }
    }
}
