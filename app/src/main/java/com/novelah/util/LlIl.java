package com.novelah.util;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.novelah.util.LlIl丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class LlIl {
    public static boolean IL1Iii(char c) {
        return c == ' ' || c == 12288 || c == 160 || c == 8194 || c == 8195 || c == 8197 || c == 8201;
    }

    public static String ILil(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        int i = 0;
        while (i < length && IL1Iii(charArray[i])) {
            i++;
        }
        while (i < length && IL1Iii(charArray[length - 1])) {
            length--;
        }
        if (i <= 0 && length >= charArray.length) {
            return str;
        }
        return str.substring(i, length);
    }
}
