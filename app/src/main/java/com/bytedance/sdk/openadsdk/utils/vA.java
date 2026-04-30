package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class vA {
    private static String gb;

    public static boolean ax() {
        return false;
    }

    public static boolean gb() {
        return com.bytedance.sdk.component.utils.kf.gq() && com.bytedance.sdk.openadsdk.core.id.pFY().fw() && com.bytedance.sdk.openadsdk.core.id.pFY().CJb();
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
            String strEo = com.bytedance.sdk.openadsdk.core.id.pFY().eo();
            if (TextUtils.isEmpty(strEo)) {
                return str;
            }
            "AnyDoorId=".concat(String.valueOf(strEo));
            return Uri.parse(str).buildUpon().appendQueryParameter(pFY(), strEo).appendQueryParameter("aid", "5001121").toString();
        } catch (Throwable unused) {
            return str;
        }
    }
}
