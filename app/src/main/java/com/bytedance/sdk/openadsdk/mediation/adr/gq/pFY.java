package com.bytedance.sdk.openadsdk.mediation.adr.gq;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class pFY {
    private final String gb;
    private final Map<String, com.bytedance.sdk.openadsdk.mediation.adr.ax.pFY> pFY = new ConcurrentHashMap();

    public com.bytedance.sdk.openadsdk.mediation.adr.ax.pFY gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.pFY.remove(str);
    }

    public pFY(String str) {
        this.gb = str;
    }

    public void gb(String str, com.bytedance.sdk.openadsdk.mediation.adr.ax.pFY pfy) {
        if (TextUtils.isEmpty(str) || pfy == null) {
            return;
        }
        this.pFY.put(str, pfy);
    }
}
