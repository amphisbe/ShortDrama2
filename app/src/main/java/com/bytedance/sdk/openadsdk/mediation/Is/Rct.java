package com.bytedance.sdk.openadsdk.mediation.Is;

import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class Rct {
    public static final String[] ax = {"api16-access-ttp-b.tiktokpangle.us", "api16-access-ttp.tiktokpangle-b.us", "api16-access-ttp-b.tiktokpangle-b.us"};
    public static int gb = Integer.MIN_VALUE;
    public static int pFY = Integer.MIN_VALUE;

    public static String gb() {
        if (gb == Integer.MIN_VALUE) {
            gb = pFY();
        }
        if (gb < 0) {
            gb = 0;
        }
        String[] strArr = ax;
        try {
            return strArr[gb % strArr.length];
        } catch (Throwable unused) {
            return strArr[0];
        }
    }

    public static synchronized void pFY(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (pFY == 0) {
                return;
            }
            pFY = 0;
            String strPFY = com.bytedance.sdk.openadsdk.mediation.gq.ax.cHk().pFY("settings_domain");
            if (!TextUtils.isEmpty(strPFY) && str.contains(strPFY)) {
                pFY(pFY);
            }
            return;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("D_Utils", th.getMessage());
            return;
        }
    }

    private static int ax() {
        return ED.gb("pagm_domain_sp", com.bytedance.sdk.openadsdk.mediation.gq.gb.gb()).ax("fail_times");
    }

    public static synchronized void gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String strPFY = com.bytedance.sdk.openadsdk.mediation.gq.ax.cHk().pFY("settings_domain");
            int i = 0;
            if (!TextUtils.isEmpty(strPFY) && str.contains(strPFY)) {
                if (pFY == Integer.MIN_VALUE) {
                    pFY = ax();
                }
                int i2 = pFY + 1;
                pFY = i2;
                if (i2 >= 3) {
                    com.bytedance.sdk.openadsdk.mediation.gq.ax.jK();
                    pFY = 0;
                } else {
                    i = i2;
                }
                pFY(i);
                return;
            }
            while (true) {
                String[] strArr = ax;
                if (i >= strArr.length) {
                    return;
                }
                if (str.contains(strArr[i])) {
                    int i3 = i + 1;
                    gb = i3;
                    gb(i3);
                    return;
                }
                i++;
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("D_Utils", th.getMessage());
        }
    }

    private static int pFY() {
        return ED.gb("pagm_domain_sp", com.bytedance.sdk.openadsdk.mediation.gq.gb.gb()).ax("local_index");
    }

    private static void pFY(int i) {
        ED.gb("pagm_domain_sp", com.bytedance.sdk.openadsdk.mediation.gq.gb.gb()).gb("fail_times", i);
    }

    private static void gb(int i) {
        ED.gb("pagm_domain_sp", com.bytedance.sdk.openadsdk.mediation.gq.gb.gb()).gb("local_index", i);
    }
}
