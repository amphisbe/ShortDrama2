package p243iILLl;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: renamed from: 丨iI丨丨LLl.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class C3802il {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Context f33571I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f33572IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f33573ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int f19803IL;

    /* JADX INFO: renamed from: 丨iI丨丨LLl.丨il$I1I */
    public interface I1I {
        int IL1Iii();

        int ILil();
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl.丨il$IL1Iii */
    public static final class IL1Iii {

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public static final int f19804L11I;

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public I1I f33574I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Context f33575IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public ActivityManager f33576ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public float f33577Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public float f19805IL = 2.0f;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public float f19808lLi1LL = 0.4f;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public float f19807iILLL1 = 0.33f;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public int f19806IiL = 4194304;

        static {
            f19804L11I = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public C3802il IL1Iii() {
            return new C3802il(this);
        }

        public IL1Iii(Context context) {
            this.f33577Ilil = f19804L11I;
            this.f33575IL1Iii = context;
            this.f33576ILil = (ActivityManager) context.getSystemService("activity");
            this.f33574I1I = new ILil(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT >= 26 && C3802il.Ilil(this.f33576ILil)) {
                this.f33577Ilil = 0.0f;
            }
        }
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl.丨il$ILil */
    public static final class ILil implements I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final DisplayMetrics f33578IL1Iii;

        @Override // p243iILLl.C3802il.I1I
        public int IL1Iii() {
            return this.f33578IL1Iii.heightPixels;
        }

        @Override // p243iILLl.C3802il.I1I
        public int ILil() {
            return this.f33578IL1Iii.widthPixels;
        }

        public ILil(DisplayMetrics displayMetrics) {
            this.f33578IL1Iii = displayMetrics;
        }
    }

    public int IL1Iii() {
        return this.f19803IL;
    }

    public int ILil() {
        return this.f33572IL1Iii;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int m16373IL() {
        return this.f33573ILil;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String m16374lLi1LL(int i) {
        return Formatter.formatFileSize(this.f33571I1I, i);
    }

    public C3802il(IL1Iii iL1Iii) {
        int i;
        this.f33571I1I = iL1Iii.f33575IL1Iii;
        if (Ilil(iL1Iii.f33576ILil)) {
            i = iL1Iii.f19806IiL / 2;
        } else {
            i = iL1Iii.f19806IiL;
        }
        this.f19803IL = i;
        int iI1I = I1I(iL1Iii.f33576ILil, iL1Iii.f19808lLi1LL, iL1Iii.f19807iILLL1);
        float fILil = iL1Iii.f33574I1I.ILil() * iL1Iii.f33574I1I.IL1Iii() * 4;
        int iRound = Math.round(iL1Iii.f33577Ilil * fILil);
        int iRound2 = Math.round(fILil * iL1Iii.f19805IL);
        int i2 = iI1I - i;
        if (iRound2 + iRound <= i2) {
            this.f33573ILil = iRound2;
            this.f33572IL1Iii = iRound;
        } else {
            float f = i2;
            float f2 = iL1Iii.f33577Ilil;
            float f3 = iL1Iii.f19805IL;
            float f4 = f / (f2 + f3);
            this.f33573ILil = Math.round(f3 * f4);
            this.f33572IL1Iii = Math.round(f4 * iL1Iii.f33577Ilil);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            m16374lLi1LL(this.f33573ILil);
            m16374lLi1LL(this.f33572IL1Iii);
            m16374lLi1LL(i);
            m16374lLi1LL(iI1I);
            iL1Iii.f33576ILil.getMemoryClass();
            Ilil(iL1Iii.f33576ILil);
        }
    }

    public static int I1I(ActivityManager activityManager, float f, float f2) {
        float memoryClass = activityManager.getMemoryClass() * 1048576;
        if (Ilil(activityManager)) {
            f = f2;
        }
        return Math.round(memoryClass * f);
    }

    public static boolean Ilil(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }
}
