package com.bytedance.sdk.openadsdk.mediation.Rct.pFY;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class gb {
    public static final Object gb = new Object();
    private static final ConcurrentHashMap<String, Boolean> pFY = new ConcurrentHashMap<>();

    public static boolean gb(String str) {
        Boolean bool = pFY.get(str);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static void gb(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        pFY.put(str, Boolean.valueOf(z));
    }
}
