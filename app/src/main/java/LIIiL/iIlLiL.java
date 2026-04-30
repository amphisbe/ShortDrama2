package LIIiL;

import com.thinkup.core.common.n.mo;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class iIlLiL {
    public static int I1I(Object obj) {
        return m1922IL(obj, 0);
    }

    public static double IL1Iii(Object obj) {
        return ILil(obj, 0);
    }

    public static double ILil(Object obj, int i) {
        if (obj == null) {
            return i;
        }
        try {
            return Double.parseDouble(obj.toString().trim());
        } catch (Exception unused) {
            return i;
        }
    }

    public static long Ilil(Object obj) {
        return m1924lLi1LL(obj, 0L);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m1922IL(Object obj, int i) {
        if (obj != null) {
            try {
                String strTrim = obj.toString().trim();
                return strTrim.contains(mo.ono) ? Integer.parseInt(strTrim.substring(0, strTrim.lastIndexOf(mo.ono))) : Integer.parseInt(strTrim);
            } catch (Exception unused) {
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static long m1924lLi1LL(Object obj, long j) {
        if (obj != null) {
            try {
                String strTrim = obj.toString().trim();
                return strTrim.contains(mo.ono) ? Long.parseLong(strTrim.substring(0, strTrim.lastIndexOf(mo.ono))) : Long.parseLong(strTrim);
            } catch (Exception unused) {
            }
        }
        return j;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static String m1923iILLL1(Object obj) {
        try {
            return obj.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
