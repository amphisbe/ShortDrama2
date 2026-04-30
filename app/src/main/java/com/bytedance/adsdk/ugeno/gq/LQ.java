package com.bytedance.adsdk.ugeno.gq;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class LQ {
    private static Map<String, Czi> gb = new HashMap();

    public static void gb(List<Czi> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (Czi czi : list) {
            if (czi != null) {
                gb.put(czi.gb(), czi);
            }
        }
    }

    public static Czi gb(String str) {
        return gb.get(str);
    }
}
