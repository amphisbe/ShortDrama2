package p034Il;

import java.nio.charset.Charset;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: I丨l.丨lL, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class AbstractC1215lL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Charset f21980IL1Iii = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Pattern f21981ILil = Pattern.compile("(?:[A-Za-z][A-Za-z\\d_]*\\.)+[A-Za-z][A-Za-z\\d_]*$");

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final Pattern f21979I1I = Pattern.compile("^[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}$");

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final String f918IL = AbstractC1215lL.class.getSimpleName();

    public static boolean Ilil(String str) {
        return ((str == null || str.isEmpty()) ? false : f21979I1I.matcher(str).matches()) && !m1244IiL(str);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m1243IL(String... strArr) {
        for (String str : strArr) {
            if (I1I(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean I1I(String str) {
        return str == null || str.isEmpty();
    }

    public static String IL1Iii() {
        return "r".toUpperCase() + "elease";
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m1244IiL(String str) {
        if (str == null || str.length() < 36) {
            return true;
        }
        try {
            return UUID.fromString(str).equals(new UUID(0L, 0L));
        } catch (Exception e) {
            iIlL1.m1231il(f918IL, "Couldn't format GAID/uuid", e);
            return false;
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m1245iILLL1(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return f21979I1I.matcher(str).matches();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m1246lLi1LL(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return f21981ILil.matcher(str).matches();
    }

    public static String ILil(String str, String str2) {
        if (!I1I(str)) {
            return str;
        }
        if (!I1I(str2)) {
            return str2;
        }
        return null;
    }
}
