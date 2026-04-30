package com.bytedance.sdk.openadsdk.mediation.Is;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ixo {
    private static String gb;

    public static boolean gb() {
        return com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY() && com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().Ofk() && com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().id();
    }

    public static String pFY() {
        if (TextUtils.isEmpty(gb)) {
            gb = new String(Base64.decode("ZGV2aWNlX2lk", 0));
        }
        return gb;
    }

    public static String gb(String str) {
        try {
            if (!gb()) {
                return str;
            }
            String strCzi = com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().Czi();
            if (TextUtils.isEmpty(strCzi)) {
                return str;
            }
            "AnyDoorId=".concat(String.valueOf(strCzi));
            return Uri.parse(str).buildUpon().appendQueryParameter(pFY(), strCzi).appendQueryParameter("aid", "5001121").toString();
        } catch (Throwable unused) {
            return str;
        }
    }
}
