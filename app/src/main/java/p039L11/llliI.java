package p039L11;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import p048LIl.Ll1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class llliI {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final boolean f22052Ilil;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static volatile llliI f951IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final File f952iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final boolean f953lLi1LL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f22055ILil;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f22053I1I = true;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final AtomicBoolean f954IL = new AtomicBoolean(false);

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f22054IL1Iii = 20000;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final synchronized boolean m1300IL() {
        try {
            boolean z = true;
            int i = this.f22055ILil + 1;
            this.f22055ILil = i;
            if (i >= 50) {
                this.f22055ILil = 0;
                if (f952iILLL1.list().length >= I1I()) {
                    z = false;
                }
                this.f22053I1I = z;
                if (!z) {
                    Log.isLoggable("Downsampler", 5);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f22053I1I;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m1303lLi1LL(int i, int i2, boolean z, boolean z2) {
        if (!z) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (!f953lLi1LL) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (IL1Iii()) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (z2) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (i < 0 || i2 < 0) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (m1300IL()) {
            return true;
        }
        Log.isLoggable("HardwareConfig", 2);
        return false;
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f22052Ilil = i < 29;
        f953lLi1LL = i >= 28;
        f952iILLL1 = new File("/proc/self/fd");
    }

    public static llliI ILil() {
        if (f951IiL == null) {
            synchronized (llliI.class) {
                try {
                    if (f951IiL == null) {
                        f951IiL = new llliI();
                    }
                } finally {
                }
            }
        }
        return f951IiL;
    }

    public static boolean Ilil() {
        if (Build.VERSION.SDK_INT != 28) {
            return false;
        }
        Iterator it = Arrays.asList("GM1900", "GM1901", "GM1903", "GM1911", "GM1915", "ONEPLUS A3000", "ONEPLUS A3010", "ONEPLUS A5010", "ONEPLUS A5000", "ONEPLUS A3003", "ONEPLUS A6000", "ONEPLUS A6003", "ONEPLUS A6010", "ONEPLUS A6013").iterator();
        while (it.hasNext()) {
            if (Build.MODEL.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public final boolean IL1Iii() {
        return f22052Ilil && !this.f954IL.get();
    }

    public final int I1I() {
        if (Ilil()) {
            return 500;
        }
        return this.f22054IL1Iii;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m1301IiL() {
        Ll1.IL1Iii();
        this.f954IL.set(true);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m1302iILLL1(int i, int i2, BitmapFactory.Options options, boolean z, boolean z2) {
        boolean zM1303lLi1LL = m1303lLi1LL(i, i2, z, z2);
        if (zM1303lLi1LL) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return zM1303lLi1LL;
    }
}
