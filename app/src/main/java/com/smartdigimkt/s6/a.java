package com.smartdigimkt.s6;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import com.smartdigimkt.n8.p;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class a implements Application.ActivityLifecycleCallbacks {
    public static final String g = "start_time";
    public static final String h = "end_time";
    public static final String i = "psid";
    public static final String j = "launch_mode";
    public static final int k = 0;
    public static final int l = 1;
    long b;
    int c;
    JSONObject d;
    private final String a = a.class.getSimpleName();
    Runnable f = new RunnableC0851a();
    private final Handler e = com.smartdigimkt.l7.b.a().a(14);

    /* JADX INFO: renamed from: com.smartdigimkt.s6.a$a, reason: collision with other inner class name */
    public class RunnableC0851a implements Runnable {
        public RunnableC0851a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.a();
        }
    }

    public class b implements Runnable {
        final /* synthetic */ long X;

        public b(long j) {
            this.X = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.a(this.X);
        }
    }

    public class c implements Runnable {
        final /* synthetic */ long X;

        public c(long j) {
            this.X = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b(this.X);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(long j2) {
        String strF = com.smartdigimkt.m6.b.p().f();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("psid", com.smartdigimkt.m6.b.p().q());
            jSONObject.put("start_time", this.b);
            jSONObject.put("end_time", System.currentTimeMillis());
            jSONObject.put("launch_mode", this.c);
            this.d = jSONObject;
            p.b(com.smartdigimkt.m6.b.p().k(), "sdm_sdk", strF + "playRecord", jSONObject.toString());
            jSONObject.toString();
        } catch (Exception unused) {
        }
        if (com.smartdigimkt.k8.a.e().b().I0() == 1) {
            this.e.postDelayed(this.f, r4.l0());
        }
        System.currentTimeMillis();
    }

    public a(int i2, long j2) {
        this.c = i2;
        this.b = j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (this.d != null) {
            p.b(com.smartdigimkt.m6.b.p().k(), "sdm_sdk", com.smartdigimkt.m6.b.p().f() + "playRecord", "");
            this.b = 0L;
            JSONObject jSONObject = this.d;
            long jOptLong = jSONObject.optLong("start_time");
            long jOptLong2 = jSONObject.optLong("end_time");
            String strOptString = jSONObject.optString("psid");
            int iOptInt = jSONObject.optInt("launch_mode");
            this.d = null;
            com.smartdigimkt.i7.d.a(iOptInt == 1 ? 3 : 1, jOptLong, jOptLong2, strOptString);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Handler handler = this.e;
        if (handler != null) {
            handler.post(new c(jCurrentTimeMillis));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        activity.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Handler handler = this.e;
        if (handler != null) {
            handler.post(new b(jCurrentTimeMillis));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(long r17) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.s6.a.a(long):void");
    }
}
