package Ll11;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class LlLI1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static Field f23118I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static Method f23119IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static Method f23120ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int f1994IL;

    static {
        try {
            f23119IL1Iii = Activity.class.getMethod("setStatusBarDarkIcon", Integer.TYPE);
        } catch (NoSuchMethodException unused) {
        }
        try {
            f23120ILil = Activity.class.getMethod("setStatusBarDarkIcon", Boolean.TYPE);
        } catch (NoSuchMethodException unused2) {
        }
        try {
            f23118I1I = WindowManager.LayoutParams.class.getField("statusBarColor");
        } catch (NoSuchFieldException unused3) {
        }
        try {
            f1994IL = View.class.getField("SYSTEM_UI_FLAG_LIGHT_STATUS_BAR").getInt(null);
        } catch (IllegalAccessException | NoSuchFieldException unused4) {
        }
    }

    public static void ILil(Window window, String str, boolean z) {
        if (window != null) {
            Class<?> cls = window.getClass();
            try {
                Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
                int i = cls2.getField(str).getInt(cls2);
                Class<?> cls3 = Integer.TYPE;
                Method method = cls.getMethod("setExtraFlags", cls3, cls3);
                if (z) {
                    method.invoke(window, Integer.valueOf(i), Integer.valueOf(i));
                } else {
                    method.invoke(window, 0, Integer.valueOf(i));
                }
            } catch (Exception unused) {
            }
        }
    }

    public static void Ilil(Activity activity, boolean z) {
        m2462lLi1LL(activity, z, true);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m2458IL(Activity activity, int i) {
        Method method = f23119IL1Iii;
        if (method == null) {
            boolean zIL1Iii = IL1Iii(i, 50);
            if (f23118I1I == null) {
                Ilil(activity, zIL1Iii);
                return;
            } else {
                m2462lLi1LL(activity, zIL1Iii, zIL1Iii);
                m2459IiL(activity.getWindow(), i);
                return;
            }
        }
        try {
            method.invoke(activity, Integer.valueOf(i));
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (InvocationTargetException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m2462lLi1LL(Activity activity, boolean z, boolean z2) {
        Method method = f23120ILil;
        if (method == null) {
            if (z2) {
                m2460L11I(activity.getWindow(), z);
                return;
            }
            return;
        }
        try {
            method.invoke(activity, Boolean.valueOf(z));
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (InvocationTargetException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static int m2463il(int i) {
        return (((((i & 16711680) >> 16) * 38) + (((65280 & i) >> 8) * 75)) + ((i & 255) * 15)) >> 7;
    }

    public static void I1I(Window window, int i) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        Field field = f23118I1I;
        if (field != null) {
            try {
                if (field.getInt(attributes) != i) {
                    f23118I1I.set(attributes, Integer.valueOf(i));
                    window.setAttributes(attributes);
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
    }

    public static boolean IL1Iii(int i, int i2) {
        if (m2463il(i) < i2) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static void m2459IiL(Window window, int i) {
        try {
            I1I(window, i);
            m2461iILLL1(window.getDecorView(), true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m2460L11I(Window window, boolean z) {
        m2461iILLL1(window.getDecorView(), z);
        I1I(window, 0);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m2461iILLL1(View view, boolean z) {
        int i;
        int systemUiVisibility = view.getSystemUiVisibility();
        if (z) {
            i = f1994IL | systemUiVisibility;
        } else {
            i = (~f1994IL) & systemUiVisibility;
        }
        if (i != systemUiVisibility) {
            view.setSystemUiVisibility(i);
        }
    }
}
