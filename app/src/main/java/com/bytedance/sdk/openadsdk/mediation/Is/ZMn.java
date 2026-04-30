package com.bytedance.sdk.openadsdk.mediation.Is;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ZMn {
    private static Map<Integer, Integer> gb = new ConcurrentHashMap();

    public static Integer gb(int i) {
        Integer num = gb.get(Integer.valueOf(i));
        if (num != null) {
            return num;
        }
        Integer numValueOf = Integer.valueOf(i);
        gb.put(Integer.valueOf(i), numValueOf);
        return numValueOf;
    }
}
