package com.bytedance.sdk.component.gb;

import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
class Wm {
    private static boolean gb;

    public static String gb(Throwable th) {
        StringBuilder sb = new StringBuilder("{\"code\":");
        sb.append(th instanceof fw ? ((fw) th).gb : 0);
        sb.append("}");
        return sb.toString();
    }

    public static String gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return "{\"code\":1}";
        }
        String strSubstring = gb ? str.substring(1, str.length() - 1) : "";
        String strConcat = "{\"code\":1,\"__data\":".concat(String.valueOf(str));
        if (strSubstring.isEmpty()) {
            return strConcat + "}";
        }
        return strConcat + "," + strSubstring + "}";
    }

    public static String gb() {
        return "";
    }

    public static void gb(boolean z) {
        gb = z;
    }
}
