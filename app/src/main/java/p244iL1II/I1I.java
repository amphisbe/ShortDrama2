package p244iL1II;

import android.os.Build;
import android.text.TextUtils;
import com.thinkup.core.common.n.mo;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class I1I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final String[] f33579IL1Iii = {"samsung"};

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static Integer f33580ILil;

    public static boolean Ilil() {
        return true;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m16375IL() throws Throwable {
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

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static int m16377L11I(Object obj) {
        return m16380il(obj, 0);
    }

    public static int IL1Iii() {
        String str = Build.DISPLAY;
        if (TextUtils.isEmpty(str) || !str.contains("Flyme")) {
            return 0;
        }
        return m16376IiL(str.replaceAll("Flyme", "").replaceAll("OS", "").replaceAll(" ", "").substring(0, 1));
    }

    public static int ILil() {
        Integer num = f33580ILil;
        if (num != null) {
            return num.intValue();
        }
        if (m16378iILLL1()) {
            Integer num2 = 1;
            f33580ILil = num2;
            return num2.intValue();
        }
        if (m16379lLi1LL()) {
            Integer num3 = 2;
            f33580ILil = num3;
            return num3.intValue();
        }
        if (Ilil()) {
            Integer num4 = 3;
            f33580ILil = num4;
            return num4.intValue();
        }
        Integer num5 = 4;
        f33580ILil = num5;
        return num5.intValue();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int m16376IiL(String str) {
        if (Pattern.compile("^[-\\+]?[\\d]+$").matcher(str).matches()) {
            return m16377L11I(str);
        }
        return 0;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static int m16380il(Object obj, int i) {
        if (obj != null) {
            try {
                String strTrim = obj.toString().trim();
                return strTrim.contains(mo.ono) ? Integer.parseInt(strTrim.substring(0, strTrim.lastIndexOf(mo.ono))) : Integer.parseInt(strTrim);
            } catch (Exception unused) {
            }
        }
        return i;
    }

    public static int I1I() throws Throwable {
        String strM16375IL = m16375IL();
        if (!TextUtils.isEmpty(strM16375IL)) {
            try {
                return m16377L11I(strM16375IL);
            } catch (Exception e) {
                e.printStackTrace();
                return 0;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m16378iILLL1() throws Throwable {
        String strM16375IL = m16375IL();
        if (!TextUtils.isEmpty(strM16375IL)) {
            try {
                if (m16377L11I(strM16375IL) >= 4) {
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

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m16379lLi1LL() {
        if (IL1Iii() >= 4) {
            return true;
        }
        return false;
    }
}
