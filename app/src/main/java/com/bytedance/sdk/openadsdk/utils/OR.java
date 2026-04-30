package com.bytedance.sdk.openadsdk.utils;

import android.content.res.Configuration;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class OR {
    private static String ax = null;
    private static String gb = null;
    private static volatile boolean gq = true;
    private static String pFY;

    public static class gb extends com.bytedance.sdk.component.Ofk.Ofk {
        public static AtomicBoolean gb = new AtomicBoolean(false);
        private static final AtomicLong pFY = new AtomicLong(0);

        public static void gb() {
            if (gb.get()) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            AtomicLong atomicLong = pFY;
            if (jCurrentTimeMillis - atomicLong.get() < 600000) {
                return;
            }
            atomicLong.set(jCurrentTimeMillis);
            UF.pFY((com.bytedance.sdk.component.Ofk.Ofk) new gb("UpdateSimStatusTask", 5));
        }

        @Override // java.lang.Runnable
        public void run() {
            gb.set(true);
            OR.jK();
            gb.set(false);
        }

        public gb(String str, int i) {
            super(str, i);
        }
    }

    public static String pFY() {
        try {
            gb.gb();
            if (!gq) {
                StringBuilder sb = new StringBuilder("getMCC");
                sb.append(gq ? "Have SIM card" : "No SIM card, MCC returns null");
                com.bytedance.sdk.component.utils.CJb.ax("MCC", sb.toString());
                return null;
            }
            Configuration configuration = com.bytedance.sdk.openadsdk.core.ZMn.gb().getResources().getConfiguration();
            int i = configuration.mcc;
            String strValueOf = i != 0 ? String.valueOf(i) : pFY;
            com.bytedance.sdk.component.utils.CJb.ax("MCC", "config=" + configuration.mcc + ",sMCC=" + pFY);
            return strValueOf;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("SimUtils", th.getMessage());
            return null;
        }
    }

    public static String ax() {
        gb.gb();
        return ax;
    }

    public static String gb() {
        gb.gb();
        return gb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void jK() {
        String simOperatorName;
        String simOperator;
        String strSubstring;
        if (com.bytedance.sdk.openadsdk.core.ZMn.gb() != null) {
            gq = true;
            try {
                TelephonyManager telephonyManager = (TelephonyManager) com.bytedance.sdk.openadsdk.core.ZMn.gb().getSystemService("phone");
                try {
                    int simState = telephonyManager.getSimState();
                    if (simState == 0 || simState == 1) {
                        gq = false;
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.CJb.ax("SimUtils", th.getMessage());
                }
                String str = null;
                try {
                    simOperatorName = telephonyManager.getSimOperatorName();
                } catch (Throwable unused) {
                    simOperatorName = null;
                }
                try {
                    simOperator = telephonyManager.getNetworkOperator();
                } catch (Throwable unused2) {
                    simOperator = null;
                }
                if (simOperator == null || simOperator.length() < 5) {
                    try {
                        simOperator = telephonyManager.getSimOperator();
                    } catch (Throwable unused3) {
                    }
                }
                if (!TextUtils.isEmpty(simOperator) && simOperator.length() > 4) {
                    String strSubstring2 = simOperator.substring(0, 3);
                    strSubstring = simOperator.substring(3);
                    str = strSubstring2;
                } else {
                    strSubstring = null;
                }
                if (!TextUtils.isEmpty(simOperatorName)) {
                    gb = simOperatorName;
                }
                if (!TextUtils.isEmpty(str)) {
                    pFY = str;
                }
                if (!TextUtils.isEmpty(strSubstring)) {
                    ax = strSubstring;
                }
            } catch (Throwable unused4) {
            }
        }
    }
}
