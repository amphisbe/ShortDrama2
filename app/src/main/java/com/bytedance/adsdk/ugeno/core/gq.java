package com.bytedance.adsdk.ugeno.core;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gq {
    private static Map<String, pFY> gb = new HashMap();

    public static void gb(List<pFY> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (pFY pfy : list) {
            if (pfy != null) {
                gb.put(pfy.gb(), pfy);
            }
        }
    }

    public static pFY gb(String str) {
        return gb.get(str);
    }
}
