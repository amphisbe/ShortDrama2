package com.bytedance.sdk.openadsdk.utils;

import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class pFY {
    public static SoftReference<com.bytedance.sdk.openadsdk.core.model.bwT> gb;
    private static Boolean pFY;

    public static boolean gb() {
        try {
            if (pFY == null) {
                boolean z = true;
                if (com.bytedance.sdk.openadsdk.eo.gb.gb("enable_get_ad_new", 0) != 1) {
                    z = false;
                }
                pFY = Boolean.valueOf(z);
            }
            return pFY.booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static com.bytedance.sdk.openadsdk.core.model.bwT pFY() {
        SoftReference<com.bytedance.sdk.openadsdk.core.model.bwT> softReference = gb;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    public static void gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        if (bwt == null) {
            return;
        }
        gb = new SoftReference<>(bwt);
    }
}
