package com.bytedance.sdk.openadsdk.mediation.gb.ax;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gb {
    private static int ax = 4;
    static boolean gb = true;
    private static boolean pFY;

    public static void ax(String str, String str2, Throwable th) {
        pFY();
    }

    public static void gb(int i) {
        ax = i;
    }

    public static void gq(String str, String str2, Throwable th) {
        pFY();
    }

    public static void jK(String str, String str2, Throwable th) {
        pFY();
    }

    public static boolean pFY() {
        return pFY;
    }

    public static void ax(String str, Object... objArr) {
        if (pFY() && objArr != null && ax <= 4) {
            gb(objArr);
        }
    }

    public static void gb() {
        pFY = true;
        gb(3);
    }

    public static void gq(String str, Object... objArr) {
        if (pFY() && objArr != null && ax <= 5) {
            gb(objArr);
        }
    }

    public static void jK(String str, Object... objArr) {
        if (pFY() && objArr != null && ax <= 6) {
            gb(objArr);
        }
    }

    public static void pFY(String str, String str2, Throwable th) {
        pFY();
    }

    public static void pFY(String str, Object... objArr) {
        if (pFY() && objArr != null && ax <= 3) {
            gb(objArr);
        }
    }

    public static void gb(String str, String str2, Throwable th) {
        pFY();
    }

    public static void ax(String str, String str2) {
        pFY();
    }

    public static void gb(String str, Object... objArr) {
        if (pFY() && objArr != null && ax <= 2) {
            gb(objArr);
        }
    }

    public static void gq(String str, String str2) {
        pFY();
    }

    public static void ax(String str) {
        if (pFY()) {
            gq("Logger", str);
        }
    }

    public static void pFY(String str) {
        if (pFY()) {
            pFY("Logger", str);
        }
    }

    public static void gb(String str) {
        if (pFY()) {
            gb("Logger", str);
        }
    }

    public static void pFY(String str, String str2) {
        pFY();
    }

    public static void gb(String str, String str2) {
        pFY();
    }

    private static String gb(Object... objArr) {
        if (objArr != null && objArr.length != 0) {
            StringBuilder sb = new StringBuilder();
            for (Object obj : objArr) {
                if (obj != null) {
                    sb.append(obj.toString());
                } else {
                    sb.append(" null ");
                }
                sb.append(" ");
            }
            return sb.toString();
        }
        return "";
    }
}
