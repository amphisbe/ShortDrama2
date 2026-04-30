package com.smartdigimkt.m3;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class b implements Application.ActivityLifecycleCallbacks {
    private static final int f = 1;
    private static final int g = 2;
    private static final int h = 3;
    private static final int i = 4;
    int a;
    private int d;
    boolean c = false;
    private AtomicBoolean e = new AtomicBoolean(false);
    ConcurrentHashMap<String, Boolean> b = new ConcurrentHashMap<>(3);

    private void a(int i2, Activity activity) {
        if (i2 == 2) {
            int i3 = this.d;
            this.d = activity != null ? activity.hashCode() : i3;
            if (i3 == 0) {
                com.smartdigimkt.k3.c.d().a(true);
                return;
            }
            return;
        }
        if (i2 == 3) {
            if (this.d != 0 || activity == null) {
                return;
            }
            this.d = activity.hashCode();
            return;
        }
        if (i2 == 4 && activity != null && activity.hashCode() == this.d) {
            this.d = 0;
            com.smartdigimkt.k3.c.d().a(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.a++;
        this.b.put(activity.toString(), Boolean.TRUE);
        if (this.a == 1) {
            a();
        }
        a(1, activity);
    }

    public b(boolean z) {
        if (z) {
            a();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        com.smartdigimkt.k3.c.d().m = true;
        a();
        a(3, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        com.smartdigimkt.k3.c.d().a();
        com.smartdigimkt.k3.c.d().a(activity);
        a(2, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        com.smartdigimkt.k3.c.d().l = true;
        this.a--;
        boolean zContainsKey = this.b.containsKey(activity.toString());
        if (!this.c && !zContainsKey) {
            this.c = true;
            this.a++;
        }
        if (zContainsKey) {
            try {
                this.b.remove(activity.toString());
            } catch (Throwable unused) {
            }
        }
        a(4, activity);
    }

    private void a() {
        if (this.e.compareAndSet(false, true)) {
            com.smartdigimkt.i7.c.a(com.smartdigimkt.m6.b.p().k()).a(21, new com.smartdigimkt.a7.a());
        }
    }
}
