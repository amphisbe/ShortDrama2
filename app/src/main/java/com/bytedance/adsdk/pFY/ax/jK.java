package com.bytedance.adsdk.pFY.ax;

import com.bytedance.adsdk.pFY.pn;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class jK {
    private static final jK gb = new jK();
    private final pn<String, com.bytedance.adsdk.pFY.Czi> pFY = new pn<>(20);

    public static jK gb() {
        return gb;
    }

    public com.bytedance.adsdk.pFY.Czi gb(String str) {
        if (str == null) {
            return null;
        }
        return this.pFY.gb(str);
    }

    public void gb(String str, com.bytedance.adsdk.pFY.Czi czi) {
        if (str == null) {
            return;
        }
        this.pFY.gb(str, czi);
    }
}
