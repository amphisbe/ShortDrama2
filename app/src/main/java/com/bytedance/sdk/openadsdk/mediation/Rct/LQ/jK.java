package com.bytedance.sdk.openadsdk.mediation.Rct.LQ;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class jK {
    private static com.bytedance.sdk.component.gb ax = null;
    private static boolean gb = false;
    private static String gq = "";
    private static int pFY = 4;

    public static void gb(int i) {
        pFY = i;
    }

    public static boolean pFY() {
        return gb;
    }

    public static void ax(String str, String str2) {
        if (ax != null) {
            gb(str);
        }
        if (!gb || str2 == null || pFY > 5) {
            return;
        }
        gb(str);
    }

    public static void gb() {
        gb = true;
        gb(3);
    }

    public static void gq(String str, String str2) {
        if (ax != null) {
            gb(str);
        }
        if (!gb || str2 == null || pFY > 6) {
            return;
        }
        gb(str);
    }

    public static String jK(String str, String str2) {
        if (TextUtils.isEmpty(gq)) {
            return str;
        }
        return gb(str2 + "]-[" + str);
    }

    public static void pFY(String str, String str2) {
        if (ax != null) {
            gb(str);
        }
        if (!gb || str2 == null || pFY > 4) {
            return;
        }
        gb(str);
    }

    public static void gb(String str, String str2) {
        if (ax != null) {
            gb(str);
        }
        if (!gb || str2 == null || pFY > 3) {
            return;
        }
        gb(str);
    }

    public static void pFY(String str, String str2, Throwable th) {
        if (ax != null) {
            gb(str);
        }
        if (gb) {
            if (!(str2 == null && th == null) && pFY <= 6) {
                gb(str);
            }
        }
    }

    public static void gb(String str, String str2, Throwable th) {
        if (ax != null) {
            gb(str);
            Log.getStackTraceString(th);
        }
        if (gb) {
            if (!(str2 == null && th == null) && pFY <= 3) {
                gb(str);
            }
        }
    }

    public static void pFY(String str, Object... objArr) {
        if (ax != null) {
            gb(str);
            gb(objArr);
        }
        if (!gb || objArr == null || pFY > 6) {
            return;
        }
        gb(str);
        gb(objArr);
    }

    public static void gb(String str, Object... objArr) {
        if (ax != null) {
            gb(str);
            gb(objArr);
        }
        if (!gb || objArr == null || pFY > 3) {
            return;
        }
        gb(str);
        gb(objArr);
    }

    public static void gb(String str, String str2, String str3, Throwable th) {
        if (gb) {
            pFY(jK(str, str2), str3, th);
        }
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

    public static String gb(String str) {
        if (TextUtils.isEmpty(gq)) {
            return str;
        }
        return gb("[" + gq + "]-[" + str + "]");
    }
}
