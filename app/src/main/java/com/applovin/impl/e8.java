package com.applovin.impl;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.SessionTracker;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class e8 {
    private static final Set f = new HashSet();
    private final boolean a;
    private final com.applovin.impl.sdk.k b;
    private Runnable c;
    private final Object d = new Object();
    private final Timer e;

    public class a extends TimerTask {

        /* JADX INFO: renamed from: com.applovin.impl.e8$a$a, reason: collision with other inner class name */
        public class C0148a implements AppLovinBroadcastManager.Receiver {
            public C0148a() {
            }

            @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
            public void onReceive(Intent intent, Map map) {
                AppLovinBroadcastManager.unregisterReceiver(this);
                e8.this.c();
            }
        }

        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (!e8.this.b.n0().isApplicationPaused() || e8.this.a) {
                e8.this.c();
            } else {
                AppLovinBroadcastManager.registerReceiver(new C0148a(), new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
            }
        }
    }

    public static e8 a(long j, boolean z, com.applovin.impl.sdk.k kVar, Runnable runnable) {
        return new e8(j, z, kVar, runnable);
    }

    private TimerTask b() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        Runnable runnable = this.c;
        if (runnable != null) {
            runnable.run();
            a();
        }
    }

    private e8(long j, boolean z, com.applovin.impl.sdk.k kVar, Runnable runnable) {
        Timer timer = new Timer();
        this.e = timer;
        if (j >= 0) {
            if (kVar != null) {
                if (runnable != null) {
                    this.a = z;
                    this.b = kVar;
                    this.c = runnable;
                    f.add(this);
                    timer.schedule(b(), j);
                    return;
                }
                throw new IllegalArgumentException("Cannot create wall clock timer. Runnable is null.");
            }
            throw new IllegalArgumentException("Cannot create wall clock timer. Sdk is null");
        }
        throw new IllegalArgumentException("Cannot create wall clock timer. Invalid timer length: " + j);
    }

    public void a() {
        synchronized (this.d) {
            this.e.cancel();
            this.c = null;
            f.remove(this);
        }
    }
}
