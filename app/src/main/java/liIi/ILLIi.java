package liIi;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.util.Log;
import com.thinkup.core.common.n.mo;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: renamed from: liIi.ILL丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ILLIi {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static ILLIi f31208Ilil;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public String f31210IL1Iii = null;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Boolean f31211ILil = null;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Boolean f31209I1I = null;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Queue f17044IL = new ArrayDeque();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final synchronized String m13085lLi1LL(Context context, Intent intent) {
        ServiceInfo serviceInfo;
        String str;
        try {
            String str2 = this.f31210IL1Iii;
            if (str2 != null) {
                return str2;
            }
            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intent, 0);
            if (resolveInfoResolveService != null && (serviceInfo = resolveInfoResolveService.serviceInfo) != null) {
                if (context.getPackageName().equals(serviceInfo.packageName) && (str = serviceInfo.name) != null) {
                    if (str.startsWith(mo.ono)) {
                        this.f31210IL1Iii = context.getPackageName() + serviceInfo.name;
                    } else {
                        this.f31210IL1Iii = serviceInfo.name;
                    }
                    return this.f31210IL1Iii;
                }
                return null;
            }
            return null;
        } finally {
        }
    }

    public static synchronized ILLIi ILil() {
        try {
            if (f31208Ilil == null) {
                f31208Ilil = new ILLIi();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f31208Ilil;
    }

    public Intent I1I() {
        return (Intent) this.f17044IL.poll();
    }

    public boolean Ilil(Context context) {
        if (this.f31211ILil == null) {
            this.f31211ILil = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        if (!this.f31211ILil.booleanValue()) {
            Log.isLoggable("FirebaseMessaging", 3);
        }
        return this.f31211ILil.booleanValue();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m13083IL(Context context) {
        if (this.f31209I1I == null) {
            this.f31209I1I = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!this.f31211ILil.booleanValue()) {
            Log.isLoggable("FirebaseMessaging", 3);
        }
        return this.f31209I1I.booleanValue();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m13084iILLL1(Context context, Intent intent) {
        Log.isLoggable("FirebaseMessaging", 3);
        this.f17044IL.offer(intent);
        Intent intent2 = new Intent("com.google.firebase.MESSAGING_EVENT");
        intent2.setPackage(context.getPackageName());
        return IL1Iii(context, intent2);
    }

    public final int IL1Iii(Context context, Intent intent) {
        ComponentName componentNameStartService;
        String strM13085lLi1LL = m13085lLi1LL(context, intent);
        if (strM13085lLi1LL != null) {
            Log.isLoggable("FirebaseMessaging", 3);
            intent.setClassName(context.getPackageName(), strM13085lLi1LL);
        }
        try {
            if (Ilil(context)) {
                componentNameStartService = iILilI.m13134iILLL1(context, intent);
            } else {
                componentNameStartService = context.startService(intent);
            }
            if (componentNameStartService == null) {
                return 404;
            }
            return -1;
        } catch (IllegalStateException e) {
            e.toString();
            return 402;
        } catch (SecurityException unused) {
            return 401;
        }
    }
}
