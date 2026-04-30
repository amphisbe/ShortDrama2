package Ll11;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.TypedValue;
import android.view.DisplayCutout;
import android.view.Window;
import android.view.WindowInsets;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: Ll11.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class Ll1 {
    public static int[] I1I(Context context) {
        int[] iArr = {0, 0};
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return (int[]) clsLoadClass.getMethod("getNotchSize", null).invoke(clsLoadClass, null);
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return iArr;
        }
    }

    public static int IL1Iii(Context context, int i) {
        return (int) TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static boolean m2466L11I(Context context) {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("android.util.FtFeature");
            return ((Boolean) clsLoadClass.getMethod("isFeatureSupport", Integer.TYPE).invoke(clsLoadClass, 32)).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static boolean m2469il(Context context) {
        int iIntValue;
        if ("Xiaomi".equals(Build.MANUFACTURER)) {
            try {
                Class<?> clsLoadClass = context.getClassLoader().loadClass("android.os.SystemProperties");
                iIntValue = ((Integer) clsLoadClass.getMethod("getInt", String.class, Integer.TYPE).invoke(clsLoadClass, "ro.miui.notch", 0)).intValue();
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                iIntValue = 0;
            }
        } else {
            iIntValue = 0;
        }
        return iIntValue == 1;
    }

    public static boolean ILL(Activity activity) {
        if (activity != null) {
            return m2469il(activity) || m2467iILLL1(activity) || m2465IiL(activity) || m2466L11I(activity) || m2468lLi1LL(activity);
        }
        return false;
    }

    public static DisplayCutout ILil(Activity activity) {
        Window window;
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 28 || activity == null || (window = activity.getWindow()) == null || (rootWindowInsets = window.getDecorView().getRootWindowInsets()) == null) {
            return null;
        }
        return rootWindowInsets.getDisplayCutout();
    }

    public static int Ilil(Context context) {
        int identifier = context.getResources().getIdentifier("notch_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m2464IL(Activity activity) {
        int iIL1Iii;
        int iM2422l = IiL.m2422l(activity);
        DisplayCutout displayCutoutILil = ILil(activity);
        if (Build.VERSION.SDK_INT >= 28 && displayCutoutILil != null) {
            if (activity.getResources().getConfiguration().orientation == 1) {
                return displayCutoutILil.getSafeInsetTop();
            }
            return displayCutoutILil.getSafeInsetLeft() == 0 ? displayCutoutILil.getSafeInsetRight() : displayCutoutILil.getSafeInsetLeft();
        }
        if (m2469il(activity)) {
            iIL1Iii = Ilil(activity);
        } else {
            iIL1Iii = 0;
        }
        if (m2467iILLL1(activity)) {
            iIL1Iii = I1I(activity)[1];
        }
        if (m2466L11I(activity) && (iIL1Iii = IL1Iii(activity, 32)) < iM2422l) {
            iIL1Iii = iM2422l;
        }
        if (m2465IiL(activity)) {
            if (80 >= iM2422l) {
                return 80;
            }
            return iM2422l;
        }
        return iIL1Iii;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m2465IiL(Context context) {
        try {
            return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m2467iILLL1(Context context) {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return ((Boolean) clsLoadClass.getMethod("hasNotchInScreen", null).invoke(clsLoadClass, null)).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m2468lLi1LL(Activity activity) {
        if (ILil(activity) != null) {
            return true;
        }
        return false;
    }
}
