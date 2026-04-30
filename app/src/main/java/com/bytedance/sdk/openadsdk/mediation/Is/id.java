package com.bytedance.sdk.openadsdk.mediation.Is;

import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class id {
    private static boolean gb = true;

    public static void gb(String str, String str2) {
        if (gb && str2 != null) {
            gb(str);
        }
    }

    private static String gb(String str) {
        if (TextUtils.isEmpty("PAGM-7562")) {
            return str;
        }
        return gb("[PAGM-7562]-[" + str + "]");
    }

    private static String gb(Object... objArr) {
        if (objArr != null && objArr.length != 0) {
            StringBuilder sb = new StringBuilder();
            for (Object obj : objArr) {
                if (obj != null) {
                    sb.append(obj.toString());
                } else {
                    sb.append(" null ");
                }
                sb.append(" ");
            }
            return sb.toString();
        }
        return "";
    }
}
