package com.bytedance.sdk.openadsdk.mediation.Is;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class fw {
    private static volatile String ax;
    private static volatile String gb;
    private static volatile String gq;
    private static volatile String pFY;

    public static String ax(Context context) {
        if (TextUtils.isEmpty(gq)) {
            synchronized (fw.class) {
                try {
                    if (TextUtils.isEmpty(gq)) {
                        Czi(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gq;
    }

    public static String gb(Context context) {
        if (TextUtils.isEmpty(gb)) {
            synchronized (fw.class) {
                try {
                    if (TextUtils.isEmpty(gb)) {
                        cHk(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return TextUtils.isEmpty(gb) ? "1111111111111111" : gb;
    }

    public static String gq(Context context) {
        return null;
    }

    public static String jK(Context context) {
        return null;
    }

    public static String pFY(Context context) {
        if (TextUtils.isEmpty(ax)) {
            synchronized (fw.class) {
                try {
                    if (TextUtils.isEmpty(ax)) {
                        ax();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ax;
    }

    private static synchronized void Czi(Context context) {
        if (context == null) {
            return;
        }
        gq = ED.gb("pagm_device_info", context).pFY("uuid", (String) null);
    }

    private static synchronized void cHk(Context context) {
        if (context == null) {
            return;
        }
        if (TextUtils.isEmpty(gb)) {
            gb = ED.gb("pagm_device_info", context).pFY("did", (String) null);
        } else {
            gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), gb);
        }
    }

    private static String gq() {
        StringBuilder sb = new StringBuilder();
        try {
            if (eo.jK()) {
                sb.append("MIUI-");
            } else if (eo.pFY()) {
                sb.append("FLYME-");
            } else {
                String strPn = eo.pn();
                if (eo.gb(strPn)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(strPn)) {
                    sb.append(strPn);
                    sb.append("-");
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Exception unused) {
        }
        return sb.toString();
    }

    private static synchronized void ax() {
        ax = String.valueOf(Build.TIME);
    }

    private static synchronized void pFY() {
        pFY = gq();
    }

    public static synchronized void gb(Context context, String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(gb)) {
            ED.gb("pagm_device_info", context).gb("did", str);
            gb = str;
        }
    }

    public static synchronized void gb() {
        cHk(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
        pFY();
        ax();
        Czi(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
    }
}
