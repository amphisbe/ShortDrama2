package LiiLIiIL;

import LIIiL.iIlLiL;
import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class I1I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final String[] f22998IL1Iii = {"samsung"};

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static Integer f22999ILil;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m2362iILLL1() {
        return true;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static String m2363lLi1LL() throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ro.miui.ui.version.code").getInputStream()), 1024);
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                try {
                    bufferedReader.close();
                    return line;
                } catch (IOException e) {
                    e.printStackTrace();
                    return line;
                }
            } catch (IOException unused) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException unused2) {
            bufferedReader = null;
        } catch (Throwable th3) {
            bufferedReader = null;
            th = th3;
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static boolean m2364il(String str, String str2, String... strArr) {
        for (String str3 : strArr) {
            if (str.contains(str3) || str2.contains(str3)) {
                return true;
            }
        }
        return false;
    }

    public static int I1I() {
        Integer num = f22999ILil;
        if (num != null) {
            return num.intValue();
        }
        if (m2361L11I()) {
            Integer num2 = 1;
            f22999ILil = num2;
            return num2.intValue();
        }
        if (m2359IiL()) {
            Integer num3 = 2;
            f22999ILil = num3;
            return num3.intValue();
        }
        if (m2362iILLL1()) {
            Integer num4 = 3;
            f22999ILil = num4;
            return num4.intValue();
        }
        Integer num5 = 4;
        f22999ILil = num5;
        return num5.intValue();
    }

    public static String IL1Iii() {
        try {
            String str = Build.BRAND;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    public static int ILil() {
        String str = Build.DISPLAY;
        if (TextUtils.isEmpty(str) || !str.contains("Flyme")) {
            return 0;
        }
        return m2360Ll1(str.replaceAll("Flyme", "").replaceAll("OS", "").replaceAll(" ", "").substring(0, 1));
    }

    public static String Ilil() {
        try {
            String str = Build.MANUFACTURER;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static int m2360Ll1(String str) {
        if (Pattern.compile("^[-\\+]?[\\d]+$").matcher(str).matches()) {
            return iIlLiL.I1I(str);
        }
        return 0;
    }

    public static boolean ILL() {
        return m2364il(IL1Iii(), Ilil(), f22998IL1Iii);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m2358IL() throws Throwable {
        String strM2363lLi1LL = m2363lLi1LL();
        if (!TextUtils.isEmpty(strM2363lLi1LL)) {
            try {
                return iIlLiL.I1I(strM2363lLi1LL);
            } catch (Exception e) {
                e.printStackTrace();
                return 0;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m2359IiL() {
        if (ILil() >= 4) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static boolean m2361L11I() throws Throwable {
        String strM2363lLi1LL = m2363lLi1LL();
        if (!TextUtils.isEmpty(strM2363lLi1LL)) {
            try {
                if (iIlLiL.I1I(strM2363lLi1LL) >= 4) {
                    return true;
                }
                return false;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
        return false;
    }
}
