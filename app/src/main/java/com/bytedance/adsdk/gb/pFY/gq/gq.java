package com.bytedance.adsdk.gb.pFY.gq;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public enum gq implements jK {
    LEFT_PAREN("("),
    RIGHT_PAREN(")"),
    LEFT_BRACKET("["),
    RIGHT_BRACKET("]"),
    COMMA(",");

    private static final Map<String, gq> cHk;
    private final String Czi;

    public static boolean gb(jK jKVar) {
        return jKVar instanceof gq;
    }

    static {
        HashMap map = new HashMap(128);
        cHk = map;
        for (gq gqVar : map.values()) {
            cHk.put(gqVar.gb(), gqVar);
        }
    }

    public String gb() {
        return this.Czi;
    }

    gq(String str) {
        this.Czi = str;
    }
}
