package com.bytedance.sdk.openadsdk.mediation.Is;

import android.content.pm.PackageInfo;
import android.text.TextUtils;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class OR {
    private static String ax = null;
    private static String gb = null;
    private static String gq = "ToolUtils";
    private static String pFY;

    public static String gq() {
        String strConcat;
        try {
            strConcat = System.getProperty("http.agent");
        } catch (Exception unused) {
            strConcat = "unKnow";
        }
        StringBuilder sb = new StringBuilder();
        if (strConcat == null) {
            return "";
        }
        int iLastIndexOf = strConcat.lastIndexOf(";");
        if (iLastIndexOf != -1 && strConcat.length() > iLastIndexOf) {
            int i = iLastIndexOf + 1;
            String strSubstring = strConcat.substring(0, i);
            strConcat = strSubstring.concat(" " + Locale.getDefault().getLanguage() + "-" + Locale.getDefault().getCountry() + ";").concat(strConcat.substring(i));
        }
        int length = strConcat.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = strConcat.charAt(i2);
            if (cCharAt <= 31 || cCharAt >= 127) {
                sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static synchronized String ax() {
        try {
            if (TextUtils.isEmpty(ax) && com.bytedance.sdk.openadsdk.mediation.gq.gb.gb() != null) {
                try {
                    PackageInfo packageInfo = com.bytedance.sdk.openadsdk.mediation.gq.gb.gb().getPackageManager().getPackageInfo(gb(), 0);
                    pFY = String.valueOf(packageInfo.versionCode);
                    ax = packageInfo.versionName;
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(gq, "ToolUtils getVersionName throws exception :".concat(String.valueOf(th)));
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return ax;
    }

    public static synchronized String gb() {
        try {
            if (TextUtils.isEmpty(gb) && com.bytedance.sdk.openadsdk.mediation.gq.gb.gb() != null) {
                try {
                    gb = com.bytedance.sdk.openadsdk.mediation.gq.gb.gb().getPackageName();
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(gq, "ToolUtils getPackageName throws exception :".concat(String.valueOf(th)));
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return gb;
    }

    public static synchronized String pFY() {
        try {
            if (TextUtils.isEmpty(pFY) && com.bytedance.sdk.openadsdk.mediation.gq.gb.gb() != null) {
                try {
                    PackageInfo packageInfo = com.bytedance.sdk.openadsdk.mediation.gq.gb.gb().getPackageManager().getPackageInfo(gb(), 0);
                    pFY = String.valueOf(packageInfo.versionCode);
                    ax = packageInfo.versionName;
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(gq, "ToolUtils getVersionCode throws exception :".concat(String.valueOf(th)));
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return pFY;
    }

    public static String jK() {
        try {
            return TimeZone.getDefault().getID();
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(gq, e.toString());
            return "";
        }
    }
}
