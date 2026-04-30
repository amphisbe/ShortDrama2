package com.lxj.xpopup.util;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Properties;
import org.greenrobot.osgi.framework.ServicePermission;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final String[] f27719IL1Iii = {"huawei"};

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final String[] f27721ILil = {"vivo"};

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final String[] f27718I1I = {"xiaomi"};

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final String[] f8236IL = {"oppo"};

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final String[] f27722Ilil = {"leeco", "letv"};

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final String[] f8244lLi1LL = {"360", "qiku"};

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final String[] f8240iILLL1 = {"zte"};

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final String[] f8237IiL = {"oneplus"};

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final String[] f8239L11I = {"nubia"};

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final String[] f8245il = {"coolpad", "yulong"};

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final String[] f27720ILL = {"lg", "lge"};

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final String[] f8238Ll1 = {"google"};

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final String[] f8241lIiI = {"samsung"};

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final String[] f8235ILl = {"meizu"};

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final String[] f27723Lil = {"lenovo"};

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final String[] f27724LlLI1 = {"smartisan"};

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final String[] f8243llL1ii = {"htc"};

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final String[] f8242lIlii = {"sony"};

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static final String[] f27725iIi1 = {"gionee", "amigo"};

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public static final String[] f27726iIlLiL = {"motorola"};

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public static C0508IL1Iii f27717I11li1 = null;

    /* JADX INFO: renamed from: com.lxj.xpopup.util.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static class C0508IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f27727IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f27728ILil;

        public String toString() {
            return "RomInfo{name=" + this.f27727IL1Iii + ", version=" + this.f27728ILil + "}";
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static boolean m7349L11I(String str, String str2, String... strArr) {
        for (String str3 : strArr) {
            if (str.contains(str3) || str2.contains(str3)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static String m7350iILLL1(String str) throws Throwable {
        BufferedReader bufferedReader;
        String line;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
                try {
                    line = bufferedReader.readLine();
                } catch (IOException unused) {
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 == null) {
                        return "";
                    }
                    bufferedReader2.close();
                } catch (Throwable th) {
                    th = th;
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused3) {
            } catch (Throwable th2) {
                th = th2;
            }
            if (line != null) {
                try {
                    bufferedReader.close();
                } catch (IOException unused4) {
                }
                return line;
            }
            bufferedReader.close();
            return "";
        } catch (IOException unused5) {
            return "";
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static String m7351lLi1LL(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod(ServicePermission.GET, String.class, String.class).invoke(cls, str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    public static C0508IL1Iii I1I() throws Throwable {
        C0508IL1Iii c0508IL1Iii = f27717I11li1;
        if (c0508IL1Iii != null) {
            return c0508IL1Iii;
        }
        f27717I11li1 = new C0508IL1Iii();
        String strIL1Iii = IL1Iii();
        String strILil = ILil();
        String[] strArr = f27719IL1Iii;
        if (m7349L11I(strIL1Iii, strILil, strArr)) {
            f27717I11li1.f27727IL1Iii = strArr[0];
            String strM7347IL = m7347IL("ro.build.version.emui");
            String[] strArrSplit = strM7347IL.split("_");
            if (strArrSplit.length > 1) {
                f27717I11li1.f27728ILil = strArrSplit[1];
            } else {
                f27717I11li1.f27728ILil = strM7347IL;
            }
            return f27717I11li1;
        }
        String[] strArr2 = f27721ILil;
        if (m7349L11I(strIL1Iii, strILil, strArr2)) {
            f27717I11li1.f27727IL1Iii = strArr2[0];
            f27717I11li1.f27728ILil = m7347IL("ro.vivo.os.build.display.id");
            return f27717I11li1;
        }
        String[] strArr3 = f27718I1I;
        if (m7349L11I(strIL1Iii, strILil, strArr3)) {
            f27717I11li1.f27727IL1Iii = strArr3[0];
            f27717I11li1.f27728ILil = m7347IL("ro.build.version.incremental");
            return f27717I11li1;
        }
        String[] strArr4 = f8236IL;
        if (m7349L11I(strIL1Iii, strILil, strArr4)) {
            f27717I11li1.f27727IL1Iii = strArr4[0];
            f27717I11li1.f27728ILil = m7347IL("ro.build.version.opporom");
            return f27717I11li1;
        }
        String[] strArr5 = f27722Ilil;
        if (m7349L11I(strIL1Iii, strILil, strArr5)) {
            f27717I11li1.f27727IL1Iii = strArr5[0];
            f27717I11li1.f27728ILil = m7347IL("ro.letv.release.version");
            return f27717I11li1;
        }
        String[] strArr6 = f8244lLi1LL;
        if (m7349L11I(strIL1Iii, strILil, strArr6)) {
            f27717I11li1.f27727IL1Iii = strArr6[0];
            f27717I11li1.f27728ILil = m7347IL("ro.build.uiversion");
            return f27717I11li1;
        }
        String[] strArr7 = f8240iILLL1;
        if (m7349L11I(strIL1Iii, strILil, strArr7)) {
            f27717I11li1.f27727IL1Iii = strArr7[0];
            f27717I11li1.f27728ILil = m7347IL("ro.build.MiFavor_version");
            return f27717I11li1;
        }
        String[] strArr8 = f8237IiL;
        if (m7349L11I(strIL1Iii, strILil, strArr8)) {
            f27717I11li1.f27727IL1Iii = strArr8[0];
            f27717I11li1.f27728ILil = m7347IL("ro.rom.version");
            return f27717I11li1;
        }
        String[] strArr9 = f8239L11I;
        if (m7349L11I(strIL1Iii, strILil, strArr9)) {
            f27717I11li1.f27727IL1Iii = strArr9[0];
            f27717I11li1.f27728ILil = m7347IL("ro.build.rom.id");
            return f27717I11li1;
        }
        String[] strArr10 = f8245il;
        if (m7349L11I(strIL1Iii, strILil, strArr10)) {
            f27717I11li1.f27727IL1Iii = strArr10[0];
        } else {
            String[] strArr11 = f27720ILL;
            if (m7349L11I(strIL1Iii, strILil, strArr11)) {
                f27717I11li1.f27727IL1Iii = strArr11[0];
            } else {
                String[] strArr12 = f8238Ll1;
                if (m7349L11I(strIL1Iii, strILil, strArr12)) {
                    f27717I11li1.f27727IL1Iii = strArr12[0];
                } else {
                    String[] strArr13 = f8241lIiI;
                    if (m7349L11I(strIL1Iii, strILil, strArr13)) {
                        f27717I11li1.f27727IL1Iii = strArr13[0];
                    } else {
                        String[] strArr14 = f8235ILl;
                        if (m7349L11I(strIL1Iii, strILil, strArr14)) {
                            f27717I11li1.f27727IL1Iii = strArr14[0];
                        } else {
                            String[] strArr15 = f27723Lil;
                            if (m7349L11I(strIL1Iii, strILil, strArr15)) {
                                f27717I11li1.f27727IL1Iii = strArr15[0];
                            } else {
                                String[] strArr16 = f27724LlLI1;
                                if (m7349L11I(strIL1Iii, strILil, strArr16)) {
                                    f27717I11li1.f27727IL1Iii = strArr16[0];
                                } else {
                                    String[] strArr17 = f8243llL1ii;
                                    if (m7349L11I(strIL1Iii, strILil, strArr17)) {
                                        f27717I11li1.f27727IL1Iii = strArr17[0];
                                    } else {
                                        String[] strArr18 = f8242lIlii;
                                        if (m7349L11I(strIL1Iii, strILil, strArr18)) {
                                            f27717I11li1.f27727IL1Iii = strArr18[0];
                                        } else {
                                            String[] strArr19 = f27725iIi1;
                                            if (m7349L11I(strIL1Iii, strILil, strArr19)) {
                                                f27717I11li1.f27727IL1Iii = strArr19[0];
                                            } else {
                                                String[] strArr20 = f27726iIlLiL;
                                                if (m7349L11I(strIL1Iii, strILil, strArr20)) {
                                                    f27717I11li1.f27727IL1Iii = strArr20[0];
                                                } else {
                                                    f27717I11li1.f27727IL1Iii = strILil;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        f27717I11li1.f27728ILil = m7347IL("");
        return f27717I11li1;
    }

    public static String IL1Iii() {
        try {
            String str = Build.BRAND;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    public static String ILil() {
        try {
            String str = Build.MANUFACTURER;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static String m7348IiL(String str) {
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
            return properties.getProperty(str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static boolean m7352il() {
        return f8241lIiI[0].equals(I1I().f27727IL1Iii);
    }

    public static String Ilil(String str) throws Throwable {
        String strM7350iILLL1 = m7350iILLL1(str);
        if (!TextUtils.isEmpty(strM7350iILLL1)) {
            return strM7350iILLL1;
        }
        String strM7348IiL = m7348IiL(str);
        if (TextUtils.isEmpty(strM7348IiL) && Build.VERSION.SDK_INT < 28) {
            return m7351lLi1LL(str);
        }
        return strM7348IiL;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m7347IL(String str) throws Throwable {
        String lowerCase;
        if (!TextUtils.isEmpty(str)) {
            lowerCase = Ilil(str);
        } else {
            lowerCase = "";
        }
        if (TextUtils.isEmpty(lowerCase) || lowerCase.equals("unknown")) {
            try {
                String str2 = Build.DISPLAY;
                if (!TextUtils.isEmpty(str2)) {
                    lowerCase = str2.toLowerCase();
                }
            } catch (Throwable unused) {
            }
        }
        if (TextUtils.isEmpty(lowerCase)) {
            return "unknown";
        }
        return lowerCase;
    }
}
