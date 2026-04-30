package com.smartdigimkt.i4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RequiresApi;
import com.smartdigimkt.p4.f0;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class b {
    private static final String g = "RequirementsWatcher";
    private final Context a;
    private final d b;
    private final com.smartdigimkt.i4.a c;
    private c d;
    private boolean e;
    private C0774b f;

    public interface d {
        void a(b bVar);

        void b(b bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str) {
    }

    /* JADX INFO: renamed from: com.smartdigimkt.i4.b$b, reason: collision with other inner class name */
    @RequiresApi(api = 21)
    public final class C0774b extends ConnectivityManager.NetworkCallback {
        private C0774b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            super.onAvailable(network);
            b.b(b.this + " NetworkCallback.onAvailable");
            b.this.a(false);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
            b.b(b.this + " NetworkCallback.onLost");
            b.this.a(false);
        }
    }

    public class c extends BroadcastReceiver {
        private c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!isInitialStickyBroadcast()) {
                b.b(b.this + " received " + intent.getAction());
                b.this.a(false);
            }
        }
    }

    private void b() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.a.getSystemService("connectivity");
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(16).build();
        C0774b c0774b = new C0774b();
        this.f = c0774b;
        connectivityManager.registerNetworkCallback(networkRequestBuild, c0774b);
    }

    private void e() {
        if (f0.a >= 21) {
            ((ConnectivityManager) this.a.getSystemService("connectivity")).unregisterNetworkCallback(this.f);
            this.f = null;
        }
    }

    public void d() {
        this.a.unregisterReceiver(this.d);
        this.d = null;
        if (this.f != null) {
            e();
        }
        b(this + " stopped");
    }

    public b(Context context, d dVar, com.smartdigimkt.i4.a aVar) {
        this.c = aVar;
        this.b = dVar;
        this.a = context.getApplicationContext();
        b(this + " created");
    }

    public com.smartdigimkt.i4.a a() {
        return this.c;
    }

    public void c() {
        com.smartdigimkt.p4.a.a(Looper.myLooper());
        a(true);
        IntentFilter intentFilter = new IntentFilter();
        if (this.c.a() != 0) {
            if (f0.a >= 23) {
                b();
            } else {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
        }
        if (this.c.c()) {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        }
        if (this.c.d()) {
            if (f0.a >= 23) {
                intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
            } else {
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
            }
        }
        c cVar = new c();
        this.d = cVar;
        this.a.registerReceiver(cVar, intentFilter, null, new Handler());
        b(this + " started");
    }

    public String toString() {
        return super.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        boolean zD = this.c.d(this.a);
        if (!z && zD == this.e) {
            b("requirementsAreMet is still " + zD);
            return;
        }
        this.e = zD;
        if (zD) {
            b("start job");
            this.b.b(this);
        } else {
            b("stop job");
            this.b.a(this);
        }
    }
}
