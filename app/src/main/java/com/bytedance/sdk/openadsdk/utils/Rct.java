package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Rct {
    public static void gb(String str) {
        gb("any_door_id", str);
    }

    public static String gb() {
        return pFY("any_door_id", null);
    }

    private static void gb(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.multipro.gq.gq.gb((String) null, str, str2);
        } catch (Throwable unused) {
        }
    }

    private static String pFY(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return com.bytedance.sdk.openadsdk.multipro.gq.gq.pFY(null, str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }
}
