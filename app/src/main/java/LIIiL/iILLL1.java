package LIIiL;

import android.os.SystemClock;

/* JADX INFO: renamed from: LIIiL.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static long f22448IL1Iii;

    public static boolean IL1Iii() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - f22448IL1Iii < 600) {
            return true;
        }
        f22448IL1Iii = jElapsedRealtime;
        return false;
    }
}
