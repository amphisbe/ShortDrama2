package com.bytedance.sdk.component.utils;

import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class CJb {
    private static boolean gb = false;
    private static String pFY = "";

    public static void ax(String str, String str2) {
        if (gb && str2 != null) {
            pFY(str);
        }
    }

    public static void gb() {
        gb = true;
    }

    public static void pFY() {
        gb = false;
    }

    public static void gb(String str, String str2) {
        if (gb && str2 != null) {
            pFY(str);
        }
    }

    public static void pFY(String str, String str2) {
        if (gb && str2 != null) {
            pFY(str);
        }
    }

    public static void ax(String str, Object... objArr) {
        if (gb && objArr != null) {
            pFY(str);
            gb(objArr);
        }
    }

    public static void gb(String str, Object... objArr) {
        if (gb && objArr != null) {
            pFY(str);
            gb(objArr);
        }
    }

    public static void pFY(String str, Object... objArr) {
        if (gb && objArr != null) {
            pFY(str);
            gb(objArr);
        }
    }

    public static void gb(String str, String str2, Throwable th) {
        if (gb) {
            if (str2 == null && th == null) {
                return;
            }
            pFY(str);
        }
    }

    private static String pFY(String str) {
        if (TextUtils.isEmpty(pFY)) {
            return str;
        }
        return gb("[" + pFY + "]-[" + str + "]");
    }

    public static void gb(String str) {
        pFY = str;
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
