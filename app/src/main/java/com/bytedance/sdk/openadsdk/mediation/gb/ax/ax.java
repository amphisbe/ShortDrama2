package com.bytedance.sdk.openadsdk.mediation.gb.ax;

import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ax {
    public static String gb() {
        return "PAGMediationSDK_";
    }

    public static String gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return gb();
        }
        return "PAGMediationSDK_" + str + "_";
    }

    public static String pFY(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return gb();
        }
        if (TextUtils.isEmpty(str2)) {
            return gb(str);
        }
        return "PAGMediationSDK_" + str + "_" + str2 + "_";
    }

    public static String gb(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return gb();
        }
        if (TextUtils.isEmpty(str2)) {
            return gb(str);
        }
        return "PAGMediationSDK_" + str + "_" + str2 + "_";
    }
}
