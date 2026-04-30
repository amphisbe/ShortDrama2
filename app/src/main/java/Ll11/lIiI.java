package Ll11;

import android.text.TextUtils;
import org.greenrobot.osgi.framework.ServicePermission;

/* JADX INFO: renamed from: Ll11.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class lIiI {
    public static String Ilil(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod(ServicePermission.GET, String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            return str2;
        }
    }

    public static String ILil() {
        return Ilil("ro.build.display.id", "");
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static boolean m2472Ll1() {
        return !TextUtils.isEmpty(Ilil("ro.miui.ui.version.name", ""));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m2476lLi1LL() {
        return !TextUtils.isEmpty(Ilil("ro.build.version.emui", ""));
    }

    public static String I1I() {
        if (!m2477il()) {
            return "";
        }
        return Ilil("ro.build.display.id", "");
    }

    public static String IL1Iii() {
        if (!m2476lLi1LL()) {
            return "";
        }
        return Ilil("ro.build.version.emui", "");
    }

    public static boolean ILL() {
        int iIntValue;
        String strI1I = I1I();
        if (!strI1I.isEmpty()) {
            try {
                if (strI1I.toLowerCase().contains("os")) {
                    iIntValue = Integer.valueOf(strI1I.substring(9, 10)).intValue();
                } else {
                    iIntValue = Integer.valueOf(strI1I.substring(6, 7)).intValue();
                }
                if (iIntValue >= 4) {
                    return true;
                }
            } catch (NumberFormatException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m2470IL() {
        if (!m2472Ll1()) {
            return "";
        }
        return Ilil("ro.miui.ui.version.name", "");
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m2471IiL() {
        String strIL1Iii = IL1Iii();
        if (!"EmotionUI 3".equals(strIL1Iii) && !strIL1Iii.contains("EmotionUI_3.1")) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static boolean m2473L11I() {
        if (!m2474iILLL1() && !m2471IiL()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m2474iILLL1() {
        if (IL1Iii().contains("EmotionUI_3.0")) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static boolean m2475lIiI() {
        String strM2470IL = m2470IL();
        if (!strM2470IL.isEmpty()) {
            try {
                if (Integer.valueOf(strM2470IL.substring(1)).intValue() >= 6) {
                    return true;
                }
            } catch (NumberFormatException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static boolean m2477il() {
        return ILil().toLowerCase().contains("flyme");
    }
}
