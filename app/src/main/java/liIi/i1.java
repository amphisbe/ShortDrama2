package liIi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.PowerManager;
import android.util.Log;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class i1 implements Runnable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final FirebaseMessaging f17077L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public ExecutorService f17078LlIl = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("firebase-iid-executor"));

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final long f17079ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final PowerManager.WakeLock f17080;

    public static class IL1Iii extends BroadcastReceiver {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public i1 f31251IL1Iii;

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            i1 i1Var = this.f31251IL1Iii;
            if (i1Var != null && i1Var.m13126IL()) {
                i1.I1I();
                this.f31251IL1Iii.f17077L11.m6770ILl(this.f31251IL1Iii, 0L);
                this.f31251IL1Iii.ILil().unregisterReceiver(this);
                this.f31251IL1Iii = null;
            }
        }

        public IL1Iii(i1 i1Var) {
            this.f31251IL1Iii = i1Var;
        }

        public void IL1Iii() {
            i1.I1I();
            this.f31251IL1Iii.ILil().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
    }

    public boolean Ilil() throws IOException {
        try {
            if (this.f17077L11.m6775lIiI() == null) {
                return false;
            }
            Log.isLoggable("FirebaseMessaging", 3);
            return true;
        } catch (IOException e) {
            if (l1IIi1.m13139IiL(e.getMessage())) {
                e.getMessage();
                return false;
            }
            if (e.getMessage() == null) {
                return false;
            }
            throw e;
        } catch (SecurityException unused) {
            return false;
        }
    }

    public static boolean I1I() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            return true;
        }
        return Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3);
    }

    public Context ILil() {
        return this.f17077L11.Lil();
    }

    public i1(FirebaseMessaging firebaseMessaging, long j) {
        this.f17077L11 = firebaseMessaging;
        this.f17079ill = j;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) ILil().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f17080 = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m13126IL() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) ILil().getSystemService("connectivity");
        if (connectivityManager != null) {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } else {
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (ILLIi.ILil().Ilil(ILil())) {
            this.f17080.acquire();
        }
        try {
            try {
                this.f17077L11.m6776lIII(true);
                if (!this.f17077L11.m67821()) {
                    this.f17077L11.m6776lIII(false);
                    if (!ILLIi.ILil().Ilil(ILil())) {
                        return;
                    }
                } else if (ILLIi.ILil().m13083IL(ILil()) && !m13126IL()) {
                    new IL1Iii(this).IL1Iii();
                    if (!ILLIi.ILil().Ilil(ILil())) {
                        return;
                    }
                } else {
                    if (Ilil()) {
                        this.f17077L11.m6776lIII(false);
                    } else {
                        this.f17077L11.llI(this.f17079ill);
                    }
                    if (!ILLIi.ILil().Ilil(ILil())) {
                        return;
                    }
                }
                this.f17080.release();
            } catch (IOException e) {
                e.getMessage();
                this.f17077L11.m6776lIII(false);
                if (ILLIi.ILil().Ilil(ILil())) {
                    this.f17080.release();
                }
            }
        } catch (Throwable th) {
            if (ILLIi.ILil().Ilil(ILil())) {
                this.f17080.release();
            }
            throw th;
        }
    }
}
