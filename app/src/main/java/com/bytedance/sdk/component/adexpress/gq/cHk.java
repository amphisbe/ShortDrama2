package com.bytedance.sdk.component.adexpress.gq;

import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class cHk {
    public static boolean gb(String str) {
        return TextUtils.equals(str, "fullscreen_interstitial_ad") || TextUtils.equals(str, "rewarded_video");
    }

    public static boolean pFY(String str) {
        if (com.bytedance.sdk.component.adexpress.gq.pFY() && gb(str)) {
            return true;
        }
        return false;
    }
}
