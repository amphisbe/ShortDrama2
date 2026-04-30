package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class lw {
    private static volatile String gb;

    public static String gb() {
        if (!TextUtils.isEmpty(gb)) {
            return gb;
        }
        String str = Build.MODEL;
        gb = str;
        return str;
    }
}
