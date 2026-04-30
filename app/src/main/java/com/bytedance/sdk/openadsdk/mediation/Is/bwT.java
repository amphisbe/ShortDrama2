package com.bytedance.sdk.openadsdk.mediation.Is;

import android.content.res.Configuration;
import android.telephony.TelephonyManager;
import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class bwT {
    private static String ax = null;
    private static boolean gb = false;
    private static String gq = null;
    private static boolean jK = true;
    private static String pFY;

    public static String ax() {
        if (!gb) {
            gq();
        }
        return gq;
    }

    public static String gb() {
        if (!gb) {
            gq();
        }
        return pFY;
    }

    public static String pFY() {
        try {
            if (!gb) {
                gq();
            }
            Configuration configuration = com.bytedance.sdk.openadsdk.mediation.gq.gb.gb().getResources().getConfiguration();
            int i = configuration.mcc;
            String strValueOf = i != 0 ? String.valueOf(i) : ax;
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("MCC", "config=" + configuration.mcc + ",sMCC=" + ax);
            if (jK) {
                return strValueOf;
            }
            StringBuilder sb = new StringBuilder("Getmcc");
            sb.append(jK ? "There is a SIM card" : "No SIM card, MCC returns null");
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("MCC", sb.toString());
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    private static void gq() {
        String simOperatorName;
        String simOperator;
        String strSubstring;
        String str;
        if (com.bytedance.sdk.openadsdk.mediation.gq.gb.gb() != null && !gb) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) com.bytedance.sdk.openadsdk.mediation.gq.gb.gb().getSystemService("phone");
                try {
                    int simState = telephonyManager.getSimState();
                    if (simState == 0 || simState == 1) {
                        jK = false;
                    }
                    if (jK) {
                        str = "with SIM card";
                    } else {
                        str = "No SIM card";
                    }
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("MCC", str);
                } catch (Throwable unused) {
                }
                String strSubstring2 = null;
                try {
                    simOperatorName = telephonyManager.getSimOperatorName();
                } catch (Throwable unused2) {
                    simOperatorName = null;
                }
                try {
                    simOperator = telephonyManager.getNetworkOperator();
                } catch (Throwable unused3) {
                    simOperator = null;
                }
                if (simOperator == null || simOperator.length() < 5) {
                    try {
                        simOperator = telephonyManager.getSimOperator();
                    } catch (Throwable unused4) {
                    }
                }
                if (!TextUtils.isEmpty(simOperator) && simOperator.length() > 4) {
                    strSubstring2 = simOperator.substring(0, 3);
                    strSubstring = simOperator.substring(3);
                } else {
                    strSubstring = null;
                }
                if (!TextUtils.isEmpty(simOperatorName)) {
                    pFY = simOperatorName;
                }
                if (!TextUtils.isEmpty(strSubstring2)) {
                    ax = strSubstring2;
                }
                if (!TextUtils.isEmpty(strSubstring)) {
                    gq = strSubstring;
                }
            } catch (Throwable unused5) {
            }
            gb = true;
        }
    }
}
