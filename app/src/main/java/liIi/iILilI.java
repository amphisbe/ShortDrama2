package liIi;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.stats.WakeLock;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.IiL;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: liIi.iI丨Li丨lI, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class iILilI {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static WakeLock f31256I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final long f31257IL1Iii = TimeUnit.MINUTES.toMillis(1);

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Object f31258ILil = new Object();

    public static void I1I(Intent intent) {
        synchronized (f31258ILil) {
            try {
                if (f31256I1I != null && m13133IL(intent)) {
                    m13135lLi1LL(intent, false);
                    f31256I1I.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void ILil(Context context) {
        if (f31256I1I == null) {
            WakeLock wakeLock = new WakeLock(context, 1, "wake:com.google.firebase.iid.WakeLockHolder");
            f31256I1I = wakeLock;
            wakeLock.setReferenceCounted(true);
        }
    }

    public static void Ilil(Context context, IiL iiL, final Intent intent) {
        synchronized (f31258ILil) {
            try {
                ILil(context);
                boolean zM13133IL = m13133IL(intent);
                m13135lLi1LL(intent, true);
                if (!zM13133IL) {
                    f31256I1I.acquire(f31257IL1Iii);
                }
                iiL.m6821IL(intent).addOnCompleteListener(new OnCompleteListener() { // from class: liIi.iiIIi丨11
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        iILilI.I1I(intent);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m13133IL(Intent intent) {
        return intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static ComponentName m13134iILLL1(Context context, Intent intent) {
        synchronized (f31258ILil) {
            try {
                ILil(context);
                boolean zM13133IL = m13133IL(intent);
                m13135lLi1LL(intent, true);
                ComponentName componentNameStartService = context.startService(intent);
                if (componentNameStartService == null) {
                    return null;
                }
                if (!zM13133IL) {
                    f31256I1I.acquire(f31257IL1Iii);
                }
                return componentNameStartService;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m13135lLi1LL(Intent intent, boolean z) {
        intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", z);
    }
}
