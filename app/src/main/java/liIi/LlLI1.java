package liIi;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import androidx.credentials.IL1Iii;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.IiL;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LlLI1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final Object f31240I1I = new Object();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static IiL f17067IL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f31241IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Executor f31242ILil = new IL1Iii();

    public static /* synthetic */ Integer I1I(Task task) {
        return -1;
    }

    public static Task Ilil(Context context, Intent intent, boolean z) {
        Log.isLoggable("FirebaseMessaging", 3);
        IiL iiLM13111lLi1LL = m13111lLi1LL(context, "com.google.firebase.MESSAGING_EVENT");
        if (!z) {
            return iiLM13111lLi1LL.m6821IL(intent).continueWith(new IL1Iii(), new Continuation() { // from class: liIi.Lil
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return LlLI1.I1I(task);
                }
            });
        }
        if (ILLIi.ILil().Ilil(context)) {
            iILilI.Ilil(context, iiLM13111lLi1LL, intent);
        } else {
            iiLM13111lLi1LL.m6821IL(intent);
        }
        return Tasks.forResult(-1);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static /* synthetic */ Integer m13110IL(Task task) {
        return 403;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static IiL m13111lLi1LL(Context context, String str) {
        IiL iiL;
        synchronized (f31240I1I) {
            try {
                if (f17067IL == null) {
                    f17067IL = new IiL(context, str);
                }
                iiL = f17067IL;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iiL;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Task m13113iILLL1(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return m13112IiL(this.f31241IL1Iii, intent);
    }

    public LlLI1(Context context) {
        this.f31241IL1Iii = context;
    }

    public static /* synthetic */ Task IL1Iii(Context context, Intent intent, boolean z, Task task) {
        if (PlatformVersion.isAtLeastO() && ((Integer) task.getResult()).intValue() == 402) {
            return Ilil(context, intent, z).continueWith(new IL1Iii(), new Continuation() { // from class: liIi.IL丨丨l
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task2) {
                    return LlLI1.m13110IL(task2);
                }
            });
        }
        return task;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Task m13112IiL(final Context context, final Intent intent) {
        boolean z;
        final boolean z2 = false;
        if (PlatformVersion.isAtLeastO() && context.getApplicationInfo().targetSdkVersion >= 26) {
            z = true;
        } else {
            z = false;
        }
        if ((intent.getFlags() & 268435456) != 0) {
            z2 = true;
        }
        if (z && !z2) {
            return Ilil(context, intent, z2);
        }
        return Tasks.call(this.f31242ILil, new Callable() { // from class: liIi.Ll丨1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Integer.valueOf(ILLIi.ILil().m13084iILLL1(context, intent));
            }
        }).continueWithTask(this.f31242ILil, new Continuation() { // from class: liIi.lIi丨I
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return LlLI1.IL1Iii(context, intent, z2, task);
            }
        });
    }
}
