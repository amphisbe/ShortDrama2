package liIi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: renamed from: liIi.I丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class I implements Runnable {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static Boolean f31212LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static Boolean f17045iI1iI;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final Object f17046lliiI1 = new Object();

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final long f17047IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final PowerManager.WakeLock f17048L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LlLiLL f17049LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Context f17050ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LIll f17051;

    /* JADX INFO: renamed from: liIi.I丨$IL1Iii */
    public class IL1Iii extends BroadcastReceiver {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public I f31213IL1Iii;

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context context, Intent intent) {
            I i = this.f31213IL1Iii;
            if (i == null) {
                return;
            }
            if (i.m13091L11I()) {
                I.m13090il();
                this.f31213IL1Iii.f17049LlIl.m13118Ll1(this.f31213IL1Iii, 0L);
                context.unregisterReceiver(this);
                this.f31213IL1Iii = null;
            }
        }

        public IL1Iii(I i) {
            this.f31213IL1Iii = i;
        }

        public void IL1Iii() {
            I.m13090il();
            I.this.f17050ill.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f  */
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean m13091L11I() {
        /*
            r2 = this;
            monitor-enter(r2)
            android.content.Context r0 = r2.f17050ill     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = "connectivity"
            java.lang.Object r0 = r0.getSystemService(r1)     // Catch: java.lang.Throwable -> L12
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            android.net.NetworkInfo r0 = r0.getActiveNetworkInfo()     // Catch: java.lang.Throwable -> L12
            goto L15
        L12:
            r0 = move-exception
            goto L22
        L14:
            r0 = 0
        L15:
            if (r0 == 0) goto L1f
            boolean r0 = r0.isConnected()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L1f
            r0 = 1
            goto L20
        L1f:
            r0 = 0
        L20:
            monitor-exit(r2)
            return r0
        L22:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: liIi.I.m13091L11I():boolean");
    }

    public static String Ilil(String str) {
        return "Missing Permission: " + str + ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest";
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m13087IiL(Context context) {
        boolean zBooleanValue;
        synchronized (f17046lliiI1) {
            try {
                Boolean bool = f31212LLL;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? m13088iILLL1(context, "android.permission.WAKE_LOCK", bool) : bool.booleanValue());
                f31212LLL = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m13088iILLL1(Context context, String str, Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = context.checkCallingOrSelfPermission(str) == 0;
        if (!z && Log.isLoggable("FirebaseMessaging", 3)) {
            Ilil(str);
        }
        return z;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m13089lLi1LL(Context context) {
        boolean zBooleanValue;
        synchronized (f17046lliiI1) {
            try {
                Boolean bool = f17045iI1iI;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? m13088iILLL1(context, "android.permission.ACCESS_NETWORK_STATE", bool) : bool.booleanValue());
                f17045iI1iI = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static boolean m13090il() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            return true;
        }
        return Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (m13087IiL(this.f17050ill)) {
            this.f17048L11.acquire(com.google.firebase.messaging.IL1Iii.f27199IL1Iii);
        }
        try {
            try {
                try {
                    this.f17049LlIl.m13116ILl(true);
                    if (!this.f17051.m13105iILLL1()) {
                        this.f17049LlIl.m13116ILl(false);
                        if (!m13087IiL(this.f17050ill)) {
                            return;
                        }
                    } else if (!m13089lLi1LL(this.f17050ill) || m13091L11I()) {
                        if (this.f17049LlIl.m13122lIlii()) {
                            this.f17049LlIl.m13116ILl(false);
                        } else {
                            this.f17049LlIl.iIi1(this.f17047IIiI);
                        }
                        if (!m13087IiL(this.f17050ill)) {
                            return;
                        }
                    } else {
                        new IL1Iii(this).IL1Iii();
                        if (!m13087IiL(this.f17050ill)) {
                            return;
                        }
                    }
                    this.f17048L11.release();
                } catch (IOException e) {
                    e.getMessage();
                    this.f17049LlIl.m13116ILl(false);
                    if (m13087IiL(this.f17050ill)) {
                        this.f17048L11.release();
                    }
                }
            } catch (Throwable th) {
                if (m13087IiL(this.f17050ill)) {
                    try {
                        this.f17048L11.release();
                    } catch (RuntimeException unused) {
                    }
                }
                throw th;
            }
        } catch (RuntimeException unused2) {
        }
    }

    public I(LlLiLL llLiLL, Context context, LIll lIll, long j) {
        this.f17049LlIl = llLiLL;
        this.f17050ill = context;
        this.f17047IIiI = j;
        this.f17051 = lIll;
        this.f17048L11 = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }
}
