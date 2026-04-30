package p034Il;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.internal.I11L;
import java.util.concurrent.atomic.AtomicReference;
import p139il1Li.L111;

/* JADX INFO: renamed from: I丨l.IIi丨丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class IIiI {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final AtomicReference f21923IL1Iii = new AtomicReference("");

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final AtomicReference f21924ILil = new AtomicReference("");

    public static boolean ILil() {
        String string;
        if (Build.VERSION.SDK_INT >= 28) {
            string = Application.getProcessName();
        } else {
            try {
                string = (String) Class.forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", null).invoke(null, null);
            } catch (Exception unused) {
                StringBuilder sbIL1Iii = L111.IL1Iii("PID");
                sbIL1Iii.append(Process.myPid());
                string = sbIL1Iii.toString();
            }
        }
        if (AbstractC1215lL.I1I(string)) {
            return false;
        }
        AtomicReference atomicReference = f21924ILil;
        return AbstractC1215lL.I1I((String) atomicReference.get()) ? I11L.LL1IL(string, f21923IL1Iii.get()) : I11L.LL1IL(string, atomicReference.get());
    }

    public static void IL1Iii(Context context, String str) {
        try {
            if (!AbstractC1215lL.I1I(str)) {
                f21924ILil.set(str);
            }
            f21923IL1Iii.set(context.getPackageName());
        } catch (Exception e) {
            iIlL1.m1231il(Playtime.TAG, "Exception while setting up package name", e);
        }
    }
}
