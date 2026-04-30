package com.bytedance.adsdk.gb.pFY.gq;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public enum gb implements jK {
    TRUE,
    FALSE,
    NULL;

    private static final Map<String, gb> gq = new HashMap(128);

    static {
        for (gb gbVar : values()) {
            gq.put(gbVar.name().toLowerCase(), gbVar);
        }
    }

    public static gb gb(String str) {
        return gq.get(str.toLowerCase());
    }
}
