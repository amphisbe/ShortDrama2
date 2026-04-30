package com.bytedance.adsdk.pFY;

import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class CJb {
    private final Map<String, String> gb;
    private boolean pFY;

    public String gb(String str) {
        return str;
    }

    public String gb(String str, String str2) {
        return gb(str2);
    }

    public final String pFY(String str, String str2) {
        if (this.pFY && this.gb.containsKey(str2)) {
            return this.gb.get(str2);
        }
        String strGb = gb(str, str2);
        if (this.pFY) {
            this.gb.put(str2, strGb);
        }
        return strGb;
    }
}
