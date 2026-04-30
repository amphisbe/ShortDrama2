package com.bytedance.sdk.openadsdk.mediation.ax;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class gb {
    public static int gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (str.startsWith("admob")) {
            return 2;
        }
        if (str.equalsIgnoreCase(PAGMConst.ADN_NAME_PANGLE)) {
            return 1;
        }
        return str.equalsIgnoreCase("unity") ? 5 : -1;
    }

    public static String gb(int i) {
        if (i == 2) {
            return "admob";
        }
        if (i == 1) {
            return PAGMConst.ADN_NAME_PANGLE;
        }
        if (i == 5) {
            return "unity";
        }
        if (i == -1) {
            return "custom";
        }
        return "";
    }

    public static String gb(int i, int i2) {
        switch (i) {
            case 1:
                return "Banner";
            case 2:
                return "Interstitial";
            case 3:
            case 4:
                return "Splash";
            case 5:
                return "Native";
            case 6:
            default:
                return null;
            case 7:
                return "RewardVideo";
            case 8:
                return "FullVideo";
            case 9:
                return "Draw";
            case 10:
                if (i2 == 1) {
                    return "Interstitial";
                }
                if (i2 == 2) {
                    return "FullVideo";
                }
                return null;
        }
    }

    public static String gb(int i, int i2, kf kfVar, int i3) {
        switch (i) {
            case 1:
                return "Banner";
            case 2:
                return "Interstitial";
            case 3:
            case 4:
                return "Splash";
            case 5:
                if (kfVar != null) {
                    int iId = kfVar.id();
                    if (iId == 1) {
                        return "native-template rendering";
                    }
                    if (iId == 2) {
                        return "native-self-rendering";
                    }
                }
                return i3 == 1 ? "native-template rendering" : "native-self-rendering";
            case 6:
            default:
                return null;
            case 7:
                return "RewardVideo";
            case 8:
                return "FullVideo";
            case 9:
                return "NativeDraw";
            case 10:
                if (i2 == 1) {
                    return "intersertialfull -interstital";
                }
                if (i2 == 2) {
                    return "Internal Full — Full Video";
                }
                return null;
        }
    }
}
