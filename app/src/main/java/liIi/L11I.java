package liIi;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.I1I;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import liIi.IiL;

/* JADX INFO: renamed from: liIi.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class L11I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final I1I f31247I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ExecutorService f31248IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Context f31249ILil;

    public final void I1I(IiL.IL1Iii iL1Iii) {
        Log.isLoggable("FirebaseMessaging", 3);
        ((NotificationManager) this.f31249ILil.getSystemService("notification")).notify(iL1Iii.f31230ILil, iL1Iii.f31228I1I, iL1Iii.f31229IL1Iii.build());
    }

    public boolean IL1Iii() {
        if (this.f31247I1I.IL1Iii("gcm.n.noui")) {
            return true;
        }
        if (ILil()) {
            return false;
        }
        iILLl iilllM13125IL = m13125IL();
        IiL.IL1Iii iL1IiiIlil = IiL.Ilil(this.f31249ILil, this.f31247I1I);
        Ilil(iL1IiiIlil.f31229IL1Iii, iilllM13125IL);
        I1I(iL1IiiIlil);
        return true;
    }

    public final boolean ILil() {
        if (((KeyguardManager) this.f31249ILil.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            return false;
        }
        if (!PlatformVersion.isAtLeastLollipop()) {
            SystemClock.sleep(10L);
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.f31249ILil.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ActivityManager.RunningAppProcessInfo next = it.next();
                if (next.pid == iMyPid) {
                    if (next.importance == 100) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void Ilil(NotificationCompat.Builder builder, iILLl iilll) {
        if (iilll == null) {
            return;
        }
        try {
            Bitmap bitmap = (Bitmap) Tasks.await(iilll.m13153lLi1LL(), 5L, TimeUnit.SECONDS);
            builder.setLargeIcon(bitmap);
            builder.setStyle(new NotificationCompat.BigPictureStyle().bigPicture(bitmap).bigLargeIcon((Bitmap) null));
        } catch (InterruptedException unused) {
            iilll.close();
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
            Objects.toString(e.getCause());
        } catch (TimeoutException unused2) {
            iilll.close();
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final iILLl m13125IL() {
        iILLl iilllIlil = iILLl.Ilil(this.f31247I1I.LlLI1("gcm.n.image"));
        if (iilllIlil != null) {
            iilllIlil.m13152iILLL1(this.f31248IL1Iii);
        }
        return iilllIlil;
    }

    public L11I(Context context, I1I i1i, ExecutorService executorService) {
        this.f31248IL1Iii = executorService;
        this.f31249ILil = context;
        this.f31247I1I = i1i;
    }
}
