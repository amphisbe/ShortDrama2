package com.airbnb.lottie;

import LlLI1.IL;
import LlLI1.IiL;
import LlLI1.iILLL1;
import LlLI1.lLi1LL;
import android.content.Context;
import androidx.core.os.TraceCompat;
import com.thinkup.core.common.n.mo;
import java.io.File;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static String[] f24547I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static boolean f24548IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static boolean f24549ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static int f24550Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static long[] f3547IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static IL f3548IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static volatile IiL f3549L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static lLi1LL f3550iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int f3551lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static volatile iILLL1 f3552il;

    public class IL1Iii implements IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Context f24551IL1Iii;

        public IL1Iii(Context context) {
            this.f24551IL1Iii = context;
        }

        @Override // LlLI1.IL
        public File IL1Iii() {
            return new File(this.f24551IL1Iii.getCacheDir(), "lottie_network_cache");
        }
    }

    public static void IL1Iii(String str) {
        if (f24549ILil) {
            int i = f24550Ilil;
            if (i == 20) {
                f3551lLi1LL++;
                return;
            }
            f24547I1I[i] = str;
            f3547IL[i] = System.nanoTime();
            TraceCompat.beginSection(str);
            f24550Ilil++;
        }
    }

    public static float ILil(String str) {
        int i = f3551lLi1LL;
        if (i > 0) {
            f3551lLi1LL = i - 1;
            return 0.0f;
        }
        if (!f24549ILil) {
            return 0.0f;
        }
        int i2 = f24550Ilil - 1;
        f24550Ilil = i2;
        if (i2 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(f24547I1I[i2])) {
            TraceCompat.endSection();
            return (System.nanoTime() - f3547IL[f24550Ilil]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + f24547I1I[f24550Ilil] + mo.ono);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static IiL m3633IL(Context context) {
        IiL iiL;
        IiL iiL2 = f3549L11I;
        if (iiL2 != null) {
            return iiL2;
        }
        synchronized (IiL.class) {
            try {
                iiL = f3549L11I;
                if (iiL == null) {
                    iILLL1 iilll1I1I = I1I(context);
                    lLi1LL iLil = f3550iILLL1;
                    if (iLil == null) {
                        iLil = new LlLI1.ILil();
                    }
                    iiL = new IiL(iilll1I1I, iLil);
                    f3549L11I = iiL;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iiL;
    }

    public static iILLL1 I1I(Context context) {
        iILLL1 iilll1;
        Context applicationContext = context.getApplicationContext();
        iILLL1 iilll12 = f3552il;
        if (iilll12 == null) {
            synchronized (iILLL1.class) {
                try {
                    iilll1 = f3552il;
                    if (iilll1 == null) {
                        IL iL1Iii = f3548IiL;
                        if (iL1Iii == null) {
                            iL1Iii = new IL1Iii(applicationContext);
                        }
                        iilll1 = new iILLL1(iL1Iii);
                        f3552il = iilll1;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return iilll1;
        }
        return iilll12;
    }
}
