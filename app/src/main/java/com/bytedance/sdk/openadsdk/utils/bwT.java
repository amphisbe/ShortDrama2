package com.bytedance.sdk.openadsdk.utils;

import android.os.Build;
import java.util.Locale;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class bwT {
    public static boolean gb() {
        int i = Build.VERSION.SDK_INT;
        if (i < 33) {
            return i >= 32 && gb("T", Build.VERSION.CODENAME);
        }
        return true;
    }

    public static boolean gb(String str, String str2) {
        if ("REL".equals(str2)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        return str2.toUpperCase(locale).compareTo(str.toUpperCase(locale)) >= 0;
    }
}
