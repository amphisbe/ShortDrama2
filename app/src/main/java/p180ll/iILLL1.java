package p180ll;

import freemarker.core.Environment;

/* JADX INFO: renamed from: l丨l.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class iILLL1 {
    public static boolean IL1Iii(String str) {
        return ILil(str, 0);
    }

    public static boolean I1I(String str, String str2, String str3, Environment environment) {
        String strLLi = environment.lLi();
        if (strLLi != null && strLLi.equals(str3)) {
            if (!str.equals(str2)) {
                if (!str.equals("D:" + str2)) {
                    return false;
                }
            }
            return true;
        }
        if ("".equals(str3)) {
            if (strLLi != null) {
                return str.equals("N:" + str2);
            }
            if (!str.equals(str2)) {
                if (!str.equals("N:" + str2)) {
                    return false;
                }
            }
            return true;
        }
        String strM9375iIi = environment.m9375iIi(str3);
        if (strM9375iIi == null) {
            return false;
        }
        return str.equals(strM9375iIi + ":" + str2);
    }

    public static boolean ILil(String str, int i) {
        int i2;
        int length = str.length();
        for (int i3 = i; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (i3 == i && (cCharAt == '-' || cCharAt == '.' || Character.isDigit(cCharAt))) {
                return false;
            }
            if (!Character.isLetterOrDigit(cCharAt) && cCharAt != '_' && cCharAt != '-' && cCharAt != '.' && (cCharAt != ':' || ((i2 = i3 + 1) < length && str.charAt(i2) == ':'))) {
                return false;
            }
        }
        return true;
    }
}
