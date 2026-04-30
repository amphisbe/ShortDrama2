package com.novelah.util;

import androidx.webkit.ProxyConfig;

/* JADX INFO: renamed from: com.novelah.util.L11丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class L11 {
    public static String IL1Iii(String str, int i, int i2) {
        if (i < str.length() && i >= 0 && i2 < str.length() && i2 >= 0 && i + i2 < str.length()) {
            String str2 = "";
            for (int i3 = 0; i3 < 4; i3++) {
                str2 = str2 + ProxyConfig.MATCH_ALL_SCHEMES;
            }
            return str.substring(0, i) + str2 + str.substring(str.length() - i2, str.length());
        }
        return str;
    }
}
