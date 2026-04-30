package p016IiL;

import com.tiktok.appevents.edp.TTEDPEventConstants;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class LlLI1 {
    public static String IL1Iii(int i, int i2, String str) {
        if (i < 0) {
            return I11li1.I1I("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return I11li1.I1I("%s (%s) must be less than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException("negative size: " + i2);
    }

    public static String ILil(int i, int i2, String str) {
        if (i < 0) {
            return I11li1.I1I("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return I11li1.I1I("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException("negative size: " + i2);
    }

    public static void I11L(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static void I11li1(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException(I1I(i, i2, i3));
        }
    }

    public static String I1I(int i, int i2, int i3) {
        return (i < 0 || i > i3) ? ILil(i, i3, "start index") : (i2 < 0 || i2 > i3) ? ILil(i2, i3, "end index") : I11li1.I1I("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
    }

    public static void ILL(boolean z, String str, long j, long j2) {
        if (!z) {
            throw new IllegalArgumentException(I11li1.I1I(str, Long.valueOf(j), Long.valueOf(j2)));
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static void m408ILl(boolean z, String str, Object obj, Object obj2, Object obj3, Object obj4) {
        if (!z) {
            throw new IllegalArgumentException(I11li1.I1I(str, obj, obj2, obj3, obj4));
        }
    }

    public static void Ilil(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m409IL(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static void m410IiL(boolean z, String str, int i) {
        if (!z) {
            throw new IllegalArgumentException(I11li1.I1I(str, Integer.valueOf(i)));
        }
    }

    public static int Lil(int i, int i2) {
        return LlLI1(i, i2, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
    }

    public static int LlLI1(int i, int i2, String str) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(IL1Iii(i, i2, str));
        }
        return i;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static void m411Ll1(boolean z, String str, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(I11li1.I1I(str, obj));
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m412L11I(boolean z, String str, int i, int i2) {
        if (!z) {
            throw new IllegalArgumentException(I11li1.I1I(str, Integer.valueOf(i), Integer.valueOf(i2)));
        }
    }

    public static int iIi1(int i, int i2) {
        return iIlLiL(i, i2, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
    }

    public static int iIlLiL(int i, int i2, String str) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(ILil(i, i2, str));
        }
        return i;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m413iILLL1(boolean z, String str, char c, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(I11li1.I1I(str, Character.valueOf(c), obj));
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static void m414lIiI(boolean z, String str, Object obj, Object obj2) {
        if (!z) {
            throw new IllegalArgumentException(I11li1.I1I(str, obj, obj2));
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static Object m415lIlii(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(String.valueOf(obj2));
    }

    public static void llliI(boolean z, String str, int i) {
        if (!z) {
            throw new IllegalStateException(I11li1.I1I(str, Integer.valueOf(i)));
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m417lLi1LL(boolean z, String str, char c) {
        if (!z) {
            throw new IllegalArgumentException(I11li1.I1I(str, Character.valueOf(c)));
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static void m418il(boolean z, String str, long j) {
        if (!z) {
            throw new IllegalArgumentException(I11li1.I1I(str, Long.valueOf(j)));
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static void m419lL(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static void m420l(boolean z, String str, Object obj) {
        if (!z) {
            throw new IllegalStateException(I11li1.I1I(str, obj));
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static Object m416llL1ii(Object obj) {
        obj.getClass();
        return obj;
    }
}
