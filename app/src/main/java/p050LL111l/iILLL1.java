package p050LL111l;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: renamed from: LL11丨1l.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class iILLL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public I1I f22654I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ConnectivityManager f22655IL1Iii;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public Context f22657Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String f1481IL = "";

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f1482lLi1LL = false;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ILil f22656ILil = new ILil();

    /* JADX INFO: renamed from: LL11丨1l.iI丨LLL1$I1I */
    public interface I1I {
        void IL1Iii(String str);
    }

    /* JADX INFO: renamed from: LL11丨1l.iI丨LLL1$ILil */
    public class ILil extends BroadcastReceiver {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public boolean f22658IL1Iii;

        public ILil() {
            this.f22658IL1Iii = false;
        }

        public boolean IL1Iii() {
            return this.f22658IL1Iii;
        }

        public void ILil(boolean z) {
            this.f22658IL1Iii = z;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                iILLL1.this.m2127IiL();
            }
        }
    }

    public String ILil() {
        String upperCase = "UNKNOWN";
        try {
            NetworkInfo activeNetworkInfo = this.f22655IL1Iii.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                if (!ConnectivityManager.isNetworkTypeValid(activeNetworkInfo.getType())) {
                    return "UNKNOWN";
                }
                upperCase = activeNetworkInfo.getTypeName().toUpperCase();
                return upperCase;
            }
            return "NONE";
        } catch (SecurityException unused) {
            this.f1482lLi1LL = true;
            return upperCase;
        }
    }

    public final void Ilil() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        this.f22657Ilil.registerReceiver(this.f22656ILil, intentFilter);
        this.f22656ILil.ILil(true);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m2128iILLL1() {
        if (this.f22656ILil.IL1Iii()) {
            this.f22657Ilil.unregisterReceiver(this.f22656ILil);
            this.f22656ILil.ILil(false);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m2129lLi1LL() {
        I1I i1i = this.f22654I1I;
        if (i1i != null) {
            i1i.IL1Iii(this.f1481IL);
        }
    }

    public iILLL1(Context context, I1I i1i) {
        this.f22657Ilil = context;
        this.f22655IL1Iii = (ConnectivityManager) context.getSystemService("connectivity");
        this.f22654I1I = i1i;
    }

    public void I1I() {
        m2128iILLL1();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m2126IL() {
        Ilil();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m2127IiL() {
        String strILil = ILil();
        if (!strILil.equalsIgnoreCase(this.f1481IL)) {
            this.f1481IL = strILil;
            m2129lLi1LL();
        }
    }
}
