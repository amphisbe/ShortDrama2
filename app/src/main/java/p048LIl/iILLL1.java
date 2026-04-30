package p048LIl;

import android.os.SystemClock;

/* JADX INFO: renamed from: LI丨l.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final double f22567IL1Iii = 1.0d / Math.pow(10.0d, 6.0d);

    public static double IL1Iii(long j) {
        return (ILil() - j) * f22567IL1Iii;
    }

    public static long ILil() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
