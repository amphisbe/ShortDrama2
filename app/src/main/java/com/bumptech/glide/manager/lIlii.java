package com.bumptech.glide.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.os.Build;
import android.util.Log;
import com.bumptech.glide.manager.ILil;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import p048LIl.Ll1;
import p048LIl.lLi1LL;

/* JADX INFO: renamed from: com.bumptech.glide.manager.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class lIlii {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static volatile lIlii f4600IL;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f24943I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final I1I f24944IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Set f24945ILil = new HashSet();

    /* JADX INFO: renamed from: com.bumptech.glide.manager.lI丨lii$I1I */
    public interface I1I {
        void IL1Iii();

        boolean ILil();
    }

    /* JADX INFO: renamed from: com.bumptech.glide.manager.lI丨lii$IL1Iii */
    public class IL1Iii implements lLi1LL.ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Context f24946IL1Iii;

        public IL1Iii(Context context) {
            this.f24946IL1Iii = context;
        }

        @Override // p048LIl.lLi1LL.ILil
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.f24946IL1Iii.getSystemService("connectivity");
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.manager.lI丨lii$ILil */
    public class ILil implements ILil.IL1Iii {
        public ILil() {
        }

        @Override // com.bumptech.glide.manager.ILil.IL1Iii
        public void IL1Iii(boolean z) {
            ArrayList arrayList;
            Ll1.IL1Iii();
            synchronized (lIlii.this) {
                arrayList = new ArrayList(lIlii.this.f24945ILil);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((ILil.IL1Iii) it.next()).IL1Iii(z);
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.manager.lI丨lii$I丨L, reason: invalid class name */
    public static final class IL implements I1I {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final lLi1LL.ILil f24949I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public boolean f24950IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final ILil.IL1Iii f24951ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final ConnectivityManager.NetworkCallback f4601IL = new IL1Iii();

        /* JADX INFO: renamed from: com.bumptech.glide.manager.lI丨lii$I丨L$IL1Iii */
        public class IL1Iii extends ConnectivityManager.NetworkCallback {

            /* JADX INFO: renamed from: com.bumptech.glide.manager.lI丨lii$I丨L$IL1Iii$IL1Iii, reason: collision with other inner class name */
            public class RunnableC0182IL1Iii implements Runnable {

                /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
                public final /* synthetic */ boolean f4602ill;

                public RunnableC0182IL1Iii(boolean z) {
                    this.f4602ill = z;
                }

                @Override // java.lang.Runnable
                public void run() {
                    IL1Iii.this.IL1Iii(this.f4602ill);
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                ILil(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                ILil(false);
            }

            public IL1Iii() {
            }

            public final void ILil(boolean z) {
                Ll1.m2073lL(new RunnableC0182IL1Iii(z));
            }

            public void IL1Iii(boolean z) {
                Ll1.IL1Iii();
                IL il2 = IL.this;
                boolean z2 = il2.f24950IL1Iii;
                il2.f24950IL1Iii = z;
                if (z2 != z) {
                    il2.f24951ILil.IL1Iii(z);
                }
            }
        }

        @Override // com.bumptech.glide.manager.lIlii.I1I
        public void IL1Iii() {
            ((ConnectivityManager) this.f24949I1I.get()).unregisterNetworkCallback(this.f4601IL);
        }

        @Override // com.bumptech.glide.manager.lIlii.I1I
        public boolean ILil() {
            this.f24950IL1Iii = ((ConnectivityManager) this.f24949I1I.get()).getActiveNetwork() != null;
            try {
                ((ConnectivityManager) this.f24949I1I.get()).registerDefaultNetworkCallback(this.f4601IL);
                return true;
            } catch (RuntimeException unused) {
                Log.isLoggable("ConnectivityMonitor", 5);
                return false;
            }
        }

        public IL(lLi1LL.ILil iLil, ILil.IL1Iii iL1Iii) {
            this.f24949I1I = iLil;
            this.f24951ILil = iL1Iii;
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.manager.lI丨lii$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL implements I1I {

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public static final Executor f4604iILLL1 = AsyncTask.SERIAL_EXECUTOR;

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final lLi1LL.ILil f24953I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Context f24954IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final ILil.IL1Iii f24955ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public volatile boolean f24956Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public volatile boolean f4605IL;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final BroadcastReceiver f4606lLi1LL = new IL1Iii();

        /* JADX INFO: renamed from: com.bumptech.glide.manager.lI丨lii$l丨Li1LL$I1I */
        public class I1I implements Runnable {
            public I1I() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (lLi1LL.this.f24956Ilil) {
                    lLi1LL.this.f24956Ilil = false;
                    lLi1LL lli1ll = lLi1LL.this;
                    lli1ll.f24954IL1Iii.unregisterReceiver(lli1ll.f4606lLi1LL);
                }
            }
        }

        /* JADX INFO: renamed from: com.bumptech.glide.manager.lI丨lii$l丨Li1LL$IL1Iii */
        public class IL1Iii extends BroadcastReceiver {
            public IL1Iii() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                lLi1LL.this.Ilil();
            }
        }

        /* JADX INFO: renamed from: com.bumptech.glide.manager.lI丨lii$l丨Li1LL$ILil */
        public class ILil implements Runnable {
            public ILil() {
            }

            @Override // java.lang.Runnable
            public void run() {
                lLi1LL lli1ll = lLi1LL.this;
                lli1ll.f4605IL = lli1ll.I1I();
                try {
                    lLi1LL lli1ll2 = lLi1LL.this;
                    lli1ll2.f24954IL1Iii.registerReceiver(lli1ll2.f4606lLi1LL, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    lLi1LL.this.f24956Ilil = true;
                } catch (SecurityException unused) {
                    Log.isLoggable("ConnectivityMonitor", 5);
                    lLi1LL.this.f24956Ilil = false;
                }
            }
        }

        /* JADX INFO: renamed from: com.bumptech.glide.manager.lI丨lii$l丨Li1LL$I丨L, reason: invalid class name */
        public class IL implements Runnable {
            public IL() {
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z = lLi1LL.this.f4605IL;
                lLi1LL lli1ll = lLi1LL.this;
                lli1ll.f4605IL = lli1ll.I1I();
                if (z != lLi1LL.this.f4605IL) {
                    if (Log.isLoggable("ConnectivityMonitor", 3)) {
                        boolean z2 = lLi1LL.this.f4605IL;
                    }
                    lLi1LL lli1ll2 = lLi1LL.this;
                    lli1ll2.m4304IL(lli1ll2.f4605IL);
                }
            }
        }

        /* JADX INFO: renamed from: com.bumptech.glide.manager.lI丨lii$l丨Li1LL$l丨Li1LL, reason: invalid class name and collision with other inner class name */
        public class RunnableC0183lLi1LL implements Runnable {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ boolean f4610ill;

            public RunnableC0183lLi1LL(boolean z) {
                this.f4610ill = z;
            }

            @Override // java.lang.Runnable
            public void run() {
                lLi1LL.this.f24955ILil.IL1Iii(this.f4610ill);
            }
        }

        public boolean I1I() {
            try {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f24953I1I.get()).getActiveNetworkInfo();
                return activeNetworkInfo != null && activeNetworkInfo.isConnected();
            } catch (RuntimeException unused) {
                Log.isLoggable("ConnectivityMonitor", 5);
                return true;
            }
        }

        @Override // com.bumptech.glide.manager.lIlii.I1I
        public void IL1Iii() {
            f4604iILLL1.execute(new I1I());
        }

        @Override // com.bumptech.glide.manager.lIlii.I1I
        public boolean ILil() {
            f4604iILLL1.execute(new ILil());
            return true;
        }

        public void Ilil() {
            f4604iILLL1.execute(new IL());
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public void m4304IL(boolean z) {
            Ll1.m2073lL(new RunnableC0183lLi1LL(z));
        }

        public lLi1LL(Context context, lLi1LL.ILil iLil, ILil.IL1Iii iL1Iii) {
            this.f24954IL1Iii = context.getApplicationContext();
            this.f24953I1I = iLil;
            this.f24955ILil = iL1Iii;
        }
    }

    public synchronized void Ilil(ILil.IL1Iii iL1Iii) {
        this.f24945ILil.remove(iL1Iii);
        I1I();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public synchronized void m4303IL(ILil.IL1Iii iL1Iii) {
        this.f24945ILil.add(iL1Iii);
        ILil();
    }

    public static lIlii IL1Iii(Context context) {
        if (f4600IL == null) {
            synchronized (lIlii.class) {
                try {
                    if (f4600IL == null) {
                        f4600IL = new lIlii(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f4600IL;
    }

    public final void I1I() {
        if (this.f24943I1I && this.f24945ILil.isEmpty()) {
            this.f24944IL1Iii.IL1Iii();
            this.f24943I1I = false;
        }
    }

    public final void ILil() {
        if (this.f24943I1I || this.f24945ILil.isEmpty()) {
            return;
        }
        this.f24943I1I = this.f24944IL1Iii.ILil();
    }

    public lIlii(Context context) {
        I1I lli1ll;
        lLi1LL.ILil iLilIL1Iii = p048LIl.lLi1LL.IL1Iii(new IL1Iii(context));
        ILil iLil = new ILil();
        if (Build.VERSION.SDK_INT >= 24) {
            lli1ll = new IL(iLilIL1Iii, iLil);
        } else {
            lli1ll = new lLi1LL(context, iLilIL1Iii, iLil);
        }
        this.f24944IL1Iii = lli1ll;
    }
}
