package p026I1L;

import android.text.TextUtils;
import androidx.media3.common.MimeTypes;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class I1I {
    public static String ILil(String str) {
        try {
            int iLastIndexOf = str.lastIndexOf("/");
            return iLastIndexOf != -1 ? str.substring(iLastIndexOf + 1) : "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static String m1087ILl() {
        return MimeTypes.IMAGE_BMP;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m1088IL(String str) {
        return str != null && str.startsWith("audio");
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m1089IiL(String str) {
        return str != null && str.startsWith("image");
    }

    public static String Lil() {
        return "image/gif";
    }

    public static String LlLI1() {
        return "image/jpeg";
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static boolean m1091L11I(String str) {
        return str != null && str.startsWith("video");
    }

    public static String iIi1() {
        return "image/x-ms-bmp";
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static String m1094lIlii() {
        return "image/vnd.wap.wbmp";
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static String m1095llL1ii() {
        return MimeTypes.IMAGE_WEBP;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m1096lLi1LL(String str) {
        if (str != null) {
            return str.equals("image/gif") || str.equals("image/GIF");
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static boolean m1097il(String str) {
        return str != null && str.equalsIgnoreCase(MimeTypes.IMAGE_WEBP);
    }

    public static boolean I1I(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("content://");
    }

    public static int IL1Iii(String str) {
        if (TextUtils.isEmpty(str)) {
            return 1;
        }
        if (str.startsWith("video")) {
            return 2;
        }
        if (!str.startsWith("audio")) {
            return 1;
        }
        return 3;
    }

    public static boolean ILL(String str, String str2) {
        if (TextUtils.isEmpty(str) || IL1Iii(str) == IL1Iii(str2)) {
            return true;
        }
        return false;
    }

    public static boolean Ilil(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!str.startsWith(m1087ILl()) && !str.startsWith(iIi1()) && !str.startsWith(m1094lIlii())) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static boolean m1090Ll1(String str) {
        if (!str.toLowerCase().endsWith(BrandSafetyUtils.a) && !str.toLowerCase().endsWith(".jpeg") && !str.toLowerCase().endsWith(".png") && !str.toLowerCase().endsWith(".heic")) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m1092iILLL1(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!str.startsWith("http") && !str.startsWith("https")) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static boolean m1093lIiI(String str) {
        return str.toLowerCase().endsWith(".mp4");
    }
}
