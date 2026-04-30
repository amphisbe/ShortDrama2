package p244iL1II;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class ILil {
    public static boolean Ilil(Activity activity, boolean z, boolean z2, boolean z3, boolean z4) {
        IL1Iii(activity, z, z2);
        Class<?> cls = activity.getWindow().getClass();
        try {
            Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
            int i = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls2);
            Class<?> cls3 = Integer.TYPE;
            cls.getMethod("setExtraFlags", cls3, cls3).invoke(activity.getWindow(), Integer.valueOf(z4 ? i : 0), Integer.valueOf(i));
            return true;
        } catch (Exception unused) {
            ILil(activity, z, z2, z3, z4);
            return false;
        }
    }

    public static boolean I1I(Activity activity, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = false;
        if (activity != null) {
            IL1Iii(activity, z, z2);
            try {
                WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
                Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
                Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
                declaredField.setAccessible(true);
                declaredField2.setAccessible(true);
                int i = declaredField.getInt(null);
                int i2 = declaredField2.getInt(attributes);
                declaredField2.setInt(attributes, z4 ? i | i2 : (~i) & i2);
                activity.getWindow().setAttributes(attributes);
                try {
                    if (I1I.IL1Iii() < 7) {
                        return true;
                    }
                    ILil(activity, z, z2, z3, z4);
                    return true;
                } catch (Exception unused) {
                    z5 = true;
                    ILil(activity, z, z2, z3, z4);
                    return z5;
                }
            } catch (Exception unused2) {
            }
        }
        return z5;
    }

    public static void IL1Iii(Activity activity, boolean z, boolean z2) {
        if (z && z2) {
            activity.getWindow().getDecorView().setSystemUiVisibility(256);
            return;
        }
        if (!z && !z2) {
            activity.getWindow().getDecorView().setSystemUiVisibility(1280);
        } else {
            if (z || !z2) {
                return;
            }
            activity.getWindow().getDecorView().setSystemUiVisibility(1280);
        }
    }

    public static void ILil(Activity activity, boolean z, boolean z2, boolean z3, boolean z4) {
        try {
            if (!z3) {
                View decorView = activity.getWindow().getDecorView();
                if (z4) {
                    decorView.setSystemUiVisibility(8192);
                    return;
                } else {
                    decorView.setSystemUiVisibility(0);
                    return;
                }
            }
            Window window = activity.getWindow();
            if (z && z2) {
                if (z4) {
                    window.getDecorView().setSystemUiVisibility(8448);
                    return;
                } else {
                    window.getDecorView().setSystemUiVisibility(256);
                    return;
                }
            }
            if (!z && !z2) {
                if (z4) {
                    window.getDecorView().setSystemUiVisibility(9472);
                    return;
                } else {
                    window.getDecorView().setSystemUiVisibility(1280);
                    return;
                }
            }
            if (z || !z2) {
                return;
            }
            if (z4) {
                window.getDecorView().setSystemUiVisibility(9472);
            } else {
                window.getDecorView().setSystemUiVisibility(1280);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m16381IL(Activity activity, boolean z, boolean z2, boolean z3, boolean z4) {
        int iILil = I1I.ILil();
        if (iILil != 1) {
            if (iILil != 2) {
                if (iILil != 3) {
                    return;
                }
                ILil(activity, z, z2, z3, z4);
                return;
            }
            I1I(activity, z, z2, z3, z4);
            return;
        }
        if (I1I.I1I() >= 7) {
            ILil(activity, z, z2, z3, z4);
        } else {
            Ilil(activity, z, z2, z3, z4);
        }
    }
}
