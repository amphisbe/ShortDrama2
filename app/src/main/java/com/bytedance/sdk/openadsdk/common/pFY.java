package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.iwK;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class pFY {
    private static String gb;

    public static String gb() {
        return "open_news";
    }

    public static String Czi() {
        try {
            if (!TextUtils.isEmpty(gb)) {
                return gb;
            }
            String strGb = com.bytedance.sdk.openadsdk.core.id.gb("sdk_app_sha1", 259200000L);
            gb = strGb;
            if (gb(strGb)) {
                return gb;
            }
            String strGb2 = com.bytedance.sdk.component.utils.ax.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb());
            gb = strGb2;
            if (!gb(strGb2)) {
                return "";
            }
            String upperCase = gb.toUpperCase();
            gb = upperCase;
            com.bytedance.sdk.openadsdk.core.id.gb("sdk_app_sha1", upperCase);
            return gb;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String ax() {
        return BuildConfig.VERSION_NAME;
    }

    public static String gb(Context context) {
        return com.bytedance.sdk.openadsdk.core.Rct.gb(context);
    }

    public static String pFY() {
        return "1371";
    }

    public static String cHk() {
        return com.bytedance.sdk.component.utils.fw.Czi(com.bytedance.sdk.openadsdk.core.ZMn.gb());
    }

    private static boolean gb(String str) {
        String[] strArrSplit;
        if (!TextUtils.isEmpty(str) && (strArrSplit = str.split(":")) != null && strArrSplit.length >= 20) {
            for (String str2 : strArrSplit) {
                if (!"00".equals(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String gq() {
        return iwK.Ofk();
    }

    public static String jK() {
        return com.bytedance.sdk.openadsdk.core.id.pFY().id();
    }
}
